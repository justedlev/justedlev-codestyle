# Justedlev Java Style

Version: 1.0.0-rc.2. Normative style approved by Justedlev; tool profiles are release candidates until formatter validation.

The principle is **compact simple expressions, vertically symmetric multiline
constructs, and whitespace that separates logical steps.**

## Formatting (required)

| Rule | Value |
| --- | --- |
| Encoding / line endings | UTF-8 / LF |
| Indent | Four spaces; no tabs |
| Continuation indent | Eight spaces relative to the containing statement or declaration |
| Maximum length | 120 columns, including imports and package declarations |
| Braces | End of line (K&R) |
| Type body edges | No empty line after opening or before closing brace |
| Between methods | One blank line |
| Between fields | No empty lines within a logical group; one between distinct groups |
| Package and imports | One separating blank line |
| Final newline | Required |

A long literal, import or URL is not automatically exempt from the length limit.
Rewrite or split safely where possible. Discuss an explicit exception if it
cannot be shortened without harming correctness. Never alter a string value
solely to satisfy the formatter.

## Method signatures and calls

Keep simple expressions on one line. When parameters or arguments need wrapping,
place one item per line at continuation indentation. The closing parenthesis
returns to the indentation of the opening declaration or statement:

```java
public FileResponse retrieve(
        UUID fileIdentifier,
        FileMetadataRepository fileMetadataRepository,
        Predicate<FileMetadata> visibilityFilter
) {
    return retrieve(fileIdentifier);
}
```

Use the same shape for wrapped constructor arguments, annotations, record
components and try-with-resources. Annotated record components may put an
annotation above the declared name/type. Keep existing intentional line breaks
when they clarify a nested expression.

## Records, enums, arrays and collections

Records remain compact when their declaration fits within 120 columns. If
wrapping is necessary, place every component on a new line and the closing
parenthesis on its own line. Enum constants always occupy separate lines,
including short enums.

Nonempty array initializers always use one element per line, with a trailing
comma after the final element. Empty arrays stay compact. For example:

```java
var values = new String[]{
        "alpha",
        "beta",
};
```

Nonempty collection factory calls (e.g. List.of, Set.of, Map.ofEntries) also
use one argument per line regardless of total length. Java method argument lists
do not permit trailing commas. For maps, prefer Map.ofEntries when it makes the
one-entry-per-line structure clear. Empty factories such as List.of() are compact.

The formatter can wrap arrays, enums and records directly, but treats collection
factories as ordinary method calls. Maintain the collection-specific breaks
manually; the profiles preserve existing intentional line breaks. Checkstyle
requires a trailing comma in nonempty array initializers.

## Fluent chains

Keep short chains compact. Wrap a long chain vertically, keeping its initial call
with the receiver where possible. Place subsequent dots at the start of lines:

```java
return repository.findById(id)
        .filter(this::isVisible)
        .map(mapper::toResponse)
        .orElseThrow(() -> new FileNotFoundException(id));
```

Formatting tools use heuristics; they cannot perfectly distinguish long useful
chains from short chains containing long nested arguments.

## Return spacing (JDS001)

Separate a return from earlier executable statements in the same block:

```java
public String normalize(String name) {
    var result = name.strip();

    return result;
}

public boolean isEmpty(String name) {
    return name.isBlank();
}
```

- The first statement of a block can be return without a blank line.
- Apply the rule independently to inner blocks, guard clauses, block lambdas,
  try/catch blocks, and colon-style switch case statement groups.
- Both value and void returns count.
- If a comment belongs to a subsequent return, put the blank separator before
  that comment or immediately before return.
- A comment by itself does not count as a preceding executable statement.
- The checker does not change code, inspect unbraced embedded statements as
  separate statement lists, or count `yield` as a return.

## Imports

Use explicit imports, both ordinary and static; never use an asterisk.
Order alphabetically within these groups:

```java
import io.github.justedlev.files.FileResponse;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.util.Optional;
import javax.annotation.processing.Generated;

import static java.util.Objects.requireNonNull;
```

The order for javax and static imports extends the observed Kloudy style because
the sample did not contain static imports. Group java and javax together.
Do not auto-merge imports. The IDE's high on-demand thresholds approximate a
never-use-star rule; Checkstyle is the final enforcement.

## Conventions (review, not forced by tools)

- Prefer local `var` wherever legal and readable. Use an explicit type if a
  declaration needs a broader contract or if it clarifies the code.
- Do not mechanically replace an explicit type by var: inferred concrete types
  or numeric types can change behavior.
- Class names are PascalCase, methods/variables camelCase, constants UPPER_SNAKE_CASE.
- Clear short local names are permitted (e.g. res, props, spec, id).
- Descriptive class suffixes and Impl are allowed. Avoid unnecessary abstractions.
- Prefer Override as the annotation nearest an overridden method declaration.
- Separate static constants from dependencies and mutable state when useful.
- Keep related members together. Do not sort members mechanically.
- Prefer constructor injection for required service dependencies; setter
  injection may be appropriate for configuration. Existing Spring conventions
  are observations and guidance, not formatter rules.

See [the enforcement matrix](ENFORCEMENT.md) for the difference between a style
requirement, a formatter capability, and a manual convention.
