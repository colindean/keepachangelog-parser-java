#!/usr/bin/env sh
set -eu

input_file="${1:?Usage: sh run.sh <changelog-file>}"
cd "$(dirname "$0")"
parse-changelog --changelog "$input_file"
