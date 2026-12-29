# Justedlev Java Style

A personal Java formatting and review standard derived from Kloudy and refined
with Justedlev's approved preferences.

**Release candidate:** 1.0.0-rc.2. Java source level 17+; use a full JDK 21 for
the formatting/checking tools. Actual Eclipse/Spotless and Checkstyle execution
must be confirmed on a connected development machine before publishing v1.0.0.

## Contents

- `style.yaml` — tool-neutral standard.
- `docs/STYLE-GUIDE.md` — normative human-readable rules.
- `config/eclipse/formatter.xml` — Spotless/Eclipse JDT profile.
- `config/intellij/codestyle.xml` — IntelliJ IDEA importable scheme.
- `config/checkstyle/checkstyle.xml` — strict line length, tabs, wildcard policy and trailing array commas.
- `tools/ReturnSpacing.java` — public JDK AST checker, no dependencies.
- `integration/maven-pom-snippet.xml` — mergeable configuration.
- `.github/workflows/` — style gate and regression workflow.
- `examples/` — illustrative source, not a tested golden formatter output.

## Quick start in the standalone kit

Install JDK 21 and Maven 3.9+. Run from this directory:

```sh
mvn -B -ntp spotless:apply
mvn -B -ntp spotless:check checkstyle:check exec:exec@check-return-spacing
mvn -B -ntp verify
```

Commands work in PowerShell as well. The first download needs Maven Central and
Eclipse p2 repository access. Formatting modifies files in place; use a clean
Git working tree and review changes. The checks do not fix code automatically.

## Integrate into Kloudy (or another Maven project)

Do not replace the existing Spring Boot parent POM.

1. Copy `.editorconfig`, `config/eclipse/`, `config/checkstyle/` and
   `tools/ReturnSpacing.java` into the project's root at the same relative locations.
   Merge, rather than replace, existing `.gitattributes` and `AGENTS.md`.
2. From `integration/maven-pom-snippet.xml` merge the property
   `justedlev.style.root` and the three plugin declarations into the existing
   `<properties>` and `<build><plugins>` sections. Do not copy the sample POM's
   project coordinates. Do not create duplicate sections.
3. Use JDK 21 to run the formatter and Maven; keep Kloudy's Java 17 language
   target unchanged. Run from the root. For a multi-module consumer, keep all
   config under the Maven root and inherit the same plugins; customize source
   directories in Spotless if they differ from Maven's conventional layout.
4. In IntelliJ, expand the five existing wildcard imports via Optimize Imports
   (after importing this style scheme), review them, and run Spotless.
5. Fix remaining line length and return spacing violations manually. Review each
   change and run the normal project tests.
6. Add the workflow from `.github/workflows/java-style.yml` or use the
   caller example after publishing this kit. Make the resulting job a required
   check through your GitHub ruleset.

```powershell
.\mvnw.cmd spotless:apply
.\mvnw.cmd spotless:check checkstyle:check exec:exec@check-return-spacing
.\mvnw.cmd verify
```

In a Spring project, `verify` runs the application's normal build and tests in
addition to style checks. Direct style goals do not execute the full lifecycle,
although they may resolve project dependencies.

## IntelliJ IDEA

Settings → Editor → Code Style → Java → scheme gear → Import Scheme →
IntelliJ IDEA code style XML. Choose `config/intellij/codestyle.xml`, select the
scheme and use the project scheme. For team sharing, save/export the project
scheme under `.idea/codeStyles` rather than sharing every local IDEA setting.
Adjust the consumer's ignore rules if needed to track only that directory.

Enable EditorConfig support. Native IntelliJ formatting can disagree with JDT;
the canonical check is `spotless:check`. Consider disabling automatic IDEA
reformat-on-save if it repeatedly disagrees with the Maven formatter. Optimize
Imports is still useful for converting wildcard imports to explicit ones.

## Centralization

Start with one reviewed, tagged repository and vendor the small config files
into consumers. This is intentionally simpler than a Maven parent and does not
conflict with Spring Boot's parent. A future step is publishing a versioned
configuration JAR or Maven extension and a separate custom Checkstyle rule.
Once a release tag exists, the reusable workflow checks out the caller's code;
it expects the caller to have the matching style configs and plugin executions.
See `integration/caller-workflow.example.yml`. Pin a reviewed tag or commit SHA in consumers.

## Validation

```sh
python3 tools/test_return_spacing.py
java tools/ReturnSpacing.java src/main/java src/test/java
```

The JDK checker reads source using javac's parser without resolving external
types. Exit codes: 0 clean; 1 rule violations; 2 malformed source/invalid usage.
Absent standard source roots are skipped to support empty Maven modules.

See [validation notes](docs/VALIDATION.md) and the
[Kloudy migration audit](docs/KLOUDY-AUDIT.md).

## Reference documentation

- https://github.com/diffplug/spotless/tree/main/plugin-maven
- https://help.eclipse.org/latest/topic/org.eclipse.jdt.doc.isv/reference/api/org/eclipse/jdt/core/formatter/DefaultCodeFormatterConstants.html
- https://www.jetbrains.com/help/idea/code-style-java.html
- https://checkstyle.org/checks/sizes/linelength.html
- https://checkstyle.org/checks/imports/avoidstarimport.html
- https://maven.apache.org/plugins/maven-checkstyle-plugin/examples/upgrading-checkstyle.html

## License

Released under the [MIT License](LICENSE).
