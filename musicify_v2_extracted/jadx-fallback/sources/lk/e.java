package lk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends wk.n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f64600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ lk.d f64601c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lk.d.b f64602d;

    public e(wk.I r1, lk.d r2, lk.d.b r3) {
            r0 = this;
            r0.f64601c = r2
            r0.f64602d = r3
            r0.<init>(r1)
            return
    }

    @Override // wk.n, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
            r2 = this;
            super.close()
            boolean r0 = r2.f64600b
            if (r0 != 0) goto L27
            r0 = 1
            r2.f64600b = r0
            lk.d r0 = r2.f64601c
            lk.d$b r2 = r2.f64602d
            monitor-enter(r0)
            int r1 = r2.f64593h     // Catch: java.lang.Throwable -> L1f
            int r1 = r1 + (-1)
            r2.f64593h = r1     // Catch: java.lang.Throwable -> L1f
            if (r1 != 0) goto L21
            boolean r1 = r2.f64591f     // Catch: java.lang.Throwable -> L1f
            if (r1 == 0) goto L21
            r0.o(r2)     // Catch: java.lang.Throwable -> L1f
            goto L21
        L1f:
            r2 = move-exception
            goto L25
        L21:
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r0)
            return
        L25:
            monitor-exit(r0)
            throw r2
        L27:
            return
    }
}
