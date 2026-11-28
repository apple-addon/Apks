package p158h6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@android.annotation.SuppressLint({"MissingPermission"})
public final class h implements p158h6.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.net.ConnectivityManager f59079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p276n6.l f59080b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p158h6.g f59081c;

    public h(android.net.ConnectivityManager r2, p276n6.l r3) {
            r1 = this;
            r1.<init>()
            r1.f59079a = r2
            r1.f59080b = r3
            h6.g r3 = new h6.g
            r3.<init>(r1)
            r1.f59081c = r3
            android.net.NetworkRequest$Builder r1 = new android.net.NetworkRequest$Builder
            r1.<init>()
            r0 = 12
            android.net.NetworkRequest$Builder r1 = r1.addCapability(r0)
            android.net.NetworkRequest r1 = r1.build()
            r2.registerNetworkCallback(r1, r3)
            return
    }

    public static final void a(p158h6.h r7, android.net.Network r8, boolean r9) {
            android.net.ConnectivityManager r0 = r7.f59079a
            android.net.Network[] r0 = r0.getAllNetworks()
            int r1 = r0.length
            r2 = 0
            r3 = r2
        L9:
            if (r3 >= r1) goto L30
            r4 = r0[r3]
            boolean r5 = kotlin.jvm.internal.l.c(r4, r8)
            r6 = 1
            if (r5 == 0) goto L16
            r4 = r9
            goto L29
        L16:
            android.net.ConnectivityManager r5 = r7.f59079a
            android.net.NetworkCapabilities r4 = r5.getNetworkCapabilities(r4)
            if (r4 == 0) goto L28
            r5 = 12
            boolean r4 = r4.hasCapability(r5)
            if (r4 == 0) goto L28
            r4 = r6
            goto L29
        L28:
            r4 = r2
        L29:
            if (r4 == 0) goto L2d
            r2 = r6
            goto L30
        L2d:
            int r3 = r3 + 1
            goto L9
        L30:
            n6.l r7 = r7.f59080b
            monitor-enter(r7)
            java.lang.ref.WeakReference<X5.n> r8 = r7.f65756a     // Catch: java.lang.Throwable -> L49
            java.lang.Object r8 = r8.get()     // Catch: java.lang.Throwable -> L49
            X5.n r8 = (X5.n) r8     // Catch: java.lang.Throwable -> L49
            r9 = 0
            if (r8 == 0) goto L55
            D1.v r8 = r8.f25838e     // Catch: java.lang.Throwable -> L49
            if (r8 == 0) goto L51
            java.lang.String r0 = "NetworkObserver"
            if (r2 == 0) goto L4b
            java.lang.String r1 = "ONLINE"
            goto L4d
        L49:
            r8 = move-exception
            goto L5c
        L4b:
            java.lang.String r1 = "OFFLINE"
        L4d:
            r3 = 4
            r8.h(r0, r3, r1, r9)     // Catch: java.lang.Throwable -> L49
        L51:
            r7.f65760e = r2     // Catch: java.lang.Throwable -> L49
            kotlin.Unit r9 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L49
        L55:
            if (r9 != 0) goto L5a
            r7.b()     // Catch: java.lang.Throwable -> L49
        L5a:
            monitor-exit(r7)
            return
        L5c:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L49
            throw r8
    }

    @Override // p158h6.f
    public final boolean b() {
            r6 = this;
            android.net.ConnectivityManager r6 = r6.f59079a
            android.net.Network[] r0 = r6.getAllNetworks()
            int r1 = r0.length
            r2 = 0
            r3 = r2
        L9:
            if (r3 >= r1) goto L20
            r4 = r0[r3]
            android.net.NetworkCapabilities r4 = r6.getNetworkCapabilities(r4)
            if (r4 == 0) goto L1d
            r5 = 12
            boolean r4 = r4.hasCapability(r5)
            if (r4 == 0) goto L1d
            r6 = 1
            return r6
        L1d:
            int r3 = r3 + 1
            goto L9
        L20:
            return r2
    }

    @Override // p158h6.f
    public final void shutdown() {
            r1 = this;
            android.net.ConnectivityManager r0 = r1.f59079a
            h6.g r1 = r1.f59081c
            r0.unregisterNetworkCallback(r1)
            return
    }
}
