# Campus Course & Records Manager (CCRM)
Small Java SE console application skeleton for the CCRM project assignment.

## What is included
- Java source under `src/edu/ccrm/...`
- Sample CSV files in `sample_data/`
- README and USAGE
- Demonstrates OOP, enums, Builder & Singleton patterns, NIO.2 file operations, Streams, lambdas, nested classes, custom exceptions.

## How to compile & run (simple)
From repository root:
```
javac -d out $(find src -name "*.java")
java -cp out edu.ccrm.cli.Main
```

## Notes on originality / plagiarism
- This skeleton was generated to be unique and illustrative. Before submission, expand logic, add screenshots and your real data.
- Cite any external libraries or materials in README acknowledgements if used.

## Minimal demo flow
- Run Main, use the CLI to import CSVs, list students/courses, enroll a student, record a grade, export and backup.

## JDK
- Designed for Java 11+. Uses standard library only.

