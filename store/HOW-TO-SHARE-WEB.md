# Sharing Wonder Lab with testers (installable web app)

This folder is Wonder Lab as an installable web app. Put it on any free website host and send testers the link. They can install it on Android phones and tablets, iPhones and iPads, and it works offline after the first visit.

## 1. Put the folder online (about 10 minutes, free)

**Option A: GitHub Pages**
1. Sign in (or sign up free) at github.com and create a new repository, for example `wonderlab`. It must be **Public** for free Pages hosting.
2. On the repository page choose **Add file > Upload files**, and drag in **everything inside** this folder (index.html, sw.js, manifest.webmanifest, community.js and the fonts, icons and licenses folders). Press **Commit changes**.
3. Go to **Settings > Pages**. Under "Build and deployment", choose **Deploy from a branch**, branch **main**, folder **/ (root)**, then **Save**.
4. After a minute or two your link appears there, like `https://your-username.github.io/wonderlab/`.

**Option B: Netlify**
1. Sign up free at netlify.com.
2. Open app.netlify.com/drop and drag this whole folder onto the page.
3. Netlify gives you a link straight away. You can rename it in Site settings.

Any host that serves files over **https** works. Opening index.html straight from a computer's files will show the app, but it can't be installed that way.

## 2. Send testers this message

> Hi! Please help me test Wonder Lab, an app that explains everyday how/why/what questions to kids with animations.
>
> Open this link: [your link]
>
> **Android (phone or tablet):** open it in Chrome. Tap **Install** when the bar appears, or tap the ⋮ menu > **Add to Home screen** / **Install app**.
> **iPhone or iPad:** open it in **Safari**. Tap the **Share** button > **Add to Home Screen** > **Add**.
>
> Then open Wonder Lab from your home screen. It works without internet after the first visit.

## 3. What to ask testers

- Which ages tried it, and which age level did you pick?
- Did any animation look broken, cut off or confusing? Which question?
- Did any explanation feel too hard or too easy for the age level?
- Did Read to me work, and was the voice clear?
- Did the Try it sliders make sense without help?
- Which questions did the kids enjoy most? Which did they skip?
- What questions did they ask that aren't in the app yet?
- Phone or tablet model, and Android or iOS version.

## Updating

Upload the changed files to the same place. Testers get the new version the next time they open the app with internet. If something looks stale, close and reopen the app.

## Notes

- This version is the same as the Google Play app: 86 animated questions, three age levels, Try it sliders, quiz stars, topic stories and Read to me. The "Ask your own question" box is left out, because it needs Claude.
- No ads and no accounts. Nothing typed or chosen leaves the device; progress is saved only on that device.
