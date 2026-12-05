# Reframe 9:16 (Android)

Turns a wide 16:9 video into a vertical 9:16 video. The frame follows whoever is
speaking and the main action, with smooth camera moves. It runs fully on the phone,
with no internet, no account and no API key.

## Get the APK (built by GitHub, free)

1. Create a new repository on github.com and upload everything in this folder
   (keep the `.github` folder; it holds the build script).
2. Open the **Actions** tab. The **Build APK** job starts on its own
   (or press **Run workflow**). It takes about 3 to 5 minutes.
3. Open the finished run, scroll to **Artifacts**, download **Reframe-9x16-apk**,
   and unzip it to get `Reframe-9x16.apk`.
4. Copy it to your phone, tap it, and allow installs from that app when asked.

## Using it

1. Tap the video area and choose a video.
2. Tap **Analyze video**.
3. Check the shots. Change any shot to *Fit whole frame* (good for title cards)
   or lock it left, centre or right.
4. Tap **Export 9:16 video**, then **Save video**.
   It goes to `Movies/Reframe` and shows in your Gallery.

Keep the app open while it works; export takes as long as the video.

## Files

- `app/src/main/assets/index.html` – the whole app (face models are inside it)
- `app/src/main/assets/face-api.js` – open-source face detection (MIT licence)
- `app/src/main/java/.../MainActivity.java` – the WebView, video picker, screen-on
- `app/src/main/java/.../SaveBridge.java` – saves the video to the Gallery
