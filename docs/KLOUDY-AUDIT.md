# Kloudy migration audit

Source: user-supplied kloudy-develop.zip; no source files modified.
Checked 39 Java source files. The POM targets Java 17.

## Baseline before formatting

| Rule | Violations |
| --- | ---: |
| Physical lines longer than 120 characters | 5 |
| Wildcard import declarations | 5 |
| Lines containing tabs | 3 |
| JDS001 (AST) | 3 |

This is the RC.1 baseline, not a complete Spotless or Checkstyle report. RC.2 introduces the trailing-comma rule; that new rule was not applied in this report.

### Lines above 120 columns

| Java file | Line | Columns |
| --- | ---: | ---: |
| KloudyOAuth2ResourceServerAutoConfiguration.java | 43 | 127 |
| KloudyOAuth2ResourceServerAutoConfiguration.java | 44 | 127 |
| KloudyOAuth2ResourceServerAutoConfiguration.java | 53 | 124 |
| KloudyFileResponseMapper.java | 20 | 126 |
| KloudyFileResponseMapper.java | 21 | 128 |

### Wildcard imports

| Java file | Line | Import |
| --- | ---: | --- |
| FilesController.java | 24 | `import org.springframework.http.*;` |
| FilesController.java | 26 | `import org.springframework.web.bind.annotation.*;` |
| GeneralExceptionHandler.java | 8 | `import org.springframework.http.*;` |
| FileMetadata.java | 4 | `import jakarta.persistence.*;` |
| FileMetadata.java | 8 | `import lombok.*;` |

### Tabs

| Java file | Line |
| --- | ---: |
| KloudyApplicationTests.java | 9 |
| KloudyApplicationTests.java | 10 |
| KloudyApplicationTests.java | 11 |

### Missing return separator (JDS001)

| Java file | Line |
| --- | ---: |
| KloudyConfiguration.java | 35 |
| FilesController.java | 165 |
| KloudyFileServiceImpl.java | 60 |

Expand imports using the IDE, apply Spotless on a clean branch, rerun checks,
fix outstanding violations and run project tests. Do not mass-edit application
logic to satisfy the style. Class edge and wrapping changes need actual JDT execution.
