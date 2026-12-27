# Tiger Screensaver

A live 3D jungle with three tigers. Swipe to throw meat and they race to eat it.
It works as a normal app and also as the phone's own screensaver.

App name: **Tiger Screensaver**
Package name: **com.tigerscreensaver.app** (this can never change after your first Google Play upload)

## 1. Put the files on GitHub

1. Make a new, empty repository.
2. Unzip the download, open the `tiger-screensaver` folder, and upload **everything inside it**, not the folder itself.
3. Check that `.github/workflows/build-app.yml` is there. Its folder name starts with a dot, so some phones and computers hide it.
   If it is missing: **Add file > Create new file**, type `.github/workflows/build-app.yml` as the name, and paste in everything from `workflow-copy.txt`.

## 2. Get the test app

1. Open the **Actions** tab. The build starts by itself after the upload. If not, choose **Build app > Run workflow**.
2. When it goes green, open it and download **tiger-screensaver-test-apk**.
3. Unzip it and install the APK on your phone.

## 3. Get the Google Play file

Add these four under **Settings > Secrets and variables > Actions > New repository secret**:

| Secret | What goes in it |
| --- | --- |
| `KEYSTORE_BASE64` | your keystore file, as base64 text |
| `KEYSTORE_PASSWORD` | the keystore password |
| `KEY_ALIAS` | the name (alias) of the key |
| `KEY_PASSWORD` | the key password |

You can use the same keystore as your other apps. If your other workflow uses different secret names, enter the same values under these names.
Run the build again and download **tiger-screensaver-google-play-aab**. The file inside goes to Google Play.
The version number goes up by itself on every build.

Never upload the keystore file itself to GitHub.

## 4. Turn on the screensaver

In the app, tap **Set as phone screensaver** and pick Tiger Screensaver.
Android shows screensavers while the phone is charging or docked. Some phones have no screensaver setting; the app still works there when you open it.
To leave the screensaver, go back or press the power button.

## Google Play pictures and words

Everything is in the `store` folder: icon, feature graphic, four screenshots, `listing.txt` and `privacy.html`.
Before you use `privacy.html`, replace YOUR EMAIL ADDRESS with your contact email.

## Changing things

- The tigers, jungle and controls: `app/src/main/assets/index.html`
- The app name: `app/src/main/res/values/strings.xml`
- The version shown to people: `versionName` in `app/build.gradle`
