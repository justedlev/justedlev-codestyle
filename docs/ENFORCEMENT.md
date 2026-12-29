# Enforcement matrix

| Rule | Authority | Status |
| --- | --- | --- |
| Spaces / 4 indent / 8 continuation | Spotless Eclipse + EditorConfig + IDEA | Configured; tab ban also checked by Checkstyle |
| UTF-8, LF, final newline | EditorConfig, Git, Spotless | Configured |
| 120 max including imports | Checkstyle LineLength | Configured, strict; formatter may leave unbreakable lines |
| End-of-line braces | Eclipse + IDEA | Configured |
| Class boundary blank lines | Eclipse negative blank-line limits + IDEA | Configured; actual engine validation pending |
| Keep logical field groups | Eclipse preserves up to one manual blank; IDEA | Human decides group boundaries |
| One item per wrapped line, closing parenthesis separate | Eclipse + IDEA | Configured approximation; test nested calls, records, annotations |
| Records, enum constants, array elements | Eclipse + IDEA | Configured; records wrap if long, enums and arrays always wrap |
| Trailing comma in nonempty arrays | Checkstyle ArrayTrailingComma | Configured; no automatic insertion promised |
| Collection factory arguments on separate lines | Review + preserved manual line breaks | Not distinguishable from ordinary calls by standard format settings |
| Long chains vertical | Eclipse selector wrapping + IDEA | Configured approximation |
| Import order | Spotless importOrder + IDEA | Configured; no source reordering beyond imports |
| No wildcard imports | Checkstyle AvoidStarImport | Ordinary + static imports forbidden |
| Blank separator before non-initial return | JDK AST checker JDS001 | Executed and regression-tested |
| Readable var | Documentation / review | Subjective; not automatically rewritten or forced |
| Override last, intentional naming | Documentation / review | Observed preference, not a build error |
| Logical boundaries | Review | Cannot be inferred from syntax reliably |

**Single authority:** Spotless is the canonical formatter. Checkstyle owns the
hard validation rules, and the small AST checker owns return separation. IDEA is
a convenience profile rather than an independently authoritative formatter.

The two IDE/CI formatting engines are not guaranteed to be byte-identical.
Run Spotless locally to resolve discrepancies. The profile deliberately retains
some manually chosen line breaks rather than resetting all readable layouts.

No static-analysis tool (PMD, SpotBugs, etc.) is bundled here: those concern
correctness, not the approved formatting profile. Add them independently.
