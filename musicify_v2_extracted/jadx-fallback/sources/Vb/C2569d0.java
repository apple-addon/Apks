package Vb;

/* JADX INFO: renamed from: Vb.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2569d0 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Integer f23890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f23891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f23892c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f23893d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f23894e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f23895f;

    public C2569d0(java.lang.Integer r1, boolean r2, java.lang.String r3, java.lang.String r4, boolean r5, java.lang.String r6) {
            r0 = this;
            r0.<init>()
            r0.f23890a = r1
            r0.f23891b = r2
            r0.f23892c = r3
            r0.f23893d = r4
            r0.f23894e = r5
            r0.f23895f = r6
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r51, java.lang.Integer r52) {
            r50 = this;
            r0 = r50
            r1 = r51
            z0.n r1 = (p506z0.InterfaceC6988n) r1
            r2 = r52
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r2 = r2 & 3
            r3 = 2
            if (r2 != r3) goto L1f
            boolean r2 = r1.j()
            if (r2 != 0) goto L1a
            goto L1f
        L1a:
            r1.I()
            goto L338
        L1f:
            r2 = -260037569(0xfffffffff080243f, float:-3.172632E29)
            r1.P(r2)
            S.q r2 = S.C2086q.f18836a
            O0.i$a r4 = O0.i.a.f14365a
            r10 = 1065353216(0x3f800000, float:1.0)
            r26 = 0
            java.lang.Integer r5 = r0.f23890a
            if (r5 == 0) goto L1a7
            z0.E1 r6 = Rb.n.f17009d
            java.lang.Object r6 = r1.y(r6)
            bc.a r6 = (p036bc.a) r6
            long r11 = r6.f35667z
            r6 = -260034364(0xfffffffff08030c4, float:-3.173843E29)
            r1.P(r6)
            java.lang.Object r6 = r1.A()
            z0.n$a$a r7 = p506z0.InterfaceC6988n.a.f86081a
            if (r6 != r7) goto L7c
            r6 = 1056964608(0x3f000000, float:0.5)
            java.lang.Float r6 = java.lang.Float.valueOf(r6)
            V0.y r7 = new V0.y
            r7.<init>(r11)
            kotlin.Pair r8 = new kotlin.Pair
            r8.<init>(r6, r7)
            java.lang.Float r6 = java.lang.Float.valueOf(r10)
            r7 = 1045220557(0x3e4ccccd, float:0.2)
            long r13 = V0.C2558y.b(r11, r7)
            V0.y r7 = new V0.y
            r7.<init>(r13)
            kotlin.Pair r9 = new kotlin.Pair
            r9.<init>(r6, r7)
            kotlin.Pair[] r6 = new kotlin.Pair[]{r8, r9}
            r7 = 14
            r8 = 0
            V0.S r6 = V0.AbstractC2555v.a.h(r6, r8, r8, r7)
            r1.t(r6)
        L7c:
            V0.v r6 = (V0.AbstractC2555v) r6
            r1.J()
            z0.E1 r7 = Rb.n.f17010e
            java.lang.Object r7 = r1.y(r7)
            bc.g r7 = (p036bc.g) r7
            g8.a r7 = r7.f35693F
            g8.a r7 = r7.c(r1)
            z1.X r7 = r7.d(r1)
            z1.L r8 = r7.f86331a
            K1.k r9 = r8.f86281a
            float r9 = r9.getAlpha()
            z1.y r13 = r7.f86332b
            int r15 = r13.f86420a
            z1.X r21 = new z1.X
            z1.L r27 = new z1.L
            z1.D r7 = r7.f86333c
            if (r7 == 0) goto Lac
            z1.C r14 = r7.f86239a
            r45 = r14
            goto Lae
        Lac:
            r45 = r26
        Lae:
            K1.k$a r14 = K1.k.a.f9880a
            if (r6 != 0) goto Lb7
            r47 = r11
        Lb4:
            r28 = r14
            goto Ldf
        Lb7:
            boolean r3 = r6 instanceof V0.i0
            if (r3 == 0) goto Ld1
            V0.i0 r6 = (V0.i0) r6
            r47 = r11
            long r10 = r6.f23277a
            long r9 = C3.C0984b.k(r10, r9)
            r11 = 16
            int r3 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r3 == 0) goto Lb4
            K1.c r14 = new K1.c
            r14.<init>(r9)
            goto Lb4
        Ld1:
            r47 = r11
            boolean r3 = r6 instanceof V0.d0
            if (r3 == 0) goto L1a1
            K1.b r14 = new K1.b
            V0.d0 r6 = (V0.d0) r6
            r14.<init>(r6, r9)
            goto Lb4
        Ldf:
            V0.e0 r3 = r8.f86293n
            X0.f r6 = r8.f86295p
            long r9 = r8.f86282b
            D1.p r11 = r8.f86283c
            D1.n r12 = r8.f86284d
            D1.o r14 = r8.f86285e
            r25 = r1
            D1.f r1 = r8.f86286f
            r34 = r1
            java.lang.String r1 = r8.f86287g
            r44 = r3
            r49 = r4
            long r3 = r8.f86288h
            r35 = r1
            K1.a r1 = r8.f86289i
            r38 = r1
            K1.l r1 = r8.f86290j
            r39 = r1
            G1.c r1 = r8.f86291k
            r36 = r3
            long r3 = r8.l
            K1.i r8 = r8.f86292m
            r40 = r1
            r41 = r3
            r46 = r6
            r43 = r8
            r29 = r9
            r31 = r11
            r32 = r12
            r33 = r14
            r27.<init>(r28, r29, r31, r32, r33, r34, r35, r36, r38, r39, r40, r41, r43, r44, r45, r46)
            r1 = r27
            z1.y r14 = new z1.y
            if (r7 == 0) goto L129
            z1.B r3 = r7.f86240b
            r20 = r3
            goto L12b
        L129:
            r20 = r26
        L12b:
            int r3 = r13.f86427h
            K1.n r4 = r13.f86428i
            int r6 = r13.f86421b
            long r8 = r13.f86422c
            K1.m r10 = r13.f86423d
            K1.f r11 = r13.f86425f
            int r12 = r13.f86426g
            r23 = r3
            r24 = r4
            r16 = r6
            r17 = r8
            r19 = r10
            r22 = r12
            r3 = r21
            r21 = r11
            r14.<init>(r15, r16, r17, r19, r20, r21, r22, r23, r24)
            r3.<init>(r1, r14, r7)
            java.util.Locale r1 = java.util.Locale.getDefault()
            java.text.NumberFormat r1 = java.text.NumberFormat.getInstance(r1)
            java.lang.String r1 = r1.format(r5)
            float r6 = Vb.C2573f0.f23908a
            float r5 = Vb.C2573f0.f23909b
            r8 = 0
            r9 = 12
            r7 = 0
            r4 = r49
            O0.i r5 = S.O0.j(r4, r5, r6, r7, r8, r9)
            O0.e r4 = O0.c.a.f14339a
            O0.i r4 = r2.a(r5, r4)
            kotlin.jvm.internal.l.d(r1)
            r24 = 0
            r22 = r25
            r25 = 131064(0x1fff8, float:1.8366E-40)
            r5 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r23 = 0
            r28 = r2
            r21 = r3
            r2 = r4
            r3 = r47
            r0 = r49
            r27 = 2
            p446w0.S5.b(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            r1 = r22
            goto L1ac
        L1a1:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L1a7:
            r28 = r2
            r27 = r3
            r0 = r4
        L1ac:
            r1.J()
            float r2 = Vb.C2573f0.f23909b
            O0.i r0 = S.O0.f(r0, r2)
            r2 = 1065353216(0x3f800000, float:1.0)
            O0.i r0 = S.C2062f1.e(r0, r2)
            O0.e r2 = O0.c.a.f14345g
            r3 = r28
            O0.i r0 = r3.a(r0, r2)
            r2 = r50
            boolean r3 = r2.f23891b
            if (r3 == 0) goto L1cc
            O0.e$a r3 = O0.c.a.f14351n
            goto L1ce
        L1cc:
            O0.e$a r3 = O0.c.a.f14350m
        L1ce:
            S.e$l r4 = S.C2057e.f18733c
            r5 = 0
            S.z r3 = S.C2099x.a(r4, r3, r1, r5)
            long r4 = r1.m()
            int r4 = java.lang.Long.hashCode(r4)
            z0.J0 r5 = r1.q()
            O0.i r0 = O0.h.c(r0, r1)
            o1.g$a r6 = p291o1.InterfaceC5563g.f66765I
            r6.getClass()
            o1.E$a r6 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r7 = r1.k()
            if (r7 == 0) goto L33b
            r1.G()
            boolean r7 = r1.g()
            if (r7 == 0) goto L1ff
            r1.H(r6)
            goto L202
        L1ff:
            r1.r()
        L202:
            o1.g$a$c r6 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r3, r6, r1)
            o1.g$a$e r3 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r5, r3, r1)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            o1.g$a$b r4 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r1, r3, r4)
            o1.g$a$a r3 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r1, r3)
            o1.g$a$d r3 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r0, r3, r1)
            r0 = -1562856263(0xffffffffa2d8b4b9, float:-5.8738265E-18)
            r1.P(r0)
            java.lang.String r0 = r2.f23892c
            if (r0 == 0) goto L269
            z0.E1 r3 = Rb.n.f17009d
            java.lang.Object r3 = r1.y(r3)
            bc.a r3 = (p036bc.a) r3
            long r3 = r3.f35667z
            z0.E1 r5 = Rb.n.f17010e
            java.lang.Object r5 = r1.y(r5)
            bc.g r5 = (p036bc.g) r5
            g8.a r5 = r5.f35717u
            z1.X r21 = r5.d(r1)
            r24 = 24960(0x6180, float:3.4976E-41)
            r25 = 110586(0x1affa, float:1.54964E-40)
            r2 = 0
            r5 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r16 = 2
            r17 = 0
            r18 = 2
            r19 = 0
            r20 = 0
            r23 = 0
            r22 = r1
            r1 = r0
            r0 = r50
            p446w0.S5.b(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            r1 = r22
            goto L26a
        L269:
            r0 = r2
        L26a:
            r1.J()
            r2 = -1562843408(0xffffffffa2d8e6f0, float:-5.879143E-18)
            r1.P(r2)
            r26 = 1
            r28 = 2147483647(0x7fffffff, float:NaN)
            java.lang.String r2 = r0.f23893d
            boolean r3 = r0.f23894e
            if (r2 == 0) goto L2d8
            z0.E1 r4 = Rb.n.f17009d
            java.lang.Object r4 = r1.y(r4)
            bc.a r4 = (p036bc.a) r4
            long r4 = r4.f35667z
            z0.E1 r6 = Rb.n.f17010e
            java.lang.Object r6 = r1.y(r6)
            bc.g r6 = (p036bc.g) r6
            g8.a r6 = r6.w
            z1.X r21 = r6.d(r1)
            if (r3 == 0) goto L29b
            r16 = r27
            goto L29d
        L29b:
            r16 = r26
        L29d:
            if (r3 == 0) goto L2a2
            r18 = r26
            goto L2a4
        L2a2:
            r18 = r28
        L2a4:
            r24 = 0
            r25 = 110586(0x1affa, float:1.54964E-40)
            r22 = r1
            r1 = r2
            r2 = 0
            r7 = r3
            r3 = r4
            r5 = 0
            r8 = r7
            r7 = 0
            r9 = r8
            r8 = 0
            r10 = r9
            r9 = 0
            r12 = r10
            r10 = 0
            r13 = r12
            r12 = 0
            r14 = r13
            r13 = 0
            r17 = r14
            r14 = 0
            r19 = r17
            r17 = 0
            r20 = r19
            r19 = 0
            r23 = r20
            r20 = 0
            r29 = r23
            r23 = 0
            p446w0.S5.b(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            r1 = r22
            goto L2da
        L2d8:
            r29 = r3
        L2da:
            r1.J()
            r2 = -1562827856(0xffffffffa2d923b0, float:-5.8855753E-18)
            r1.P(r2)
            java.lang.String r0 = r0.f23895f
            if (r0 == 0) goto L330
            z0.E1 r2 = Rb.n.f17009d
            java.lang.Object r2 = r1.y(r2)
            bc.a r2 = (p036bc.a) r2
            long r2 = r2.f35667z
            z0.E1 r4 = Rb.n.f17010e
            java.lang.Object r4 = r1.y(r4)
            bc.g r4 = (p036bc.g) r4
            g8.a r4 = r4.w
            z1.X r20 = r4.d(r1)
            if (r29 == 0) goto L304
            r15 = r27
            goto L306
        L304:
            r15 = r26
        L306:
            if (r29 == 0) goto L30b
            r17 = r26
            goto L30d
        L30b:
            r17 = r28
        L30d:
            r23 = 0
            r24 = 110586(0x1affa, float:1.54964E-40)
            r22 = r1
            r1 = 0
            r4 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r16 = 0
            r18 = 0
            r19 = 0
            r21 = r22
            r22 = 0
            p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            r22 = r21
            goto L332
        L330:
            r22 = r1
        L332:
            r22.J()
            r22.u()
        L338:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L33b:
            Nj.K.g()
            throw r26
    }
}
