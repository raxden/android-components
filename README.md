# Android Components

Reusable UI components for the RaxdenStudios Android apps. Each component is a small library built with Jetpack Compose, Koin and Kotlin coroutines.

[![CI](https://github.com/raxden/android-components/actions/workflows/ci.yml/badge.svg)](https://github.com/raxden/android-components/actions/workflows/ci.yml)
[![Publish](https://github.com/raxden/android-components/actions/workflows/ci_publish.yml/badge.svg)](https://github.com/raxden/android-components/actions/workflows/ci_publish.yml)
[![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](https://opensource.org/licenses/Apache-2.0)

## Components

| Module | Artifact | What it does |
|---|---|---|
| [`:component:permission`](component/permission/README.md) | `component-permission` | Asks for a runtime permission and shows an explanation dialog when needed. |
| [`:component:rating`](component/rating/README.md) | `component-rating` | Shows a bottom sheet that asks the user to rate the app. |
| [`:bom`](bom/README.md) | `component-bom` | Bill of materials. Keeps the component versions compatible. |

All artifacts use the group `com.raxdenstudios`.

## Requirements

- Min SDK 28, target SDK 36 (see `gradle/libraries.versions.toml`).
- Java 17 and Kotlin 2.3.
- The components depend on the RaxdenStudios `platform-*` and `commons-*` libraries. Your app must include them too.

## Add the dependency

First, add our Maven repository in `settings.gradle.kts`:

```kotlin
dependencyResolutionManagement {
    repositories {
        maven("https://maven.raxdenstudios.com") {
            name = "raxdenstudios"
            content { includeGroup("com.raxdenstudios") }
        }
        google()
        mavenCentral()
    }
}
```

Older versions are also on Maven Central, so keep `mavenCentral()`.

Then add the BOM and the components in the module's `build.gradle.kts`:

```kotlin
dependencies {
    implementation(platform("com.raxdenstudios:component-bom:<version>"))
    implementation("com.raxdenstudios:component-permission")
    implementation("com.raxdenstudios:component-rating")
}
```

Without the BOM, give each artifact its own version.

## Build and test

```bash
./gradlew build
./gradlew test
```

Detekt rules are in `config/detekt/detekt.yml`.

## Publishing

Every merge to `master` that changes a library publishes a new version to `https://maven.raxdenstudios.com`. See [Publishing](docs/publishing.md).

## Other folders

- `build-logic/` and `.github/workflows/README.md` are synced from the shared convention repo. Do not edit them here.
- `config/` holds the Detekt rules and helper scripts.

## License

Apache License 2.0. See [LICENSE.txt](LICENSE.txt).
