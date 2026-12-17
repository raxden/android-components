# Publishing

How the libraries of this repo reach `https://maven.raxdenstudios.com` (a Maven repository on Cloudflare R2).

## How a release works

A release runs on every push to `master` that changes library modules. The workflow is `.github/workflows/ci_publish.yml`.

1. The workflow runs Detekt, the build and the unit tests on the changed modules.
2. It raises the version of each changed module and of the BOM. The PR title sets the size of the bump.
3. It builds signed artifacts and uploads them to R2. The BOM goes last. Then it rebuilds `maven-metadata.xml`.
4. Only after a good upload, it pushes the bump commits and the BOM tag (for example `1.1.3`).
5. It sends the event `update-component-bom` to the android-convention repo with the new BOM version.

Upload uses the shared action `raxden/android-github-actions/publish_maven_r2@master`.

## Bump size from the PR title

| PR title starts with | Bump |
|---|---|
| `[Major]` | major |
| `[Feature]` | minor |
| anything else | patch |

The case of the tag does not matter (`[feature]` works too). The whole word `major` or `minor` anywhere in the title also sets that bump (for example `[Fix] Minor: x`). `[Major]` is checked first, then `[Feature]`. The same rule is used by the `publishDryRun` job of `ci.yml`.

## Rules

- A published version never changes. To fix an artifact, publish a new version.
- If the version already exists in the bucket, the release fails before it uploads anything.
- If a run stops half way and no `.pom` file was uploaded yet, you can run it again.
- Maven Central is not used for new versions. Old versions stay there.

## Run it by hand

Open *Actions*, choose `ci_publish.yml`, then *Run workflow*.

| Input | Meaning |
|---|---|
| `modules` | JSON list such as `[":component:rating"]`, `all`, or empty to detect changes. |
| `module-bump` | `auto`, `none`, `patch`, `minor` or `major`. |
| `bom-bump` | The same options, for the BOM. |
| `bom-module` | BOM module path. Default `:bom`. |

Example: `modules=[":component:rating"]`, `module-bump=none`, `bom-bump=minor`. This publishes the current rating version (if it is not on R2) and a new minor BOM.

`ci_bump.yml` only raises versions by hand. It does not publish.

## Check a publication on your machine

```bash
./gradlew :bom:publishAllPublicationsToStagingRepository
```

The files are written to `build/staging-repo`.

## Secrets and variables used

Set them in the repository settings (Actions). Never write their values in the repo.

| Kind | Name | Used for |
|---|---|---|
| Secret | `CLOUDFLARE_R2_ACCESS_KEY_ID`, `CLOUDFLARE_R2_SECRET_ACCESS_KEY` | Upload to the R2 bucket. |
| Variable | `CLOUDFLARE_R2_ACCOUNT_ID`, `CLOUDFLARE_R2_BUCKET` | R2 endpoint and bucket. |
| Secret | `SIGNING_KEY`, `SIGNING_KEY_ID`, `SIGNING_PASSWORD` | Sign the artifacts. |
| Secret | `SSH_PRIVATE_KEY` | Push the bump commits and the tag. |
| Variable | `CI_GIT_USER_NAME`, `CI_GIT_USER_EMAIL` | Author of the bump commits. |
| Variable and secret | `CI_CONVENTION_REPOSITORY`, `CI_CONVENTION_PAT` | Send `update-component-bom`. |

## See also

- [Root README](../README.md)
- [`.github/workflows/ci_publish.yml`](../.github/workflows/ci_publish.yml)
