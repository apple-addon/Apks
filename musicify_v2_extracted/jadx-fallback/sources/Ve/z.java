package Ve;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class z implements Ve.B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.Executor f24224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f24225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ve.g f24226c;

    public z(java.util.concurrent.Executor r2, Ve.g r3) {
            r1 = this;
            r1.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r1.f24225b = r0
            r1.f24224a = r2
            r1.f24226c = r3
            return
    }

    @Override // Ve.B
    public final void a(Ve.k r3) {
            r2 = this;
            boolean r0 = r3.o()
            if (r0 == 0) goto L1f
            java.lang.Object r0 = r2.f24225b
            monitor-enter(r0)
            Ve.g r1 = r2.f24226c     // Catch: java.lang.Throwable -> Lf
            if (r1 != 0) goto L11
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            return
        Lf:
            r2 = move-exception
            goto L1d
        L11:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            java.util.concurrent.Executor r0 = r2.f24224a
            Ve.y r1 = new Ve.y
            r1.<init>(r2, r3)
            r0.execute(r1)
            return
        L1d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            throw r2
        L1f:
            return
    }
}
