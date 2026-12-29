// Illustrative style reference, not a formatter-generated golden output.
package io.github.justedlev.style.examples;

import java.util.List;
import java.util.Locale;
import java.util.Optional;

public class FormattingExample {
    private static final int MAX_RESULTS = 10;

    private final String fallback;
    private final Locale locale;

    public FormattingExample(String fallback, Locale locale) {
        this.fallback = fallback;
        this.locale = locale;
    }

    public List<String> findNormalizedNames(
            List<String> names,
            String prefix,
            boolean includeEmptyNames,
            int maximumNumberOfResults
    ) {
        var normalizedPrefix = prefix.toLowerCase(locale);
        var limit = Math.min(MAX_RESULTS, maximumNumberOfResults);

        return names.stream()
                .map(String::strip)
                .map(name -> name.toLowerCase(locale))
                .filter(name -> includeEmptyNames || !name.isBlank())
                .filter(name -> name.startsWith(normalizedPrefix))
                .limit(limit)
                .toList();
    }

    public String normalize(String name) {
        return Optional.ofNullable(name).map(String::strip).orElse(fallback);
    }

    public record SearchRequest(String prefix, int limit) {
    }
}
