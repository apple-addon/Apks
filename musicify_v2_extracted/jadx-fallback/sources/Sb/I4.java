package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class I4 {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f19577a = null;

        static {
                W8.c[] r0 = W8.c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                W8.c r1 = W8.c.f24804a     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                W8.c r1 = W8.c.f24810d     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                Sb.I4.a.f19577a = r0
                return
        }
    }

    public static final void a(O0.i r31, java.lang.String r32, Sb.U3 r33, java.util.List r34, W8.c r35, int r36, boolean r37, boolean r38, boolean r39, java.lang.String r40, Rb.A r41, p308oi.a r42, p308oi.q r43, p308oi.p r44, boolean r45, p506z0.InterfaceC6988n r46, int r47, int r48, int r49) {
            r1 = r32
            r8 = r34
            r5 = r35
            r13 = r43
            r14 = r44
            r15 = r49
            java.lang.String r0 = "entities"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "gridStyle"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "onLockupClicked"
            kotlin.jvm.internal.l.g(r13, r0)
            java.lang.String r0 = "onLockupLongClicked"
            kotlin.jvm.internal.l.g(r14, r0)
            r0 = -763184458(0xffffffffd282bab6, float:-2.8073912E11)
            r2 = r46
            z0.q r0 = r2.i(r0)
            r2 = r15 & 1
            if (r2 == 0) goto L33
            r6 = r47 | 6
            r7 = r6
            r6 = r31
            goto L40
        L33:
            r6 = r31
            boolean r7 = r0.O(r6)
            if (r7 == 0) goto L3d
            r7 = 4
            goto L3e
        L3d:
            r7 = 2
        L3e:
            r7 = r47 | r7
        L40:
            boolean r9 = r0.O(r1)
            if (r9 == 0) goto L49
            r9 = 32
            goto L4b
        L49:
            r9 = 16
        L4b:
            r7 = r7 | r9
            r7 = r7 | 1408(0x580, float:1.973E-42)
            boolean r9 = r0.C(r8)
            r16 = 16384(0x4000, float:2.2959E-41)
            if (r9 == 0) goto L59
            r9 = r16
            goto L5b
        L59:
            r9 = 8192(0x2000, float:1.148E-41)
        L5b:
            r7 = r7 | r9
            r9 = 196608(0x30000, float:2.75506E-40)
            r17 = r47 & r9
            r18 = 65536(0x10000, float:9.1835E-41)
            r19 = 131072(0x20000, float:1.83671E-40)
            if (r17 != 0) goto L73
            boolean r17 = r0.O(r5)
            if (r17 == 0) goto L6f
            r17 = r19
            goto L71
        L6f:
            r17 = r18
        L71:
            r7 = r7 | r17
        L73:
            r17 = r15 & 64
            if (r17 == 0) goto L7e
            r20 = 1572864(0x180000, float:2.204052E-39)
            r7 = r7 | r20
            r3 = r36
            goto L8d
        L7e:
            r3 = r36
            boolean r20 = r0.e(r3)
            if (r20 == 0) goto L89
            r20 = 1048576(0x100000, float:1.469368E-39)
            goto L8b
        L89:
            r20 = 524288(0x80000, float:7.34684E-40)
        L8b:
            r7 = r7 | r20
        L8d:
            r20 = r9
            r9 = r15 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L9a
            r21 = 12582912(0xc00000, float:1.7632415E-38)
            r7 = r7 | r21
            r10 = r37
            goto La9
        L9a:
            r10 = r37
            boolean r22 = r0.c(r10)
            if (r22 == 0) goto La5
            r22 = 8388608(0x800000, float:1.1754944E-38)
            goto La7
        La5:
            r22 = 4194304(0x400000, float:5.877472E-39)
        La7:
            r7 = r7 | r22
        La9:
            r22 = 100663296(0x6000000, float:2.4074124E-35)
            r22 = r47 & r22
            if (r22 != 0) goto Lc5
            r11 = r15 & 256(0x100, float:3.59E-43)
            if (r11 != 0) goto Lbe
            r11 = r38
            boolean r23 = r0.c(r11)
            if (r23 == 0) goto Lc0
            r23 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lc2
        Lbe:
            r11 = r38
        Lc0:
            r23 = 33554432(0x2000000, float:9.403955E-38)
        Lc2:
            r7 = r7 | r23
            goto Lc7
        Lc5:
            r11 = r38
        Lc7:
            r12 = r15 & 512(0x200, float:7.17E-43)
            if (r12 == 0) goto Ld2
            r24 = 805306368(0x30000000, float:4.656613E-10)
            r7 = r7 | r24
            r4 = r39
            goto Le1
        Ld2:
            r4 = r39
            boolean r25 = r0.c(r4)
            if (r25 == 0) goto Ldd
            r25 = 536870912(0x20000000, float:1.0842022E-19)
            goto Ldf
        Ldd:
            r25 = 268435456(0x10000000, float:2.524355E-29)
        Ldf:
            r7 = r7 | r25
        Le1:
            r1 = r15 & 1024(0x400, float:1.435E-42)
            r25 = r1
            if (r25 == 0) goto Lec
            r1 = r40
            r27 = 6
            goto L102
        Lec:
            r26 = r48 & 6
            r1 = r40
            if (r26 != 0) goto L100
            boolean r27 = r0.O(r1)
            if (r27 == 0) goto Lfb
            r27 = 4
            goto Lfd
        Lfb:
            r27 = 2
        Lfd:
            r27 = r48 | r27
            goto L102
        L100:
            r27 = r48
        L102:
            r1 = r15 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L10d
            r21 = r27 | 48
            r46 = r1
        L10a:
            r1 = r21
            goto L11f
        L10d:
            r46 = r1
            r1 = r41
            boolean r28 = r0.O(r1)
            if (r28 == 0) goto L11a
            r21 = 32
            goto L11c
        L11a:
            r21 = 16
        L11c:
            r21 = r27 | r21
            goto L10a
        L11f:
            r21 = r2
            r2 = r15 & 4096(0x1000, float:5.74E-42)
            if (r2 == 0) goto L12c
            r1 = r1 | 384(0x180, float:5.38E-43)
            r22 = r1
            r1 = r42
            goto L13d
        L12c:
            r22 = r1
            r1 = r42
            boolean r27 = r0.C(r1)
            if (r27 == 0) goto L139
            r27 = 256(0x100, float:3.59E-43)
            goto L13b
        L139:
            r27 = 128(0x80, float:1.8E-43)
        L13b:
            r22 = r22 | r27
        L13d:
            boolean r27 = r0.C(r13)
            if (r27 == 0) goto L146
            r27 = 2048(0x800, float:2.87E-42)
            goto L148
        L146:
            r27 = 1024(0x400, float:1.435E-42)
        L148:
            r22 = r22 | r27
            boolean r27 = r0.C(r14)
            if (r27 == 0) goto L151
            goto L153
        L151:
            r16 = 8192(0x2000, float:1.148E-41)
        L153:
            r16 = r22 | r16
            r22 = 32768(0x8000, float:4.5918E-41)
            r22 = r15 & r22
            if (r22 == 0) goto L161
            r16 = r16 | r20
            r1 = r45
            goto L16d
        L161:
            r1 = r45
            boolean r20 = r0.c(r1)
            if (r20 == 0) goto L16b
            r18 = r19
        L16b:
            r16 = r16 | r18
        L16d:
            r18 = 306783379(0x12492493, float:6.34695E-28)
            r1 = r7 & r18
            r18 = r2
            r2 = 306783378(0x12492492, float:6.3469493E-28)
            if (r1 != r2) goto L19f
            r1 = 74899(0x12493, float:1.04956E-40)
            r1 = r16 & r1
            r2 = 74898(0x12492, float:1.04954E-40)
            if (r1 != r2) goto L19f
            boolean r1 = r0.j()
            if (r1 != 0) goto L18a
            goto L19f
        L18a:
            r0.I()
            r12 = r42
            r15 = r45
            r13 = r0
            r9 = r4
            r1 = r6
            r7 = r10
            r8 = r11
            r10 = r40
            r11 = r41
            r6 = r3
            r3 = r33
            goto L40a
        L19f:
            r0.z0()
            r1 = r47 & 1
            O0.i$a r2 = O0.i.a.f14365a
            r16 = -234888193(0xfffffffff1ffe3ff, float:-2.5342179E30)
            if (r1 == 0) goto L1d1
            boolean r1 = r0.g0()
            if (r1 == 0) goto L1b2
            goto L1d1
        L1b2:
            r0.I()
            r1 = r7 & (-7169(0xffffffffffffe3ff, float:NaN))
            r9 = r15 & 256(0x100, float:3.59E-43)
            if (r9 == 0) goto L1bd
            r1 = r7 & r16
        L1bd:
            r12 = r41
            r18 = r42
            r21 = r45
            r7 = r1
            r9 = r3
            r17 = r4
            r8 = r6
            r16 = r10
            r1 = 0
            r3 = r33
            r10 = r40
            goto L223
        L1d1:
            if (r21 == 0) goto L1d4
            r6 = r2
        L1d4:
            Sb.U3 r1 = Sb.V3.a(r0)
            r8 = r7 & (-7169(0xffffffffffffe3ff, float:NaN))
            if (r17 == 0) goto L1dd
            r3 = 1
        L1dd:
            if (r9 == 0) goto L1e0
            r10 = 0
        L1e0:
            r9 = r15 & 256(0x100, float:3.59E-43)
            if (r9 == 0) goto L1e8
            r7 = r7 & r16
            r11 = r10
            goto L1e9
        L1e8:
            r7 = r8
        L1e9:
            if (r12 == 0) goto L1ec
            r4 = 0
        L1ec:
            if (r25 == 0) goto L1f0
            r8 = 0
            goto L1f2
        L1f0:
            r8 = r40
        L1f2:
            if (r46 == 0) goto L1fe
            Rb.A r9 = new Rb.A
            r12 = 3
            r31 = r1
            r1 = 0
            r9.<init>(r1, r12)
            goto L203
        L1fe:
            r31 = r1
            r1 = 0
            r9 = r41
        L203:
            if (r18 == 0) goto L207
            r12 = r1
            goto L209
        L207:
            r12 = r42
        L209:
            if (r22 == 0) goto L21a
            r17 = r4
            r16 = r10
            r18 = r12
            r21 = 0
        L213:
            r10 = r8
            r12 = r9
            r9 = r3
            r8 = r6
            r3 = r31
            goto L223
        L21a:
            r21 = r45
            r17 = r4
            r16 = r10
            r18 = r12
            goto L213
        L223:
            r0.Z()
            int r4 = r34.size()
            float r4 = (float) r4
            float r6 = (float) r9
            float r4 = r4 / r6
            r46 = r2
            double r1 = (double) r4
            double r1 = java.lang.Math.ceil(r1)
            float r1 = (float) r1
            int r1 = (int) r1
            r2 = -1969982910(0xffffffff8a947242, float:-1.429486E-32)
            r0.P(r2)
            boolean r2 = r0.e(r1)
            java.lang.Object r4 = r0.A()
            if (r2 != 0) goto L24a
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r4 != r2) goto L252
        L24a:
            Sb.D4 r4 = new Sb.D4
            r4.<init>(r1)
            r0.t(r4)
        L252:
            oi.a r4 = (p308oi.a) r4
            r1 = 0
            r0.Y(r1)
            r2 = 6
            X.d r4 = X.X.b(r4, r1, r0, r2)
            W8.e r1 = W8.e.f24820a
            W8.d r2 = W8.d.Swiping
            int r22 = r7 >> 15
            r6 = r22 & 14
            r22 = r0
            r0 = r6 | 3120(0xc30, float:4.372E-42)
            r23 = r0
            int r0 = r7 >> 18
            r0 = r0 & 896(0x380, float:1.256E-42)
            r0 = r23 | r0
            r1.getClass()
            r1 = 0
            r40 = r0
            r41 = r1
            r37 = r2
            r36 = r5
            r38 = r11
            r39 = r22
            float r0 = W8.e.b(r36, r37, r38, r39, r40, r41)
            r11 = r36
            r22 = r38
            r5 = r39
            Sb.H4 r1 = new Sb.H4
            r1.<init>(r0)
            r0 = -1969964351(0xffffffff8a94bac1, float:-1.432213E-32)
            r5.P(r0)
            int[] r0 = Sb.I4.a.f19577a
            int r2 = r11.ordinal()
            r0 = r0[r2]
            r2 = 1
            if (r0 == r2) goto L2aa
            r2 = 2
            if (r0 == r2) goto L2aa
            int r0 = r34.size()
        L2a8:
            r2 = 0
            goto L2b1
        L2aa:
            r0 = r6 | 48
            int r0 = W8.e.c(r11, r5, r0)
            goto L2a8
        L2b1:
            r5.Y(r2)
            if (r0 < 0) goto L2b7
            goto L2cd
        L2b7:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r6 = "pages should be greater than or equal to 0. You have used "
            r2.<init>(r6)
            r2.append(r0)
            r6 = 46
            r2.append(r6)
            java.lang.String r2 = r2.toString()
            R.d.a(r2)
        L2cd:
            X.O r2 = new X.O
            r2.<init>(r0)
            r0 = 28
            r6 = 0
            O.v1 r23 = Eg.b.c(r4, r2, r5, r6, r0)
            int r0 = r34.size()
            r2 = 6
            if (r0 < r2) goto L2e2
            r0 = 1
            goto L2e3
        L2e2:
            r0 = r6
        L2e3:
            S.e$l r2 = S.C2057e.f18733c
            r33 = r0
            O0.e$a r0 = O0.c.a.f14350m
            S.z r0 = S.C2099x.a(r2, r0, r5, r6)
            r36 = r1
            long r1 = r5.f86140T
            int r1 = java.lang.Long.hashCode(r1)
            z0.J0 r2 = r5.T()
            O0.i r6 = O0.h.c(r8, r5)
            o1.g$a r25 = p291o1.InterfaceC5563g.f66765I
            r25.getClass()
            r37 = r1
            o1.E$a r1 = p291o1.InterfaceC5563g.a.f66767b
            r5.G()
            r38 = r3
            boolean r3 = r5.f86139S
            if (r3 == 0) goto L313
            r5.H(r1)
            goto L316
        L313:
            r5.r()
        L316:
            o1.g$a$c r1 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r0, r1, r5)
            o1.g$a$e r0 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r2, r0, r5)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r37)
            o1.g$a$b r1 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r5, r0, r1)
            o1.g$a$a r0 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r5, r0)
            o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r6, r0, r5)
            r0 = -1818976110(0xffffffff9394a092, float:-3.7518787E-27)
            r5.P(r0)
            if (r32 == 0) goto L370
            z0.E1 r0 = Rb.n.f17008c
            java.lang.Object r0 = r5.y(r0)
            bc.l r0 = (p036bc.l) r0
            float r0 = r0.f35817b
            r1 = 0
            r3 = r46
            r2 = 2
            O0.i r0 = S.O0.h(r3, r0, r1, r2)
            if (r18 == 0) goto L353
            if (r33 == 0) goto L353
            r3 = 1
            goto L354
        L353:
            r3 = 0
        L354:
            if (r33 == 0) goto L359
            r1 = r18
            goto L35a
        L359:
            r1 = 0
        L35a:
            r6 = r7 & 8176(0x1ff0, float:1.1457E-41)
            r7 = 0
            r25 = r36
            r2 = r38
            r24 = r4
            r20 = 1
            r4 = r1
            r1 = r32
            Sb.Z3.a(r0, r1, r2, r3, r4, r5, r6, r7)
            r26 = r2
        L36d:
            r0 = r5
            r1 = 0
            goto L379
        L370:
            r25 = r36
            r26 = r38
            r24 = r4
            r20 = 1
            goto L36d
        L379:
            r0.Y(r1)
            r2 = -1818958712(0xffffffff9394e488, float:-3.75858E-27)
            r0.P(r2)
            if (r16 == 0) goto L386
            float r2 = (float) r1
            goto L390
        L386:
            z0.E1 r2 = Rb.n.f17008c
            java.lang.Object r2 = r0.y(r2)
            bc.l r2 = (p036bc.l) r2
            float r2 = r2.f35820e
        L390:
            r0.Y(r1)
            r3 = -1818952541(0xffffffff9394fca3, float:-3.760957E-27)
            r0.P(r3)
            if (r22 == 0) goto L39e
            float r3 = (float) r1
        L39c:
            r4 = r3
            goto L3a9
        L39e:
            z0.E1 r3 = Rb.n.f17008c
            java.lang.Object r3 = r0.y(r3)
            bc.l r3 = (p036bc.l) r3
            float r3 = r3.f35820e
            goto L39c
        L3a9:
            r0.Y(r1)
            r3 = -1818946657(0xffffffff9395139f, float:-3.7632236E-27)
            r0.P(r3)
            if (r17 == 0) goto L3b6
            float r3 = (float) r1
            goto L3c0
        L3b6:
            z0.E1 r3 = Rb.n.f17008c
            java.lang.Object r3 = r0.y(r3)
            bc.l r3 = (p036bc.l) r3
            float r3 = r3.f35817b
        L3c0:
            r0.Y(r1)
            z0.E1 r1 = Rb.n.f17019o
            z0.P0 r1 = r1.b(r12)
            r5 = r0
            Sb.G4 r0 = new Sb.G4
            r6 = r34
            r29 = r1
            r1 = r3
            r19 = r8
            r7 = r9
            r8 = r10
            r9 = r13
            r10 = r14
            r14 = r20
            r11 = r21
            r3 = r25
            r13 = r5
            r20 = r12
            r5 = r23
            r12 = r2
            r2 = r24
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r1 = -611963540(0xffffffffdb862d6c, float:-7.553518E16)
            H0.h r0 = H0.i.c(r1, r14, r0, r13)
            r1 = 56
            r2 = r29
            p506z0.F.a(r2, r0, r13, r1)
            r13.Y(r14)
            r6 = r7
            r10 = r8
            r15 = r11
            r7 = r16
            r9 = r17
            r12 = r18
            r1 = r19
            r11 = r20
            r8 = r22
            r3 = r26
        L40a:
            z0.S0 r0 = r13.a0()
            if (r0 == 0) goto L42c
            r2 = r0
            Sb.E4 r0 = new Sb.E4
            r4 = r34
            r5 = r35
            r13 = r43
            r14 = r44
            r16 = r47
            r17 = r48
            r18 = r49
            r30 = r2
            r2 = r32
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r2 = r30
            r2.f85921d = r0
        L42c:
            return
    }
}
