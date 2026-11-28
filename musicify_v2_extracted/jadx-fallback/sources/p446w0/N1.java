package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class N1 {
    public static final void a(p308oi.a r8, V0.f0 r9, p446w0.H1 r10, H0.h r11, p506z0.InterfaceC6988n r12, int r13) {
            O0.i$a r0 = O0.i.a.f14365a
            r1 = -399178234(0xffffffffe8350606, float:-3.4194378E24)
            z0.q r6 = r12.i(r1)
            r12 = r13 & 6
            if (r12 != 0) goto L18
            boolean r12 = r6.C(r8)
            if (r12 == 0) goto L15
            r12 = 4
            goto L16
        L15:
            r12 = 2
        L16:
            r12 = r12 | r13
            goto L19
        L18:
            r12 = r13
        L19:
            r1 = r13 & 48
            if (r1 != 0) goto L29
            boolean r0 = r6.O(r0)
            if (r0 == 0) goto L26
            r0 = 32
            goto L28
        L26:
            r0 = 16
        L28:
            r12 = r12 | r0
        L29:
            r0 = r13 & 384(0x180, float:5.38E-43)
            r1 = 1
            if (r0 != 0) goto L3a
            boolean r0 = r6.c(r1)
            if (r0 == 0) goto L37
            r0 = 256(0x100, float:3.59E-43)
            goto L39
        L37:
            r0 = 128(0x80, float:1.8E-43)
        L39:
            r12 = r12 | r0
        L3a:
            r0 = r13 & 3072(0xc00, float:4.305E-42)
            if (r0 != 0) goto L40
            r12 = r12 | 1024(0x400, float:1.435E-42)
        L40:
            r0 = r13 & 24576(0x6000, float:3.4438E-41)
            if (r0 != 0) goto L50
            boolean r0 = r6.O(r10)
            if (r0 == 0) goto L4d
            r0 = 16384(0x4000, float:2.2959E-41)
            goto L4f
        L4d:
            r0 = 8192(0x2000, float:1.148E-41)
        L4f:
            r12 = r12 | r0
        L50:
            r0 = 196608(0x30000, float:2.75506E-40)
            r12 = r12 | r0
            r2 = 1572864(0x180000, float:2.204052E-39)
            r2 = r2 & r13
            if (r2 != 0) goto L64
            boolean r2 = r6.C(r11)
            if (r2 == 0) goto L61
            r2 = 1048576(0x100000, float:1.469368E-39)
            goto L63
        L61:
            r2 = 524288(0x80000, float:7.34684E-40)
        L63:
            r12 = r12 | r2
        L64:
            r2 = 599187(0x92493, float:8.3964E-40)
            r2 = r2 & r12
            r3 = 599186(0x92492, float:8.39638E-40)
            if (r2 == r3) goto L6e
            goto L6f
        L6e:
            r1 = 0
        L6f:
            r2 = r12 & 1
            boolean r1 = r6.s(r2, r1)
            if (r1 == 0) goto Lb9
            r6.z0()
            r1 = r13 & 1
            if (r1 == 0) goto L8c
            boolean r1 = r6.g0()
            if (r1 == 0) goto L85
            goto L8c
        L85:
            r6.I()
        L88:
            r12 = r12 & (-7169(0xffffffffffffe3ff, float:NaN))
            r3 = r9
            goto L93
        L8c:
            y0.J r9 = p486y0.N.f84307b
            V0.f0 r9 = p446w0.C6391d4.b(r9, r6)
            goto L88
        L93:
            r6.Z()
            r9 = r12 & 14
            r9 = r9 | r0
            r0 = r12 & 112(0x70, float:1.57E-43)
            r9 = r9 | r0
            r0 = r12 & 896(0x380, float:1.256E-42)
            r9 = r9 | r0
            r0 = 57344(0xe000, float:8.0356E-41)
            r0 = r0 & r12
            r9 = r9 | r0
            int r12 = r12 << 3
            r0 = 3670016(0x380000, float:5.142788E-39)
            r0 = r0 & r12
            r9 = r9 | r0
            r0 = 29360128(0x1c00000, float:7.052966E-38)
            r12 = r12 & r0
            r7 = r9 | r12
            r2 = r8
            r4 = r10
            r5 = r11
            d(r2, r3, r4, r5, r6, r7)
            r11 = r4
            r12 = r5
            r10 = r3
            goto Lc0
        Lb9:
            r2 = r8
            r12 = r11
            r11 = r10
            r6.I()
            r10 = r9
        Lc0:
            z0.S0 r0 = r6.a0()
            if (r0 == 0) goto Lce
            w0.L1 r8 = new w0.L1
            r9 = r2
            r8.<init>(r9, r10, r11, r12, r13)
            r0.f85921d = r8
        Lce:
            return
    }

    public static final void b(p308oi.a r16, O0.i r17, boolean r18, p446w0.H1 r19, V0.f0 r20, H0.h r21, p506z0.InterfaceC6988n r22, int r23, int r24) {
            r7 = r23
            r0 = 1413012038(0x5438da46, float:3.175744E12)
            r1 = r22
            z0.q r14 = r1.i(r0)
            r0 = r7 & 6
            r9 = r16
            if (r0 != 0) goto L1c
            boolean r0 = r14.C(r9)
            if (r0 == 0) goto L19
            r0 = 4
            goto L1a
        L19:
            r0 = 2
        L1a:
            r0 = r0 | r7
            goto L1d
        L1c:
            r0 = r7
        L1d:
            r1 = r24 & 2
            if (r1 == 0) goto L26
            r0 = r0 | 48
        L23:
            r2 = r17
            goto L38
        L26:
            r2 = r7 & 48
            if (r2 != 0) goto L23
            r2 = r17
            boolean r3 = r14.O(r2)
            if (r3 == 0) goto L35
            r3 = 32
            goto L37
        L35:
            r3 = 16
        L37:
            r0 = r0 | r3
        L38:
            r3 = r24 & 4
            if (r3 == 0) goto L41
            r0 = r0 | 384(0x180, float:5.38E-43)
        L3e:
            r4 = r18
            goto L53
        L41:
            r4 = r7 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L3e
            r4 = r18
            boolean r5 = r14.c(r4)
            if (r5 == 0) goto L50
            r5 = 256(0x100, float:3.59E-43)
            goto L52
        L50:
            r5 = 128(0x80, float:1.8E-43)
        L52:
            r0 = r0 | r5
        L53:
            r5 = r7 & 3072(0xc00, float:4.305E-42)
            if (r5 != 0) goto L59
            r0 = r0 | 1024(0x400, float:1.435E-42)
        L59:
            r5 = r0 | 24576(0x6000, float:3.4438E-41)
            r6 = 196608(0x30000, float:2.75506E-40)
            r6 = r6 & r7
            if (r6 != 0) goto L64
            r5 = 90112(0x16000, float:1.26274E-40)
            r5 = r5 | r0
        L64:
            r0 = 1572864(0x180000, float:2.204052E-39)
            r0 = r0 & r7
            r13 = r21
            if (r0 != 0) goto L77
            boolean r0 = r14.C(r13)
            if (r0 == 0) goto L74
            r0 = 1048576(0x100000, float:1.469368E-39)
            goto L76
        L74:
            r0 = 524288(0x80000, float:7.34684E-40)
        L76:
            r5 = r5 | r0
        L77:
            r0 = 599187(0x92493, float:8.3964E-40)
            r0 = r0 & r5
            r6 = 599186(0x92492, float:8.39638E-40)
            r8 = 1
            if (r0 == r6) goto L83
            r0 = r8
            goto L84
        L83:
            r0 = 0
        L84:
            r6 = r5 & 1
            boolean r0 = r14.s(r6, r0)
            if (r0 == 0) goto Le4
            r14.z0()
            r0 = r7 & 1
            r6 = -465921(0xfffffffffff8e3ff, float:NaN)
            if (r0 == 0) goto La9
            boolean r0 = r14.g0()
            if (r0 == 0) goto L9d
            goto La9
        L9d:
            r14.I()
            r0 = r5 & r6
            r12 = r19
            r11 = r20
            r8 = r2
            r10 = r4
            goto Lc4
        La9:
            if (r1 == 0) goto Lae
            O0.i$a r0 = O0.i.a.f14365a
            goto Laf
        Lae:
            r0 = r2
        Laf:
            if (r3 == 0) goto Lb2
            goto Lb3
        Lb2:
            r8 = r4
        Lb3:
            w0.H1 r1 = p446w0.I1.a(r14)
            y0.J r2 = p486y0.N.f84307b
            V0.f0 r2 = p446w0.C6391d4.b(r2, r14)
            r3 = r5 & r6
            r12 = r1
            r11 = r2
            r10 = r8
            r8 = r0
            r0 = r3
        Lc4:
            r14.Z()
            int r1 = r0 >> 3
            r1 = r1 & 14
            int r2 = r0 << 3
            r3 = r2 & 112(0x70, float:1.57E-43)
            r1 = r1 | r3
            r3 = r0 & 896(0x380, float:1.256E-42)
            r1 = r1 | r3
            r3 = 458752(0x70000, float:6.42848E-40)
            r2 = r2 & r3
            r1 = r1 | r2
            r2 = 3670016(0x380000, float:5.142788E-39)
            r0 = r0 & r2
            r15 = r1 | r0
            c(r8, r9, r10, r11, r12, r13, r14, r15)
            r2 = r8
            r3 = r10
            r5 = r11
            r4 = r12
            goto Lec
        Le4:
            r14.I()
            r5 = r20
            r3 = r4
            r4 = r19
        Lec:
            z0.S0 r9 = r14.a0()
            if (r9 == 0) goto Lff
            w0.J1 r0 = new w0.J1
            r1 = r16
            r6 = r21
            r8 = r24
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.f85921d = r0
        Lff:
            return
    }

    public static final void c(O0.i r17, p308oi.a r18, boolean r19, V0.f0 r20, p446w0.H1 r21, H0.h r22, p506z0.InterfaceC6988n r23, int r24) {
            r1 = r17
            r3 = r19
            r0 = r20
            r9 = r21
            r10 = r22
            r11 = r24
            r12 = 1
            r2 = -1134296466(0xffffffffbc64026e, float:-0.013916595)
            r4 = r23
            z0.q r13 = r4.i(r2)
            r2 = r11 & 6
            if (r2 != 0) goto L25
            boolean r2 = r13.O(r1)
            if (r2 == 0) goto L22
            r2 = 4
            goto L23
        L22:
            r2 = 2
        L23:
            r2 = r2 | r11
            goto L26
        L25:
            r2 = r11
        L26:
            r4 = r11 & 48
            r7 = r18
            if (r4 != 0) goto L38
            boolean r4 = r13.C(r7)
            if (r4 == 0) goto L35
            r4 = 32
            goto L37
        L35:
            r4 = 16
        L37:
            r2 = r2 | r4
        L38:
            r4 = r11 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L48
            boolean r4 = r13.c(r3)
            if (r4 == 0) goto L45
            r4 = 256(0x100, float:3.59E-43)
            goto L47
        L45:
            r4 = 128(0x80, float:1.8E-43)
        L47:
            r2 = r2 | r4
        L48:
            r4 = r11 & 3072(0xc00, float:4.305E-42)
            if (r4 != 0) goto L58
            boolean r4 = r13.O(r0)
            if (r4 == 0) goto L55
            r4 = 2048(0x800, float:2.87E-42)
            goto L57
        L55:
            r4 = 1024(0x400, float:1.435E-42)
        L57:
            r2 = r2 | r4
        L58:
            r4 = r11 & 24576(0x6000, float:3.4438E-41)
            if (r4 != 0) goto L68
            boolean r4 = r13.O(r9)
            if (r4 == 0) goto L65
            r4 = 16384(0x4000, float:2.2959E-41)
            goto L67
        L65:
            r4 = 8192(0x2000, float:1.148E-41)
        L67:
            r2 = r2 | r4
        L68:
            r4 = 196608(0x30000, float:2.75506E-40)
            r4 = r4 & r11
            if (r4 != 0) goto L7a
            r4 = 0
            boolean r4 = r13.O(r4)
            if (r4 == 0) goto L77
            r4 = 131072(0x20000, float:1.83671E-40)
            goto L79
        L77:
            r4 = 65536(0x10000, float:9.1835E-41)
        L79:
            r2 = r2 | r4
        L7a:
            r4 = 1572864(0x180000, float:2.204052E-39)
            r4 = r4 & r11
            if (r4 != 0) goto L8b
            boolean r4 = r13.C(r10)
            if (r4 == 0) goto L88
            r4 = 1048576(0x100000, float:1.469368E-39)
            goto L8a
        L88:
            r4 = 524288(0x80000, float:7.34684E-40)
        L8a:
            r2 = r2 | r4
        L8b:
            r14 = r2
            r2 = 599187(0x92493, float:8.3964E-40)
            r2 = r2 & r14
            r4 = 599186(0x92492, float:8.39638E-40)
            r15 = 0
            if (r2 == r4) goto L98
            r2 = r12
            goto L99
        L98:
            r2 = r15
        L99:
            r4 = r14 & 1
            boolean r2 = r13.s(r4, r2)
            if (r2 == 0) goto L167
            r2 = 977045485(0x3a3c87ed, float:7.1918854E-4)
            r13.P(r2)
            java.lang.Object r2 = r13.A()
            z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r4) goto Lb3
            Q.l r2 = J3.C1344j.c(r13)
        Lb3:
            Q.k r2 = (Q.k) r2
            r13.Y(r15)
            m1.o r4 = p446w0.W1.f78708a
            w0.k2 r4 = p446w0.C6438k2.f79316a
            O0.i r4 = r1.d1(r4)
            long r5 = p446w0.I1.b()
            O0.i r4 = S.C2062f1.o(r5, r4)
            O0.i r4 = Kf.f.f(r4, r0)
            if (r3 == 0) goto Ld1
            long r5 = r9.f78235a
            goto Ld3
        Ld1:
            long r5 = r9.f78237c
        Ld3:
            O0.i r4 = K.C1565w.b(r4, r5, r0)
            r5 = 0
            r23 = r13
            r12 = 0
            r6 = 7
            w0.D3 r5 = p446w0.C3.a(r5, r6, r12, r15)
            w1.l r6 = new w1.l
            r6.<init>(r15)
            r8 = 8
            r16 = r3
            r3 = r2
            r2 = r4
            r4 = r5
            r5 = r16
            O0.i r2 = K.U.b(r2, r3, r4, r5, r6, r7, r8)
            O0.i r2 = Re.M.c(r2)
            O0.e r3 = O0.c.a.f14343e
            m1.a0 r3 = S.C2076l.d(r3, r15)
            int r4 = r23.K()
            z0.J0 r5 = r23.T()
            r6 = r23
            O0.i r2 = O0.h.c(r2, r6)
            o1.g$a r7 = p291o1.InterfaceC5563g.f66765I
            r7.getClass()
            o1.E$a r7 = p291o1.InterfaceC5563g.a.f66767b
            r6.G()
            boolean r8 = r6.f86139S
            if (r8 == 0) goto L11d
            r6.H(r7)
            goto L120
        L11d:
            r6.r()
        L120:
            o1.g$a$c r7 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r3, r7, r6)
            o1.g$a$e r3 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r5, r3, r6)
            o1.g$a$b r3 = p291o1.InterfaceC5563g.a.f66772g
            boolean r5 = r6.f86139S
            if (r5 != 0) goto L13e
            java.lang.Object r5 = r6.A()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r4)
            boolean r5 = kotlin.jvm.internal.l.c(r5, r7)
            if (r5 != 0) goto L141
        L13e:
            F9.b.b(r4, r6, r4, r3)
        L141:
            o1.g$a$d r3 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r2, r3, r6)
            if (r19 == 0) goto L14b
            long r2 = r9.f78236b
            goto L14d
        L14b:
            long r2 = r9.f78238d
        L14d:
            z0.T r4 = p446w0.C6519w0.f79895a
            V0.y r5 = new V0.y
            r5.<init>(r2)
            z0.P0 r2 = r4.b(r5)
            int r3 = r14 >> 15
            r3 = r3 & 112(0x70, float:1.57E-43)
            r4 = 8
            r3 = r3 | r4
            p506z0.F.a(r2, r10, r6, r3)
            r2 = 1
            r6.Y(r2)
            goto L16b
        L167:
            r6 = r13
            r6.I()
        L16b:
            z0.S0 r8 = r6.a0()
            if (r8 == 0) goto L181
            w0.K1 r0 = new w0.K1
            r2 = r18
            r3 = r19
            r4 = r20
            r5 = r9
            r6 = r10
            r7 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.f85921d = r0
        L181:
            return
    }

    public static final void d(p308oi.a r21, V0.f0 r22, p446w0.H1 r23, H0.h r24, p506z0.InterfaceC6988n r25, int r26) {
            r3 = r23
            r4 = r24
            r5 = r26
            O0.i$a r0 = O0.i.a.f14365a
            r1 = -171935091(0xfffffffff5c07a8d, float:-4.879915E32)
            r2 = r25
            z0.q r1 = r2.i(r1)
            r2 = r5 & 6
            r6 = r21
            if (r2 != 0) goto L22
            boolean r2 = r1.C(r6)
            if (r2 == 0) goto L1f
            r2 = 4
            goto L20
        L1f:
            r2 = 2
        L20:
            r2 = r2 | r5
            goto L23
        L22:
            r2 = r5
        L23:
            r7 = r5 & 48
            if (r7 != 0) goto L33
            boolean r7 = r1.O(r0)
            if (r7 == 0) goto L30
            r7 = 32
            goto L32
        L30:
            r7 = 16
        L32:
            r2 = r2 | r7
        L33:
            r7 = r5 & 384(0x180, float:5.38E-43)
            r8 = 1
            if (r7 != 0) goto L44
            boolean r7 = r1.c(r8)
            if (r7 == 0) goto L41
            r7 = 256(0x100, float:3.59E-43)
            goto L43
        L41:
            r7 = 128(0x80, float:1.8E-43)
        L43:
            r2 = r2 | r7
        L44:
            r7 = r5 & 3072(0xc00, float:4.305E-42)
            r9 = r22
            if (r7 != 0) goto L56
            boolean r7 = r1.O(r9)
            if (r7 == 0) goto L53
            r7 = 2048(0x800, float:2.87E-42)
            goto L55
        L53:
            r7 = 1024(0x400, float:1.435E-42)
        L55:
            r2 = r2 | r7
        L56:
            r7 = r5 & 24576(0x6000, float:3.4438E-41)
            if (r7 != 0) goto L66
            boolean r7 = r1.O(r3)
            if (r7 == 0) goto L63
            r7 = 16384(0x4000, float:2.2959E-41)
            goto L65
        L63:
            r7 = 8192(0x2000, float:1.148E-41)
        L65:
            r2 = r2 | r7
        L66:
            r7 = 196608(0x30000, float:2.75506E-40)
            r7 = r7 & r5
            r15 = 0
            if (r7 != 0) goto L78
            boolean r7 = r1.O(r15)
            if (r7 == 0) goto L75
            r7 = 131072(0x20000, float:1.83671E-40)
            goto L77
        L75:
            r7 = 65536(0x10000, float:9.1835E-41)
        L77:
            r2 = r2 | r7
        L78:
            r7 = 1572864(0x180000, float:2.204052E-39)
            r7 = r7 & r5
            r10 = 0
            if (r7 != 0) goto L8a
            boolean r7 = r1.O(r10)
            if (r7 == 0) goto L87
            r7 = 1048576(0x100000, float:1.469368E-39)
            goto L89
        L87:
            r7 = 524288(0x80000, float:7.34684E-40)
        L89:
            r2 = r2 | r7
        L8a:
            r7 = 12582912(0xc00000, float:1.7632415E-38)
            r7 = r7 & r5
            if (r7 != 0) goto L9b
            boolean r7 = r1.C(r4)
            if (r7 == 0) goto L98
            r7 = 8388608(0x800000, float:1.1754944E-38)
            goto L9a
        L98:
            r7 = 4194304(0x400000, float:5.877472E-39)
        L9a:
            r2 = r2 | r7
        L9b:
            r7 = 4793491(0x492493, float:6.717112E-39)
            r7 = r7 & r2
            r11 = 4793490(0x492492, float:6.71711E-39)
            r12 = 1
            r13 = 0
            if (r7 == r11) goto La8
            r7 = r12
            goto La9
        La8:
            r7 = r13
        La9:
            r11 = r2 & 1
            boolean r7 = r1.s(r11, r7)
            if (r7 == 0) goto Lf1
            java.lang.Object r7 = r1.A()
            z0.n$a$a r11 = p506z0.InterfaceC6988n.a.f86081a
            if (r7 != r11) goto Lc3
            Aa.g r7 = new Aa.g
            r11 = 8
            r7.<init>(r11)
            r1.t(r7)
        Lc3:
            oi.l r7 = (p308oi.l) r7
            O0.i r7 = p447w1.v.b(r0, r13, r7)
            w0.M1 r0 = new w0.M1
            r0.<init>(r4)
            r11 = 669231714(0x27e3aa62, float:6.3189886E-15)
            H0.h r17 = H0.i.c(r11, r12, r0, r1)
            r0 = r2 & 8078(0x1f8e, float:1.132E-41)
            int r2 = r2 << 9
            r11 = 234881024(0xe000000, float:1.5777218E-30)
            r11 = r11 & r2
            r0 = r0 | r11
            r11 = 1879048192(0x70000000, float:1.5845633E29)
            r2 = r2 & r11
            r19 = r0 | r2
            r20 = 192(0xc0, float:2.69E-43)
            r14 = 0
            r16 = r10
            long r10 = r3.f78235a
            long r12 = r3.f78236b
            r18 = r1
            p446w0.C6455m5.c(r6, r7, r8, r9, r10, r12, r14, r15, r16, r17, r18, r19, r20)
            goto Lf6
        Lf1:
            r18 = r1
            r18.I()
        Lf6:
            z0.S0 r6 = r18.a0()
            if (r6 == 0) goto L107
            com.apple.mediaservices.amsuikit.pageview.webcontainer.M r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.M
            r1 = r21
            r2 = r22
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f85921d = r0
        L107:
            return
    }
}
