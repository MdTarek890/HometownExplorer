# Build your Android APK without Android Studio (GitHub Actions)

Follow these steps to get a downloadable `.apk` from your project zip.

## 1) Prepare the repo
1. Create a new GitHub repository (public or private).
2. Unzip your project and upload all files to the repository root (make sure `gradlew` is at the root, and `app/` exists).

## 2) Add this workflow
Create the file **.github/workflows/android-ci.yml** in your repo with the following content (already provided as a separate file in this download).

## 3) Run the workflow
- Go to the **Actions** tab in your GitHub repo.
- Enable workflows if asked.
- Click **Android CI (Build Debug APK)** → **Run workflow** (or just push to `main`/`master`).
- Wait until it finishes; you'll see **Artifacts** named `app-debug-apk`.
- Download the artifact: it contains your **app-debug.apk**.

## 4) Preview online (optional)
- Go to https://appetize.io/upload and upload your downloaded APK to run it in the browser.