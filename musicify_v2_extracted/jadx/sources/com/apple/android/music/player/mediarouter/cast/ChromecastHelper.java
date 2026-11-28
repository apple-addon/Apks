package com.apple.android.music.player.mediarouter.cast;

import android.content.Context;
import com.apple.android.music.AppleMusicApplication;
import p060ce.C3202b;
import p206je.C5158e;
import p206je.C5159f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ChromecastHelper {
    private static final String TAG = "ChromecastHelper";

    public static boolean isChromecastEnabled() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        Context contextA = AppleMusicApplication.a.a();
        try {
            boolean z10 = C5158e.f61153d.b(contextA, C5159f.f61154a) == 0;
            if (!z10) {
                return z10;
            }
            if (C3202b.e(contextA).c() != null) {
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }
}
