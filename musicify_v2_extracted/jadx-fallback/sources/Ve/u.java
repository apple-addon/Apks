package Ve;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u implements Ve.B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.Executor f24210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f24211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ve.InterfaceC2601d f24212c;

    public u(java.util.concurrent.Executor r2, Ve.InterfaceC2601d r3) {
            r1 = this;
            r1.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r1.f24211b = r0
            r1.f24210a = r2
            r1.f24212c = r3
            return
    }

    @Override // Ve.B
    public final void a(Ve.k r2) {
            r1 = this;
            boolean r2 = r2.m()
            if (r2 == 0) goto L1f
            java.lang.Object r2 = r1.f24211b
            monitor-enter(r2)
            Ve.d r0 = r1.f24212c     // Catch: java.lang.Throwable -> Lf
            if (r0 != 0) goto L11
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            return
        Lf:
            r1 = move-exception
            goto L1d
        L11:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            java.util.concurrent.Executor r2 = r1.f24210a
            Ve.t r0 = new Ve.t
            r0.<init>(r1)
            r2.execute(r0)
            return
        L1d:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r1
        L1f:
            return
    }
}
