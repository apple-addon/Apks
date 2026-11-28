package Sb;

/* JADX INFO: renamed from: Sb.f3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2191f3 {
    public static final void a(O0.i r60, int r61, p425ui.f r62, java.lang.String r63, java.lang.String r64, java.lang.String r65, java.lang.String r66, java.lang.String r67, boolean r68, p308oi.l r69, p506z0.InterfaceC6988n r70, int r71) {
            r1 = r60
            r2 = r61
            r3 = r62
            r4 = r63
            r0 = r64
            r5 = r65
            r6 = r66
            r7 = r67
            r8 = r68
            r9 = r69
            r10 = r71
            r11 = 0
            r13 = 6
            java.lang.String r14 = "valueRange"
            kotlin.jvm.internal.l.g(r3, r14)
            java.lang.String r14 = "onValueChanged"
            kotlin.jvm.internal.l.g(r9, r14)
            r14 = -101881323(0xfffffffff9ed6a15, float:-1.5409074E35)
            r15 = r70
            z0.q r15 = r15.i(r14)
            r14 = r10 & 6
            r16 = 48
            r12 = 2
            if (r14 != 0) goto L3d
            boolean r14 = r15.O(r1)
            if (r14 == 0) goto L3a
            r14 = 4
            goto L3b
        L3a:
            r14 = r12
        L3b:
            r14 = r14 | r10
            goto L3e
        L3d:
            r14 = r10
        L3e:
            r17 = r10 & 48
            if (r17 != 0) goto L4f
            boolean r17 = r15.e(r2)
            if (r17 == 0) goto L4b
            r17 = 32
            goto L4d
        L4b:
            r17 = 16
        L4d:
            r14 = r14 | r17
        L4f:
            r13 = r10 & 384(0x180, float:5.38E-43)
            if (r13 != 0) goto L5f
            boolean r13 = r15.C(r3)
            if (r13 == 0) goto L5c
            r13 = 256(0x100, float:3.59E-43)
            goto L5e
        L5c:
            r13 = 128(0x80, float:1.8E-43)
        L5e:
            r14 = r14 | r13
        L5f:
            r13 = r10 & 3072(0xc00, float:4.305E-42)
            if (r13 != 0) goto L6f
            boolean r13 = r15.O(r4)
            if (r13 == 0) goto L6c
            r13 = 2048(0x800, float:2.87E-42)
            goto L6e
        L6c:
            r13 = 1024(0x400, float:1.435E-42)
        L6e:
            r14 = r14 | r13
        L6f:
            r13 = r10 & 24576(0x6000, float:3.4438E-41)
            if (r13 != 0) goto L80
            r13 = 0
            boolean r13 = r15.O(r13)
            if (r13 == 0) goto L7d
            r13 = 16384(0x4000, float:2.2959E-41)
            goto L7f
        L7d:
            r13 = 8192(0x2000, float:1.148E-41)
        L7f:
            r14 = r14 | r13
        L80:
            r13 = 196608(0x30000, float:2.75506E-40)
            r13 = r13 & r10
            if (r13 != 0) goto L91
            boolean r13 = r15.O(r0)
            if (r13 == 0) goto L8e
            r13 = 131072(0x20000, float:1.83671E-40)
            goto L90
        L8e:
            r13 = 65536(0x10000, float:9.1835E-41)
        L90:
            r14 = r14 | r13
        L91:
            r13 = 1572864(0x180000, float:2.204052E-39)
            r13 = r13 & r10
            if (r13 != 0) goto La2
            boolean r13 = r15.O(r5)
            if (r13 == 0) goto L9f
            r13 = 1048576(0x100000, float:1.469368E-39)
            goto La1
        L9f:
            r13 = 524288(0x80000, float:7.34684E-40)
        La1:
            r14 = r14 | r13
        La2:
            r13 = 12582912(0xc00000, float:1.7632415E-38)
            r13 = r13 & r10
            if (r13 != 0) goto Lb3
            boolean r13 = r15.O(r6)
            if (r13 == 0) goto Lb0
            r13 = 8388608(0x800000, float:1.1754944E-38)
            goto Lb2
        Lb0:
            r13 = 4194304(0x400000, float:5.877472E-39)
        Lb2:
            r14 = r14 | r13
        Lb3:
            r13 = 100663296(0x6000000, float:2.4074124E-35)
            r13 = r71 & r13
            if (r13 != 0) goto Lc5
            boolean r13 = r15.O(r7)
            if (r13 == 0) goto Lc2
            r13 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lc4
        Lc2:
            r13 = 33554432(0x2000000, float:9.403955E-38)
        Lc4:
            r14 = r14 | r13
        Lc5:
            r13 = 805306368(0x30000000, float:4.656613E-10)
            r13 = r71 & r13
            if (r13 != 0) goto Ld7
            boolean r13 = r15.c(r8)
            if (r13 == 0) goto Ld4
            r13 = 536870912(0x20000000, float:1.0842022E-19)
            goto Ld6
        Ld4:
            r13 = 268435456(0x10000000, float:2.524355E-29)
        Ld6:
            r14 = r14 | r13
        Ld7:
            r37 = r14
            boolean r13 = r15.C(r9)
            if (r13 == 0) goto Le2
            r38 = 4
            goto Le4
        Le2:
            r38 = r12
        Le4:
            r13 = 306783379(0x12492493, float:6.34695E-28)
            r13 = r37 & r13
            r14 = 306783378(0x12492492, float:6.3469493E-28)
            if (r13 != r14) goto Lff
            r13 = r38 & 3
            if (r13 != r12) goto Lff
            boolean r13 = r15.j()
            if (r13 != 0) goto Lf9
            goto Lff
        Lf9:
            r15.I()
            r3 = r9
            goto L41b
        Lff:
            int r13 = r3.f76976a
            int r14 = r3.f76977b
            int r8 = p425ui.j.h(r2, r13, r14)
            r10 = -808478230(0xffffffffcfcf99ea, float:-6.965941E9)
            r15.P(r10)
            java.lang.Object r10 = r15.A()
            r20 = r8
            z0.n$a$a r8 = p506z0.InterfaceC6988n.a.f86081a
            if (r10 != r8) goto L11b
            Q.l r10 = J3.C1344j.c(r15)
        L11b:
            Q.k r10 = (Q.k) r10
            r15.Y(r11)
            r21 = r8
            r8 = 1065353216(0x3f800000, float:1.0)
            O0.i r11 = S.C2062f1.e(r1, r8)
            r8 = 2131166531(0x7f070543, float:1.794731E38)
            float r8 = E1.M.f(r15, r8)
            r9 = 0
            O0.i r8 = S.C2062f1.h(r11, r8, r9, r12)
            if (r68 == 0) goto L139
            r11 = 1065353216(0x3f800000, float:1.0)
            goto L13c
        L139:
            r11 = 1052938076(0x3ec28f5c, float:0.38)
        L13c:
            O0.i r8 = R6.b.d(r8, r11)
            r11 = 2131166597(0x7f070585, float:1.7947444E38)
            float r11 = E1.M.f(r15, r11)
            r9 = 2131166598(0x7f070586, float:1.7947446E38)
            float r9 = E1.M.f(r15, r9)
            O0.i r8 = S.O0.g(r8, r11, r9)
            S.e$c r9 = S.C2057e.f18735e
            O0.e$a r11 = O0.c.a.f14350m
            r12 = 6
            S.z r9 = S.C2099x.a(r9, r11, r15, r12)
            long r11 = r15.f86140T
            int r11 = java.lang.Long.hashCode(r11)
            z0.J0 r12 = r15.T()
            O0.i r8 = O0.h.c(r8, r15)
            o1.g$a r17 = p291o1.InterfaceC5563g.f66765I
            r17.getClass()
            r17 = r10
            o1.E$a r10 = p291o1.InterfaceC5563g.a.f66767b
            r15.G()
            boolean r1 = r15.f86139S
            if (r1 == 0) goto L17d
            r15.H(r10)
            goto L180
        L17d:
            r15.r()
        L180:
            o1.g$a$c r1 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r9, r1, r15)
            o1.g$a$e r9 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r12, r9, r15)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            o1.g$a$b r12 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r15, r11, r12)
            o1.g$a$a r11 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r15, r11)
            r26 = r9
            o1.g$a$d r9 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r8, r9, r15)
            r8 = -355097269(0xffffffffead5a54b, float:-1.2914089E26)
            r15.P(r8)
            O0.i$a r8 = O0.i.a.f14365a
            if (r4 == 0) goto L1af
            int r27 = r4.length()
            if (r27 != 0) goto L1c8
        L1af:
            r59 = r8
            r58 = r9
            r54 = r10
            r57 = r11
            r56 = r12
            r49 = r13
            r50 = r14
            r53 = r17
            r51 = r20
            r52 = r21
            r55 = r26
            r2 = 0
            goto L251
        L1c8:
            java.lang.String r2 = "basic_preference"
            O0.i r2 = com.apple.android.music.utils.ExtensionsKt.b(r8, r2, r15)
            r27 = r2
            z0.E1 r2 = Rb.n.f17010e
            java.lang.Object r2 = r15.y(r2)
            bc.g r2 = (p036bc.g) r2
            g8.a r2 = r2.l
            z1.X r2 = r2.d(r15)
            r28 = r2
            z0.E1 r2 = Rb.n.f17009d
            java.lang.Object r2 = r15.y(r2)
            bc.a r2 = (p036bc.a) r2
            long r2 = r2.f35667z
            int r29 = r37 >> 9
            r29 = r29 & 14
            r30 = 0
            r22 = 0
            r31 = 1065353216(0x3f800000, float:1.0)
            r23 = 0
            r33 = r8
            r32 = r9
            r8 = 0
            r34 = r10
            r10 = 0
            r35 = r11
            r11 = 0
            r36 = r12
            r12 = 0
            r39 = r13
            r40 = r14
            r13 = 0
            r25 = r15
            r41 = 2
            r15 = 0
            r42 = r16
            r16 = 0
            r44 = r17
            r43 = 8388608(0x800000, float:1.1754944E-38)
            r17 = 0
            r45 = 67108864(0x4000000, float:1.5046328E-36)
            r19 = 0
            r46 = r20
            r20 = 0
            r47 = r21
            r21 = 0
            r5 = r27
            r27 = 0
            r24 = r28
            r48 = 0
            r28 = 131064(0x1fff8, float:1.8366E-40)
            r6 = r2
            r55 = r26
            r26 = r29
            r2 = r30
            r58 = r32
            r59 = r33
            r54 = r34
            r57 = r35
            r56 = r36
            r49 = r39
            r50 = r40
            r53 = r44
            r51 = r46
            r52 = r47
            p446w0.S5.b(r4, r5, r6, r8, r10, r11, r12, r13, r15, r16, r17, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            r15 = r25
        L251:
            r15.Y(r2)
            r4 = -355086434(0xffffffffead5cf9e, float:-1.2924082E26)
            r15.P(r4)
            r15.Y(r2)
            r4 = -355075194(0xffffffffead5fb86, float:-1.2934449E26)
            r15.P(r4)
            if (r63 == 0) goto L26b
            int r4 = r63.length()
            if (r4 != 0) goto L26e
        L26b:
            r5 = r59
            goto L27e
        L26e:
            r4 = 2131166632(0x7f0705a8, float:1.7947515E38)
            float r4 = E1.M.f(r15, r4)
            r5 = r59
            O0.i r4 = S.C2062f1.f(r5, r4)
            E1.M.c(r4, r15)
        L27e:
            r15.Y(r2)
            O0.e$b r4 = O0.c.a.f14349k
            S.e$k r6 = S.C2057e.f18731a
            r7 = 48
            S.a1 r4 = S.Y0.a(r6, r4, r15, r7)
            long r6 = r15.f86140T
            int r6 = java.lang.Long.hashCode(r6)
            z0.J0 r7 = r15.T()
            O0.i r5 = O0.h.c(r5, r15)
            r15.G()
            boolean r8 = r15.f86139S
            if (r8 == 0) goto L2a6
            r8 = r54
            r15.H(r8)
            goto L2a9
        L2a6:
            r15.r()
        L2a9:
            p506z0.H1.c(r4, r1, r15)
            r1 = r55
            p506z0.H1.c(r7, r1, r15)
            r1 = r56
            r4 = r57
            J3.C1366x.f(r6, r15, r1, r15, r4)
            r1 = r58
            p506z0.H1.c(r5, r1, r15)
            r1 = -849569271(0xffffffffcd5c9a09, float:-2.3131765E8)
            r15.P(r1)
            if (r0 != 0) goto L2c6
            goto L2cb
        L2c6:
            b(r0, r15, r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
        L2cb:
            r15.Y(r2)
            r1 = 1065353216(0x3f800000, float:1.0)
            double r4 = (double) r1
            r6 = 0
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 <= 0) goto L2d8
            goto L2dd
        L2d8:
            java.lang.String r4 = "invalid weight; must be greater than zero"
            T.a.a(r4)
        L2dd:
            S.x0 r4 = new S.x0
            r5 = 1
            r4.<init>(r1, r5)
            r1 = 2131166477(0x7f07050d, float:1.79472E38)
            float r1 = E1.M.f(r15, r1)
            r6 = 2
            r7 = 0
            O0.i r1 = S.O0.h(r4, r1, r7, r6)
            java.lang.String r4 = "preference_slider"
            O0.i r1 = com.apple.android.music.utils.ExtensionsKt.b(r1, r4, r15)
            r4 = -849557622(0xffffffffcd5cc78a, float:-2.3150403E8)
            r15.P(r4)
            r4 = 29360128(0x1c00000, float:7.052966E-38)
            r4 = r37 & r4
            r6 = 8388608(0x800000, float:1.1754944E-38)
            if (r4 != r6) goto L306
            r11 = r5
            goto L307
        L306:
            r11 = r2
        L307:
            r4 = 234881024(0xe000000, float:1.5777218E-30)
            r4 = r37 & r4
            r6 = 67108864(0x4000000, float:1.5046328E-36)
            if (r4 != r6) goto L311
            r4 = r5
            goto L312
        L311:
            r4 = r2
        L312:
            r4 = r4 | r11
            java.lang.Object r6 = r15.A()
            if (r4 != 0) goto L323
            r4 = r52
            if (r6 != r4) goto L31e
            goto L325
        L31e:
            r7 = r66
            r8 = r67
            goto L331
        L323:
            r4 = r52
        L325:
            Sb.Y2 r6 = new Sb.Y2
            r7 = r66
            r8 = r67
            r6.<init>(r7, r2, r8)
            r15.t(r6)
        L331:
            oi.l r6 = (p308oi.l) r6
            r15.Y(r2)
            O0.i r6 = p447w1.v.b(r1, r2, r6)
            r1 = r51
            float r9 = (float) r1
            r10 = r49
            float r11 = (float) r10
            r12 = r50
            float r13 = (float) r12
            ui.a r14 = new ui.a
            r14.<init>(r11, r13)
            int r10 = r12 - r10
            int r11 = r10 + (-1)
            if (r11 >= 0) goto L34f
            r11 = r2
        L34f:
            w0.y4 r10 = p446w0.C6537y4.f79999a
            z0.E1 r10 = Rb.n.f17009d
            java.lang.Object r12 = r15.y(r10)
            bc.a r12 = (p036bc.a) r12
            long r12 = r12.f35623J
            java.lang.Object r16 = r15.y(r10)
            r5 = r16
            bc.a r5 = (p036bc.a) r5
            long r2 = r5.f35623J
            java.lang.Object r5 = r15.y(r10)
            bc.a r5 = (p036bc.a) r5
            r17 = r2
            long r2 = r5.w
            java.lang.Object r5 = r15.y(r10)
            bc.a r5 = (p036bc.a) r5
            r21 = r2
            long r2 = r5.w
            java.lang.Object r5 = r15.y(r10)
            bc.a r5 = (p036bc.a) r5
            r25 = r2
            long r2 = r5.w
            java.lang.Object r5 = r15.y(r10)
            bc.a r5 = (p036bc.a) r5
            r27 = r2
            long r2 = r5.w
            long r19 = V0.C2558y.f23310h
            r36 = 0
            r23 = r19
            r29 = r19
            r33 = r19
            r31 = r2
            r35 = r15
            r15 = r12
            w0.r4 r2 = p446w0.C6537y4.e(r15, r17, r19, r21, r23, r25, r27, r29, r31, r33, r35, r36)
            r15 = r35
            r3 = -849530909(0xffffffffcd5d2fe3, float:-2.3193144E8)
            r15.P(r3)
            boolean r3 = r15.e(r1)
            r5 = r38 & 14
            r10 = 4
            if (r5 != r10) goto L3b3
            r5 = 1
            goto L3b4
        L3b3:
            r5 = 0
        L3b4:
            r3 = r3 | r5
            java.lang.Object r5 = r15.A()
            if (r3 != 0) goto L3c1
            if (r5 != r4) goto L3be
            goto L3c1
        L3be:
            r3 = r69
            goto L3cb
        L3c1:
            Sb.Z2 r5 = new Sb.Z2
            r3 = r69
            r5.<init>(r3, r1)
            r15.t(r5)
        L3cb:
            oi.l r5 = (p308oi.l) r5
            r1 = 0
            r15.Y(r1)
            Sb.c3 r1 = new Sb.c3
            r10 = r53
            r1.<init>(r10)
            r4 = 1557971243(0x5cdcc12b, float:4.9709508E17)
            r12 = 1
            H0.h r1 = H0.i.c(r4, r12, r1, r15)
            Sb.e3 r4 = new Sb.e3
            r13 = r68
            r4.<init>(r13)
            r0 = 2006086828(0x779274ac, float:5.940951E33)
            H0.h r0 = H0.i.c(r0, r12, r4, r15)
            int r4 = r37 >> 18
            r4 = r4 & 7168(0x1c00, float:1.0045E-41)
            r16 = 907542528(0x36180000, float:2.2649765E-6)
            r16 = r4 | r16
            r18 = 16
            r8 = 0
            r17 = 0
            r4 = r9
            r7 = r13
            r13 = r0
            r9 = r2
            r0 = r12
            r12 = r1
            p446w0.D4.a(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r1 = -849440567(0xffffffffcd5e90c9, float:-2.3337691E8)
            r15.P(r1)
            if (r65 != 0) goto L410
            r5 = r65
            r1 = 0
            goto L418
        L410:
            r5 = r65
            r1 = 0
            b(r5, r15, r1)
            kotlin.Unit r2 = kotlin.Unit.f62964a
        L418:
            F9.k.g(r15, r1, r0, r0)
        L41b:
            z0.S0 r12 = r15.a0()
            if (r12 == 0) goto L43c
            Sb.a3 r0 = new Sb.a3
            r1 = r60
            r2 = r61
            r4 = r63
            r7 = r66
            r8 = r67
            r9 = r68
            r11 = r71
            r10 = r3
            r6 = r5
            r3 = r62
            r5 = r64
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r12.f85921d = r0
        L43c:
            return
    }

    public static final void b(java.lang.String r25, p506z0.InterfaceC6988n r26, int r27) {
            r0 = r25
            r1 = -1138471774(0xffffffffbc244ca2, float:-0.010028036)
            r2 = r26
            z0.q r1 = r2.i(r1)
            boolean r2 = r1.O(r0)
            r3 = 2
            if (r2 == 0) goto L14
            r2 = 4
            goto L15
        L14:
            r2 = r3
        L15:
            r2 = r27 | r2
            r4 = r2 & 3
            if (r4 != r3) goto L28
            boolean r3 = r1.j()
            if (r3 != 0) goto L22
            goto L28
        L22:
            r1.I()
            r21 = r1
            goto L62
        L28:
            z0.E1 r3 = Rb.n.f17010e
            java.lang.Object r3 = r1.y(r3)
            bc.g r3 = (p036bc.g) r3
            g8.a r3 = r3.w
            z1.X r20 = r3.d(r1)
            z0.E1 r3 = Rb.n.f17009d
            java.lang.Object r3 = r1.y(r3)
            bc.a r3 = (p036bc.a) r3
            long r3 = r3.f35614A
            r22 = r2 & 14
            r18 = 0
            r19 = 0
            r21 = r1
            r1 = 0
            r2 = r3
            r4 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r15 = 0
            r16 = 0
            r17 = 1
            r23 = 24576(0x6000, float:3.4438E-41)
            r24 = 114682(0x1bffa, float:1.60704E-40)
            p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
        L62:
            z0.S0 r1 = r21.a0()
            if (r1 == 0) goto L72
            Sb.b3 r2 = new Sb.b3
            r3 = 0
            r4 = r27
            r2.<init>(r0, r4, r3)
            r1.f85921d = r2
        L72:
            return
    }
}
