// Illustrative style reference, not a formatter-generated golden output.
package io.github.justedlev.style.examples;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

@AnnotationExample.Description(
        summary = "Transfer a source message to a destination buffer",
        detail = @AnnotationExample.Detail(
                label = "Example of a nested annotation with several attributes",
                enabled = true
        )
)
public class AnnotationExample {
    public byte[] copy(String content) throws IOException {
        try (
                var source = new ByteArrayInputStream(content.getBytes(StandardCharsets.UTF_8));
                var destination = new ByteArrayOutputStream()
        ) {
            source.transferTo(destination);

            return destination.toByteArray();
        }
    }

    public record TransferRequest(
            @Description(summary = "Original source message")
            String source,
            @Description(summary = "Indicates whether the destination should be overwritten")
            boolean overwrite
    ) {
    }

    public @interface Description {
        String summary();

        Detail detail() default @Detail(label = "", enabled = false);
    }

    public @interface Detail {
        String label();

        boolean enabled();
    }
}
