# keepachangelog parser

This library implements a simple parser for [keepachangelog](https://keepachangelog.com)-formatted `CHANGELOG.md` files. Changelogs tracked in this human-readable format become machine-parseable and thus much more usable for fun things like analysis and involving the changelog in the release build process.

This can also parse [Common Changelog](https://common-changelog.org), which is a stricter subset of the keepachangelog format.
However, it does not _validate_ that a changelog is compliant with [Common Changelog's restrictions](https://common-changelog.org/#62-how-is-this-different-from-keep-a-changelog).

[![Javadocs](https://javadoc.io/badge/cx.cad.keepachangelog/changelog-parser.svg)](https://javadoc.io/doc/cx.cad.keepachangelog/changelog-parser)
[![Main branch build status badge](https://github.com/colindean/keepachangelog-parser-java/actions/workflows/gradle.yml/badge.svg?event=push)](https://github.com/colindean/keepachangelog-parser-java/actions/workflows/gradle.yml)

## History and Inspirations

This parser is heavily inspired by [Vandamme](https://github.com/tech-angels/vandamme), a Ruby implementation of a keepachangelog parser.

## Use it

To use this in your project, include the dependency.

For what version to use, see the [releases] or look directly at
[`cx/cad/keepachangelog/changelog-parser` on Maven Central](https://repo1.maven.org/maven2/cx/cad/keepachangelog/changelog-parser/)

### Gradle

#### From Maven Central

```groovy
dependencies {
    implementation: 'cx.cad.keepachangelog:changelog-parser:<look it up!>'
}
```

#### From the repo

If you want to use this library directly from the repo,
add this in `settings.gradle` _in addition to the above_ from Maven Central:

```groovy
sourceControl {
    gitRepository("https://github.com/colindean/keepachangelog-parser-java.git") {
        producesModule("cx.cad.keepachangelog:changelog-parser")
    }
}
```

### Maven

#### From Maven Central

```xml
<dependency>
    <groupId>cx.cad.keepachangelog</groupId>
    <artifactId>changelog-parser</artifactId>
    <version><!--look it up! --></version>
</dependency>
```

#### From the repo via Jitpack

Maven can use [JitPack](https://jitpack.io/) for packaging.
Note that while the dependency coordinates are `com.github.colindean:keepachangelog-parser-java`,
the import path is `cx.cad.keepachangelog`.

```xml
<repository>
    <id>jitpack.io</id>
    <url>https://jitpack.io</url>
</repository>
<dependency>
    <groupId>com.github.colindean</groupId>
    <artifactId>keepachangelog-parser-java</artifactId>
    <version><!--look it up! --></version>
</dependency>
```
