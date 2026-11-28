package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.i2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4618i2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.C4632k2 f53781a = null;

    static {
            java.lang.Class<com.google.android.gms.internal.measurement.j2> r0 = com.google.android.gms.internal.measurement.C4625j2.class
            monitor-enter(r0)
            com.google.android.gms.internal.measurement.k2 r1 = com.google.android.gms.internal.measurement.C4625j2.f53784b     // Catch: java.lang.Throwable -> L22
            if (r1 != 0) goto L24
            com.google.android.gms.internal.measurement.k2 r1 = new com.google.android.gms.internal.measurement.k2     // Catch: java.lang.Throwable -> L22
            r1.<init>()     // Catch: java.lang.Throwable -> L22
            java.lang.Class<com.google.android.gms.internal.measurement.j2> r2 = com.google.android.gms.internal.measurement.C4625j2.class
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L22
            com.google.android.gms.internal.measurement.k2 r3 = com.google.android.gms.internal.measurement.C4625j2.f53784b     // Catch: java.lang.Throwable -> L1f
            if (r3 != 0) goto L17
            com.google.android.gms.internal.measurement.C4625j2.f53784b = r1     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L22
            goto L24
        L17:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L1f
            java.lang.String r3 = "init() already called"
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L1f
            throw r1     // Catch: java.lang.Throwable -> L1f
        L1f:
            r1 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1f
            throw r1     // Catch: java.lang.Throwable -> L22
        L22:
            r1 = move-exception
            goto L2a
        L24:
            com.google.android.gms.internal.measurement.k2 r1 = com.google.android.gms.internal.measurement.C4625j2.f53784b     // Catch: java.lang.Throwable -> L22
            monitor-exit(r0)
            com.google.android.gms.internal.measurement.C4618i2.f53781a = r1
            return
        L2a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L22
            throw r1
    }
}
