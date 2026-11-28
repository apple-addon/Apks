package Z5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class t extends Z5.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z5.p.a f28187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f28188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final wk.InterfaceC6718h f28189c;

    public t(wk.InterfaceC6718h r1, p308oi.a<? extends java.io.File> r2, Z5.p.a r3) {
            r0 = this;
            r0.<init>()
            r0.f28187a = r3
            r0.f28189c = r1
            return
    }

    @Override // Z5.p
    public final Z5.p.a a() {
            r0 = this;
            Z5.p$a r0 = r0.f28187a
            return r0
    }

    @Override // Z5.p
    public final synchronized wk.InterfaceC6718h b() {
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.f28188b     // Catch: java.lang.Throwable -> L15
            if (r0 != 0) goto L17
            wk.h r0 = r2.f28189c     // Catch: java.lang.Throwable -> L15
            if (r0 == 0) goto Lb
            monitor-exit(r2)
            return r0
        Lb:
            wk.t r0 = wk.l.f82434a     // Catch: java.lang.Throwable -> L15
            r1 = 0
            kotlin.jvm.internal.l.d(r1)     // Catch: java.lang.Throwable -> L15
            r0.i(r1)     // Catch: java.lang.Throwable -> L15
            throw r1     // Catch: java.lang.Throwable -> L15
        L15:
            r0 = move-exception
            goto L1f
        L17:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L15
            java.lang.String r1 = "closed"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L15
            throw r0     // Catch: java.lang.Throwable -> L15
        L1f:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L15
            throw r0
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
            r1 = this;
            monitor-enter(r1)
            r0 = 1
            r1.f28188b = r0     // Catch: java.lang.Throwable -> Lc
            wk.h r0 = r1.f28189c     // Catch: java.lang.Throwable -> Lc
            if (r0 == 0) goto Le
            p276n6.g.a(r0)     // Catch: java.lang.Throwable -> Lc
            goto Le
        Lc:
            r0 = move-exception
            goto L10
        Le:
            monitor-exit(r1)
            return
        L10:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }
}
