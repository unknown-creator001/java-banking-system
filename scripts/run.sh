#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/.."
mkdir -p out/main
find src/main/java -name '*.java' > out/main-sources.txt
javac --release 17 -d out/main @out/main-sources.txt
java -cp out/main learning.bank.App
