package p221k8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class B {
    public static final void a(O0.i r19, java.time.LocalDateTime r20, com.apple.android.music.mediaapi.models.MediaEntity r21, com.apple.android.music.mediaapi.models.DataProvider r22, p308oi.a r23, p308oi.l r24, p308oi.l r25, p506z0.InterfaceC6988n r26, int r27) {
            r2 = r20
            r3 = r21
            r4 = r22
            r5 = r23
            r6 = r24
            r7 = r25
            java.lang.String r0 = "onAddToCalendarClicked"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "onVenueLocationClicked"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "onVendorFootnoteClicked"
            kotlin.jvm.internal.l.g(r7, r0)
            r0 = 871242921(0x33ee1ca9, float:1.1087952E-7)
            r1 = r26
            z0.q r11 = r1.i(r0)
            r0 = r27 | 6
            boolean r1 = r11.C(r2)
            if (r1 == 0) goto L2f
            r1 = 32
            goto L31
        L2f:
            r1 = 16
        L31:
            r0 = r0 | r1
            boolean r1 = r11.C(r3)
            if (r1 == 0) goto L3b
            r1 = 256(0x100, float:3.59E-43)
            goto L3d
        L3b:
            r1 = 128(0x80, float:1.8E-43)
        L3d:
            r0 = r0 | r1
            boolean r1 = r11.C(r4)
            if (r1 == 0) goto L47
            r1 = 2048(0x800, float:2.87E-42)
            goto L49
        L47:
            r1 = 1024(0x400, float:1.435E-42)
        L49:
            r0 = r0 | r1
            boolean r1 = r11.C(r5)
            if (r1 == 0) goto L53
            r1 = 16384(0x4000, float:2.2959E-41)
            goto L55
        L53:
            r1 = 8192(0x2000, float:1.148E-41)
        L55:
            r0 = r0 | r1
            boolean r1 = r11.C(r6)
            if (r1 == 0) goto L5f
            r1 = 131072(0x20000, float:1.83671E-40)
            goto L61
        L5f:
            r1 = 65536(0x10000, float:9.1835E-41)
        L61:
            r0 = r0 | r1
            boolean r1 = r11.C(r7)
            if (r1 == 0) goto L6b
            r1 = 1048576(0x100000, float:1.469368E-39)
            goto L6d
        L6b:
            r1 = 524288(0x80000, float:7.34684E-40)
        L6d:
            r0 = r0 | r1
            r1 = 599187(0x92493, float:8.3964E-40)
            r1 = r1 & r0
            r8 = 599186(0x92492, float:8.39638E-40)
            if (r1 != r8) goto L85
            boolean r1 = r11.j()
            if (r1 != 0) goto L7e
            goto L85
        L7e:
            r11.I()
            r1 = r19
            goto L148
        L85:
            O0.i$a r1 = O0.i.a.f14365a
            O0.e$a r8 = O0.c.a.f14351n
            S.e$l r9 = S.C2057e.f18733c
            r10 = 48
            S.z r8 = S.C2099x.a(r9, r8, r11, r10)
            long r9 = r11.f86140T
            int r9 = java.lang.Long.hashCode(r9)
            z0.J0 r10 = r11.T()
            O0.i r12 = O0.h.c(r1, r11)
            o1.g$a r13 = p291o1.InterfaceC5563g.f66765I
            r13.getClass()
            o1.E$a r13 = p291o1.InterfaceC5563g.a.f66767b
            r11.G()
            boolean r14 = r11.f86139S
            if (r14 == 0) goto Lb1
            r11.H(r13)
            goto Lb4
        Lb1:
            r11.r()
        Lb4:
            o1.g$a$c r13 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r8, r13, r11)
            o1.g$a$e r8 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r10, r8, r11)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r9)
            o1.g$a$b r9 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r11, r8, r9)
            o1.g$a$a r8 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r11, r8)
            o1.g$a$d r8 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r12, r8, r11)
            java.lang.String r8 = "concert_details_info_card"
            O0.i r8 = com.apple.android.music.utils.ExtensionsKt.b(r1, r8, r11)
            k8.A r9 = new k8.A
            r9.<init>(r2, r5, r3, r6)
            r10 = 1207039314(0x47f1f552, float:123882.64)
            r12 = 1
            H0.h r9 = H0.i.c(r10, r12, r9, r11)
            z0.E1 r10 = Rb.n.f17009d
            java.lang.Object r10 = r11.y(r10)
            bc.a r10 = (p036bc.a) r10
            long r13 = r10.f35641a0
            r10 = 0
            r15 = r12
            r12 = r13
            r14 = 1
            r16 = r15
            r15 = r11
            r11 = r9
            r9 = 0
            r17 = r16
            r16 = 199680(0x30c00, float:2.79811E-40)
            r18 = r17
            r17 = 6
            r26 = r0
            r0 = r18
            Sb.K2.a(r8, r9, r10, r11, r12, r14, r15, r16, r17)
            r11 = r15
            r8 = 0
            if (r4 == 0) goto L110
            java.lang.String r9 = r4.getName()
            goto L111
        L110:
            r9 = r8
        L111:
            if (r4 == 0) goto L117
            java.lang.String r8 = r4.getUrl()
        L117:
            r10 = -739926884(0xffffffffd3e59c9c, float:-1.97235E12)
            r11.P(r10)
            if (r9 == 0) goto L13f
            if (r8 == 0) goto L13f
            float r14 = p221k8.C.f61914c
            r15 = 0
            r16 = 0
            r13 = 0
            r17 = 13
            r12 = r1
            O0.i r1 = S.O0.j(r12, r13, r14, r15, r16, r17)
            r14 = r12
            int r10 = r26 >> 9
            r10 = r10 & 7168(0x1c00, float:1.0045E-41)
            r12 = r10 | 6
            r13 = 0
            r10 = r9
            r9 = r8
            r8 = r10
            r10 = r7
            r7 = r1
            p221k8.m2.a(r7, r8, r9, r10, r11, r12, r13)
            goto L140
        L13f:
            r14 = r1
        L140:
            r1 = 0
            r11.Y(r1)
            r11.Y(r0)
            r1 = r14
        L148:
            z0.S0 r9 = r11.a0()
            if (r9 == 0) goto L159
            k8.y r0 = new k8.y
            r7 = r25
            r8 = r27
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.f85921d = r0
        L159:
            return
    }

    public static final void b(java.lang.String r31, java.lang.String r32, int r33, p308oi.a r34, java.lang.String r35, java.lang.String r36, p506z0.InterfaceC6988n r37, int r38) {
            r0 = r31
            r1 = r32
            r2 = r34
            r3 = -416521937(0xffffffffe72c612f, float:-8.1403976E23)
            r4 = r37
            z0.q r9 = r4.i(r3)
            boolean r3 = r9.O(r0)
            r4 = 2
            if (r3 == 0) goto L18
            r3 = 4
            goto L19
        L18:
            r3 = r4
        L19:
            r3 = r38 | r3
            boolean r5 = r9.O(r1)
            if (r5 == 0) goto L24
            r5 = 32
            goto L26
        L24:
            r5 = 16
        L26:
            r3 = r3 | r5
            boolean r5 = r9.C(r2)
            if (r5 == 0) goto L30
            r5 = 2048(0x800, float:2.87E-42)
            goto L32
        L30:
            r5 = 1024(0x400, float:1.435E-42)
        L32:
            r3 = r3 | r5
            r5 = r35
            boolean r7 = r9.O(r5)
            if (r7 == 0) goto L3e
            r7 = 16384(0x4000, float:2.2959E-41)
            goto L40
        L3e:
            r7 = 8192(0x2000, float:1.148E-41)
        L40:
            r3 = r3 | r7
            r7 = 74899(0x12493, float:1.04956E-40)
            r7 = r7 & r3
            r8 = 74898(0x12492, float:1.04954E-40)
            if (r7 != r8) goto L58
            boolean r7 = r9.j()
            if (r7 != 0) goto L51
            goto L58
        L51:
            r9.I()
            r3 = r33
            goto L229
        L58:
            O0.i$a r7 = O0.i.a.f14365a
            if (r36 != 0) goto L5f
            java.lang.String r8 = "concert_info_cell"
            goto L61
        L5f:
            r8 = r36
        L61:
            O0.i r8 = com.apple.android.music.utils.ExtensionsKt.b(r7, r8, r9)
            float r10 = p221k8.C.f61912a
            r11 = 0
            O0.i r8 = S.O0.h(r8, r10, r11, r4)
            float r10 = p221k8.C.f61913b
            O0.i r4 = S.C2062f1.h(r8, r10, r11, r4)
            O0.e$b r8 = O0.c.a.f14349k
            S.e$k r10 = S.C2057e.f18731a
            r11 = 48
            S.a1 r8 = S.Y0.a(r10, r8, r9, r11)
            long r10 = r9.f86140T
            int r10 = java.lang.Long.hashCode(r10)
            z0.J0 r11 = r9.T()
            O0.i r4 = O0.h.c(r4, r9)
            o1.g$a r12 = p291o1.InterfaceC5563g.f66765I
            r12.getClass()
            o1.E$a r12 = p291o1.InterfaceC5563g.a.f66767b
            r9.G()
            boolean r13 = r9.f86139S
            if (r13 == 0) goto L9c
            r9.H(r12)
            goto L9f
        L9c:
            r9.r()
        L9f:
            o1.g$a$c r13 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r8, r13, r9)
            o1.g$a$e r8 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r11, r8, r9)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            o1.g$a$b r11 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r9, r10, r11)
            o1.g$a$a r10 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r9, r10)
            o1.g$a$d r14 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r4, r14, r9)
            r4 = 1065353216(0x3f800000, float:1.0)
            r15 = r7
            double r6 = (double) r4
            r16 = 0
            int r6 = (r6 > r16 ? 1 : (r6 == r16 ? 0 : -1))
            if (r6 <= 0) goto Lc7
            goto Lcc
        Lc7:
            java.lang.String r6 = "invalid weight; must be greater than zero"
            T.a.a(r6)
        Lcc:
            S.x0 r6 = new S.x0
            r7 = 1
            r6.<init>(r4, r7)
            S.e$l r4 = S.C2057e.f18733c
            O0.e$a r7 = O0.c.a.f14350m
            r1 = 0
            S.z r4 = S.C2099x.a(r4, r7, r9, r1)
            long r1 = r9.f86140T
            int r1 = java.lang.Long.hashCode(r1)
            z0.J0 r2 = r9.T()
            O0.i r6 = O0.h.c(r6, r9)
            r9.G()
            boolean r7 = r9.f86139S
            if (r7 == 0) goto Lf4
            r9.H(r12)
            goto Lf7
        Lf4:
            r9.r()
        Lf7:
            p506z0.H1.c(r4, r13, r9)
            p506z0.H1.c(r2, r8, r9)
            J3.C1366x.f(r1, r9, r11, r9, r10)
            p506z0.H1.c(r6, r14, r9)
            r1 = 460708598(0x1b75daf6, float:2.0336675E-22)
            r9.P(r1)
            if (r0 == 0) goto L15f
            z0.E1 r1 = Rb.n.f17009d
            java.lang.Object r1 = r9.y(r1)
            bc.a r1 = (p036bc.a) r1
            long r1 = r1.f35667z
            z0.E1 r4 = Rb.n.f17010e
            java.lang.Object r4 = r9.y(r4)
            bc.g r4 = (p036bc.g) r4
            g8.a r4 = r4.f35715s
            z1.X r20 = r4.d(r9)
            r22 = r3 & 14
            r18 = 0
            r19 = 0
            r4 = r3
            r2 = r1
            r1 = 0
            r6 = r4
            r4 = 0
            r7 = r6
            r6 = 0
            r8 = r7
            r7 = 0
            r10 = r8
            r8 = 0
            r21 = r9
            r11 = r10
            r9 = 0
            r12 = r11
            r11 = 0
            r13 = r12
            r12 = 0
            r23 = r13
            r13 = 0
            r24 = r15
            r15 = 0
            r25 = 1
            r16 = 0
            r26 = 0
            r17 = 0
            r27 = r23
            r23 = 0
            r28 = r24
            r24 = 131066(0x1fffa, float:1.83663E-40)
            r29 = r27
            p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            r9 = r21
        L15d:
            r0 = 0
            goto L164
        L15f:
            r29 = r3
            r28 = r15
            goto L15d
        L164:
            r9.Y(r0)
            r1 = 460717320(0x1b75fd08, float:2.0347684E-22)
            r9.P(r1)
            if (r32 == 0) goto L1b8
            z0.E1 r1 = Rb.n.f17009d
            java.lang.Object r1 = r9.y(r1)
            bc.a r1 = (p036bc.a) r1
            long r2 = r1.f35615B
            z0.E1 r1 = Rb.n.f17010e
            java.lang.Object r1 = r9.y(r1)
            bc.g r1 = (p036bc.g) r1
            g8.a r1 = r1.f35716t
            z1.X r20 = r1.d(r9)
            r8 = r29
            int r1 = r8 >> 3
            r22 = r1 & 14
            r18 = 0
            r19 = 0
            r1 = 0
            r4 = 0
            r6 = 0
            r7 = 0
            r10 = r8
            r8 = 0
            r21 = r9
            r11 = r10
            r9 = 0
            r27 = r11
            r11 = 0
            r12 = 0
            r13 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r23 = 0
            r24 = 131066(0x1fffa, float:1.83663E-40)
            r0 = r32
            r30 = r27
            p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            r9 = r21
            r0 = 0
            goto L1ba
        L1b8:
            r30 = r29
        L1ba:
            r9.Y(r0)
            r1 = 1
            r9.Y(r1)
            r2 = 558557174(0x214ae7f6, float:6.874726E-19)
            r9.P(r2)
            r2 = -1
            r3 = r33
            if (r3 == r2) goto L223
            r2 = 558560310(0x214af436, float:6.8763473E-19)
            r9.P(r2)
            r8 = r30
            r2 = r8 & 7168(0x1c00, float:1.0045E-41)
            r4 = 2048(0x800, float:2.87E-42)
            if (r2 != r4) goto L1dc
            r7 = r1
            goto L1dd
        L1dc:
            r7 = r0
        L1dd:
            java.lang.Object r2 = r9.A()
            if (r7 != 0) goto L1eb
            z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r4) goto L1e8
            goto L1eb
        L1e8:
            r5 = r34
            goto L1f6
        L1eb:
            Vb.z0 r2 = new Vb.z0
            r4 = 1
            r5 = r34
            r2.<init>(r4, r5)
            r9.t(r2)
        L1f6:
            r14 = r2
            oi.a r14 = (p308oi.a) r14
            r9.Y(r0)
            r12 = 0
            r13 = 0
            r11 = 0
            r15 = 15
            r10 = r28
            O0.i r6 = K.U.c(r10, r11, r12, r13, r14, r15)
            r2 = 54
            b1.d r4 = p411u1.f.b(r3, r9, r2)
            z0.E1 r2 = Rb.n.f17009d
            java.lang.Object r2 = r9.y(r2)
            bc.a r2 = (p036bc.a) r2
            long r10 = r2.f35667z
            int r2 = r8 >> 9
            r2 = r2 & 112(0x70, float:1.57E-43)
            r7 = r10
            r11 = 0
            r5 = r35
            r10 = r2
            p446w0.R1.c(r4, r5, r6, r7, r9, r10, r11)
        L223:
            r9.Y(r0)
            r9.Y(r1)
        L229:
            z0.S0 r8 = r9.a0()
            if (r8 == 0) goto L242
            k8.z r0 = new k8.z
            r1 = r31
            r2 = r32
            r4 = r34
            r5 = r35
            r6 = r36
            r7 = r38
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.f85921d = r0
        L242:
            return
    }
}
