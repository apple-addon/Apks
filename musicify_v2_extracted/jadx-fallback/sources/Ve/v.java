package Ve;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v implements Ve.B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.Executor f24213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f24214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ve.InterfaceC2602e f24215c;

    public v(java.util.concurrent.Executor r2, Ve.InterfaceC2602e r3) {
            r1 = this;
            r1.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r1.f24214b = r0
            r1.f24213a = r2
            r1.f24215c = r3
            return
    }

    @Override // Ve.B
    public final void a(Ve.k r3) {
            r2 = this;
            java.lang.Object r0 = r2.f24214b
            monitor-enter(r0)
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            java.util.concurrent.Executor r0 = r2.f24213a
            Re.f1 r1 = new Re.f1
            r1.<init>(r2, r3)
            r0.execute(r1)
            return
        Lf:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            throw r2
    }
}
