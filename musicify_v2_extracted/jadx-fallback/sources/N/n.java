package N;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final N.d f12642a = null;

    static {
            S1.U r0 = S1.U.Inherit
            z0.T r0 = S1.C2116k.f19054a
            S1.U r0 = S1.U.Inherit
            S1.U r0 = S1.U.Inherit
            N.d r1 = new N.d
            long r2 = V0.C2558y.f23307e
            long r4 = V0.C2558y.f23304b
            r0 = 1052938076(0x3ec28f5c, float:0.38)
            long r8 = V0.C2558y.b(r4, r0)
            long r10 = V0.C2558y.b(r4, r0)
            r6 = r4
            r1.<init>(r2, r4, r6, r8, r10)
            N.n.f12642a = r1
            return
    }

    public static final void a(N.d r13, O0.i r14, H0.h r15, p506z0.InterfaceC6988n r16, int r17) {
            r7 = r15
            r8 = r17
            r1 = -527864079(0xffffffffe0896ef1, float:-7.922494E19)
            r2 = r16
            z0.q r9 = r2.i(r1)
            r1 = r8 & 6
            if (r1 != 0) goto L1b
            boolean r1 = r9.O(r13)
            if (r1 == 0) goto L18
            r1 = 4
            goto L19
        L18:
            r1 = 2
        L19:
            r1 = r1 | r8
            goto L1c
        L1b:
            r1 = r8
        L1c:
            r2 = r8 & 48
            if (r2 != 0) goto L2c
            boolean r2 = r9.O(r14)
            if (r2 == 0) goto L29
            r2 = 32
            goto L2b
        L29:
            r2 = 16
        L2b:
            r1 = r1 | r2
        L2c:
            r2 = r8 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L3c
            boolean r2 = r9.C(r15)
            if (r2 == 0) goto L39
            r2 = 256(0x100, float:3.59E-43)
            goto L3b
        L39:
            r2 = 128(0x80, float:1.8E-43)
        L3b:
            r1 = r1 | r2
        L3c:
            r10 = r1
            r1 = r10 & 147(0x93, float:2.06E-43)
            r11 = 1
            r2 = 146(0x92, float:2.05E-43)
            r12 = 0
            if (r1 == r2) goto L47
            r1 = r11
            goto L48
        L47:
            r1 = r12
        L48:
            r2 = r10 & 1
            boolean r1 = r9.s(r2, r1)
            if (r1 == 0) goto Lde
            float r1 = N.h.f12611d
            float r2 = N.h.f12612e
            a0.g r2 = p003a0.h.a(r2)
            r3 = 0
            r4 = 0
            r6 = 28
            r0 = r14
            O0.i r1 = S0.w.a(r0, r1, r2, r3, r4, r6)
            long r2 = r13.f12595a
            V0.a0$a r4 = V0.a0.f23213a
            O0.i r1 = K.C1565w.b(r1, r2, r4)
            S.r0 r2 = S.EnumC2088r0.Max
            O0.i r1 = S.C2087q0.b(r1, r2)
            float r2 = N.h.f12616i
            r3 = 0
            O0.i r1 = S.O0.h(r1, r3, r2, r11)
            K.p1 r2 = K.i1.b(r9)
            O0.i r1 = K.i1.c(r1, r2, r11, r11)
            int r2 = r10 << 3
            r2 = r2 & 7168(0x1c00, float:1.0045E-41)
            S.e$l r3 = S.C2057e.f18733c
            O0.e$a r4 = O0.c.a.f14350m
            S.z r3 = S.C2099x.a(r3, r4, r9, r12)
            long r4 = r9.f86140T
            int r4 = java.lang.Long.hashCode(r4)
            z0.J0 r5 = r9.T()
            O0.i r1 = O0.h.c(r1, r9)
            o1.g$a r6 = p291o1.InterfaceC5563g.f66765I
            r6.getClass()
            o1.E$a r6 = p291o1.InterfaceC5563g.a.f66767b
            r9.G()
            boolean r10 = r9.f86139S
            if (r10 == 0) goto Lab
            r9.H(r6)
            goto Lae
        Lab:
            r9.r()
        Lae:
            o1.g$a$c r6 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r3, r6, r9)
            o1.g$a$e r3 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r5, r3, r9)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            o1.g$a$b r4 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r9, r3, r4)
            o1.g$a$a r3 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r9, r3)
            o1.g$a$d r3 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r1, r3, r9)
            S.B r1 = S.B.f18549a
            int r2 = r2 >> 6
            r2 = r2 & 112(0x70, float:1.57E-43)
            r2 = r2 | 6
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r15.invoke(r1, r9, r2)
            r9.Y(r11)
            goto Le1
        Lde:
            r9.I()
        Le1:
            z0.S0 r1 = r9.a0()
            if (r1 == 0) goto Lee
            N.k r2 = new N.k
            r2.<init>(r13, r14, r15, r8)
            r1.f85921d = r2
        Lee:
            return
    }

    public static final void b(O0.i r8, N.d r9, p308oi.l<? super N.g, kotlin.Unit> r10, p506z0.InterfaceC6988n r11, int r12, int r13) {
            r0 = -625529233(0xffffffffdab72e6f, float:-2.5780488E16)
            z0.q r11 = r11.i(r0)
            r0 = r13 & 1
            if (r0 == 0) goto Le
            r1 = r12 | 6
            goto L18
        Le:
            boolean r1 = r11.O(r8)
            if (r1 == 0) goto L16
            r1 = 4
            goto L17
        L16:
            r1 = 2
        L17:
            r1 = r1 | r12
        L18:
            r2 = r13 & 2
            if (r2 == 0) goto L1f
            r1 = r1 | 48
            goto L2b
        L1f:
            boolean r3 = r11.O(r9)
            if (r3 == 0) goto L28
            r3 = 32
            goto L2a
        L28:
            r3 = 16
        L2a:
            r1 = r1 | r3
        L2b:
            boolean r3 = r11.C(r10)
            if (r3 == 0) goto L34
            r3 = 256(0x100, float:3.59E-43)
            goto L36
        L34:
            r3 = 128(0x80, float:1.8E-43)
        L36:
            r1 = r1 | r3
            r3 = r1 & 147(0x93, float:2.06E-43)
            r4 = 146(0x92, float:2.05E-43)
            r5 = 1
            if (r3 == r4) goto L40
            r3 = r5
            goto L41
        L40:
            r3 = 0
        L41:
            r4 = r1 & 1
            boolean r3 = r11.s(r4, r3)
            if (r3 == 0) goto L6e
            if (r0 == 0) goto L4d
            O0.i$a r8 = O0.i.a.f14365a
        L4d:
            if (r2 == 0) goto L51
            N.d r9 = N.n.f12642a
        L51:
            N.i r0 = new N.i
            r0.<init>(r10, r9)
            r2 = -250345048(0xfffffffff11409a8, float:-7.330473E29)
            H0.h r0 = H0.i.c(r2, r5, r0, r11)
            int r2 = r1 >> 3
            r2 = r2 & 14
            r2 = r2 | 384(0x180, float:5.38E-43)
            int r1 = r1 << 3
            r1 = r1 & 112(0x70, float:1.57E-43)
            r1 = r1 | r2
            a(r9, r8, r0, r11, r1)
        L6b:
            r3 = r8
            r4 = r9
            goto L72
        L6e:
            r11.I()
            goto L6b
        L72:
            z0.S0 r8 = r11.a0()
            if (r8 == 0) goto L82
            N.j r2 = new N.j
            r5 = r10
            r6 = r12
            r7 = r13
            r2.<init>(r3, r4, r5, r6, r7)
            r8.f85921d = r2
        L82:
            return
    }

    public static final void c(java.lang.String r39, boolean r40, N.d r41, O0.i r42, p308oi.q r43, p308oi.a r44, p506z0.InterfaceC6988n r45, int r46) {
            r1 = r40
            r6 = r41
            r7 = r43
            r8 = r44
            r9 = r46
            r10 = 1
            r0 = -2001167027(0xffffffff88b89d4d, float:-1.1111078E-33)
            r2 = r45
            z0.q r11 = r2.i(r0)
            r0 = r9 & 6
            r12 = 2
            r2 = r39
            if (r0 != 0) goto L26
            boolean r0 = r11.O(r2)
            if (r0 == 0) goto L23
            r0 = 4
            goto L24
        L23:
            r0 = r12
        L24:
            r0 = r0 | r9
            goto L27
        L26:
            r0 = r9
        L27:
            r3 = r9 & 48
            r4 = 32
            if (r3 != 0) goto L38
            boolean r3 = r11.c(r1)
            if (r3 == 0) goto L35
            r3 = r4
            goto L37
        L35:
            r3 = 16
        L37:
            r0 = r0 | r3
        L38:
            r3 = r9 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L48
            boolean r3 = r11.O(r6)
            if (r3 == 0) goto L45
            r3 = 256(0x100, float:3.59E-43)
            goto L47
        L45:
            r3 = 128(0x80, float:1.8E-43)
        L47:
            r0 = r0 | r3
        L48:
            r3 = r9 & 3072(0xc00, float:4.305E-42)
            if (r3 != 0) goto L5b
            r3 = r42
            boolean r5 = r11.O(r3)
            if (r5 == 0) goto L57
            r5 = 2048(0x800, float:2.87E-42)
            goto L59
        L57:
            r5 = 1024(0x400, float:1.435E-42)
        L59:
            r0 = r0 | r5
            goto L5d
        L5b:
            r3 = r42
        L5d:
            r5 = r9 & 24576(0x6000, float:3.4438E-41)
            if (r5 != 0) goto L6d
            boolean r5 = r11.C(r7)
            if (r5 == 0) goto L6a
            r5 = 16384(0x4000, float:2.2959E-41)
            goto L6c
        L6a:
            r5 = 8192(0x2000, float:1.148E-41)
        L6c:
            r0 = r0 | r5
        L6d:
            r5 = 196608(0x30000, float:2.75506E-40)
            r5 = r5 & r9
            r13 = 131072(0x20000, float:1.83671E-40)
            if (r5 != 0) goto L7f
            boolean r5 = r11.C(r8)
            if (r5 == 0) goto L7c
            r5 = r13
            goto L7e
        L7c:
            r5 = 65536(0x10000, float:9.1835E-41)
        L7e:
            r0 = r0 | r5
        L7f:
            r14 = r0
            r0 = 74899(0x12493, float:1.04956E-40)
            r0 = r0 & r14
            r5 = 74898(0x12492, float:1.04954E-40)
            if (r0 == r5) goto L8b
            r0 = r10
            goto L8c
        L8b:
            r0 = 0
        L8c:
            r5 = r14 & 1
            boolean r0 = r11.s(r5, r0)
            if (r0 == 0) goto L1f6
            O0.e$b r0 = N.h.f12613f
            S.e$k r5 = S.C2057e.f18731a
            float r5 = N.h.f12615h
            S.e$j r10 = S.C2057e.g(r5)
            r15 = r14 & 112(0x70, float:1.57E-43)
            if (r15 != r4) goto La4
            r4 = 1
            goto La5
        La4:
            r4 = 0
        La5:
            r15 = 458752(0x70000, float:6.42848E-40)
            r15 = r15 & r14
            if (r15 != r13) goto Lac
            r13 = 1
            goto Lad
        Lac:
            r13 = 0
        Lad:
            r4 = r4 | r13
            java.lang.Object r13 = r11.A()
            if (r4 != 0) goto Lb8
            z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
            if (r13 != r4) goto Lc0
        Lb8:
            N.l r13 = new N.l
            r13.<init>(r8, r1)
            r11.t(r13)
        Lc0:
            r4 = r13
            oi.a r4 = (p308oi.a) r4
            r13 = r5
            r5 = 12
            r3 = 0
            r15 = r13
            r13 = r0
            r0 = r42
            O0.i r3 = K.U.c(r0, r1, r2, r3, r4, r5)
            r0 = 1065353216(0x3f800000, float:1.0)
            O0.i r1 = S.C2062f1.e(r3, r0)
            float r2 = N.h.f12608a
            float r3 = N.h.f12609b
            float r4 = N.h.f12610c
            O0.i r1 = S.C2062f1.q(r1, r2, r4, r3, r4)
            r2 = 0
            O0.i r1 = S.O0.h(r1, r15, r2, r12)
            r2 = 54
            S.a1 r2 = S.Y0.a(r10, r13, r11, r2)
            long r3 = r11.f86140T
            int r3 = java.lang.Long.hashCode(r3)
            z0.J0 r4 = r11.T()
            O0.i r1 = O0.h.c(r1, r11)
            o1.g$a r5 = p291o1.InterfaceC5563g.f66765I
            r5.getClass()
            o1.E$a r5 = p291o1.InterfaceC5563g.a.f66767b
            r11.G()
            boolean r10 = r11.f86139S
            if (r10 == 0) goto L10a
            r11.H(r5)
            goto L10d
        L10a:
            r11.r()
        L10d:
            o1.g$a$c r10 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r2, r10, r11)
            o1.g$a$e r2 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r4, r2, r11)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            o1.g$a$b r4 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r11, r3, r4)
            o1.g$a$a r3 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r11, r3)
            o1.g$a$d r12 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r1, r12, r11)
            if (r7 != 0) goto L137
            r1 = -1597947094(0xffffffffa0c1432a, float:-3.2739917E-19)
            r11.P(r1)
            r1 = 0
            r11.Y(r1)
            goto L19b
        L137:
            r1 = -1597947093(0xffffffffa0c1432b, float:-3.273992E-19)
            r11.P(r1)
            O0.i$a r15 = O0.i.a.f14365a
            float r16 = N.h.f12617j
            r20 = 2
            r17 = 0
            r18 = r16
            r19 = r16
            O0.i r1 = S.C2062f1.m(r15, r16, r17, r18, r19, r20)
            O0.e r13 = O0.c.a.f14339a
            r15 = 0
            m1.a0 r13 = S.C2076l.d(r13, r15)
            r16 = r1
            long r0 = r11.f86140T
            int r0 = java.lang.Long.hashCode(r0)
            z0.J0 r1 = r11.T()
            r15 = r16
            O0.i r15 = O0.h.c(r15, r11)
            r11.G()
            boolean r8 = r11.f86139S
            if (r8 == 0) goto L171
            r11.H(r5)
            goto L174
        L171:
            r11.r()
        L174:
            p506z0.H1.c(r13, r10, r11)
            p506z0.H1.c(r1, r2, r11)
            J3.C1366x.f(r0, r11, r4, r11, r3)
            p506z0.H1.c(r15, r12, r11)
            if (r40 == 0) goto L185
            long r0 = r6.f12597c
            goto L187
        L185:
            long r0 = r6.f12599e
        L187:
            V0.y r2 = new V0.y
            r2.<init>(r0)
            r15 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r15)
            r7.invoke(r2, r11, r0)
            r0 = 1
            r11.Y(r0)
            r11.Y(r15)
        L19b:
            if (r40 == 0) goto L1a2
            long r0 = r6.f12596b
        L19f:
            r24 = r0
            goto L1a5
        L1a2:
            long r0 = r6.f12598d
            goto L19f
        L1a5:
            z1.X r23 = new z1.X
            long r26 = N.h.f12619m
            D1.p r28 = N.h.f12620n
            long r32 = N.h.f12622p
            int r34 = N.h.f12614g
            long r36 = N.h.f12621o
            r35 = 0
            r38 = 16613240(0xfd7f78, float:2.3280108E-38)
            r29 = 0
            r30 = 0
            r31 = 0
            r23.<init>(r24, r26, r28, r29, r30, r31, r32, r34, r35, r36, r38)
            r15 = 1065353216(0x3f800000, float:1.0)
            double r0 = (double) r15
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L1c9
            goto L1ce
        L1c9:
            java.lang.String r0 = "invalid weight; must be greater than zero"
            T.a.a(r0)
        L1ce:
            S.x0 r12 = new S.x0
            r0 = 1
            r12.<init>(r15, r0)
            r0 = r14 & 14
            r1 = 1572864(0x180000, float:2.204052E-39)
            r21 = r0 | r1
            r18 = 0
            r19 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 1
            r22 = 952(0x3b8, float:1.334E-42)
            r20 = r11
            r13 = r23
            r11 = r39
            p024b0.S.b(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            r0 = r20
            r1 = 1
            r0.Y(r1)
            goto L1fa
        L1f6:
            r0 = r11
            r0.I()
        L1fa:
            z0.S0 r8 = r0.a0()
            if (r8 == 0) goto L212
            N.m r0 = new N.m
            r1 = r39
            r2 = r40
            r4 = r42
            r3 = r6
            r5 = r7
            r7 = r9
            r6 = r44
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.f85921d = r0
        L212:
            return
    }
}
