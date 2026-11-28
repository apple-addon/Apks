package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class A2 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f7991b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Runnable f7992c;

    public /* synthetic */ A2(J4.G2 r1, J4.C1452q2.e r2, java.lang.Runnable r3) {
            r0 = this;
            r2 = 0
            r0.f7990a = r2
            r0.<init>()
            r0.f7991b = r1
            r0.f7992c = r3
            return
    }

    public /* synthetic */ A2(O3.e r2, O3.t r3) {
            r1 = this;
            r0 = 1
            r1.f7990a = r0
            r1.<init>()
            r1.f7991b = r2
            r1.f7992c = r3
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            int r0 = r2.f7990a
            switch(r0) {
                case 0: goto L22;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r2.f7991b
            O3.e r0 = (O3.e) r0
            O3.p r1 = r0.f14437c
            r1.d()
            O3.g r0 = r0.f14436b
            java.lang.Runnable r2 = r2.f7992c
            O3.t r2 = (O3.t) r2
            java.lang.Object r1 = r0.f14458a
            monitor-enter(r1)
            r0.b()     // Catch: java.lang.Throwable -> L1f
            r2.run()     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1f
            return
        L1f:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1f
            throw r2
        L22:
            java.lang.Object r0 = r2.f7991b
            J4.G2 r0 = (J4.G2) r0
            r0.getClass()
            java.lang.Runnable r2 = r2.f7992c
            r2.run()
            return
    }
}
