package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class F2 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8058c;

    public /* synthetic */ F2(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f8056a = r2
            r0.f8057b = r1
            r0.f8058c = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            int r0 = r2.f8056a
            switch(r0) {
                case 0: goto L18;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r2.f8057b
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            r0.run()     // Catch: java.lang.Exception -> Ld
            goto L17
        Ld:
            r0 = move-exception
            java.lang.Object r2 = r2.f8058c
            qg.j$a r2 = (qg.j.a) r2
            qg.j r2 = r2.f74361a
            r2.v(r0)
        L17:
            return
        L18:
            java.lang.Object r0 = r2.f8057b
            J4.G2 r0 = (J4.G2) r0
            J4.i4 r0 = r0.f8083g
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            java.lang.Object r2 = r2.f8058c
            J4.q2$e r2 = (J4.C1452q2.e) r2
            r0.N3(r2, r1)
            return
    }
}
