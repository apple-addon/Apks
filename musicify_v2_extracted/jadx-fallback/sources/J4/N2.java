package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class N2 implements J4.C1373a3.g, T1.c.InterfaceC0208c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8202c;

    public /* synthetic */ N2(J4.C1373a3 r1, J4.r4 r2, android.os.Bundle r3) {
            r0 = this;
            r0.<init>()
            r0.f8200a = r1
            r0.f8201b = r2
            r0.f8202c = r3
            return
    }

    public /* synthetic */ N2(p108ei.e r1, Nj.I r2, p308oi.p r3) {
            r0 = this;
            r0.<init>()
            r0.f8200a = r1
            r0.f8201b = r2
            gi.i r3 = (p150gi.i) r3
            r0.f8202c = r3
            return
    }

    @Override // J4.C1373a3.g
    public void f(J4.C1452q2.e r3) {
            r2 = this;
            java.lang.Object r0 = r2.f8200a
            J4.a3 r0 = (J4.C1373a3) r0
            J4.G2 r0 = r0.f8389f
            java.lang.Object r1 = r2.f8201b
            J4.r4 r1 = (J4.r4) r1
            java.lang.Object r2 = r2.f8202c
            android.os.Bundle r2 = (android.os.Bundle) r2
            r0.t(r3, r1, r2)
            return
    }

    @Override // T1.c.InterfaceC0208c
    public java.lang.Object g(T1.c.a r5) {
            r4 = this;
            Nj.r0$a r0 = Nj.InterfaceC1721r0.a.f13653a
            java.lang.Object r1 = r4.f8200a
            ei.e r1 = (p108ei.e) r1
            ei.e$a r0 = r1.get(r0)
            Nj.r0 r0 = (Nj.InterfaceC1721r0) r0
            M5.n r2 = new M5.n
            r3 = 0
            r2.<init>(r0, r3)
            M5.h r0 = M5.EnumC1648h.INSTANCE
            T1.f<java.lang.Void> r3 = r5.f20783c
            if (r3 == 0) goto L1b
            r3.o(r2, r0)
        L1b:
            Uj.d r0 = Nj.H.a(r1)
            M5.p r1 = new M5.p
            java.lang.Object r2 = r4.f8202c
            gi.i r2 = (p150gi.i) r2
            r3 = 0
            r1.<init>(r2, r5, r3)
            java.lang.Object r4 = r4.f8201b
            Nj.I r4 = (Nj.I) r4
            r5 = 1
            Nj.J0 r4 = Nj.C1699g.c(r0, r3, r4, r1, r5)
            return r4
    }
}
