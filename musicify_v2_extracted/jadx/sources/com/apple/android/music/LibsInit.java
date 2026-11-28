package com.apple.android.music;

import android.util.Log;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class LibsInit {
    private static final String TAG = "LibsInit";

    static {
        try {
            System.loadLibrary("c++_shared");
            System.loadLibrary("corefoundationlite");
            System.loadLibrary("mediaplatform");
            System.loadLibrary("CoreADI");
            System.loadLibrary("CoreFP");
            System.loadLibrary("CoreLSKD");
            System.loadLibrary("daapkit");
            System.loadLibrary("medialibrarycore");
            System.loadLibrary("androidappmusic");
        } catch (Exception e10) {
            Log.getStackTraceString(e10);
        }
    }

    public static LibsInit getInstance() {
        return null;
    }
}
