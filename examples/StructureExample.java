// Illustrative style reference, not a formatter-generated golden output.
package io.github.justedlev.style.examples;

import java.util.List;
import java.util.Map;
import java.util.UUID;

public class StructureExample {
    private static final String[] VALUES = {
            "alpha",
            "beta",
            "gamma",
    };

    private static final List<String> NAMES = List.of(
            "alpha",
            "beta"
    );

    private static final Map<String, Integer> COUNTS = Map.ofEntries(
            Map.entry("alpha", 1),
            Map.entry("beta", 2)
    );

    public record ShortRecord(UUID id, String name) {
    }

    public record LongRecord(
            UUID userIdentifier,
            String userDisplayName,
            String userEmailAddress,
            String userPreferredLanguage,
            String userPreferredTimeZone
    ) {
    }

    public enum Status {
        ACTIVE,
        INACTIVE,
        PENDING
    }
}
