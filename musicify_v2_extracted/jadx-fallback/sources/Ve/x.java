package Ve;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class x implements Ve.B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.Executor f24218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f24219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ve.InterfaceC2603f f24220c;

    public x(java.util.concurrent.Executor r2, Ve.InterfaceC2603f r3) {
            r1 = this;
            r1.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r1.f24219b = r0
            r1.f24218a = r2
            r1.f24220c = r3
            return
    }

    @Override // Ve.B
    public final void a(Ve.k r3) {
            r2 = this;
            boolean r0 = r3.o()
            if (r0 != 0) goto L25
            boolean r0 = r3.m()
            if (r0 != 0) goto L25
            java.lang.Object r0 = r2.f24219b
            monitor-enter(r0)
            Ve.f r1 = r2.f24220c     // Catch: java.lang.Throwable -> L15
            if (r1 != 0) goto L17
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L15
            return
        L15:
            r2 = move-exception
            goto L23
        L17:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L15
            java.util.concurrent.Executor r0 = r2.f24218a
            Ve.w r1 = new Ve.w
            r1.<init>(r2, r3)
            r0.execute(r1)
            return
        L23:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L15
            throw r2
        L25:
            return
    }
}
