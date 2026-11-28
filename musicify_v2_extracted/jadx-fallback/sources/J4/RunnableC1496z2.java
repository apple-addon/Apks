package J4;

/* JADX INFO: renamed from: J4.z2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1496z2 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9152b;

    public /* synthetic */ RunnableC1496z2(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f9151a = r2
            r0.f9152b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            java.lang.Object r0 = r2.f9152b
            int r2 = r2.f9151a
            switch(r2) {
                case 0: goto Lf;
                default: goto L7;
            }
        L7:
            int r2 = com.google.android.material.bottomappbar.BottomAppBar.f54330W0
            android.view.View r0 = (android.view.View) r0
            r0.requestLayout()
            return
        Lf:
            J4.G2 r0 = (J4.G2) r0
            J4.k3$a r2 = r0.w
            if (r2 == 0) goto L1d
            J4.k3 r2 = r2.f8682a
            r1 = 0
            J4.q2 r0 = r0.f8087k
            r2.g(r0, r1)
        L1d:
            return
    }
}
