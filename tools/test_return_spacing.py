"""Exercise the source checker with valid and invalid Java 17 syntax."""
from pathlib import Path
from tempfile import TemporaryDirectory
import subprocess

ROOT = Path(__file__).resolve().parents[1]
CHECKER = ROOT / "tools" / "ReturnSpacing.java"

CASES = {
    "first": ("""class Example {
    int f() {
        return 1;
    }
}""", 0, 0),
    "after_statement": ("""class Example {
    int f() {
        var x = 1;
        return x;
    }
}""", 1, 1),
    "proper_separator": ("""class Example {
    int f() {
        var x = 1;

        return x;
    }
}""", 0, 0),
    "nested_guard": ("""class Example {
    int f(boolean b) {
        var x = 1;
        if (b) {
            return x;
        }

        return 0;
    }
}""", 0, 0),
    "comment_attached": ("""class Example {
    int f() {
        var x = 1;

        // comment attached to return
        return x;
    }
}""", 0, 0),
    "comment_no_separator": ("""class Example {
    int f() {
        var x = 1;
        // not a separator
        return x;
    }
}""", 1, 1),
    "lambda": ("""class Example {
    java.util.function.IntSupplier f() {
        return () -> {
            var x = 1;
            return x;
        };
    }
}""", 1, 1),
    "void_return": ("""class Example {
    void f() {
        System.out.println("return");
        return;
    }
}""", 1, 1),
    "switch_group": ("""class Example {
    int f(int n) {
        switch (n) {
            case 1:
                var x = 1;
                return x;
            default:
                return 0;
        }
    }
}""", 1, 1),
    "same_line": ("""class Example { int f() { var x = 1; return x; } }""", 1, 1),
    "comment_and_string": ("""class Example {
    String f() {
        // return 12;
        return "return 99;";
    }
}""", 0, 0),
    "unresolved_import": ("""import not.installed.External;
class Example {
    External f(External e) {
        return e;
    }
}""", 0, 0),
    "malformed": ("class Example { int f( { return 1; } }", 2, 0),
}

with TemporaryDirectory() as temporary:
    path = Path(temporary) / "Example.java"
    for name, (source, exit_code, count) in CASES.items():
        path.write_text(source + "\n", encoding="utf-8")
        result = subprocess.run(
            ["java", str(CHECKER), str(path)],
            capture_output=True, text=True, check=False
        )
        actual = result.stderr.count("[JDS001]")
        assert result.returncode == exit_code, (name, result.returncode, result.stderr)
        if exit_code != 2:
            assert actual == count, (name, actual, result.stderr)
        print("PASS", name)
print(f"{len(CASES)} cases passed.")
