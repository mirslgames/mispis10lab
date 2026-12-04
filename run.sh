#!/usr/bin/env bash
set -e
cd "$(dirname "$0")"
mkdir -p build
javac -encoding UTF-8 -d build Laboratory10/UniversitySystemJ/*.java
java -Dfile.encoding=UTF-8 -cp build Main
