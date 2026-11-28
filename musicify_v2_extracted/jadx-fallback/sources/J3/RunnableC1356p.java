package J3;

/* JADX INFO: renamed from: J3.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1356p implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f7971b;

    public /* synthetic */ RunnableC1356p(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f7970a = r2
            r0.f7971b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r3 = this;
            int r0 = r3.f7970a
            switch(r0) {
                case 0: goto Ld;
                default: goto L5;
            }
        L5:
            java.lang.Object r3 = r3.f7971b
            com.apple.android.music.replay.ReplayFragment r3 = (com.apple.android.music.replay.ReplayFragment) r3
            r3.e1()
            return
        Ld:
            java.lang.Object r3 = r3.f7971b
            J3.K r3 = (J3.K) r3
            J3.b$a r0 = r3.D()
            J3.w r1 = new J3.w
            r1.<init>(r0)
            r2 = 1028(0x404, float:1.44E-42)
            r3.I(r0, r2, r1)
            C3.w<J3.b> r3 = r3.f7876f
            r3.d()
            return
    }
}
