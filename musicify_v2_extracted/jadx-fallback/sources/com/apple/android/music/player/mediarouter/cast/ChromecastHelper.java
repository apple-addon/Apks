package com.apple.android.music.player.mediarouter.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ChromecastHelper {
    private static final java.lang.String TAG = "ChromecastHelper";

    public ChromecastHelper() {
            r0 = this;
            r0.<init>()
            return
    }

    public static boolean isChromecastEnabled() {
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            r1 = 0
            je.e r2 = p206je.C5158e.f61153d     // Catch: java.lang.Exception -> L23
            int r3 = p206je.C5159f.f61154a     // Catch: java.lang.Exception -> L23
            int r2 = r2.b(r0, r3)     // Catch: java.lang.Exception -> L23
            r3 = 1
            if (r2 != 0) goto L14
            r2 = r3
            goto L15
        L14:
            r2 = r1
        L15:
            if (r2 == 0) goto L22
            ce.b r0 = p060ce.C3202b.e(r0)     // Catch: java.lang.Exception -> L23
            ce.j r0 = r0.c()     // Catch: java.lang.Exception -> L23
            if (r0 == 0) goto L23
            return r3
        L22:
            return r2
        L23:
            return r1
    }
}
