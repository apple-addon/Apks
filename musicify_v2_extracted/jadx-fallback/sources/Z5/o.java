package Z5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o extends Z5.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final wk.z f28178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final wk.l f28179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f28180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a6.a.b f28181d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f28182e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public wk.C f28183f;

    public o(wk.z r1, wk.l r2, java.lang.String r3, a6.a.b r4) {
            r0 = this;
            r0.<init>()
            r0.f28178a = r1
            r0.f28179b = r2
            r0.f28180c = r3
            r0.f28181d = r4
            return
    }

    @Override // Z5.p
    public final Z5.p.a a() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Z5.p
    public final synchronized wk.InterfaceC6718h b() {
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.f28182e     // Catch: java.lang.Throwable -> L1b
            if (r0 != 0) goto L1d
            wk.C r0 = r2.f28183f     // Catch: java.lang.Throwable -> L1b
            if (r0 == 0) goto Lb
            monitor-exit(r2)
            return r0
        Lb:
            wk.l r0 = r2.f28179b     // Catch: java.lang.Throwable -> L1b
            wk.z r1 = r2.f28178a     // Catch: java.lang.Throwable -> L1b
            wk.I r0 = r0.i(r1)     // Catch: java.lang.Throwable -> L1b
            wk.C r0 = wk.v.b(r0)     // Catch: java.lang.Throwable -> L1b
            r2.f28183f = r0     // Catch: java.lang.Throwable -> L1b
            monitor-exit(r2)
            return r0
        L1b:
            r0 = move-exception
            goto L25
        L1d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L1b
            java.lang.String r1 = "closed"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L1b
            throw r0     // Catch: java.lang.Throwable -> L1b
        L25:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1b
            throw r0
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
            r1 = this;
            monitor-enter(r1)
            r0 = 1
            r1.f28182e = r0     // Catch: java.lang.Throwable -> Lc
            wk.C r0 = r1.f28183f     // Catch: java.lang.Throwable -> Lc
            if (r0 == 0) goto Le
            p276n6.g.a(r0)     // Catch: java.lang.Throwable -> Lc
            goto Le
        Lc:
            r0 = move-exception
            goto L17
        Le:
            a6.a$b r0 = r1.f28181d     // Catch: java.lang.Throwable -> Lc
            if (r0 == 0) goto L15
            p276n6.g.a(r0)     // Catch: java.lang.Throwable -> Lc
        L15:
            monitor-exit(r1)
            return
        L17:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }
}
