package p221k8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Z1 {
    public static final void a(O0.i r66, java.time.LocalDateTime r67, java.lang.String r68, java.lang.String r69, java.lang.String r70, java.lang.String r71, boolean r72, boolean r73, p308oi.a r74, p506z0.InterfaceC6988n r75, int r76) {
            r1 = r66
            r2 = r68
            r0 = r69
            r3 = r70
            r4 = r71
            r5 = r72
            r6 = r73
            r7 = r74
            r8 = r76
            java.lang.String r9 = "onMoreIconClicked"
            kotlin.jvm.internal.l.g(r7, r9)
            r9 = -609648671(0xffffffffdba97fe1, float:-9.541975E16)
            r10 = r75
            z0.q r14 = r10.i(r9)
            r9 = r8 & 6
            if (r9 != 0) goto L2f
            boolean r9 = r14.O(r1)
            if (r9 == 0) goto L2c
            r9 = 4
            goto L2d
        L2c:
            r9 = 2
        L2d:
            r9 = r9 | r8
            goto L30
        L2f:
            r9 = r8
        L30:
            r12 = r8 & 48
            if (r12 != 0) goto L43
            r12 = r67
            boolean r13 = r14.C(r12)
            if (r13 == 0) goto L3f
            r13 = 32
            goto L41
        L3f:
            r13 = 16
        L41:
            r9 = r9 | r13
            goto L45
        L43:
            r12 = r67
        L45:
            r13 = r8 & 384(0x180, float:5.38E-43)
            if (r13 != 0) goto L55
            boolean r13 = r14.O(r2)
            if (r13 == 0) goto L52
            r13 = 256(0x100, float:3.59E-43)
            goto L54
        L52:
            r13 = 128(0x80, float:1.8E-43)
        L54:
            r9 = r9 | r13
        L55:
            r13 = r8 & 3072(0xc00, float:4.305E-42)
            if (r13 != 0) goto L65
            boolean r13 = r14.O(r0)
            if (r13 == 0) goto L62
            r13 = 2048(0x800, float:2.87E-42)
            goto L64
        L62:
            r13 = 1024(0x400, float:1.435E-42)
        L64:
            r9 = r9 | r13
        L65:
            r13 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r13 != 0) goto L75
            boolean r13 = r14.O(r3)
            if (r13 == 0) goto L72
            r13 = 16384(0x4000, float:2.2959E-41)
            goto L74
        L72:
            r13 = 8192(0x2000, float:1.148E-41)
        L74:
            r9 = r9 | r13
        L75:
            r13 = 196608(0x30000, float:2.75506E-40)
            r13 = r13 & r8
            if (r13 != 0) goto L86
            boolean r13 = r14.O(r4)
            if (r13 == 0) goto L83
            r13 = 131072(0x20000, float:1.83671E-40)
            goto L85
        L83:
            r13 = 65536(0x10000, float:9.1835E-41)
        L85:
            r9 = r9 | r13
        L86:
            r13 = 1572864(0x180000, float:2.204052E-39)
            r13 = r13 & r8
            if (r13 != 0) goto L97
            boolean r13 = r14.c(r5)
            if (r13 == 0) goto L94
            r13 = 1048576(0x100000, float:1.469368E-39)
            goto L96
        L94:
            r13 = 524288(0x80000, float:7.34684E-40)
        L96:
            r9 = r9 | r13
        L97:
            r13 = 12582912(0xc00000, float:1.7632415E-38)
            r13 = r13 & r8
            if (r13 != 0) goto La8
            boolean r13 = r14.c(r6)
            if (r13 == 0) goto La5
            r13 = 8388608(0x800000, float:1.1754944E-38)
            goto La7
        La5:
            r13 = 4194304(0x400000, float:5.877472E-39)
        La7:
            r9 = r9 | r13
        La8:
            r13 = 100663296(0x6000000, float:2.4074124E-35)
            r13 = r13 & r8
            if (r13 != 0) goto Lb9
            boolean r13 = r14.C(r7)
            if (r13 == 0) goto Lb6
            r13 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lb8
        Lb6:
            r13 = 33554432(0x2000000, float:9.403955E-38)
        Lb8:
            r9 = r9 | r13
        Lb9:
            r35 = r9
            r9 = 38347923(0x2492493, float:1.4777644E-37)
            r9 = r35 & r9
            r13 = 38347922(0x2492492, float:1.4777643E-37)
            if (r9 != r13) goto Ld1
            boolean r9 = r14.j()
            if (r9 != 0) goto Lcc
            goto Ld1
        Lcc:
            r14.I()
            goto L59e
        Ld1:
            r9 = 1065353216(0x3f800000, float:1.0)
            O0.i r13 = S.C2062f1.e(r1, r9)
            java.lang.String r10 = "concert_list_lockup"
            O0.i r10 = com.apple.android.music.utils.ExtensionsKt.b(r13, r10, r14)
            S.e$l r13 = S.C2057e.f18733c
            O0.e$a r9 = O0.c.a.f14350m
            r3 = 0
            S.z r11 = S.C2099x.a(r13, r9, r14, r3)
            long r3 = r14.f86140T
            int r3 = java.lang.Long.hashCode(r3)
            z0.J0 r4 = r14.T()
            O0.i r10 = O0.h.c(r10, r14)
            o1.g$a r19 = p291o1.InterfaceC5563g.f66765I
            r19.getClass()
            r19 = r3
            o1.E$a r3 = p291o1.InterfaceC5563g.a.f66767b
            r14.G()
            boolean r15 = r14.f86139S
            if (r15 == 0) goto L108
            r14.H(r3)
            goto L10b
        L108:
            r14.r()
        L10b:
            o1.g$a$c r15 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r11, r15, r14)
            o1.g$a$e r11 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r4, r11, r14)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r19)
            o1.g$a$b r6 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r14, r4, r6)
            o1.g$a$a r4 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r14, r4)
            o1.g$a$d r7 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r10, r7, r14)
            r10 = -1280476275(0xffffffffb3ad7b8d, float:-8.078414E-8)
            r14.P(r10)
            O0.i$a r10 = O0.i.a.f14365a
            r19 = r15
            if (r5 == 0) goto L18a
            float r21 = p221k8.X1.f62271a
            float r22 = p221k8.X1.f62273c
            float r24 = r21 + r22
            r21 = r13
            long r12 = Rb.C1872a.c(r14)
            float r22 = p221k8.X1.f62274d
            r8 = -1025583969(0xffffffffc2ded49f, float:-111.415276)
            r14.P(r8)
            z0.E1 r8 = p312p1.C5675o0.f67966h
            java.lang.Object r8 = r14.y(r8)
            O1.c r8 = (O1.c) r8
            float r8 = r8.y1()
            float r8 = r8 * r22
            r15 = 0
            r14.Y(r15)
            r0 = 0
            r15 = 1
            O0.i r23 = S.O0.h(r10, r0, r8, r15)
            r26 = 0
            r27 = 0
            r25 = 0
            r28 = 14
            O0.i r8 = S.O0.j(r23, r24, r25, r26, r27, r28)
            r15 = 2131165680(0x7f0701f0, float:1.7945584E38)
            float r15 = E1.M.f(r14, r15)
            r22 = r11
            r11 = r15
            r15 = 0
            r23 = 2
            r16 = 0
            r1 = r10
            r10 = r8
            r8 = r1
            r1 = r0
            r0 = r19
            r36 = r21
            r37 = r22
            p446w0.C1.a(r10, r11, r12, r14, r15, r16)
        L188:
            r15 = 0
            goto L193
        L18a:
            r8 = r10
            r37 = r11
            r36 = r13
            r0 = r19
            r1 = 0
            goto L188
        L193:
            r14.Y(r15)
            r10 = 1065353216(0x3f800000, float:1.0)
            O0.i r11 = S.C2062f1.e(r8, r10)
            float r10 = p221k8.X1.f62272b
            r12 = 2
            O0.i r1 = S.C2062f1.h(r11, r10, r1, r12)
            O0.e$b r10 = O0.c.a.f14349k
            S.e$k r11 = S.C2057e.f18731a
            r12 = 48
            S.a1 r13 = S.Y0.a(r11, r10, r14, r12)
            r16 = r13
            long r12 = r14.f86140T
            int r12 = java.lang.Long.hashCode(r12)
            z0.J0 r13 = r14.T()
            O0.i r1 = O0.h.c(r1, r14)
            r14.G()
            boolean r15 = r14.f86139S
            if (r15 == 0) goto L1ca
            r14.H(r3)
        L1c7:
            r15 = r16
            goto L1ce
        L1ca:
            r14.r()
            goto L1c7
        L1ce:
            p506z0.H1.c(r15, r0, r14)
            r15 = r37
            p506z0.H1.c(r13, r15, r14)
            J3.C1366x.f(r12, r14, r6, r14, r4)
            p506z0.H1.c(r1, r7, r14)
            S.c1 r1 = S.C2053c1.f18727a
            Sb.V$a r37 = new Sb.V$a
            r12 = 48
            float r13 = (float) r12
            g8.a r38 = new g8.a
            r16 = 10
            long r39 = O1.q.k(r16)
            r45 = 14
            long r43 = O1.q.k(r45)
            r41 = 2131296321(0x7f090041, float:1.8210555E38)
            r42 = 20
            r38.<init>(r39, r41, r42, r43)
            g8.a r40 = new g8.a
            r16 = 30
            long r47 = O1.q.k(r16)
            r16 = 28
            long r51 = O1.q.k(r16)
            r49 = 2131296287(0x7f09001f, float:1.8210486E38)
            r50 = 20
            r46 = r40
            r46.<init>(r47, r49, r50, r51)
            r12 = 8
            float r12 = (float) r12
            r2 = 4
            float r2 = (float) r2
            r42 = r2
            r2 = 2
            float r2 = (float) r2
            r43 = r2
            r41 = r12
            r39 = r38
            r38 = r13
            r37.<init>(r38, r39, r40, r41, r42, r43)
            r2 = 1887992916(0x70887c54, float:3.379221E29)
            r14.P(r2)
            if (r73 != 0) goto L237
            boolean r2 = B3.h.m(r14)
            if (r2 == 0) goto L234
            goto L237
        L234:
            r13 = 0
        L235:
            r2 = 0
            goto L239
        L237:
            r13 = 1
            goto L235
        L239:
            r14.Y(r2)
            r22 = r15
            r15 = r35 & 112(0x70, float:1.57E-43)
            r16 = 1
            r12 = r10
            r10 = 0
            r21 = r8
            r54 = r11
            r53 = r12
            r8 = r22
            r12 = r37
            r2 = 48
            r11 = r67
            Sb.U.a(r10, r11, r12, r13, r14, r15, r16)
            float r22 = p221k8.X1.f62273c
            r24 = 0
            r25 = 0
            r23 = 0
            r26 = 14
            O0.i r10 = S.O0.j(r21, r22, r23, r24, r25, r26)
            r11 = 1065353216(0x3f800000, float:1.0)
            r15 = 1
            O0.i r10 = r1.a(r10, r11, r15)
            r12 = r36
            S.z r9 = S.C2099x.a(r12, r9, r14, r2)
            long r12 = r14.f86140T
            int r12 = java.lang.Long.hashCode(r12)
            z0.J0 r13 = r14.T()
            O0.i r10 = O0.h.c(r10, r14)
            r14.G()
            boolean r2 = r14.f86139S
            if (r2 == 0) goto L289
            r14.H(r3)
            goto L28c
        L289:
            r14.r()
        L28c:
            p506z0.H1.c(r9, r0, r14)
            p506z0.H1.c(r13, r8, r14)
            J3.C1366x.f(r12, r14, r6, r14, r4)
            p506z0.H1.c(r10, r7, r14)
            r2 = -2138482162(0xffffffff80895a0e, float:-1.2613769E-38)
            r14.P(r2)
            if (r68 == 0) goto L30d
            r2 = r4
            long r4 = Rb.C1872a.f(r14)
            z0.E1 r9 = Rb.n.f17010e
            java.lang.Object r9 = r14.y(r9)
            bc.g r9 = (p036bc.g) r9
            g8.a r9 = r9.f35713q
            z1.X r22 = r9.d(r14)
            int r9 = r35 >> 6
            r24 = r9 & 14
            r20 = 0
            r9 = r21
            r21 = 0
            r10 = r3
            r3 = 0
            r12 = r6
            r13 = r7
            r6 = 0
            r37 = r8
            r8 = 0
            r16 = r9
            r9 = 0
            r17 = r10
            r10 = 0
            r23 = r11
            r25 = r12
            r11 = 0
            r26 = r13
            r13 = 0
            r31 = r14
            r14 = 0
            r29 = r15
            r27 = r16
            r15 = 0
            r28 = r17
            r17 = 0
            r30 = 0
            r18 = 0
            r32 = 48
            r19 = 1
            r33 = r25
            r25 = 24576(0x6000, float:3.4438E-41)
            r34 = r26
            r26 = 114682(0x1bffa, float:1.60704E-40)
            r75 = r1
            r58 = r2
            r60 = r27
            r55 = r28
            r1 = r30
            r23 = r31
            r57 = r33
            r59 = r34
            r56 = r37
            r2 = r68
            p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r14 = r23
            goto L31c
        L30d:
            r75 = r1
            r55 = r3
            r58 = r4
            r57 = r6
            r59 = r7
            r56 = r8
            r60 = r21
            r1 = 0
        L31c:
            r14.Y(r1)
            r12 = r53
            r2 = r54
            r15 = 48
            S.a1 r2 = S.Y0.a(r2, r12, r14, r15)
            long r3 = r14.f86140T
            int r3 = java.lang.Long.hashCode(r3)
            z0.J0 r4 = r14.T()
            r5 = r60
            O0.i r6 = O0.h.c(r5, r14)
            r14.G()
            boolean r7 = r14.f86139S
            if (r7 == 0) goto L346
            r10 = r55
            r14.H(r10)
            goto L349
        L346:
            r14.r()
        L349:
            p506z0.H1.c(r2, r0, r14)
            r8 = r56
            p506z0.H1.c(r4, r8, r14)
            r12 = r57
            r2 = r58
            J3.C1366x.f(r3, r14, r12, r14, r2)
            r13 = r59
            p506z0.H1.c(r6, r13, r14)
            r0 = -928628823(0xffffffffc8a63fa9, float:-340477.28)
            r14.P(r0)
            r0 = r75
            if (r69 == 0) goto L3bc
            r10 = 1065353216(0x3f800000, float:1.0)
            O0.i r2 = r0.a(r5, r10, r1)
            O0.i r3 = r0.b(r2)
            z0.E1 r2 = Rb.n.f17009d
            java.lang.Object r2 = r14.y(r2)
            bc.a r2 = (p036bc.a) r2
            long r6 = r2.f35615B
            long r6 = Rb.C1872a.g(r6, r14, r1)
            z0.E1 r2 = Rb.n.f17010e
            java.lang.Object r2 = r14.y(r2)
            bc.g r2 = (p036bc.g) r2
            g8.a r2 = r2.w
            z1.X r22 = r2.d(r14)
            int r2 = r35 >> 9
            r24 = r2 & 14
            r20 = 0
            r21 = 0
            r8 = r5
            r4 = r6
            r6 = 0
            r9 = r8
            r8 = 0
            r27 = r9
            r9 = 0
            r10 = 0
            r11 = 0
            r13 = 0
            r23 = r14
            r14 = 0
            r15 = 0
            r17 = 2
            r18 = 0
            r19 = 1
            r25 = 24960(0x6180, float:3.4976E-41)
            r26 = 110584(0x1aff8, float:1.54961E-40)
            r2 = r69
            r61 = r27
            p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r14 = r23
            goto L3be
        L3bc:
            r61 = r5
        L3be:
            r14.Y(r1)
            r2 = -928610298(0xffffffffc8a68806, float:-341056.2)
            r14.P(r2)
            r2 = 0
            if (r70 == 0) goto L465
            r4 = r61
            O0.i r11 = r0.b(r4)
            r5 = 1
            long r12 = Rb.C1872a.g(r2, r14, r5)
            z0.E1 r6 = Rb.n.f17010e
            java.lang.Object r7 = r14.y(r6)
            bc.g r7 = (p036bc.g) r7
            g8.a r7 = r7.w
            z1.X r30 = r7.d(r14)
            r29 = 0
            r32 = 0
            java.lang.String r10 = " • "
            r23 = r14
            r14 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r21 = 0
            r22 = 0
            r31 = r23
            r23 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r33 = 0
            r34 = 131064(0x1fff8, float:1.8366E-40)
            p446w0.S5.b(r10, r11, r12, r14, r16, r17, r18, r19, r21, r22, r23, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            r14 = r31
            O0.i r0 = r0.b(r4)
            z0.E1 r7 = Rb.n.f17009d
            java.lang.Object r7 = r14.y(r7)
            bc.a r7 = (p036bc.a) r7
            long r7 = r7.f35615B
            long r7 = Rb.C1872a.g(r7, r14, r1)
            java.lang.Object r6 = r14.y(r6)
            bc.g r6 = (p036bc.g) r6
            g8.a r6 = r6.w
            z1.X r22 = r6.d(r14)
            int r6 = r35 >> 12
            r24 = r6 & 14
            r20 = 0
            r21 = 0
            r29 = r5
            r64 = r7
            r8 = r4
            r4 = r64
            r6 = 0
            r9 = r8
            r8 = 0
            r27 = r9
            r9 = 0
            r10 = 0
            r11 = 0
            r13 = 0
            r23 = r14
            r14 = 0
            r15 = 0
            r17 = 2
            r18 = 0
            r19 = 1
            r25 = 24960(0x6180, float:3.4976E-41)
            r26 = 110584(0x1aff8, float:1.54961E-40)
            r2 = r70
            r3 = r0
            r60 = r27
            r0 = r29
            p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r14 = r23
            goto L468
        L465:
            r60 = r61
            r0 = 1
        L468:
            r14.Y(r1)
            r2 = -928582090(0xffffffffc8a6f636, float:-341937.7)
            r14.P(r2)
            if (r71 == 0) goto L4f9
            r2 = 0
            long r12 = Rb.C1872a.g(r2, r14, r0)
            z0.E1 r4 = Rb.n.f17010e
            java.lang.Object r5 = r14.y(r4)
            bc.g r5 = (p036bc.g) r5
            g8.a r5 = r5.w
            z1.X r30 = r5.d(r14)
            r29 = 0
            r32 = 0
            java.lang.String r10 = " • "
            r11 = 0
            r23 = r14
            r14 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r21 = 0
            r22 = 0
            r31 = r23
            r23 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r33 = 0
            r34 = 131066(0x1fffa, float:1.83663E-40)
            p446w0.S5.b(r10, r11, r12, r14, r16, r17, r18, r19, r21, r22, r23, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            r14 = r31
            z0.E1 r5 = Rb.n.f17009d
            java.lang.Object r5 = r14.y(r5)
            bc.a r5 = (p036bc.a) r5
            long r5 = r5.f35615B
            long r5 = Rb.C1872a.g(r5, r14, r1)
            java.lang.Object r4 = r14.y(r4)
            bc.g r4 = (p036bc.g) r4
            g8.a r4 = r4.w
            z1.X r22 = r4.d(r14)
            int r4 = r35 >> 15
            r24 = r4 & 14
            r20 = 0
            r21 = 0
            r62 = r2
            r3 = 0
            r4 = r5
            r6 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r13 = 0
            r23 = r14
            r14 = 0
            r15 = 0
            r17 = 2
            r18 = 0
            r19 = 1
            r25 = 24960(0x6180, float:3.4976E-41)
            r26 = 110586(0x1affa, float:1.54964E-40)
            r2 = r71
            p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r14 = r23
        L4f9:
            F9.k.g(r14, r1, r0, r0)
            r2 = 2132018938(0x7f1406fa, float:1.9676197E38)
            java.lang.String r2 = O1.q.s(r14, r2)
            r3 = 1888093679(0x708a05ef, float:3.4172884E29)
            r14.P(r3)
            java.lang.Object r3 = r14.A()
            z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != r4) goto L515
            Q.l r3 = J3.C1344j.c(r14)
        L515:
            r22 = r3
            Q.k r22 = (Q.k) r22
            r14.Y(r1)
            r3 = 1888097074(0x708a1332, float:3.418571E29)
            r14.P(r3)
            r3 = 234881024(0xe000000, float:1.5777218E-30)
            r3 = r35 & r3
            r5 = 67108864(0x4000000, float:1.5046328E-36)
            if (r3 != r5) goto L52c
            r3 = r0
            goto L52d
        L52c:
            r3 = r1
        L52d:
            java.lang.Object r5 = r14.A()
            if (r3 != 0) goto L539
            if (r5 != r4) goto L536
            goto L539
        L536:
            r7 = r74
            goto L545
        L539:
            Aa.f r5 = new Aa.f
            r3 = 13
            r7 = r74
            r5.<init>(r7, r3)
            r14.t(r5)
        L545:
            r26 = r5
            oi.a r26 = (p308oi.a) r26
            r14.Y(r1)
            r24 = 0
            r25 = 0
            r23 = 0
            r27 = 28
            r21 = r60
            O0.i r3 = K.U.b(r21, r22, r23, r24, r25, r26, r27)
            r5 = 1888100522(0x708a20aa, float:3.4198736E29)
            r14.P(r5)
            boolean r5 = r14.O(r2)
            java.lang.Object r6 = r14.A()
            if (r5 != 0) goto L56c
            if (r6 != r4) goto L575
        L56c:
            U5.O r6 = new U5.O
            r4 = 1
            r6.<init>(r2, r4)
            r14.t(r6)
        L575:
            oi.l r6 = (p308oi.l) r6
            r14.Y(r1)
            O0.i r12 = p447w1.v.b(r3, r1, r6)
            r1 = 2131231938(0x7f0804c2, float:1.8079971E38)
            r2 = 54
            b1.d r10 = p411u1.f.b(r1, r14, r2)
            r2 = 0
            long r1 = Rb.C1872a.g(r2, r14, r0)
            r17 = 0
            r11 = 0
            r16 = 48
            r15 = r14
            r13 = r1
            p446w0.R1.c(r10, r11, r12, r13, r15, r16, r17)
            r14 = r15
            r14.Y(r0)
            r14.Y(r0)
        L59e:
            z0.S0 r11 = r14.a0()
            if (r11 == 0) goto L5be
            k8.Y1 r0 = new k8.Y1
            r1 = r66
            r2 = r67
            r3 = r68
            r4 = r69
            r5 = r70
            r6 = r71
            r8 = r73
            r10 = r76
            r9 = r7
            r7 = r72
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r11.f85921d = r0
        L5be:
            return
    }
}
