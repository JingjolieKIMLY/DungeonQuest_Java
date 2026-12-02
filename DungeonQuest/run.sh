#!/usr/bin/env bash
cd "$(dirname "$0")" || exit 1
javac *.java || { echo "Compilation failed."; exit 1; }
java DungeonQuest
