#!/bin/sh
set -eu
cd "$(dirname "$0")/.."
out=$(mktemp -d "${TMPDIR:-/tmp}/java-smoke.XXXXXX")
trap 'rm -f "$out/Main.class" "$out/Discount.class"; rmdir "$out"' EXIT
javac --release 11 -d "$out" Main.java
result=$(java -cp "$out" Main)
printf '%s\n' "$result"
printf '%s\n' "$result" | grep -Fxq 'After Discount: 160.0'
printf '%s\n' "$result" | awk '/^Final Price: / && $3 > 175.999 && $3 < 176.001 {ok=1} END {exit !ok}'
