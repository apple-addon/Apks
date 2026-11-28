package C3;

/* JADX INFO: renamed from: C3.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0985c implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1716c;

    public /* synthetic */ RunnableC0985c(androidx.fragment.app.Y r1, android.view.View r2, android.graphics.Rect r3) {
            r0 = this;
            r1 = 2
            r0.f1714a = r1
            r0.<init>()
            r0.f1715b = r2
            r0.f1716c = r3
            return
    }

    public /* synthetic */ RunnableC0985c(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f1714a = r2
            r0.f1715b = r1
            r0.f1716c = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            int r0 = r4.f1714a
            switch(r0) {
                case 0: goto L2d;
                case 1: goto L11;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r4.f1716c
            android.graphics.Rect r0 = (android.graphics.Rect) r0
            java.lang.Object r4 = r4.f1715b
            android.view.View r4 = (android.view.View) r4
            androidx.fragment.app.Y.g(r0, r4)
            return
        L11:
            java.lang.Object r0 = r4.f1715b
            J4.G2 r0 = (J4.G2) r0
            J4.i4 r0 = r0.f8083g
            java.lang.Object r4 = r4.f1716c
            J4.q2$e r4 = (J4.C1452q2.e) r4
            Hd.a r1 = new Hd.a
            r2 = 2
            r1.<init>(r2)
            D9.o r1 = J4.i4.R3(r1)
            r2 = 12
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r0.P3(r4, r3, r2, r1)
            return
        L2d:
            java.lang.Object r0 = r4.f1715b
            C3.f r0 = (C3.C0988f) r0
            int r1 = r0.f1746f
            if (r1 != 0) goto L3a
            java.lang.Object r4 = r4.f1716c
            r0.b(r4)
        L3a:
            return
    }
}
