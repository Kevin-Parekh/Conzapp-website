# Conzapp Technologies LLP: website + Android app

```
website/   Static site for cztl.in (Cloudflare Pages)
android/   Android app (loads https://cztl.in live)
.github/   GitHub Actions: builds the APK automatically
```

## How updates flow
1. Edit anything in `website/` and push to `main`.
2. Cloudflare Pages auto deploys cztl.in (about 1 minute).
3. The Android app loads cztl.in live, so the app shows the new content on next open. No new APK or Play Store update needed.
4. Only changes in `android/` (icon, app name, behaviour) trigger a new APK build. Download it from the repo's Releases page.

## One time: connect Cloudflare Pages to this repo
1. dash.cloudflare.com > Workers & Pages > Create > Pages > Connect to Git.
2. Select this repo. Branch: main.
3. Framework preset: None. Build command: (leave empty). Build output directory: `website`.
4. Save and Deploy. Then Custom domains > add `cztl.in` and `www.cztl.in`.

## Android app
1. Actions tab > "Build Android App" > Run workflow (first time), or push a change in `android/`.
2. Releases > latest > download `Conzapp.apk` > install on phone (allow "Install unknown apps").
3. App features: splash screen, pull to refresh, progress bar, back button navigation, offline screen, WhatsApp / call / email links open in their own apps, cztl.in links open in the app.

### Play Store (later)
1. Create an upload keystore and add signing config in `android/app/build.gradle` (now signed with a debug key, fine for sideloading only).
2. Build an AAB: `gradle -p android bundleRelease`.
3. Add Digital Asset Links at `website/.well-known/assetlinks.json` for verified cztl.in links.

## Edit
1. Website URL used by the app: `android/app/build.gradle` > `SITE_URL`.
2. App name: `android/app/src/main/res/values/strings.xml`.
3. Phone / WhatsApp on site: search `919427690543`.
