package p466x0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class z0 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p507z1.X f82735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p507z1.X f82736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ I.C0.d f82737c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ I.C0.d f82738d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f82739e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ I.C0.d f82740f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ H0.h f82741g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p466x0.F0 f82742h;

    public z0(p507z1.X r1, p507z1.X r2, I.C0.d r3, I.C0.d r4, boolean r5, I.C0.d r6, H0.h r7, p466x0.F0 r8) {
            r0 = this;
            r0.<init>()
            r0.f82735a = r1
            r0.f82736b = r2
            r0.f82737c = r3
            r0.f82738d = r4
            r0.f82739e = r5
            r0.f82740f = r6
            r0.f82741g = r7
            r0.f82742h = r8
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r40, java.lang.Integer r41) {
            r39 = this;
            r0 = r39
            r4 = r40
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            r1 = r41
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r2 = r1 & 3
            r3 = 2
            r5 = 1
            if (r2 == r3) goto L16
            r2 = r5
            goto L17
        L16:
            r2 = 0
        L17:
            r1 = r1 & r5
            boolean r1 = r4.s(r1, r2)
            if (r1 == 0) goto L352
            I.C0$d r1 = r0.f82737c
            z0.C0 r1 = r1.f6585h
            java.lang.Object r1 = r1.getValue()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            z1.X r6 = new z1.X
            z1.X r2 = r0.f82735a
            z1.X r3 = r0.f82736b
            K1.k r7 = p507z1.M.f86299d
            z1.L r7 = r2.f86331a
            K1.k r8 = r7.f86281a
            z1.L r9 = r3.f86331a
            K1.k r10 = r9.f86281a
            boolean r11 = r8 instanceof K1.b
            K1.k$a r12 = K1.k.a.f9880a
            if (r11 != 0) goto L5f
            boolean r15 = r10 instanceof K1.b
            if (r15 != 0) goto L5f
            r40 = 16
            long r13 = r8.a()
            long r10 = r10.a()
            long r10 = F3.m.C(r13, r10, r1)
            int r8 = (r10 > r40 ? 1 : (r10 == r40 ? 0 : -1))
            if (r8 == 0) goto L5d
            K1.c r12 = new K1.c
            r12.<init>(r10)
        L5d:
            r14 = r12
            goto Lb0
        L5f:
            r40 = 16
            if (r11 == 0) goto La8
            boolean r11 = r10 instanceof K1.b
            if (r11 == 0) goto La8
            K1.b r8 = (K1.b) r8
            V0.d0 r11 = r8.f9857a
            K1.b r10 = (K1.b) r10
            V0.d0 r13 = r10.f9857a
            java.lang.Object r11 = p507z1.M.b(r1, r11, r13)
            V0.v r11 = (V0.AbstractC2555v) r11
            float r8 = r8.f9858b
            float r10 = r10.f9858b
            float r8 = O1.q.m(r8, r10, r1)
            if (r11 != 0) goto L80
            goto L5d
        L80:
            boolean r10 = r11 instanceof V0.i0
            if (r10 == 0) goto L96
            V0.i0 r11 = (V0.i0) r11
            long r10 = r11.f23277a
            long r10 = C3.C0984b.k(r10, r8)
            int r8 = (r10 > r40 ? 1 : (r10 == r40 ? 0 : -1))
            if (r8 == 0) goto L5d
            K1.c r12 = new K1.c
            r12.<init>(r10)
            goto L5d
        L96:
            boolean r10 = r11 instanceof V0.d0
            if (r10 == 0) goto La2
            K1.b r12 = new K1.b
            V0.d0 r11 = (V0.d0) r11
            r12.<init>(r11, r8)
            goto L5d
        La2:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        La8:
            java.lang.Object r8 = p507z1.M.b(r1, r8, r10)
            r12 = r8
            K1.k r12 = (K1.k) r12
            goto L5d
        Lb0:
            D1.f r8 = r7.f86286f
            D1.f r10 = r9.f86286f
            java.lang.Object r8 = p507z1.M.b(r1, r8, r10)
            r20 = r8
            D1.f r20 = (D1.f) r20
            long r10 = r7.f86282b
            long r12 = r9.f86282b
            long r15 = p507z1.M.c(r10, r12, r1)
            D1.p r8 = r7.f86283c
            if (r8 != 0) goto Lca
            D1.p r8 = D1.p.f2517d
        Lca:
            D1.p r10 = r9.f86283c
            if (r10 != 0) goto Ld0
            D1.p r10 = D1.p.f2517d
        Ld0:
            int r8 = r8.f2521a
            int r10 = r10.f2521a
            int r8 = O1.q.n(r1, r8, r10)
            r10 = 1000(0x3e8, float:1.401E-42)
            int r8 = p425ui.j.h(r8, r5, r10)
            D1.p r10 = new D1.p
            r10.<init>(r8)
            D1.n r8 = r7.f86284d
            D1.n r11 = r9.f86284d
            java.lang.Object r8 = p507z1.M.b(r1, r8, r11)
            r18 = r8
            D1.n r18 = (D1.n) r18
            D1.o r8 = r7.f86285e
            D1.o r11 = r9.f86285e
            java.lang.Object r8 = p507z1.M.b(r1, r8, r11)
            r19 = r8
            D1.o r19 = (D1.o) r19
            java.lang.String r8 = r7.f86287g
            java.lang.String r11 = r9.f86287g
            java.lang.Object r8 = p507z1.M.b(r1, r8, r11)
            r21 = r8
            java.lang.String r21 = (java.lang.String) r21
            long r11 = r7.f86288h
            r41 = r6
            long r5 = r9.f86288h
            long r22 = p507z1.M.c(r11, r5, r1)
            r5 = 0
            K1.a r6 = r7.f86289i
            if (r6 == 0) goto L119
            float r6 = r6.f9856a
            goto L11a
        L119:
            r6 = r5
        L11a:
            K1.a r8 = r9.f86289i
            if (r8 == 0) goto L120
            float r5 = r8.f9856a
        L120:
            float r5 = O1.q.m(r6, r5, r1)
            K1.l r6 = K1.l.f9881c
            K1.l r8 = r7.f86290j
            if (r8 != 0) goto L12b
            r8 = r6
        L12b:
            K1.l r11 = r9.f86290j
            if (r11 != 0) goto L130
            goto L131
        L130:
            r6 = r11
        L131:
            K1.l r11 = new K1.l
            float r12 = r8.f9882a
            float r13 = r6.f9882a
            float r12 = O1.q.m(r12, r13, r1)
            float r8 = r8.f9883b
            float r6 = r6.f9883b
            float r6 = O1.q.m(r8, r6, r1)
            r11.<init>(r12, r6)
            G1.c r6 = r7.f86291k
            G1.c r8 = r9.f86291k
            java.lang.Object r6 = p507z1.M.b(r1, r6, r8)
            r26 = r6
            G1.c r26 = (G1.c) r26
            long r12 = r7.l
            r17 = r10
            r25 = r11
            long r10 = r9.l
            long r27 = F3.m.C(r12, r10, r1)
            K1.i r6 = r7.f86292m
            K1.i r8 = r9.f86292m
            java.lang.Object r6 = p507z1.M.b(r1, r6, r8)
            r29 = r6
            K1.i r29 = (K1.i) r29
            V0.e0 r6 = r7.f86293n
            if (r6 != 0) goto L173
            V0.e0 r6 = new V0.e0
            r6.<init>()
        L173:
            V0.e0 r8 = r9.f86293n
            if (r8 != 0) goto L17c
            V0.e0 r8 = new V0.e0
            r8.<init>()
        L17c:
            V0.e0 r30 = new V0.e0
            long r10 = r6.f23246a
            long r12 = r8.f23246a
            long r31 = F3.m.C(r10, r12, r1)
            long r10 = r6.f23247b
            r24 = 32
            long r12 = r10 >> r24
            int r12 = (int) r12
            float r12 = java.lang.Float.intBitsToFloat(r12)
            r33 = r10
            long r10 = r8.f23247b
            r35 = r10
            long r10 = r35 >> r24
            int r10 = (int) r10
            float r10 = java.lang.Float.intBitsToFloat(r10)
            float r10 = O1.q.m(r12, r10, r1)
            r37 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r11 = r33 & r37
            int r11 = (int) r11
            float r11 = java.lang.Float.intBitsToFloat(r11)
            long r12 = r35 & r37
            int r12 = (int) r12
            float r12 = java.lang.Float.intBitsToFloat(r12)
            float r11 = O1.q.m(r11, r12, r1)
            int r10 = java.lang.Float.floatToRawIntBits(r10)
            long r12 = (long) r10
            int r10 = java.lang.Float.floatToRawIntBits(r11)
            long r10 = (long) r10
            long r12 = r12 << r24
            long r10 = r10 & r37
            long r33 = r12 | r10
            float r6 = r6.f23248c
            float r8 = r8.f23248c
            float r35 = O1.q.m(r6, r8, r1)
            r30.<init>(r31, r33, r35)
            z1.C r8 = r7.f86294o
            if (r8 != 0) goto L1df
            z1.C r10 = r9.f86294o
            if (r10 != 0) goto L1df
            r31 = 0
            goto L1e5
        L1df:
            if (r8 != 0) goto L1e3
            z1.C r8 = p507z1.C.f86238a
        L1e3:
            r31 = r8
        L1e5:
            X0.f r7 = r7.f86295p
            X0.f r8 = r9.f86295p
            java.lang.Object r7 = p507z1.M.b(r1, r7, r8)
            r32 = r7
            X0.f r32 = (X0.f) r32
            z1.L r13 = new z1.L
            K1.a r7 = new K1.a
            r7.<init>(r5)
            r24 = r7
            r13.<init>(r14, r15, r17, r18, r19, r20, r21, r22, r24, r25, r26, r27, r29, r30, r31, r32)
            int r5 = p507z1.C7037z.f86430b
            z1.y r14 = new z1.y
            z1.y r2 = r2.f86332b
            int r5 = r2.f86420a
            K1.h r7 = new K1.h
            r7.<init>(r5)
            z1.y r3 = r3.f86332b
            int r5 = r3.f86420a
            K1.h r8 = new K1.h
            r8.<init>(r5)
            java.lang.Object r5 = p507z1.M.b(r1, r7, r8)
            K1.h r5 = (K1.h) r5
            int r15 = r5.f9874a
            K1.j r5 = new K1.j
            int r7 = r2.f86421b
            r5.<init>(r7)
            K1.j r7 = new K1.j
            int r8 = r3.f86421b
            r7.<init>(r8)
            java.lang.Object r5 = p507z1.M.b(r1, r5, r7)
            K1.j r5 = (K1.j) r5
            int r5 = r5.f9879a
            long r7 = r2.f86422c
            long r9 = r3.f86422c
            long r17 = p507z1.M.c(r7, r9, r1)
            K1.m r7 = r2.f86423d
            if (r7 != 0) goto L23f
            K1.m r7 = K1.m.f9884c
        L23f:
            K1.m r8 = r3.f86423d
            if (r8 != 0) goto L245
            K1.m r8 = K1.m.f9884c
        L245:
            K1.m r9 = new K1.m
            long r10 = r7.f9885a
            r16 = r7
            long r6 = r8.f9885a
            long r6 = p507z1.M.c(r10, r6, r1)
            r10 = r16
            long r10 = r10.f9886b
            r25 = r13
            long r12 = r8.f9886b
            long r10 = p507z1.M.c(r10, r12, r1)
            r9.<init>(r6, r10)
            z1.B r6 = r2.f86424e
            z1.B r7 = r3.f86424e
            if (r6 != 0) goto L26b
            if (r7 != 0) goto L26b
            r20 = 0
            goto L2af
        L26b:
            if (r6 != 0) goto L26f
            z1.B r6 = p507z1.B.f86235c
        L26f:
            if (r7 != 0) goto L273
            z1.B r7 = p507z1.B.f86235c
        L273:
            boolean r8 = r6.f86236a
            boolean r10 = r7.f86236a
            if (r8 != r10) goto L27c
            r20 = r6
            goto L2af
        L27c:
            z1.B r8 = new z1.B
            z1.m r10 = new z1.m
            int r11 = r6.f86237b
            r10.<init>(r11)
            z1.m r11 = new z1.m
            int r12 = r7.f86237b
            r11.<init>(r12)
            java.lang.Object r10 = p507z1.M.b(r1, r10, r11)
            z1.m r10 = (p507z1.C7025m) r10
            int r10 = r10.f86381a
            boolean r6 = r6.f86236a
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            boolean r7 = r7.f86236a
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            java.lang.Object r6 = p507z1.M.b(r1, r6, r7)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            r8.<init>(r10, r6)
            r20 = r8
        L2af:
            K1.f r6 = r2.f86425f
            K1.f r7 = r3.f86425f
            java.lang.Object r6 = p507z1.M.b(r1, r6, r7)
            r21 = r6
            K1.f r21 = (K1.f) r21
            K1.e r6 = new K1.e
            int r7 = r2.f86426g
            r6.<init>(r7)
            K1.e r7 = new K1.e
            int r8 = r3.f86426g
            r7.<init>(r8)
            java.lang.Object r6 = p507z1.M.b(r1, r6, r7)
            K1.e r6 = (K1.e) r6
            int r6 = r6.f9863a
            K1.d r7 = new K1.d
            int r8 = r2.f86427h
            r7.<init>(r8)
            K1.d r8 = new K1.d
            int r10 = r3.f86427h
            r8.<init>(r10)
            java.lang.Object r7 = p507z1.M.b(r1, r7, r8)
            K1.d r7 = (K1.d) r7
            int r7 = r7.f9860a
            K1.n r2 = r2.f86428i
            K1.n r3 = r3.f86428i
            java.lang.Object r1 = p507z1.M.b(r1, r2, r3)
            r24 = r1
            K1.n r24 = (K1.n) r24
            r16 = r5
            r22 = r6
            r23 = r7
            r19 = r9
            r14.<init>(r15, r16, r17, r19, r20, r21, r22, r23, r24)
            r6 = r41
            r13 = r25
            r6.<init>(r13, r14)
            boolean r1 = r0.f82739e
            if (r1 == 0) goto L32d
            I.C0$d r1 = r0.f82740f
            z0.C0 r1 = r1.f6585h
            java.lang.Object r1 = r1.getValue()
            V0.y r1 = (V0.C2558y) r1
            long r7 = r1.f23313a
            r21 = 0
            r22 = 16777214(0xfffffe, float:2.3509884E-38)
            r9 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r19 = 0
            r20 = 0
            z1.X r6 = p507z1.X.a(r6, r7, r9, r11, r12, r13, r15, r16, r17, r19, r20, r21, r22)
        L32d:
            r2 = r6
            I.C0$d r1 = r0.f82738d
            z0.C0 r1 = r1.f6585h
            java.lang.Object r1 = r1.getValue()
            V0.y r1 = (V0.C2558y) r1
            long r5 = r1.f23313a
            x0.y0 r1 = new x0.y0
            H0.h r3 = r0.f82741g
            x0.F0 r0 = r0.f82742h
            r1.<init>(r3, r0)
            r0 = 1157484991(0x44fdd1bf, float:2030.5546)
            r3 = 1
            H0.h r3 = H0.i.c(r0, r3, r1, r4)
            r0 = r5
            r5 = 384(0x180, float:5.38E-43)
            p466x0.G0.b(r0, r2, r3, r4, r5)
            goto L355
        L352:
            r4.I()
        L355:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
