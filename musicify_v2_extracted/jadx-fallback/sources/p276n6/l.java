package p276n6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l implements android.content.ComponentCallbacks2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.ref.WeakReference<X5.n> f65756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.content.Context f65757b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p158h6.f f65758c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f65759d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f65760e;

    public l(X5.n r2) {
            r1 = this;
            r1.<init>()
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r2)
            r1.f65756a = r0
            r2 = 1
            r1.f65760e = r2
            return
    }

    public final synchronized void a() {
            r2 = this;
            monitor-enter(r2)
            java.lang.ref.WeakReference<X5.n> r0 = r2.f65756a     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L2d
            X5.n r0 = (X5.n) r0     // Catch: java.lang.Throwable -> L2d
            if (r0 == 0) goto L32
            h6.f r1 = r2.f65758c     // Catch: java.lang.Throwable -> L2d
            if (r1 != 0) goto L2f
            n6.j r1 = r0.f25837d     // Catch: java.lang.Throwable -> L2d
            boolean r1 = r1.f65750b     // Catch: java.lang.Throwable -> L2d
            if (r1 == 0) goto L1e
            android.content.Context r1 = r0.f25834a     // Catch: java.lang.Throwable -> L2d
            D1.v r0 = r0.f25838e     // Catch: java.lang.Throwable -> L2d
            h6.f r0 = com.apple.android.music.library3.librarypin.o.c(r1, r2, r0)     // Catch: java.lang.Throwable -> L2d
            goto L24
        L1e:
            H1.n r0 = new H1.n     // Catch: java.lang.Throwable -> L2d
            r1 = 7
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L2d
        L24:
            r2.f65758c = r0     // Catch: java.lang.Throwable -> L2d
            boolean r0 = r0.b()     // Catch: java.lang.Throwable -> L2d
            r2.f65760e = r0     // Catch: java.lang.Throwable -> L2d
            goto L2f
        L2d:
            r0 = move-exception
            goto L3a
        L2f:
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L2d
            goto L33
        L32:
            r0 = 0
        L33:
            if (r0 != 0) goto L38
            r2.b()     // Catch: java.lang.Throwable -> L2d
        L38:
            monitor-exit(r2)
            return
        L3a:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2d
            throw r0
    }

    public final synchronized void b() {
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.f65759d     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L7
            monitor-exit(r1)
            return
        L7:
            r0 = 1
            r1.f65759d = r0     // Catch: java.lang.Throwable -> L12
            android.content.Context r0 = r1.f65757b     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L14
            r0.unregisterComponentCallbacks(r1)     // Catch: java.lang.Throwable -> L12
            goto L14
        L12:
            r0 = move-exception
            goto L22
        L14:
            h6.f r0 = r1.f65758c     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L1b
            r0.shutdown()     // Catch: java.lang.Throwable -> L12
        L1b:
            java.lang.ref.WeakReference<X5.n> r0 = r1.f65756a     // Catch: java.lang.Throwable -> L12
            r0.clear()     // Catch: java.lang.Throwable -> L12
            monitor-exit(r1)
            return
        L22:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L12
            throw r0
    }

    @Override // android.content.ComponentCallbacks
    public final synchronized void onConfigurationChanged(android.content.res.Configuration r1) {
            r0 = this;
            monitor-enter(r0)
            java.lang.ref.WeakReference<X5.n> r1 = r0.f65756a     // Catch: java.lang.Throwable -> Le
            java.lang.Object r1 = r1.get()     // Catch: java.lang.Throwable -> Le
            X5.n r1 = (X5.n) r1     // Catch: java.lang.Throwable -> Le
            if (r1 == 0) goto L10
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Le
            goto L11
        Le:
            r1 = move-exception
            goto L18
        L10:
            r1 = 0
        L11:
            if (r1 != 0) goto L16
            r0.b()     // Catch: java.lang.Throwable -> Le
        L16:
            monitor-exit(r0)
            return
        L18:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            throw r1
    }

    @Override // android.content.ComponentCallbacks
    public final synchronized void onLowMemory() {
            r1 = this;
            monitor-enter(r1)
            r0 = 80
            r1.onTrimMemory(r0)     // Catch: java.lang.Throwable -> L8
            monitor-exit(r1)
            return
        L8:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L8
            throw r0
    }

    @Override // android.content.ComponentCallbacks2
    public final synchronized void onTrimMemory(int r2) {
            r1 = this;
            monitor-enter(r1)
            java.lang.ref.WeakReference<X5.n> r0 = r1.f65756a     // Catch: java.lang.Throwable -> L1b
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L1b
            X5.n r0 = (X5.n) r0     // Catch: java.lang.Throwable -> L1b
            if (r0 == 0) goto L1d
            ai.t r0 = r0.f25836c     // Catch: java.lang.Throwable -> L1b
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L1b
            g6.b r0 = (p138g6.b) r0     // Catch: java.lang.Throwable -> L1b
            if (r0 == 0) goto L18
            r0.a(r2)     // Catch: java.lang.Throwable -> L1b
        L18:
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1b
            goto L1e
        L1b:
            r2 = move-exception
            goto L25
        L1d:
            r2 = 0
        L1e:
            if (r2 != 0) goto L23
            r1.b()     // Catch: java.lang.Throwable -> L1b
        L23:
            monitor-exit(r1)
            return
        L25:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1b
            throw r2
    }
}
