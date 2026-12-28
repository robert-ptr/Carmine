#!/usr/bin/env bash
# Updates .gold file content with the current test output.
# GoldTestBase creates a missing .gold file from the output, so this script
# deletes the given .gold file(s) and re-runs the tests to regenerate them.
# Usage: scripts/update-gold.sh [path/to/file.gold]   (no argument = all .gold files)
set -uo pipefail
cd "$(dirname "$0")/.."

if [ $# -gt 0 ]; then
    [ -f "$1" ] || { echo "No such gold file: $1" >&2; exit 1; }
    rm -f "$1" "$1.new"
    echo "Regenerating $1"
else
    find test/resources \( -name "*.gold" -o -name "*.gold.new" \) -delete
    echo "Regenerating all gold files"
fi
