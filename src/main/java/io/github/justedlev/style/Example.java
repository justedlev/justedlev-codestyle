package io.github.justedlev.style;

public class Example {
    public String displayName(String name) {
        var normalized = name.strip();

        return normalized.isEmpty() ? "Anonymous" : normalized;
    }

    public boolean isEmpty(String name) {
        return name.isBlank();
    }
}
