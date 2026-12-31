![Conzapp Technologies](.github/card.svg)

# Conzapp Technologies

Company website and Android app from a single codebase.

[Live site](https://cztl.in) | [All projects](https://github.com/Kevin-Parekh/) | [LinkedIn](https://www.linkedin.com/in/kevin-parekh-a425013b2/)

## Overview

The Conzapp Technologies LLP website, deployed to cztl.in on Cloudflare Pages and bundled into an Android app.

## Key Features

1. One website folder feeds both web and app
2. Automatic Cloudflare Pages deployment
3. Automatic APK build and release
4. Offline screen, pull to refresh and native link handling

## Tech Stack

`HTML` `CSS` `JavaScript` `Java` `Android` `Cloudflare Pages`

## Skills Learnt

| Area | What this project covers |
| :-- | :-- |
| Mobile | Android WebView app in Java |
| DevOps | GitHub Actions build and release pipeline |
| Hosting | Cloudflare Pages with custom headers and domain |

## Documentation

![Conzapp Technologies](.github/card.svg)

# Conzapp Technologies

Company website and Android app from a single codebase.

[Live site](https://cztl.in) | [All projects](https://github.com/Kevin-Parekh/) | [LinkedIn](https://www.linkedin.com/in/kevin-parekh-a425013b2/)

### Overview

The Conzapp Technologies LLP website, deployed to cztl.in on Cloudflare Pages and bundled into an Android app.

### Key Features

1. One website folder feeds both web and app
2. Automatic Cloudflare Pages deployment
3. Automatic APK build and release
4. Offline screen, pull to refresh and native link handling

### Tech Stack

`HTML` `CSS` `JavaScript` `Java` `Android` `Cloudflare Pages`

### Skills Learnt

| Area | What this project covers |
| :-- | :-- |
| Mobile | Android WebView app in Java |
| DevOps | GitHub Actions build and release pipeline |
| Hosting | Cloudflare Pages with custom headers and domain |

### Documentation

```
website/   Static site for cztl.in (Cloudflare Pages)
android/   Android app (bundles the website/ folder inside the app)
.github/   GitHub Actions: builds the APK automatically
```

#### How updates flow
1. Edit anything in `website/` and push to `main`.
2. Cloudflare Pages auto deploys cztl.in (about 1 minute).
3. GitHub Actions also rebuilds the Android app with the new website inside it. Download the new APK from Releases.
4. Optional, after cztl.in shows this site: set `LIVE_URL` to `https://cztl.in/` in `android/app/build.gradle`. The app then loads the live site, so website edits appear in the app without reinstalling.

#### One time: connect Cloudflare Pages to this repo
1. dash.cloudflare.com > Workers & Pages > Create > Pages > Connect to Git.
2. Select this repo. Branch: main.
3. Framework preset: None. Build command: (leave empty). Build output directory: `website`.
4. Save and Deploy. Then Custom domains > add `cztl.in` and `www.cztl.in`.

#### Android app
1. Actions tab > "Build Android App" > Run workflow (first time), or push a change in `android/`.
2. Releases > latest > download `Conzapp.apk` > install on phone (allow "Install unknown apps").
3. App features: splash screen, pull to refresh, progress bar, back button navigation, offline screen, WhatsApp / call / email links open in their own apps, cztl.in links open in the app.

##### Play Store (later)
1. Create an upload keystore and add signing config in `android/app/build.gradle` (now signed with a debug key, fine for sideloading only).
2. Build an AAB: `gradle -p android bundleRelease`.
3. Add Digital Asset Links at `website/.well-known/assetlinks.json` for verified cztl.in links.

#### Edit
1. Live mode for the app: `android/app/build.gradle` > `LIVE_URL`.
2. App name: `android/app/src/main/res/values/strings.xml`.
3. Phone / WhatsApp on site: search `919427690543`.

### Author

**Kevin Parekh**, I.T engineer and AI trainer, Bhavnagar, Gujarat, India

[GitHub](https://github.com/Kevin-Parekh) | [LinkedIn](https://www.linkedin.com/in/kevin-parekh-a425013b2/) | [TICL Academy](https://academy.ticl.in)

## Author

**Kevin Parekh**, I.T engineer and AI trainer, Bhavnagar, Gujarat, India

[GitHub](https://github.com/Kevin-Parekh) | [LinkedIn](https://www.linkedin.com/in/kevin-parekh-a425013b2/) | [TICL Academy](https://academy.ticl.in)
