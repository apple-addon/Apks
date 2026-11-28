package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8023b;

    public /* synthetic */ C2(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f8022a = r2
            r0.f8023b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r1 = this;
            int r0 = r1.f8022a
            switch(r0) {
                case 0: goto Le;
                default: goto L5;
            }
        L5:
            java.lang.Object r1 = r1.f8023b
            Uj.d r1 = (Uj.C2505d) r1
            r0 = 0
            Nj.H.d(r1, r0)
            return
        Le:
            java.lang.Object r1 = r1.f8023b
            J4.G2 r1 = (J4.G2) r1
            r1.A()
            return
    }
}
