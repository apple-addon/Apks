package com.apple.android.music.profiles;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class S {
    public static final void a(O0.i r16, U.L r17, com.apple.android.music.profiles.W.d r18, com.apple.android.music.profiles.D r19, Zb.g r20, p506z0.InterfaceC6988n r21, int r22) {
            r1 = r17
            r3 = r18
            r5 = r20
            r12 = r22
            r0 = -1640589969(0xffffffff9e36956f, float:-9.665902E-21)
            r2 = r21
            z0.q r9 = r2.i(r0)
            r0 = r12 & 6
            if (r0 != 0) goto L22
            r0 = r16
            boolean r2 = r9.O(r0)
            if (r2 == 0) goto L1f
            r2 = 4
            goto L20
        L1f:
            r2 = 2
        L20:
            r2 = r2 | r12
            goto L25
        L22:
            r0 = r16
            r2 = r12
        L25:
            r4 = r12 & 48
            if (r4 != 0) goto L35
            boolean r4 = r9.O(r1)
            if (r4 == 0) goto L32
            r4 = 32
            goto L34
        L32:
            r4 = 16
        L34:
            r2 = r2 | r4
        L35:
            r4 = r12 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L45
            boolean r4 = r9.C(r3)
            if (r4 == 0) goto L42
            r4 = 256(0x100, float:3.59E-43)
            goto L44
        L42:
            r4 = 128(0x80, float:1.8E-43)
        L44:
            r2 = r2 | r4
        L45:
            r4 = r12 & 3072(0xc00, float:4.305E-42)
            r6 = 2048(0x800, float:2.87E-42)
            if (r4 != 0) goto L59
            r4 = r19
            boolean r7 = r9.O(r4)
            if (r7 == 0) goto L55
            r7 = r6
            goto L57
        L55:
            r7 = 1024(0x400, float:1.435E-42)
        L57:
            r2 = r2 | r7
            goto L5b
        L59:
            r4 = r19
        L5b:
            r7 = r12 & 24576(0x6000, float:3.4438E-41)
            r10 = 32768(0x8000, float:4.5918E-41)
            if (r7 != 0) goto L77
            r7 = r12 & r10
            if (r7 != 0) goto L6b
            boolean r7 = r9.O(r5)
            goto L6f
        L6b:
            boolean r7 = r9.C(r5)
        L6f:
            if (r7 == 0) goto L74
            r7 = 16384(0x4000, float:2.2959E-41)
            goto L76
        L74:
            r7 = 8192(0x2000, float:1.148E-41)
        L76:
            r2 = r2 | r7
        L77:
            r11 = r2
            r2 = r11 & 9363(0x2493, float:1.312E-41)
            r7 = 9362(0x2492, float:1.3119E-41)
            if (r2 != r7) goto L8a
            boolean r2 = r9.j()
            if (r2 != 0) goto L85
            goto L8a
        L85:
            r9.I()
            goto L165
        L8a:
            r2 = 1443904115(0x56103a73, float:3.964518E13)
            r9.P(r2)
            com.apple.android.music.profiles.d0 r2 = r3.f47682c
            boolean r2 = r2.f47717f
            r7 = 432(0x1b0, float:6.05E-43)
            if (r2 == 0) goto La2
            Ba.j0 r2 = Ba.j0.f1143a
            int r13 = r11 >> 3
            r13 = r13 & 14
            r13 = r13 | r7
            r2.g(r1, r9, r13)
        La2:
            r13 = 0
            r9.Y(r13)
            z0.E1 r2 = Rb.n.f17013h
            java.lang.Object r2 = r9.y(r2)
            Zb.g r2 = (Zb.g) r2
            com.apple.android.music.profiles.d0 r14 = r3.f47682c
            java.lang.String r15 = r14.f47714c
            r21 = r10
            r10 = 1443917478(0x56106ea6, float:3.9701226E13)
            r9.P(r10)
            if (r15 != 0) goto Lbe
            r10 = 0
            goto Ld5
        Lbe:
            r10 = -1533616101(0xffffffffa496e01b, float:-6.543178E-17)
            r9.P(r10)
            z0.E1 r10 = Rb.n.f17010e
            java.lang.Object r10 = r9.y(r10)
            bc.g r10 = (p036bc.g) r10
            g8.a r10 = r10.f35713q
            z1.c r10 = p140g8.c.b(r15, r10, r9)
            r9.Y(r13)
        Ld5:
            r9.Y(r13)
            r15 = 1
            boolean r14 = r14.f47717f
            if (r14 == 0) goto Lf5
            r7 = 1811941127(0x6c000707, float:6.1910276E26)
            r9.P(r7)
            Sb.v r7 = Sb.C2298v.f20504a
            float r14 = com.apple.android.music.profiles.T.f47673a
            r7.getClass()
            r7 = 54
            S.T0 r7 = Sb.C2298v.d(r14, r9, r7, r13)
            r9.Y(r13)
        Lf3:
            r8 = r7
            goto L10a
        Lf5:
            r14 = 1812068785(0x6c01f9b1, float:6.2852226E26)
            r9.P(r14)
            Sb.v r14 = Sb.C2298v.f20504a
            float r8 = com.apple.android.music.profiles.T.f47673a
            r14.getClass()
            S.T0 r7 = Sb.C2298v.e(r13, r8, r9, r7, r15)
            r9.Y(r13)
            goto Lf3
        L10a:
            r7 = 1443933091(0x5610aba3, float:3.9766712E13)
            r9.P(r7)
            boolean r7 = r9.C(r3)
            boolean r14 = r9.O(r10)
            r7 = r7 | r14
            r14 = r11 & 7168(0x1c00, float:1.0045E-41)
            if (r14 != r6) goto L11f
            r6 = r15
            goto L120
        L11f:
            r6 = r13
        L120:
            r6 = r6 | r7
            r7 = 57344(0xe000, float:8.0356E-41)
            r7 = r7 & r11
            r14 = 16384(0x4000, float:2.2959E-41)
            if (r7 == r14) goto L135
            r7 = r11 & r21
            if (r7 == 0) goto L134
            boolean r7 = r9.C(r5)
            if (r7 == 0) goto L134
            goto L135
        L134:
            r15 = r13
        L135:
            r6 = r6 | r15
            boolean r7 = r9.C(r2)
            r6 = r6 | r7
            java.lang.Object r7 = r9.A()
            if (r6 != 0) goto L145
            z0.n$a$a r6 = p506z0.InterfaceC6988n.a.f86081a
            if (r7 != r6) goto L152
        L145:
            r7 = r2
            com.apple.android.music.profiles.H r2 = new com.apple.android.music.profiles.H
            r6 = r5
            r5 = r4
            r4 = r10
            r2.<init>(r3, r4, r5, r6, r7)
            r9.t(r2)
            r7 = r2
        L152:
            oi.l r7 = (p308oi.l) r7
            r9.Y(r13)
            r10 = r11 & 126(0x7e, float:1.77E-43)
            r6 = 0
            r2 = r8
            r8 = r7
            r7 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r11 = 504(0x1f8, float:7.06E-43)
            U.C2403c.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
        L165:
            z0.S0 r7 = r9.a0()
            if (r7 == 0) goto L17d
            com.apple.android.music.profiles.I r0 = new com.apple.android.music.profiles.I
            r1 = r16
            r2 = r17
            r3 = r18
            r4 = r19
            r5 = r20
            r6 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        L17d:
            return
    }

    public static final void b(com.apple.android.music.profiles.W r16, java.lang.String r17, com.apple.android.music.profiles.D r18, Zb.g r19, U.L r20, p308oi.l r21, p308oi.a r22, p506z0.InterfaceC6988n r23, int r24) {
            r1 = r16
            r2 = r17
            r3 = r18
            r4 = r19
            java.lang.String r0 = "uiState"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "mixedContentLockupFactory"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = -1946599354(0xffffffff8bf94046, float:-9.600802E-32)
            r5 = r23
            z0.q r7 = r5.i(r0)
            boolean r0 = r7.O(r1)
            r5 = 4
            if (r0 == 0) goto L24
            r0 = r5
            goto L25
        L24:
            r0 = 2
        L25:
            r0 = r24 | r0
            boolean r6 = r7.O(r2)
            r8 = 32
            if (r6 == 0) goto L31
            r6 = r8
            goto L33
        L31:
            r6 = 16
        L33:
            r0 = r0 | r6
            boolean r6 = r7.O(r3)
            if (r6 == 0) goto L3d
            r6 = 256(0x100, float:3.59E-43)
            goto L3f
        L3d:
            r6 = 128(0x80, float:1.8E-43)
        L3f:
            r0 = r0 | r6
            boolean r6 = r7.O(r4)
            if (r6 == 0) goto L49
            r6 = 2048(0x800, float:2.87E-42)
            goto L4b
        L49:
            r6 = 1024(0x400, float:1.435E-42)
        L4b:
            r0 = r0 | r6
            r6 = r20
            boolean r9 = r7.O(r6)
            if (r9 == 0) goto L57
            r9 = 16384(0x4000, float:2.2959E-41)
            goto L59
        L57:
            r9 = 8192(0x2000, float:1.148E-41)
        L59:
            r0 = r0 | r9
            r9 = 196608(0x30000, float:2.75506E-40)
            r0 = r0 | r9
            r9 = r22
            boolean r10 = r7.C(r9)
            if (r10 == 0) goto L68
            r10 = 1048576(0x100000, float:1.469368E-39)
            goto L6a
        L68:
            r10 = 524288(0x80000, float:7.34684E-40)
        L6a:
            r0 = r0 | r10
            r10 = 599187(0x92493, float:8.3964E-40)
            r10 = r10 & r0
            r11 = 599186(0x92492, float:8.39638E-40)
            if (r10 != r11) goto L82
            boolean r10 = r7.j()
            if (r10 != 0) goto L7b
            goto L82
        L7b:
            r7.I()
            r6 = r21
            goto L16a
        L82:
            r7.z0()
            r10 = r24 & 1
            z0.n$a$a r11 = p506z0.InterfaceC6988n.a.f86081a
            r12 = 0
            if (r10 == 0) goto L99
            boolean r10 = r7.g0()
            if (r10 == 0) goto L93
            goto L99
        L93:
            r7.I()
            r10 = r21
            goto Lb3
        L99:
            r10 = 1041068970(0x3e0d73aa, float:0.13813654)
            r7.P(r10)
            java.lang.Object r10 = r7.A()
            if (r10 != r11) goto Lae
            O4.a r10 = new O4.a
            r13 = 3
            r10.<init>(r13)
            r7.t(r10)
        Lae:
            oi.l r10 = (p308oi.l) r10
            r7.Y(r12)
        Lb3:
            r7.Z()
            boolean r13 = r1 instanceof com.apple.android.music.profiles.W.b
            r14 = 1
            r15 = 0
            if (r13 == 0) goto Lca
            r0 = -2086487766(0xffffffff83a2b92a, float:-9.564016E-37)
            r7.P(r0)
            Sb.E1.a(r15, r7, r12, r14)
            r7.Y(r12)
            goto L169
        Lca:
            boolean r13 = r1 instanceof com.apple.android.music.profiles.W.d
            oi.a<kotlin.Unit> r14 = r3.f47591e
            if (r13 == 0) goto L13e
            r13 = -2086373066(0xffffffff83a47936, float:-9.666882E-37)
            r7.P(r13)
            r3 = r1
            com.apple.android.music.profiles.W$d r3 = (com.apple.android.music.profiles.W.d) r3
            java.lang.String r13 = r3.f47680a
            boolean r13 = kotlin.jvm.internal.l.c(r13, r2)
            if (r13 == 0) goto Lfa
            r5 = -2086284065(0xffffffff83a5d4df, float:-9.746701E-37)
            r7.P(r5)
            java.lang.String r5 = r3.f47681b
            r10.invoke(r5)
            int r0 = r0 >> 3
            r8 = r0 & 8176(0x1ff0, float:1.1457E-41)
            r5 = r4
            r4 = r18
            c(r3, r4, r5, r6, r7, r8)
            r7.Y(r12)
            goto L13a
        Lfa:
            r3 = -2085965912(0xffffffff83aaafa8, float:-1.0032031E-36)
            r7.P(r3)
            r3 = 1041090071(0x3e0dc617, float:0.13845097)
            r7.P(r3)
            r3 = r0 & 14
            if (r3 != r5) goto L10c
            r3 = 1
            goto L10d
        L10c:
            r3 = r12
        L10d:
            r0 = r0 & 112(0x70, float:1.57E-43)
            if (r0 != r8) goto L113
            r0 = 1
            goto L114
        L113:
            r0 = r12
        L114:
            r0 = r0 | r3
            java.lang.Object r3 = r7.A()
            if (r0 != 0) goto L11d
            if (r3 != r11) goto L126
        L11d:
            com.apple.android.music.profiles.E r3 = new com.apple.android.music.profiles.E
            r0 = 0
            r3.<init>(r1, r0, r2)
            r7.t(r3)
        L126:
            oi.a r3 = (p308oi.a) r3
            r7.Y(r12)
            java.lang.String r0 = "message"
            kotlin.jvm.internal.l.g(r3, r0)
            r9.invoke()
            r0 = 6
            Sb.C2189f1.d(r15, r14, r7, r0, r12)
            r7.Y(r12)
        L13a:
            r7.Y(r12)
            goto L169
        L13e:
            boolean r0 = r1 instanceof com.apple.android.music.profiles.W.c
            if (r0 == 0) goto L154
            r0 = -2085606529(0xffffffff83b02b7f, float:-1.03543365E-36)
            r7.P(r0)
            r0 = r1
            com.apple.android.music.profiles.W$c r0 = (com.apple.android.music.profiles.W.c) r0
            java.util.List<com.apple.android.music.mediaapi.models.Error> r0 = r0.f47679a
            Sb.C2189f1.d(r0, r14, r7, r12, r12)
            r7.Y(r12)
            goto L169
        L154:
            boolean r0 = r1 instanceof com.apple.android.music.profiles.W.a
            if (r0 == 0) goto L181
            r0 = -2085402177(0xffffffff83b349bf, float:-1.0537606E-36)
            r7.P(r0)
            r0 = r1
            com.apple.android.music.profiles.W$a r0 = (com.apple.android.music.profiles.W.a) r0
            java.util.List<com.apple.android.music.mediaapi.models.Error> r0 = r0.f47677a
            Sb.C2189f1.d(r0, r14, r7, r12, r12)
            r7.Y(r12)
        L169:
            r6 = r10
        L16a:
            z0.S0 r10 = r7.a0()
            if (r10 == 0) goto L180
            com.apple.android.music.profiles.F r0 = new com.apple.android.music.profiles.F
            r3 = r18
            r4 = r19
            r5 = r20
            r8 = r24
            r7 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r10.f85921d = r0
        L180:
            return
        L181:
            r0 = 1041071913(0x3e0d7f29, float:0.13818039)
            ai.n r0 = J3.A.a(r0, r7, r12)
            throw r0
    }

    public static final void c(com.apple.android.music.profiles.W.d r9, com.apple.android.music.profiles.D r10, Zb.g r11, U.L r12, p506z0.InterfaceC6988n r13, int r14) {
            r0 = -223863085(0xfffffffff2a81ed3, float:-6.6599355E30)
            z0.q r6 = r13.i(r0)
            r13 = r14 & 6
            if (r13 != 0) goto L16
            boolean r13 = r6.C(r9)
            if (r13 == 0) goto L13
            r13 = 4
            goto L14
        L13:
            r13 = 2
        L14:
            r13 = r13 | r14
            goto L17
        L16:
            r13 = r14
        L17:
            r0 = r14 & 48
            if (r0 != 0) goto L27
            boolean r0 = r6.O(r10)
            if (r0 == 0) goto L24
            r0 = 32
            goto L26
        L24:
            r0 = 16
        L26:
            r13 = r13 | r0
        L27:
            r0 = r14 & 384(0x180, float:5.38E-43)
            if (r0 != 0) goto L40
            r0 = r14 & 512(0x200, float:7.17E-43)
            if (r0 != 0) goto L34
            boolean r0 = r6.O(r11)
            goto L38
        L34:
            boolean r0 = r6.C(r11)
        L38:
            if (r0 == 0) goto L3d
            r0 = 256(0x100, float:3.59E-43)
            goto L3f
        L3d:
            r0 = 128(0x80, float:1.8E-43)
        L3f:
            r13 = r13 | r0
        L40:
            r0 = r14 & 3072(0xc00, float:4.305E-42)
            if (r0 != 0) goto L50
            boolean r0 = r6.O(r12)
            if (r0 == 0) goto L4d
            r0 = 2048(0x800, float:2.87E-42)
            goto L4f
        L4d:
            r0 = 1024(0x400, float:1.435E-42)
        L4f:
            r13 = r13 | r0
        L50:
            r0 = r13 & 1171(0x493, float:1.641E-42)
            r1 = 1170(0x492, float:1.64E-42)
            if (r0 != r1) goto L66
            boolean r0 = r6.j()
            if (r0 != 0) goto L5d
            goto L66
        L5d:
            r6.I()
            r13 = r12
            r12 = r11
            r11 = r10
            r10 = r9
            goto L10a
        L66:
            r6.z0()
            r0 = r14 & 1
            if (r0 == 0) goto L77
            boolean r0 = r6.g0()
            if (r0 == 0) goto L74
            goto L77
        L74:
            r6.I()
        L77:
            r6.Z()
            O0.i$a r0 = O0.i.a.f14365a
            r1 = 1065353216(0x3f800000, float:1.0)
            O0.i r1 = S.C2062f1.d(r0, r1)
            O0.e r2 = O0.c.a.f14339a
            r3 = 0
            m1.a0 r2 = S.C2076l.d(r2, r3)
            long r3 = r6.f86140T
            int r3 = java.lang.Long.hashCode(r3)
            z0.J0 r4 = r6.T()
            O0.i r1 = O0.h.c(r1, r6)
            o1.g$a r5 = p291o1.InterfaceC5563g.f66765I
            r5.getClass()
            o1.E$a r5 = p291o1.InterfaceC5563g.a.f66767b
            r6.G()
            boolean r7 = r6.f86139S
            if (r7 == 0) goto La9
            r6.H(r5)
            goto Lac
        La9:
            r6.r()
        Lac:
            o1.g$a$c r5 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r2, r5, r6)
            o1.g$a$e r2 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r4, r2, r6)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            o1.g$a$b r3 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r6, r2, r3)
            o1.g$a$a r2 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r6, r2)
            o1.g$a$d r2 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r1, r2, r6)
            mh.w r8 = Gj.f.m(r6)
            r1 = 0
            r2 = 6
            O0.i r1 = Gj.f.k(r0, r8, r1, r2)
            int r0 = r13 >> 6
            r0 = r0 & 112(0x70, float:1.57E-43)
            int r13 = r13 << r2
            r2 = r13 & 896(0x380, float:1.256E-42)
            r0 = r0 | r2
            r2 = r13 & 7168(0x1c00, float:1.0045E-41)
            r0 = r0 | r2
            r2 = 57344(0xe000, float:8.0356E-41)
            r13 = r13 & r2
            r7 = r0 | r13
            r3 = r9
            r4 = r10
            r5 = r11
            r2 = r12
            a(r1, r2, r3, r4, r5, r6, r7)
            r13 = r2
            r10 = r3
            r11 = r4
            r12 = r5
            z0.E1 r9 = Rb.n.f17007b
            z0.P0 r9 = r9.b(r8)
            com.apple.android.music.profiles.Q r0 = new com.apple.android.music.profiles.Q
            r0.<init>(r11)
            r1 = -2054523571(0xffffffff858a754d, float:-1.3020547E-35)
            r2 = 1
            H0.h r0 = H0.i.c(r1, r2, r0, r6)
            r1 = 56
            p506z0.F.a(r9, r0, r6, r1)
            r6.Y(r2)
        L10a:
            z0.S0 r0 = r6.a0()
            if (r0 == 0) goto L117
            com.apple.android.music.profiles.G r9 = new com.apple.android.music.profiles.G
            r9.<init>(r10, r11, r12, r13, r14)
            r0.f85921d = r9
        L117:
            return
    }
}
