package p057cb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class K0 implements p308oi.r<U.InterfaceC2404d, java.lang.Integer, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f36734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f36735b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f36736c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f36737d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.l f36738e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p308oi.q f36739f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p308oi.p f36740g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p057cb.P f36741h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f36742j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p308oi.l f36743k;

    public K0(java.util.ArrayList r1, p308oi.a r2, p308oi.a r3, p308oi.a r4, p308oi.l r5, p308oi.q r6, p308oi.p r7, p057cb.P r8, p308oi.a r9, p308oi.l r10) {
            r0 = this;
            r0.<init>()
            r0.f36734a = r1
            r0.f36735b = r2
            r0.f36736c = r3
            r0.f36737d = r4
            r0.f36738e = r5
            r0.f36739f = r6
            r0.f36740g = r7
            r0.f36741h = r8
            r0.f36742j = r9
            r0.f36743k = r10
            return
    }

    @Override // p308oi.r
    public final kotlin.Unit invoke(U.InterfaceC2404d r23, java.lang.Integer r24, p506z0.InterfaceC6988n r25, java.lang.Integer r26) {
            r22 = this;
            r0 = r22
            r1 = r23
            U.d r1 = (U.InterfaceC2404d) r1
            r2 = r24
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r3 = r25
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            r4 = r26
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            r5 = r4 & 6
            if (r5 != 0) goto L29
            boolean r1 = r3.O(r1)
            if (r1 == 0) goto L26
            r1 = 4
            goto L27
        L26:
            r1 = 2
        L27:
            r1 = r1 | r4
            goto L2a
        L29:
            r1 = r4
        L2a:
            r4 = r4 & 48
            if (r4 != 0) goto L3a
            boolean r4 = r3.e(r2)
            if (r4 == 0) goto L37
            r4 = 32
            goto L39
        L37:
            r4 = 16
        L39:
            r1 = r1 | r4
        L3a:
            r4 = r1 & 147(0x93, float:2.06E-43)
            r5 = 146(0x92, float:2.05E-43)
            r6 = 1
            r7 = 0
            if (r4 == r5) goto L44
            r4 = r6
            goto L45
        L44:
            r4 = r7
        L45:
            r1 = r1 & r6
            boolean r1 = r3.s(r1, r4)
            if (r1 == 0) goto L177
            java.util.ArrayList r1 = r0.f36734a
            java.lang.Object r1 = r1.get(r2)
            ab.f r1 = (p013ab.f) r1
            r2 = 525578015(0x1f53af1f, float:4.4825845E-20)
            r3.P(r2)
            boolean r2 = r1 instanceof ab.f.c
            if (r2 == 0) goto L74
            r2 = -1507066689(0xffffffffa62bfcbf, float:-5.967008E-16)
            r3.P(r2)
            ab.f$c r1 = (ab.f.c) r1
            ab.c r1 = r1.f28955a
            oi.a r2 = r0.f36735b
            oi.a r0 = r0.f36736c
            p057cb.L0.d(r1, r2, r0, r3, r7)
            r3.J()
            goto L164
        L74:
            boolean r2 = r1 instanceof ab.f.d
            if (r2 == 0) goto L8c
            r2 = -1507057233(0xffffffffa62c21af, float:-5.972014E-16)
            r3.P(r2)
            ab.f$d r1 = (ab.f.d) r1
            int r1 = r1.f28956a
            oi.a r0 = r0.f36737d
            p057cb.L0.b(r0, r1, r3, r7)
            r3.J()
            goto L164
        L8c:
            boolean r2 = r1 instanceof ab.f.a
            O0.i$a r4 = O0.i.a.f14365a
            oi.l r5 = r0.f36738e
            if (r2 == 0) goto L10a
            r2 = 526122901(0x1f5bff95, float:4.6586466E-20)
            r3.P(r2)
            r2 = r1
            ab.f$a r2 = (ab.f.a) r2
            r6 = r4
            java.lang.String r4 = r2.f28950a
            W8.c r7 = W8.c.f24807b
            r8 = -1507040164(0xffffffffa62c645c, float:-5.98105E-16)
            r3.P(r8)
            boolean r8 = r2.f28953d
            if (r8 == 0) goto Ld6
            r8 = -1507038166(0xffffffffa62c6c2a, float:-5.9821077E-16)
            r3.P(r8)
            boolean r8 = r3.O(r5)
            boolean r9 = r3.O(r1)
            r8 = r8 | r9
            java.lang.Object r9 = r3.A()
            if (r8 != 0) goto Lc5
            z0.n$a$a r8 = p506z0.InterfaceC6988n.a.f86081a
            if (r9 != r8) goto Lcf
        Lc5:
            cb.D0 r9 = new cb.D0
            ab.f$a r1 = (ab.f.a) r1
            r9.<init>(r5, r1)
            r3.t(r9)
        Lcf:
            oi.a r9 = (p308oi.a) r9
            r3.J()
        Ld4:
            r14 = r9
            goto Ld8
        Ld6:
            r9 = 0
            goto Ld4
        Ld8:
            r3.J()
            r20 = 0
            r21 = 36813(0x8fcd, float:5.1586E-41)
            r18 = r3
            r3 = 0
            r5 = 0
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r1 = r2.f28951b
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            oi.q r15 = r0.f36739f
            oi.p r0 = r0.f36740g
            r17 = 0
            r19 = 196608(0x30000, float:2.75506E-40)
            r16 = r0
            r2 = r6
            r6 = r1
            Sb.I4.a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            r3 = r18
            float r0 = p057cb.A.f36657o
            O0.i r0 = S.C2062f1.f(r2, r0)
            E1.M.c(r0, r3)
            r3.J()
            goto L164
        L10a:
            r2 = r4
            boolean r4 = r1 instanceof ab.f.e
            if (r4 == 0) goto L141
            r4 = 526943378(0x1f688492, float:4.923757E-20)
            r3.P(r4)
            z0.E1 r4 = Rb.n.f17013h
            cb.P r7 = r0.f36741h
            z0.P0 r4 = r4.b(r7)
            cb.G0 r7 = new cb.G0
            oi.p r8 = r0.f36740g
            ab.f$e r1 = (ab.f.e) r1
            oi.l r0 = r0.f36743k
            r7.<init>(r1, r5, r0, r8)
            r0 = 1020492027(0x3cd378fb, float:0.025814524)
            H0.h r0 = H0.i.c(r0, r6, r7, r3)
            r1 = 56
            p506z0.F.a(r4, r0, r3, r1)
            float r0 = p057cb.A.f36657o
            O0.i r0 = S.C2062f1.f(r2, r0)
            E1.M.c(r0, r3)
            r3.J()
            goto L164
        L141:
            boolean r2 = r1 instanceof ab.f.b
            if (r2 == 0) goto L154
            r1 = -1506983973(0xffffffffa62d3fdb, float:-6.010797E-16)
            r3.P(r1)
            oi.a r0 = r0.f36742j
            p057cb.L0.a(r0, r3, r7)
            r3.J()
            goto L164
        L154:
            boolean r0 = r1 instanceof p013ab.f.C0334f
            if (r0 == 0) goto L168
            r0 = -1506977797(0xffffffffa62d57fb, float:-6.014067E-16)
            r3.P(r0)
            p057cb.L0.c(r3, r7)
            r3.J()
        L164:
            r3.J()
            goto L17a
        L168:
            r0 = -1507066524(0xffffffffa62bfd64, float:-5.967095E-16)
            r3.P(r0)
            r3.J()
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L177:
            r3.I()
        L17a:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
