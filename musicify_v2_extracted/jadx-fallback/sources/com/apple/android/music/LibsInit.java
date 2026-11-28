package com.apple.android.music;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class LibsInit {
    private static final java.lang.String TAG = "LibsInit";

    static {
            java.lang.String r0 = "c++_shared"
            java.lang.System.loadLibrary(r0)     // Catch: java.lang.Exception -> L2e
            java.lang.String r0 = "corefoundationlite"
            java.lang.System.loadLibrary(r0)     // Catch: java.lang.Exception -> L2e
            java.lang.String r0 = "mediaplatform"
            java.lang.System.loadLibrary(r0)     // Catch: java.lang.Exception -> L2e
            java.lang.String r0 = "CoreADI"
            java.lang.System.loadLibrary(r0)     // Catch: java.lang.Exception -> L2e
            java.lang.String r0 = "CoreFP"
            java.lang.System.loadLibrary(r0)     // Catch: java.lang.Exception -> L2e
            java.lang.String r0 = "CoreLSKD"
            java.lang.System.loadLibrary(r0)     // Catch: java.lang.Exception -> L2e
            java.lang.String r0 = "daapkit"
            java.lang.System.loadLibrary(r0)     // Catch: java.lang.Exception -> L2e
            java.lang.String r0 = "medialibrarycore"
            java.lang.System.loadLibrary(r0)     // Catch: java.lang.Exception -> L2e
            java.lang.String r0 = "androidappmusic"
            java.lang.System.loadLibrary(r0)     // Catch: java.lang.Exception -> L2e
            return
        L2e:
            r0 = move-exception
            android.util.Log.getStackTraceString(r0)
            return
    }

    public LibsInit() {
            r0 = this;
            r0.<init>()
            return
    }

    public static com.apple.android.music.LibsInit getInstance() {
            r0 = 0
            return r0
    }
}
