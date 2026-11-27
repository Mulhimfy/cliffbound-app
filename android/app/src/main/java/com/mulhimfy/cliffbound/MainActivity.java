package com.mulhimfy.cliffbound;

import android.graphics.Color;
import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.activity.SystemBarStyle;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {

    @Override
    public void onCreate(Bundle savedInstanceState) {
        // the app's own native plugins, registered before the bridge starts
        registerPlugin(RemindersPlugin.class);
        registerPlugin(PlayGamesPlugin.class);
        super.onCreate(savedInstanceState);
        // Edge to edge on every Android version, as Android 15+ already does: the game draws behind the
        // (hidden) system bars and the camera cutout, and Capacitor's SystemBars hands the insets to the
        // page's CSS (--safe-area-inset-*). Light icons: the game is dark.
        EdgeToEdge.enable(this, SystemBarStyle.dark(Color.TRANSPARENT), SystemBarStyle.dark(Color.TRANSPARENT));
    }
}
