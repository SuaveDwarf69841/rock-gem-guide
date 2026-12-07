# Rock & Gem Guide – Android app

A dedicated Android app. Everything (176 entries, photos, glossary, prospecting
guide, 68-pin map) is bundled inside the app, so it works **offline in the field**.

Android extras over the web version:
- **GPS**: "Use my location" in My finds, and the ◎ button on the map
- **Google Maps**: every location and map pin opens in the Maps app
- **Camera / gallery**: photograph your Miner's Right or licence into My permits
- **Back button** works through the app's pages
- Your finds, checklist and permits are stored on the phone

## Build the APK – option 1: Android Studio (easiest)
1. Install Android Studio (free) on a Windows, Mac or Linux computer.
2. Unzip this folder, then File → Open → choose the `RockGemGuide` folder.
3. Wait for Gradle sync (it downloads the Android tools the first time).
4. Build → Build App Bundle(s) / APK(s) → Build APK(s).
5. Copy `app/build/outputs/apk/debug/app-debug.apk` to your phone and tap it
   (allow "install unknown apps" for your file manager when asked).

## Build the APK – option 2: GitHub (no software to install)
1. Create a free GitHub account and a new repository.
2. Upload the contents of this folder (keep the `.github` folder).
3. Open the **Actions** tab: the "Build APK" workflow runs automatically.
4. When it finishes, download **RockGemGuide-apk** from the run's Artifacts and
   install it on your phone.

## Updating content
The app's content lives in `app/src/main/assets/www/` (index.html, *.json, img/).
Replace those files with a newer export and rebuild.
