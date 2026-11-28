package lk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends mk.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ lk.d f64603e;

    public f(lk.d r1, java.lang.String r2) {
            r0 = this;
            r0.f64603e = r1
            r1 = 1
            r0.<init>(r2, r1)
            return
    }

    @Override // mk.a
    public final long a() {
            r4 = this;
            lk.d r4 = r4.f64603e
            monitor-enter(r4)
            boolean r0 = r4.f64578x     // Catch: java.lang.Throwable -> L13
            r1 = -1
            if (r0 == 0) goto L33
            boolean r0 = r4.f64579y     // Catch: java.lang.Throwable -> L13
            if (r0 == 0) goto Le
            goto L33
        Le:
            r0 = 1
            r4.p()     // Catch: java.lang.Throwable -> L13 java.io.IOException -> L15
            goto L17
        L13:
            r0 = move-exception
            goto L35
        L15:
            r4.f64563H = r0     // Catch: java.lang.Throwable -> L13
        L17:
            boolean r3 = r4.j()     // Catch: java.lang.Throwable -> L13 java.io.IOException -> L24
            if (r3 == 0) goto L31
            r4.n()     // Catch: java.lang.Throwable -> L13 java.io.IOException -> L24
            r3 = 0
            r4.f64576j = r3     // Catch: java.lang.Throwable -> L13 java.io.IOException -> L24
            goto L31
        L24:
            r4.f64564L = r0     // Catch: java.lang.Throwable -> L13
            wk.e r0 = new wk.e     // Catch: java.lang.Throwable -> L13
            r0.<init>()     // Catch: java.lang.Throwable -> L13
            wk.B r0 = wk.v.a(r0)     // Catch: java.lang.Throwable -> L13
            r4.f64574g = r0     // Catch: java.lang.Throwable -> L13
        L31:
            monitor-exit(r4)
            return r1
        L33:
            monitor-exit(r4)
            return r1
        L35:
            monitor-exit(r4)
            throw r0
    }
}
