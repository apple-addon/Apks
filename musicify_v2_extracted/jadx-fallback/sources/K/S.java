package K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S implements p308oi.q<O0.i, p506z0.InterfaceC6988n, java.lang.Integer, O0.i> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ K.B0 f9532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f9533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p447w1.C6557l f9534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f9535d;

    public S(K.B0 r1, boolean r2, p447w1.C6557l r3, p308oi.a r4) {
            r0 = this;
            r0.<init>()
            r0.f9532a = r1
            r0.f9533b = r2
            r0.f9534c = r3
            r0.f9535d = r4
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
            r1 = r9
            Q.k r1 = (Q.k) r1
            O0.i$a r9 = O0.i.a.f14365a
            K.B0 r11 = r8.f9532a
            O0.i r9 = K.E0.a(r9, r1, r11)
            K.O r0 = new K.O
            boolean r4 = r8.f9533b
            oi.a r7 = r8.f9535d
            r2 = 0
            r3 = 0
            r5 = 0
            w1.l r6 = r8.f9534c
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            O0.i r8 = r9.d1(r0)
            r10.J()
            return r8
    }
}
