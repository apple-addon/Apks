package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class E2 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8045c;

    public /* synthetic */ E2(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f8043a = r2
            r0.f8044b = r1
            r0.f8045c = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            int r0 = r4.f8043a
            switch(r0) {
                case 0: goto L28;
                case 1: goto L18;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r4.f8044b
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            r0.run()     // Catch: java.lang.Exception -> Ld
            return
        Ld:
            r0 = move-exception
            java.lang.Object r4 = r4.f8045c
            qg.j$a r4 = (qg.j.a) r4
            qg.j r4 = r4.f74361a
            r4.v(r0)
            throw r0
        L18:
            java.lang.Object r0 = r4.f8044b
            com.apple.android.music.mli.MLIFragment r0 = (com.apple.android.music.mli.MLIFragment) r0
            com.apple.android.music.mli.MLIViewModel r0 = r0.d1()
            java.lang.Object r4 = r4.f8045c
            java.lang.String r4 = (java.lang.String) r4
            r0.parseData(r4)
            return
        L28:
            java.lang.Object r0 = r4.f8044b
            J4.G2 r0 = (J4.G2) r0
            J4.i4 r0 = r0.f8083g
            java.lang.Object r4 = r4.f8045c
            J4.q2$e r4 = (J4.C1452q2.e) r4
            J4.w1 r1 = new J4.w1
            r1.<init>()
            D9.o r1 = J4.i4.R3(r1)
            r2 = 1
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r0.P3(r4, r3, r2, r1)
            return
    }
}
