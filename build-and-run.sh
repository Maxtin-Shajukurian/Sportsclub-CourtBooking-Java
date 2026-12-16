#!/usr/bin/env bash
# Builds and runs the TUS Court Booking demo. Requires JDK 27 on PATH.
# Primitive patterns (JEP 530 / 532) are a preview feature, so --enable-preview is needed twice.
set -e
cd "$(dirname "$0")"

javac -version
rm -rf out

javac --enable-preview --release 27 -d out src/club/*.java
java --enable-preview -cp out club.Main
