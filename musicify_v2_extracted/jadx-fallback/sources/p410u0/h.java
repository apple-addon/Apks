package p410u0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f76358a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p003a0.g f76359b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f76360c = 0.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f76361d = 0.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f76362e = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f76363f = 0.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float f76364g = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final I.R0<java.lang.Float> f76365h = null;

    static {
            r0 = 40
            float r0 = (float) r0
            p410u0.h.f76358a = r0
            a0.g r0 = p003a0.h.f28635a
            p410u0.h.f76359b = r0
            r0 = 4620130267728707584(0x401e000000000000, double:7.5)
            float r0 = (float) r0
            p410u0.h.f76360c = r0
            r0 = 4612811918334230528(0x4004000000000000, double:2.5)
            float r0 = (float) r0
            p410u0.h.f76361d = r0
            r0 = 10
            float r0 = (float) r0
            p410u0.h.f76362e = r0
            r0 = 5
            float r0 = (float) r0
            p410u0.h.f76363f = r0
            r0 = 6
            float r0 = (float) r0
            p410u0.h.f76364g = r0
            I.C r0 = I.D.f6597d
            r1 = 300(0x12c, float:4.2E-43)
            r2 = 0
            r3 = 2
            I.R0 r0 = I.C1251m.f(r1, r2, r0, r3)
            p410u0.h.f76365h = r0
            return
    }

    public static final void a(p410u0.m r16, long r17, O0.i r19, p506z0.InterfaceC6988n r20, int r21) {
            r1 = r16
            r0 = -486016981(0xffffffffe307f82b, float:-2.5081928E21)
            r2 = r20
            z0.q r5 = r2.i(r0)
            boolean r0 = r5.C(r1)
            if (r0 == 0) goto L13
            r0 = 4
            goto L14
        L13:
            r0 = 2
        L14:
            r0 = r21 | r0
            r8 = r17
            boolean r2 = r5.f(r8)
            r10 = 32
            if (r2 == 0) goto L22
            r2 = r10
            goto L24
        L22:
            r2 = 16
        L24:
            r0 = r0 | r2
            r2 = r0 & 147(0x93, float:2.06E-43)
            r3 = 146(0x92, float:2.05E-43)
            r11 = 1
            r12 = 0
            if (r2 == r3) goto L2f
            r2 = r11
            goto L30
        L2f:
            r2 = r12
        L30:
            r3 = r0 & 1
            boolean r2 = r5.s(r3, r2)
            if (r2 == 0) goto Lc6
            java.lang.Object r2 = r5.A()
            z0.n$a$a r13 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r13) goto L4a
            V0.k r2 = V0.C2547m.a()
            r2.y(r11)
            r5.t(r2)
        L4a:
            r14 = r2
            V0.X r14 = (V0.X) r14
            boolean r2 = r5.O(r1)
            java.lang.Object r3 = r5.A()
            if (r2 != 0) goto L59
            if (r3 != r13) goto L67
        L59:
            O4.A r2 = new O4.A
            r3 = 8
            r2.<init>(r1, r3)
            z0.M r3 = C4.f.f(r2)
            r5.t(r3)
        L67:
            z0.D1 r3 = (p506z0.D1) r3
            java.lang.Object r2 = r3.getValue()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            I.R0<java.lang.Float> r3 = p410u0.h.f76365h
            r4 = 0
            r6 = 48
            r7 = 28
            z0.D1 r2 = I.C1239g.b(r2, r3, r4, r5, r6, r7)
            r6 = r5
            java.lang.Object r3 = r6.A()
            if (r3 != r13) goto L8f
            I.U0 r3 = new I.U0
            r4 = 8
            r3.<init>(r4)
            r6.t(r3)
        L8f:
            oi.l r3 = (p308oi.l) r3
            r7 = r19
            O0.i r15 = p447w1.v.b(r7, r12, r3)
            boolean r3 = r6.C(r1)
            boolean r4 = r6.O(r2)
            r3 = r3 | r4
            r0 = r0 & 112(0x70, float:1.57E-43)
            if (r0 != r10) goto La5
            goto La6
        La5:
            r11 = r12
        La6:
            r0 = r3 | r11
            boolean r3 = r6.C(r14)
            r0 = r0 | r3
            java.lang.Object r3 = r6.A()
            if (r0 != 0) goto Lb5
            if (r3 != r13) goto Lc0
        Lb5:
            u0.f r0 = new u0.f
            r3 = r8
            r5 = r14
            r0.<init>(r1, r2, r3, r5)
            r6.t(r0)
            r3 = r0
        Lc0:
            oi.l r3 = (p308oi.l) r3
            H1.n.c(r15, r3, r6, r12)
            goto Lcc
        Lc6:
            r7 = r19
            r6 = r5
            r6.I()
        Lcc:
            z0.S0 r6 = r6.a0()
            if (r6 == 0) goto Le0
            u0.g r0 = new u0.g
            r1 = r16
            r2 = r17
            r5 = r21
            r4 = r7
            r0.<init>(r1, r2, r4, r5)
            r6.f85921d = r0
        Le0:
            return
    }

    public static final void b(boolean r25, p410u0.m r26, O0.i r27, long r28, long r30, p506z0.InterfaceC6988n r32, int r33) {
            r1 = r25
            r2 = r26
            r3 = r27
            r0 = 308716636(0x1266a45c, float:7.277779E-28)
            r4 = r32
            z0.q r8 = r4.i(r0)
            boolean r0 = r8.c(r1)
            r4 = 4
            if (r0 == 0) goto L18
            r0 = r4
            goto L19
        L18:
            r0 = 2
        L19:
            r0 = r33 | r0
            boolean r5 = r8.C(r2)
            if (r5 == 0) goto L24
            r5 = 32
            goto L26
        L24:
            r5 = 16
        L26:
            r0 = r0 | r5
            boolean r5 = r8.O(r3)
            if (r5 == 0) goto L30
            r5 = 256(0x100, float:3.59E-43)
            goto L32
        L30:
            r5 = 128(0x80, float:1.8E-43)
        L32:
            r0 = r0 | r5
            r5 = 205824(0x32400, float:2.88421E-40)
            r0 = r0 | r5
            r5 = 74899(0x12493, float:1.04956E-40)
            r5 = r5 & r0
            r6 = 74898(0x12492, float:1.04954E-40)
            r10 = 0
            if (r5 == r6) goto L43
            r5 = 1
            goto L44
        L43:
            r5 = r10
        L44:
            r6 = r0 & 1
            boolean r5 = r8.s(r6, r5)
            if (r5 == 0) goto L195
            r8.z0()
            r5 = r33 & 1
            r6 = -64513(0xffffffffffff03ff, float:NaN)
            if (r5 == 0) goto L66
            boolean r5 = r8.g0()
            if (r5 == 0) goto L5d
            goto L66
        L5d:
            r8.I()
            r0 = r0 & r6
            r5 = r28
            r13 = r30
            goto L79
        L66:
            z0.E1 r5 = p331q0.C5777p.f69253a
            java.lang.Object r5 = r8.y(r5)
            q0.o r5 = (p331q0.C5775o) r5
            long r13 = r5.c()
            long r15 = p331q0.C5777p.a(r13, r8)
            r0 = r0 & r6
            r5 = r13
            r13 = r15
        L79:
            r8.Z()
            r0 = r0 & 14
            if (r0 != r4) goto L82
            r4 = 1
            goto L83
        L82:
            r4 = r10
        L83:
            boolean r7 = r8.O(r2)
            r4 = r4 | r7
            java.lang.Object r7 = r8.A()
            if (r4 != 0) goto L92
            z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
            if (r7 != r4) goto L9e
        L92:
            u0.c r4 = new u0.c
            r4.<init>(r2, r1)
            z0.M r7 = C4.f.f(r4)
            r8.t(r7)
        L9e:
            r11 = r7
            z0.D1 r11 = (p506z0.D1) r11
            z0.E1 r4 = p331q0.Q.f68998a
            java.lang.Object r4 = r8.y(r4)
            q0.P r4 = (p331q0.P) r4
            r15 = 0
            if (r4 != 0) goto Lbb
            r4 = 1453038224(0x569b9a90, float:8.554407E13)
            r8.P(r4)
            r8.Y(r10)
            r16 = r5
            r28 = r13
            r4 = r15
            goto Ld5
        Lbb:
            r7 = 323966865(0x134f5791, float:2.6170247E-27)
            r8.P(r7)
            r9 = 48
            float r7 = p410u0.h.f76364g
            r28 = r13
            long r12 = r4.a(r5, r7, r8, r9)
            r16 = r5
            r8.Y(r10)
            V0.y r4 = new V0.y
            r4.<init>(r12)
        Ld5:
            if (r4 == 0) goto Lda
            long r5 = r4.f23313a
            goto Ldc
        Lda:
            r5 = r16
        Ldc:
            float r4 = p410u0.h.f76358a
            O0.i r4 = S.C2062f1.n(r3, r4)
            I.X0 r7 = new I.X0
            r9 = 5
            r7.<init>(r9)
            O0.i r4 = S0.l.c(r4, r7)
            U5.N r7 = new U5.N
            r9 = 7
            r7.<init>(r2, r9)
            O0.i r18 = V0.L.a(r4, r7)
            java.lang.Object r4 = r11.getValue()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L107
            float r4 = p410u0.h.f76364g
        L104:
            r19 = r4
            goto L109
        L107:
            float r4 = (float) r10
            goto L104
        L109:
            r21 = 1
            r22 = 0
            a0.g r20 = p410u0.h.f76359b
            r24 = 24
            O0.i r4 = S0.w.a(r18, r19, r20, r21, r22, r24)
            r7 = r20
            O0.i r4 = K.C1565w.b(r4, r5, r7)
            O0.e r5 = O0.c.a.f14339a
            m1.a0 r5 = S.C2076l.d(r5, r10)
            int r6 = r8.K()
            z0.J0 r7 = r8.T()
            O0.i r4 = O0.h.c(r4, r8)
            o1.g$a r9 = p291o1.InterfaceC5563g.f66765I
            r9.getClass()
            o1.E$a r9 = p291o1.InterfaceC5563g.a.f66767b
            r8.G()
            boolean r11 = r8.f86139S
            if (r11 == 0) goto L13f
            r8.H(r9)
            goto L142
        L13f:
            r8.r()
        L142:
            o1.g$a$c r9 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r5, r9, r8)
            o1.g$a$e r5 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r7, r5, r8)
            o1.g$a$b r5 = p291o1.InterfaceC5563g.a.f66772g
            boolean r7 = r8.f86139S
            if (r7 != 0) goto L160
            java.lang.Object r7 = r8.A()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r6)
            boolean r7 = kotlin.jvm.internal.l.c(r7, r9)
            if (r7 != 0) goto L163
        L160:
            F9.b.b(r6, r8, r6, r5)
        L163:
            o1.g$a$d r5 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r4, r5, r8)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r1)
            r5 = 100
            r6 = 6
            I.R0 r6 = I.C1251m.f(r5, r10, r15, r6)
            u0.d r5 = new u0.d
            r12 = r28
            r5.<init>(r12, r2)
            r7 = 1853731063(0x6e7db0f7, float:1.9628411E28)
            r14 = 1
            H0.h r5 = H0.i.c(r7, r14, r5, r8)
            r10 = r0 | 24960(0x6180, float:3.4976E-41)
            r9 = r8
            r8 = r5
            r5 = 0
            r7 = 0
            r11 = 10
            H.C1174l0.b(r4, r5, r6, r7, r8, r9, r10, r11)
            r8 = r9
            r8.Y(r14)
            r6 = r12
            r4 = r16
            goto L19c
        L195:
            r8.I()
            r4 = r28
            r6 = r30
        L19c:
            z0.S0 r9 = r8.a0()
            if (r9 == 0) goto L1ab
            u0.e r0 = new u0.e
            r8 = r33
            r0.<init>(r1, r2, r3, r4, r6, r8)
            r9.f85921d = r0
        L1ab:
            return
    }

    public static final void c(X0.e r12, V0.X r13, U0.d r14, long r15, float r17, p410u0.a r18) {
            r3 = r18
            r13.reset()
            r4 = 0
            r13.J(r4, r4)
            float r5 = p410u0.h.f76362e
            float r6 = r12.A1(r5)
            float r7 = r3.f76339b
            float r6 = r6 * r7
            r13.M(r6, r4)
            float r4 = r12.A1(r5)
            float r4 = r4 * r7
            r6 = 2
            float r6 = (float) r6
            float r4 = r4 / r6
            float r6 = p410u0.h.f76363f
            float r6 = r12.A1(r6)
            float r6 = r6 * r7
            r13.M(r4, r6)
            float r4 = r14.f21745a
            float r6 = r14.f21747c
            float r6 = r6 - r4
            float r4 = r14.f21748d
            float r8 = r14.f21746b
            float r4 = r4 - r8
            float r4 = java.lang.Math.min(r6, r4)
            r6 = 1073741824(0x40000000, float:2.0)
            float r4 = r4 / r6
            float r5 = r12.A1(r5)
            float r5 = r5 * r7
            float r5 = r5 / r6
            long r7 = r14.d()
            r9 = 32
            long r7 = r7 >> r9
            int r7 = (int) r7
            float r7 = java.lang.Float.intBitsToFloat(r7)
            float r7 = r7 + r4
            float r7 = r7 - r5
            long r4 = r14.d()
            r10 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r10
            int r2 = (int) r4
            float r2 = java.lang.Float.intBitsToFloat(r2)
            float r4 = p410u0.h.f76361d
            float r4 = r12.A1(r4)
            float r4 = r4 / r6
            float r4 = r4 + r2
            int r2 = java.lang.Float.floatToRawIntBits(r7)
            long r5 = (long) r2
            int r2 = java.lang.Float.floatToRawIntBits(r4)
            long r7 = (long) r2
            long r4 = r5 << r9
            long r6 = r7 & r10
            long r4 = r4 | r6
            r13.C(r4)
            r13.close()
            float r2 = r3.f76338a
            long r3 = r12.t()
            X0.a$b r7 = r12.E1()
            long r8 = r7.d()
            V0.x r5 = r7.a()
            r5.save()
            X0.b r5 = r7.f25374a     // Catch: java.lang.Throwable -> La1
            r5.d(r3, r2)     // Catch: java.lang.Throwable -> La1
            r6 = 56
            r5 = 0
            r0 = r12
            r1 = r13
            r2 = r15
            r4 = r17
            X0.e.g0(r0, r1, r2, r4, r5, r6)     // Catch: java.lang.Throwable -> La1
            H.C1151a.i(r7, r8)
            return
        La1:
            r0 = move-exception
            H.C1151a.i(r7, r8)
            throw r0
    }
}
