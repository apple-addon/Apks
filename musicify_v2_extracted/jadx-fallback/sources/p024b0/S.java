package p024b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S {
    public static final void a(p507z1.C7015c r27, O0.i r28, p507z1.X r29, p308oi.l r30, int r31, boolean r32, int r33, int r34, java.util.Map r35, p506z0.InterfaceC6988n r36, int r37, int r38) {
            r1 = r27
            r6 = r33
            r7 = r34
            r14 = r37
            r15 = 0
            r0 = 3
            r2 = -1343466571(0xffffffffafec53b5, float:-4.2987627E-10)
            r3 = r36
            z0.q r4 = r3.i(r2)
            r2 = r14 & 6
            r5 = 2
            if (r2 != 0) goto L23
            boolean r2 = r4.O(r1)
            if (r2 == 0) goto L20
            r2 = 4
            goto L21
        L20:
            r2 = r5
        L21:
            r2 = r2 | r14
            goto L24
        L23:
            r2 = r14
        L24:
            r9 = r14 & 48
            if (r9 != 0) goto L37
            r9 = r28
            boolean r10 = r4.O(r9)
            if (r10 == 0) goto L33
            r10 = 32
            goto L35
        L33:
            r10 = 16
        L35:
            r2 = r2 | r10
            goto L39
        L37:
            r9 = r28
        L39:
            r10 = r14 & 384(0x180, float:5.38E-43)
            if (r10 != 0) goto L4c
            r10 = r29
            boolean r11 = r4.O(r10)
            if (r11 == 0) goto L48
            r11 = 256(0x100, float:3.59E-43)
            goto L4a
        L48:
            r11 = 128(0x80, float:1.8E-43)
        L4a:
            r2 = r2 | r11
            goto L4e
        L4c:
            r10 = r29
        L4e:
            r11 = r14 & 3072(0xc00, float:4.305E-42)
            if (r11 != 0) goto L61
            r11 = r30
            boolean r12 = r4.C(r11)
            if (r12 == 0) goto L5d
            r12 = 2048(0x800, float:2.87E-42)
            goto L5f
        L5d:
            r12 = 1024(0x400, float:1.435E-42)
        L5f:
            r2 = r2 | r12
            goto L63
        L61:
            r11 = r30
        L63:
            r12 = r14 & 24576(0x6000, float:3.4438E-41)
            if (r12 != 0) goto L76
            r12 = r31
            boolean r13 = r4.e(r12)
            if (r13 == 0) goto L72
            r13 = 16384(0x4000, float:2.2959E-41)
            goto L74
        L72:
            r13 = 8192(0x2000, float:1.148E-41)
        L74:
            r2 = r2 | r13
            goto L78
        L76:
            r12 = r31
        L78:
            r13 = 196608(0x30000, float:2.75506E-40)
            r13 = r13 & r14
            if (r13 != 0) goto L8d
            r13 = r32
            boolean r16 = r4.c(r13)
            if (r16 == 0) goto L88
            r16 = 131072(0x20000, float:1.83671E-40)
            goto L8a
        L88:
            r16 = 65536(0x10000, float:9.1835E-41)
        L8a:
            r2 = r2 | r16
            goto L8f
        L8d:
            r13 = r32
        L8f:
            r16 = 1572864(0x180000, float:2.204052E-39)
            r16 = r14 & r16
            if (r16 != 0) goto La2
            boolean r16 = r4.e(r6)
            if (r16 == 0) goto L9e
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto La0
        L9e:
            r16 = 524288(0x80000, float:7.34684E-40)
        La0:
            r2 = r2 | r16
        La2:
            r16 = 12582912(0xc00000, float:1.7632415E-38)
            r16 = r14 & r16
            if (r16 != 0) goto Lb5
            boolean r16 = r4.e(r7)
            if (r16 == 0) goto Lb1
            r16 = 8388608(0x800000, float:1.1754944E-38)
            goto Lb3
        Lb1:
            r16 = 4194304(0x400000, float:5.877472E-39)
        Lb3:
            r2 = r2 | r16
        Lb5:
            r16 = 100663296(0x6000000, float:2.4074124E-35)
            r16 = r14 & r16
            r9 = r35
            if (r16 != 0) goto Lca
            boolean r16 = r4.C(r9)
            if (r16 == 0) goto Lc6
            r16 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lc8
        Lc6:
            r16 = 33554432(0x2000000, float:9.403955E-38)
        Lc8:
            r2 = r2 | r16
        Lca:
            r16 = 805306368(0x30000000, float:4.656613E-10)
            r2 = r2 | r16
            r16 = r38 & 6
            r3 = 0
            if (r16 != 0) goto Lea
            r16 = r38 & 8
            if (r16 != 0) goto Ldc
            boolean r16 = r4.O(r3)
            goto Le0
        Ldc:
            boolean r16 = r4.C(r3)
        Le0:
            if (r16 == 0) goto Le5
            r16 = 4
            goto Le7
        Le5:
            r16 = r5
        Le7:
            r16 = r38 | r16
            goto Lec
        Lea:
            r16 = r38
        Lec:
            r17 = 306783379(0x12492493, float:6.34695E-28)
            r3 = r2 & r17
            r17 = 1
            r8 = 306783378(0x12492492, float:6.3469493E-28)
            if (r3 != r8) goto Lff
            r3 = r16 & 3
            if (r3 == r5) goto Lfd
            goto Lff
        Lfd:
            r3 = r15
            goto L101
        Lff:
            r3 = r17
        L101:
            r5 = r2 & 1
            boolean r3 = r4.s(r5, r3)
            if (r3 == 0) goto L304
            p024b0.I0.a(r7, r6)
            z0.T r3 = p311p0.C5617a0.f67574a
            java.lang.Object r3 = r4.y(r3)
            p0.Z r3 = (p311p0.Z) r3
            z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 == 0) goto L191
            r8 = 1588268245(0x5eab0cd5, float:6.16273E18)
            r4.P(r8)
            z0.T r8 = p311p0.B0.f67495a
            java.lang.Object r8 = r4.y(r8)
            p0.A0 r8 = (p311p0.A0) r8
            long r0 = r8.f67490b
            java.lang.Object[] r8 = new java.lang.Object[]{r3}
            r26 = r2
            b0.P r2 = new b0.P
            r2.<init>(r3, r15)
            Q9.k r15 = new Q9.k
            r6 = 3
            r15.<init>(r6)
            L0.u r6 = new L0.u
            r6.<init>(r2, r15)
            boolean r2 = r4.C(r3)
            java.lang.Object r15 = r4.A()
            if (r2 != 0) goto L14a
            if (r15 != r5) goto L154
        L14a:
            X8.t r15 = new X8.t
            r2 = r17
            r15.<init>(r3, r2)
            r4.t(r15)
        L154:
            oi.a r15 = (p308oi.a) r15
            r2 = 0
            java.lang.Object r6 = L0.d.b(r8, r6, r15, r4, r2)
            java.lang.Number r6 = (java.lang.Number) r6
            long r6 = r6.longValue()
            boolean r2 = r4.f(r6)
            boolean r8 = r4.O(r3)
            r2 = r2 | r8
            boolean r8 = r4.f(r0)
            r2 = r2 | r8
            java.lang.Object r8 = r4.A()
            if (r2 != 0) goto L177
            if (r8 != r5) goto L187
        L177:
            o0.i r19 = new o0.i
            r23 = r0
            r22 = r3
            r20 = r6
            r19.<init>(r20, r22, r23)
            r8 = r19
            r4.t(r8)
        L187:
            r3 = r8
            o0.i r3 = (p290o0.i) r3
            r2 = 0
            r4.Y(r2)
            r18 = r3
            goto L19f
        L191:
            r26 = r2
            r2 = r15
            r0 = 1588759409(0x5eb28b71, float:6.4327505E18)
            r4.P(r0)
            r4.Y(r2)
            r18 = 0
        L19f:
            kotlin.Pair<java.util.List<z1.c$d<z1.A>>, java.util.List<z1.c$d<oi.q<java.lang.String, z0.n, java.lang.Integer, kotlin.Unit>>>> r0 = p024b0.C3007h.f34519a
            r1 = r27
            java.lang.String r0 = r1.f86347b
            int r0 = r0.length()
            java.util.List<z1.c$d<? extends z1.c$a>> r2 = r1.f86346a
            if (r2 == 0) goto L1e1
            r3 = r2
            java.util.Collection r3 = (java.util.Collection) r3
            int r3 = r3.size()
            r6 = 0
        L1b5:
            if (r6 >= r3) goto L1e1
            java.lang.Object r7 = r2.get(r6)
            z1.c$d r7 = (p507z1.C7015c.d) r7
            T r8 = r7.f86357a
            boolean r8 = r8 instanceof p507z1.N
            if (r8 == 0) goto L1dc
            java.lang.String r8 = "androidx.compose.foundation.text.inlineContent"
            java.lang.String r15 = r7.f86360d
            boolean r8 = r8.equals(r15)
            if (r8 == 0) goto L1dc
            int r8 = r7.f86358b
            int r7 = r7.f86359c
            r15 = 0
            boolean r7 = p507z1.C7017e.b(r15, r0, r8, r7)
            if (r7 == 0) goto L1dc
            r3 = 1
            r17 = 1
            goto L1e4
        L1dc:
            r17 = 1
            int r6 = r6 + 1
            goto L1b5
        L1e1:
            r17 = 1
            r3 = 0
        L1e4:
            boolean r0 = D1.c.o(r1)
            z0.E1 r2 = p312p1.C5675o0.f67969k
            java.lang.Object r2 = r4.y(r2)
            r8 = r2
            D1.f$a r8 = (D1.f.a) r8
            if (r3 != 0) goto L276
            if (r0 != 0) goto L276
            r0 = 1589006262(0x5eb64fb6, float:6.5684594E18)
            r4.P(r0)
            r0 = r26 & 14
            r0 = r0 | 3072(0xc00, float:4.305E-42)
            r25 = 3
            int r2 = r26 >> 3
            r2 = r2 & 112(0x70, float:1.57E-43)
            r5 = r0 | r2
            r3 = 0
            r0 = r1
            r2 = r8
            r1 = r10
            p024b0.V.a(r0, r1, r2, r3, r4, r5)
            r15 = r4
            r13 = 0
            r9 = 0
            r10 = 0
            r12 = 0
            r1 = r27
            r0 = r28
            r2 = r29
            r4 = r31
            r5 = r32
            r6 = r33
            r7 = r34
            r3 = r11
            r14 = r17
            r11 = r18
            O0.i r8 = e(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            b0.E0 r0 = p024b0.E0.f34195a
            long r1 = r15.f86140T
            int r1 = java.lang.Long.hashCode(r1)
            O0.i r2 = O0.h.c(r8, r15)
            z0.J0 r3 = r15.T()
            o1.g$a r4 = p291o1.InterfaceC5563g.f66765I
            r4.getClass()
            o1.E$a r4 = p291o1.InterfaceC5563g.a.f66767b
            r15.G()
            boolean r5 = r15.f86139S
            if (r5 == 0) goto L24c
            r15.H(r4)
            goto L24f
        L24c:
            r15.r()
        L24f:
            o1.g$a$c r4 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r0, r4, r15)
            o1.g$a$e r0 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r3, r0, r15)
            o1.g$a$a r0 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r15, r0)
            o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r2, r0, r15)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            o1.g$a$b r1 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r15, r0, r1)
            r15.Y(r14)
            r2 = 0
            r15.Y(r2)
            r4 = r15
            goto L307
        L276:
            r15 = r4
            r14 = r17
            r11 = r18
            r0 = 1590022070(0x5ec5cfb6, float:7.126906E18)
            r15.P(r0)
            r0 = r26 & 14
            r1 = 4
            if (r0 != r1) goto L287
            goto L288
        L287:
            r14 = 0
        L288:
            java.lang.Object r0 = r15.A()
            if (r14 != 0) goto L290
            if (r0 != r5) goto L297
        L290:
            z0.C0 r0 = C4.f.h(r27)
            r15.t(r0)
        L297:
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            java.lang.Object r1 = r0.getValue()
            z1.c r1 = (p507z1.C7015c) r1
            boolean r2 = r15.O(r0)
            java.lang.Object r4 = r15.A()
            if (r2 != 0) goto L2ae
            if (r4 != r5) goto L2ac
            goto L2ae
        L2ac:
            r2 = 0
            goto L2b7
        L2ae:
            b0.N r4 = new b0.N
            r2 = 0
            r4.<init>(r0, r2)
            r15.t(r4)
        L2b7:
            r12 = r4
            oi.l r12 = (p308oi.l) r12
            r25 = 3
            int r0 = r26 >> 3
            r0 = r0 & 910(0x38e, float:1.275E-42)
            int r4 = r26 >> 12
            r5 = 57344(0xe000, float:8.0356E-41)
            r4 = r4 & r5
            r0 = r0 | r4
            int r4 = r26 << 9
            r6 = 458752(0x70000, float:6.42848E-40)
            r4 = r4 & r6
            r0 = r0 | r4
            int r4 = r26 << 6
            r6 = 3670016(0x380000, float:5.142788E-39)
            r6 = r6 & r4
            r0 = r0 | r6
            r6 = 29360128(0x1c00000, float:7.052966E-38)
            r6 = r6 & r4
            r0 = r0 | r6
            r6 = 234881024(0xe000000, float:1.5777218E-30)
            r6 = r6 & r4
            r0 = r0 | r6
            r6 = 1879048192(0x70000000, float:1.5845633E29)
            r4 = r4 & r6
            r14 = r0 | r4
            int r0 = r26 >> 21
            r0 = r0 & 896(0x380, float:1.256E-42)
            int r4 = r16 << 12
            r4 = r4 & r5
            r0 = r0 | r4
            r5 = r29
            r2 = r30
            r6 = r31
            r7 = r32
            r9 = r34
            r4 = r35
            r10 = r8
            r13 = r15
            r8 = r33
            r15 = r0
            r0 = r28
            c(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r4 = r13
            r2 = 0
            r4.Y(r2)
            goto L307
        L304:
            r4.I()
        L307:
            z0.S0 r12 = r4.a0()
            if (r12 == 0) goto L32a
            b0.O r0 = new b0.O
            r1 = r27
            r2 = r28
            r3 = r29
            r4 = r30
            r5 = r31
            r6 = r32
            r7 = r33
            r8 = r34
            r9 = r35
            r10 = r37
            r11 = r38
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r12.f85921d = r0
        L32a:
            return
    }

    public static final void b(java.lang.String r29, O0.i r30, p507z1.X r31, p308oi.l r32, int r33, boolean r34, int r35, int r36, V0.C r37, p506z0.InterfaceC6988n r38, int r39, int r40) {
            r1 = r29
            r9 = r30
            r2 = r31
            r6 = r35
            r14 = r39
            r15 = r40
            r0 = -1040751001(0xffffffffc1f76667, float:-30.925001)
            r3 = r38
            z0.q r10 = r3.i(r0)
            r0 = r14 & 6
            if (r0 != 0) goto L24
            boolean r0 = r10.O(r1)
            if (r0 == 0) goto L21
            r0 = 4
            goto L22
        L21:
            r0 = 2
        L22:
            r0 = r0 | r14
            goto L25
        L24:
            r0 = r14
        L25:
            r4 = r14 & 48
            if (r4 != 0) goto L35
            boolean r4 = r10.O(r9)
            if (r4 == 0) goto L32
            r4 = 32
            goto L34
        L32:
            r4 = 16
        L34:
            r0 = r0 | r4
        L35:
            r4 = r14 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L45
            boolean r4 = r10.O(r2)
            if (r4 == 0) goto L42
            r4 = 256(0x100, float:3.59E-43)
            goto L44
        L42:
            r4 = 128(0x80, float:1.8E-43)
        L44:
            r0 = r0 | r4
        L45:
            r4 = r15 & 8
            if (r4 == 0) goto L4e
            r0 = r0 | 3072(0xc00, float:4.305E-42)
        L4b:
            r7 = r32
            goto L60
        L4e:
            r7 = r14 & 3072(0xc00, float:4.305E-42)
            if (r7 != 0) goto L4b
            r7 = r32
            boolean r8 = r10.C(r7)
            if (r8 == 0) goto L5d
            r8 = 2048(0x800, float:2.87E-42)
            goto L5f
        L5d:
            r8 = 1024(0x400, float:1.435E-42)
        L5f:
            r0 = r0 | r8
        L60:
            r8 = r15 & 16
            if (r8 == 0) goto L69
            r0 = r0 | 24576(0x6000, float:3.4438E-41)
        L66:
            r11 = r33
            goto L7b
        L69:
            r11 = r14 & 24576(0x6000, float:3.4438E-41)
            if (r11 != 0) goto L66
            r11 = r33
            boolean r12 = r10.e(r11)
            if (r12 == 0) goto L78
            r12 = 16384(0x4000, float:2.2959E-41)
            goto L7a
        L78:
            r12 = 8192(0x2000, float:1.148E-41)
        L7a:
            r0 = r0 | r12
        L7b:
            r12 = r15 & 32
            r13 = 196608(0x30000, float:2.75506E-40)
            if (r12 == 0) goto L85
            r0 = r0 | r13
        L82:
            r13 = r34
            goto L97
        L85:
            r13 = r13 & r14
            if (r13 != 0) goto L82
            r13 = r34
            boolean r16 = r10.c(r13)
            if (r16 == 0) goto L93
            r16 = 131072(0x20000, float:1.83671E-40)
            goto L95
        L93:
            r16 = 65536(0x10000, float:9.1835E-41)
        L95:
            r0 = r0 | r16
        L97:
            r16 = 1572864(0x180000, float:2.204052E-39)
            r16 = r14 & r16
            if (r16 != 0) goto Laa
            boolean r16 = r10.e(r6)
            if (r16 == 0) goto La6
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto La8
        La6:
            r16 = 524288(0x80000, float:7.34684E-40)
        La8:
            r0 = r0 | r16
        Laa:
            r3 = r15 & 128(0x80, float:1.8E-43)
            r16 = 12582912(0xc00000, float:1.7632415E-38)
            if (r3 == 0) goto Lb5
            r0 = r0 | r16
            r5 = r36
            goto Lc8
        Lb5:
            r16 = r14 & r16
            r5 = r36
            if (r16 != 0) goto Lc8
            boolean r17 = r10.e(r5)
            if (r17 == 0) goto Lc4
            r17 = 8388608(0x800000, float:1.1754944E-38)
            goto Lc6
        Lc4:
            r17 = 4194304(0x400000, float:5.877472E-39)
        Lc6:
            r0 = r0 | r17
        Lc8:
            r17 = r0
            r0 = r15 & 256(0x100, float:3.59E-43)
            r18 = 100663296(0x6000000, float:2.4074124E-35)
            if (r0 == 0) goto Ld7
            r17 = r17 | r18
        Ld2:
            r18 = r0
            r0 = r37
            goto Lec
        Ld7:
            r18 = r14 & r18
            if (r18 != 0) goto Ld2
            r18 = r0
            r0 = r37
            boolean r19 = r10.C(r0)
            if (r19 == 0) goto Le8
            r19 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lea
        Le8:
            r19 = 33554432(0x2000000, float:9.403955E-38)
        Lea:
            r17 = r17 | r19
        Lec:
            r0 = r15 & 512(0x200, float:7.17E-43)
            r19 = r0
            r0 = 0
            r20 = 805306368(0x30000000, float:4.656613E-10)
            if (r19 == 0) goto Lf8
            r17 = r17 | r20
            goto L114
        Lf8:
            r19 = r14 & r20
            if (r19 != 0) goto L114
            r19 = 1073741824(0x40000000, float:2.0)
            r19 = r14 & r19
            if (r19 != 0) goto L107
            boolean r19 = r10.O(r0)
            goto L10b
        L107:
            boolean r19 = r10.C(r0)
        L10b:
            if (r19 == 0) goto L110
            r19 = 536870912(0x20000000, float:1.0842022E-19)
            goto L112
        L110:
            r19 = 268435456(0x10000000, float:2.524355E-29)
        L112:
            r17 = r17 | r19
        L114:
            r19 = 306783379(0x12492493, float:6.34695E-28)
            r0 = r17 & r19
            r19 = r3
            r3 = 306783378(0x12492492, float:6.3469493E-28)
            if (r0 == r3) goto L122
            r0 = 1
            goto L123
        L122:
            r0 = 0
        L123:
            r3 = r17 & 1
            boolean r0 = r10.s(r3, r0)
            if (r0 == 0) goto L32f
            if (r4 == 0) goto L130
            r21 = 0
            goto L132
        L130:
            r21 = r7
        L132:
            if (r8 == 0) goto L135
            r11 = 1
        L135:
            if (r12 == 0) goto L139
            r7 = 1
            goto L13b
        L139:
            r7 = r34
        L13b:
            r8 = r7
            if (r19 == 0) goto L140
            r7 = 1
            goto L141
        L140:
            r7 = r5
        L141:
            if (r18 == 0) goto L145
            r12 = 0
            goto L147
        L145:
            r12 = r37
        L147:
            p024b0.I0.a(r7, r6)
            z0.T r0 = p311p0.C5617a0.f67574a
            java.lang.Object r0 = r10.y(r0)
            p0.Z r0 = (p311p0.Z) r0
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 == 0) goto L1d1
            r4 = 356423075(0x153e95a3, float:3.8488237E-26)
            r10.P(r4)
            z0.T r4 = p311p0.B0.f67495a
            java.lang.Object r4 = r10.y(r4)
            p0.A0 r4 = (p311p0.A0) r4
            long r4 = r4.f67490b
            java.lang.Object[] r13 = new java.lang.Object[]{r0}
            b0.P r6 = new b0.P
            r19 = r7
            r7 = 0
            r6.<init>(r0, r7)
            Q9.k r7 = new Q9.k
            r32 = r8
            r8 = 3
            r7.<init>(r8)
            L0.u r8 = new L0.u
            r8.<init>(r6, r7)
            boolean r6 = r10.C(r0)
            java.lang.Object r7 = r10.A()
            if (r6 != 0) goto L18b
            if (r7 != r3) goto L194
        L18b:
            O.l r7 = new O.l
            r6 = 3
            r7.<init>(r0, r6)
            r10.t(r7)
        L194:
            oi.a r7 = (p308oi.a) r7
            r6 = 0
            java.lang.Object r7 = L0.d.b(r13, r8, r7, r10, r6)
            java.lang.Number r7 = (java.lang.Number) r7
            long r6 = r7.longValue()
            boolean r8 = r10.f(r6)
            boolean r13 = r10.O(r0)
            r8 = r8 | r13
            boolean r13 = r10.f(r4)
            r8 = r8 | r13
            java.lang.Object r13 = r10.A()
            if (r8 != 0) goto L1b7
            if (r13 != r3) goto L1c7
        L1b7:
            o0.i r22 = new o0.i
            r25 = r0
            r26 = r4
            r23 = r6
            r22.<init>(r23, r25, r26)
            r13 = r22
            r10.t(r13)
        L1c7:
            r0 = r13
            o0.i r0 = (p290o0.i) r0
            r6 = 0
            r10.Y(r6)
            r20 = r0
            goto L1e1
        L1d1:
            r19 = r7
            r32 = r8
            r6 = 0
            r0 = 356914239(0x1546143f, float:4.0001753E-26)
            r10.P(r0)
            r10.Y(r6)
            r20 = 0
        L1e1:
            z0.E1 r0 = p312p1.C5675o0.f67969k
            java.lang.Object r0 = r10.y(r0)
            r5 = r0
            D1.f$a r5 = (D1.f.a) r5
            r0 = r17 & 14
            int r4 = r17 >> 3
            r4 = r4 & 112(0x70, float:1.57E-43)
            r0 = r0 | r4
            z0.E1 r4 = p024b0.V.f34415a
            java.lang.Object r4 = r10.y(r4)
            r6 = r4
            java.util.concurrent.Executor r6 = (java.util.concurrent.Executor) r6
            if (r6 == 0) goto L27a
            int r4 = r1.length()
            boolean r4 = p024b0.V.b(r4)
            if (r4 == 0) goto L27a
            r4 = 1254274527(0x4ac2b5df, float:6380271.5)
            r10.P(r4)
            z0.E1 r4 = p312p1.C5675o0.f67971n
            java.lang.Object r4 = r10.y(r4)
            O1.n r4 = (O1.n) r4
            z0.E1 r7 = p312p1.C5675o0.f67966h
            java.lang.Object r7 = r10.y(r7)
            O1.c r7 = (O1.c) r7
            r8 = r0 & 112(0x70, float:1.57E-43)
            r8 = r8 ^ 48
            r13 = 32
            if (r8 <= r13) goto L22a
            boolean r8 = r10.O(r2)     // Catch: java.util.concurrent.RejectedExecutionException -> L275
            if (r8 != 0) goto L22e
        L22a:
            r8 = r0 & 48
            if (r8 != r13) goto L230
        L22e:
            r8 = 1
            goto L231
        L230:
            r8 = 0
        L231:
            int r13 = r4.ordinal()     // Catch: java.util.concurrent.RejectedExecutionException -> L275
            boolean r13 = r10.e(r13)     // Catch: java.util.concurrent.RejectedExecutionException -> L275
            r8 = r8 | r13
            r13 = r0 & 14
            r13 = r13 ^ 6
            r33 = r0
            r0 = 4
            if (r13 <= r0) goto L249
            boolean r13 = r10.O(r1)     // Catch: java.util.concurrent.RejectedExecutionException -> L275
            if (r13 != 0) goto L24d
        L249:
            r13 = r33 & 6
            if (r13 != r0) goto L24f
        L24d:
            r0 = 1
            goto L250
        L24f:
            r0 = 0
        L250:
            r0 = r0 | r8
            boolean r8 = r10.O(r7)     // Catch: java.util.concurrent.RejectedExecutionException -> L275
            r0 = r0 | r8
            boolean r8 = r10.C(r5)     // Catch: java.util.concurrent.RejectedExecutionException -> L275
            r0 = r0 | r8
            java.lang.Object r8 = r10.A()     // Catch: java.util.concurrent.RejectedExecutionException -> L275
            if (r0 != 0) goto L263
            if (r8 != r3) goto L270
        L263:
            b0.U r0 = new b0.U     // Catch: java.util.concurrent.RejectedExecutionException -> L275
            r3 = r1
            r1 = r2
            r2 = r4
            r4 = r7
            r0.<init>(r1, r2, r3, r4, r5)     // Catch: java.util.concurrent.RejectedExecutionException -> L275
            r10.t(r0)     // Catch: java.util.concurrent.RejectedExecutionException -> L275
            r8 = r0
        L270:
            java.lang.Runnable r8 = (java.lang.Runnable) r8     // Catch: java.util.concurrent.RejectedExecutionException -> L275
            r6.execute(r8)     // Catch: java.util.concurrent.RejectedExecutionException -> L275
        L275:
            r6 = 0
        L276:
            r10.Y(r6)
            goto L282
        L27a:
            r6 = 0
            r0 = 1250991751(0x4a909e87, float:4738883.5)
            r10.P(r0)
            goto L276
        L282:
            if (r20 != 0) goto L2ae
            if (r21 != 0) goto L2ae
            r0 = 357875859(0x1554c093, float:4.2964973E-26)
            r10.P(r0)
            r10.Y(r6)
            o0.p r0 = new o0.p
            r1 = r29
            r2 = r31
            r6 = r35
            r3 = r5
            r4 = r11
            r8 = r12
            r7 = r19
            r5 = r32
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r28 = r1
            r1 = r0
            r0 = r28
            O0.i r1 = r9.d1(r1)
            r14 = r10
            r3 = r21
            goto L2e3
        L2ae:
            r0 = r29
            r5 = r32
            r4 = r11
            r8 = r12
            r7 = r19
            r1 = 357232113(0x154aedf1, float:4.0981278E-26)
            r10.P(r1)
            z1.c r1 = new z1.c
            r1.<init>(r0)
            z0.E1 r2 = p312p1.C5675o0.f67969k
            java.lang.Object r2 = r10.y(r2)
            D1.f$a r2 = (D1.f.a) r2
            r13 = 0
            r9 = 0
            r3 = r10
            r10 = 0
            r0 = r30
            r14 = r3
            r15 = r6
            r12 = r8
            r11 = r20
            r3 = r21
            r6 = r35
            r8 = r2
            r2 = r31
            O0.i r1 = e(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r8 = r12
            r14.Y(r15)
        L2e3:
            b0.E0 r0 = p024b0.E0.f34195a
            long r9 = r14.f86140T
            int r2 = java.lang.Long.hashCode(r9)
            O0.i r1 = O0.h.c(r1, r14)
            z0.J0 r6 = r14.T()
            o1.g$a r9 = p291o1.InterfaceC5563g.f66765I
            r9.getClass()
            o1.E$a r9 = p291o1.InterfaceC5563g.a.f66767b
            r14.G()
            boolean r10 = r14.f86139S
            if (r10 == 0) goto L305
            r14.H(r9)
            goto L308
        L305:
            r14.r()
        L308:
            o1.g$a$c r9 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r0, r9, r14)
            o1.g$a$e r0 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r6, r0, r14)
            o1.g$a$a r0 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r14, r0)
            o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r1, r0, r14)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            o1.g$a$b r1 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r14, r0, r1)
            r0 = 1
            r14.Y(r0)
            r6 = r5
            r9 = r8
            r5 = r4
            r8 = r7
            r4 = r3
            goto L33a
        L32f:
            r14 = r10
            r14.I()
            r6 = r34
            r9 = r37
            r8 = r5
            r4 = r7
            r5 = r11
        L33a:
            z0.S0 r12 = r14.a0()
            if (r12 == 0) goto L353
            b0.M r0 = new b0.M
            r1 = r29
            r2 = r30
            r3 = r31
            r7 = r35
            r10 = r39
            r11 = r40
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r12.f85921d = r0
        L353:
            return
    }

    public static final void c(O0.i r33, p507z1.C7015c r34, p308oi.l r35, boolean r36, java.util.Map r37, p507z1.X r38, int r39, boolean r40, int r41, int r42, D1.f.a r43, p290o0.i r44, p308oi.l r45, p506z0.InterfaceC6988n r46, int r47, int r48) {
            r0 = r34
            r6 = r35
            r7 = r36
            r8 = r37
            r14 = r47
            r15 = r48
            r1 = -2118572703(0xffffffff81b92561, float:-6.8011903E-38)
            r2 = r46
            z0.q r4 = r2.i(r1)
            r1 = r14 & 6
            r13 = r33
            if (r1 != 0) goto L26
            boolean r1 = r4.O(r13)
            if (r1 == 0) goto L23
            r1 = 4
            goto L24
        L23:
            r1 = 2
        L24:
            r1 = r1 | r14
            goto L27
        L26:
            r1 = r14
        L27:
            r3 = r14 & 48
            if (r3 != 0) goto L37
            boolean r3 = r4.O(r0)
            if (r3 == 0) goto L34
            r3 = 32
            goto L36
        L34:
            r3 = 16
        L36:
            r1 = r1 | r3
        L37:
            r3 = r14 & 384(0x180, float:5.38E-43)
            r16 = 128(0x80, float:1.8E-43)
            if (r3 != 0) goto L49
            boolean r3 = r4.C(r6)
            if (r3 == 0) goto L46
            r3 = 256(0x100, float:3.59E-43)
            goto L48
        L46:
            r3 = r16
        L48:
            r1 = r1 | r3
        L49:
            r3 = r14 & 3072(0xc00, float:4.305E-42)
            r17 = 1024(0x400, float:1.435E-42)
            r18 = 2048(0x800, float:2.87E-42)
            if (r3 != 0) goto L5d
            boolean r3 = r4.c(r7)
            if (r3 == 0) goto L5a
            r3 = r18
            goto L5c
        L5a:
            r3 = r17
        L5c:
            r1 = r1 | r3
        L5d:
            r3 = r14 & 24576(0x6000, float:3.4438E-41)
            r19 = 8192(0x2000, float:1.148E-41)
            r20 = 16384(0x4000, float:2.2959E-41)
            if (r3 != 0) goto L71
            boolean r3 = r4.C(r8)
            if (r3 == 0) goto L6e
            r3 = r20
            goto L70
        L6e:
            r3 = r19
        L70:
            r1 = r1 | r3
        L71:
            r3 = 196608(0x30000, float:2.75506E-40)
            r3 = r3 & r14
            if (r3 != 0) goto L86
            r3 = r38
            boolean r21 = r4.O(r3)
            if (r21 == 0) goto L81
            r21 = 131072(0x20000, float:1.83671E-40)
            goto L83
        L81:
            r21 = 65536(0x10000, float:9.1835E-41)
        L83:
            r1 = r1 | r21
            goto L88
        L86:
            r3 = r38
        L88:
            r21 = 1572864(0x180000, float:2.204052E-39)
            r21 = r14 & r21
            r9 = r39
            r30 = 3
            if (r21 != 0) goto L9f
            boolean r21 = r4.e(r9)
            if (r21 == 0) goto L9b
            r21 = 1048576(0x100000, float:1.469368E-39)
            goto L9d
        L9b:
            r21 = 524288(0x80000, float:7.34684E-40)
        L9d:
            r1 = r1 | r21
        L9f:
            r21 = 12582912(0xc00000, float:1.7632415E-38)
            r21 = r14 & r21
            r12 = r40
            if (r21 != 0) goto Lb4
            boolean r22 = r4.c(r12)
            if (r22 == 0) goto Lb0
            r22 = 8388608(0x800000, float:1.1754944E-38)
            goto Lb2
        Lb0:
            r22 = 4194304(0x400000, float:5.877472E-39)
        Lb2:
            r1 = r1 | r22
        Lb4:
            r22 = 100663296(0x6000000, float:2.4074124E-35)
            r22 = r14 & r22
            r11 = r41
            r31 = 1
            if (r22 != 0) goto Lcb
            boolean r22 = r4.e(r11)
            if (r22 == 0) goto Lc7
            r22 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lc9
        Lc7:
            r22 = 33554432(0x2000000, float:9.403955E-38)
        Lc9:
            r1 = r1 | r22
        Lcb:
            r22 = 805306368(0x30000000, float:4.656613E-10)
            r22 = r14 & r22
            r10 = r42
            if (r22 != 0) goto Le0
            boolean r22 = r4.e(r10)
            if (r22 == 0) goto Ldc
            r22 = 536870912(0x20000000, float:1.0842022E-19)
            goto Lde
        Ldc:
            r22 = 268435456(0x10000000, float:2.524355E-29)
        Lde:
            r1 = r1 | r22
        Le0:
            r22 = r15 & 6
            r5 = r43
            if (r22 != 0) goto Lf4
            boolean r23 = r4.C(r5)
            if (r23 == 0) goto Lef
            r23 = 4
            goto Lf1
        Lef:
            r23 = 2
        Lf1:
            r23 = r15 | r23
            goto Lf6
        Lf4:
            r23 = r15
        Lf6:
            r24 = r15 & 48
            r2 = r44
            if (r24 != 0) goto L109
            boolean r24 = r4.C(r2)
            if (r24 == 0) goto L105
            r22 = 32
            goto L107
        L105:
            r22 = 16
        L107:
            r23 = r23 | r22
        L109:
            r22 = r1
            r1 = r15 & 384(0x180, float:5.38E-43)
            r7 = 0
            if (r1 != 0) goto L11a
            boolean r1 = r4.C(r7)
            if (r1 == 0) goto L118
            r16 = 256(0x100, float:3.59E-43)
        L118:
            r23 = r23 | r16
        L11a:
            r1 = r15 & 3072(0xc00, float:4.305E-42)
            if (r1 != 0) goto L12b
            r1 = r45
            boolean r16 = r4.C(r1)
            if (r16 == 0) goto L128
            r17 = r18
        L128:
            r23 = r23 | r17
            goto L12d
        L12b:
            r1 = r45
        L12d:
            r7 = r15 & 24576(0x6000, float:3.4438E-41)
            r1 = 0
            if (r7 != 0) goto L147
            r7 = 32768(0x8000, float:4.5918E-41)
            r7 = r7 & r15
            if (r7 != 0) goto L13d
            boolean r7 = r4.O(r1)
            goto L141
        L13d:
            boolean r7 = r4.C(r1)
        L141:
            if (r7 == 0) goto L145
            r19 = r20
        L145:
            r23 = r23 | r19
        L147:
            r7 = r23
            r16 = 306783379(0x12492493, float:6.34695E-28)
            r1 = r22 & r16
            r2 = 306783378(0x12492492, float:6.3469493E-28)
            if (r1 != r2) goto L15c
            r1 = r7 & 9363(0x2493, float:1.312E-41)
            r2 = 9362(0x2492, float:1.3119E-41)
            if (r1 == r2) goto L15a
            goto L15c
        L15a:
            r1 = 0
            goto L15e
        L15c:
            r1 = r31
        L15e:
            r2 = r22 & 1
            boolean r1 = r4.s(r2, r1)
            if (r1 == 0) goto L49a
            boolean r1 = D1.c.o(r0)
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 == 0) goto L196
            r1 = 145641571(0x8ae5063, float:1.0491143E-33)
            r4.P(r1)
            r1 = r22 & 112(0x70, float:1.57E-43)
            r3 = 32
            if (r1 != r3) goto L17d
            r1 = r31
            goto L17e
        L17d:
            r1 = 0
        L17e:
            java.lang.Object r3 = r4.A()
            if (r1 != 0) goto L186
            if (r3 != r2) goto L18e
        L186:
            b0.T1 r3 = new b0.T1
            r3.<init>(r0)
            r4.t(r3)
        L18e:
            b0.T1 r3 = (p024b0.T1) r3
            r1 = 0
            r4.Y(r1)
            r1 = r3
            goto L1a1
        L196:
            r1 = 0
            r3 = 145707228(0x8af50dc, float:1.0551439E-33)
            r4.P(r3)
            r4.Y(r1)
            r1 = 0
        L1a1:
            boolean r3 = D1.c.o(r0)
            if (r3 == 0) goto L1d8
            r3 = 145905443(0x8b25723, float:1.0733471E-33)
            r4.P(r3)
            r3 = r22 & 112(0x70, float:1.57E-43)
            r5 = 32
            if (r3 != r5) goto L1b6
            r3 = r31
            goto L1b7
        L1b6:
            r3 = 0
        L1b7:
            boolean r5 = r4.O(r1)
            r3 = r3 | r5
            java.lang.Object r5 = r4.A()
            if (r3 != 0) goto L1c7
            if (r5 != r2) goto L1c5
            goto L1c7
        L1c5:
            r3 = 0
            goto L1d0
        L1c7:
            b0.Q r5 = new b0.Q
            r3 = 0
            r5.<init>(r1, r3, r0)
            r4.t(r5)
        L1d0:
            oi.a r5 = (p308oi.a) r5
            r4.Y(r3)
        L1d5:
            r16 = r5
            goto L200
        L1d8:
            r3 = 146002721(0x8b3d321, float:1.0822807E-33)
            r4.P(r3)
            r3 = r22 & 112(0x70, float:1.57E-43)
            r5 = 32
            if (r3 != r5) goto L1e7
            r3 = r31
            goto L1e8
        L1e7:
            r3 = 0
        L1e8:
            java.lang.Object r5 = r4.A()
            if (r3 != 0) goto L1f0
            if (r5 != r2) goto L1f9
        L1f0:
            Fj.m r5 = new Fj.m
            r3 = 5
            r5.<init>(r0, r3)
            r4.t(r5)
        L1f9:
            oi.a r5 = (p308oi.a) r5
            r3 = 0
            r4.Y(r3)
            goto L1d5
        L200:
            if (r36 == 0) goto L2e4
            if (r8 == 0) goto L20c
            kotlin.Pair<java.util.List<z1.c$d<z1.A>>, java.util.List<z1.c$d<oi.q<java.lang.String, z0.n, java.lang.Integer, kotlin.Unit>>>> r3 = p024b0.C3007h.f34519a
            boolean r3 = r8.isEmpty()
            if (r3 == 0) goto L212
        L20c:
            r18 = r1
            r19 = r7
            goto L2e0
        L212:
            java.lang.String r3 = r0.f86347b
            int r3 = r3.length()
            java.util.List<z1.c$d<? extends z1.c$a>> r5 = r0.f86346a
            if (r5 == 0) goto L286
            java.util.ArrayList r0 = new java.util.ArrayList
            r18 = r1
            int r1 = r5.size()
            r0.<init>(r1)
            r1 = r5
            java.util.Collection r1 = (java.util.Collection) r1
            int r1 = r1.size()
            r19 = r7
            r7 = 0
        L231:
            if (r7 >= r1) goto L28c
            java.lang.Object r20 = r5.get(r7)
            r46 = r1
            r1 = r20
            z1.c$d r1 = (p507z1.C7015c.d) r1
            r20 = r5
            T r5 = r1.f86357a
            boolean r5 = r5 instanceof p507z1.N
            if (r5 == 0) goto L275
            java.lang.String r5 = "androidx.compose.foundation.text.inlineContent"
            r23 = r7
            java.lang.String r7 = r1.f86360d
            boolean r5 = r5.equals(r7)
            if (r5 == 0) goto L272
            int r5 = r1.f86358b
            int r9 = r1.f86359c
            r10 = 0
            boolean r24 = p507z1.C7017e.b(r10, r3, r5, r9)
            if (r24 == 0) goto L272
            z1.c$d r10 = new z1.c$d
            r24 = r3
            java.lang.String r3 = "null cannot be cast to non-null type androidx.compose.ui.text.StringAnnotation"
            T r1 = r1.f86357a
            kotlin.jvm.internal.l.e(r1, r3)
            z1.N r1 = (p507z1.N) r1
            java.lang.String r1 = r1.f86300a
            r10.<init>(r1, r5, r9, r7)
            r0.add(r10)
            goto L279
        L272:
            r24 = r3
            goto L279
        L275:
            r24 = r3
            r23 = r7
        L279:
            int r7 = r23 + 1
            r9 = r39
            r10 = r42
            r1 = r46
            r5 = r20
            r3 = r24
            goto L231
        L286:
            r18 = r1
            r19 = r7
            bi.x r0 = p042bi.x.f36258a
        L28c:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r5 = r0
            java.util.Collection r5 = (java.util.Collection) r5
            int r5 = r5.size()
            r7 = 0
        L29e:
            if (r7 >= r5) goto L2da
            java.lang.Object r9 = r0.get(r7)
            z1.c$d r9 = (p507z1.C7015c.d) r9
            T r10 = r9.f86357a
            java.lang.Object r10 = r8.get(r10)
            b0.L0 r10 = (p024b0.L0) r10
            r46 = r0
            if (r10 == 0) goto L2cf
            z1.c$d r0 = new z1.c$d
            r20 = r5
            z1.A r5 = r10.f34304a
            r23 = r7
            int r7 = r9.f86358b
            int r9 = r9.f86359c
            r0.<init>(r7, r9, r5)
            r1.add(r0)
            z1.c$d r0 = new z1.c$d
            H0.h r5 = r10.f34305b
            r0.<init>(r7, r9, r5)
            r3.add(r0)
            goto L2d3
        L2cf:
            r20 = r5
            r23 = r7
        L2d3:
            int r7 = r23 + 1
            r0 = r46
            r5 = r20
            goto L29e
        L2da:
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r1, r3)
            goto L2e2
        L2e0:
            kotlin.Pair<java.util.List<z1.c$d<z1.A>>, java.util.List<z1.c$d<oi.q<java.lang.String, z0.n, java.lang.Integer, kotlin.Unit>>>> r0 = p024b0.C3007h.f34519a
        L2e2:
            r1 = 0
            goto L2ee
        L2e4:
            r18 = r1
            r19 = r7
            kotlin.Pair r0 = new kotlin.Pair
            r1 = 0
            r0.<init>(r1, r1)
        L2ee:
            java.lang.Object r3 = r0.component1()
            java.util.List r3 = (java.util.List) r3
            java.lang.Object r0 = r0.component2()
            r7 = r0
            java.util.List r7 = (java.util.List) r7
            if (r36 == 0) goto L318
            r0 = 146318828(0x8b8a5ec, float:1.1113105E-33)
            r4.P(r0)
            java.lang.Object r0 = r4.A()
            if (r0 != r2) goto L310
            z0.C0 r0 = C4.f.h(r1)
            r4.t(r0)
        L310:
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            r10 = 0
            r4.Y(r10)
            r9 = r0
            goto L323
        L318:
            r10 = 0
            r0 = 146406588(0x8b9fcbc, float:1.11937E-33)
            r4.P(r0)
            r4.Y(r10)
            r9 = r1
        L323:
            if (r36 == 0) goto L34a
            r0 = 146499837(0x8bb68fd, float:1.1279336E-33)
            r4.P(r0)
            boolean r0 = r4.O(r9)
            java.lang.Object r1 = r4.A()
            if (r0 != 0) goto L337
            if (r1 != r2) goto L341
        L337:
            Fj.n r1 = new Fj.n
            r0 = r31
            r1.<init>(r9, r0)
            r4.t(r1)
        L341:
            oi.l r1 = (p308oi.l) r1
            r10 = 0
            r4.Y(r10)
        L347:
            r26 = r1
            goto L355
        L34a:
            r10 = 0
            r0 = 146571260(0x8bc7ffc, float:1.1344927E-33)
            r4.P(r0)
            r4.Y(r10)
            goto L347
        L355:
            int r0 = r22 >> 3
            r10 = r0 & 14
            int r0 = r22 >> 12
            r0 = r0 & 112(0x70, float:1.57E-43)
            r0 = r0 | r10
            int r1 = r19 << 6
            r1 = r1 & 896(0x380, float:1.256E-42)
            r5 = r0 | r1
            r0 = r34
            r1 = r38
            r11 = r2
            r12 = r18
            r8 = r22
            r2 = r43
            p024b0.V.a(r0, r1, r2, r3, r4, r5)
            java.lang.Object r1 = r16.invoke()
            r17 = r1
            z1.c r17 = (p507z1.C7015c) r17
            boolean r1 = r4.C(r12)
            r2 = r8 & 896(0x380, float:1.256E-42)
            r5 = 256(0x100, float:3.59E-43)
            if (r2 != r5) goto L386
            r2 = 1
            goto L387
        L386:
            r2 = 0
        L387:
            r1 = r1 | r2
            java.lang.Object r2 = r4.A()
            if (r1 != 0) goto L390
            if (r2 != r11) goto L39a
        L390:
            K.H r2 = new K.H
            r1 = r30
            r2.<init>(r12, r1, r6)
            r4.t(r2)
        L39a:
            r19 = r2
            oi.l r19 = (p308oi.l) r19
            r18 = r38
            r20 = r39
            r21 = r40
            r22 = r41
            r23 = r42
            r24 = r43
            r27 = r44
            r29 = r45
            r25 = r3
            r16 = r13
            r28 = 0
            O0.i r1 = e(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29)
            if (r36 != 0) goto L3e1
            r2 = 147750935(0x8ce8017, float:1.2428288E-33)
            r4.P(r2)
            boolean r2 = r4.C(r12)
            java.lang.Object r3 = r4.A()
            if (r2 != 0) goto L3cc
            if (r3 != r11) goto L3d5
        L3cc:
            Ck.e0 r3 = new Ck.e0
            r2 = 4
            r3.<init>(r12, r2)
            r4.t(r3)
        L3d5:
            oi.a r3 = (p308oi.a) r3
            b0.X0 r2 = new b0.X0
            r2.<init>(r3)
            r3 = 0
            r4.Y(r3)
            goto L421
        L3e1:
            r2 = 147927697(0x8d13291, float:1.2590618E-33)
            r4.P(r2)
            boolean r2 = r4.C(r12)
            java.lang.Object r3 = r4.A()
            if (r2 != 0) goto L3f3
            if (r3 != r11) goto L3fc
        L3f3:
            I.Q r3 = new I.Q
            r2 = 3
            r3.<init>(r12, r2)
            r4.t(r3)
        L3fc:
            oi.a r3 = (p308oi.a) r3
            boolean r2 = r4.O(r9)
            java.lang.Object r5 = r4.A()
            if (r2 != 0) goto L40d
            if (r5 != r11) goto L40b
            goto L40d
        L40b:
            r2 = 0
            goto L416
        L40d:
            b0.K r5 = new b0.K
            r2 = 0
            r5.<init>(r9, r2)
            r4.t(r5)
        L416:
            oi.a r5 = (p308oi.a) r5
            b0.V1 r8 = new b0.V1
            r8.<init>(r3, r5)
            r4.Y(r2)
            r2 = r8
        L421:
            long r8 = r4.f86140T
            int r3 = java.lang.Long.hashCode(r8)
            z0.J0 r5 = r4.T()
            O0.i r1 = O0.h.c(r1, r4)
            o1.g$a r8 = p291o1.InterfaceC5563g.f66765I
            r8.getClass()
            o1.E$a r8 = p291o1.InterfaceC5563g.a.f66767b
            r4.G()
            boolean r9 = r4.f86139S
            if (r9 == 0) goto L441
            r4.H(r8)
            goto L444
        L441:
            r4.r()
        L444:
            o1.g$a$c r8 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r2, r8, r4)
            o1.g$a$e r2 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r5, r2, r4)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            o1.g$a$b r3 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r4, r2, r3)
            o1.g$a$a r2 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r4, r2)
            o1.g$a$d r2 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r1, r2, r4)
            if (r12 != 0) goto L46e
            r1 = -433557001(0xffffffffe62871f7, float:-1.9886496E23)
            r4.P(r1)
            r3 = 0
            r4.Y(r3)
            goto L47d
        L46e:
            r3 = 0
            r1 = -291080374(0xffffffffeea6774a, float:-2.5759362E28)
            r4.P(r1)
            r12.a(r4, r3)
            r4.Y(r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
        L47d:
            if (r7 != 0) goto L48a
            r1 = -433506223(0xffffffffe6293851, float:-1.997797E23)
            r4.P(r1)
        L485:
            r4.Y(r3)
            r1 = 1
            goto L496
        L48a:
            r1 = -433506222(0xffffffffe6293852, float:-1.9977972E23)
            r4.P(r1)
            p024b0.C3007h.a(r0, r7, r4, r10)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            goto L485
        L496:
            r4.Y(r1)
            goto L49d
        L49a:
            r4.I()
        L49d:
            z0.S0 r1 = r4.a0()
            if (r1 == 0) goto L4c7
            b0.L r0 = new b0.L
            r2 = r34
            r4 = r36
            r5 = r37
            r7 = r39
            r8 = r40
            r9 = r41
            r10 = r42
            r11 = r43
            r12 = r44
            r13 = r45
            r32 = r1
            r3 = r6
            r1 = r33
            r6 = r38
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r1 = r32
            r1.f85921d = r0
        L4c7:
            return
    }

    public static final java.util.ArrayList d(java.util.List r9, p308oi.a r10) {
            java.lang.Object r10 = r10.invoke()
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L9d
            java.util.ArrayList r10 = new java.util.ArrayList
            int r0 = r9.size()
            r10.<init>(r0)
            r0 = r9
            java.util.Collection r0 = (java.util.Collection) r0
            int r0 = r0.size()
            r1 = 0
            r2 = r1
        L1e:
            if (r2 >= r0) goto L9c
            java.lang.Object r3 = r9.get(r2)
            m1.Z r3 = (p252m1.Z) r3
            java.lang.Object r4 = r3.d()
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.foundation.text.TextRangeLayoutModifier"
            kotlin.jvm.internal.l.e(r4, r5)
            b0.Y1 r4 = (p024b0.Y1) r4
            b0.S1 r4 = r4.f34441a
            b0.T1 r5 = r4.f34361a
            z0.C0 r5 = r5.f34376a
            java.lang.Object r5 = r5.getValue()
            z1.Q r5 = (p507z1.Q) r5
            if (r5 != 0) goto L4b
            Ua.Q r4 = new Ua.Q
            r5 = 1
            r4.<init>(r5)
            b0.X1 r5 = new b0.X1
            r5.<init>(r1, r1, r4)
            goto L83
        L4b:
            z1.c$d r4 = r4.f34362b
            z1.c$d r4 = p024b0.T1.c(r4, r5)
            if (r4 != 0) goto L5f
            Ua.S r4 = new Ua.S
            r5 = 2
            r4.<init>(r5)
            b0.X1 r5 = new b0.X1
            r5.<init>(r1, r1, r4)
            goto L83
        L5f:
            int r6 = r4.f86358b
            int r4 = r4.f86359c
            V0.k r4 = r5.j(r6, r4)
            U0.d r4 = r4.a()
            O1.k r4 = C3.C0984b.l(r4)
            int r5 = r4.d()
            int r6 = r4.b()
            O4.z r7 = new O4.z
            r8 = 3
            r7.<init>(r4, r8)
            b0.X1 r4 = new b0.X1
            r4.<init>(r5, r6, r7)
            r5 = r4
        L83:
            int r4 = r5.f34433a
            int r6 = r5.f34434b
            long r6 = O1.a.C0145a.b(r4, r4, r6, r6)
            m1.y0 r3 = r3.z(r6)
            kotlin.Pair r4 = new kotlin.Pair
            oi.a<O1.j> r5 = r5.f34435c
            r4.<init>(r3, r5)
            r10.add(r4)
            int r2 = r2 + 1
            goto L1e
        L9c:
            return r10
        L9d:
            r9 = 0
            return r9
    }

    public static final O0.i e(O0.i r13, p507z1.C7015c r14, p507z1.X r15, p308oi.l r16, int r17, boolean r18, int r19, int r20, D1.f.a r21, java.util.List r22, p308oi.l r23, p290o0.i r24, V0.C r25, p308oi.l r26) {
            if (r24 != 0) goto L28
            o0.n r0 = new o0.n
            r1 = r14
            r2 = r15
            r4 = r16
            r5 = r17
            r6 = r18
            r7 = r19
            r8 = r20
            r3 = r21
            r9 = r22
            r10 = r23
            r11 = r25
            r12 = r26
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            O0.i$a r14 = O0.i.a.f14365a
            O0.i r13 = r13.d1(r14)
            O0.i r13 = r13.d1(r0)
            return r13
        L28:
            o0.g r0 = new o0.g
            r1 = r14
            r2 = r15
            r4 = r16
            r5 = r17
            r6 = r18
            r7 = r19
            r8 = r20
            r3 = r21
            r9 = r22
            r10 = r23
            r11 = r24
            r12 = r25
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            O0.i r14 = r11.f66374e
            O0.i r13 = r13.d1(r14)
            O0.i r13 = r13.d1(r0)
            return r13
    }
}
