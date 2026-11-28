package com.google.android.gms.internal.play_billing;

import android.os.SystemClock;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4804q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AbstractC4827w f54156a;

    static {
        AbstractC4827w c4800p;
        try {
            SystemClock.elapsedRealtimeNanos();
            c4800p = new C4796o();
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            c4800p = new C4800p();
        }
        f54156a = c4800p;
    }
}
