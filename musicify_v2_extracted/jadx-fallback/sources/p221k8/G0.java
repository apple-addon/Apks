package p221k8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class G0 {
    public static final void a(H0.h r43, p308oi.a r44, boolean r45, p308oi.a r46, O1.f r47, p506z0.InterfaceC6988n r48, int r49) {
            r1 = r43
            r2 = r44
            r3 = r45
            r5 = r47
            r6 = r49
            r4 = -1815640313(0xffffffff93c78707, float:-5.036781E-27)
            r7 = r48
            z0.q r11 = r7.i(r4)
            r4 = r6 & 6
            if (r4 != 0) goto L22
            boolean r4 = r11.C(r1)
            if (r4 == 0) goto L1f
            r4 = 4
            goto L20
        L1f:
            r4 = 2
        L20:
            r4 = r4 | r6
            goto L23
        L22:
            r4 = r6
        L23:
            r8 = r6 & 48
            if (r8 != 0) goto L33
            boolean r8 = r11.C(r2)
            if (r8 == 0) goto L30
            r8 = 32
            goto L32
        L30:
            r8 = 16
        L32:
            r4 = r4 | r8
        L33:
            r8 = r6 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L43
            boolean r8 = r11.c(r3)
            if (r8 == 0) goto L40
            r8 = 256(0x100, float:3.59E-43)
            goto L42
        L40:
            r8 = 128(0x80, float:1.8E-43)
        L42:
            r4 = r4 | r8
        L43:
            r8 = r6 & 3072(0xc00, float:4.305E-42)
            if (r8 != 0) goto L56
            r8 = r46
            boolean r9 = r11.C(r8)
            if (r9 == 0) goto L52
            r9 = 2048(0x800, float:2.87E-42)
            goto L54
        L52:
            r9 = 1024(0x400, float:1.435E-42)
        L54:
            r4 = r4 | r9
            goto L58
        L56:
            r8 = r46
        L58:
            r9 = r6 & 24576(0x6000, float:3.4438E-41)
            if (r9 != 0) goto L68
            boolean r9 = r11.O(r5)
            if (r9 == 0) goto L65
            r9 = 16384(0x4000, float:2.2959E-41)
            goto L67
        L65:
            r9 = 8192(0x2000, float:1.148E-41)
        L67:
            r4 = r4 | r9
        L68:
            r9 = r4 & 9363(0x2493, float:1.312E-41)
            r10 = 9362(0x2492, float:1.3119E-41)
            if (r9 != r10) goto L7b
            boolean r9 = r11.j()
            if (r9 != 0) goto L75
            goto L7b
        L75:
            r11.I()
            r3 = r2
            goto L270
        L7b:
            z0.n$a$a r9 = p506z0.InterfaceC6988n.a.f86081a
            K.p1 r10 = K.i1.b(r11)
            float r12 = p221k8.A0.f61901a
            z0.A0 r12 = r10.f9759a
            int r12 = r12.p()
            float r12 = (float) r12
            r13 = 1123024896(0x42f00000, float:120.0)
            float r12 = r12 / r13
            r13 = 0
            r14 = 1065353216(0x3f800000, float:1.0)
            float r12 = p425ui.j.g(r12, r13, r14)
            float r12 = r14 - r12
            O0.i$a r15 = O0.i.a.f14365a
            java.lang.String r0 = "concert_hub_genre_bottom_sheet"
            O0.i r0 = com.apple.android.music.utils.ExtensionsKt.b(r15, r0, r11)
            r7 = 1
            if (r5 == 0) goto La7
            float r14 = r5.f14397a
            O0.i r0 = S.C2062f1.h(r0, r13, r14, r7)
        La7:
            S.e$l r14 = S.C2057e.f18733c
            O0.e$a r7 = O0.c.a.f14350m
            r13 = 0
            S.z r7 = S.C2099x.a(r14, r7, r11, r13)
            long r13 = r11.f86140T
            int r13 = java.lang.Long.hashCode(r13)
            z0.J0 r14 = r11.T()
            O0.i r0 = O0.h.c(r0, r11)
            o1.g$a r20 = p291o1.InterfaceC5563g.f66765I
            r20.getClass()
            r20 = r13
            o1.E$a r13 = p291o1.InterfaceC5563g.a.f66767b
            r11.G()
            boolean r3 = r11.f86139S
            if (r3 == 0) goto Ld2
            r11.H(r13)
            goto Ld5
        Ld2:
            r11.r()
        Ld5:
            o1.g$a$c r3 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r7, r3, r11)
            o1.g$a$e r7 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r14, r7, r11)
            java.lang.Integer r14 = java.lang.Integer.valueOf(r20)
            r33 = r4
            o1.g$a$b r4 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r11, r14, r4)
            o1.g$a$a r14 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r11, r14)
            o1.g$a$d r5 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r0, r5, r11)
            r0 = 1065353216(0x3f800000, float:1.0)
            O0.i r6 = S.C2062f1.e(r15, r0)
            z0.E1 r0 = Rb.n.f17008c
            java.lang.Object r0 = r11.y(r0)
            bc.l r0 = (p036bc.l) r0
            float r0 = r0.f35817b
            r48 = r10
            r8 = 2
            r10 = 0
            O0.i r0 = S.O0.h(r6, r0, r10, r8)
            O0.e r6 = O0.c.a.f14339a
            r8 = 0
            m1.a0 r10 = S.C2076l.d(r6, r8)
            long r1 = r11.f86140T
            int r1 = java.lang.Long.hashCode(r1)
            z0.J0 r2 = r11.T()
            O0.i r0 = O0.h.c(r0, r11)
            r11.G()
            boolean r8 = r11.f86139S
            if (r8 == 0) goto L12c
            r11.H(r13)
            goto L12f
        L12c:
            r11.r()
        L12f:
            p506z0.H1.c(r10, r3, r11)
            p506z0.H1.c(r2, r7, r11)
            J3.C1366x.f(r1, r11, r4, r11, r14)
            p506z0.H1.c(r0, r5, r11)
            S.q r0 = S.C2086q.f18836a
            O0.e r1 = O0.c.a.f14343e
            O0.i r1 = r0.a(r15, r1)
            r2 = -195970151(0xfffffffff451bb99, float:-6.646698E31)
            r11.P(r2)
            boolean r2 = r11.d(r12)
            java.lang.Object r8 = r11.A()
            if (r2 != 0) goto L155
            if (r8 != r9) goto L15d
        L155:
            k8.E0 r8 = new k8.E0
            r8.<init>(r12)
            r11.t(r8)
        L15d:
            oi.l r8 = (p308oi.l) r8
            r2 = 0
            r11.Y(r2)
            O0.i r8 = V0.L.a(r1, r8)
            r1 = 2132018573(0x7f14058d, float:1.9675456E38)
            java.lang.String r1 = O1.q.s(r11, r1)
            z0.E1 r9 = Rb.n.f17010e
            java.lang.Object r9 = r11.y(r9)
            bc.g r9 = (p036bc.g) r9
            g8.a r9 = r9.f35709m
            z1.X r27 = r9.d(r11)
            z0.E1 r9 = Rb.n.f17009d
            java.lang.Object r9 = r11.y(r9)
            bc.a r9 = (p036bc.a) r9
            long r9 = r9.f35667z
            K1.h r12 = new K1.h
            r2 = 3
            r12.<init>(r2)
            r26 = 0
            r29 = 0
            r28 = r11
            r19 = r12
            r2 = 0
            r11 = 0
            r20 = r13
            r13 = 0
            r21 = r14
            r14 = 0
            r22 = r15
            r15 = 0
            r23 = 1065353216(0x3f800000, float:1.0)
            r24 = 1
            r16 = 0
            r25 = 0
            r18 = 0
            r30 = r20
            r31 = r21
            r20 = 0
            r34 = r22
            r22 = 0
            r35 = r23
            r23 = 0
            r36 = r24
            r24 = 0
            r37 = r25
            r25 = 0
            r38 = r30
            r30 = 0
            r39 = r31
            r31 = 130040(0x1fbf8, float:1.82225E-40)
            r41 = r7
            r2 = r34
            r40 = r38
            r42 = r39
            r7 = r1
            r1 = r48
            r48 = r5
            r5 = r36
            p446w0.S5.b(r7, r8, r9, r11, r13, r14, r15, r16, r18, r19, r20, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31)
            r11 = r28
            r7 = 2132017920(0x7f140300, float:1.9674132E38)
            java.lang.String r7 = O1.q.s(r11, r7)
            O0.e r8 = O0.c.a.f14344f
            O0.i r0 = r0.a(r2, r8)
            if (r45 == 0) goto L1ef
            r13 = 1065353216(0x3f800000, float:1.0)
            goto L1f1
        L1ef:
            r13 = r37
        L1f1:
            O0.i r10 = R6.b.d(r0, r13)
            r32 = 3
            int r0 = r33 >> 3
            r0 = r0 & 896(0x380, float:1.256E-42)
            r12 = r0 | 48
            r13 = 0
            r8 = 0
            r9 = r46
            p221k8.C5230u0.a(r7, r8, r9, r10, r11, r12, r13)
            r11.Y(r5)
            O0.i r0 = K.i1.c(r2, r1, r5, r5)
            r1 = 1065353216(0x3f800000, float:1.0)
            double r7 = (double) r1
            r9 = 0
            int r2 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r2 <= 0) goto L215
            goto L21a
        L215:
            java.lang.String r2 = "invalid weight; must be greater than zero"
            T.a.a(r2)
        L21a:
            S.x0 r2 = new S.x0
            r8 = 0
            r2.<init>(r1, r8)
            O0.i r0 = r0.d1(r2)
            m1.a0 r1 = S.C2076l.d(r6, r8)
            long r6 = r11.f86140T
            int r2 = java.lang.Long.hashCode(r6)
            z0.J0 r6 = r11.T()
            O0.i r0 = O0.h.c(r0, r11)
            r11.G()
            boolean r7 = r11.f86139S
            if (r7 == 0) goto L243
            r7 = r40
            r11.H(r7)
            goto L246
        L243:
            r11.r()
        L246:
            p506z0.H1.c(r1, r3, r11)
            r1 = r41
            p506z0.H1.c(r6, r1, r11)
            r1 = r42
            J3.C1366x.f(r2, r11, r4, r11, r1)
            r1 = r48
            p506z0.H1.c(r0, r1, r11)
            r0 = r33 & 14
            r1 = r43
            I.B0.g(r0, r1, r11, r5)
            r0 = 2132019683(0x7f1409e3, float:1.9677708E38)
            java.lang.String r0 = O1.q.s(r11, r0)
            r2 = r33 & 112(0x70, float:1.57E-43)
            r3 = r44
            com.apple.android.music.ui.modal.D0.a(r0, r3, r11, r2)
            r11.Y(r5)
        L270:
            z0.S0 r7 = r11.a0()
            if (r7 == 0) goto L286
            k8.F0 r0 = new k8.F0
            r4 = r46
            r5 = r47
            r6 = r49
            r2 = r3
            r3 = r45
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        L286:
            return
    }
}
