# Justedlev Java Style

Follow [the style guide](docs/STYLE-GUIDE.md) and the repository's existing
architectural conventions. If working in a consumer repository, use its pinned
configuration and local instructions instead of assuming every rule applies.

- Use spaces: 4 normal, 8 continuation. Max 120 columns; LF, UTF-8.
- Use end-of-line braces. No blank lines immediately inside class boundaries.
- Keep simple calls and signatures compact; if wrapping, use one item per line
  and close the parentheses on their own line. Wrap long chains vertically.
- Wrap record components one per line when long; always wrap enum constants
  and nonempty array initializers one element per line.
- Always leave a trailing comma in nonempty array initializers. Keep empty arrays compact.
- Use one argument per line in nonempty collection factory calls, even when short.
  Never add trailing commas to Java method calls. Preserve manual breaks in collection factories.
- Keep one blank line between logical member/field groups; related fields stay together.
- Add a blank line between a preceding statement and a subsequent return in the
  same block. Do not insert one just because return is the first statement.
- Use explicit imports, sorted in the configured groups. No wildcard imports.
- Prefer readable, legal local `var`; do not change a variable's intended type.
- Meaningful local abbreviations and `Impl` are permitted. Prefer `@Override`
  immediately before the declaration.
- Do not reorder fields, statements, annotations or methods merely for formatting.
- Do not change unrelated code or introduce dependencies to enforce style.

Before finishing, run the equivalent of:

```sh
mvn spotless:apply
mvn spotless:check checkstyle:check exec:exec@check-return-spacing
mvn verify
```

Run from the Maven root with JDK 21 for the tested checker. Review formatting
diffs; fix remaining policy violations intentionally. Do not claim success if
Maven cannot run. Never suppress a rule simply to make CI pass.
