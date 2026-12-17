# Release preparation — not published

Proposed repo: `prat89/Widgetify-Patches` (verify ownership, availability and casing). The RC source metadata uses this proposed URL. Keep the repository private or local until all acceptance gates pass and the owner approves publication. Never upload the full 17-patch development tree, original APK/XAPK, private screenshots, keys or diagnostics.

## Build & release automation
Use the current official template: https://github.com/MorpheApp/morphe-patches-template . Its release workflow uses semantic-release to produce the bundle manifest, patch list, changelog and signing assets. Do not manually fabricate those generated files. This RC is a standalone local-build tree; the upstream release workflow is not installed or run here.

When creating the private repository from the template, retain its wrapper scripts, npm config and release workflow, and integrate the public source/config. Check the plugin version and JDK before running. Disable release triggers during staging (or use a non-release branch), and verify the public bundle locally first. Preserve the template's license/notice terms where applicable. The current local build renames the MPP to `Widgetify-Patches-${version}.mpp`; adjust the template's release asset glob, bundle download URL template and attestation subject path to this exact name, and verify signature naming as well. Run semantic-release dry-run before enabling a real release. Never manually publish an asset with an incorrect manifest URL. The semantic-release version is assigned by the official workflow; confirm it before approving the stable release (desired 1.0.0).

## Signing
On a trusted machine with Gradle installed, from the project root run `gradle generateSigningKey` (or the template's `./gradlew generateSigningKey`). Keep a dedicated key for Widgetify. Commit only `morphe-signing.pub` and put the contents of `morphe-signing.key` into the GitHub Actions secret `MORPHE_SIGNING_KEY`. Back up the private key securely outside the repository; do not send it in chat, do not add it to the ZIP. Verify the signature and actual manifest via Morphe before releasing. This is separate from the APK signing certificate on the user's phone.

## Release gates
- [x] Public source inventory only 8 patches and 6 extension modules; direct references to removed RemoteViews trace code fixed.
- [x] Five targeted JVM suites passed against the RC source.
- [ ] Full Kotlin/Android build, actual MPP inspection, independent patch/install tests and device acceptance.
- [ ] Owner approves licensing; review source and asset provenance, upstream notices, final public branding and repository metadata.
- [ ] Add anonymized screenshots and social preview; confirm claims reflect actual tested Android versions.
- [ ] Integrate upstream workflow, signing key, actual release manifest, signature and asset/checksum verification. No automatic public release until approved.

Reference: https://github.com/MorpheApp/morphe-patches-template/blob/main/.releaserc and https://github.com/MorpheApp/morphe-patches-template/blob/main/.github/workflows/release.yml .

## Private staging
Run `bash tools/stage_private_repo.sh` from this extracted publication package using your authenticated GitHub CLI. The script checks the public scope and account, then creates a new private repository and pushes a single staging commit. It refuses to reuse an existing Git repository. It does not install workflows, generate a signing key, change visibility or publish releases. Integrate the upstream workflow after reviewing its current contents; the official template must remain the basis of automated releases.
