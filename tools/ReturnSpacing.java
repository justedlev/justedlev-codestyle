// Dependency-free source checker. Uses only public JDK compiler APIs.
import com.sun.source.tree.BlockTree;
import com.sun.source.tree.CaseTree;
import com.sun.source.tree.CompilationUnitTree;
import com.sun.source.tree.StatementTree;
import com.sun.source.tree.Tree;
import com.sun.source.util.JavacTask;
import com.sun.source.util.SourcePositions;
import com.sun.source.util.TreeScanner;
import com.sun.source.util.Trees;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import java.util.TreeSet;
import javax.tools.Diagnostic;
import javax.tools.DiagnosticCollector;
import javax.tools.JavaCompiler;
import javax.tools.JavaFileObject;
import javax.tools.ToolProvider;

public class ReturnSpacing {
    public static void main(String[] args) throws IOException {
        if (args.length == 0) {
            System.err.println("Usage: java tools/ReturnSpacing.java <source-dir-or-file> [...]");
            System.exit(2);
        }

        var paths = new TreeSet<Path>();
        for (var arg : args) {
            var path = Path.of(arg).toAbsolutePath().normalize();
            if (Files.isDirectory(path)) {
                try (var stream = Files.walk(path)) {
                    stream.filter(Files::isRegularFile)
                            .filter(p -> p.toString().endsWith(".java"))
                            .forEach(paths::add);
                }
            } else if (Files.isRegularFile(path) && path.toString().endsWith(".java")) {
                paths.add(path);
            } else if (Files.notExists(path)) {
                // Maven modules may have no main or test directory.
                System.out.println("Skipping absent source path: " + path);
            } else {
                System.err.println("Not a Java source directory or file: " + path);
                System.exit(2);
            }
        }

        if (paths.isEmpty()) {
            System.out.println("ReturnSpacing: no Java sources found.");

            return;
        }

        var compiler = ToolProvider.getSystemJavaCompiler();
        if (compiler == null) {
            throw new IllegalStateException("Run this checker with a full JDK, not a JRE.");
        }

        var diagnostics = new DiagnosticCollector<JavaFileObject>();
        var violations = 0;
        try (var manager = compiler.getStandardFileManager(diagnostics, Locale.ROOT, StandardCharsets.UTF_8)) {
            var task = (JavacTask) compiler.getTask(
                    null,
                    manager,
                    diagnostics,
                    List.of("-proc:none"),
                    null,
                    manager.getJavaFileObjectsFromPaths(paths)
            );
            var units = task.parse();
            var positions = Trees.instance(task).getSourcePositions();

            for (var unit : units) {
                var scanner = new ReturnScanner(unit, positions);
                scanner.scan(unit, null);
                violations += scanner.violations;
            }
        }

        var errors = diagnostics.getDiagnostics()
                .stream()
                .filter(diagnostic -> diagnostic.getKind() == Diagnostic.Kind.ERROR)
                .toList();
        if (!errors.isEmpty()) {
            errors.forEach(System.err::println);
            System.err.println("ReturnSpacing: syntax errors; validation incomplete.");
            System.exit(2);
        }

        System.out.printf("ReturnSpacing: %d file(s), %d violation(s).%n", paths.size(), violations);
        if (violations > 0) {
            System.exit(1);
        }
    }

    private static final class ReturnScanner extends TreeScanner<Void, Void> {
        private final CompilationUnitTree unit;
        private final SourcePositions positions;
        private final String[] lines;
        private int violations;

        private ReturnScanner(CompilationUnitTree unit, SourcePositions positions) throws IOException {
            this.unit = unit;
            this.positions = positions;
            this.lines = unit.getSourceFile().getCharContent(true).toString().split("\\r\\n|\\r|\\n", -1);
        }

        @Override
        public Void visitBlock(BlockTree node, Void unused) {
            checkStatements(node.getStatements());

            return super.visitBlock(node, unused);
        }

        @Override
        public Void visitCase(CaseTree node, Void unused) {
            // Traditional switch labels have a list of statements. Arrow blocks
            // are visited as ordinary BlockTree nodes.
            if (node.getStatements() != null) {
                checkStatements(node.getStatements());
            }

            return super.visitCase(node, unused);
        }

        private void checkStatements(List<? extends StatementTree> statements) {
            for (var i = 1; i < statements.size(); i++) {
                var current = statements.get(i);
                if (current.getKind() != Tree.Kind.RETURN) {
                    continue;
                }

                var previous = statements.get(i - 1);
                var start = positions.getStartPosition(unit, current);
                var end = positions.getEndPosition(unit, previous);
                if (start == Diagnostic.NOPOS || end == Diagnostic.NOPOS) {
                    continue;
                }

                var returnLine = (int) unit.getLineMap().getLineNumber(start);
                var previousLine = (int) unit.getLineMap().getLineNumber(Math.max(0, end - 1));
                var hasBlankLine = false;

                // A comment attached to return may follow the blank separator.
                for (var line = previousLine + 1; line < returnLine; line++) {
                    if (lines[line - 1].isBlank()) {
                        hasBlankLine = true;
                        break;
                    }
                }

                if (!hasBlankLine) {
                    System.err.printf(
                            "%s:%d: [JDS001] Insert a blank line before return.%n",
                            Path.of(unit.getSourceFile().toUri()),
                            returnLine
                    );
                    violations++;
                }
            }
        }
    }
}
