#!/usr/bin/env bash
set -e
cd "$(dirname "$0")"

rm -rf out
javac -d out -sourcepath src src/Driver.java
java -cp out Driver