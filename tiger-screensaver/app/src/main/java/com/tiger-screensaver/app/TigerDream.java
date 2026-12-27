package com.tigerscreensaver.app;

import android.service.dreams.DreamService;
import android.view.WindowManager;

/** The phone's real screensaver. Swipe to throw meat, go back or press power to leave. */
public class TigerDream extends DreamService {

    private TigerView tigers;

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setInteractive(true); // so touches throw meat and do not close the screensaver
        setFullscreen(true);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_HARDWARE_ACCELERATED);
        tigers = new TigerView(this, this::finish);
        setContentView(tigers);
        tigers.start();
    }

    @Override
    public void onDreamingStarted() {
        super.onDreamingStarted();
        if (tigers != null) {
            tigers.onResume();
        }
    }

    @Override
    public void onDreamingStopped() {
        if (tigers != null) {
            tigers.onPause();
        }
        super.onDreamingStopped();
    }

    @Override
    public void onDetachedFromWindow() {
        if (tigers != null) {
            tigers.destroy();
            tigers = null;
        }
        super.onDetachedFromWindow();
    }
}
