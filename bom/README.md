# Components BOM

A bill of materials (BOM) is a list of versions. It makes sure all components work together. This page covers the `:bom` module.

- Artifact: `com.raxdenstudios:component-bom`
- Content: `component-permission` and `component-rating`
- The version is in `bom/version.properties`. It is raised on every release.

## Use it

```kotlin
dependencies {
    implementation(platform("com.raxdenstudios:component-bom:<version>"))
    implementation("com.raxdenstudios:component-permission")
    implementation("com.raxdenstudios:component-rating")
}
```

Add the Maven repository first. See the [root README](../README.md#add-the-dependency).

## Add a new component

Add a line in `bom/build.gradle.kts`, inside `constraints`:

```kotlin
api(projects.component.myComponent)
```

## See also

- [Root README](../README.md)
- [Publishing](../docs/publishing.md)
