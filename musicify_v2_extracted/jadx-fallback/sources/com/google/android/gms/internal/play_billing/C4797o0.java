package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4797o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.internal.play_billing.C4831x f54151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f54152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile java.util.logging.Logger f54153c;

    public C4797o0(java.lang.Class r2) {
            r1 = this;
            r1.<init>()
            com.google.android.gms.internal.play_billing.x r0 = new com.google.android.gms.internal.play_billing.x
            r0.<init>()
            r1.f54151a = r0
            java.lang.String r2 = r2.getName()
            r1.f54152b = r2
            return
    }

    public final java.util.logging.Logger a() {
            r2 = this;
            java.util.logging.Logger r0 = r2.f54153c
            if (r0 == 0) goto L5
            return r0
        L5:
            com.google.android.gms.internal.play_billing.x r0 = r2.f54151a
            monitor-enter(r0)
            java.util.logging.Logger r1 = r2.f54153c     // Catch: java.lang.Throwable -> Le
            if (r1 == 0) goto L10
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            return r1
        Le:
            r2 = move-exception
            goto L1a
        L10:
            java.lang.String r1 = r2.f54152b     // Catch: java.lang.Throwable -> Le
            java.util.logging.Logger r1 = java.util.logging.Logger.getLogger(r1)     // Catch: java.lang.Throwable -> Le
            r2.f54153c = r1     // Catch: java.lang.Throwable -> Le
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            return r1
        L1a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            throw r2
    }
}
