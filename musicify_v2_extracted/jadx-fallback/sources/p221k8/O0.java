package p221k8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class O0 {
    public static final void a(O0.i r51, java.lang.String r52, java.lang.String r53, java.lang.String r54, java.time.LocalDateTime r55, java.lang.String r56, V0.C2558y r57, float r58, p003a0.g r59, boolean r60, p199j7.a r61, int r62, p308oi.a r63, p506z0.InterfaceC6988n r64, int r65) {
            r1 = r51
            r2 = r52
            r0 = r53
            r3 = r54
            r8 = r59
            r4 = r60
            r5 = r63
            r6 = r65
            java.lang.String r7 = "artworkShape"
            kotlin.jvm.internal.l.g(r8, r7)
            java.lang.String r7 = "onMoreIconClicked"
            kotlin.jvm.internal.l.g(r5, r7)
            r7 = -664305240(0xffffffffd86781a8, float:-1.0181762E15)
            r9 = r64
            z0.q r13 = r9.i(r7)
            r7 = r6 & 6
            if (r7 != 0) goto L32
            boolean r7 = r13.O(r1)
            if (r7 == 0) goto L2f
            r7 = 4
            goto L30
        L2f:
            r7 = 2
        L30:
            r7 = r7 | r6
            goto L33
        L32:
            r7 = r6
        L33:
            r10 = r6 & 48
            r11 = 16
            r12 = 32
            if (r10 != 0) goto L45
            boolean r10 = r13.O(r2)
            if (r10 == 0) goto L43
            r10 = r12
            goto L44
        L43:
            r10 = r11
        L44:
            r7 = r7 | r10
        L45:
            r10 = r6 & 384(0x180, float:5.38E-43)
            if (r10 != 0) goto L55
            boolean r10 = r13.O(r0)
            if (r10 == 0) goto L52
            r10 = 256(0x100, float:3.59E-43)
            goto L54
        L52:
            r10 = 128(0x80, float:1.8E-43)
        L54:
            r7 = r7 | r10
        L55:
            r10 = r6 & 3072(0xc00, float:4.305E-42)
            if (r10 != 0) goto L65
            boolean r10 = r13.O(r3)
            if (r10 == 0) goto L62
            r10 = 2048(0x800, float:2.87E-42)
            goto L64
        L62:
            r10 = 1024(0x400, float:1.435E-42)
        L64:
            r7 = r7 | r10
        L65:
            r10 = r6 & 24576(0x6000, float:3.4438E-41)
            if (r10 != 0) goto L79
            r10 = r55
            boolean r16 = r13.C(r10)
            if (r16 == 0) goto L74
            r16 = 16384(0x4000, float:2.2959E-41)
            goto L76
        L74:
            r16 = 8192(0x2000, float:1.148E-41)
        L76:
            r7 = r7 | r16
            goto L7b
        L79:
            r10 = r55
        L7b:
            r16 = 196608(0x30000, float:2.75506E-40)
            r16 = r6 & r16
            r14 = r56
            if (r16 != 0) goto L90
            boolean r16 = r13.O(r14)
            if (r16 == 0) goto L8c
            r16 = 131072(0x20000, float:1.83671E-40)
            goto L8e
        L8c:
            r16 = 65536(0x10000, float:9.1835E-41)
        L8e:
            r7 = r7 | r16
        L90:
            r16 = 1572864(0x180000, float:2.204052E-39)
            r16 = r6 & r16
            r14 = r57
            if (r16 != 0) goto La5
            boolean r16 = r13.O(r14)
            if (r16 == 0) goto La1
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto La3
        La1:
            r16 = 524288(0x80000, float:7.34684E-40)
        La3:
            r7 = r7 | r16
        La5:
            r16 = 12582912(0xc00000, float:1.7632415E-38)
            r16 = r6 & r16
            r14 = r58
            if (r16 != 0) goto Lba
            boolean r16 = r13.d(r14)
            if (r16 == 0) goto Lb6
            r16 = 8388608(0x800000, float:1.1754944E-38)
            goto Lb8
        Lb6:
            r16 = 4194304(0x400000, float:5.877472E-39)
        Lb8:
            r7 = r7 | r16
        Lba:
            r16 = 100663296(0x6000000, float:2.4074124E-35)
            r16 = r6 & r16
            if (r16 != 0) goto Lcd
            boolean r16 = r13.O(r8)
            if (r16 == 0) goto Lc9
            r16 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lcb
        Lc9:
            r16 = 33554432(0x2000000, float:9.403955E-38)
        Lcb:
            r7 = r7 | r16
        Lcd:
            r16 = 805306368(0x30000000, float:4.656613E-10)
            r16 = r6 & r16
            if (r16 != 0) goto Le0
            boolean r16 = r13.c(r4)
            if (r16 == 0) goto Ldc
            r16 = 536870912(0x20000000, float:1.0842022E-19)
            goto Lde
        Ldc:
            r16 = 268435456(0x10000000, float:2.524355E-29)
        Lde:
            r7 = r7 | r16
        Le0:
            r27 = r7
            r7 = r62
            boolean r16 = r13.e(r7)
            if (r16 == 0) goto Leb
            r11 = r12
        Leb:
            r12 = 6
            r11 = r11 | r12
            boolean r16 = r13.C(r5)
            if (r16 == 0) goto Lf6
            r16 = 256(0x100, float:3.59E-43)
            goto Lf8
        Lf6:
            r16 = 128(0x80, float:1.8E-43)
        Lf8:
            r11 = r11 | r16
            r16 = 306783379(0x12492493, float:6.34695E-28)
            r9 = r27 & r16
            r12 = 306783378(0x12492492, float:6.3469493E-28)
            if (r9 != r12) goto L119
            r9 = r11 & 147(0x93, float:2.06E-43)
            r12 = 146(0x92, float:2.05E-43)
            if (r9 != r12) goto L119
            boolean r9 = r13.j()
            if (r9 != 0) goto L111
            goto L119
        L111:
            r13.I()
            r11 = r61
            r6 = r5
            goto L4ef
        L119:
            j7.a r28 = p199j7.a.SPECIFIC_RECTANGLE
            r9 = 1065353216(0x3f800000, float:1.0)
            O0.i r12 = S.C2062f1.e(r1, r9)
            java.lang.String r9 = "concert_hub_list_lockup"
            O0.i r9 = com.apple.android.music.utils.ExtensionsKt.b(r12, r9, r13)
            S.e$l r12 = S.C2057e.f18733c
            O0.e$a r6 = O0.c.a.f14350m
            r3 = 0
            S.z r15 = S.C2099x.a(r12, r6, r13, r3)
            long r3 = r13.f86140T
            int r3 = java.lang.Long.hashCode(r3)
            z0.J0 r4 = r13.T()
            O0.i r9 = O0.h.c(r9, r13)
            o1.g$a r18 = p291o1.InterfaceC5563g.f66765I
            r18.getClass()
            r18 = r6
            o1.E$a r6 = p291o1.InterfaceC5563g.a.f66767b
            r13.G()
            boolean r0 = r13.f86139S
            if (r0 == 0) goto L152
            r13.H(r6)
            goto L155
        L152:
            r13.r()
        L155:
            o1.g$a$c r0 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r15, r0, r13)
            o1.g$a$e r15 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r4, r15, r13)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            o1.g$a$b r4 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r13, r3, r4)
            o1.g$a$a r3 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r13, r3)
            o1.g$a$d r14 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r9, r14, r13)
            r9 = 1327267535(0x4f1c7ecf, float:2.6255562E9)
            r13.P(r9)
            O0.i$a r21 = O0.i.a.f14365a
            if (r60 == 0) goto L1bf
            float r9 = p221k8.P0.f62122b
            float r19 = p221k8.P0.f62123c
            float r9 = r9 + r19
            float r19 = p221k8.P0.f62124d
            float r22 = r9 + r19
            z0.E1 r9 = Rb.n.f17009d
            java.lang.Object r9 = r13.y(r9)
            bc.a r9 = (p036bc.a) r9
            long r1 = r9.f35622I
            r24 = 0
            r25 = 0
            r23 = 0
            r26 = 14
            O0.i r9 = S.O0.j(r21, r22, r23, r24, r25, r26)
            r36 = r21
            r21 = r1
            r1 = 2131165680(0x7f0701f0, float:1.7945584E38)
            float r1 = E1.M.f(r13, r1)
            r2 = r14
            r14 = 6
            r19 = r15
            r15 = 0
            r10 = r1
            r41 = r2
            r38 = r11
            r39 = r12
            r40 = r19
            r11 = r21
            r1 = 2
            r2 = 1065353216(0x3f800000, float:1.0)
            p446w0.C1.a(r9, r10, r11, r13, r14, r15)
        L1bd:
            r9 = 0
            goto L1cd
        L1bf:
            r38 = r11
            r39 = r12
            r41 = r14
            r40 = r15
            r36 = r21
            r1 = 2
            r2 = 1065353216(0x3f800000, float:1.0)
            goto L1bd
        L1cd:
            r13.Y(r9)
            r9 = r36
            O0.i r10 = S.C2062f1.e(r9, r2)
            float r11 = p221k8.P0.f62121a
            r12 = 0
            O0.i r10 = S.C2062f1.h(r10, r11, r12, r1)
            O0.e$b r11 = O0.c.a.f14349k
            S.e$k r12 = S.C2057e.f18731a
            r14 = 48
            S.a1 r11 = S.Y0.a(r12, r11, r13, r14)
            long r14 = r13.f86140T
            int r12 = java.lang.Long.hashCode(r14)
            z0.J0 r14 = r13.T()
            O0.i r10 = O0.h.c(r10, r13)
            r13.G()
            boolean r15 = r13.f86139S
            if (r15 == 0) goto L200
            r13.H(r6)
            goto L203
        L200:
            r13.r()
        L203:
            p506z0.H1.c(r11, r0, r13)
            r11 = r40
            p506z0.H1.c(r14, r11, r13)
            J3.C1366x.f(r12, r13, r4, r13, r3)
            r12 = r41
            p506z0.H1.c(r10, r12, r13)
            O0.e r10 = O0.c.a.f14339a
            r14 = 0
            m1.a0 r10 = S.C2076l.d(r10, r14)
            long r14 = r13.f86140T
            int r14 = java.lang.Long.hashCode(r14)
            z0.J0 r15 = r13.T()
            O0.i r2 = O0.h.c(r9, r13)
            r13.G()
            boolean r1 = r13.f86139S
            if (r1 == 0) goto L233
            r13.H(r6)
            goto L236
        L233:
            r13.r()
        L236:
            p506z0.H1.c(r10, r0, r13)
            p506z0.H1.c(r15, r11, r13)
            J3.C1366x.f(r14, r13, r4, r13, r3)
            p506z0.H1.c(r2, r12, r13)
            S.q r1 = S.C2086q.f18836a
            float r2 = p221k8.P0.f62122b
            O0.i r2 = S.C2062f1.n(r9, r2)
            java.lang.String r10 = r28.a()
            int r14 = r27 >> 12
            r15 = r14 & 112(0x70, float:1.57E-43)
            r16 = r6
            r6 = 6
            r15 = r15 | r6
            r6 = r14 & 7168(0x1c00, float:1.0045E-41)
            r6 = r6 | r15
            r15 = 57344(0xe000, float:8.0356E-41)
            r14 = r14 & r15
            r6 = r6 | r14
            int r14 = r27 << 3
            r15 = 29360128(0x1c00000, float:7.052966E-38)
            r14 = r14 & r15
            r17 = r6 | r14
            int r6 = r38 >> 3
            r6 = r6 & 14
            r23 = r13
            r13 = 0
            r15 = 0
            r14 = r18
            r18 = r6
            r6 = 0
            r21 = r9
            r9 = 0
            r41 = r12
            r12 = 0
            r19 = 2852(0xb24, float:3.997E-42)
            r5 = r56
            r46 = r4
            r45 = r11
            r43 = r14
            r44 = r16
            r16 = r23
            r42 = r38
            r47 = r41
            r11 = r57
            r4 = r2
            r14 = r7
            r2 = r21
            r7 = r58
            Sb.G1.a(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            O0.e r4 = O0.c.a.f14347i
            O0.i r1 = r1.a(r2, r4)
            float r4 = p221k8.P0.f62123c
            O0.i r8 = S.D0.b(r1, r4, r4)
            Sb.V$a r9 = new Sb.V$a
            r1 = 40
            float r10 = (float) r1
            g8.a r11 = new g8.a
            r1 = 9
            long r12 = O1.q.k(r1)
            r1 = 10
            long r16 = O1.q.k(r1)
            r14 = 2131296321(0x7f090041, float:1.8210555E38)
            r15 = 20
            r11.<init>(r12, r14, r15, r16)
            g8.a r12 = new g8.a
            r1 = 25
            long r13 = O1.q.k(r1)
            long r17 = O1.q.k(r1)
            r15 = 2131296287(0x7f09001f, float:1.8210486E38)
            r16 = 20
            r12.<init>(r13, r15, r16, r17)
            r6 = 6
            float r13 = (float) r6
            r1 = 3
            float r14 = (float) r1
            r1 = 2
            float r15 = (float) r1
            r9.<init>(r10, r11, r12, r13, r14, r15)
            int r1 = r27 >> 9
            r13 = r1 & 112(0x70, float:1.57E-43)
            r14 = 8
            r11 = 0
            r10 = r9
            r12 = r23
            r9 = r55
            Sb.U.a(r8, r9, r10, r11, r12, r13, r14)
            r13 = r12
            r5 = 1
            r13.Y(r5)
            float r7 = p221k8.P0.f62124d
            float r22 = r7 + r4
            r24 = 0
            r25 = 0
            r23 = 0
            r26 = 14
            r21 = r2
            O0.i r2 = S.O0.j(r21, r22, r23, r24, r25, r26)
            r36 = r21
            r4 = 1065353216(0x3f800000, float:1.0)
            double r7 = (double) r4
            r9 = 0
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 <= 0) goto L30b
            goto L310
        L30b:
            java.lang.String r7 = "invalid weight; must be greater than zero"
            T.a.a(r7)
        L310:
            S.x0 r7 = new S.x0
            r7.<init>(r4, r5)
            O0.i r2 = r2.d1(r7)
            r4 = r39
            r14 = r43
            r9 = 0
            S.z r4 = S.C2099x.a(r4, r14, r13, r9)
            long r7 = r13.f86140T
            int r7 = java.lang.Long.hashCode(r7)
            z0.J0 r8 = r13.T()
            O0.i r2 = O0.h.c(r2, r13)
            r13.G()
            boolean r10 = r13.f86139S
            if (r10 == 0) goto L33d
            r10 = r44
            r13.H(r10)
            goto L340
        L33d:
            r13.r()
        L340:
            p506z0.H1.c(r4, r0, r13)
            r11 = r45
            p506z0.H1.c(r8, r11, r13)
            r0 = r46
            J3.C1366x.f(r7, r13, r0, r13, r3)
            r12 = r47
            p506z0.H1.c(r2, r12, r13)
            r0 = 980754423(0x3a751ff7, float:9.3507714E-4)
            r13.P(r0)
            if (r52 == 0) goto L39b
            r0 = r5
            long r4 = Rb.C1872a.f(r13)
            z0.E1 r2 = Rb.n.f17010e
            java.lang.Object r2 = r13.y(r2)
            bc.g r2 = (p036bc.g) r2
            g8.a r2 = r2.f35716t
            z1.X r22 = r2.d(r13)
            int r2 = r27 >> 3
            r24 = r2 & 14
            r20 = 0
            r21 = 0
            r3 = 0
            r37 = r6
            r6 = 0
            r8 = 0
            r14 = r9
            r9 = 0
            r10 = 0
            r11 = 0
            r23 = r13
            r13 = 0
            r2 = r14
            r14 = 0
            r15 = 0
            r17 = 0
            r18 = 0
            r19 = 1
            r25 = 24576(0x6000, float:3.4438E-41)
            r26 = 114682(0x1bffa, float:1.60704E-40)
            r0 = r2
            r2 = r52
            p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r13 = r23
            goto L39e
        L39b:
            r37 = r6
            r0 = r9
        L39e:
            r13.Y(r0)
            r2 = 980764457(0x3a754729, float:9.356612E-4)
            r13.P(r2)
            r2 = 0
            if (r53 == 0) goto L3fa
            r4 = 1
            long r5 = Rb.C1872a.g(r2, r13, r4)
            z0.E1 r7 = Rb.n.f17010e
            java.lang.Object r7 = r13.y(r7)
            bc.g r7 = (p036bc.g) r7
            g8.a r7 = r7.w
            z1.X r22 = r7.d(r13)
            int r7 = r27 >> 6
            r24 = r7 & 14
            r20 = 0
            r21 = 0
            r7 = r2
            r3 = 0
            r48 = r4
            r4 = r5
            r8 = r7
            r6 = 0
            r9 = r8
            r8 = 0
            r10 = r9
            r9 = 0
            r11 = r10
            r10 = 0
            r14 = r11
            r11 = 0
            r23 = r13
            r13 = 0
            r15 = r14
            r14 = 0
            r17 = r15
            r15 = 0
            r18 = r17
            r17 = 0
            r25 = r18
            r18 = 0
            r19 = 1
            r26 = r25
            r25 = 24576(0x6000, float:3.4438E-41)
            r29 = r26
            r26 = 114682(0x1bffa, float:1.60704E-40)
            r2 = r53
            p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r13 = r23
        L3fa:
            r13.Y(r0)
            r2 = 980775049(0x3a757089, float:9.3627773E-4)
            r13.P(r2)
            if (r54 == 0) goto L449
            r2 = 1
            r3 = 0
            long r5 = Rb.C1872a.g(r3, r13, r2)
            z0.E1 r7 = Rb.n.f17010e
            java.lang.Object r7 = r13.y(r7)
            bc.g r7 = (p036bc.g) r7
            g8.a r7 = r7.w
            z1.X r22 = r7.d(r13)
            r24 = r1 & 14
            r20 = 0
            r21 = 0
            r17 = r3
            r3 = 0
            r4 = r5
            r6 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r23 = r13
            r13 = 0
            r14 = 0
            r15 = 0
            r18 = r17
            r17 = 0
            r49 = r18
            r18 = 0
            r19 = 1
            r25 = 24576(0x6000, float:3.4438E-41)
            r26 = 114682(0x1bffa, float:1.60704E-40)
            r1 = r2
            r2 = r54
            p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r13 = r23
            goto L44a
        L449:
            r1 = 1
        L44a:
            r13.Y(r0)
            r13.Y(r1)
            r2 = 2132018938(0x7f1406fa, float:1.9676197E38)
            java.lang.String r2 = O1.q.s(r13, r2)
            r3 = 287351224(0x1120a1b8, float:1.2671608E-28)
            r13.P(r3)
            java.lang.Object r3 = r13.A()
            z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != r4) goto L469
            Q.l r3 = J3.C1344j.c(r13)
        L469:
            r30 = r3
            Q.k r30 = (Q.k) r30
            r13.Y(r0)
            r3 = 287354619(0x1120aefb, float:1.2675695E-28)
            r13.P(r3)
            r3 = r42
            r3 = r3 & 896(0x380, float:1.256E-42)
            r5 = 256(0x100, float:3.59E-43)
            if (r3 != r5) goto L480
            r3 = r1
            goto L481
        L480:
            r3 = r0
        L481:
            java.lang.Object r5 = r13.A()
            if (r3 != 0) goto L48d
            if (r5 != r4) goto L48a
            goto L48d
        L48a:
            r6 = r63
            goto L498
        L48d:
            Sb.c6 r5 = new Sb.c6
            r3 = 1
            r6 = r63
            r5.<init>(r3, r6)
            r13.t(r5)
        L498:
            r34 = r5
            oi.a r34 = (p308oi.a) r34
            r13.Y(r0)
            r32 = 0
            r33 = 0
            r31 = 0
            r35 = 28
            r29 = r36
            O0.i r3 = K.U.b(r29, r30, r31, r32, r33, r34, r35)
            r5 = 287358067(0x1120bc73, float:1.2679845E-28)
            r13.P(r5)
            boolean r5 = r13.O(r2)
            java.lang.Object r7 = r13.A()
            if (r5 != 0) goto L4bf
            if (r7 != r4) goto L4c8
        L4bf:
            Sb.d6 r7 = new Sb.d6
            r4 = 2
            r7.<init>(r2, r4)
            r13.t(r7)
        L4c8:
            oi.l r7 = (p308oi.l) r7
            r13.Y(r0)
            O0.i r10 = p447w1.v.b(r3, r0, r7)
            r0 = 2131231938(0x7f0804c2, float:1.8079971E38)
            r2 = 54
            b1.d r8 = p411u1.f.b(r0, r13, r2)
            r3 = 0
            long r11 = Rb.C1872a.g(r3, r13, r1)
            r15 = 0
            r9 = 0
            r14 = 48
            p446w0.R1.c(r8, r9, r10, r11, r13, r14, r15)
            r13.Y(r1)
            r13.Y(r1)
            r11 = r28
        L4ef:
            z0.S0 r15 = r13.a0()
            if (r15 == 0) goto L515
            k8.N0 r0 = new k8.N0
            r1 = r51
            r2 = r52
            r3 = r53
            r4 = r54
            r5 = r55
            r7 = r57
            r8 = r58
            r9 = r59
            r10 = r60
            r12 = r62
            r14 = r65
            r13 = r6
            r6 = r56
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r15.f85921d = r0
        L515:
            return
    }
}
