package com.mulhimfy.cliffbound;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.google.android.gms.games.PlayGamesSdk;

/**
 * Starts Google Play Games Services v2 (which signs the player in automatically) when the first
 * screen of this process opens, not when the process starts: a process woken in the background for
 * a reminder alarm or a reboot never needs it, and Play Games' own start-up provider is removed in
 * the manifest. Registered before the activity's onCreate, so the SDK still sees the game start.
 */
public class CliffboundApp extends Application {

    private boolean gamesStarted;

    @Override
    public void onCreate() {
        super.onCreate();
        registerActivityLifecycleCallbacks(new ActivityLifecycleCallbacks() {
            @Override
            public void onActivityPreCreated(Activity activity, Bundle state) {
                startGames(this);
            }

            @Override
            public void onActivityCreated(Activity activity, Bundle state) {
                startGames(this);
            }

            @Override
            public void onActivityStarted(Activity activity) {}

            @Override
            public void onActivityResumed(Activity activity) {}

            @Override
            public void onActivityPaused(Activity activity) {}

            @Override
            public void onActivityStopped(Activity activity) {}

            @Override
            public void onActivitySaveInstanceState(Activity activity, Bundle state) {}

            @Override
            public void onActivityDestroyed(Activity activity) {}
        });
    }

    private void startGames(ActivityLifecycleCallbacks once) {
        if (gamesStarted) return;
        gamesStarted = true;
        unregisterActivityLifecycleCallbacks(once);
        PlayGamesSdk.initialize(this);
    }
}
