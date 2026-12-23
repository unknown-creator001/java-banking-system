# Banking System Simulator

A fictional in-memory banking simulation for practicing validation, exact arithmetic, transaction history, and safe state changes.

**Using IntelliJ IDEA Community Edition?** [Jump to the local setup and run guide](#run-locally-in-intellij-idea-community-edition).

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

## Run locally in IntelliJ IDEA Community Edition

### 1. Open the project and choose a branch

1. Install **IntelliJ IDEA Community Edition**, Git, and a JDK (Java 17 is the tested baseline; use it for the most reproducible experience). In IntelliJ, select **File → Project Structure → Project**, choose a JDK, and set the language level to 17 (or SDK default if it is 17).
2. On the Welcome screen, choose **Get from VCS / Clone Repository** (or **File → New → Project from Version Control**). Paste `https://github.com/unknown-creator001/java-banking-system.git`, select a local directory, and click **Clone**. If already cloned, open the checked-out folder instead.
3. Start on **main** to run the working example. Use the Git branch widget to select `main`, then pull the latest changes. When ready to solve it yourself, select `starter` (or use the Terminal: `git switch starter`), create your own branch with `git switch -c my-learning`, and keep your changes there. If you already have uncommitted work, commit or stash it before switching. TODO methods and failing behavior/tests on starter are intentional.
4. This is a plain Java project without a `pom.xml`. Open the repository folder via **File → Open**. If IntelliJ did not detect a Java module, use **File → New → Module from Existing Sources**, choose the repository root, and import/create the module from existing sources. In the Project panel, right-click `src/main/java` → **Mark Directory as → Sources Root** (blue); right-click `src/test/java` → **Mark Directory as → Test Sources Root** (green). Ensure the module SDK is the project JDK and language level is 17.

### 2. Run from IntelliJ

Use a standard **Application** run configuration, not a Spring Boot-specific configuration. Community Edition supports running the Java entry point and debugging it without an Ultimate license. Open the entry point listed below and click the green triangle next to `public static void main(String[] args)` → **Run**. For a reusable configuration, choose **Run → Edit Configurations → + → Application**, select the listed Main class, the Java 17 SDK, and the module containing that class. Set **Working directory** to the repository root (the folder containing this README). If fields are hidden, use **Modify options**. The **Program arguments** field is for application/CLI arguments, not VM options.

- Main class: `learning.bank.App`
- Program arguments: leave blank
- Environment variables: leave blank.

### 3. Try the program

Use fictional data only. In the Run console type `1` to open demo account `A1` with owner `Example`, `2` to deposit `100.00`, `3` to withdraw `25.00`, `5` to see balance `75.00` and `6` to inspect transactions. Type `0` to exit. No database, web server or real payment system is involved.

### 4. Test and debug

- Open `src/test/java/learning/bank/ProjectTests.java`, click the green triangle beside its `main()` and choose **Run**. These are executable Java tests, **not JUnit**.
- Set a breakpoint in a service method by clicking the gutter beside a line, then choose **Debug** for the App configuration. Enter the same menu command and inspect variables, step over/into methods and resume. Main should pass the behavior checks; starter tests are intentionally incomplete.

### 5. Troubleshooting and cleanup

- **Red packages / no green triangle:** check the JDK, ensure the Java module exists, and mark both source roots as described above. Build → Rebuild Project before retrying.
- **Unexpected TODO / UnsupportedOperationException:** verify the branch. To play with the complete app, run `main`; do not delete or overwrite your learning branch.
- **No console output:** check the Run console; click inside it to type if the program is interactive.
- Close the Run session with the Stop button when finished. 


See also [JetBrains: Run applications](https://www.jetbrains.com/help/idea/running-applications.html) and [Run configuration arguments and environment variables](https://www.jetbrains.com/help/idea/program-arguments-and-environment-variables.html).
