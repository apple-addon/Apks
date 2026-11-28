package p482xh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N {
    public static final void a(p482xh.P r30, H0.h r31, O0.i r32, float r33, V0.f0 r34, long r35, long r37, float r39, float r40, H0.h r41, boolean r42, H0.h r43, H0.h r44, long r45, long r47, H0.h r49, p506z0.InterfaceC6988n r50, int r51, int r52, int r53) {
            r1 = r30
            r6 = r35
            r14 = r45
            r0 = r51
            r2 = r52
            r3 = r53
            r4 = 2048(0x800, float:2.87E-42)
            r5 = 1024(0x400, float:1.435E-42)
            r8 = 4
            java.lang.String r10 = "scaffoldState"
            kotlin.jvm.internal.l.g(r1, r10)
            r10 = -1272353653(0xffffffffb4296c8b, float:-1.5778839E-7)
            r11 = r50
            z0.q r10 = r11.i(r10)
            r11 = r0 & 14
            if (r11 != 0) goto L2e
            boolean r11 = r10.O(r1)
            if (r11 == 0) goto L2b
            r11 = r8
            goto L2c
        L2b:
            r11 = 2
        L2c:
            r11 = r11 | r0
            goto L2f
        L2e:
            r11 = r0
        L2f:
            r12 = r0 & 112(0x70, float:1.57E-43)
            r16 = 32
            if (r12 != 0) goto L45
            r12 = r31
            boolean r17 = r10.C(r12)
            if (r17 == 0) goto L40
            r17 = r16
            goto L42
        L40:
            r17 = 16
        L42:
            r11 = r11 | r17
            goto L47
        L45:
            r12 = r31
        L47:
            r8 = r8 & r3
            if (r8 == 0) goto L51
            r11 = r11 | 384(0x180, float:5.38E-43)
            r9 = r32
            r17 = 1
            goto L69
        L51:
            r17 = 1
            r9 = r0 & 896(0x380, float:1.256E-42)
            if (r9 != 0) goto L67
            r9 = r32
            boolean r18 = r10.O(r9)
            if (r18 == 0) goto L62
            r18 = 256(0x100, float:3.59E-43)
            goto L64
        L62:
            r18 = 128(0x80, float:1.8E-43)
        L64:
            r11 = r11 | r18
            goto L69
        L67:
            r9 = r32
        L69:
            r13 = r0 & 7168(0x1c00, float:1.0045E-41)
            if (r13 != 0) goto L6e
            r11 = r11 | r5
        L6e:
            r13 = 57344(0xe000, float:8.0356E-41)
            r18 = r0 & r13
            if (r18 != 0) goto L77
            r11 = r11 | 8192(0x2000, float:1.148E-41)
        L77:
            r18 = 458752(0x70000, float:6.42848E-40)
            r19 = r0 & r18
            r20 = 65536(0x10000, float:9.1835E-41)
            r21 = 131072(0x20000, float:1.83671E-40)
            if (r19 != 0) goto L8e
            boolean r19 = r10.f(r6)
            if (r19 == 0) goto L8a
            r19 = r21
            goto L8c
        L8a:
            r19 = r20
        L8c:
            r11 = r11 | r19
        L8e:
            r19 = 3670016(0x380000, float:5.142788E-39)
            r22 = r0 & r19
            if (r22 != 0) goto L98
            r22 = 524288(0x80000, float:7.34684E-40)
            r11 = r11 | r22
        L98:
            r22 = 29360128(0x1c00000, float:7.052966E-38)
            r22 = r0 & r22
            if (r22 != 0) goto La2
            r22 = 4194304(0x400000, float:5.877472E-39)
            r11 = r11 | r22
        La2:
            r22 = 234881024(0xe000000, float:1.5777218E-30)
            r22 = r0 & r22
            if (r22 != 0) goto Lac
            r22 = 33554432(0x2000000, float:9.403955E-38)
            r11 = r11 | r22
        Lac:
            r22 = 1879048192(0x70000000, float:1.5845633E29)
            r22 = r0 & r22
            r5 = r41
            if (r22 != 0) goto Lc1
            boolean r23 = r10.C(r5)
            if (r23 == 0) goto Lbd
            r23 = 536870912(0x20000000, float:1.0842022E-19)
            goto Lbf
        Lbd:
            r23 = 268435456(0x10000000, float:2.524355E-29)
        Lbf:
            r11 = r11 | r23
        Lc1:
            r23 = r2 | 6
            r24 = r13
            r13 = r3 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto Ld0
            r23 = r2 | 54
            r4 = r43
        Lcd:
            r0 = r23
            goto Le2
        Ld0:
            r25 = r2 & 112(0x70, float:1.57E-43)
            r4 = r43
            if (r25 != 0) goto Lcd
            boolean r26 = r10.C(r4)
            if (r26 == 0) goto Ldd
            goto Ldf
        Ldd:
            r16 = 16
        Ldf:
            r23 = r23 | r16
            goto Lcd
        Le2:
            r0 = r0 | 384(0x180, float:5.38E-43)
            r16 = r0
            r0 = r2 & 7168(0x1c00, float:1.0045E-41)
            if (r0 != 0) goto Lf8
            boolean r0 = r10.f(r14)
            if (r0 == 0) goto Lf3
            r25 = 2048(0x800, float:2.87E-42)
            goto Lf5
        Lf3:
            r25 = 1024(0x400, float:1.435E-42)
        Lf5:
            r0 = r16 | r25
            goto Lfa
        Lf8:
            r0 = r16
        Lfa:
            r16 = r2 & r24
            if (r16 != 0) goto L100
            r0 = r0 | 8192(0x2000, float:1.148E-41)
        L100:
            r16 = r2 & r18
            r50 = r0
            r0 = r49
            if (r16 != 0) goto L113
            boolean r16 = r10.C(r0)
            if (r16 == 0) goto L110
            r20 = r21
        L110:
            r16 = r50 | r20
            goto L115
        L113:
            r16 = r50
        L115:
            r18 = 1533916891(0x5b6db6db, float:6.691062E16)
            r0 = r11 & r18
            r1 = 306783378(0x12492492, float:6.3469493E-28)
            if (r0 != r1) goto L14a
            r0 = 374491(0x5b6db, float:5.24774E-40)
            r0 = r16 & r0
            r1 = 74898(0x12492, float:1.04954E-40)
            if (r0 != r1) goto L14a
            boolean r0 = r10.j()
            if (r0 != 0) goto L130
            goto L14a
        L130:
            r10.I()
            r12 = r30
            r5 = r34
            r11 = r40
            r13 = r42
            r15 = r44
            r18 = r47
            r14 = r4
            r3 = r9
            r0 = r10
            r4 = r33
            r8 = r37
            r10 = r39
            goto L23e
        L14a:
            r10.z0()
            r0 = r51 & 1
            r1 = -267975681(0xfffffffff00703ff, float:-1.6714123E29)
            r18 = -57345(0xffffffffffff1fff, float:NaN)
            if (r0 == 0) goto L17e
            boolean r0 = r10.g0()
            if (r0 == 0) goto L15e
            goto L17e
        L15e:
            r10.I()
            r0 = r11 & r1
            r1 = r16 & r18
            r3 = r33
            r5 = r34
            r22 = r39
            r11 = r40
            r23 = r47
            r20 = r0
            r21 = r1
            r18 = r4
            r16 = r9
            r8 = r37
            r4 = r42
            r0 = r44
            goto L1b0
        L17e:
            if (r8 == 0) goto L183
            O0.i$a r0 = O0.i.a.f14365a
            r9 = r0
        L183:
            float r0 = p446w0.A.f77937c
            w0.A r8 = p446w0.A.f77935a
            y0.J r8 = p486y0.L.f84287b
            V0.f0 r8 = p446w0.C6391d4.b(r8, r10)
            long r20 = p446w0.C6478q0.b(r6, r10)
            float r22 = p446w0.A.f77936b
            r1 = r1 & r11
            if (r13 == 0) goto L197
            r4 = 0
        L197:
            H0.h r11 = p482xh.X.f83990a
            long r23 = p446w0.C6478q0.b(r14, r10)
            r13 = r16 & r18
            r3 = r0
            r18 = r4
            r5 = r8
            r16 = r9
            r0 = r11
            r4 = r17
            r8 = r20
            r11 = r22
            r20 = r1
            r21 = r13
        L1b0:
            r10.Z()
            z0.E1 r1 = p312p1.C5675o0.f67966h
            java.lang.Object r1 = r10.y(r1)
            O1.c r1 = (O1.c) r1
            r13 = r0
            xh.w r0 = new xh.w
            r2 = r1
            r14 = r10
            r15 = r13
            r10 = r22
            r1 = r30
            r13 = r12
            r12 = r41
            r0.<init>(r1, r2, r3, r4, r5, r6, r8, r10, r11, r12, r13)
            r12 = r1
            r13 = r3
            r28 = r4
            r17 = r5
            r25 = r8
            r27 = r11
            r1 = -1561972662(0xffffffffa2e6304a, float:-6.2392753E-18)
            H0.h r3 = H0.i.b(r14, r1, r0)
            xh.x r0 = new xh.x
            r0.<init>(r15, r12)
            r1 = -644643664(0xffffffffd99384b0, float:-5.190339E15)
            H0.h r4 = H0.i.b(r14, r1, r0)
            r0 = -1811412627(0xffffffff9408096d, float:-6.868104E-27)
            r14.z(r0)
            boolean r0 = r14.O(r12)
            java.lang.Object r1 = r14.A()
            if (r0 != 0) goto L1fc
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r0) goto L205
        L1fc:
            com.apple.android.music.common.g0 r1 = new com.apple.android.music.common.g0
            r0 = 1
            r1.<init>(r12, r0)
            r14.t(r1)
        L205:
            r5 = r1
            oi.a r5 = (p308oi.a) r5
            r0 = 0
            r14.Y(r0)
            int r0 = r20 >> 6
            r0 = r0 & 14
            r0 = r0 | 27648(0x6c00, float:3.8743E-41)
            r1 = r21 & 112(0x70, float:1.57E-43)
            r0 = r0 | r1
            int r1 = r21 >> 9
            r1 = r1 & 896(0x380, float:1.256E-42)
            r0 = r0 | r1
            int r1 = r21 << 9
            r1 = r1 & r19
            r11 = r0 | r1
            r6 = r45
            r2 = r49
            r10 = r14
            r0 = r16
            r1 = r18
            r8 = r23
            b(r0, r1, r2, r3, r4, r5, r6, r8, r10, r11)
            r3 = r0
            r14 = r1
            r18 = r8
            r0 = r10
            r4 = r13
            r5 = r17
            r10 = r22
            r8 = r25
            r11 = r27
            r13 = r28
        L23e:
            z0.S0 r0 = r0.a0()
            if (r0 == 0) goto L261
            r1 = r0
            xh.y r0 = new xh.y
            r2 = r31
            r6 = r35
            r16 = r45
            r20 = r49
            r21 = r51
            r22 = r52
            r23 = r53
            r29 = r1
            r1 = r12
            r12 = r41
            r0.<init>(r1, r2, r3, r4, r5, r6, r8, r10, r11, r12, r13, r14, r15, r16, r18, r20, r21, r22, r23)
            r1 = r29
            r1.f85921d = r0
        L261:
            return
    }

    public static final void b(O0.i r15, H0.h r16, H0.h r17, H0.h r18, H0.h r19, p308oi.a r20, long r21, long r23, p506z0.InterfaceC6988n r25, int r26) {
            r1 = r16
            r9 = r17
            r3 = r18
            r5 = r19
            r6 = r20
            r7 = r21
            r10 = r23
            r12 = r26
            java.lang.String r0 = "modifier"
            kotlin.jvm.internal.l.g(r15, r0)
            java.lang.String r0 = "sheetOffset"
            kotlin.jvm.internal.l.g(r6, r0)
            r0 = 268160570(0xffbce3a, float:2.4829946E-29)
            r2 = r25
            z0.q r13 = r2.i(r0)
            r0 = r12 & 14
            if (r0 != 0) goto L32
            boolean r0 = r13.O(r15)
            if (r0 == 0) goto L2f
            r0 = 4
            goto L30
        L2f:
            r0 = 2
        L30:
            r0 = r0 | r12
            goto L33
        L32:
            r0 = r12
        L33:
            r2 = r12 & 112(0x70, float:1.57E-43)
            if (r2 != 0) goto L43
            boolean r2 = r13.C(r1)
            if (r2 == 0) goto L40
            r2 = 32
            goto L42
        L40:
            r2 = 16
        L42:
            r0 = r0 | r2
        L43:
            r2 = r12 & 896(0x380, float:1.256E-42)
            if (r2 != 0) goto L53
            boolean r2 = r13.C(r9)
            if (r2 == 0) goto L50
            r2 = 256(0x100, float:3.59E-43)
            goto L52
        L50:
            r2 = 128(0x80, float:1.8E-43)
        L52:
            r0 = r0 | r2
        L53:
            r2 = r12 & 7168(0x1c00, float:1.0045E-41)
            if (r2 != 0) goto L63
            boolean r2 = r13.C(r3)
            if (r2 == 0) goto L60
            r2 = 2048(0x800, float:2.87E-42)
            goto L62
        L60:
            r2 = 1024(0x400, float:1.435E-42)
        L62:
            r0 = r0 | r2
        L63:
            r2 = 57344(0xe000, float:8.0356E-41)
            r2 = r2 & r12
            if (r2 != 0) goto L75
            boolean r2 = r13.C(r5)
            if (r2 == 0) goto L72
            r2 = 16384(0x4000, float:2.2959E-41)
            goto L74
        L72:
            r2 = 8192(0x2000, float:1.148E-41)
        L74:
            r0 = r0 | r2
        L75:
            r2 = 458752(0x70000, float:6.42848E-40)
            r2 = r2 & r12
            if (r2 != 0) goto L86
            boolean r2 = r13.C(r6)
            if (r2 == 0) goto L83
            r2 = 131072(0x20000, float:1.83671E-40)
            goto L85
        L83:
            r2 = 65536(0x10000, float:9.1835E-41)
        L85:
            r0 = r0 | r2
        L86:
            r2 = 3670016(0x380000, float:5.142788E-39)
            r2 = r2 & r12
            if (r2 != 0) goto L97
            boolean r2 = r13.f(r7)
            if (r2 == 0) goto L94
            r2 = 1048576(0x100000, float:1.469368E-39)
            goto L96
        L94:
            r2 = 524288(0x80000, float:7.34684E-40)
        L96:
            r0 = r0 | r2
        L97:
            r2 = 29360128(0x1c00000, float:7.052966E-38)
            r2 = r2 & r12
            if (r2 != 0) goto La8
            boolean r2 = r13.f(r10)
            if (r2 == 0) goto La5
            r2 = 8388608(0x800000, float:1.1754944E-38)
            goto La7
        La5:
            r2 = 4194304(0x400000, float:5.877472E-39)
        La7:
            r0 = r0 | r2
        La8:
            r2 = 23967451(0x16db6db, float:4.3661218E-38)
            r0 = r0 & r2
            r2 = 4793490(0x492492, float:6.71711E-39)
            if (r0 != r2) goto Lbc
            boolean r0 = r13.j()
            if (r0 != 0) goto Lb8
            goto Lbc
        Lb8:
            r13.I()
            goto L11b
        Lbc:
            z0.E1 r0 = p312p1.C5675o0.f67966h
            java.lang.Object r0 = r13.y(r0)
            O1.c r0 = (O1.c) r0
            r2 = -1811410695(0xffffffff940810f9, float:-6.8695926E-27)
            r13.z(r2)
            boolean r2 = r13.C(r3)
            boolean r14 = r13.C(r1)
            r2 = r2 | r14
            boolean r14 = r13.O(r15)
            r2 = r2 | r14
            boolean r14 = r13.f(r7)
            r2 = r2 | r14
            boolean r14 = r13.f(r10)
            r2 = r2 | r14
            boolean r14 = r13.C(r9)
            r2 = r2 | r14
            boolean r14 = r13.O(r0)
            r2 = r2 | r14
            boolean r14 = r13.C(r5)
            r2 = r2 | r14
            boolean r14 = r13.C(r6)
            r2 = r2 | r14
            java.lang.Object r14 = r13.A()
            if (r2 != 0) goto L100
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r14 != r2) goto L110
        L100:
            r10 = r0
            xh.D r0 = new xh.D
            r4 = r15
            r2 = r5
            r11 = r6
            r5 = r7
            r7 = r23
            r0.<init>(r1, r2, r3, r4, r5, r7, r9, r10, r11)
            r13.t(r0)
            r14 = r0
        L110:
            oi.p r14 = (p308oi.p) r14
            r0 = 0
            r13.Y(r0)
            r1 = 1
            r2 = 0
            p252m1.K0.a(r2, r14, r13, r0, r1)
        L11b:
            z0.S0 r13 = r13.a0()
            if (r13 == 0) goto L138
            xh.E r0 = new xh.E
            r1 = r15
            r2 = r16
            r3 = r17
            r4 = r18
            r5 = r19
            r6 = r20
            r7 = r21
            r9 = r23
            r11 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r9, r11)
            r13.f85921d = r0
        L138:
            return
    }

    public static final void c(p482xh.Q r24, p308oi.l r25, float r26, boolean r27, V0.f0 r28, long r29, long r31, float r33, float r34, H0.h r35, H0.h r36, p506z0.InterfaceC6988n r37, int r38) {
            r1 = r24
            r2 = r25
            r3 = r26
            r5 = r28
            r0 = r35
            r4 = r36
            java.lang.String r6 = "state"
            kotlin.jvm.internal.l.g(r1, r6)
            java.lang.String r6 = "calculateAnchors"
            kotlin.jvm.internal.l.g(r2, r6)
            java.lang.String r6 = "shape"
            kotlin.jvm.internal.l.g(r5, r6)
            r6 = -1298944552(0xffffffffb293add8, float:-1.7192107E-8)
            r7 = r37
            z0.q r14 = r7.i(r6)
            boolean r6 = r14.O(r1)
            if (r6 == 0) goto L2c
            r6 = 4
            goto L2d
        L2c:
            r6 = 2
        L2d:
            r6 = r38 | r6
            boolean r9 = r14.C(r2)
            if (r9 == 0) goto L38
            r9 = 32
            goto L3a
        L38:
            r9 = 16
        L3a:
            r6 = r6 | r9
            boolean r9 = r14.d(r3)
            if (r9 == 0) goto L44
            r9 = 256(0x100, float:3.59E-43)
            goto L46
        L44:
            r9 = 128(0x80, float:1.8E-43)
        L46:
            r6 = r6 | r9
            r9 = r27
            boolean r10 = r14.c(r9)
            if (r10 == 0) goto L52
            r10 = 2048(0x800, float:2.87E-42)
            goto L54
        L52:
            r10 = 1024(0x400, float:1.435E-42)
        L54:
            r6 = r6 | r10
            boolean r10 = r14.O(r5)
            if (r10 == 0) goto L5e
            r10 = 16384(0x4000, float:2.2959E-41)
            goto L60
        L5e:
            r10 = 8192(0x2000, float:1.148E-41)
        L60:
            r6 = r6 | r10
            r10 = r29
            boolean r12 = r14.f(r10)
            if (r12 == 0) goto L6c
            r12 = 131072(0x20000, float:1.83671E-40)
            goto L6e
        L6c:
            r12 = 65536(0x10000, float:9.1835E-41)
        L6e:
            r6 = r6 | r12
            r12 = r31
            boolean r15 = r14.f(r12)
            if (r15 == 0) goto L7a
            r15 = 1048576(0x100000, float:1.469368E-39)
            goto L7c
        L7a:
            r15 = 524288(0x80000, float:7.34684E-40)
        L7c:
            r6 = r6 | r15
            r15 = r33
            boolean r16 = r14.d(r15)
            if (r16 == 0) goto L88
            r16 = 8388608(0x800000, float:1.1754944E-38)
            goto L8a
        L88:
            r16 = 4194304(0x400000, float:5.877472E-39)
        L8a:
            r6 = r6 | r16
            r7 = r34
            boolean r16 = r14.d(r7)
            if (r16 == 0) goto L97
            r16 = 67108864(0x4000000, float:1.5046328E-36)
            goto L99
        L97:
            r16 = 33554432(0x2000000, float:9.403955E-38)
        L99:
            r6 = r6 | r16
            boolean r16 = r14.C(r0)
            if (r16 == 0) goto La4
            r16 = 536870912(0x20000000, float:1.0842022E-19)
            goto La6
        La4:
            r16 = 268435456(0x10000000, float:2.524355E-29)
        La6:
            r6 = r6 | r16
            boolean r16 = r14.C(r4)
            if (r16 == 0) goto Lb1
            r16 = 4
            goto Lb3
        Lb1:
            r16 = 2
        Lb3:
            r17 = 1533916891(0x5b6db6db, float:6.691062E16)
            r8 = r6 & r17
            r5 = 306783378(0x12492492, float:6.3469493E-28)
            if (r8 != r5) goto Lce
            r5 = r16 & 11
            r8 = 2
            if (r5 != r8) goto Lce
            boolean r5 = r14.j()
            if (r5 != 0) goto Lc9
            goto Lce
        Lc9:
            r14.I()
            goto L1e3
        Lce:
            r5 = 773894976(0x2e20b340, float:3.6538994E-11)
            r14.z(r5)
            r5 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r14.z(r5)
            java.lang.Object r5 = r14.A()
            z0.n$a$a r8 = p506z0.InterfaceC6988n.a.f86081a
            if (r5 != r8) goto Lf8
            z0.S r5 = p506z0.V.f85954a
            ei.e r5 = r14.p()
            r37 = r6
            z0.e1 r6 = new z0.e1
            r6.<init>(r5)
            z0.I r5 = new z0.I
            r5.<init>(r6)
            r14.t(r5)
            goto Lfa
        Lf8:
            r37 = r6
        Lfa:
            r6 = 0
            r14.Y(r6)
            z0.I r5 = (p506z0.I) r5
            Nj.G r5 = r5.f85887a
            r14.Y(r6)
            O.D0 r6 = O.D0.Vertical
            xh.H r7 = new xh.H
            r7.<init>(r5, r2, r1)
            p506z0.V.c(r1, r7, r14)
            O0.i$a r7 = O0.i.a.f14365a
            r9 = 0
            r10 = 1
            O0.i r7 = S.C2062f1.t(r7, r9, r3, r10)
            r9 = 1065353216(0x3f800000, float:1.0)
            O0.i r7 = S.C2062f1.e(r7, r9)
            r9 = 1157296644(0x44faf204, float:2007.563)
            r14.z(r9)
            boolean r9 = r14.O(r1)
            java.lang.Object r11 = r14.A()
            java.lang.String r10 = "orientation"
            xh.o<T> r3 = r1.f83967a
            if (r9 != 0) goto L136
            if (r11 != r8) goto L134
            goto L136
        L134:
            r5 = 0
            goto L14c
        L136:
            xh.J r9 = new xh.J
            r9.<init>(r5, r1)
            java.lang.String r5 = "draggableState"
            kotlin.jvm.internal.l.g(r3, r5)
            kotlin.jvm.internal.l.g(r6, r10)
            xh.s r11 = new xh.s
            r11.<init>(r3, r9, r6)
            r14.t(r11)
            goto L134
        L14c:
            r14.Y(r5)
            h1.a r11 = (p154h1.a) r11
            r5 = 0
            O0.i r7 = p154h1.f.a(r7, r11, r5)
            z0.C0 r9 = r3.l
            java.lang.Object r9 = r9.getValue()
            if (r9 == 0) goto L161
            r20 = 1
            goto L163
        L161:
            r20 = 0
        L163:
            java.lang.String r9 = "<this>"
            kotlin.jvm.internal.l.g(r7, r9)
            kotlin.jvm.internal.l.g(r6, r10)
            xh.e r9 = new xh.e
            r9.<init>(r3, r5)
            r19 = 0
            r22 = 0
            xh.o$c r3 = r3.f84071f
            r23 = 32
            r18 = r27
            r16 = r3
            r17 = r6
            r15 = r7
            r21 = r9
            O0.i r3 = O.C1737a0.a(r15, r16, r17, r18, r19, r20, r21, r22, r23)
            r5 = -1811406678(0xffffffff940820aa, float:-6.872687E-27)
            r14.z(r5)
            boolean r5 = r14.O(r1)
            boolean r6 = r14.C(r2)
            r5 = r5 | r6
            java.lang.Object r6 = r14.A()
            if (r5 != 0) goto L19c
            if (r6 != r8) goto L1a4
        L19c:
            xh.K r6 = new xh.K
            r6.<init>(r1, r2)
            r14.t(r6)
        L1a4:
            oi.l r6 = (p308oi.l) r6
            r5 = 0
            r14.Y(r5)
            O0.i r3 = p252m1.C5467r0.a(r3, r6)
            xh.L r5 = new xh.L
            r5.<init>(r0, r4)
            r6 = 1286207133(0x4ca9f69d, float:8.9109736E7)
            H0.h r5 = H0.i.b(r14, r6, r5)
            int r6 = r37 >> 9
            r7 = r6 & 112(0x70, float:1.57E-43)
            r8 = 12582912(0xc00000, float:1.7632415E-38)
            r7 = r7 | r8
            r8 = r6 & 896(0x380, float:1.256E-42)
            r7 = r7 | r8
            r8 = r6 & 7168(0x1c00, float:1.0045E-41)
            r7 = r7 | r8
            r8 = 57344(0xe000, float:8.0356E-41)
            r8 = r8 & r6
            r7 = r7 | r8
            r8 = 458752(0x70000, float:6.42848E-40)
            r6 = r6 & r8
            r15 = r7 | r6
            r16 = 64
            r12 = 0
            r6 = r29
            r8 = r31
            r10 = r33
            r11 = r34
            r4 = r3
            r13 = r5
            r5 = r28
            p446w0.C6455m5.a(r4, r5, r6, r8, r10, r11, r12, r13, r14, r15, r16)
        L1e3:
            z0.S0 r15 = r14.a0()
            if (r15 == 0) goto L204
            xh.M r0 = new xh.M
            r3 = r26
            r4 = r27
            r5 = r28
            r6 = r29
            r8 = r31
            r10 = r33
            r11 = r34
            r12 = r35
            r13 = r36
            r14 = r38
            r0.<init>(r1, r2, r3, r4, r5, r6, r8, r10, r11, r12, r13, r14)
            r15.f85921d = r0
        L204:
            return
    }

    public static final p482xh.P d(p482xh.Q r4, p506z0.InterfaceC6988n r5) {
            java.lang.String r0 = "sheetState"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = -1936578969(0xffffffff8c922667, float:-2.2517974E-31)
            r5.z(r0)
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            r1 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r5.z(r1)
            java.lang.Object r1 = r5.A()
            if (r1 != r0) goto L21
            w0.W4 r1 = new w0.W4
            r1.<init>()
            r5.t(r1)
        L21:
            r5.N()
            w0.W4 r1 = (p446w0.W4) r1
            r2 = 511388516(0x1e7b2b64, float:1.3296802E-20)
            r5.z(r2)
            boolean r2 = r5.O(r4)
            boolean r3 = r5.O(r1)
            r2 = r2 | r3
            java.lang.Object r3 = r5.A()
            if (r2 != 0) goto L3d
            if (r3 != r0) goto L45
        L3d:
            xh.P r3 = new xh.P
            r3.<init>(r4, r1)
            r5.t(r3)
        L45:
            r5.N()
            xh.P r3 = (p482xh.P) r3
            r5.N()
            return r3
    }
}
