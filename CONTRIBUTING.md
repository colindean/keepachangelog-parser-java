# Contributing

## _Modus operandi_

1. Develop in test-driven development style: no code accepted without tests.
2. Don't break backwards compatibility.

## Setup

Use devcontainers to get the standard setup.
If you find a problem with or want to improve the devcontainer, please propose a change.

## Releasing

Create an annotated tag locally with `version="1.2.3"; git tag -a -m "${version}: Title" ${version}`
then push the tag to GitHub with `git push --tags`.
Only then can you [create a release](https://github.com/colindean/keepachangelog-parser-java/releases/new).
