# Banking System Simulator

A fictional in-memory banking simulation for practicing validation, exact arithmetic, transaction history, and safe state changes.

## Starter branch

You are viewing the practice version. Incomplete service methods contain TODOs. Read the learning guide and create your own learning branch; the reference version remains on main.

## Start here

This is a hands-on beginner project, not a production service. Use the **starter** branch to implement it yourself; **main** contains the completed reference implementation. Read [LEARNING.md](LEARNING.md) first and work through the milestones in order. The starter compiles and contains intentional TODOs; its tests will fail until the corresponding behavior is implemented.

### Requirements

- JDK 17 or newer: check with java -version and javac -version.
- Git and a text editor or Java IDE. No Maven, external dependencies, or server required.

Clone and begin:

    git clone https://github.com/unknown-creator001/java-banking-system.git
    cd java-banking-system
    git switch starter
    git switch -c my-learning

On macOS/Linux (or Git Bash on Windows):

    bash scripts/run.sh
    bash scripts/test.sh

On Windows PowerShell, compile and run from the project root:

    $files = Get-ChildItem src/main/java -Recurse -Filter *.java | ForEach-Object FullName
    New-Item -ItemType Directory -Force out/main | Out-Null
    javac --release 17 -d out/main $files
    java -cp out/main learning.bank.App

To run tests in PowerShell:

    $files = Get-ChildItem src/main/java,src/test/java -Recurse -Filter *.java | ForEach-Object FullName
    New-Item -ItemType Directory -Force out/test | Out-Null
    javac --release 17 -d out/test $files
    java -cp out/test learning.bank.ProjectTests

You can view the complete solution on GitHub's main branch without changing your local work.

## Structure

- src/main/java — interactive CLI, domain types and business logic
- src/test/java — executable behavior checks with no external libraries
- scripts — compile/run and test helpers
- LEARNING.md — step-by-step requirements, exercises and review checklist

Data lives in memory and is reset on exit. Use fake/sample data only. See the learning guide for deliberate limitations and extension tasks.
