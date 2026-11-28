package com.apple.android.music.ui.modal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class D {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<S.A, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.ui.modal.b1 f50664a;

        public a(com.apple.android.music.ui.modal.b1 r1) {
                r0 = this;
                r0.<init>()
                r0.f50664a = r1
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(S.A r2, p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
                r1 = this;
                S.A r2 = (S.A) r2
                z0.n r3 = (p506z0.InterfaceC6988n) r3
                java.lang.Number r4 = (java.lang.Number) r4
                int r4 = r4.intValue()
                java.lang.String r0 = "$this$Card"
                kotlin.jvm.internal.l.g(r2, r0)
                r2 = r4 & 17
                r4 = 16
                if (r2 != r4) goto L20
                boolean r2 = r3.j()
                if (r2 != 0) goto L1c
                goto L20
            L1c:
                r3.I()
                goto L2a
            L20:
                com.apple.android.music.ui.modal.b1 r1 = r1.f50664a
                com.apple.android.music.ui.modal.X r1 = r1.f50852a
                if (r1 == 0) goto L2a
                r2 = 0
                com.apple.android.music.ui.modal.ContextMenuImageKt.a(r1, r3, r2)
            L2a:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    public static final void a(O0.i r26, java.util.List r27, com.apple.android.music.ui.modal.C4134y0 r28, com.apple.android.music.ui.modal.b1 r29, java.util.List r30, boolean r31, float r32, S.T0 r33, p308oi.a r34, p506z0.InterfaceC6988n r35, int r36) {
            r2 = r27
            r3 = r28
            r4 = r29
            r5 = r30
            r6 = r31
            r9 = r34
            java.lang.String r0 = "menuItems"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = -1595334130(0xffffffffa0e9220e, float:-3.949427E-19)
            r1 = r35
            z0.q r0 = r1.i(r0)
            r10 = r26
            boolean r1 = r0.O(r10)
            if (r1 == 0) goto L24
            r1 = 4
            goto L25
        L24:
            r1 = 2
        L25:
            r1 = r36 | r1
            boolean r8 = r0.C(r2)
            if (r8 == 0) goto L30
            r8 = 32
            goto L32
        L30:
            r8 = 16
        L32:
            r1 = r1 | r8
            boolean r8 = r0.C(r3)
            if (r8 == 0) goto L3c
            r8 = 256(0x100, float:3.59E-43)
            goto L3e
        L3c:
            r8 = 128(0x80, float:1.8E-43)
        L3e:
            r1 = r1 | r8
            boolean r8 = r0.C(r4)
            if (r8 == 0) goto L48
            r8 = 2048(0x800, float:2.87E-42)
            goto L4a
        L48:
            r8 = 1024(0x400, float:1.435E-42)
        L4a:
            r1 = r1 | r8
            boolean r8 = r0.C(r5)
            if (r8 == 0) goto L54
            r8 = 16384(0x4000, float:2.2959E-41)
            goto L56
        L54:
            r8 = 8192(0x2000, float:1.148E-41)
        L56:
            r1 = r1 | r8
            boolean r8 = r0.c(r6)
            r11 = 131072(0x20000, float:1.83671E-40)
            if (r8 == 0) goto L61
            r8 = r11
            goto L63
        L61:
            r8 = 65536(0x10000, float:9.1835E-41)
        L63:
            r1 = r1 | r8
            r8 = 14155776(0xd80000, float:1.9836467E-38)
            r1 = r1 | r8
            boolean r8 = r0.C(r9)
            if (r8 == 0) goto L70
            r8 = 67108864(0x4000000, float:1.5046328E-36)
            goto L72
        L70:
            r8 = 33554432(0x2000000, float:9.403955E-38)
        L72:
            r1 = r1 | r8
            r8 = 38347923(0x2492493, float:1.4777644E-37)
            r8 = r8 & r1
            r13 = 38347922(0x2492492, float:1.4777643E-37)
            if (r8 != r13) goto L8e
            boolean r8 = r0.j()
            if (r8 != 0) goto L83
            goto L8e
        L83:
            r0.I()
            r7 = r32
            r8 = r33
            r23 = r0
            goto L163
        L8e:
            r8 = 0
            float r13 = (float) r8
            float r14 = (float) r8
            S.T0 r15 = new S.T0
            r15.<init>(r14, r14, r14, r14)
            java.lang.Object[] r14 = new java.lang.Object[r8]
            r12 = -381889573(0xffffffffe93cd3db, float:-1.4267407E25)
            r0.P(r12)
            r12 = 458752(0x70000, float:6.42848E-40)
            r12 = r12 & r1
            if (r12 != r11) goto La5
            r11 = 1
            goto La6
        La5:
            r11 = r8
        La6:
            java.lang.Object r12 = r0.A()
            z0.n$a$a r7 = p506z0.InterfaceC6988n.a.f86081a
            if (r11 != 0) goto Lb0
            if (r12 != r7) goto Lb8
        Lb0:
            com.apple.android.music.ui.modal.A r12 = new com.apple.android.music.ui.modal.A
            r12.<init>(r6)
            r0.t(r12)
        Lb8:
            oi.a r12 = (p308oi.a) r12
            r0.Y(r8)
            java.lang.Object r11 = L0.d.d(r14, r12, r0, r8)
            z0.t0 r11 = (p506z0.InterfaceC7000t0) r11
            java.lang.Object r11 = r11.getValue()
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            r12 = 2
            w0.n4 r18 = p446w0.N2.f(r11, r0, r8, r12)
            r11 = -381866173(0xffffffffe93d2f43, float:-1.4294385E25)
            r0.P(r11)
            r11 = 234881024(0xe000000, float:1.5777218E-30)
            r11 = r11 & r1
            r12 = 67108864(0x4000000, float:1.5046328E-36)
            if (r11 != r12) goto Le1
            r11 = 1
            goto Le2
        Le1:
            r11 = r8
        Le2:
            java.lang.Object r12 = r0.A()
            if (r11 != 0) goto Lea
            if (r12 != r7) goto Lf3
        Lea:
            b9.a0 r12 = new b9.a0
            r11 = 1
            r12.<init>(r11, r9)
            r0.t(r12)
        Lf3:
            r19 = r12
            oi.a r19 = (p308oi.a) r19
            r0.Y(r8)
            r11 = -381877813(0xffffffffe93d01cb, float:-1.4280965E25)
            r0.P(r11)
            boolean r11 = r0.C(r3)
            java.lang.Object r12 = r0.A()
            if (r11 != 0) goto L10c
            if (r12 != r7) goto L116
        L10c:
            W.n r12 = new W.n
            r11 = 9
            r12.<init>(r3, r11)
            r0.t(r12)
        L116:
            r20 = r12
            oi.l r20 = (p308oi.l) r20
            r0.Y(r8)
            r11 = -381871087(0xffffffffe93d1c11, float:-1.428872E25)
            r0.P(r11)
            boolean r11 = r0.C(r2)
            java.lang.Object r12 = r0.A()
            if (r11 != 0) goto L12f
            if (r12 != r7) goto L138
        L12f:
            Ck.i0 r12 = new Ck.i0
            r7 = 5
            r12.<init>(r2, r7)
            r0.t(r12)
        L138:
            r21 = r12
            oi.l r21 = (p308oi.l) r21
            r0.Y(r8)
            com.apple.android.music.ui.modal.C r7 = new com.apple.android.music.ui.modal.C
            r7.<init>(r4, r5)
            r8 = -2098752298(0xffffffff82e794d6, float:-3.4027827E-37)
            r11 = 1
            H0.h r22 = H0.i.c(r8, r11, r7, r0)
            r1 = r1 & 14
            r1 = r1 | 432(0x1b0, float:6.05E-43)
            r11 = r15
            r15 = 0
            r17 = 0
            r12 = r13
            r13 = 0
            r25 = 56
            r23 = r0
            r24 = r1
            com.apple.android.music.ui.modal.C4132x0.a(r10, r11, r12, r13, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            r8 = r11
            r7 = r12
        L163:
            z0.S0 r11 = r23.a0()
            if (r11 == 0) goto L174
            com.apple.android.music.ui.modal.B r0 = new com.apple.android.music.ui.modal.B
            r1 = r26
            r10 = r36
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r11.f85921d = r0
        L174:
            return
    }

    public static final void b(O0.i r29, com.apple.android.music.ui.modal.b1 r30, p506z0.InterfaceC6988n r31, int r32) {
            r0 = r29
            r1 = r30
            r2 = r32
            r3 = 1
            r4 = 0
            r5 = 1548018383(0x5c44e2cf, float:2.216739E17)
            r6 = r31
            z0.q r12 = r6.i(r5)
            boolean r5 = r12.O(r0)
            r15 = 4
            if (r5 == 0) goto L1a
            r5 = r15
            goto L1b
        L1a:
            r5 = 2
        L1b:
            r5 = r5 | r2
            boolean r6 = r12.C(r1)
            if (r6 == 0) goto L25
            r6 = 32
            goto L27
        L25:
            r6 = 16
        L27:
            r5 = r5 | r6
            r5 = r5 & 19
            r6 = 18
            if (r5 != r6) goto L3a
            boolean r5 = r12.j()
            if (r5 != 0) goto L35
            goto L3a
        L35:
            r12.I()
            goto L179
        L3a:
            r5 = 1065353216(0x3f800000, float:1.0)
            O0.i r6 = S.C2062f1.e(r0, r5)
            r5 = 1620368502(0x6094dc76, float:8.5812625E19)
            r12.P(r5)
            boolean r5 = r12.C(r1)
            java.lang.Object r7 = r12.A()
            if (r5 != 0) goto L54
            z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
            if (r7 != r5) goto L5e
        L54:
            N5.P r7 = new N5.P
            r5 = 9
            r7.<init>(r1, r5)
            r12.t(r7)
        L5e:
            r10 = r7
            oi.a r10 = (p308oi.a) r10
            r12.Y(r4)
            r8 = 0
            r9 = 0
            r7 = 0
            r11 = 15
            O0.i r5 = K.U.c(r6, r7, r8, r9, r10, r11)
            S.e$k r6 = S.C2057e.f18731a
            float r6 = com.apple.android.music.ui.modal.H.f50684e
            S.e$j r6 = S.C2057e.g(r6)
            O0.e$b r7 = O0.c.a.f14349k
            r8 = 54
            S.a1 r6 = S.Y0.a(r6, r7, r12, r8)
            long r7 = r12.f86140T
            int r7 = java.lang.Long.hashCode(r7)
            z0.J0 r8 = r12.T()
            O0.i r5 = O0.h.c(r5, r12)
            o1.g$a r9 = p291o1.InterfaceC5563g.f66765I
            r9.getClass()
            o1.E$a r9 = p291o1.InterfaceC5563g.a.f66767b
            r12.G()
            boolean r10 = r12.f86139S
            if (r10 == 0) goto L9d
            r12.H(r9)
            goto La0
        L9d:
            r12.r()
        La0:
            o1.g$a$c r10 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r6, r10, r12)
            o1.g$a$e r6 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r8, r6, r12)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            o1.g$a$b r8 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r12, r7, r8)
            o1.g$a$a r7 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r12, r7)
            o1.g$a$d r11 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r5, r11, r12)
            long r17 = V0.C2558y.f23310h
            w0.N r16 = new w0.N
            r19 = r17
            r21 = r17
            r23 = r17
            r16.<init>(r17, r19, r21, r23)
            z0.E1 r5 = Rb.n.f17011f
            java.lang.Object r5 = r12.y(r5)
            bc.f r5 = (p036bc.f) r5
            a0.g r5 = r5.f35682g
            com.apple.android.music.ui.modal.D$a r13 = new com.apple.android.music.ui.modal.D$a
            r13.<init>(r1)
            r14 = -1394403527(0xfffffffface31739, float:-6.4543063E-12)
            H0.h r13 = H0.i.c(r14, r3, r13, r12)
            r14 = r9
            r9 = 0
            r17 = r10
            r10 = 0
            r18 = r6
            r6 = 0
            r19 = r11
            r11 = r13
            r13 = 196608(0x30000, float:2.75506E-40)
            r20 = r14
            r14 = 25
            r27 = r7
            r26 = r8
            r8 = r16
            r3 = r17
            r25 = r18
            r28 = r19
            r7 = r5
            r5 = r20
            p446w0.T.a(r6, r7, r8, r9, r10, r11, r12, r13, r14)
            O0.i$a r6 = O0.i.a.f14365a
            float r7 = com.apple.android.music.ui.modal.H.f50683d
            O0.i r6 = S.C2062f1.f(r6, r7)
            float r7 = (float) r15
            S.e$j r8 = new S.e$j
            S.d r9 = new S.d
            r9.<init>(r4, r4)
            r8.<init>(r7, r4, r9)
            O0.e$a r7 = O0.c.a.f14350m
            r9 = 6
            S.z r7 = S.C2099x.a(r8, r7, r12, r9)
            long r8 = r12.f86140T
            int r8 = java.lang.Long.hashCode(r8)
            z0.J0 r9 = r12.T()
            O0.i r6 = O0.h.c(r6, r12)
            r12.G()
            boolean r10 = r12.f86139S
            if (r10 == 0) goto L136
            r12.H(r5)
            goto L139
        L136:
            r12.r()
        L139:
            p506z0.H1.c(r7, r3, r12)
            r3 = r25
            p506z0.H1.c(r9, r3, r12)
            r3 = r26
            r5 = r27
            J3.C1366x.f(r8, r12, r3, r12, r5)
            r3 = r28
            p506z0.H1.c(r6, r3, r12)
            r3 = -1881893661(0xffffffff8fd494e3, float:-2.0962163E-29)
            r12.P(r3)
            com.apple.android.music.ui.modal.c0 r3 = r1.f50853b
            if (r3 == 0) goto L15a
            com.apple.android.music.ui.modal.C4089b0.a(r3, r12, r4)
        L15a:
            r12.Y(r4)
            r3 = -1881888508(0xffffffff8fd4a904, float:-2.0969916E-29)
            r12.P(r3)
            com.apple.android.music.ui.modal.c0 r3 = r1.f50855d
            if (r3 == 0) goto L175
            java.lang.String r5 = r3.f50868b
            if (r5 == 0) goto L175
            int r5 = r5.length()
            if (r5 != 0) goto L172
            goto L175
        L172:
            com.apple.android.music.ui.modal.C4089b0.a(r3, r12, r4)
        L175:
            r3 = 1
            F9.k.g(r12, r4, r3, r3)
        L179:
            z0.S0 r4 = r12.a0()
            if (r4 == 0) goto L186
            com.apple.android.music.player2.O r5 = new com.apple.android.music.player2.O
            r5.<init>(r2, r3, r0, r1)
            r4.f85921d = r5
        L186:
            return
    }

    public static final void c(com.apple.android.music.ui.modal.X r11, p506z0.InterfaceC6988n r12, int r13) {
            java.lang.String r0 = "imageState"
            kotlin.jvm.internal.l.g(r11, r0)
            r0 = 927778457(0x374cc699, float:1.2205587E-5)
            z0.q r8 = r12.i(r0)
            boolean r12 = r8.C(r11)
            r0 = 2
            if (r12 == 0) goto L15
            r12 = 4
            goto L16
        L15:
            r12 = r0
        L16:
            r12 = r12 | r13
            r12 = r12 & 3
            if (r12 != r0) goto L26
            boolean r12 = r8.j()
            if (r12 != 0) goto L22
            goto L26
        L22:
            r8.I()
            goto L99
        L26:
            java.io.File r12 = r11.f50811c
            if (r12 == 0) goto L99
            O0.i$a r0 = O0.i.a.f14365a
            r1 = 1065353216(0x3f800000, float:1.0)
            O0.i r1 = S.C2062f1.e(r0, r1)
            float r2 = com.apple.android.music.ui.modal.H.f50692n
            O0.i r1 = S.C2062f1.f(r1, r2)
            O0.e r2 = O0.c.a.f14343e
            r3 = 0
            m1.a0 r2 = S.C2076l.d(r2, r3)
            long r3 = r8.f86140T
            int r3 = java.lang.Long.hashCode(r3)
            z0.J0 r4 = r8.T()
            O0.i r1 = O0.h.c(r1, r8)
            o1.g$a r5 = p291o1.InterfaceC5563g.f66765I
            r5.getClass()
            o1.E$a r5 = p291o1.InterfaceC5563g.a.f66767b
            r8.G()
            boolean r6 = r8.f86139S
            if (r6 == 0) goto L5f
            r8.H(r5)
            goto L62
        L5f:
            r8.r()
        L62:
            o1.g$a$c r5 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r2, r5, r8)
            o1.g$a$e r2 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r4, r2, r8)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            o1.g$a$b r3 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r8, r2, r3)
            o1.g$a$a r2 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r8, r2)
            o1.g$a$d r2 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r1, r2, r8)
            float r1 = com.apple.android.music.ui.modal.H.f50693o
            O0.i r3 = S.O0.f(r0, r1)
            Y5.b r1 = Y5.s.a(r12, r8)
            r6 = 0
            r7 = 0
            r2 = 0
            r4 = 0
            r5 = 0
            r9 = 432(0x1b0, float:6.05E-43)
            r10 = 120(0x78, float:1.68E-43)
            K.A0.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r12 = 1
            r8.Y(r12)
        L99:
            z0.S0 r12 = r8.a0()
            if (r12 == 0) goto La6
            a7.b r0 = new a7.b
            r0.<init>(r11, r13)
            r12.f85921d = r0
        La6:
            return
    }
}
