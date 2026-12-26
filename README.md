# AI OS — Realme 5 Edition

A native Android launcher prototype with a midnight / ice-blue liquid-glass visual direction.

**Target:** Realme 5, Android 10, 4GB RAM  
**Package:** `com.aios.launcher`  
**Initial version:** `0.1.0`

## Current starter features

- Can be selected as the default Home app.
- Native home screen with a dark glass-inspired visual system.
- Installed-app favourites and app library.
- Search installed apps.
- Dedicated AI OS settings screen.
- Shortcuts to selected Android settings pages.
- GitHub Actions debug APK build.

## Important limitations

This is a launcher, not a replacement Android operating system. It does not replace the real Android Settings app, lock screen, System UI, or notification shade. Android 10 does not provide the newer `RenderEffect` backdrop-blur API, so this starter uses translucent gradients, highlights and borders to create a lightweight glass-like appearance. More advanced effects can be added with performance testing.

No root is required. The app does not silently grant permissions or change protected system settings.

## Build APK with GitHub Actions

1. Create a GitHub repository named `AI-OS`.
2. Upload/push all files in this project to the repository's `main` branch.
3. Open the repository's **Actions** tab.
4. Select **Build AI OS APK** and run it, or push a commit to `main`.
5. Open the completed workflow run.
6. Download the `AI-OS-debug` artifact and extract `app-debug.apk`.
7. Transfer the APK to your Realme 5 and install it. Allow installation from the app you use to open the APK if Android asks.

## Termux workflow (phone-only)

Install Git if needed:

```sh
pkg update && pkg upgrade -y
pkg install git gh -y
gh auth login
```

Clone your repository (replace `YOUR_GITHUB_USERNAME`):

```sh
cd ~
gh repo clone YOUR_GITHUB_USERNAME/AI-OS
cd AI-OS
```

Edit source files using a text editor such as `nano`:

```sh
nano app/src/main/java/com/aios/launcher/MainActivity.kt
```

Commit and push:

```sh
git add .
git commit -m "Update AI OS launcher"
git push origin main
```

Then download the new APK from GitHub Actions artifacts.

## Make this the default launcher

1. Install the APK.
2. Press the phone's Home button.
3. Android should show the available Home apps.
4. Choose **AI OS** and select **Always**.

If Android does not show the chooser, open Settings → App Management / Default Apps → Home app and select AI OS. Menu wording varies by Realme UI version.

To return to the original launcher, change the default Home app back in Android settings.

## Roadmap

- 0.1: Launcher foundation and glass-inspired home.
- 0.2: Custom icon pack, favourites and home-screen editing.
- 0.3: Settings customization and theme persistence.
- 0.4: Optional notification companion and control-center shortcuts.
- 1.0: Performance-polished release.

## Development notes

- Android Gradle Plugin 8.7.3
- Gradle 8.9
- Kotlin 2.0.21
- JDK 17
- compileSdk 35
- minSdk 29
- targetSdk 29 for the initial Android 10-focused prototype

The project intentionally builds in GitHub Actions so development can be done from Termux without installing the full Android SDK locally.
