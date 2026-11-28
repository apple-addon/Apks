package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Y0 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8349b;

    public /* synthetic */ Y0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f8348a = r2
            r0.f8349b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            int r0 = r2.f8348a
            switch(r0) {
                case 0: goto Ld;
                default: goto L5;
            }
        L5:
            java.lang.Object r2 = r2.f8349b
            X3.J$a r2 = (X3.J.a) r2
            r2.d()
            return
        Ld:
            java.lang.Object r2 = r2.f8349b
            J4.e1 r2 = (J4.C1391e1) r2
            J4.e1$d r0 = r2.f8510o
            if (r0 == 0) goto L1d
            android.content.Context r1 = r2.f8500d
            r1.unbindService(r0)
            r0 = 0
            r2.f8510o = r0
        L1d:
            J4.z1 r2 = r2.f8499c
            java.lang.ref.WeakReference<J4.e1> r2 = r2.f9149f
            r2.clear()
            return
    }
}
