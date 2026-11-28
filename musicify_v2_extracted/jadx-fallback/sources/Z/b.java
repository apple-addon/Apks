package Z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements p308oi.q<O0.i, p506z0.InterfaceC6988n, java.lang.Integer, O0.i> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p446w0.D3 f27467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f27468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f27469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p447w1.C6557l f27470d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f27471e;

    public b(p446w0.D3 r1, boolean r2, boolean r3, p447w1.C6557l r4, p308oi.a r5) {
            r0 = this;
            r0.<init>()
            r0.f27467a = r1
            r0.f27468b = r2
            r0.f27469c = r3
            r0.f27470d = r4
            r0.f27471e = r5
            return
    }

    @Override // p308oi.q
    public final O0.i invoke(O0.i r9, p506z0.InterfaceC6988n r10, java.lang.Integer r11) {
            r8 = this;
            O0.i r9 = (O0.i) r9
            z0.n r10 = (p506z0.InterfaceC6988n) r10
            java.lang.Number r11 = (java.lang.Number) r11
            r11.intValue()
            r9 = -1525724089(0xffffffffa50f4c47, float:-1.2429117E-16)
            r10.P(r9)
            java.lang.Object r9 = r10.A()
            z0.n$a$a r11 = p506z0.InterfaceC6988n.a.f86081a
            if (r9 != r11) goto L1b
            Q.l r9 = H4.b.b(r10)
        L1b:
            r2 = r9
            Q.k r2 = (Q.k) r2
            O0.i$a r9 = O0.i.a.f14365a
            w0.D3 r11 = r8.f27467a
            O0.i r9 = K.E0.a(r9, r2, r11)
            Z.a r0 = new Z.a
            r4 = 0
            oi.a r7 = r8.f27471e
            boolean r1 = r8.f27468b
            r3 = 0
            boolean r5 = r8.f27469c
            w1.l r6 = r8.f27470d
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            O0.i r8 = r9.d1(r0)
            r10.J()
            return r8
    }
}
