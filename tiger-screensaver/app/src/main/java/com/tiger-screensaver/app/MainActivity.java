package com.tigerscreensaver.app;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import android.view.WindowManager;
import android.webkit.JavascriptInterface;
import android.widget.Toast;

/** The app itself: the tigers, full screen, with the screen kept on. */
public class MainActivity extends Activity {

    private TigerView tigers;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            WindowManager.LayoutParams p = getWindow().getAttributes();
            p.layoutInDisplayCutoutMode =
                    WindowManager.LayoutParams.LAYOUT_IN_DISPLAY_CUTOUT_MODE_SHORT_EDGES;
            getWindow().setAttributes(p);
        }
        tigers = new TigerView(this, this::recreate);
        tigers.addJavascriptInterface(new Bridge(), "Android");
        setContentView(tigers);
        tigers.start();
        hideBars();
    }

    /** The page calls this from its "Set as phone screensaver" button. */
    private class Bridge {
        @JavascriptInterface
        public void openScreensaverSettings() {
            runOnUiThread(() -> {
                try {
                    startActivity(new Intent(Settings.ACTION_DREAM_SETTINGS));
                } catch (ActivityNotFoundException | SecurityException e) {
                    Toast.makeText(MainActivity.this, R.string.how_to_set, Toast.LENGTH_LONG).show();
                }
            });
        }
    }

    @SuppressWarnings("deprecation")
    private void hideBars() {
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                        | View.SYSTEM_UI_FLAG_FULLSCREEN
                        | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                        | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                        | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION);
    }

    @Override
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) {
            hideBars();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        tigers.onResume();
    }

    @Override
    protected void onPause() {
        tigers.onPause();
        super.onPause();
    }

    @Override
    protected void onDestroy() {
        tigers.destroy();
        super.onDestroy();
    }
}
