package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class CallableC4727y0 implements java.util.concurrent.Callable {
    @Override // java.util.concurrent.Callable
    public final java.lang.Object call() {
            r4 = this;
            com.google.android.gms.internal.measurement.e6 r4 = new com.google.android.gms.internal.measurement.e6
            java.lang.String r0 = "internal.platform"
            r4.<init>(r0)
            java.util.HashMap r0 = r4.f53815b
            com.google.android.gms.internal.measurement.c r1 = new com.google.android.gms.internal.measurement.c
            java.lang.String r2 = "getVersion"
            r3 = 0
            r1.<init>(r2, r3)
            r0.put(r2, r1)
            return r4
    }
}
