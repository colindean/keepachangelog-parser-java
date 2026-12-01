> [!WARNING]
> ~~Might be~~ slop.

# Comparison with other tools in other ecosystems

| Ecosystem | Library | Install command | CLI note |
|---|---|---|---|
| Ruby | [`keepachangelog`](https://rubygems.org/gems/keepachangelog) | `gem install keepachangelog` | Can convert a Keep a Changelog Markdown file to JSON. |
| Rust | [`philiprehberger-changelog`](https://crates.io/crates/philiprehberger-changelog) | `cargo add philiprehberger-changelog` | — |
| Python | [`keepachangelog`](https://pypi.org/project/keepachangelog/) | `python -m pip install keepachangelog` | — |
| Python | [`parse-changelog`](https://pypi.org/project/parse-changelog/) | `python -m pip install parse-changelog` | CLI can convert a Keep a Changelog Markdown file to JSON. |
| Node | [`@osteele/changelog-parser`](https://www.npmjs.com/package/@osteele/changelog-parser) | `npm install @osteele/changelog-parser` | — |
| Go | [`github.com/git-pkgs/changelog`](https://pkg.go.dev/github.com/git-pkgs/changelog) | `go get github.com/git-pkgs/changelog` | — |
| Java | [`cx.cad.keepachangelog:changelog-parser`](https://search.maven.org/artifact/cx.cad.keepachangelog/changelog-parser) | `gradle run` | — |
| C# / .NET | [`KeepAChangelog.IO`](https://www.nuget.org/packages/KeepAChangelog.IO) | `dotnet add package KeepAChangelog.IO` | — |

## Minimal examples

Each directory contains the smallest runnable example for its library. Each
program accepts a changelog path argument. The Makefile's `CHANGELOG_FILE`
defaults to [`CHANGELOG.md`](CHANGELOG.md), and can be overridden, for example
with `make ruby CHANGELOG_FILE=/path/to/CHANGELOG.md`. Make targets save JSON
under `output/`.

| Library | Directory | Install | Run |
|---|---|---|---|
| Ruby `keepachangelog` | [`ruby/`](ruby/) | `bundle install` | `sh run.sh ../CHANGELOG.md` |
| Rust `philiprehberger-changelog` | [`rust/`](rust/) | `cargo fetch` | `cargo run --quiet -- ../CHANGELOG.md` |
| Python `keepachangelog` | [`python/keepachangelog/`](python/keepachangelog/) | `python3 -m pip install -r requirements.txt` | `python3 main.py ../../CHANGELOG.md` |
| Python `parse-changelog` | [`python/parse-changelog/`](python/parse-changelog/) | `python3 -m pip install -r requirements.txt` | `sh run.sh ../../CHANGELOG.md` |
| Node `@osteele/changelog-parser` | [`node/`](node/) | `npm install` | `node index.js ../CHANGELOG.md` |
| Go `github.com/git-pkgs/changelog` | [`go/`](go/) | `go mod tidy` | `go run . ../CHANGELOG.md` |
| Java `changelog-parser` | [`java/`](java/) | `../../gradlew dependencies` | `../../gradlew -q run --args=\"../../CHANGELOG.md\"` |
| C# `KeepAChangelog.IO` | [`dotnet/`](dotnet/) | `dotnet restore` | `dotnet run --no-restore -- ../../CHANGELOG.md` |

The Python Make targets create or reuse `$HOME/.cache/python/venv`, activate
it, and install the requirements before running each example. `python3-venv`
is included in [`apt.txt`](apt.txt) for systems that package it separately.

The Ruby and Python `parse-changelog` examples use their JSON-capable CLIs
directly. The remaining examples call the package API and serialize its parsed
result. The output schemas are the ones provided by each library (or a small
JSON representation of its API where it has no JSON serializer).

From this directory, run an individual example with `make ruby`, `make rust`,
`make python-keepachangelog`, `make python-parse-changelog`, `make node`,
`make go`, `make java`, or `make dotnet`. `make all` runs every example sequentially.
The Ruby target stores Bundler gems and cache under `$HOME/.cache/bundler/`;
override `BUNDLE_PATH` or `BUNDLE_CACHE_PATH` if needed.
`make install-system-deps` installs the packages in [`apt.txt`](apt.txt) and
.NET via snap; it requires `sudo` privileges.

The targets write to `output/` using these names: `ruby_keepachangelog.json`,
`rust_philiprehberger-changelog.json`, `python_keepachangelog.json`,
`python_parse-changelog.json`, `node_osteele-changelog-parser.json`,
`go_changelog.json`, `java_changelog-parser.json`, and
`dotnet_keepachangelog-io.json`.
