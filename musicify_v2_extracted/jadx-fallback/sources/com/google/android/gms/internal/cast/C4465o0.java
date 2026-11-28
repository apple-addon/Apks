package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4465o0 extends android.net.ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.cast.C4488r0 f53223a;

    public C4465o0(com.google.android.gms.internal.cast.C4488r0 r1) {
            r0 = this;
            java.util.Objects.requireNonNull(r1)
            r0.f53223a = r1
            r0.<init>()
            return
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(android.net.Network r1) {
            r0 = this;
            return
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLinkPropertiesChanged(android.net.Network r1, android.net.LinkProperties r2) {
            r0 = this;
            com.google.android.gms.internal.cast.r0 r0 = r0.f53223a
            r0.a(r1, r2)
            return
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(android.net.Network r5) {
            r4 = this;
            com.google.android.gms.internal.cast.r0 r4 = r4.f53223a
            java.lang.Object r0 = r4.f53265h
            monitor-enter(r0)
            ge.b r1 = com.google.android.gms.internal.cast.C4488r0.l     // Catch: java.lang.Throwable -> L1d
            java.lang.String r2 = "the network is lost"
            r3 = 0
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L1d
            r1.a(r2, r3)     // Catch: java.lang.Throwable -> L1d
            java.util.ArrayList r1 = r4.f53262e     // Catch: java.lang.Throwable -> L1d
            boolean r1 = r1.remove(r5)     // Catch: java.lang.Throwable -> L1d
            if (r1 == 0) goto L1f
            java.util.HashMap r1 = r4.f53261d     // Catch: java.lang.Throwable -> L1d
            r1.remove(r5)     // Catch: java.lang.Throwable -> L1d
            goto L1f
        L1d:
            r4 = move-exception
            goto L24
        L1f:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1d
            r4.b()
            return
        L24:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1d
            throw r4
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onUnavailable() {
            r4 = this;
            com.google.android.gms.internal.cast.r0 r4 = r4.f53223a
            java.lang.Object r0 = r4.f53265h
            monitor-enter(r0)
            ge.b r1 = com.google.android.gms.internal.cast.C4488r0.l     // Catch: java.lang.Throwable -> L1e
            java.lang.String r2 = "all networks are unavailable."
            r3 = 0
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L1e
            r1.a(r2, r3)     // Catch: java.lang.Throwable -> L1e
            java.util.HashMap r1 = r4.f53261d     // Catch: java.lang.Throwable -> L1e
            r1.clear()     // Catch: java.lang.Throwable -> L1e
            java.util.ArrayList r1 = r4.f53262e     // Catch: java.lang.Throwable -> L1e
            r1.clear()     // Catch: java.lang.Throwable -> L1e
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1e
            r4.b()
            return
        L1e:
            r4 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1e
            throw r4
    }
}
