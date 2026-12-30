# keepachangelog parser

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](http://keepachangelog.com/)
and this project adheres to [Semantic Versioning](http://semver.org/).

## Unreleased

### Added

- ChangelogData, ChangelogSection, and ChangelogEntry now have equality testing and hash codes
- dev: Jacoco for test code coverage analysis

### Fixed

- An entry with several sections outside the recommended names, such as "Dependencies" and "Documentation", no longer loses all but one of them. They follow the recommended sections in alphabetical order.

## 0.1.9 - 2026-12-26

### Changed

- dev: The changelog generated for the concurrent parsing test is now built by a reusable test helper, `SyntheticChangelog`.
- dev: Updates some CI deps

### Fixed

- Items are no longer cut off at the first inline code, link, emphasis or line break. An item keeps its Markdown, like a description does.
- An empty item, or one that is only inline code or a link, no longer fails with a `NullPointerException`. Items without a paragraph, such as empty ones, are skipped.

## 0.1.8 - 2026-12-03

### Fixed

- Parsing on several threads at once no longer fails with a `NumberFormatException` or returns wrong dates. Dates were parsed with one shared `SimpleDateFormat`, which is not thread-safe.
- A section without a bulleted list, such as one written as prose, no longer takes the list of the next section or entry, and no longer fails with a `NullPointerException` in the last entry.
- Numbered lists are read as a section's items, like bulleted lists.

### Added

- A rudimentary comparison suite that runs in a GitHub Action manual workflow (or local) that uses a bunch of tools in other ecosystems to extract changelog data. It's largely intended to compare APIs and the _simplest_ JSON output from each. It _could_ be the start of a JSON schema for representing keepachangelog data when parsed.

## 0.1.7 - 2026-11-29

### Fixed

- dev: Avoid jreleaser creating new tags that are prefixed with v, which semver-git cannot use and breaks when trying

### Changed

- dev: actionlint now in devcontainer
- dev: devcontainer now monitored by Dependabot
- dev: Actions separated by category: test and publish

### Removed

- dev: Dropped Travis CI config

## 0.1.6 - 2026-11-29

### Added

- Confirmed compatibility with Common Changelog (but does not require its strictures)

### Changed

- dev: Migrated to JUnit 6

## 0.1.5 - 2026-11-28

Basically a retag of 0.1.4 while working through semver-git limitations, requiring annotated tags, apparently.

### Added

- Release instructions in CONTRIBUTING.md - semver-git requires annotated tags, which GitHub does not create when creating Releases.

## 0.1.4 - 2026-11-28

### Added

- Versions without a minor or patch number, such as `5.11` or `5`, are accepted and returned as written.
- dev: CI is now GitHub Actions (was Travis in 2017!), and using Dependabot with many, many updates

### Changed

- Include more details about failures when parsing versions with dates.
- dev: Add jsoup dependency for flexmark override
- dev: Using zizmor for GitHub Actions security

### Removed

- Internal packages are no longer included in documentation.
- dev: Disable license checking in build.gradle to avoid sec vuln reports in transitive deps
- Java 17 now earliest supported

### Fixed

- Changelog files are read as UTF-8 regardless of the platform's default encoding, so en and em dashes between the version and date work on Windows.

## 0.1.3 - 2017-06-08

### Added

- Documentation should be available at [Javadoc.io](https://javadoc.io/doc/cx.cad.keepachangelog/changelog-parser)

### Changed

- Signed releases now deployed to Maven Central ([search](https://oss.sonatype.org/#nexus-search;quick~changelog-parser))

## 0.1.2 - 2017-06-08

### Added

- Signed releases

## 0.1.1 - 2017-06-06

This release resolved the deployment problem from 0.1.0. It contains no material
changes beyond that.

## 0.1.0 - 2017-06-06 [YANKED]

This release was yanked because of a deployment problem.

### Added

- Support for "Unreleased" entries
- Support for "[YANKED]" entries
- License file is now in shipped Jar
- Set some Jar manifest attributes
- Significantly more tests to support new features, cleaned up tests for easier
  management of code.
- Documentation

### Changed

- Moved extraction to an internal package

## 0.0.5 - 2017-06-05

### Added

- Initial usable release.
- Parsing any CHANGELOG.md conforming strictly to the standard but omits an
  `Unreleased` entry and does not use the `Yanked` tag should work.

<!-- TEMPLATE

## Major.Minor.Patch - YYYY-MM-DD

### Added

### Changed

### Deprecated

### Removed

### Fixed

### Security

-->
