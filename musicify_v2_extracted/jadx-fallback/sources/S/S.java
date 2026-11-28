package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f18666a = 0;

    static {
            O0.e$b r0 = O0.c.a.f14348j
            S.F$c r1 = new S.F$c
            r1.<init>(r0)
            O0.e$a r0 = O0.c.a.f14350m
            S.F$b r1 = new S.F$b
            r1.<init>(r0)
            return
    }

    @p020ai.InterfaceC2824d
    public static final void a(O0.i r18, S.C2057e.InterfaceC0196e r19, S.C2057e.m r20, O0.c.InterfaceC0144c r21, int r22, S.C2049b0 r23, H0.h r24, p506z0.InterfaceC6988n r25, int r26) {
            r1 = r18
            r2 = r19
            r3 = r20
            r0 = r21
            r8 = r22
            r10 = r23
            r11 = r24
            r12 = r26
            r4 = -1956591841(0xffffffff8b60c71f, float:-4.3290633E-32)
            r5 = r25
            z0.q r13 = r5.i(r4)
            r4 = r12 & 6
            r5 = 4
            if (r4 != 0) goto L29
            boolean r4 = r13.O(r1)
            if (r4 == 0) goto L26
            r4 = r5
            goto L27
        L26:
            r4 = 2
        L27:
            r4 = r4 | r12
            goto L2a
        L29:
            r4 = r12
        L2a:
            r6 = r12 & 48
            r7 = 32
            if (r6 != 0) goto L3b
            boolean r6 = r13.O(r2)
            if (r6 == 0) goto L38
            r6 = r7
            goto L3a
        L38:
            r6 = 16
        L3a:
            r4 = r4 | r6
        L3b:
            r6 = r12 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L4b
            boolean r6 = r13.O(r3)
            if (r6 == 0) goto L48
            r6 = 256(0x100, float:3.59E-43)
            goto L4a
        L48:
            r6 = 128(0x80, float:1.8E-43)
        L4a:
            r4 = r4 | r6
        L4b:
            r6 = r12 & 3072(0xc00, float:4.305E-42)
            if (r6 != 0) goto L5b
            boolean r6 = r13.O(r0)
            if (r6 == 0) goto L58
            r6 = 2048(0x800, float:2.87E-42)
            goto L5a
        L58:
            r6 = 1024(0x400, float:1.435E-42)
        L5a:
            r4 = r4 | r6
        L5b:
            r6 = r12 & 24576(0x6000, float:3.4438E-41)
            r15 = 2147483647(0x7fffffff, float:NaN)
            if (r6 != 0) goto L6e
            boolean r6 = r13.e(r15)
            if (r6 == 0) goto L6b
            r6 = 16384(0x4000, float:2.2959E-41)
            goto L6d
        L6b:
            r6 = 8192(0x2000, float:1.148E-41)
        L6d:
            r4 = r4 | r6
        L6e:
            r6 = 196608(0x30000, float:2.75506E-40)
            r6 = r6 & r12
            if (r6 != 0) goto L7f
            boolean r6 = r13.e(r8)
            if (r6 == 0) goto L7c
            r6 = 131072(0x20000, float:1.83671E-40)
            goto L7e
        L7c:
            r6 = 65536(0x10000, float:9.1835E-41)
        L7e:
            r4 = r4 | r6
        L7f:
            r6 = 1572864(0x180000, float:2.204052E-39)
            r6 = r6 & r12
            r14 = 1048576(0x100000, float:1.469368E-39)
            if (r6 != 0) goto L91
            boolean r6 = r13.O(r10)
            if (r6 == 0) goto L8e
            r6 = r14
            goto L90
        L8e:
            r6 = 524288(0x80000, float:7.34684E-40)
        L90:
            r4 = r4 | r6
        L91:
            r6 = 12582912(0xc00000, float:1.7632415E-38)
            r6 = r6 & r12
            if (r6 != 0) goto La2
            boolean r6 = r13.C(r11)
            if (r6 == 0) goto L9f
            r6 = 8388608(0x800000, float:1.1754944E-38)
            goto La1
        L9f:
            r6 = 4194304(0x400000, float:5.877472E-39)
        La1:
            r4 = r4 | r6
        La2:
            r16 = r4
            r4 = 4793491(0x492493, float:6.717112E-39)
            r4 = r16 & r4
            r6 = 4793490(0x492492, float:6.71711E-39)
            if (r4 == r6) goto Lb0
            r4 = 1
            goto Lb1
        Lb0:
            r4 = 0
        Lb1:
            r6 = r16 & 1
            boolean r4 = r13.s(r6, r4)
            if (r4 == 0) goto L232
            r4 = 3670016(0x380000, float:5.142788E-39)
            r4 = r16 & r4
            if (r4 != r14) goto Lc1
            r6 = 1
            goto Lc2
        Lc1:
            r6 = 0
        Lc2:
            java.lang.Object r15 = r13.A()
            z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a
            if (r6 != 0) goto Lcc
            if (r15 != r14) goto Ld9
        Lcc:
            S.W r15 = new S.W
            r10.getClass()
            S.T$a r6 = r10.f18668a
            r15.<init>(r6)
            r13.t(r15)
        Ld9:
            S.W r15 = (S.W) r15
            int r6 = r16 >> 3
            r17 = r6 & 14
            r9 = r17 ^ 6
            if (r9 <= r5) goto Le9
            boolean r9 = r13.O(r2)
            if (r9 != 0) goto Led
        Le9:
            r9 = r6 & 6
            if (r9 != r5) goto Lef
        Led:
            r5 = 1
            goto Lf0
        Lef:
            r5 = 0
        Lf0:
            r9 = r6 & 112(0x70, float:1.57E-43)
            r9 = r9 ^ 48
            if (r9 <= r7) goto Lfc
            boolean r9 = r13.O(r3)
            if (r9 != 0) goto L100
        Lfc:
            r9 = r6 & 48
            if (r9 != r7) goto L102
        L100:
            r7 = 1
            goto L103
        L102:
            r7 = 0
        L103:
            r5 = r5 | r7
            r7 = r6 & 896(0x380, float:1.256E-42)
            r7 = r7 ^ 384(0x180, float:5.38E-43)
            r9 = 256(0x100, float:3.59E-43)
            if (r7 <= r9) goto L112
            boolean r7 = r13.O(r0)
            if (r7 != 0) goto L116
        L112:
            r7 = r6 & 384(0x180, float:5.38E-43)
            if (r7 != r9) goto L118
        L116:
            r7 = 1
            goto L119
        L118:
            r7 = 0
        L119:
            r5 = r5 | r7
            r7 = r6 & 7168(0x1c00, float:1.0045E-41)
            r7 = r7 ^ 3072(0xc00, float:4.305E-42)
            r9 = 2048(0x800, float:2.87E-42)
            if (r7 <= r9) goto L12b
            r7 = 2147483647(0x7fffffff, float:NaN)
            boolean r7 = r13.e(r7)
            if (r7 != 0) goto L12f
        L12b:
            r7 = r6 & 3072(0xc00, float:4.305E-42)
            if (r7 != r9) goto L131
        L12f:
            r7 = 1
            goto L132
        L131:
            r7 = 0
        L132:
            r5 = r5 | r7
            r7 = 57344(0xe000, float:8.0356E-41)
            r7 = r7 & r6
            r7 = r7 ^ 24576(0x6000, float:3.4438E-41)
            r9 = 16384(0x4000, float:2.2959E-41)
            if (r7 <= r9) goto L143
            boolean r7 = r13.e(r8)
            if (r7 != 0) goto L147
        L143:
            r6 = r6 & 24576(0x6000, float:3.4438E-41)
            if (r6 != r9) goto L149
        L147:
            r6 = 1
            goto L14a
        L149:
            r6 = 0
        L14a:
            r5 = r5 | r6
            boolean r6 = r13.O(r15)
            r5 = r5 | r6
            java.lang.Object r6 = r13.A()
            if (r5 != 0) goto L15b
            if (r6 != r14) goto L159
            goto L15b
        L159:
            r15 = r4
            goto L176
        L15b:
            float r5 = r2.a()
            S.F$c r6 = new S.F$c
            r6.<init>(r0)
            float r7 = r3.a()
            S.a0 r2 = new S.a0
            r9 = r15
            r15 = r4
            r4 = r3
            r3 = r19
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            r13.t(r2)
            r6 = r2
        L176:
            S.a0 r6 = (S.C2046a0) r6
            r2 = 1048576(0x100000, float:1.469368E-39)
            if (r15 != r2) goto L17e
            r2 = 1
            goto L17f
        L17e:
            r2 = 0
        L17f:
            r3 = 29360128(0x1c00000, float:7.052966E-38)
            r3 = r16 & r3
            r4 = 8388608(0x800000, float:1.1754944E-38)
            if (r3 != r4) goto L189
            r3 = 1
            goto L18a
        L189:
            r3 = 0
        L18a:
            r2 = r2 | r3
            r3 = 458752(0x70000, float:6.42848E-40)
            r3 = r16 & r3
            r4 = 131072(0x20000, float:1.83671E-40)
            if (r3 != r4) goto L195
            r3 = 1
            goto L196
        L195:
            r3 = 0
        L196:
            r2 = r2 | r3
            java.lang.Object r3 = r13.A()
            if (r2 != 0) goto L19f
            if (r3 != r14) goto L1c6
        L19f:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            S.O r2 = new S.O
            r4 = 0
            r2.<init>(r11, r4)
            H0.h r4 = new H0.h
            r5 = -1192950673(0xffffffffb8e5046f, float:-1.0920397E-4)
            r7 = 1
            r4.<init>(r5, r2, r7)
            r3.add(r4)
            r10.getClass()
            int[] r2 = S.T.b.f18669a
            S.T$a r4 = r10.f18668a
            int r4 = r4.ordinal()
            r2 = r2[r4]
            r13.t(r3)
        L1c6:
            java.util.List r3 = (java.util.List) r3
            m1.J r2 = new m1.J
            r2.<init>(r3)
            H0.h r3 = new H0.h
            r4 = 1271844412(0x4bcece3c, float:2.7106424E7)
            r7 = 1
            r3.<init>(r4, r2, r7)
            boolean r2 = r13.O(r6)
            java.lang.Object r4 = r13.A()
            if (r2 != 0) goto L1e2
            if (r4 != r14) goto L1ea
        L1e2:
            m1.j0 r4 = new m1.j0
            r4.<init>(r6)
            r13.t(r4)
        L1ea:
            m1.a0 r4 = (p252m1.InterfaceC5434a0) r4
            long r5 = r13.f86140T
            int r2 = java.lang.Long.hashCode(r5)
            z0.J0 r5 = r13.T()
            O0.i r6 = O0.h.c(r1, r13)
            o1.g$a r7 = p291o1.InterfaceC5563g.f66765I
            r7.getClass()
            o1.E$a r7 = p291o1.InterfaceC5563g.a.f66767b
            r13.G()
            boolean r8 = r13.f86139S
            if (r8 == 0) goto L20c
            r13.H(r7)
            goto L20f
        L20c:
            r13.r()
        L20f:
            o1.g$a$c r7 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r4, r7, r13)
            o1.g$a$e r4 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r5, r4, r13)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            o1.g$a$b r4 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r13, r2, r4)
            o1.g$a$a r2 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r13, r2)
            o1.g$a$d r2 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r6, r2, r13)
            r2 = 0
            r7 = 1
            I.B0.g(r2, r3, r13, r7)
            goto L235
        L232:
            r13.I()
        L235:
            z0.S0 r9 = r13.a0()
            if (r9 == 0) goto L24d
            S.P r0 = new S.P
            r2 = r19
            r3 = r20
            r4 = r21
            r5 = r22
            r6 = r10
            r7 = r11
            r8 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.f85921d = r0
        L24d:
            return
    }

    public static final void b(O0.i r19, S.C2057e.InterfaceC0196e r20, S.C2057e.m r21, O0.e.b r22, int r23, int r24, H0.h r25, p506z0.InterfaceC6988n r26, int r27, int r28) {
            r8 = r27
            r0 = -1303174015(0xffffffffb2532481, float:-1.22901165E-8)
            r1 = r26
            z0.q r0 = r1.i(r0)
            r1 = r28 & 1
            if (r1 == 0) goto L15
            r2 = r8 | 6
            r3 = r2
            r2 = r19
            goto L29
        L15:
            r2 = r8 & 6
            if (r2 != 0) goto L26
            r2 = r19
            boolean r3 = r0.O(r2)
            if (r3 == 0) goto L23
            r3 = 4
            goto L24
        L23:
            r3 = 2
        L24:
            r3 = r3 | r8
            goto L29
        L26:
            r2 = r19
            r3 = r8
        L29:
            r4 = r28 & 2
            if (r4 == 0) goto L32
            r3 = r3 | 48
        L2f:
            r5 = r20
            goto L44
        L32:
            r5 = r8 & 48
            if (r5 != 0) goto L2f
            r5 = r20
            boolean r6 = r0.O(r5)
            if (r6 == 0) goto L41
            r6 = 32
            goto L43
        L41:
            r6 = 16
        L43:
            r3 = r3 | r6
        L44:
            r6 = r28 & 4
            if (r6 == 0) goto L4d
            r3 = r3 | 384(0x180, float:5.38E-43)
        L4a:
            r7 = r21
            goto L5f
        L4d:
            r7 = r8 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L4a
            r7 = r21
            boolean r9 = r0.O(r7)
            if (r9 == 0) goto L5c
            r9 = 256(0x100, float:3.59E-43)
            goto L5e
        L5c:
            r9 = 128(0x80, float:1.8E-43)
        L5e:
            r3 = r3 | r9
        L5f:
            r9 = r28 & 8
            if (r9 == 0) goto L68
            r3 = r3 | 3072(0xc00, float:4.305E-42)
        L65:
            r10 = r22
            goto L7a
        L68:
            r10 = r8 & 3072(0xc00, float:4.305E-42)
            if (r10 != 0) goto L65
            r10 = r22
            boolean r11 = r0.O(r10)
            if (r11 == 0) goto L77
            r11 = 2048(0x800, float:2.87E-42)
            goto L79
        L77:
            r11 = 1024(0x400, float:1.435E-42)
        L79:
            r3 = r3 | r11
        L7a:
            r11 = r3 | 24576(0x6000, float:3.4438E-41)
            r12 = r28 & 32
            if (r12 == 0) goto L87
            r11 = 221184(0x36000, float:3.09945E-40)
            r11 = r11 | r3
        L84:
            r3 = r24
            goto L9a
        L87:
            r3 = 196608(0x30000, float:2.75506E-40)
            r3 = r3 & r8
            if (r3 != 0) goto L84
            r3 = r24
            boolean r13 = r0.e(r3)
            if (r13 == 0) goto L97
            r13 = 131072(0x20000, float:1.83671E-40)
            goto L99
        L97:
            r13 = 65536(0x10000, float:9.1835E-41)
        L99:
            r11 = r11 | r13
        L9a:
            r13 = 1572864(0x180000, float:2.204052E-39)
            r14 = r8 & r13
            r15 = r25
            if (r14 != 0) goto Lae
            boolean r14 = r0.C(r15)
            if (r14 == 0) goto Lab
            r14 = 1048576(0x100000, float:1.469368E-39)
            goto Lad
        Lab:
            r14 = 524288(0x80000, float:7.34684E-40)
        Lad:
            r11 = r11 | r14
        Lae:
            r14 = 599187(0x92493, float:8.3964E-40)
            r14 = r14 & r11
            r26 = r13
            r13 = 599186(0x92492, float:8.39638E-40)
            if (r14 == r13) goto Lbb
            r13 = 1
            goto Lbc
        Lbb:
            r13 = 0
        Lbc:
            r14 = r11 & 1
            boolean r13 = r0.s(r14, r13)
            if (r13 == 0) goto L11d
            if (r1 == 0) goto Lce
            O0.i$a r1 = O0.i.a.f14365a
            r18 = r9
            r9 = r1
            r1 = r18
            goto Ld0
        Lce:
            r1 = r9
            r9 = r2
        Ld0:
            if (r4 == 0) goto Ld6
            S.e$k r2 = S.C2057e.f18731a
            r10 = r2
            goto Ld7
        Ld6:
            r10 = r5
        Ld7:
            if (r6 == 0) goto Ldc
            S.e$l r2 = S.C2057e.f18733c
            r7 = r2
        Ldc:
            if (r1 == 0) goto Le6
            O0.e$b r1 = O0.c.a.f14348j
            r18 = r12
            r12 = r1
            r1 = r18
            goto Le9
        Le6:
            r1 = r12
            r12 = r22
        Le9:
            r2 = 2147483647(0x7fffffff, float:NaN)
            if (r1 == 0) goto Lf0
            r13 = r2
            goto Lf1
        Lf0:
            r13 = r3
        Lf1:
            S.b0 r14 = S.C2049b0.f18725b
            r1 = r11 & 14
            r1 = r1 | r26
            r3 = r11 & 112(0x70, float:1.57E-43)
            r1 = r1 | r3
            r3 = r11 & 896(0x380, float:1.256E-42)
            r1 = r1 | r3
            r3 = r11 & 7168(0x1c00, float:1.0045E-41)
            r1 = r1 | r3
            r3 = 57344(0xe000, float:8.0356E-41)
            r3 = r3 & r11
            r1 = r1 | r3
            r3 = 458752(0x70000, float:6.42848E-40)
            r3 = r3 & r11
            r1 = r1 | r3
            int r3 = r11 << 3
            r4 = 29360128(0x1c00000, float:7.052966E-38)
            r3 = r3 & r4
            r17 = r1 | r3
            r16 = r0
            r11 = r7
            a(r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r5 = r2
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r6 = r13
            goto L12a
        L11d:
            r16 = r0
            r16.I()
            r4 = r22
            r1 = r2
            r6 = r3
            r2 = r5
            r3 = r7
            r5 = r23
        L12a:
            z0.S0 r10 = r16.a0()
            if (r10 == 0) goto L13b
            S.N r0 = new S.N
            r7 = r25
            r9 = r28
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r10.f85921d = r0
        L13b:
            return
    }

    public static final void c(p252m1.Z r2, S.C2046a0 r3, long r4, p308oi.l r6) {
            S.X0 r0 = com.apple.android.music.library3.X0.d(r2)
            float r0 = com.apple.android.music.library3.X0.e(r0)
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L1e
            com.apple.android.music.library3.X0.d(r2)
            m1.y0 r2 = r2.z(r4)
            r6.invoke(r2)
            r3.d(r2)
            r3.a(r2)
            return
        L1e:
            r3 = 2147483647(0x7fffffff, float:NaN)
            int r3 = r2.v(r3)
            r2.o(r3)
            return
    }

    public static final p252m1.Z d(java.util.Iterator<? extends p252m1.Z> r2, D0.n r3) {
            r0 = 0
            boolean r1 = r2 instanceof S.E     // Catch: java.lang.IndexOutOfBoundsException -> L10
            if (r1 != 0) goto Lc
            java.lang.Object r2 = r2.next()     // Catch: java.lang.IndexOutOfBoundsException -> L10
            m1.Z r2 = (p252m1.Z) r2     // Catch: java.lang.IndexOutOfBoundsException -> L10
            return r2
        Lc:
            kotlin.jvm.internal.l.d(r3)     // Catch: java.lang.IndexOutOfBoundsException -> L10
            throw r0     // Catch: java.lang.IndexOutOfBoundsException -> L10
        L10:
            return r0
    }
}
