# SimpleAndroidApp with GitHub Actions CI

A minimal Android application pre-configured with a GitHub Actions workflow that automatically builds a debug APK whenever code is pushed to any branch.

## Quick Setup Steps

1. Extract this ZIP archive.
2. Open a terminal inside the extracted folder.
3. Run:
   ```bash
   git init
   git add .
   git commit -m "Initial Android app and CI pipeline"
   git branch -M main
   git remote add origin https://github.com/YOUR_USERNAME/YOUR_REPO.git
   git push -u origin main
   ```
4. Open the **Actions** tab in your GitHub repository to monitor the build and download `simple-android-app-debug` under **Artifacts**.
#BrowserStack POC - CI/CD trigger test
