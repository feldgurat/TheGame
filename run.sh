#!/bin/sh
# Собирает и запускает игру. Требуется только JDK (javac + java).
cd "$(dirname "$0")" || exit 1
mkdir -p out
find src -name '*.java' | xargs javac -d out || exit 1
exec java -cp out Game
