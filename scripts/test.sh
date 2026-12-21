#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/.."
mkdir -p out/test
find src/main/java src/test/java -name '*.java' > out/test-sources.txt
javac --release 17 -d out/test @out/test-sources.txt
java -cp out/test learning.bank.ProjectTests
