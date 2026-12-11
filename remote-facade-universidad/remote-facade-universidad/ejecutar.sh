#!/bin/sh
set -e
rm -rf out
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -Dstdout.encoding=UTF-8 -cp out universidad.PruebasFachada
echo
java -Dstdout.encoding=UTF-8 -cp out universidad.Main
