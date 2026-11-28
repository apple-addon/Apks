package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O2 implements J4.C1373a3.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ J4.C1373a3 f8213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ K4.y f8214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f8215c;

    public /* synthetic */ O2(J4.C1373a3 r1, K4.y r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f8213a = r1
            r0.f8214b = r2
            r0.f8215c = r3
            return
    }

    @Override // J4.C1373a3.g
    public final void f(J4.C1452q2.e r4) {
            r3 = this;
            J4.a3 r0 = r3.f8213a
            r0.getClass()
            K4.y r1 = r3.f8214b
            java.lang.String r2 = r1.f10672a
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 == 0) goto L15
            java.lang.String r3 = "onAddQueueItem(): Media ID shouldn't be empty"
            C3.C1005x.g(r3)
            return
        L15:
            z3.w r1 = J4.C1463t.j(r1)
            Uf.l0 r1 = Uf.E.E(r1)
            J4.G2 r2 = r0.f8389f
            Zf.q r1 = r2.r(r4, r1)
            J4.c3 r2 = new J4.c3
            int r3 = r3.f8215c
            r2.<init>(r0, r4, r3)
            Zf.h r3 = Zf.h.INSTANCE
            Zf.m$a r4 = new Zf.m$a
            r4.<init>(r1, r2)
            r1.o(r4, r3)
            return
    }
}
