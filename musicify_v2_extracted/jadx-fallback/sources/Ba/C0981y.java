package Ba;

/* JADX INFO: renamed from: Ba.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C0981y implements p308oi.q<S.InterfaceC2050b1, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.List<Ba.C.d> f1210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f1211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f1212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p252m1.A f1213d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f1214e;

    public C0981y(java.util.List r1, p308oi.a r2, p506z0.InterfaceC7000t0 r3, p252m1.A r4, p506z0.InterfaceC7000t0 r5) {
            r0 = this;
            r0.<init>()
            r0.f1210a = r1
            r0.f1211b = r2
            r0.f1212c = r3
            r0.f1213d = r4
            r0.f1214e = r5
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(S.InterfaceC2050b1 r12, p506z0.InterfaceC6988n r13, java.lang.Integer r14) {
            r11 = this;
            S.b1 r12 = (S.InterfaceC2050b1) r12
            r4 = r13
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r14 = (java.lang.Number) r14
            int r13 = r14.intValue()
            java.lang.String r14 = "$this$remember"
            kotlin.jvm.internal.l.g(r12, r14)
            r12 = r13 & 17
            r13 = 16
            if (r12 != r13) goto L22
            boolean r12 = r4.j()
            if (r12 != 0) goto L1d
            goto L22
        L1d:
            r4.I()
            goto L11b
        L22:
            r12 = 329039594(0x139cbeea, float:3.9568192E-27)
            r4.P(r12)
            z0.t0 r12 = r11.f1212c
            O0.i$a r13 = O0.i.a.f14365a
            java.util.List<Ba.C$d> r14 = r11.f1210a
            if (r14 != 0) goto L33
            r7 = r4
            goto Le3
        L33:
            java.lang.Iterable r14 = (java.lang.Iterable) r14
            java.util.Iterator r14 = r14.iterator()
            r0 = 0
        L3a:
            boolean r1 = r14.hasNext()
            if (r1 == 0) goto Le0
            java.lang.Object r1 = r14.next()
            int r10 = r0 + 1
            if (r0 < 0) goto Ldb
            Ba.C$d r1 = (Ba.C.d) r1
            r2 = r0
            Ba.C r0 = Ba.C.f988a
            z0.E1 r3 = Rb.n.f17008c
            java.lang.Object r5 = r4.y(r3)
            bc.l r5 = (p036bc.l) r5
            float r5 = r5.f35835u
            r6 = r2
            S.T0 r2 = new S.T0
            r2.<init>(r5, r5, r5, r5)
            r5 = 329052720(0x139cf230, float:3.961875E-27)
            r4.P(r5)
            Ba.j0 r5 = Ba.j0.f1143a
            java.lang.Object r3 = r4.y(r3)
            bc.l r3 = (p036bc.l) r3
            float r3 = r3.f35834t
            O0.i r3 = S.C2062f1.n(r13, r3)
            java.lang.Object r5 = r12.getValue()
            Ba.l0 r5 = (Ba.l0) r5
            O0.i r3 = Ba.j0.d(r3, r5)
            r5 = 329054325(0x139cf875, float:3.9624934E-27)
            r4.P(r5)
            oi.l<m1.A, kotlin.Unit> r5 = r1.f1005d
            if (r5 != 0) goto L87
            if (r6 != 0) goto Lba
        L87:
            r5 = 621020578(0x250405a2, float:1.1451083E-16)
            r4.P(r5)
            boolean r5 = r4.O(r1)
            boolean r7 = r4.e(r6)
            r5 = r5 | r7
            m1.A r7 = r11.f1213d
            boolean r8 = r4.C(r7)
            r5 = r5 | r8
            java.lang.Object r8 = r4.A()
            if (r5 != 0) goto La7
            z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
            if (r8 != r5) goto Lb1
        La7:
            Ba.x r8 = new Ba.x
            z0.t0<java.lang.Boolean> r5 = r11.f1214e
            r8.<init>(r1, r6, r7, r5)
            r4.t(r8)
        Lb1:
            oi.l r8 = (p308oi.l) r8
            r4.J()
            O0.i r3 = p252m1.C5460n0.a(r3, r8)
        Lba:
            r4.J()
            r4.J()
            int r5 = r1.f1003b
            r6 = 6
            b1.d r5 = p411u1.f.b(r5, r4, r6)
            r8 = 1572864(0x180000, float:2.204052E-39)
            r9 = 0
            r6 = r1
            r1 = r3
            java.lang.String r3 = r6.f1002a
            r7 = r4
            r4 = r5
            V0.y r5 = r6.f1004c
            oi.a<kotlin.Unit> r6 = r6.f1006e
            r0.f(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r4 = r7
            r0 = r10
            goto L3a
        Ldb:
            p042bi.o.z()
            r11 = 0
            throw r11
        Le0:
            r7 = r4
            kotlin.Unit r14 = kotlin.Unit.f62964a
        Le3:
            r7.J()
            oi.a<kotlin.Unit> r14 = r11.f1211b
            if (r14 == 0) goto L11b
            Ba.C r0 = Ba.C.f988a
            z0.E1 r14 = Rb.n.f17008c
            java.lang.Object r1 = r7.y(r14)
            bc.l r1 = (p036bc.l) r1
            float r1 = r1.f35835u
            S.T0 r2 = new S.T0
            r2.<init>(r1, r1, r1, r1)
            Ba.j0 r1 = Ba.j0.f1143a
            java.lang.Object r14 = r7.y(r14)
            bc.l r14 = (p036bc.l) r14
            float r14 = r14.f35834t
            O0.i r13 = S.C2062f1.n(r13, r14)
            java.lang.Object r12 = r12.getValue()
            Ba.l0 r12 = (Ba.l0) r12
            O0.i r1 = Ba.j0.d(r13, r12)
            r5 = 3072(0xc00, float:4.305E-42)
            oi.a<kotlin.Unit> r3 = r11.f1211b
            r4 = r7
            r0.g(r1, r2, r3, r4, r5)
        L11b:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }
}
