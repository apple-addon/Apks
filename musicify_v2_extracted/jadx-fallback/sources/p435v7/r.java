package p435v7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class r {
    public static final void a(p435v7.F r26, com.apple.android.music.collection.mediaapi.viewmodel.C3348b r27, B7.c r28, p268mh.C5525w r29, p506z0.InterfaceC6988n r30, int r31) {
            r1 = r26
            r2 = r27
            java.lang.String r0 = "buttonState"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "callbacks"
            r3 = r28
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 1373826776(0x51e2eed8, float:1.2183372E11)
            r4 = r30
            z0.q r11 = r4.i(r0)
            boolean r0 = r11.O(r1)
            if (r0 == 0) goto L21
            r0 = 4
            goto L22
        L21:
            r0 = 2
        L22:
            r0 = r31 | r0
            boolean r4 = r11.O(r2)
            r5 = 16
            if (r4 == 0) goto L2f
            r4 = 32
            goto L30
        L2f:
            r4 = r5
        L30:
            r0 = r0 | r4
            r4 = r29
            boolean r6 = r11.O(r4)
            if (r6 == 0) goto L3c
            r6 = 2048(0x800, float:2.87E-42)
            goto L3e
        L3c:
            r6 = 1024(0x400, float:1.435E-42)
        L3e:
            r0 = r0 | r6
            r6 = r0 & 1171(0x493, float:1.641E-42)
            r7 = 1170(0x492, float:1.64E-42)
            if (r6 != r7) goto L51
            boolean r6 = r11.j()
            if (r6 != 0) goto L4c
            goto L51
        L4c:
            r11.I()
            goto Ldf
        L51:
            Rb.d r6 = Rb.C1874c.b(r11)
            r7 = 325598771(0x13683e33, float:2.9313183E-27)
            r11.P(r7)
            boolean r7 = r11.O(r6)
            java.lang.Object r8 = r11.A()
            m7.d r9 = r6.f16993c
            if (r7 != 0) goto L6b
            z0.n$a$a r7 = p506z0.InterfaceC6988n.a.f86081a
            if (r8 != r7) goto Lb0
        L6b:
            float r7 = p378s7.C6283b.f75346g
            r7 = 1017370378(0x3ca3d70a, float:0.02)
            r8 = 1025758986(0x3d23d70a, float:0.04)
            boolean r6 = r6.f16991a
            if (r6 == 0) goto L79
            r10 = r8
            goto L7a
        L79:
            r10 = r7
        L7a:
            if (r6 == 0) goto L7d
            goto L80
        L7d:
            r8 = 1028443341(0x3d4ccccd, float:0.05)
        L80:
            float r7 = r7 + r10
            float r7 = r7 + r8
            if (r6 == 0) goto L87
            long r12 = V0.C2558y.f23307e
            goto L89
        L87:
            long r12 = V0.C2558y.f23304b
        L89:
            long r15 = V0.C2558y.b(r12, r10)
            long r17 = V0.C2558y.b(r12, r8)
            long r19 = V0.C2558y.b(r12, r7)
            if (r6 == 0) goto L99
            r5 = 17
        L99:
            r21 = r5
            int r5 = r9.f65124a
            long r22 = F3.m.c(r5)
            int r5 = r9.f65125b
            long r24 = F3.m.c(r5)
            s7.b r14 = new s7.b
            r14.<init>(r15, r17, r19, r21, r22, r24)
            r11.t(r14)
            r8 = r14
        Lb0:
            s7.b r8 = (p378s7.C6283b) r8
            r5 = 0
            r11.Y(r5)
            O0.i$a r5 = O0.i.a.f14365a
            v7.t r6 = r1.l
            float r7 = r6.f77535a
            O0.i r5 = S.C2062f1.f(r5, r7)
            E1.M.c(r5, r11)
            int r5 = r9.f65124a
            long r9 = F3.m.c(r5)
            int r0 = r0 << 3
            r5 = 65408(0xff80, float:9.1656E-41)
            r12 = r0 & r5
            r2 = 0
            r3 = r8
            r7 = r9
            S.e$e r9 = r1.f77437d
            float r10 = r6.f77536b
            r5 = r28
            r6 = r4
            r4 = r27
            b(r2, r3, r4, r5, r6, r7, r9, r10, r11, r12)
        Ldf:
            z0.S0 r7 = r11.a0()
            if (r7 == 0) goto Lf5
            X6.f r0 = new X6.f
            r6 = 2
            r2 = r27
            r3 = r28
            r4 = r29
            r5 = r31
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        Lf5:
            return
    }

    public static final void b(O0.i.a r22, p378s7.C6283b r23, com.apple.android.music.collection.mediaapi.viewmodel.C3348b r24, B7.c r25, p268mh.C5525w r26, long r27, S.C2057e.InterfaceC0196e r29, float r30, p506z0.InterfaceC6988n r31, int r32) {
            r2 = r23
            r6 = r24
            r8 = r25
            r9 = r29
            r10 = r30
            r11 = r32
            java.lang.String r0 = "collectionActionButtonStyle"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "buttonState"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "callbacks"
            kotlin.jvm.internal.l.g(r8, r0)
            r0 = 1764320635(0x6929657b, float:1.2799231E25)
            r1 = r31
            z0.q r4 = r1.i(r0)
            r0 = r11 | 6
            r1 = r11 & 48
            if (r1 != 0) goto L36
            boolean r1 = r4.O(r2)
            if (r1 == 0) goto L33
            r1 = 32
            goto L35
        L33:
            r1 = 16
        L35:
            r0 = r0 | r1
        L36:
            r1 = r11 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L46
            boolean r1 = r4.O(r6)
            if (r1 == 0) goto L43
            r1 = 256(0x100, float:3.59E-43)
            goto L45
        L43:
            r1 = 128(0x80, float:1.8E-43)
        L45:
            r0 = r0 | r1
        L46:
            r1 = r11 & 3072(0xc00, float:4.305E-42)
            if (r1 != 0) goto L56
            boolean r1 = r4.O(r8)
            if (r1 == 0) goto L53
            r1 = 2048(0x800, float:2.87E-42)
            goto L55
        L53:
            r1 = 1024(0x400, float:1.435E-42)
        L55:
            r0 = r0 | r1
        L56:
            r1 = r11 & 24576(0x6000, float:3.4438E-41)
            r5 = r26
            if (r1 != 0) goto L68
            boolean r1 = r4.O(r5)
            if (r1 == 0) goto L65
            r1 = 16384(0x4000, float:2.2959E-41)
            goto L67
        L65:
            r1 = 8192(0x2000, float:1.148E-41)
        L67:
            r0 = r0 | r1
        L68:
            r1 = 196608(0x30000, float:2.75506E-40)
            r1 = r1 & r11
            r13 = r27
            if (r1 != 0) goto L7b
            boolean r1 = r4.f(r13)
            if (r1 == 0) goto L78
            r1 = 131072(0x20000, float:1.83671E-40)
            goto L7a
        L78:
            r1 = 65536(0x10000, float:9.1835E-41)
        L7a:
            r0 = r0 | r1
        L7b:
            r1 = 1572864(0x180000, float:2.204052E-39)
            r1 = r1 & r11
            if (r1 != 0) goto L8c
            boolean r1 = r4.O(r9)
            if (r1 == 0) goto L89
            r1 = 1048576(0x100000, float:1.469368E-39)
            goto L8b
        L89:
            r1 = 524288(0x80000, float:7.34684E-40)
        L8b:
            r0 = r0 | r1
        L8c:
            r1 = 12582912(0xc00000, float:1.7632415E-38)
            r1 = r1 & r11
            if (r1 != 0) goto L9d
            boolean r1 = r4.d(r10)
            if (r1 == 0) goto L9a
            r1 = 8388608(0x800000, float:1.1754944E-38)
            goto L9c
        L9a:
            r1 = 4194304(0x400000, float:5.877472E-39)
        L9c:
            r0 = r0 | r1
        L9d:
            r7 = r0
            r0 = 4793491(0x492493, float:6.717112E-39)
            r0 = r0 & r7
            r1 = 4793490(0x492492, float:6.71711E-39)
            if (r0 != r1) goto Lb5
            boolean r0 = r4.j()
            if (r0 != 0) goto Lae
            goto Lb5
        Lae:
            r4.I()
            r1 = r22
            goto L1d4
        Lb5:
            O0.i$a r12 = O0.i.a.f14365a
            r0 = 1065353216(0x3f800000, float:1.0)
            O0.i r0 = S.C2062f1.e(r12, r0)
            O0.e$b r1 = O0.c.a.f14349k
            S.e$k r3 = S.C2057e.f18731a
            r15 = 48
            S.a1 r1 = S.Y0.a(r3, r1, r4, r15)
            long r2 = r4.f86140T
            int r2 = java.lang.Long.hashCode(r2)
            z0.J0 r3 = r4.T()
            O0.i r0 = O0.h.c(r0, r4)
            o1.g$a r15 = p291o1.InterfaceC5563g.f66765I
            r15.getClass()
            o1.E$a r15 = p291o1.InterfaceC5563g.a.f66767b
            r4.G()
            r22 = r2
            boolean r2 = r4.f86139S
            if (r2 == 0) goto Le9
            r4.H(r15)
            goto Lec
        Le9:
            r4.r()
        Lec:
            o1.g$a$c r2 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r1, r2, r4)
            o1.g$a$e r1 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r3, r1, r4)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r22)
            o1.g$a$b r2 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r4, r1, r2)
            o1.g$a$a r1 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r4, r1)
            o1.g$a$d r1 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r0, r1, r4)
            r0 = -403592444(0xffffffffe7f1ab04, float:-2.28249E24)
            r4.P(r0)
            S.e$c r0 = S.C2057e.f18735e
            boolean r0 = kotlin.jvm.internal.l.c(r9, r0)
            r18 = 2139095039(0x7f7fffff, float:3.4028235E38)
            java.lang.String r19 = "invalid weight; must be greater than zero"
            r20 = 0
            r15 = 1056964608(0x3f000000, float:0.5)
            r1 = 1
            if (r0 == 0) goto L13a
            double r2 = (double) r15
            int r0 = (r2 > r20 ? 1 : (r2 == r20 ? 0 : -1))
            if (r0 <= 0) goto L127
            goto L12a
        L127:
            T.a.a(r19)
        L12a:
            S.x0 r0 = new S.x0
            int r2 = (r15 > r18 ? 1 : (r15 == r18 ? 0 : -1))
            if (r2 <= 0) goto L133
            r2 = r18
            goto L134
        L133:
            r2 = r15
        L134:
            r0.<init>(r2, r1)
            E1.M.c(r0, r4)
        L13a:
            r0 = 0
            r4.Y(r0)
            java.lang.String r2 = "com.apple.android.music:id/button_shuffle"
            O0.i r2 = com.apple.android.music.utils.ExtensionsKt.b(r12, r2, r4)
            int r3 = r7 >> 9
            r3 = r3 & 112(0x70, float:1.57E-43)
            r31 = r7
            int r7 = r31 << 3
            r0 = r7 & 896(0x380, float:1.256E-42)
            r0 = r0 | r3
            oi.a<kotlin.Unit> r3 = r8.f930d
            r1 = r5
            r9 = 0
            r5 = r0
            r0 = r2
            r2 = r23
            p378s7.u.d(r0, r1, r2, r3, r4, r5)
            O0.i r0 = S.C2062f1.s(r12, r10)
            E1.M.c(r0, r4)
            java.lang.String r0 = "com.apple.android.music:id/button_play"
            O0.i r0 = com.apple.android.music.utils.ExtensionsKt.b(r12, r0, r4)
            int r1 = r31 >> 12
            r1 = r1 & 112(0x70, float:1.57E-43)
            oi.a<kotlin.Unit> r2 = r8.f929c
            r16 = r15
            r15 = r0
            r0 = r12
            r12 = r1
            r1 = r16
            r16 = r2
            r17 = r4
            p378s7.u.c(r12, r13, r15, r16, r17)
            r2 = -403570119(0xffffffffe7f20239, float:-2.2857074E24)
            r4.P(r2)
            boolean r2 = r6.f39614d
            if (r2 == 0) goto L1b3
            O0.i r2 = S.C2062f1.s(r0, r10)
            E1.M.c(r2, r4)
            java.lang.String r2 = "com.apple.android.music:id/collection_state_menu_item"
            O0.i r2 = com.apple.android.music.utils.ExtensionsKt.b(r0, r2, r4)
            int r3 = r31 >> 6
            r3 = r3 & 896(0x380, float:1.256E-42)
            r5 = r7 & 7168(0x1c00, float:1.0045E-41)
            r3 = r3 | r5
            r5 = 57344(0xe000, float:8.0356E-41)
            int r7 = r31 << 9
            r5 = r5 & r7
            r7 = r3 | r5
            r3 = r0
            r0 = 0
            oi.a<kotlin.Unit> r5 = r8.f931e
            r13 = r1
            r1 = r2
            r12 = r3
            r3 = r6
            r2 = r26
            r6 = r4
            r4 = r23
            p378s7.u.a(r0, r1, r2, r3, r4, r5, r6, r7)
            r4 = r6
            goto L1b5
        L1b3:
            r12 = r0
            r13 = r1
        L1b5:
            r4.Y(r9)
            double r0 = (double) r13
            int r0 = (r0 > r20 ? 1 : (r0 == r20 ? 0 : -1))
            if (r0 <= 0) goto L1be
            goto L1c1
        L1be:
            T.a.a(r19)
        L1c1:
            S.x0 r0 = new S.x0
            int r1 = (r13 > r18 ? 1 : (r13 == r18 ? 0 : -1))
            if (r1 <= 0) goto L1c9
            r13 = r18
        L1c9:
            r1 = 1
            r0.<init>(r13, r1)
            E1.M.c(r0, r4)
            r4.Y(r1)
            r1 = r12
        L1d4:
            z0.S0 r12 = r4.a0()
            if (r12 == 0) goto L1ee
            v7.q r0 = new v7.q
            r2 = r23
            r3 = r24
            r5 = r26
            r6 = r27
            r4 = r8
            r9 = r10
            r10 = r11
            r8 = r29
            r0.<init>(r1, r2, r3, r4, r5, r6, r8, r9, r10)
            r12.f85921d = r0
        L1ee:
            return
    }
}
