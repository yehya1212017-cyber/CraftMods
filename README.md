# CraftMods Android starter

A first native Android prototype built with Kotlin and Jetpack Compose.

## Included in this prototype
- Dark Minecraft-inspired green theme
- English/Arabic text toggle
- Bedrock / Java filters
- Search by mod name or category
- Favorites (temporary, stored only while the app is open)
- External download-page buttons
- GitHub Actions workflow to build a debug APK

## Build from an Android phone
1. Create a GitHub account and a new empty repository named `CraftMods`.
2. Open the repository in GitHub Codespaces (browser) or another cloud development environment.
3. Upload and extract this ZIP in the repository root, so `settings.gradle.kts`, `build.gradle.kts`, and the `app` folder are at the root.
4. Commit the files to the `main` branch.
5. Open the repository's Actions tab and run **Build CraftMods APK** (or wait for the push build).
6. Open the completed workflow run, download the `CraftMods-debug-apk` artifact, extract it, and install `app-debug.apk`.

## Important prototype notes
- The mod entries are sample placeholders pointing to general mod catalog pages, not verified individual mod files.
- Favorites are not yet saved between app launches.
- Login, registration, cloud database, and the secure admin dashboard are planned next and require Firebase project setup.
- Do not publish this prototype as a production mod directory until each listing, source, version, permission, and download link has been reviewed.
