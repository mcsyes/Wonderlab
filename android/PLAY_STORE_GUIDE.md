# Wonder Lab: from this folder to Google Play

This folder is a complete Android Studio project. The app shows Wonder Lab full screen, works with no internet, and reads answers aloud with the phone's own voice. It runs on phones and tablets with Android 8.0 or newer and targets Android 16 (API level 36), which Google Play requires for new apps.

## What's in the folder

| Path | What it is |
|---|---|
| `app/src/main/assets/www/` | The Wonder Lab app itself (86 questions, fonts, licences) |
| `app/src/main/java/.../MainActivity.java` | The Android screen that shows it and provides "Read to me" |
| `app/build.gradle.kts` | App ID, version number, Android versions |
| `store/` | Everything for the Play Store page: icon, feature graphic, screenshots, listing text, privacy policy |

## Step 1. Build the app (about 20 minutes the first time)

1. Install **Android Studio** (free) from developer.android.com/studio.
2. Open Android Studio, choose **Open**, and pick this `WonderLab-Android` folder. Wait while it downloads what it needs ("Gradle sync"). If it offers to upgrade the Android Gradle Plugin, accept.
3. Open `app/build.gradle.kts` and change `applicationId = "com.example.wonderlab"` to your own permanent ID, for example `ca.yourcompany.wonderlab`. It must be unique on Google Play and can never be changed after your first upload. Google Play rejects IDs that start with `com.example`. Then press **Sync Now**.
4. Try it: plug in an Android phone with USB debugging on (or create an emulator in Device Manager) and press the green **Run** button.
5. Build the upload file: **Build > Generate Signed App Bundle or APK > Android App Bundle**.
   - Choose **Create new** key store. Save the `.jks` file and both passwords somewhere safe (password manager plus a backup). You need them for every future update.
   - Choose the **release** build. Android Studio creates `app/release/app-release.aab`. That `.aab` file is what you upload.

## Step 2. Set up Google Play Console

1. Sign up at play.google.com/console (one-time registration fee).
   - **Personal account:** if it was created after 13 November 2023, you must run a closed test with at least 12 testers, opted in for 14 days in a row, before you can publish to everyone (Step 4).
   - **Organization account:** for a registered business. It needs a D-U-N-S number and business verification, but skips the 12-tester rule.
2. **Create app:** name "Wonder Lab", default language English, App, Free.
3. Put `store/privacy-policy.html` on a public web page (your website, or a free page such as Google Sites). Fill in the bracketed blanks first. Copy its web address.

## Step 3. Fill in "App content" (Policy > App content)

| Section | What to choose |
|---|---|
| Privacy policy | The web address from Step 2.3 |
| Ads | No, the app doesn't contain ads |
| App access | All functionality is available without special access |
| Content rating | Complete the questionnaire. Category: Education. Answer No to violence, fear, language and so on |
| Target audience | Tick the children's age groups you want (for example 5 and under, 6–8, 9–12, 13–15). This puts the app under Google Play's **Families policy**, which this app is built to meet: no ads, no data collection, child-appropriate content, no outside links |
| Data safety | Does your app collect or share user data? **No**. Is all data encrypted in transit? Not applicable (no data leaves the device) |
| Advertising ID | No |
| Government, financial, health, news apps | No |

## Step 4. Store listing and testing

1. **Grow > Store presence > Main store listing:** paste the text from `store/listing.txt`, then upload:
   - App icon: `store/app-icon-512.png`
   - Feature graphic: `store/feature-graphic-1024x500.png`
   - Phone screenshots: the 4 files in `store/screenshots-phone/`
   - Tablet screenshots: `store/screenshots-tablet/` (use them for both 7-inch and 10-inch)
2. **Test and release > Testing > Closed testing:** create a track, upload `app-release.aab`, and add at least 12 testers (their Google account emails, or a Google Group). Accept **Play App Signing** when asked.
3. Send testers the opt-in link. They must join, install the app from Google Play (not from a file you send) and stay opted in for **14 days in a row**. Ask them to open it now and then.
4. After 14 days, apply for production access on the Dashboard and answer the questions about your test. Once approved, create a **Production** release with the same `.aab` and send it for review. Reviews for children's apps can take several days.

## Updating the app later

1. In `app/build.gradle.kts`, raise `versionCode` by 1 (and `versionName`, for example "1.1").
2. Generate a new signed bundle with the **same key store**, and upload it as a new release.

## About "Ask your own question"

The online Wonder Lab lets children ask any question and uses Claude to build a new animated lesson. The phone app leaves this out on purpose: it has no internet access and collects nothing, which keeps Google Play's Families and Data safety answers simple. Adding it to the app would need your own server and AI account (an AI key must never be put inside the app), an in-app way to report AI answers (Google Play requires one), an updated privacy policy and data-safety form, and a careful check of children's privacy laws.

Questions that children add in the online version can still be put into the app: `app/src/main/assets/www/community.js` holds them. Ask Claude to refresh that file from the online Wonder Lab, then publish an update as above.
