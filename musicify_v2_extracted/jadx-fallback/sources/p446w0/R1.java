package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class R1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final O0.i f78543a = null;

    static {
            O0.i$a r0 = O0.i.a.f14365a
            float r1 = p486y0.N.f84309d
            O0.i r0 = S.C2062f1.n(r0, r1)
            p446w0.R1.f78543a = r0
            return
    }

    public static final void a(V0.C2541g r9, O0.i r10, long r11, p506z0.InterfaceC6988n r13, int r14) {
            r0 = -1092052280(0xffffffffbee89ac8, float:-0.4543059)
            z0.q r6 = r13.i(r0)
            boolean r13 = r6.C(r9)
            if (r13 == 0) goto Lf
            r13 = 4
            goto L10
        Lf:
            r13 = 2
        L10:
            r13 = r13 | r14
            boolean r0 = r6.O(r10)
            if (r0 == 0) goto L1a
            r0 = 256(0x100, float:3.59E-43)
            goto L1c
        L1a:
            r0 = 128(0x80, float:1.8E-43)
        L1c:
            r13 = r13 | r0
            r0 = r14 & 3072(0xc00, float:4.305E-42)
            if (r0 != 0) goto L2d
            boolean r0 = r6.f(r11)
            if (r0 == 0) goto L2a
            r0 = 2048(0x800, float:2.87E-42)
            goto L2c
        L2a:
            r0 = 1024(0x400, float:1.435E-42)
        L2c:
            r13 = r13 | r0
        L2d:
            r0 = r13 & 1171(0x493, float:1.641E-42)
            r1 = 1170(0x492, float:1.64E-42)
            if (r0 == r1) goto L35
            r0 = 1
            goto L36
        L35:
            r0 = 0
        L36:
            r1 = r13 & 1
            boolean r0 = r6.s(r1, r0)
            if (r0 == 0) goto L76
            r6.z0()
            r0 = r14 & 1
            if (r0 == 0) goto L4f
            boolean r0 = r6.g0()
            if (r0 == 0) goto L4c
            goto L4f
        L4c:
            r6.I()
        L4f:
            r6.Z()
            boolean r0 = r6.O(r9)
            java.lang.Object r1 = r6.A()
            if (r0 != 0) goto L60
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r0) goto L68
        L60:
            Z0.a r1 = new Z0.a
            r1.<init>(r9)
            r6.t(r1)
        L68:
            Z0.a r1 = (Z0.a) r1
            r7 = r13 & 8176(0x1ff0, float:1.1457E-41)
            r8 = 0
            r2 = 0
            r3 = r10
            r4 = r11
            b(r1, r2, r3, r4, r6, r7, r8)
            r11 = r3
            r12 = r4
            goto L7b
        L76:
            r12 = r11
            r11 = r10
            r6.I()
        L7b:
            z0.S0 r0 = r6.a0()
            if (r0 == 0) goto L89
            r10 = r9
            w0.P1 r9 = new w0.P1
            r9.<init>(r10, r11, r12, r14)
            r0.f85921d = r9
        L89:
            return
    }

    public static final void b(Z0.c r16, java.lang.String r17, O0.i r18, long r19, p506z0.InterfaceC6988n r21, int r22, int r23) {
            r2 = r17
            r4 = r19
            r6 = r22
            r0 = 4
            r1 = 1
            r3 = -2142239481(0xffffffff80500507, float:-7.348643E-39)
            r7 = r21
            z0.q r3 = r7.i(r3)
            r7 = r6 & 6
            r9 = r16
            if (r7 != 0) goto L22
            boolean r7 = r3.C(r9)
            if (r7 == 0) goto L1f
            r7 = r0
            goto L20
        L1f:
            r7 = 2
        L20:
            r7 = r7 | r6
            goto L23
        L22:
            r7 = r6
        L23:
            r8 = r6 & 48
            r10 = 32
            if (r8 != 0) goto L34
            boolean r8 = r3.O(r2)
            if (r8 == 0) goto L31
            r8 = r10
            goto L33
        L31:
            r8 = 16
        L33:
            r7 = r7 | r8
        L34:
            r0 = r23 & 4
            if (r0 == 0) goto L3d
            r7 = r7 | 384(0x180, float:5.38E-43)
        L3a:
            r8 = r18
            goto L4f
        L3d:
            r8 = r6 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L3a
            r8 = r18
            boolean r11 = r3.O(r8)
            if (r11 == 0) goto L4c
            r11 = 256(0x100, float:3.59E-43)
            goto L4e
        L4c:
            r11 = 128(0x80, float:1.8E-43)
        L4e:
            r7 = r7 | r11
        L4f:
            r11 = r6 & 3072(0xc00, float:4.305E-42)
            r12 = 2048(0x800, float:2.87E-42)
            if (r11 != 0) goto L60
            boolean r11 = r3.f(r4)
            if (r11 == 0) goto L5d
            r11 = r12
            goto L5f
        L5d:
            r11 = 1024(0x400, float:1.435E-42)
        L5f:
            r7 = r7 | r11
        L60:
            r11 = r7 & 1171(0x493, float:1.641E-42)
            r13 = 1170(0x492, float:1.64E-42)
            r15 = 0
            if (r11 == r13) goto L69
            r11 = r1
            goto L6a
        L69:
            r11 = r15
        L6a:
            r13 = r7 & 1
            boolean r11 = r3.s(r13, r11)
            if (r11 == 0) goto L14f
            r3.z0()
            r11 = r6 & 1
            O0.i$a r13 = O0.i.a.f14365a
            if (r11 == 0) goto L87
            boolean r11 = r3.g0()
            if (r11 == 0) goto L82
            goto L87
        L82:
            r3.I()
        L85:
            r0 = r8
            goto L8b
        L87:
            if (r0 == 0) goto L85
            r8 = r13
            goto L85
        L8b:
            r3.Z()
            r8 = r7 & 7168(0x1c00, float:1.0045E-41)
            r8 = r8 ^ 3072(0xc00, float:4.305E-42)
            if (r8 <= r12) goto L9a
            boolean r8 = r3.f(r4)
            if (r8 != 0) goto L9e
        L9a:
            r8 = r7 & 3072(0xc00, float:4.305E-42)
            if (r8 != r12) goto La0
        L9e:
            r8 = r1
            goto La1
        La0:
            r8 = r15
        La1:
            java.lang.Object r11 = r3.A()
            z0.n$a$a r12 = p506z0.InterfaceC6988n.a.f86081a
            if (r8 != 0) goto Lae
            if (r11 != r12) goto Lac
            goto Lae
        Lac:
            r1 = r11
            goto Lc1
        Lae:
            long r1 = V0.C2558y.f23311i
            boolean r1 = V0.C2558y.c(r4, r1)
            if (r1 == 0) goto Lb8
            r1 = 0
            goto Lbe
        Lb8:
            V0.r r1 = new V0.r
            r2 = 5
            r1.<init>(r4, r2)
        Lbe:
            r3.t(r1)
        Lc1:
            V0.z r1 = (V0.C2559z) r1
            if (r17 == 0) goto Lf3
            r2 = -536990979(0xffffffffdffe2afd, float:-3.6629458E19)
            r3.P(r2)
            r2 = r7 & 112(0x70, float:1.57E-43)
            if (r2 != r10) goto Ld1
            r2 = 1
            goto Ld2
        Ld1:
            r2 = r15
        Ld2:
            java.lang.Object r7 = r3.A()
            if (r2 != 0) goto Lde
            if (r7 != r12) goto Ldb
            goto Lde
        Ldb:
            r2 = r17
            goto Le9
        Lde:
            w0.L0 r7 = new w0.L0
            r2 = r17
            r11 = 1
            r7.<init>(r2, r11)
            r3.t(r7)
        Le9:
            oi.l r7 = (p308oi.l) r7
            O0.i r7 = p447w1.v.b(r13, r15, r7)
            r3.Y(r15)
            goto Lff
        Lf3:
            r2 = r17
            r7 = -536832197(0xffffffffe000973b, float:-3.706376E19)
            r3.P(r7)
            r3.Y(r15)
            r7 = r13
        Lff:
            p1.G0$a r8 = p312p1.G0.f67799a
            long r11 = r9.h()
            r18 = r1
            r1 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            boolean r1 = U0.f.a(r11, r1)
            if (r1 != 0) goto L134
            long r1 = r9.h()
            long r10 = r1 >> r10
            int r8 = (int) r10
            float r8 = java.lang.Float.intBitsToFloat(r8)
            boolean r8 = java.lang.Float.isInfinite(r8)
            if (r8 == 0) goto L136
            r10 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r10
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            boolean r1 = java.lang.Float.isInfinite(r1)
            if (r1 == 0) goto L136
        L134:
            O0.i r13 = p446w0.R1.f78543a
        L136:
            O0.i r8 = r0.d1(r13)
            m1.k$a$e r11 = p252m1.InterfaceC5453k.a.f64980b
            r10 = 0
            r12 = 0
            r14 = 22
            r13 = r18
            O0.i r1 = S0.r.a(r8, r9, r10, r11, r12, r13, r14)
            O0.i r1 = r1.d1(r7)
            S.C2076l.a(r1, r3, r15)
            r8 = r0
            goto L152
        L14f:
            r3.I()
        L152:
            z0.S0 r9 = r3.a0()
            if (r9 == 0) goto L166
            w0.Q1 r0 = new w0.Q1
            r1 = r16
            r2 = r17
            r7 = r23
            r3 = r8
            r0.<init>(r1, r2, r3, r4, r6, r7)
            r9.f85921d = r0
        L166:
            return
    }

    public static final void c(p025b1.d r15, java.lang.String r16, O0.i r17, long r18, p506z0.InterfaceC6988n r20, int r21, int r22) {
            r6 = r21
            r0 = -126890956(0xfffffffff86fcc34, float:-1.9454698E34)
            r1 = r20
            z0.q r12 = r1.i(r0)
            r0 = r6 & 6
            if (r0 != 0) goto L1a
            boolean r0 = r12.O(r15)
            if (r0 == 0) goto L17
            r0 = 4
            goto L18
        L17:
            r0 = 2
        L18:
            r0 = r0 | r6
            goto L1b
        L1a:
            r0 = r6
        L1b:
            r1 = r6 & 48
            r8 = r16
            if (r1 != 0) goto L2d
            boolean r1 = r12.O(r8)
            if (r1 == 0) goto L2a
            r1 = 32
            goto L2c
        L2a:
            r1 = 16
        L2c:
            r0 = r0 | r1
        L2d:
            r1 = r22 & 4
            if (r1 == 0) goto L36
            r0 = r0 | 384(0x180, float:5.38E-43)
        L33:
            r2 = r17
            goto L48
        L36:
            r2 = r6 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L33
            r2 = r17
            boolean r3 = r12.O(r2)
            if (r3 == 0) goto L45
            r3 = 256(0x100, float:3.59E-43)
            goto L47
        L45:
            r3 = 128(0x80, float:1.8E-43)
        L47:
            r0 = r0 | r3
        L48:
            r3 = r6 & 3072(0xc00, float:4.305E-42)
            if (r3 != 0) goto L61
            r3 = r22 & 8
            if (r3 != 0) goto L5b
            r3 = r18
            boolean r5 = r12.f(r3)
            if (r5 == 0) goto L5d
            r5 = 2048(0x800, float:2.87E-42)
            goto L5f
        L5b:
            r3 = r18
        L5d:
            r5 = 1024(0x400, float:1.435E-42)
        L5f:
            r0 = r0 | r5
            goto L63
        L61:
            r3 = r18
        L63:
            r5 = r0 & 1171(0x493, float:1.641E-42)
            r7 = 1170(0x492, float:1.64E-42)
            if (r5 == r7) goto L6b
            r5 = 1
            goto L6c
        L6b:
            r5 = 0
        L6c:
            r7 = r0 & 1
            boolean r5 = r12.s(r7, r5)
            if (r5 == 0) goto Lc3
            r12.z0()
            r5 = r6 & 1
            if (r5 == 0) goto L8e
            boolean r5 = r12.g0()
            if (r5 == 0) goto L82
            goto L8e
        L82:
            r12.I()
            r1 = r22 & 8
            if (r1 == 0) goto L8b
            r0 = r0 & (-7169(0xffffffffffffe3ff, float:NaN))
        L8b:
            r9 = r2
        L8c:
            r10 = r3
            goto La9
        L8e:
            if (r1 == 0) goto L93
            O0.i$a r1 = O0.i.a.f14365a
            goto L94
        L93:
            r1 = r2
        L94:
            r2 = r22 & 8
            if (r2 == 0) goto La7
            z0.T r2 = p446w0.C6519w0.f79895a
            java.lang.Object r2 = r12.y(r2)
            V0.y r2 = (V0.C2558y) r2
            long r2 = r2.f23313a
            r0 = r0 & (-7169(0xffffffffffffe3ff, float:NaN))
            r9 = r1
            r10 = r2
            goto La9
        La7:
            r9 = r1
            goto L8c
        La9:
            r12.Z()
            b1.n r7 = p025b1.o.b(r15, r12)
            r1 = r0 & 112(0x70, float:1.57E-43)
            r2 = 8
            r1 = r1 | r2
            r2 = r0 & 896(0x380, float:1.256E-42)
            r1 = r1 | r2
            r0 = r0 & 7168(0x1c00, float:1.0045E-41)
            r13 = r1 | r0
            r14 = 0
            b(r7, r8, r9, r10, r12, r13, r14)
            r3 = r9
            r4 = r10
            goto Lc8
        Lc3:
            r12.I()
            r4 = r3
            r3 = r2
        Lc8:
            z0.S0 r8 = r12.a0()
            if (r8 == 0) goto Lda
            w0.O1 r0 = new w0.O1
            r1 = r15
            r2 = r16
            r7 = r22
            r0.<init>(r1, r2, r3, r4, r6, r7)
            r8.f85921d = r0
        Lda:
            return
    }
}
