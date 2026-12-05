package com.reframe.app;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Base64;
import android.webkit.JavascriptInterface;

import java.io.OutputStream;

/**
 * Lets the page save the finished video into the phone's Movies/Reframe folder,
 * where it shows up in the Gallery. No storage permission is needed (Android 10+).
 * The page sends the file in base64 chunks: begin() → chunk()… → finish().
 */
public class SaveBridge {

    private final Context ctx;
    private Uri uri;
    private OutputStream out;
    private String name;

    SaveBridge(Context ctx) {
        this.ctx = ctx.getApplicationContext();
    }

    @JavascriptInterface
    public synchronized boolean begin(String fileName, String mime) {
        abort();
        try {
            name = fileName;
            ContentValues v = new ContentValues();
            v.put(MediaStore.Video.Media.DISPLAY_NAME, fileName);
            v.put(MediaStore.Video.Media.MIME_TYPE, mime == null || mime.isEmpty() ? "video/mp4" : mime);
            v.put(MediaStore.Video.Media.RELATIVE_PATH, Environment.DIRECTORY_MOVIES + "/Reframe");
            v.put(MediaStore.Video.Media.IS_PENDING, 1);
            ContentResolver cr = ctx.getContentResolver();
            uri = cr.insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, v);
            if (uri == null) return false;
            out = cr.openOutputStream(uri);
            return out != null;
        } catch (Exception e) {
            abort();
            return false;
        }
    }

    @JavascriptInterface
    public synchronized boolean chunk(String base64) {
        if (out == null) return false;
        try {
            out.write(Base64.decode(base64, Base64.DEFAULT));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @JavascriptInterface
    public synchronized String finish() {
        try {
            if (out != null) out.close();
            out = null;
            if (uri != null) {
                ContentValues v = new ContentValues();
                v.put(MediaStore.Video.Media.IS_PENDING, 0);
                ctx.getContentResolver().update(uri, v, null, null);
            }
            uri = null;
            return "Movies/Reframe/" + name;
        } catch (Exception e) {
            abort();
            return "error: " + e.getMessage();
        }
    }

    @JavascriptInterface
    public synchronized void abort() {
        try { if (out != null) out.close(); } catch (Exception ignored) { }
        out = null;
        if (uri != null) {
            try { ctx.getContentResolver().delete(uri, null, null); } catch (Exception ignored) { }
            uri = null;
        }
    }
}
