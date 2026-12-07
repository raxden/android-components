# Android Components

[![CI](https://github.com/raxden/android-components/actions/workflows/ci.yml/badge.svg)](https://github.com/raxden/android-components/actions/workflows/ci.yml)
[![Publish](https://github.com/raxden/android-components/actions/workflows/ci_publish.yml/badge.svg)](https://github.com/raxden/android-components/actions/workflows/ci_publish.yml)
[![codecov](https://codecov.io/gh/raxden/android-components/branch/master/graph/badge.svg)](https://codecov.io/gh/raxden/android-components)
[![Maven Central](https://img.shields.io/maven-central/v/com.raxdenstudios/components-bom.svg?label=Maven%20Central)](https://central.sonatype.com/artifact/com.raxdenstudios/components-bom)
[![API](https://img.shields.io/badge/API-24%2B-brightgreen.svg?style=flat)](https://android-arsenal.com/api?level=24)
[![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](https://opensource.org/licenses/Apache-2.0)

A collection of opinionated Android component libraries providing reusable UI components for modern Android app development.

## 📋 Overview

Android Components is a multi-module library that provides a curated set of reusable UI components built on top of Jetpack Compose, Kotlin Coroutines, and Koin. It is designed to be consumed as a BOM so all modules stay version-compatible.

## 📚 Modules

### Component modules

| Artifact ID | Description | Dependencies | Latest Version |
|---|---|---|---|
| `components-bom` | Bill of Materials — manages all module versions | - | [![Maven Central](https://img.shields.io/maven-central/v/com.raxdenstudios/components-bom.svg?label=version)](https://central.sonatype.com/artifact/com.raxdenstudios/components-bom) |
| `component-permission` | Permission request component with dialog integration | platform-core, platform-ui, platform-device | [![Maven Central](https://img.shields.io/maven-central/v/com.raxdenstudios/component-permission.svg?label=version)](https://central.sonatype.com/artifact/com.raxdenstudios/component-permission) |
| `component-rating` | Rating dialog component with state persistence | platform-core, platform-ui | [![Maven Central](https://img.shields.io/maven-central/v/com.raxdenstudios/component-rating.svg?label=version)](https://central.sonatype.com/artifact/com.raxdenstudios/component-rating) |

### Platform dependencies

These components require the following platform modules to be included separately:

| Artifact ID | Description | Latest Version |
|---|---|---|
| `platform-core` | Core utilities, DI setup, Room, and Compose base | [![Maven Central](https://img.shields.io/maven-central/v/com.raxdenstudios/platform-core.svg?label=version)](https://central.sonatype.com/artifact/com.raxdenstudios/platform-core) |
| `platform-ui` | Jetpack Compose UI components and navigation utilities | [![Maven Central](https://img.shields.io/maven-central/v/com.raxdenstudios/platform-ui.svg?label=version)](https://central.sonatype.com/artifact/com.raxdenstudios/platform-ui) |
| `platform-device` | Device-level abstractions (location, Firebase, permissions) | [![Maven Central](https://img.shields.io/maven-central/v/com.raxdenstudios/platform-device.svg?label=version)](https://central.sonatype.com/artifact/com.raxdenstudios/platform-device) |

## 🚀 Getting Started

### Requirements

- **Min SDK**: 24 (Android 7.0)
- **Target SDK**: 35 (Android 15)
- **Kotlin**: 2.0+
- **Java**: 17

### Installation

#### Using BOM (recommended)

```kotlin
dependencies {
    // Platform dependencies (required)
    implementation(platform("com.raxdenstudios:platform-bom:<latest-version>"))
    implementation("com.raxdenstudios:platform-core")
    implementation("com.raxdenstudios:platform-ui")
    implementation("com.raxdenstudios:platform-device")

    // Components
    implementation(platform("com.raxdenstudios:components-bom:<latest-version>"))
    implementation("com.raxdenstudios:component-permission")
    implementation("com.raxdenstudios:component-rating")
}
```

#### Individual modules (without BOM)

```kotlin
dependencies {
    // Platform dependencies (required)
    implementation("com.raxdenstudios:platform-core:<version>")
    implementation("com.raxdenstudios:platform-ui:<version>")
    implementation("com.raxdenstudios:platform-device:<version>")

    // Components
    implementation("com.raxdenstudios:component-permission:<version>")
    implementation("com.raxdenstudios:component-rating:<version>")
}
```

## 📦 Publishing and using the libraries

Artifacts are published to our own Maven repository, `https://maven.raxdenstudios.com` (Cloudflare R2). Add it to the consumer's `settings.gradle.kts`:

```kotlin
dependencyResolutionManagement {
    repositories {
        // RaxdenStudios libraries are published to our own Maven repo (Cloudflare R2).
        // Maven Central stays as a fallback for versions published there before the migration.
        maven("https://maven.raxdenstudios.com") {
            name = "raxdenstudios"
            content { includeGroup("com.raxdenstudios") }
        }
        google()
        mavenCentral()
    }
}
```

- Published versions are immutable: a version is never overwritten, a fix ships as a new version.
- Older versions remain available on Maven Central (see the badges above).
- To check a publication locally, run `./gradlew <module>:publishAllPublicationsToStagingRepository` (for example `./gradlew :bom:publishAllPublicationsToStagingRepository`). The artifacts are written to `build/staging-repo`.

## 🧪 Testing

Run unit tests:

```bash
./gradlew test
```

Generate JaCoCo coverage reports:

```bash
./gradlew jacocoTestReport
```

## ⚙️ CI/CD

| Workflow | Trigger | Description |
|---|---|---|
| `ci.yml` | Pull Request | Runs checkstyle, build, and unit tests, plus a dry run of the Maven R2 publication (changed modules + BOM) |
| `ci_publish.yml` | Push to `master`, manual | One release per run: bumps module and BOM versions, publishes to `maven.raxdenstudios.com`, then pushes the bumps and the BOM tag |
| `ci_bump.yml` | Manual | Bumps module versions manually |
| `ci_reports.yml` | Push to `master` | Generates and uploads coverage reports to Codecov |

See [`config/`](config/) for the GitHub secrets and variables required to run these workflows.

### Releases (Maven repo on Cloudflare R2)

Libraries are published to `https://maven.raxdenstudios.com` (Cloudflare R2) by the shared action
`raxden/android-github-actions/publish_maven_r2@master`. Maven Central is no longer used for new versions.

GitHub secrets and variables used by `ci_publish.yml`:

| Kind | Name | Used for |
|---|---|---|
| Secret | `CLOUDFLARE_R2_ACCESS_KEY_ID`, `CLOUDFLARE_R2_SECRET_ACCESS_KEY` | R2 API token (Object Read & Write, scoped to the bucket) |
| Variable | `CLOUDFLARE_R2_ACCOUNT_ID`, `CLOUDFLARE_R2_BUCKET` | R2 S3 endpoint and bucket (`raxdenstudios-maven`) |
| Secret | `SIGNING_KEY`, `SIGNING_KEY_ID`, `SIGNING_PASSWORD` | GPG signing of the artifacts |
| Secret | `SSH_PRIVATE_KEY` | Deploy key used to push the bump commits and the tag |
| Variable | `CI_GIT_USER_NAME`, `CI_GIT_USER_EMAIL` | Author of the bump commits |
| Variable / secret | `CI_CONVENTION_REPOSITORY` / `CI_CONVENTION_PAT` | `repository_dispatch` (`update-component-bom`) to android-convention |

How a release works (one per merge to `master` that changes library modules, modules and BOM together):

1. Checkstyle, build and unit tests run on the changed modules.
2. The `release` job bumps the changed modules and the BOM locally. The bump type comes from the PR title
   (`[Major]` major, `[Feature]` minor, anything else patch; e.g. `[Feature] Minor: ...` bumps the minor).
3. The signed artifacts are built into a staging repo and uploaded to R2, the BOM last, and `maven-metadata.xml` is regenerated.
4. Only after a successful publication, the bump commits and the BOM tag (bare version, e.g. `3.1.0`) are pushed
   atomically, so `master` never carries bumped versions that were not published.
5. `update-component-bom` is sent to android-convention with the new BOM version.

Published versions are immutable: if a version already exists in the bucket the release fails before uploading anything.
To fix a published artifact, ship a new version. A run that died half way (no `.pom` uploaded yet for a version) can simply be re-run.

Republish or recover with *Run workflow* on `ci_publish.yml`:

| Input | Description |
|---|---|
| `modules` | JSON array of modules to publish (e.g. `[":component:rating"]`), `all`, or empty for auto-detect |
| `module-bump` | `auto` (from the title of the last commit/PR), `none` (publish the current version), `patch`, `minor`, `major` |
| `bom-bump` | Same for the BOM |
| `bom-module` | BOM module path (default `:bom`) |

Example: `modules=[":component:rating"]`, `module-bump=none`, `bom-bump=minor` publishes that module at its current version
(if it is not on R2 yet) plus a new minor version of the BOM.

## 📄 License

```
Copyright 2015 Ángel Gómez

Licensed under the Apache License, Version 2.0 (the "License");
you may not use this file except in compliance with the License.
You may obtain a copy of the License at

    http://www.apache.org/licenses/LICENSE-2.0

Unless required by applicable law or agreed to in writing, software
distributed under the License is distributed on an "AS IS" BASIS,
WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
See the License for the specific language governing permissions and
limitations under the License.
```
