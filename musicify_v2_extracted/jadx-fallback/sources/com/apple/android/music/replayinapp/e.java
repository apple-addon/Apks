package com.apple.android.music.replayinapp;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<S.InterfaceC2050b1, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f48513a;

        public a(com.apple.android.music.mediaapi.models.MediaEntity r1) {
                r0 = this;
                r0.<init>()
                r0.f48513a = r1
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(S.InterfaceC2050b1 r27, p506z0.InterfaceC6988n r28, java.lang.Integer r29) {
                r26 = this;
                r0 = r27
                S.b1 r0 = (S.InterfaceC2050b1) r0
                r6 = r28
                z0.n r6 = (p506z0.InterfaceC6988n) r6
                r1 = r29
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                java.lang.String r2 = "$this$Button"
                kotlin.jvm.internal.l.g(r0, r2)
                r0 = r1 & 17
                r1 = 16
                if (r0 != r1) goto L27
                boolean r0 = r6.j()
                if (r0 != 0) goto L22
                goto L27
            L22:
                r6.I()
                goto L11a
            L27:
                O0.e$b r0 = O0.c.a.f14349k
                O0.i$a r1 = O0.i.a.f14365a
                S.e$k r2 = S.C2057e.f18731a
                r3 = 48
                S.a1 r0 = S.Y0.a(r2, r0, r6, r3)
                long r2 = r6.m()
                int r2 = java.lang.Long.hashCode(r2)
                z0.J0 r3 = r6.q()
                O0.i r1 = O0.h.c(r1, r6)
                o1.g$a r4 = p291o1.InterfaceC5563g.f66765I
                r4.getClass()
                o1.E$a r4 = p291o1.InterfaceC5563g.a.f66767b
                z0.c r5 = r6.k()
                r7 = 0
                if (r5 == 0) goto L11d
                r6.G()
                boolean r5 = r6.g()
                if (r5 == 0) goto L5e
                r6.H(r4)
                goto L61
            L5e:
                r6.r()
            L61:
                o1.g$a$c r4 = p291o1.InterfaceC5563g.a.f66771f
                p506z0.H1.c(r0, r4, r6)
                o1.g$a$e r0 = p291o1.InterfaceC5563g.a.f66770e
                p506z0.H1.c(r3, r0, r6)
                java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
                o1.g$a$b r2 = p291o1.InterfaceC5563g.a.f66772g
                p506z0.H1.a(r6, r0, r2)
                o1.g$a$a r0 = p291o1.InterfaceC5563g.a.f66773h
                p506z0.H1.b(r6, r0)
                o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
                p506z0.H1.c(r1, r0, r6)
                r0 = r26
                com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.f48513a
                com.apple.android.music.mediaapi.models.internals.Attributes r1 = r0.getAttributes()
                if (r1 == 0) goto L8d
                java.lang.Integer r1 = r1.getYear()
                goto L8e
            L8d:
                r1 = r7
            L8e:
                com.apple.android.music.mediaapi.models.internals.Attributes r2 = r0.getAttributes()
                if (r2 == 0) goto L99
                java.lang.String r2 = r2.getPeriod()
                goto L9a
            L99:
                r2 = r7
            L9a:
                java.lang.String r3 = "all-time"
                boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
                if (r2 == 0) goto La8
                java.lang.String r7 = r0.getTitle()
            La6:
                r1 = r7
                goto Lb3
            La8:
                if (r1 == 0) goto La6
                int r0 = r1.intValue()
                java.lang.String r7 = com.apple.android.music.utils.C4153i.p(r0)
                goto La6
            Lb3:
                r0 = -1392837565(0xffffffffacfafc43, float:-7.133434E-12)
                r6.P(r0)
                if (r1 == 0) goto Lf7
                z0.E1 r0 = Rb.n.f17010e
                java.lang.Object r0 = r6.y(r0)
                bc.g r0 = (p036bc.g) r0
                g8.a r0 = r0.l
                z1.X r21 = r0.d(r6)
                z0.E1 r0 = Rb.n.f17009d
                java.lang.Object r0 = r6.y(r0)
                bc.a r0 = (p036bc.a) r0
                long r3 = r0.f35667z
                r24 = 0
                r25 = 131066(0x1fffa, float:1.83663E-40)
                r2 = 0
                r22 = r6
                r5 = 0
                r7 = 0
                r8 = 0
                r9 = 0
                r10 = 0
                r12 = 0
                r13 = 0
                r14 = 0
                r16 = 0
                r17 = 0
                r18 = 0
                r19 = 0
                r20 = 0
                r23 = 0
                p446w0.S5.b(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
                r6 = r22
            Lf7:
                r6.J()
                r0 = 2131231946(0x7f0804ca, float:1.8079987E38)
                r1 = 54
                b1.d r1 = p411u1.f.b(r0, r6, r1)
                z0.E1 r0 = Rb.n.f17009d
                java.lang.Object r0 = r6.y(r0)
                bc.a r0 = (p036bc.a) r0
                long r4 = r0.f35667z
                r7 = 48
                r8 = 4
                r2 = 0
                r3 = 0
                p446w0.R1.c(r1, r2, r3, r4, r6, r7, r8)
                r22 = r6
                r22.u()
            L11a:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
            L11d:
                Nj.K.g()
                throw r7
        }
    }

    public static final void a(com.apple.android.music.replayinapp.s.d r53, com.apple.android.music.mediaapi.models.MediaEntity r54, p308oi.l r55, p308oi.l r56, p506z0.InterfaceC6988n r57, int r58) {
            r1 = r53
            r2 = r54
            r3 = r55
            r4 = r56
            java.lang.String r0 = "yearSelectorUiState"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "selectedYear"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "onYearSelected"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = -160662838(0xfffffffff66c7aca, float:-1.19909425E33)
            r5 = r57
            z0.q r0 = r5.i(r0)
            boolean r5 = r0.C(r1)
            if (r5 == 0) goto L28
            r5 = 4
            goto L29
        L28:
            r5 = 2
        L29:
            r5 = r58 | r5
            boolean r7 = r0.C(r2)
            if (r7 == 0) goto L34
            r7 = 32
            goto L36
        L34:
            r7 = 16
        L36:
            r5 = r5 | r7
            boolean r7 = r0.C(r3)
            if (r7 == 0) goto L40
            r7 = 256(0x100, float:3.59E-43)
            goto L42
        L40:
            r7 = 128(0x80, float:1.8E-43)
        L42:
            r5 = r5 | r7
            boolean r7 = r0.C(r4)
            r8 = 2048(0x800, float:2.87E-42)
            if (r7 == 0) goto L4d
            r7 = r8
            goto L4f
        L4d:
            r7 = 1024(0x400, float:1.435E-42)
        L4f:
            r5 = r5 | r7
            r7 = r5 & 1171(0x493, float:1.641E-42)
            r9 = 1170(0x492, float:1.64E-42)
            if (r7 != r9) goto L64
            boolean r7 = r0.j()
            if (r7 != 0) goto L5d
            goto L64
        L5d:
            r0.I()
            r5 = r0
            r4 = r1
            goto L283
        L64:
            r7 = -81918568(0xfffffffffb1e0598, float:-8.2049636E35)
            r0.P(r7)
            java.lang.Object r7 = r0.A()
            z0.n$a$a r9 = p506z0.InterfaceC6988n.a.f86081a
            if (r7 != r9) goto L7b
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            z0.C0 r7 = C4.f.h(r7)
            r0.t(r7)
        L7b:
            z0.t0 r7 = (p506z0.InterfaceC7000t0) r7
            r10 = 0
            r0.Y(r10)
            O0.i$a r11 = O0.i.a.f14365a
            r12 = -81915041(0xfffffffffb1e135f, float:-8.207758E35)
            r0.P(r12)
            r12 = r5 & 7168(0x1c00, float:1.0045E-41)
            if (r12 != r8) goto L8f
            r8 = 1
            goto L90
        L8f:
            r8 = r10
        L90:
            java.lang.Object r12 = r0.A()
            if (r8 != 0) goto L98
            if (r12 != r9) goto La2
        L98:
            M0.s r12 = new M0.s
            r8 = 13
            r12.<init>(r4, r8)
            r0.t(r12)
        La2:
            oi.l r12 = (p308oi.l) r12
            r0.Y(r10)
            O0.i r14 = p252m1.C5460n0.a(r11, r12)
            z0.E1 r8 = Rb.n.f17008c
            java.lang.Object r12 = r0.y(r8)
            bc.l r12 = (p036bc.l) r12
            float r15 = r12.f35817b
            java.lang.Object r8 = r0.y(r8)
            bc.l r8 = (p036bc.l) r8
            float r8 = r8.f35817b
            float r18 = p456wa.P.f81969d
            r19 = 2
            r16 = 0
            r17 = r8
            O0.i r8 = S.O0.j(r14, r15, r16, r17, r18, r19)
            O0.e$b r12 = O0.c.a.l
            S.e$k r14 = S.C2057e.f18731a
            r15 = 48
            S.a1 r12 = S.Y0.a(r14, r12, r0, r15)
            r14 = r7
            long r6 = r0.f86140T
            int r6 = java.lang.Long.hashCode(r6)
            z0.J0 r7 = r0.T()
            O0.i r8 = O0.h.c(r8, r0)
            o1.g$a r16 = p291o1.InterfaceC5563g.f66765I
            r16.getClass()
            r16 = r9
            o1.E$a r9 = p291o1.InterfaceC5563g.a.f66767b
            r0.G()
            boolean r10 = r0.f86139S
            if (r10 == 0) goto Lf6
            r0.H(r9)
            goto Lf9
        Lf6:
            r0.r()
        Lf9:
            o1.g$a$c r10 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r12, r10, r0)
            o1.g$a$e r12 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r7, r12, r0)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            o1.g$a$b r7 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r0, r6, r7)
            o1.g$a$a r6 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r0, r6)
            r18 = r9
            o1.g$a$d r9 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r8, r9, r0)
            r8 = 1065353216(0x3f800000, float:1.0)
            r20 = r14
            double r13 = (double) r8
            r21 = 0
            int r13 = (r13 > r21 ? 1 : (r13 == r21 ? 0 : -1))
            if (r13 <= 0) goto L125
        L123:
            r13 = r6
            goto L12b
        L125:
            java.lang.String r13 = "invalid weight; must be greater than zero"
            T.a.a(r13)
            goto L123
        L12b:
            S.x0 r6 = new S.x0
            r14 = 1
            r6.<init>(r8, r14)
            r8 = 2132019341(0x7f14088d, float:1.9677014E38)
            java.lang.String r8 = O1.q.s(r0, r8)
            z0.E1 r14 = Rb.n.f17010e
            java.lang.Object r14 = r0.y(r14)
            bc.g r14 = (p036bc.g) r14
            g8.a r14 = r14.f35699b
            z1.X r25 = r14.d(r0)
            z0.E1 r14 = Rb.n.f17009d
            java.lang.Object r21 = r0.y(r14)
            r15 = r21
            bc.a r15 = (p036bc.a) r15
            r21 = r5
            long r4 = r15.f35667z
            r24 = 0
            r27 = 0
            r23 = r9
            r15 = r10
            r9 = 0
            r26 = r11
            r11 = 0
            r28 = r12
            r12 = 0
            r29 = r13
            r13 = 0
            r31 = r14
            r30 = r15
            r14 = 0
            r32 = r16
            r16 = 0
            r33 = 0
            r17 = 0
            r35 = r18
            r34 = 1
            r18 = 0
            r36 = r20
            r20 = 0
            r37 = r21
            r21 = 0
            r38 = 48
            r22 = 0
            r39 = r23
            r23 = 0
            r40 = r28
            r28 = 0
            r41 = r29
            r29 = 131064(0x1fff8, float:1.8366E-40)
            r47 = r7
            r42 = r26
            r45 = r30
            r50 = r31
            r1 = r33
            r44 = r35
            r49 = r39
            r46 = r40
            r48 = r41
            r26 = r0
            r0 = r36
            r51 = r4
            r5 = r8
            r7 = r51
            r4 = r32
            p446w0.S5.b(r5, r6, r7, r9, r11, r12, r13, r14, r16, r17, r18, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29)
            r5 = r26
            O0.e r6 = O0.c.a.f14339a
            m1.a0 r6 = S.C2076l.d(r6, r1)
            long r7 = r5.f86140T
            int r7 = java.lang.Long.hashCode(r7)
            z0.J0 r8 = r5.T()
            r9 = r42
            O0.i r10 = O0.h.c(r9, r5)
            r5.G()
            boolean r11 = r5.f86139S
            if (r11 == 0) goto L1da
            r11 = r44
            r5.H(r11)
        L1d7:
            r15 = r45
            goto L1de
        L1da:
            r5.r()
            goto L1d7
        L1de:
            p506z0.H1.c(r6, r15, r5)
            r6 = r46
            p506z0.H1.c(r8, r6, r5)
            r6 = r47
            r13 = r48
            J3.C1366x.f(r7, r5, r6, r5, r13)
            r6 = r49
            p506z0.H1.c(r10, r6, r5)
            r6 = -1534209819(0xffffffffa48dd0e5, float:-6.1502884E-17)
            r5.P(r6)
            java.lang.Object r6 = r5.A()
            if (r6 != r4) goto L207
            w7.n r6 = new w7.n
            r7 = 1
            r6.<init>(r0, r7)
            r5.t(r6)
        L207:
            oi.a r6 = (p308oi.a) r6
            r5.Y(r1)
            int r7 = r37 >> 3
            r7 = r7 & 14
            r7 = r7 | 48
            b(r2, r6, r5, r7)
            float r6 = p456wa.P.f81966a
            r7 = 0
            r8 = 2
            O0.i r6 = S.C2062f1.t(r9, r6, r7, r8)
            r7 = r50
            java.lang.Object r7 = r5.y(r7)
            bc.a r7 = (p036bc.a) r7
            long r7 = r7.f35659q
            V0.a0$a r9 = V0.a0.f23213a
            O0.i r7 = K.C1565w.b(r6, r7, r9)
            java.lang.Object r6 = r0.getValue()
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            r8 = -1534198738(0xffffffffa48dfc2e, float:-6.157621E-17)
            r5.P(r8)
            java.lang.Object r8 = r5.A()
            if (r8 != r4) goto L24c
            b0.K r8 = new b0.K
            r4 = 2
            r8.<init>(r0, r4)
            r5.t(r8)
        L24c:
            oi.a r8 = (p308oi.a) r8
            r5.Y(r1)
            com.apple.android.music.replayinapp.d r1 = new com.apple.android.music.replayinapp.d
            r4 = r53
            r1.<init>(r4, r3, r0)
            r0 = 947892251(0x387fb01b, float:6.096075E-5)
            r9 = 1
            H0.h r17 = H0.i.c(r0, r9, r1, r5)
            r16 = 0
            r19 = 48
            r26 = r5
            r5 = r6
            r6 = r8
            r43 = r9
            r8 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r15 = 0
            r20 = 2040(0x7f8, float:2.859E-42)
            r18 = r26
            r0 = r43
            p446w0.r.a(r5, r6, r7, r8, r10, r11, r12, r13, r15, r16, r17, r18, r19, r20)
            r5 = r18
            r5.Y(r0)
            r5.Y(r0)
        L283:
            z0.S0 r6 = r5.a0()
            if (r6 == 0) goto L295
            wa.N r0 = new wa.N
            r5 = r58
            r1 = r4
            r4 = r56
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f85921d = r0
        L295:
            return
    }

    public static final void b(com.apple.android.music.mediaapi.models.MediaEntity r16, p308oi.a<kotlin.Unit> r17, p506z0.InterfaceC6988n r18, int r19) {
            r0 = r16
            r1 = r17
            r14 = r19
            r15 = 3
            r2 = 1185834926(0x46ae67ae, float:22323.84)
            r3 = r18
            z0.q r11 = r3.i(r2)
            r2 = r14 & 6
            if (r2 != 0) goto L1f
            boolean r2 = r11.C(r0)
            if (r2 == 0) goto L1c
            r2 = 4
            goto L1d
        L1c:
            r2 = 2
        L1d:
            r2 = r2 | r14
            goto L20
        L1f:
            r2 = r14
        L20:
            r3 = r14 & 48
            if (r3 != 0) goto L30
            boolean r3 = r11.C(r1)
            if (r3 == 0) goto L2d
            r3 = 32
            goto L2f
        L2d:
            r3 = 16
        L2f:
            r2 = r2 | r3
        L30:
            r3 = r2 & 19
            r4 = 18
            if (r3 != r4) goto L41
            boolean r3 = r11.j()
            if (r3 != 0) goto L3d
            goto L41
        L3d:
            r11.I()
            goto L93
        L41:
            O0.i$a r3 = O0.i.a.f14365a
            float r4 = p456wa.P.f81968c
            O0.i r13 = S.C2062f1.f(r3, r4)
            S.T0 r3 = p446w0.C.f78010a
            z0.E1 r3 = Rb.n.f17009d
            java.lang.Object r3 = r11.y(r3)
            bc.a r3 = (p036bc.a) r3
            long r3 = r3.f35665x
            r7 = 0
            r9 = 0
            r5 = 0
            r12 = 14
            w0.B r5 = p446w0.C.a(r3, r5, r7, r9, r11, r12)
            z0.E1 r3 = Rb.n.f17011f
            java.lang.Object r3 = r11.y(r3)
            bc.f r3 = (p036bc.f) r3
            a0.g r4 = r3.f35684i
            float r3 = p456wa.P.f81967b
            r6 = 10
            r7 = 0
            S.T0 r8 = S.O0.b(r3, r7, r3, r7, r6)
            com.apple.android.music.replayinapp.e$a r3 = new com.apple.android.music.replayinapp.e$a
            r3.<init>(r0)
            r6 = -1180206658(0xffffffffb9a779be, float:-3.1943427E-4)
            r7 = 1
            H0.h r10 = H0.i.c(r6, r7, r3, r11)
            int r2 = r2 >> r15
            r2 = r2 & 14
            r3 = 817889328(0x30c00030, float:1.3969892E-9)
            r12 = r2 | r3
            r7 = 0
            r9 = 0
            r3 = 0
            r6 = 0
            r2 = r13
            r13 = 356(0x164, float:4.99E-43)
            p446w0.L.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
        L93:
            z0.S0 r2 = r11.a0()
            if (r2 == 0) goto La0
            la.r r3 = new la.r
            r3.<init>(r14, r15, r0, r1)
            r2.f85921d = r3
        La0:
            return
    }
}
