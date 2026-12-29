# Validation

## RC.2 delta

The record, enum and array options and ArrayTrailingComma check were added.
Collection factories stay a manual wrapping convention; regular method call
wrapping is unchanged. The new sample was compiled with Java 17 source/target
and XML/ZIP structure was checked; the external formatter and Checkstyle
remain unexecuted in the authoring environment.

## Completed in the authoring environment

- Parsed all delivered XML and YAML files.
- Verified that the three Maven plugin declarations are identical in the
  standalone POM and the mergeable integration snippet.
- Verified that every Java source in the kit has no tabs and no line above 120.
- Ran ReturnSpacing on all four Java source files in the kit: zero violations.
- Ran 13 regression cases for ReturnSpacing using Java 21. All passed:
  first return; missing separator; correct separator; nested guard; comments
  attached to return; comments without separator; lambda; void return; switch
  statement group; same-line statements; string and comment containing return;
  unresolved third-party import; and malformed syntax.
- Parsed all 39 original Kloudy Java files with ReturnSpacing. Exactly three
  missing separators; source syntax parsed successfully without dependencies.
- Compiled all three illustrative Java sources using the available JDK compiler
  API with `-source 17 -target 17`. Successful, with a warning about the missing
  Java 17 system modules path; the environment did not support `--release 17`.
  This verifies syntax/target compilation, not Java 17 API compatibility.

## Not completed

The authoring environment has no Maven executable and could not reach Maven
Central. Eclipse JDT, Spotless, Checkstyle and native IntelliJ were not executed.
XML is well-formed, not proven runtime-compatible with every referenced engine.
The original Kloudy application was not reformatted, compiled or tested.

The tool versions are fixed reference versions rather than latest-version
claims. Host JDK 21 is recommended for the candidate. Java 17 remains the
consumer project's language/bytecode target.

## Release acceptance checklist

1. Install a full JDK 21 and Maven 3.9+.
2. Run `mvn spotless:apply` in a clean checkout of the kit, then inspect the diff.
3. Run `mvn spotless:check checkstyle:check exec:exec@check-return-spacing`.
4. Run `mvn verify`. Run the bundled validate-kit workflow; it copies the sample
   sources into a temporary project, applies the formatter twice and compares outputs.
5. Apply the profiles to a separate Kloudy migration branch and inspect changes,
   specifically nested calls, annotated declarations, record components, method
   chains, array initializers and try-with-resources.
6. Confirm the IDEA native scheme imports correctly. Check Spotless convergence
   after editing and reformatting in IDEA.
7. Run the actual application tests. Once reviewed, promote the release
   candidate to 1.0.0 and optionally publish a versioned config package.
