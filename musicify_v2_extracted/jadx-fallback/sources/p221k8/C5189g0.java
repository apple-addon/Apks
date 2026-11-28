package p221k8;

/* JADX INFO: renamed from: k8.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5189g0 {
    public static final void a(H0.h r46, boolean r47, p308oi.a r48, U.L r49, p308oi.a r50, O1.f r51, p506z0.InterfaceC6988n r52, int r53) {
            r1 = r46
            r2 = r47
            r3 = r48
            r0 = r49
            r10 = r50
            r11 = r51
            r12 = r53
            java.lang.String r4 = "clearSelection"
            kotlin.jvm.internal.l.g(r3, r4)
            java.lang.String r4 = "listState"
            kotlin.jvm.internal.l.g(r0, r4)
            java.lang.String r4 = "onFooterButtonClick"
            kotlin.jvm.internal.l.g(r10, r4)
            r4 = 241406574(0xe63926e, float:2.8050414E-30)
            r5 = r52
            z0.q r7 = r5.i(r4)
            r4 = r12 & 6
            if (r4 != 0) goto L35
            boolean r4 = r7.C(r1)
            if (r4 == 0) goto L32
            r4 = 4
            goto L33
        L32:
            r4 = 2
        L33:
            r4 = r4 | r12
            goto L36
        L35:
            r4 = r12
        L36:
            r6 = r12 & 48
            if (r6 != 0) goto L46
            boolean r6 = r7.c(r2)
            if (r6 == 0) goto L43
            r6 = 32
            goto L45
        L43:
            r6 = 16
        L45:
            r4 = r4 | r6
        L46:
            r6 = r12 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L56
            boolean r6 = r7.C(r3)
            if (r6 == 0) goto L53
            r6 = 256(0x100, float:3.59E-43)
            goto L55
        L53:
            r6 = 128(0x80, float:1.8E-43)
        L55:
            r4 = r4 | r6
        L56:
            r6 = r12 & 3072(0xc00, float:4.305E-42)
            if (r6 != 0) goto L66
            boolean r6 = r7.O(r0)
            if (r6 == 0) goto L63
            r6 = 2048(0x800, float:2.87E-42)
            goto L65
        L63:
            r6 = 1024(0x400, float:1.435E-42)
        L65:
            r4 = r4 | r6
        L66:
            r6 = r12 & 24576(0x6000, float:3.4438E-41)
            if (r6 != 0) goto L76
            boolean r6 = r7.C(r10)
            if (r6 == 0) goto L73
            r6 = 16384(0x4000, float:2.2959E-41)
            goto L75
        L73:
            r6 = 8192(0x2000, float:1.148E-41)
        L75:
            r4 = r4 | r6
        L76:
            r6 = 196608(0x30000, float:2.75506E-40)
            r6 = r6 & r12
            if (r6 != 0) goto L87
            boolean r6 = r7.O(r11)
            if (r6 == 0) goto L84
            r6 = 131072(0x20000, float:1.83671E-40)
            goto L86
        L84:
            r6 = 65536(0x10000, float:9.1835E-41)
        L86:
            r4 = r4 | r6
        L87:
            r6 = 74899(0x12493, float:1.04956E-40)
            r6 = r6 & r4
            r8 = 74898(0x12492, float:1.04954E-40)
            if (r6 != r8) goto L9c
            boolean r6 = r7.j()
            if (r6 != 0) goto L97
            goto L9c
        L97:
            r7.I()
            goto L27a
        L9c:
            O0.i$a r6 = O0.i.a.f14365a
            java.lang.String r8 = "concert_hub_date_bottom_sheet"
            O0.i r8 = com.apple.android.music.utils.ExtensionsKt.b(r6, r8, r7)
            r9 = 1
            r13 = 0
            if (r11 == 0) goto Lae
            float r14 = r11.f14397a
            O0.i r8 = S.C2062f1.h(r8, r13, r14, r9)
        Lae:
            S.e$l r14 = S.C2057e.f18733c
            O0.e$a r15 = O0.c.a.f14350m
            r9 = 0
            S.z r14 = S.C2099x.a(r14, r15, r7, r9)
            long r9 = r7.f86140T
            int r9 = java.lang.Long.hashCode(r9)
            z0.J0 r10 = r7.T()
            O0.i r8 = O0.h.c(r8, r7)
            o1.g$a r15 = p291o1.InterfaceC5563g.f66765I
            r15.getClass()
            o1.E$a r15 = p291o1.InterfaceC5563g.a.f66767b
            r7.G()
            boolean r5 = r7.f86139S
            if (r5 == 0) goto Ld7
            r7.H(r15)
            goto Lda
        Ld7:
            r7.r()
        Lda:
            o1.g$a$c r5 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r14, r5, r7)
            o1.g$a$e r14 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r10, r14, r7)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            o1.g$a$b r10 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r7, r9, r10)
            o1.g$a$a r9 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r7, r9)
            o1.g$a$d r13 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r8, r13, r7)
            r8 = 1065353216(0x3f800000, float:1.0)
            O0.i r2 = S.C2062f1.e(r6, r8)
            z0.E1 r11 = Rb.n.f17008c
            java.lang.Object r18 = r7.y(r11)
            r8 = r18
            bc.l r8 = (p036bc.l) r8
            float r8 = r8.f35817b
            r3 = 2
            r12 = 0
            O0.i r2 = S.O0.h(r2, r8, r12, r3)
            O0.e r3 = O0.c.a.f14339a
            r8 = 0
            m1.a0 r12 = S.C2076l.d(r3, r8)
            r38 = r3
            r8 = r4
            long r3 = r7.f86140T
            int r3 = java.lang.Long.hashCode(r3)
            z0.J0 r4 = r7.T()
            O0.i r2 = O0.h.c(r2, r7)
            r7.G()
            r39 = r8
            boolean r8 = r7.f86139S
            if (r8 == 0) goto L134
            r7.H(r15)
            goto L137
        L134:
            r7.r()
        L137:
            p506z0.H1.c(r12, r5, r7)
            p506z0.H1.c(r4, r14, r7)
            J3.C1366x.f(r3, r7, r10, r7, r9)
            p506z0.H1.c(r2, r13, r7)
            S.q r2 = S.C2086q.f18836a
            r3 = -698279474(0xffffffffd66119ce, float:-6.1875237E13)
            r7.P(r3)
            java.lang.Object r3 = r7.A()
            z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != r4) goto L161
            I.Q r3 = new I.Q
            r8 = 10
            r3.<init>(r0, r8)
            z0.M r3 = C4.f.f(r3)
            r7.t(r3)
        L161:
            z0.D1 r3 = (p506z0.D1) r3
            r8 = 0
            r7.Y(r8)
            O0.e r8 = O0.c.a.f14343e
            O0.i r8 = r2.a(r6, r8)
            r12 = -698263600(0xffffffffd66157d0, float:-6.1941817E13)
            r7.P(r12)
            java.lang.Object r12 = r7.A()
            if (r12 != r4) goto L182
            Sb.N2 r12 = new Sb.N2
            r4 = 6
            r12.<init>(r3, r4)
            r7.t(r12)
        L182:
            oi.l r12 = (p308oi.l) r12
            r3 = 0
            r7.Y(r3)
            O0.i r4 = V0.L.a(r8, r12)
            r8 = 2132018096(0x7f1403b0, float:1.967449E38)
            java.lang.String r8 = O1.q.s(r7, r8)
            z0.E1 r12 = Rb.n.f17010e
            java.lang.Object r12 = r7.y(r12)
            bc.g r12 = (p036bc.g) r12
            g8.a r12 = r12.f35709m
            z1.X r33 = r12.d(r7)
            z0.E1 r12 = Rb.n.f17009d
            java.lang.Object r12 = r7.y(r12)
            bc.a r12 = (p036bc.a) r12
            r16 = r4
            long r3 = r12.f35667z
            K1.h r12 = new K1.h
            r0 = 3
            r12.<init>(r0)
            r32 = 0
            r35 = 0
            r0 = 0
            r17 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r24 = 0
            r26 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r36 = 0
            r37 = 130040(0x1fbf8, float:1.82225E-40)
            r34 = r7
            r25 = r12
            r12 = r0
            r0 = r15
            r43 = r13
            r13 = r8
            r44 = r3
            r4 = r43
            r3 = r14
            r14 = r16
            r15 = r44
            p446w0.S5.b(r13, r14, r15, r17, r19, r20, r21, r22, r24, r25, r26, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37)
            r8 = 2132017920(0x7f140300, float:1.9674132E38)
            java.lang.String r8 = O1.q.s(r7, r8)
            O0.e r13 = O0.c.a.f14344f
            O0.i r2 = r2.a(r6, r13)
            if (r47 == 0) goto L1fa
            r13 = 1065353216(0x3f800000, float:1.0)
            goto L1fb
        L1fa:
            r13 = r12
        L1fb:
            O0.i r2 = R6.b.d(r2, r13)
            r12 = r39
            r13 = r12 & 896(0x380, float:1.256E-42)
            r13 = r13 | 48
            r14 = r9
            r9 = 0
            r15 = r4
            r4 = 0
            r39 = r6
            r6 = r2
            r2 = r39
            r39 = r12
            r40 = r14
            r41 = r15
            r42 = r38
            r12 = 1
            r15 = r3
            r14 = r5
            r3 = r8
            r8 = r13
            r13 = 0
            r5 = r48
            p221k8.C5230u0.a(r3, r4, r5, r6, r7, r8, r9)
            r7.Y(r12)
            java.lang.Object r3 = r7.y(r11)
            bc.l r3 = (p036bc.l) r3
            float r3 = r3.f35815G
            O0.i r2 = S.C2062f1.c(r2, r3)
            r3 = r42
            m1.a0 r3 = S.C2076l.d(r3, r13)
            long r4 = r7.f86140T
            int r4 = java.lang.Long.hashCode(r4)
            z0.J0 r5 = r7.T()
            O0.i r2 = O0.h.c(r2, r7)
            r7.G()
            boolean r6 = r7.f86139S
            if (r6 == 0) goto L24f
            r7.H(r0)
            goto L252
        L24f:
            r7.r()
        L252:
            p506z0.H1.c(r3, r14, r7)
            p506z0.H1.c(r5, r15, r7)
            r14 = r40
            J3.C1366x.f(r4, r7, r10, r7, r14)
            r15 = r41
            p506z0.H1.c(r2, r15, r7)
            r0 = r39 & 14
            I.B0.g(r0, r1, r7, r12)
            r0 = 2132019683(0x7f1409e3, float:1.9677708E38)
            java.lang.String r0 = O1.q.s(r7, r0)
            int r2 = r39 >> 9
            r2 = r2 & 112(0x70, float:1.57E-43)
            r10 = r50
            com.apple.android.music.ui.modal.D0.a(r0, r10, r7, r2)
            r7.Y(r12)
        L27a:
            z0.S0 r8 = r7.a0()
            if (r8 == 0) goto L292
            k8.f0 r0 = new k8.f0
            r2 = r47
            r3 = r48
            r4 = r49
            r6 = r51
            r7 = r53
            r5 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.f85921d = r0
        L292:
            return
    }
}
