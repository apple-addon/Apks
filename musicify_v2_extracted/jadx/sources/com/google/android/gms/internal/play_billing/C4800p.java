package com.google.android.gms.internal.play_billing;

import android.os.SystemClock;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4800p extends AbstractC4827w {
    @Override // com.google.android.gms.internal.play_billing.AbstractC4827w
    public final long a() {
        return SystemClock.elapsedRealtime() * 1000000;
    }
}
