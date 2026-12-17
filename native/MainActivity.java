package com.jeetoo.ai;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.core.app.ActivityCompat;
import com.getcapacitor.BridgeActivity;

/** Asks for camera and microphone as soon as the app opens. */
public class MainActivity extends BridgeActivity {
    private static final int STARTUP_PERMISSIONS = 7001;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!granted(Manifest.permission.CAMERA) || !granted(Manifest.permission.RECORD_AUDIO)) {
            ActivityCompat.requestPermissions(this,
                new String[] { Manifest.permission.CAMERA, Manifest.permission.RECORD_AUDIO },
                STARTUP_PERMISSIONS);
        }
    }

    @Override
    public void onRequestPermissionsResult(int code, String[] permissions, int[] results) {
        super.onRequestPermissionsResult(code, permissions, results);
        // Reload so the camera starts straight after the user taps Allow.
        if (code == STARTUP_PERMISSIONS && granted(Manifest.permission.CAMERA)) {
            bridge.getWebView().reload();
        }
    }

    private boolean granted(String permission) {
        return ActivityCompat.checkSelfPermission(this, permission) == PackageManager.PERMISSION_GRANTED;
    }
}
