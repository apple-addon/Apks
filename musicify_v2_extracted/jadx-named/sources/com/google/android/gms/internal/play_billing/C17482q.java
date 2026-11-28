package com.google.android.gms.internal.play_billing;

import android.os.SystemClock;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17482q {

    /* JADX INFO: renamed from: a */
    public static final AbstractC17508w f55601a;

    static {
        AbstractC17508w c17477p;
        try {
            SystemClock.elapsedRealtimeNanos();
            c17477p = new C17472o();
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            c17477p = new C17477p();
        }
        f55601a = c17477p;
    }
}
