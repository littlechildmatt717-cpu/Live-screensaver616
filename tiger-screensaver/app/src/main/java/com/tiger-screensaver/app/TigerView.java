package com.tigerscreensaver.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

/** Shows the tigers. Used by both the app and the phone's screensaver. */
@SuppressLint("ViewConstructor")
public class TigerView extends WebView {

    // Only a name for the page, so it can remember day or night. Nothing is loaded from the internet.
    private static final String PAGE = "https://tigers.invalid/";

    @SuppressLint("SetJavaScriptEnabled")
    public TigerView(Context context, Runnable onCrash) {
        super(context);
        setBackgroundColor(Color.rgb(29, 51, 24));
        setOverScrollMode(View.OVER_SCROLL_NEVER);
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);

        WebSettings s = getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setMediaPlaybackRequiresUserGesture(false);
        s.setAllowFileAccess(false);
        s.setAllowContentAccess(false);
        s.setTextZoom(100);

        setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                return true; // the tigers never leave their page
            }

            @Override
            public boolean onRenderProcessGone(WebView view, RenderProcessGoneDetail detail) {
                onCrash.run();
                return true;
            }
        });
    }

    public void start() {
        loadDataWithBaseURL(PAGE, readPage(), "text/html", "UTF-8", null);
    }

    private String readPage() {
        try (InputStream in = getContext().getAssets().open("index.html")) {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            byte[] buffer = new byte[16384];
            int n;
            while ((n = in.read(buffer)) > 0) {
                out.write(buffer, 0, n);
            }
            return new String(out.toByteArray(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new IllegalStateException("index.html is missing from assets", e);
        }
    }
}
