package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a6 {
    public static final void a(O0.i.a r16, long r17, p140g8.a r19, java.lang.String r20, int r21, p308oi.a r22, p506z0.InterfaceC6988n r23, int r24) {
            r0 = r20
            r7 = r22
            java.lang.String r1 = "buttonText"
            kotlin.jvm.internal.l.g(r0, r1)
            java.lang.String r1 = "onButtonClicked"
            kotlin.jvm.internal.l.g(r7, r1)
            r1 = 1047217251(0x3e6b4463, float:0.22975306)
            r2 = r23
            z0.q r10 = r2.i(r1)
            r1 = r24 | 6
            r2 = r17
            boolean r4 = r10.f(r2)
            if (r4 == 0) goto L24
            r4 = 32
            goto L26
        L24:
            r4 = 16
        L26:
            r1 = r1 | r4
            r8 = r19
            boolean r4 = r10.C(r8)
            if (r4 == 0) goto L32
            r4 = 256(0x100, float:3.59E-43)
            goto L34
        L32:
            r4 = 128(0x80, float:1.8E-43)
        L34:
            r1 = r1 | r4
            boolean r4 = r10.O(r0)
            if (r4 == 0) goto L3e
            r4 = 2048(0x800, float:2.87E-42)
            goto L40
        L3e:
            r4 = 1024(0x400, float:1.435E-42)
        L40:
            r1 = r1 | r4
            boolean r4 = r10.C(r7)
            if (r4 == 0) goto L4a
            r4 = 131072(0x20000, float:1.83671E-40)
            goto L4c
        L4a:
            r4 = 65536(0x10000, float:9.1835E-41)
        L4c:
            r1 = r1 | r4
            r4 = 74899(0x12493, float:1.04956E-40)
            r4 = r4 & r1
            r5 = 74898(0x12492, float:1.04954E-40)
            if (r4 != r5) goto L64
            boolean r4 = r10.j()
            if (r4 != 0) goto L5d
            goto L64
        L5d:
            r10.I()
            r1 = r16
            goto L117
        L64:
            r10.z0()
            r4 = r24 & 1
            O0.i$a r5 = O0.i.a.f14365a
            if (r4 == 0) goto L7a
            boolean r4 = r10.g0()
            if (r4 == 0) goto L74
            goto L7a
        L74:
            r10.I()
            r13 = r16
            goto L7b
        L7a:
            r13 = r5
        L7b:
            r10.Z()
            z0.T r4 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29971a
            java.lang.Object r4 = r10.y(r4)
            android.content.res.Configuration r4 = (android.content.res.Configuration) r4
            int r4 = r4.screenWidthDp
            float r4 = (float) r4
            z0.E1 r6 = Rb.n.f17008c
            java.lang.Object r6 = r10.y(r6)
            bc.l r6 = (p036bc.l) r6
            float r6 = r6.f35817b
            r9 = 2
            float r9 = (float) r9
            float r6 = r6 * r9
            float r4 = r4 - r6
            float r6 = Sb.b6.f20055a
            float r4 = r4 - r6
            float r4 = r4 / r9
            r6 = 1065353216(0x3f800000, float:1.0)
            O0.i r6 = S.C2062f1.e(r13, r6)
            O0.e r9 = O0.c.a.f14343e
            r11 = 0
            m1.a0 r9 = S.C2076l.d(r9, r11)
            long r11 = r10.f86140T
            int r11 = java.lang.Long.hashCode(r11)
            z0.J0 r12 = r10.T()
            O0.i r6 = O0.h.c(r6, r10)
            o1.g$a r14 = p291o1.InterfaceC5563g.f66765I
            r14.getClass()
            o1.E$a r14 = p291o1.InterfaceC5563g.a.f66767b
            r10.G()
            boolean r15 = r10.f86139S
            if (r15 == 0) goto Lc8
            r10.H(r14)
            goto Lcb
        Lc8:
            r10.r()
        Lcb:
            o1.g$a$c r14 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r9, r14, r10)
            o1.g$a$e r9 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r12, r9, r10)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r11)
            o1.g$a$b r11 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r10, r9, r11)
            o1.g$a$a r9 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r10, r9)
            o1.g$a$d r9 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r6, r9, r10)
            O0.i r4 = S.C2062f1.s(r5, r4)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r21)
            int r2 = r1 >> 9
            r2 = r2 & 14
            int r5 = r1 >> 12
            r5 = r5 & 112(0x70, float:1.57E-43)
            r2 = r2 | r5
            r2 = r2 | 3072(0xc00, float:4.305E-42)
            int r1 = r1 << 12
            r5 = 458752(0x70000, float:6.42848E-40)
            r5 = r5 & r1
            r2 = r2 | r5
            r5 = 3670016(0x380000, float:5.142788E-39)
            r1 = r1 & r5
            r11 = r2 | r1
            r2 = r4
            r4 = 0
            r9 = 0
            r12 = 144(0x90, float:2.02E-43)
            r1 = r7
            r6 = r17
            Sb.C2293u1.a(r0, r1, r2, r3, r4, r6, r8, r9, r10, r11, r12)
            r0 = 1
            r10.Y(r0)
            r1 = r13
        L117:
            z0.S0 r9 = r10.a0()
            if (r9 == 0) goto L130
            Sb.Z5 r0 = new Sb.Z5
            r2 = r17
            r4 = r19
            r5 = r20
            r6 = r21
            r7 = r22
            r8 = r24
            r0.<init>(r1, r2, r4, r5, r6, r7, r8)
            r9.f85921d = r0
        L130:
            return
    }

    public static final void b(O0.i r24, long r25, p140g8.a r27, java.lang.String r28, java.lang.String r29, int r30, int r31, p308oi.a<kotlin.Unit> r32, p308oi.a<kotlin.Unit> r33, p506z0.InterfaceC6988n r34, int r35, int r36) {
            r5 = r28
            r13 = r29
            r9 = r32
            r14 = r33
            java.lang.String r0 = "leftButtonText"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "rightButtonText"
            kotlin.jvm.internal.l.g(r13, r0)
            java.lang.String r0 = "onLeftButtonClicked"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "onRightButtonClicked"
            kotlin.jvm.internal.l.g(r14, r0)
            r0 = 1122581035(0x42e93a2b, float:116.61361)
            r1 = r34
            z0.q r10 = r1.i(r0)
            r0 = r36 & 1
            if (r0 == 0) goto L2f
            r1 = r35 | 6
            r2 = r1
            r1 = r24
            goto L3c
        L2f:
            r1 = r24
            boolean r2 = r10.O(r1)
            if (r2 == 0) goto L39
            r2 = 4
            goto L3a
        L39:
            r2 = 2
        L3a:
            r2 = r35 | r2
        L3c:
            r3 = r36 & 2
            if (r3 != 0) goto L4b
            r3 = r25
            boolean r6 = r10.f(r3)
            if (r6 == 0) goto L4d
            r6 = 32
            goto L4f
        L4b:
            r3 = r25
        L4d:
            r6 = 16
        L4f:
            r2 = r2 | r6
            r6 = r36 & 4
            if (r6 != 0) goto L5f
            r6 = r27
            boolean r7 = r10.C(r6)
            if (r7 == 0) goto L61
            r7 = 256(0x100, float:3.59E-43)
            goto L63
        L5f:
            r6 = r27
        L61:
            r7 = 128(0x80, float:1.8E-43)
        L63:
            r2 = r2 | r7
            boolean r7 = r10.O(r5)
            if (r7 == 0) goto L6d
            r7 = 2048(0x800, float:2.87E-42)
            goto L6f
        L6d:
            r7 = 1024(0x400, float:1.435E-42)
        L6f:
            r2 = r2 | r7
            boolean r7 = r10.O(r13)
            if (r7 == 0) goto L79
            r7 = 16384(0x4000, float:2.2959E-41)
            goto L7b
        L79:
            r7 = 8192(0x2000, float:1.148E-41)
        L7b:
            r2 = r2 | r7
            boolean r7 = r10.C(r9)
            if (r7 == 0) goto L85
            r7 = 8388608(0x800000, float:1.1754944E-38)
            goto L87
        L85:
            r7 = 4194304(0x400000, float:5.877472E-39)
        L87:
            r2 = r2 | r7
            boolean r7 = r10.C(r14)
            if (r7 == 0) goto L91
            r7 = 67108864(0x4000000, float:1.5046328E-36)
            goto L93
        L91:
            r7 = 33554432(0x2000000, float:9.403955E-38)
        L93:
            r2 = r2 | r7
            r7 = 38347923(0x2492493, float:1.4777644E-37)
            r7 = r7 & r2
            r8 = 38347922(0x2492492, float:1.4777643E-37)
            if (r7 != r8) goto Lab
            boolean r7 = r10.j()
            if (r7 != 0) goto La4
            goto Lab
        La4:
            r10.I()
            r2 = r3
            r4 = r6
            goto L1d6
        Lab:
            r10.z0()
            r7 = r35 & 1
            O0.i$a r15 = O0.i.a.f14365a
            if (r7 == 0) goto Ld0
            boolean r7 = r10.g0()
            if (r7 == 0) goto Lbb
            goto Ld0
        Lbb:
            r10.I()
            r0 = r36 & 2
            if (r0 == 0) goto Lc4
            r2 = r2 & (-113(0xffffffffffffff8f, float:NaN))
        Lc4:
            r0 = r36 & 4
            if (r0 == 0) goto Lca
            r2 = r2 & (-897(0xfffffffffffffc7f, float:NaN))
        Lca:
            r0 = r1
            r16 = r2
            r8 = r6
            r6 = r3
            goto Lf5
        Ld0:
            if (r0 == 0) goto Ld3
            r1 = r15
        Ld3:
            r0 = r36 & 2
            if (r0 == 0) goto Le3
            z0.E1 r0 = Rb.n.f17009d
            java.lang.Object r0 = r10.y(r0)
            bc.a r0 = (p036bc.a) r0
            long r3 = r0.f35665x
            r2 = r2 & (-113(0xffffffffffffff8f, float:NaN))
        Le3:
            r0 = r36 & 4
            if (r0 == 0) goto Lca
            z0.E1 r0 = Rb.n.f17010e
            java.lang.Object r0 = r10.y(r0)
            bc.g r0 = (p036bc.g) r0
            g8.a r0 = r0.f35717u
            r2 = r2 & (-897(0xfffffffffffffc7f, float:NaN))
            r6 = r0
            goto Lca
        Lf5:
            r10.Z()
            S.e$k r1 = S.C2057e.f18731a
            O0.e$b r2 = O0.c.a.f14348j
            r3 = 0
            S.a1 r1 = S.Y0.a(r1, r2, r10, r3)
            long r2 = r10.f86140T
            int r2 = java.lang.Long.hashCode(r2)
            z0.J0 r3 = r10.T()
            O0.i r4 = O0.h.c(r0, r10)
            o1.g$a r11 = p291o1.InterfaceC5563g.f66765I
            r11.getClass()
            o1.E$a r11 = p291o1.InterfaceC5563g.a.f66767b
            r10.G()
            boolean r12 = r10.f86139S
            if (r12 == 0) goto L121
            r10.H(r11)
            goto L124
        L121:
            r10.r()
        L124:
            o1.g$a$c r11 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r1, r11, r10)
            o1.g$a$e r1 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r3, r1, r10)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            o1.g$a$b r2 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r10, r1, r2)
            o1.g$a$a r1 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r10, r1)
            o1.g$a$d r1 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r4, r1, r10)
            r1 = 1065353216(0x3f800000, float:1.0)
            double r2 = (double) r1
            r17 = 0
            int r2 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            java.lang.String r19 = "invalid weight; must be greater than zero"
            if (r2 <= 0) goto L14d
            goto L150
        L14d:
            T.a.a(r19)
        L150:
            S.x0 r2 = new S.x0
            r20 = 2139095039(0x7f7fffff, float:3.4028235E38)
            int r3 = (r1 > r20 ? 1 : (r1 == r20 ? 0 : -1))
            if (r3 <= 0) goto L15c
            r3 = r20
            goto L15d
        L15c:
            r3 = r1
        L15d:
            r4 = 1
            r2.<init>(r3, r4)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r30)
            int r11 = r16 >> 9
            r11 = r11 & 14
            int r12 = r16 >> 18
            r12 = r12 & 112(0x70, float:1.57E-43)
            r11 = r11 | r12
            r11 = r11 | 3072(0xc00, float:4.305E-42)
            int r12 = r16 << 12
            r21 = 458752(0x70000, float:6.42848E-40)
            r21 = r12 & r21
            r11 = r11 | r21
            r22 = 3670016(0x380000, float:5.142788E-39)
            r22 = r12 & r22
            r11 = r11 | r22
            r12 = r4
            r4 = 0
            r9 = 0
            r23 = r12
            r12 = 144(0x90, float:2.02E-43)
            r23 = r0
            r13 = r1
            r0 = r28
            r1 = r32
            Sb.C2293u1.a(r0, r1, r2, r3, r4, r6, r8, r9, r10, r11, r12)
            float r0 = Sb.b6.f20055a
            O0.i r0 = S.C2062f1.s(r15, r0)
            E1.M.c(r0, r10)
            double r0 = (double) r13
            int r0 = (r0 > r17 ? 1 : (r0 == r17 ? 0 : -1))
            if (r0 <= 0) goto L19f
            goto L1a2
        L19f:
            T.a.a(r19)
        L1a2:
            S.x0 r2 = new S.x0
            int r0 = (r13 > r20 ? 1 : (r13 == r20 ? 0 : -1))
            if (r0 <= 0) goto L1ac
            r1 = r20
        L1aa:
            r13 = 1
            goto L1ae
        L1ac:
            r1 = r13
            goto L1aa
        L1ae:
            r2.<init>(r1, r13)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r31)
            int r0 = r16 >> 12
            r0 = r0 & 14
            int r1 = r16 >> 21
            r1 = r1 & 112(0x70, float:1.57E-43)
            r0 = r0 | r1
            r0 = r0 | 3072(0xc00, float:4.305E-42)
            r0 = r0 | r21
            r11 = r0 | r22
            r4 = 0
            r9 = 0
            r12 = 144(0x90, float:2.02E-43)
            r0 = r29
            r1 = r14
            Sb.C2293u1.a(r0, r1, r2, r3, r4, r6, r8, r9, r10, r11, r12)
            r10.Y(r13)
            r2 = r6
            r4 = r8
            r1 = r23
        L1d6:
            z0.S0 r13 = r10.a0()
            if (r13 == 0) goto L1f3
            Sb.Y5 r0 = new Sb.Y5
            r5 = r28
            r6 = r29
            r7 = r30
            r8 = r31
            r9 = r32
            r10 = r33
            r11 = r35
            r12 = r36
            r0.<init>(r1, r2, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r13.f85921d = r0
        L1f3:
            return
    }
}
