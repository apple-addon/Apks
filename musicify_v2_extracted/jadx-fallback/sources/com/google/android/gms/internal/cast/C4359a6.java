package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.a6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4359a6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.C4354a1 f53059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f53060b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile java.util.logging.Logger f53061c;

    public C4359a6() {
            r1 = this;
            r1.<init>()
            com.google.android.gms.internal.cast.a1 r0 = new com.google.android.gms.internal.cast.a1
            r0.<init>()
            r1.f53059a = r0
            java.lang.Class<com.google.android.gms.internal.cast.K5> r0 = com.google.android.gms.internal.cast.K5.class
            java.lang.String r0 = r0.getName()
            r1.f53060b = r0
            return
    }

    public final java.util.logging.Logger a() {
            r2 = this;
            java.util.logging.Logger r0 = r2.f53061c
            if (r0 == 0) goto L5
            return r0
        L5:
            com.google.android.gms.internal.cast.a1 r0 = r2.f53059a
            monitor-enter(r0)
            java.util.logging.Logger r1 = r2.f53061c     // Catch: java.lang.Throwable -> Le
            if (r1 == 0) goto L10
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            return r1
        Le:
            r2 = move-exception
            goto L1a
        L10:
            java.lang.String r1 = r2.f53060b     // Catch: java.lang.Throwable -> Le
            java.util.logging.Logger r1 = java.util.logging.Logger.getLogger(r1)     // Catch: java.lang.Throwable -> Le
            r2.f53061c = r1     // Catch: java.lang.Throwable -> Le
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            return r1
        L1a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            throw r2
    }
}
