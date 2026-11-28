package Xc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Xc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f26289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.bumptech.glide.l.c f26290b;

    public b(android.content.Context r1, com.bumptech.glide.l.c r2) {
            r0 = this;
            r0.<init>()
            android.content.Context r1 = r1.getApplicationContext()
            r0.f26289a = r1
            r0.f26290b = r2
            return
    }

    @Override // Xc.f
    public final void a() {
            r2 = this;
            android.content.Context r0 = r2.f26289a
            Xc.l r0 = Xc.l.a(r0)
            com.bumptech.glide.l$c r2 = r2.f26290b
            monitor-enter(r0)
            java.util.HashSet r1 = r0.f26308b     // Catch: java.lang.Throwable -> L2f
            r1.remove(r2)     // Catch: java.lang.Throwable -> L2f
            boolean r2 = r0.f26309c     // Catch: java.lang.Throwable -> L2f
            if (r2 == 0) goto L2d
            java.util.HashSet r2 = r0.f26308b     // Catch: java.lang.Throwable -> L2f
            boolean r2 = r2.isEmpty()     // Catch: java.lang.Throwable -> L2f
            if (r2 != 0) goto L1b
            goto L2d
        L1b:
            Xc.l$c r2 = r0.f26307a     // Catch: java.lang.Throwable -> L2f
            ed.f r1 = r2.f26314c     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r1 = r1.get()     // Catch: java.lang.Throwable -> L2f
            android.net.ConnectivityManager r1 = (android.net.ConnectivityManager) r1     // Catch: java.lang.Throwable -> L2f
            Xc.l$c$a r2 = r2.f26315d     // Catch: java.lang.Throwable -> L2f
            r1.unregisterNetworkCallback(r2)     // Catch: java.lang.Throwable -> L2f
            r2 = 0
            r0.f26309c = r2     // Catch: java.lang.Throwable -> L2f
        L2d:
            monitor-exit(r0)
            return
        L2f:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2f
            throw r2
    }

    @Override // Xc.f
    public final void k() {
            r2 = this;
            android.content.Context r0 = r2.f26289a
            Xc.l r0 = Xc.l.a(r0)
            com.bumptech.glide.l$c r2 = r2.f26290b
            monitor-enter(r0)
            java.util.HashSet r1 = r0.f26308b     // Catch: java.lang.Throwable -> L13
            r1.add(r2)     // Catch: java.lang.Throwable -> L13
            r0.b()     // Catch: java.lang.Throwable -> L13
            monitor-exit(r0)
            return
        L13:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            throw r2
    }

    @Override // Xc.f
    public final void onDestroy() {
            r0 = this;
            return
    }
}
