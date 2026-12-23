slf4j-android-logger  [![Build](https://github.com/PSDev/slf4j-android-logger/actions/workflows/build.yml/badge.svg)](https://github.com/PSDev/slf4j-android-logger/actions/workflows/build.yml) [![Maven Central](https://img.shields.io/maven-central/v/de.psdev.slf4j-android-logger/slf4j-android-logger)](https://central.sonatype.com/artifact/de.psdev.slf4j-android-logger/slf4j-android-logger)
==============

This library is based on the official slf4j-android implementation but with some differences.
It does not use the classname as the log tag but instead appends it after the message. It also appends the line number and current thread.
Configuration of the log tag is done through a properties file (`logger.properties`).

Configuration
-------------

Create a `logger.properties` file in the classpath and configure it.

### Available properties:

**Name:** `de.psdev.slf4j.android.logger.logTag`  
**Description:** The log tag to use when logging to Androids logger. Maximum 23 chars!

**Name:** `de.psdev.slf4j.android.logger.defaultLogLevel`  
**Values:** `TRACE`|`DEBUG`|`INFO`|`WARN`|`ERROR`

**Example**:
```properties
de.psdev.slf4j.android.logger.logTag=MyAwesomeApp
de.psdev.slf4j.android.logger.defaultLogLevel=DEBUG
```

Compatibility
-------------

| slf4j-android-logger | SLF4J | Android          | Packaging |
|----------------------|-------|------------------|-----------|
| 2.x                  | 2.0.x | 7.0+ (API 24)    | AAR       |
| 1.x                  | 1.7.x | any              | JAR       |

The versions cannot be mixed: SLF4J 2 ignores version 1.x of this library, and SLF4J 1.7 ignores version 2.x.

Download
--------

```kotlin
dependencies {
    implementation("de.psdev.slf4j-android-logger:slf4j-android-logger:2.0.0")
}
```

Building
--------

`./gradlew build` needs JDK 21 and an Android SDK. The `sample` app is minified by R8 and shows that the library works in a release build.

To release, set `VERSION_NAME` in `gradle.properties` and run `./gradlew publishToMavenCentral`. This needs a GPG key and
a [Central Portal](https://central.sonatype.com) token in `mavenCentralUsername` and `mavenCentralPassword`.

Credits
-------

This library is based upon the official slf4j-android implementation.

Contributors
------------

Thank you to all the contributors of this project, namely:

- [Philip Aston](https://github.com/PSDev/slf4j-android-logger/commits?author=philipa)

License
-------

    Copyright 2013-2016 Philip Schiffer

    Licensed under the Apache License, Version 2.0 (the "License");
    you may not use this file except in compliance with the License.
    You may obtain a copy of the License at

       http://www.apache.org/licenses/LICENSE-2.0

    Unless required by applicable law or agreed to in writing, software
    distributed under the License is distributed on an "AS IS" BASIS,
    WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    See the License for the specific language governing permissions and
    limitations under the License.

