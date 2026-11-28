package Xb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class k implements p308oi.q<p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, ? extends kotlin.Unit>, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f26252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H0.h f26253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f26254c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f26255d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ E1.Z f26256e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Q.k f26257f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> f26258g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p446w0.C6510u5 f26259h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p507z1.X f26260j;

    public k(java.lang.String r1, H0.h r2, java.lang.String r3, boolean r4, E1.Z r5, Q.k r6, p308oi.p r7, p446w0.C6510u5 r8, p507z1.X r9) {
            r0 = this;
            r0.<init>()
            r0.f26252a = r1
            r0.f26253b = r2
            r0.f26254c = r3
            r0.f26255d = r4
            r0.f26256e = r5
            r0.f26257f = r6
            r0.f26258g = r7
            r0.f26259h = r8
            r0.f26260j = r9
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, ? extends kotlin.Unit> r23, p506z0.InterfaceC6988n r24, java.lang.Integer r25) {
            r22 = this;
            r0 = r22
            r2 = r23
            oi.p r2 = (p308oi.p) r2
            r1 = r24
            z0.n r1 = (p506z0.InterfaceC6988n) r1
            r3 = r25
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            java.lang.String r4 = "it"
            kotlin.jvm.internal.l.g(r2, r4)
            r4 = r3 & 6
            if (r4 != 0) goto L25
            boolean r4 = r1.C(r2)
            if (r4 == 0) goto L23
            r4 = 4
            goto L24
        L23:
            r4 = 2
        L24:
            r3 = r3 | r4
        L25:
            r4 = r3 & 19
            r5 = 18
            if (r4 != r5) goto L36
            boolean r4 = r1.j()
            if (r4 != 0) goto L32
            goto L36
        L32:
            r1.I()
            goto L91
        L36:
            w0.B5 r4 = p446w0.B5.f78004a
            r5 = -124199299(0xfffffffff898de7d, float:-2.480443E34)
            r1.P(r5)
            java.lang.String r5 = r0.f26252a
            if (r5 == 0) goto L53
            Xb.j r6 = new Xb.j
            z1.X r7 = r0.f26260j
            r6.<init>(r5, r7)
            r5 = 533367769(0x1fca8bd9, float:8.5781686E-20)
            r7 = 1
            H0.h r5 = H0.i.c(r5, r7, r6, r1)
        L51:
            r9 = r5
            goto L56
        L53:
            H0.h r5 = r0.f26253b
            goto L51
        L56:
            r1.J()
            r5 = 0
            float r5 = (float) r5
            S.T0 r15 = new S.T0
            r15.<init>(r5, r5, r5, r5)
            int r3 = r3 << 3
            r3 = r3 & 112(0x70, float:1.57E-43)
            r5 = 196992(0x30180, float:2.76045E-40)
            r18 = r3 | r5
            w0.u5 r14 = r0.f26259h
            E1.Z r5 = r0.f26256e
            r19 = 100663296(0x6000000, float:2.4074124E-35)
            r20 = 162496(0x27ac0, float:2.27705E-40)
            r17 = r1
            java.lang.String r1 = r0.f26254c
            r3 = 1
            r6 = r4
            boolean r4 = r0.f26255d
            r7 = r6
            Q.k r6 = r0.f26257f
            r8 = r7
            r7 = 0
            r10 = r8
            r8 = 0
            r11 = r10
            r10 = 0
            oi.p<z0.n, java.lang.Integer, kotlin.Unit> r0 = r0.f26258g
            r12 = 0
            r13 = 0
            r16 = 0
            r21 = r11
            r11 = r0
            r0 = r21
            r0.b(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
        L91:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
