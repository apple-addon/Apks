package x7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C7.a f83010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f83011b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f83012c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Ba.f0 f83013d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection2.fragment.k f83014e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection2.fragment.l f83015f;

    public b(C7.a r1, int r2, java.util.ArrayList r3, Ba.f0 r4, com.apple.android.music.collection2.fragment.k r5, com.apple.android.music.collection2.fragment.l r6) {
            r0 = this;
            r0.<init>()
            r0.f83010a = r1
            r0.f83011b = r2
            r0.f83012c = r3
            r0.f83013d = r4
            r0.f83014e = r5
            r0.f83015f = r6
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(U.InterfaceC2404d r22, p506z0.InterfaceC6988n r23, java.lang.Integer r24) {
            r21 = this;
            r0 = r21
            r1 = r22
            U.d r1 = (U.InterfaceC2404d) r1
            r7 = r23
            z0.n r7 = (p506z0.InterfaceC6988n) r7
            r2 = r24
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.String r3 = "$this$item"
            kotlin.jvm.internal.l.g(r1, r3)
            r1 = r2 & 17
            r2 = 16
            if (r1 != r2) goto L29
            boolean r1 = r7.j()
            if (r1 != 0) goto L24
            goto L29
        L24:
            r7.I()
            goto L20a
        L29:
            C7.a r1 = r0.f83010a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r11 = r1.f1915a
            r2.append(r11)
            java.lang.String r3 = "#"
            r2.append(r3)
            int r12 = r0.f83011b
            r2.append(r12)
            java.lang.String r3 = r2.toString()
            z0.E1 r2 = Rb.n.f17014i
            java.lang.Object r2 = r7.y(r2)
            N8.q r2 = (N8.q) r2
            N8.d r2 = r2.getMetricImpressionLogger()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r12)
            r5 = -1060383047(0xffffffffc0cbd6b9, float:-6.3699613)
            r7.P(r5)
            boolean r5 = r7.e(r12)
            boolean r6 = r7.C(r1)
            r5 = r5 | r6
            java.lang.Object r6 = r7.A()
            z0.n$a$a r13 = p506z0.InterfaceC6988n.a.f86081a
            if (r5 != 0) goto L6c
            if (r6 != r13) goto L74
        L6c:
            p0.F r6 = new p0.F
            r6.<init>(r12, r1)
            r7.t(r6)
        L74:
            r5 = r6
            oi.a r5 = (p308oi.a) r5
            r7.J()
            r6 = -1060380026(0xffffffffc0cbe286, float:-6.371402)
            r7.P(r6)
            boolean r6 = r7.O(r3)
            boolean r8 = r7.e(r12)
            r6 = r6 | r8
            boolean r8 = r7.C(r1)
            r6 = r6 | r8
            boolean r8 = r7.C(r2)
            r6 = r6 | r8
            java.lang.Object r8 = r7.A()
            if (r6 != 0) goto L9b
            if (r8 != r13) goto La3
        L9b:
            x7.a r8 = new x7.a
            r8.<init>(r3, r12, r1, r2)
            r7.t(r8)
        La3:
            r6 = r8
            oi.a r6 = (p308oi.a) r6
            r7.J()
            r17 = r7
            r7 = 0
            r9 = 0
            r10 = 32
            r8 = r17
            G.b.b(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r9 = r3
            r7 = r8
            r2 = -1899557199(0xffffffff8ec70eb1, float:-4.9071435E-30)
            r7.P(r2)
            Rb.d r2 = Rb.C1874c.b(r7)
            r3 = 1867570226(0x6f50dc32, float:6.463908E28)
            r7.P(r3)
            boolean r3 = r7.O(r2)
            java.lang.Object r4 = r7.A()
            if (r3 != 0) goto Ld2
            if (r4 != r13) goto Lf1
        Ld2:
            long r2 = r2.f16992b
            int r2 = F3.m.L(r2)
            long r3 = V0.C2558y.f23304b
            int r3 = F3.m.L(r3)
            r4 = 1025758986(0x3d23d70a, float:0.04)
            int r2 = com.apple.android.music.utils.F.l(r4, r2, r3)
            long r2 = F3.m.c(r2)
            V0.y r4 = new V0.y
            r4.<init>(r2)
            r7.t(r4)
        Lf1:
            V0.y r4 = (V0.C2558y) r4
            long r14 = r4.f23313a
            r7.J()
            r7.J()
            java.util.ArrayList r10 = r1.f1917c
            java.lang.Object r2 = p042bi.v.b0(r10)
            com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
            int r2 = r2.getContentType()
            r3 = 6
            if (r2 == r3) goto L113
            r3 = 37
            if (r2 == r3) goto L113
            W8.c r2 = W8.c.f24807b
        L110:
            r16 = r2
            goto L116
        L113:
            W8.c r2 = W8.c.f24809c
            goto L110
        L116:
            java.util.ArrayList r2 = r0.f83012c
            int r3 = r2.size()
            r4 = 0
            r5 = 48
            r6 = 1
            if (r3 != r6) goto L144
            r2 = 1489059335(0x58c13e07, float:1.6997772E15)
            r7.P(r2)
            Sb.v r2 = Sb.C2298v.f20504a
            r2.getClass()
            S.T0 r2 = Sb.C2298v.d(r4, r7, r5, r6)
            float r4 = x7.c.f83017b
            float r3 = x7.c.f83016a
            float r5 = r2.f18673e
            float r6 = r3 + r5
            r5 = 0
            r8 = 5
            r3 = 0
            S.T0 r2 = com.apple.android.music.utils.ExtensionsKt.e(r2, r3, r4, r5, r6, r7, r8)
            r7.J()
            goto L19d
        L144:
            int r2 = p042bi.o.s(r2)
            r3 = 0
            if (r12 != r2) goto L16c
            r2 = 1489471232(0x58c78700, float:1.7550611E15)
            r7.P(r2)
            Sb.v r2 = Sb.C2298v.f20504a
            r2.getClass()
            S.T0 r2 = Sb.C2298v.d(r4, r7, r5, r6)
            float r4 = (float) r3
            float r3 = x7.c.f83016a
            float r5 = r2.f18673e
            float r6 = r3 + r5
            r5 = 0
            r8 = 5
            r3 = 0
            S.T0 r2 = com.apple.android.music.utils.ExtensionsKt.e(r2, r3, r4, r5, r6, r7, r8)
            r7.J()
            goto L19d
        L16c:
            if (r12 != 0) goto L181
            r2 = 1489804234(0x58cc9bca, float:1.7997558E15)
            r7.P(r2)
            r7.J()
            float r2 = x7.c.f83017b
            float r3 = x7.c.f83016a
            r5 = 5
            S.T0 r2 = S.O0.b(r4, r2, r4, r3, r5)
            goto L19d
        L181:
            r2 = 1490049351(0x58d05947, float:1.8326549E15)
            r7.P(r2)
            Sb.v r2 = Sb.C2298v.f20504a
            r2.getClass()
            S.T0 r2 = Sb.C2298v.d(r4, r7, r5, r6)
            float r4 = (float) r3
            float r6 = x7.c.f83016a
            r5 = 0
            r8 = 5
            r3 = 0
            S.T0 r2 = com.apple.android.music.utils.ExtensionsKt.e(r2, r3, r4, r5, r6, r7, r8)
            r7.J()
        L19d:
            O0.i$a r3 = O0.i.a.f14365a
            r4 = 1065353216(0x3f800000, float:1.0)
            O0.i r3 = S.C2062f1.e(r3, r4)
            V0.a0$a r4 = V0.a0.f23213a
            O0.i r3 = K.C1565w.b(r3, r14, r4)
            O0.i r2 = S.O0.e(r3, r2)
            Rb.A r12 = new Rb.A
            r3 = 2
            r12.<init>(r11, r3)
            r3 = -1060291761(0xffffffffc0cd3b4f, float:-6.41349)
            r7.P(r3)
            boolean r3 = r1.f1918d
            if (r3 == 0) goto L1e8
            r3 = -1060290394(0xffffffffc0cd40a6, float:-6.4141417)
            r7.P(r3)
            Ba.f0 r3 = r0.f83013d
            boolean r4 = r7.O(r3)
            boolean r5 = r7.C(r1)
            r4 = r4 | r5
            java.lang.Object r5 = r7.A()
            if (r4 != 0) goto L1d8
            if (r5 != r13) goto L1e1
        L1d8:
            Sa.Z r5 = new Sa.Z
            r4 = 1
            r5.<init>(r3, r1, r4)
            r7.t(r5)
        L1e1:
            oi.a r5 = (p308oi.a) r5
            r7.J()
        L1e6:
            r13 = r5
            goto L1ea
        L1e8:
            r5 = 0
            goto L1e6
        L1ea:
            r7.J()
            com.apple.android.music.collection2.fragment.k r14 = r0.f83014e
            com.apple.android.music.collection2.fragment.l r15 = r0.f83015f
            r19 = 0
            r20 = 33740(0x83cc, float:4.728E-41)
            java.lang.String r3 = r1.f1916b
            r4 = 0
            r17 = r7
            r7 = 0
            r8 = 0
            r11 = r9
            r9 = 0
            r5 = r10
            r10 = 0
            r6 = r16
            r16 = 0
            r18 = 0
            Sb.I4.a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
        L20a:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
