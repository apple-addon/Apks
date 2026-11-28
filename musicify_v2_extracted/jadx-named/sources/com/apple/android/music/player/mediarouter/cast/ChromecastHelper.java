package com.apple.android.music.player.mediarouter.cast;

import android.content.Context;
import com.apple.android.music.AppleMusicApplication;
import je.C19515e;
import je.C19516f;
import p582ce.C10309b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ChromecastHelper {
    private static final String TAG = "ChromecastHelper";

    public static boolean isChromecastEnabled() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
        try {
            boolean z10 = C19515e.f62742d.m25890b(contextM15193a, C19516f.f62743a) == 0;
            if (!z10) {
                return z10;
            }
            if (C10309b.m14779e(contextM15193a).m14783c() != null) {
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }
}
