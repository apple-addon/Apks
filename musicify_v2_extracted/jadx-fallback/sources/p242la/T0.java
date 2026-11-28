package p242la;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class T0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p242la.j2 f63742a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p242la.j2 f63743b = null;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f63744a = null;

        static {
                la.i2[] r0 = p242la.i2.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                la.i2 r1 = p242la.i2.Portrait     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                la.i2 r1 = p242la.i2.Landscape     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                la.T0.a.f63744a = r0
                return
        }
    }

    static {
            la.j2 r0 = new la.j2
            r1 = 18
            float r1 = (float) r1
            r0.<init>(r1)
            p242la.T0.f63742a = r0
            la.j2 r0 = new la.j2
            r1 = 16
            float r1 = (float) r1
            r0.<init>(r1)
            p242la.T0.f63743b = r0
            return
    }

    public static final void a(long r26, p242la.C5382v0 r28, p506z0.InterfaceC6988n r29, int r30) {
            r3 = r26
            r13 = r28
            r0 = -632925257(0xffffffffda4653b7, float:-1.3956023E16)
            r1 = r29
            z0.q r10 = r1.i(r0)
            r0 = r30 & 6
            if (r0 != 0) goto L1d
            boolean r0 = r10.f(r3)
            if (r0 == 0) goto L19
            r0 = 4
            goto L1a
        L19:
            r0 = 2
        L1a:
            r0 = r30 | r0
            goto L1f
        L1d:
            r0 = r30
        L1f:
            r1 = r30 & 48
            r15 = 32
            if (r1 != 0) goto L30
            boolean r1 = r10.O(r13)
            if (r1 == 0) goto L2d
            r1 = r15
            goto L2f
        L2d:
            r1 = 16
        L2f:
            r0 = r0 | r1
        L30:
            r1 = r0 & 19
            r2 = 18
            if (r1 != r2) goto L42
            boolean r1 = r10.j()
            if (r1 != 0) goto L3d
            goto L42
        L3d:
            r10.I()
            goto L1c4
        L42:
            long r1 = V0.C2558y.f23307e
            r5 = 1041865114(0x3e19999a, float:0.15)
            long r1 = V0.C2558y.b(r1, r5)
            long r16 = V0.C2558y.b(r3, r5)
            O0.i$a r5 = O0.i.a.f14365a
            r6 = 1065353216(0x3f800000, float:1.0)
            O0.i r6 = S.C2062f1.e(r5, r6)
            O0.e$b r7 = O0.c.a.f14349k
            S.e$c r8 = S.C2057e.f18735e
            r9 = 54
            S.a1 r7 = S.Y0.a(r8, r7, r10, r9)
            long r8 = r10.f86140T
            int r8 = java.lang.Long.hashCode(r8)
            z0.J0 r9 = r10.T()
            O0.i r6 = O0.h.c(r6, r10)
            o1.g$a r11 = p291o1.InterfaceC5563g.f66765I
            r11.getClass()
            o1.E$a r11 = p291o1.InterfaceC5563g.a.f66767b
            r10.G()
            boolean r12 = r10.f86139S
            if (r12 == 0) goto L81
            r10.H(r11)
            goto L84
        L81:
            r10.r()
        L84:
            o1.g$a$c r11 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r7, r11, r10)
            o1.g$a$e r7 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r9, r7, r10)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r8)
            o1.g$a$b r8 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r10, r7, r8)
            o1.g$a$a r7 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r10, r7)
            o1.g$a$d r7 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r6, r7, r10)
            r6 = 1744394977(0x67f95ae1, float:2.3550913E24)
            r10.P(r6)
            r6 = r0 & 112(0x70, float:1.57E-43)
            r7 = 1
            r8 = 0
            if (r6 != r15) goto Laf
            r9 = r7
            goto Lb0
        Laf:
            r9 = r8
        Lb0:
            java.lang.Object r11 = r10.A()
            z0.n$a$a r12 = p506z0.InterfaceC6988n.a.f86081a
            if (r9 != 0) goto Lba
            if (r11 != r12) goto Lc3
        Lba:
            G5.d r11 = new G5.d
            r9 = 7
            r11.<init>(r13, r9)
            r10.t(r11)
        Lc3:
            oi.a r11 = (p308oi.a) r11
            r10.Y(r8)
            r9 = 2132017711(0x7f14022f, float:1.9673708E38)
            java.lang.String r9 = O1.q.s(r10, r9)
            r18 = r7
            float r7 = p242la.g2.f63972a
            int r0 = r0 << 9
            r0 = r0 & 7168(0x1c00, float:1.0045E-41)
            r19 = 196656(0x30030, float:2.75574E-40)
            r19 = r0 | r19
            r20 = r8
            r8 = 0
            r21 = r6
            r24 = r1
            r1 = r5
            r5 = r24
            r2 = r9
            boolean r9 = r13.l
            r22 = r1
            r1 = 2131231596(0x7f08036c, float:1.8079277E38)
            r23 = r12
            r12 = 64
            r18 = r0
            r0 = r11
            r11 = r19
            r14 = r21
            r15 = r22
            r13 = r23
            p242la.C5376t0.a(r0, r1, r2, r3, r5, r7, r8, r9, r10, r11, r12)
            r19 = r5
            r21 = r7
            float r0 = p242la.g2.f63974c
            O0.i r1 = S.C2062f1.s(r15, r0)
            E1.M.c(r1, r10)
            r1 = 1744410625(0x67f99801, float:2.3573465E24)
            r10.P(r1)
            r1 = 32
            if (r14 != r1) goto L119
            r7 = 1
            goto L11a
        L119:
            r7 = 0
        L11a:
            java.lang.Object r1 = r10.A()
            if (r7 != 0) goto L126
            if (r1 != r13) goto L123
            goto L126
        L123:
            r3 = r28
            goto L132
        L126:
            G5.e r1 = new G5.e
            r2 = 8
            r3 = r28
            r1.<init>(r3, r2)
            r10.t(r1)
        L132:
            oi.a r1 = (p308oi.a) r1
            r2 = 0
            r10.Y(r2)
            r4 = 2132019153(0x7f1407d1, float:1.9676633E38)
            java.lang.String r4 = O1.q.s(r10, r4)
            float r7 = p242la.g2.f63973b
            r5 = r0
            r0 = r1
            r1 = 2131231597(0x7f08036d, float:1.807928E38)
            r8 = 0
            r9 = 0
            r12 = 192(0xc0, float:2.69E-43)
            r2 = r4
            r23 = r13
            r3 = r26
            r13 = r5
            r5 = r16
            p242la.C5376t0.a(r0, r1, r2, r3, r5, r7, r8, r9, r10, r11, r12)
            O0.i r0 = S.C2062f1.s(r15, r13)
            E1.M.c(r0, r10)
            r0 = 1744424261(0x67f9cd45, float:2.3593116E24)
            r10.P(r0)
            r1 = 32
            if (r14 != r1) goto L168
            r7 = 1
            goto L169
        L168:
            r7 = 0
        L169:
            java.lang.Object r0 = r10.A()
            if (r7 != 0) goto L177
            r13 = r23
            if (r0 != r13) goto L174
            goto L177
        L174:
            r13 = r28
            goto L183
        L177:
            G5.f r0 = new G5.f
            r1 = 10
            r13 = r28
            r0.<init>(r13, r1)
            r10.t(r0)
        L183:
            oi.a r0 = (p308oi.a) r0
            r2 = 0
            r10.Y(r2)
            boolean r1 = r13.f64202k
            if (r1 == 0) goto L191
            r3 = 2131232230(0x7f0805e6, float:1.8080563E38)
            goto L194
        L191:
            r3 = 2131232229(0x7f0805e5, float:1.8080561E38)
        L194:
            if (r1 == 0) goto L1a2
            r1 = -1757230214(0xffffffff9742cb7a, float:-6.2941604E-25)
            r4 = 2132020078(0x7f140b6e, float:1.9678509E38)
            java.lang.String r1 = I.W.c(r10, r1, r4, r10, r2)
        L1a0:
            r2 = r1
            goto L1ad
        L1a2:
            r1 = -1757148033(0xffffffff97440c7f, float:-6.334679E-25)
            r4 = 2132018520(0x7f140558, float:1.9675349E38)
            java.lang.String r1 = I.W.c(r10, r1, r4, r10, r2)
            goto L1a0
        L1ad:
            r1 = 196608(0x30000, float:2.75506E-40)
            r11 = r18 | r1
            r8 = 0
            boolean r9 = r13.f64203m
            r12 = 64
            r1 = r3
            r5 = r19
            r7 = r21
            r3 = r26
            p242la.C5376t0.a(r0, r1, r2, r3, r5, r7, r8, r9, r10, r11, r12)
            r0 = 1
            r10.Y(r0)
        L1c4:
            z0.S0 r0 = r10.a0()
            if (r0 == 0) goto L1d3
            la.J0 r1 = new la.J0
            r14 = r30
            r1.<init>(r3, r13, r14)
            r0.f85921d = r1
        L1d3:
            return
    }

    public static final void b(p242la.C5382v0 r16, p242la.i2 r17, O0.i.a r18, float r19, p506z0.InterfaceC6988n r20, int r21) {
            r0 = r16
            r8 = r21
            r1 = 839545906(0x320a7432, float:8.059077E-9)
            r2 = r20
            z0.q r6 = r2.i(r1)
            r1 = r8 & 6
            r2 = 2
            if (r1 != 0) goto L1d
            boolean r1 = r6.O(r0)
            if (r1 == 0) goto L1a
            r1 = 4
            goto L1b
        L1a:
            r1 = r2
        L1b:
            r1 = r1 | r8
            goto L1e
        L1d:
            r1 = r8
        L1e:
            r3 = r8 & 48
            if (r3 != 0) goto L31
            r3 = r17
            boolean r4 = r6.O(r3)
            if (r4 == 0) goto L2d
            r4 = 32
            goto L2f
        L2d:
            r4 = 16
        L2f:
            r1 = r1 | r4
            goto L33
        L31:
            r3 = r17
        L33:
            r1 = r1 | 384(0x180, float:5.38E-43)
            r4 = r8 & 3072(0xc00, float:4.305E-42)
            if (r4 != 0) goto L48
            r4 = r19
            boolean r5 = r6.d(r4)
            if (r5 == 0) goto L44
            r5 = 2048(0x800, float:2.87E-42)
            goto L46
        L44:
            r5 = 1024(0x400, float:1.435E-42)
        L46:
            r1 = r1 | r5
            goto L4a
        L48:
            r4 = r19
        L4a:
            r5 = r1 & 1171(0x493, float:1.641E-42)
            r7 = 1170(0x492, float:1.64E-42)
            if (r5 != r7) goto L5e
            boolean r5 = r6.j()
            if (r5 != 0) goto L57
            goto L5e
        L57:
            r6.I()
            r3 = r18
            goto L122
        L5e:
            O0.i$a r9 = O0.i.a.f14365a
            java.lang.String r5 = r0.f64193b
            r10 = 1
            r7 = 0
            if (r5 == 0) goto L6c
            boolean r5 = Gj.A.Q(r5)
            if (r5 == 0) goto L77
        L6c:
            java.lang.String r5 = r0.f64195d
            if (r5 == 0) goto L79
            boolean r5 = Gj.A.Q(r5)
            if (r5 == 0) goto L77
            goto L79
        L77:
            r5 = r10
            goto L7a
        L79:
            r5 = r7
        L7a:
            r11 = 302345740(0x12056e0c, float:4.2103043E-28)
            r6.P(r11)
            if (r5 == 0) goto L89
            r11 = 0
            long r11 = Rb.C1872a.a(r11, r6, r10)
            goto L8b
        L89:
            long r11 = V0.C2558y.f23310h
        L8b:
            r6.Y(r7)
            r5 = 1065353216(0x3f800000, float:1.0)
            O0.i r13 = S.C2062f1.e(r9, r5)
            O0.e$b r14 = O0.c.a.f14348j
            O0.i r2 = S.C2062f1.v(r13, r14, r2)
            r13 = 302380345(0x1205f539, float:4.226966E-28)
            r6.P(r13)
            java.lang.Object r13 = r6.A()
            z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a
            if (r13 != r14) goto Lb1
            I.e1 r13 = new I.e1
            r14 = 7
            r13.<init>(r14)
            r6.t(r13)
        Lb1:
            oi.l r13 = (p308oi.l) r13
            r6.Y(r7)
            O0.i r2 = V0.L.a(r2, r13)
            O0.e r13 = O0.c.a.f14339a
            m1.a0 r7 = S.C2076l.d(r13, r7)
            long r13 = r6.f86140T
            int r13 = java.lang.Long.hashCode(r13)
            z0.J0 r14 = r6.T()
            O0.i r2 = O0.h.c(r2, r6)
            o1.g$a r15 = p291o1.InterfaceC5563g.f66765I
            r15.getClass()
            o1.E$a r15 = p291o1.InterfaceC5563g.a.f66767b
            r6.G()
            boolean r10 = r6.f86139S
            if (r10 == 0) goto Le0
            r6.H(r15)
            goto Le3
        Le0:
            r6.r()
        Le3:
            o1.g$a$c r10 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r7, r10, r6)
            o1.g$a$e r7 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r14, r7, r6)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r13)
            o1.g$a$b r10 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r6, r7, r10)
            o1.g$a$a r7 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r6, r7)
            o1.g$a$d r7 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r2, r7, r6)
            V0.a0$a r2 = V0.a0.f23213a
            O0.i r2 = K.C1565w.b(r9, r11, r2)
            O0.i r2 = S.C2062f1.e(r2, r5)
            r5 = r1 & 14
            int r1 = r1 << 3
            r7 = r1 & 896(0x380, float:1.256E-42)
            r5 = r5 | r7
            r7 = 57344(0xe000, float:8.0356E-41)
            r1 = r1 & r7
            r7 = r5 | r1
            r5 = r4
            r4 = r2
            r1 = r11
            c(r0, r1, r3, r4, r5, r6, r7)
            r0 = 1
            r6.Y(r0)
            r3 = r9
        L122:
            z0.S0 r6 = r6.a0()
            if (r6 == 0) goto L136
            la.L0 r0 = new la.L0
            r1 = r16
            r2 = r17
            r4 = r19
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f85921d = r0
        L136:
            return
    }

    public static final void c(p242la.C5382v0 r11, long r12, p242la.i2 r14, O0.i r15, float r16, p506z0.InterfaceC6988n r17, int r18) {
            r7 = r18
            r0 = -298290113(0xffffffffee38743f, float:-1.4271444E28)
            r1 = r17
            z0.q r4 = r1.i(r0)
            r0 = r7 & 6
            r1 = 2
            if (r0 != 0) goto L1b
            boolean r0 = r4.O(r11)
            if (r0 == 0) goto L18
            r0 = 4
            goto L19
        L18:
            r0 = r1
        L19:
            r0 = r0 | r7
            goto L1c
        L1b:
            r0 = r7
        L1c:
            r2 = r7 & 48
            if (r2 != 0) goto L2c
            boolean r2 = r4.f(r12)
            if (r2 == 0) goto L29
            r2 = 32
            goto L2b
        L29:
            r2 = 16
        L2b:
            r0 = r0 | r2
        L2c:
            r2 = r7 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L3c
            boolean r3 = r4.O(r14)
            if (r3 == 0) goto L39
            r3 = 256(0x100, float:3.59E-43)
            goto L3b
        L39:
            r3 = 128(0x80, float:1.8E-43)
        L3b:
            r0 = r0 | r3
        L3c:
            r3 = r7 & 3072(0xc00, float:4.305E-42)
            if (r3 != 0) goto L4c
            boolean r3 = r4.O(r15)
            if (r3 == 0) goto L49
            r3 = 2048(0x800, float:2.87E-42)
            goto L4b
        L49:
            r3 = 1024(0x400, float:1.435E-42)
        L4b:
            r0 = r0 | r3
        L4c:
            r3 = r7 & 24576(0x6000, float:3.4438E-41)
            r6 = r16
            if (r3 != 0) goto L5e
            boolean r3 = r4.d(r6)
            if (r3 == 0) goto L5b
            r3 = 16384(0x4000, float:2.2959E-41)
            goto L5d
        L5b:
            r3 = 8192(0x2000, float:1.148E-41)
        L5d:
            r0 = r0 | r3
        L5e:
            r0 = r0 & 9363(0x2493, float:1.312E-41)
            r3 = 9362(0x2492, float:1.3119E-41)
            if (r0 != r3) goto L70
            boolean r0 = r4.j()
            if (r0 != 0) goto L6b
            goto L70
        L6b:
            r4.I()
            goto Ldd
        L70:
            java.lang.String r0 = r11.f64193b
            r3 = 1
            r8 = 0
            if (r0 == 0) goto L7f
            boolean r0 = Gj.A.Q(r0)
            if (r0 == 0) goto L7d
            goto L7f
        L7d:
            r0 = r8
            goto L80
        L7f:
            r0 = r3
        L80:
            java.lang.String r9 = r11.f64195d
            if (r9 == 0) goto L8a
            boolean r9 = Gj.A.Q(r9)
            if (r9 == 0) goto L8b
        L8a:
            r8 = r3
        L8b:
            if (r0 == 0) goto La1
            if (r8 == 0) goto La1
            z0.S0 r8 = r4.a0()
            if (r8 == 0) goto Lf2
            la.E0 r0 = new la.E0
            r1 = r11
            r2 = r12
            r4 = r14
            r5 = r15
            r0.<init>(r1, r2, r4, r5, r6, r7)
            r8.f85921d = r0
            return
        La1:
            int[] r2 = la.T0.a.f63744a
            int r5 = r14.ordinal()
            r2 = r2[r5]
            if (r2 == r3) goto Lb7
            if (r2 != r1) goto Lb1
            la.j2 r1 = p242la.T0.f63743b
        Laf:
            r6 = r1
            goto Lba
        Lb1:
            ai.n r11 = new ai.n
            r11.<init>()
            throw r11
        Lb7:
            la.j2 r1 = p242la.T0.f63742a
            goto Laf
        Lba:
            r1 = 1065353216(0x3f800000, float:1.0)
            O0.i r1 = S.C2062f1.e(r15, r1)
            O0.e$b r2 = O0.c.a.f14348j
            O0.i r1 = S.C2062f1.u(r1, r2, r3)
            la.S0 r5 = new la.S0
            r8 = r11
            r9 = r12
            r7 = r16
            r5.<init>(r6, r7, r8, r9)
            r2 = 625120789(0x25429615, float:1.6877667E-16)
            H0.h r3 = H0.i.c(r2, r3, r5, r4)
            r6 = 6
            r2 = 0
            r5 = 3072(0xc00, float:4.305E-42)
            S.C2093u.a(r1, r2, r3, r4, r5, r6)
        Ldd:
            z0.S0 r8 = r4.a0()
            if (r8 == 0) goto Lf2
            la.K0 r0 = new la.K0
            r1 = r11
            r2 = r12
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r18
            r0.<init>(r1, r2, r4, r5, r6, r7)
            r8.f85921d = r0
        Lf2:
            return
    }

    public static final void d(p242la.C5382v0 r30, O0.i.a r31, p506z0.InterfaceC6988n r32, int r33) {
            r0 = r30
            r2 = 1483248731(0x5868945b, float:1.0228955E15)
            r3 = r32
            z0.q r7 = r3.i(r2)
            boolean r2 = r7.O(r0)
            if (r2 == 0) goto L13
            r2 = 4
            goto L14
        L13:
            r2 = 2
        L14:
            r2 = r33 | r2
            r3 = 48
            r2 = r2 | r3
            r4 = r2 & 19
            r5 = 18
            if (r4 != r5) goto L2d
            boolean r4 = r7.j()
            if (r4 != 0) goto L26
            goto L2d
        L26:
            r7.I()
            r2 = r31
            goto L230
        L2d:
            O0.i$a r4 = O0.i.a.f14365a
            long r5 = Rb.C1872a.b(r7)
            r9 = 0
            java.lang.String r10 = r0.f64196e
            if (r10 == 0) goto L42
            boolean r10 = Gj.A.Q(r10)
            if (r10 == 0) goto L3f
            goto L42
        L3f:
            r20 = r9
            goto L44
        L42:
            r20 = 1
        L44:
            java.lang.String r10 = r0.f64193b
            if (r10 == 0) goto L51
            boolean r10 = Gj.A.Q(r10)
            if (r10 == 0) goto L4f
            goto L51
        L4f:
            r10 = r9
            goto L52
        L51:
            r10 = 1
        L52:
            mh.w r21 = Gj.f.m(r7)
            r11 = 1065353216(0x3f800000, float:1.0)
            O0.i r12 = S.C2062f1.e(r4, r11)
            O0.e r13 = O0.c.a.f14339a
            m1.a0 r14 = S.C2076l.d(r13, r9)
            long r8 = r7.f86140T
            int r8 = java.lang.Long.hashCode(r8)
            z0.J0 r9 = r7.T()
            O0.i r12 = O0.h.c(r12, r7)
            o1.g$a r15 = p291o1.InterfaceC5563g.f66765I
            r15.getClass()
            o1.E$a r15 = p291o1.InterfaceC5563g.a.f66767b
            r7.G()
            boolean r3 = r7.f86139S
            if (r3 == 0) goto L82
            r7.H(r15)
            goto L85
        L82:
            r7.r()
        L85:
            o1.g$a$c r3 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r14, r3, r7)
            o1.g$a$e r14 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r9, r14, r7)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            o1.g$a$b r9 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r7, r8, r9)
            o1.g$a$a r8 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r7, r8)
            o1.g$a$d r11 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r12, r11, r7)
            S.q r12 = S.C2086q.f18836a
            r22 = r2
            r18 = r5
            r2 = 1065353216(0x3f800000, float:1.0)
            O0.i r5 = S.C2062f1.e(r4, r2)
            O0.e r2 = O0.c.a.f14340b
            O0.i r2 = r12.a(r5, r2)
            O0.e$a r5 = O0.c.a.f14351n
            S.e$l r6 = S.C2057e.f18733c
            r12 = 48
            S.z r5 = S.C2099x.a(r6, r5, r7, r12)
            r6 = r13
            long r12 = r7.f86140T
            int r12 = java.lang.Long.hashCode(r12)
            z0.J0 r13 = r7.T()
            O0.i r2 = O0.h.c(r2, r7)
            r7.G()
            r16 = r6
            boolean r6 = r7.f86139S
            if (r6 == 0) goto Lda
            r7.H(r15)
            goto Ldd
        Lda:
            r7.r()
        Ldd:
            p506z0.H1.c(r5, r3, r7)
            p506z0.H1.c(r13, r14, r7)
            J3.C1366x.f(r12, r7, r9, r7, r8)
            p506z0.H1.c(r2, r11, r7)
            float r2 = p242la.K1.f63609a
            O0.i r2 = S.C2062f1.f(r4, r2)
            E1.M.c(r2, r7)
            r2 = -205565075(0xfffffffff3bf536d, float:-3.0316796E31)
            r7.P(r2)
            java.lang.String r2 = r0.f64204n
            if (r10 != 0) goto L185
            float r5 = p242la.K1.f63610b
            O0.i r5 = S.C2062f1.n(r4, r5)
            a0.g r6 = p003a0.h.f28635a
            O0.i r5 = Kf.f.f(r5, r6)
            r10 = r16
            r6 = 0
            m1.a0 r10 = S.C2076l.d(r10, r6)
            long r12 = r7.f86140T
            int r6 = java.lang.Long.hashCode(r12)
            z0.J0 r12 = r7.T()
            O0.i r5 = O0.h.c(r5, r7)
            r7.G()
            boolean r13 = r7.f86139S
            if (r13 == 0) goto L128
            r7.H(r15)
            goto L12b
        L128:
            r7.r()
        L12b:
            p506z0.H1.c(r10, r3, r7)
            p506z0.H1.c(r12, r14, r7)
            J3.C1366x.f(r6, r7, r9, r7, r8)
            p506z0.H1.c(r5, r11, r7)
            m1.k$a$a r8 = p252m1.InterfaceC5453k.a.f64979a
            int r3 = r0.f64197f
            r6 = 0
            Z0.c r13 = p411u1.c.a(r3, r7, r6)
            r3 = 1065353216(0x3f800000, float:1.0)
            O0.i r3 = S.C2062f1.d(r4, r3)
            r15 = 0
            r17 = 196614(0x30006, float:2.75515E-40)
            r5 = r4
            r4 = 0
            r9 = r5
            java.lang.String r5 = r0.f64193b
            r10 = r6
            r6 = 0
            r16 = r7
            r7 = 0
            r11 = r9
            r9 = 0
            r12 = r10
            r10 = 0
            r14 = r11
            r11 = 0
            r23 = r12
            r12 = 0
            r24 = r14
            r14 = 0
            r25 = r18
            r18 = 8
            r19 = 7130(0x1bda, float:9.991E-42)
            r32 = r2
            r2 = r24
            r27 = r25
            r1 = 1
            Sb.F0.a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r7 = r16
            r7.Y(r1)
            if (r32 == 0) goto L17a
            float r3 = p242la.K1.f63612d
            goto L17c
        L17a:
            float r3 = p242la.K1.f63611c
        L17c:
            O0.i r3 = S.C2062f1.f(r2, r3)
            E1.M.c(r3, r7)
        L183:
            r9 = 0
            goto L18c
        L185:
            r32 = r2
            r2 = r4
            r27 = r18
            r1 = 1
            goto L183
        L18c:
            r7.Y(r9)
            r3 = -205536157(0xfffffffff3bfc463, float:-3.0386716E31)
            r7.P(r3)
            if (r32 == 0) goto L1ab
            r3 = 0
            oi.a<kotlin.Unit> r6 = r0.f64205o
            r8 = 0
            r4 = r32
            r5 = r21
            p242la.C5376t0.c(r3, r4, r5, r6, r7, r8)
            float r3 = p242la.K1.f63613e
            O0.i r3 = S.C2062f1.f(r2, r3)
            E1.M.c(r3, r7)
        L1ab:
            r7.Y(r9)
            if (r20 != 0) goto L1f4
            r3 = -2076262504(0xffffffff843ebf98, float:-2.2422368E-36)
            r7.P(r3)
            float r3 = p242la.g2.f63975d
            O0.i r3 = S.C2062f1.s(r2, r3)
            float r4 = p242la.g2.f63976e
            r5 = 0
            O0.i r3 = S.C2062f1.h(r3, r5, r4, r1)
            m1.k$a$e r8 = p252m1.InterfaceC5453k.a.f64980b
            com.apple.android.music.common.coil.a r4 = com.apple.android.music.common.coil.a.PNG
            java.lang.String r4 = r4.a()
            j7.a r5 = p199j7.a.BOUNDED_BOX
            java.lang.String r6 = r5.a()
            r15 = 0
            r17 = 221238(0x36036, float:3.1002E-40)
            r16 = r7
            r7 = r4
            r4 = 1077936128(0x40400000, float:3.0)
            java.lang.String r5 = r0.f64196e
            r12 = r9
            r9 = 0
            r10 = 0
            r11 = 0
            r29 = r12
            r12 = 0
            r13 = 0
            r14 = 0
            r18 = 0
            r19 = 8128(0x1fc0, float:1.139E-41)
            r1 = r29
            Sb.F0.a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r7 = r16
            r7.Y(r1)
            goto L217
        L1f4:
            r1 = r9
            java.lang.String r3 = r0.f64198g
            if (r3 == 0) goto L20e
            boolean r4 = Gj.A.Q(r3)
            if (r4 == 0) goto L200
            goto L20e
        L200:
            r4 = -2075432975(0xffffffff844b67f1, float:-2.3910263E-36)
            r7.P(r4)
            r4 = 0
            p242la.C5376t0.b(r1, r4, r3, r7)
            r7.Y(r1)
            goto L217
        L20e:
            r3 = -2075357056(0xffffffff844c9080, float:-2.4046436E-36)
            r7.P(r3)
            r7.Y(r1)
        L217:
            float r1 = p242la.K1.f63614f
            O0.i r1 = S.C2062f1.f(r2, r1)
            E1.M.c(r1, r7)
            int r1 = r22 << 3
            r1 = r1 & 112(0x70, float:1.57E-43)
            r3 = r27
            a(r3, r0, r7, r1)
            r1 = 1
            r7.Y(r1)
            r7.Y(r1)
        L230:
            z0.S0 r1 = r7.a0()
            if (r1 == 0) goto L23f
            la.H0 r3 = new la.H0
            r4 = r33
            r3.<init>(r0, r2, r4)
            r1.f85921d = r3
        L23f:
            return
    }

    public static final void e(com.apple.android.music.mediaapi.models.MediaEntity r28, java.lang.String r29, java.lang.String r30, boolean r31, boolean r32, java.lang.String r33, p308oi.a r34, p308oi.a r35, p308oi.a r36, p308oi.a r37, p506z0.InterfaceC6988n r38, int r39) {
            r1 = r28
            r11 = r39
            r0 = -1284858221(0xffffffffb36a9e93, float:-5.4626593E-8)
            r2 = r38
            z0.q r0 = r2.i(r0)
            r2 = r11 & 6
            if (r2 != 0) goto L1c
            boolean r2 = r0.C(r1)
            if (r2 == 0) goto L19
            r2 = 4
            goto L1a
        L19:
            r2 = 2
        L1a:
            r2 = r2 | r11
            goto L1d
        L1c:
            r2 = r11
        L1d:
            r3 = r11 & 48
            r14 = r29
            if (r3 != 0) goto L2f
            boolean r3 = r0.O(r14)
            if (r3 == 0) goto L2c
            r3 = 32
            goto L2e
        L2c:
            r3 = 16
        L2e:
            r2 = r2 | r3
        L2f:
            r3 = r11 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L42
            r3 = r30
            boolean r4 = r0.O(r3)
            if (r4 == 0) goto L3e
            r4 = 256(0x100, float:3.59E-43)
            goto L40
        L3e:
            r4 = 128(0x80, float:1.8E-43)
        L40:
            r2 = r2 | r4
            goto L44
        L42:
            r3 = r30
        L44:
            r4 = r11 & 3072(0xc00, float:4.305E-42)
            if (r4 != 0) goto L57
            r4 = r31
            boolean r5 = r0.c(r4)
            if (r5 == 0) goto L53
            r5 = 2048(0x800, float:2.87E-42)
            goto L55
        L53:
            r5 = 1024(0x400, float:1.435E-42)
        L55:
            r2 = r2 | r5
            goto L59
        L57:
            r4 = r31
        L59:
            r5 = r11 & 24576(0x6000, float:3.4438E-41)
            if (r5 != 0) goto L6c
            r5 = r32
            boolean r6 = r0.c(r5)
            if (r6 == 0) goto L68
            r6 = 16384(0x4000, float:2.2959E-41)
            goto L6a
        L68:
            r6 = 8192(0x2000, float:1.148E-41)
        L6a:
            r2 = r2 | r6
            goto L6e
        L6c:
            r5 = r32
        L6e:
            r6 = 196608(0x30000, float:2.75506E-40)
            r6 = r6 & r11
            if (r6 != 0) goto L82
            r6 = r33
            boolean r7 = r0.O(r6)
            if (r7 == 0) goto L7e
            r7 = 131072(0x20000, float:1.83671E-40)
            goto L80
        L7e:
            r7 = 65536(0x10000, float:9.1835E-41)
        L80:
            r2 = r2 | r7
            goto L84
        L82:
            r6 = r33
        L84:
            r7 = 1572864(0x180000, float:2.204052E-39)
            r7 = r7 & r11
            if (r7 != 0) goto L98
            r7 = r34
            boolean r8 = r0.C(r7)
            if (r8 == 0) goto L94
            r8 = 1048576(0x100000, float:1.469368E-39)
            goto L96
        L94:
            r8 = 524288(0x80000, float:7.34684E-40)
        L96:
            r2 = r2 | r8
            goto L9a
        L98:
            r7 = r34
        L9a:
            r8 = 12582912(0xc00000, float:1.7632415E-38)
            r8 = r8 & r11
            if (r8 != 0) goto Lae
            r8 = r35
            boolean r9 = r0.C(r8)
            if (r9 == 0) goto Laa
            r9 = 8388608(0x800000, float:1.1754944E-38)
            goto Lac
        Laa:
            r9 = 4194304(0x400000, float:5.877472E-39)
        Lac:
            r2 = r2 | r9
            goto Lb0
        Lae:
            r8 = r35
        Lb0:
            r9 = 100663296(0x6000000, float:2.4074124E-35)
            r9 = r9 & r11
            if (r9 != 0) goto Lc4
            r9 = r36
            boolean r10 = r0.C(r9)
            if (r10 == 0) goto Lc0
            r10 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lc2
        Lc0:
            r10 = 33554432(0x2000000, float:9.403955E-38)
        Lc2:
            r2 = r2 | r10
            goto Lc6
        Lc4:
            r9 = r36
        Lc6:
            r10 = 805306368(0x30000000, float:4.656613E-10)
            r10 = r10 & r11
            if (r10 != 0) goto Lda
            r10 = r37
            boolean r12 = r0.C(r10)
            if (r12 == 0) goto Ld6
            r12 = 536870912(0x20000000, float:1.0842022E-19)
            goto Ld8
        Ld6:
            r12 = 268435456(0x10000000, float:2.524355E-29)
        Ld8:
            r2 = r2 | r12
            goto Ldc
        Lda:
            r10 = r37
        Ldc:
            r12 = 306783379(0x12492493, float:6.34695E-28)
            r2 = r2 & r12
            r12 = 306783378(0x12492492, float:6.3469493E-28)
            if (r2 != r12) goto Lf0
            boolean r2 = r0.j()
            if (r2 != 0) goto Lec
            goto Lf0
        Lec:
            r0.I()
            goto L145
        Lf0:
            r0.z0()
            r2 = r11 & 1
            if (r2 == 0) goto L101
            boolean r2 = r0.g0()
            if (r2 == 0) goto Lfe
            goto L101
        Lfe:
            r0.I()
        L101:
            r0.Z()
            r2 = 0
            if (r1 == 0) goto L10d
            java.lang.String r12 = r1.getId()
            r13 = r12
            goto L10e
        L10d:
            r13 = r2
        L10e:
            if (r1 == 0) goto L117
            java.lang.String r12 = r1.getTitle()
            r18 = r12
            goto L119
        L117:
            r18 = r2
        L119:
            if (r1 == 0) goto L125
            boolean r15 = p242la.C5335f0.C(r1)
            r12 = 1
            if (r15 != r12) goto L125
            r23 = r12
            goto L127
        L125:
            r23 = 0
        L127:
            la.v0 r12 = new la.v0
            r15 = 0
            r16 = 0
            r27 = 12
            r17 = r3
            r22 = r4
            r24 = r5
            r25 = r6
            r19 = r7
            r20 = r8
            r21 = r9
            r26 = r10
            r3 = 0
            r12.<init>(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            d(r12, r2, r0, r3)
        L145:
            z0.S0 r12 = r0.a0()
            if (r12 == 0) goto L164
            la.F0 r0 = new la.F0
            r2 = r29
            r3 = r30
            r4 = r31
            r5 = r32
            r6 = r33
            r7 = r34
            r8 = r35
            r9 = r36
            r10 = r37
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r12.f85921d = r0
        L164:
            return
    }

    public static final void f(p268mh.C5525w r19, float r20, float r21, float r22, long r23, p506z0.InterfaceC6988n r25, int r26) {
            r1 = r19
            r2 = r20
            r3 = r21
            r4 = r22
            r5 = r23
            r7 = 680306655(0x288ca7df, float:1.5615925E-14)
            r8 = r25
            z0.q r7 = r8.i(r7)
            boolean r8 = r7.O(r1)
            if (r8 == 0) goto L1b
            r8 = 4
            goto L1c
        L1b:
            r8 = 2
        L1c:
            r8 = r26 | r8
            boolean r10 = r7.d(r2)
            r11 = 32
            if (r10 == 0) goto L28
            r10 = r11
            goto L2a
        L28:
            r10 = 16
        L2a:
            r8 = r8 | r10
            boolean r10 = r7.d(r3)
            if (r10 == 0) goto L34
            r10 = 256(0x100, float:3.59E-43)
            goto L36
        L34:
            r10 = 128(0x80, float:1.8E-43)
        L36:
            r8 = r8 | r10
            boolean r10 = r7.d(r4)
            if (r10 == 0) goto L40
            r10 = 2048(0x800, float:2.87E-42)
            goto L42
        L40:
            r10 = 1024(0x400, float:1.435E-42)
        L42:
            r8 = r8 | r10
            boolean r10 = r7.f(r5)
            if (r10 == 0) goto L4c
            r10 = 16384(0x4000, float:2.2959E-41)
            goto L4e
        L4c:
            r10 = 8192(0x2000, float:1.148E-41)
        L4e:
            r8 = r8 | r10
            r10 = r8 & 9363(0x2493, float:1.312E-41)
            r14 = 9362(0x2492, float:1.3119E-41)
            if (r10 != r14) goto L65
            boolean r10 = r7.j()
            if (r10 != 0) goto L5c
            goto L65
        L5c:
            r7.I()
            r14 = r3
            r15 = r4
            r10 = r5
            r3 = r1
            goto L276
        L65:
            boolean r10 = Rb.I.e(r7)
            if (r10 != 0) goto L7b
            z0.S0 r8 = r7.a0()
            if (r8 == 0) goto L28b
            la.O0 r0 = new la.O0
            r7 = r26
            r0.<init>(r1, r2, r3, r4, r5, r7)
            r8.f85921d = r0
            return
        L7b:
            z0.E1 r1 = p312p1.C5675o0.f67966h
            java.lang.Object r1 = r7.y(r1)
            O1.c r1 = (O1.c) r1
            z0.T r2 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29971a
            java.lang.Object r2 = r7.y(r2)
            android.content.res.Configuration r2 = (android.content.res.Configuration) r2
            int r2 = r2.screenHeightDp
            float r2 = (float) r2
            r4 = 1073741824(0x40000000, float:2.0)
            float r5 = r20 * r4
            float r6 = r1.A1(r5)
            float r10 = r1.A1(r3)
            float r14 = p242la.C5365p0.f64118a
            r14 = 1053609165(0x3ecccccd, float:0.4)
            float r6 = r6 * r14
            float r10 = r10 / r4
            float r10 = r10 / r4
            float r6 = r6 * r6
            float r10 = r10 * r10
            float r6 = r6 - r10
            r10 = 0
            int r14 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r14 <= 0) goto Lb1
            double r14 = (double) r6
            double r14 = java.lang.Math.sqrt(r14)
            float r6 = (float) r14
            goto Lb2
        Lb1:
            r6 = r10
        Lb2:
            float r6 = r1.r1(r6)
            O1.f r14 = new O1.f
            r14.<init>(r2)
            float r15 = p242la.h2.f64001b
            float r15 = r22 + r15
            r25 = r4
            O1.f r4 = new O1.f
            r4.<init>(r15)
            java.lang.Comparable r4 = com.apple.android.music.library3.librarypin.o.k(r14, r4)
            O1.f r4 = (O1.f) r4
            float r4 = r4.f14397a
            float r4 = r4 - r6
            O1.f r14 = new O1.f
            r14.<init>(r4)
            r4 = 0
            float r15 = (float) r4
            O1.f r9 = new O1.f
            r9.<init>(r15)
            int r16 = r14.compareTo(r9)
            if (r16 >= 0) goto Le2
            r14 = r9
        Le2:
            float r9 = r14.f14397a
            int r14 = O1.f.a(r9, r15)
            if (r14 > 0) goto L102
            z0.S0 r8 = r7.a0()
            if (r8 == 0) goto L28b
            la.P0 r0 = new la.P0
            r1 = r19
            r2 = r20
            r4 = r22
            r5 = r23
            r7 = r26
            r0.<init>(r1, r2, r3, r4, r5, r7)
            r8.f85921d = r0
            return
        L102:
            r15 = r22
            r14 = r3
            r3 = r19
            O1.f r0 = new O1.f
            r0.<init>(r15)
            r17 = r10
            O1.f r10 = new O1.f
            r10.<init>(r2)
            java.lang.Comparable r0 = com.apple.android.music.library3.librarypin.o.k(r0, r10)
            O1.f r0 = (O1.f) r0
            r2 = -1332417730(0xffffffffb094eb3e, float:-1.0835277E-9)
            r7.P(r2)
            boolean r2 = r7.O(r1)
            r10 = r8 & 112(0x70, float:1.57E-43)
            if (r10 != r11) goto L12a
            r18 = 1
            goto L12c
        L12a:
            r18 = r4
        L12c:
            r2 = r2 | r18
            boolean r18 = r7.d(r6)
            r2 = r2 | r18
            boolean r18 = r7.d(r9)
            r2 = r2 | r18
            java.lang.Object r13 = r7.A()
            z0.n$a$a r12 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != 0) goto L144
            if (r13 != r12) goto L179
        L144:
            float r2 = r1.A1(r9)
            java.util.List<kotlin.Pair<java.lang.Float, V0.y>> r13 = p242la.h2.f64000a
            java.util.Collection r13 = (java.util.Collection) r13
            kotlin.Pair[] r11 = new kotlin.Pair[r4]
            java.lang.Object[] r11 = r13.toArray(r11)
            kotlin.Pair[] r11 = (kotlin.Pair[]) r11
            int r13 = r11.length
            java.lang.Object[] r11 = java.util.Arrays.copyOf(r11, r13)
            kotlin.Pair[] r11 = (kotlin.Pair[]) r11
            int r13 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r13 <= 0) goto L166
            float r4 = r1.A1(r6)
            float r4 = -r4
            float r4 = r4 / r2
            goto L168
        L166:
            r4 = r17
        L168:
            if (r13 <= 0) goto L170
            float r13 = r1.A1(r5)
            float r13 = r13 / r2
            goto L172
        L170:
            r13 = r17
        L172:
            la.q0 r13 = p242la.C5365p0.e(r11, r4, r13)
            r7.t(r13)
        L179:
            V0.d0 r13 = (V0.d0) r13
            r2 = 0
            r7.Y(r2)
            r2 = -1332361910(0xffffffffb095c54a, float:-1.089725E-9)
            r7.P(r2)
            boolean r2 = r7.O(r1)
            float r0 = r0.f14397a
            boolean r4 = r7.d(r0)
            r2 = r2 | r4
            r4 = 32
            if (r10 != r4) goto L196
            r4 = 1
            goto L197
        L196:
            r4 = 0
        L197:
            r2 = r2 | r4
            r4 = r8 & 896(0x380, float:1.256E-42)
            r10 = 256(0x100, float:3.59E-43)
            if (r4 != r10) goto L1a0
            r4 = 1
            goto L1a1
        L1a0:
            r4 = 0
        L1a1:
            r2 = r2 | r4
            java.lang.Object r4 = r7.A()
            if (r2 != 0) goto L1aa
            if (r4 != r12) goto L1e2
        L1aa:
            java.util.List<kotlin.Pair<java.lang.Float, V0.y>> r2 = p242la.h2.f64000a
            float r0 = r1.A1(r0)
            float r4 = r1.A1(r14)
            float r5 = r1.A1(r5)
            int r10 = (r5 > r17 ? 1 : (r5 == r17 ? 0 : -1))
            if (r10 > 0) goto L1bf
            r0 = r17
            goto L1cd
        L1bf:
            float r4 = r4 / r25
            float r4 = r4 / r25
            float r0 = r0 * r0
            float r4 = r4 * r4
            float r4 = r4 + r0
            double r10 = (double) r4
            double r10 = java.lang.Math.sqrt(r10)
            float r0 = (float) r10
            float r0 = r0 / r5
        L1cd:
            float r0 = p242la.C5365p0.f(r0, r2)
            java.util.List<kotlin.Pair<java.lang.Float, V0.y>> r2 = p242la.C5322b.f63858a
            r2 = 1135188377(0x43a99999, float:339.19998)
            float r2 = r2 * r0
            float r0 = r1.A1(r2)
            mh.p r4 = p242la.C5365p0.g(r0)
            r7.t(r4)
        L1e2:
            mh.p r4 = (p268mh.InterfaceC5519p) r4
            r2 = 0
            r7.Y(r2)
            r0 = -1332334215(0xffffffffb0963179, float:-1.0927997E-9)
            r7.P(r0)
            r0 = 57344(0xe000, float:8.0356E-41)
            r0 = r0 & r8
            r1 = 16384(0x4000, float:2.2959E-41)
            if (r0 != r1) goto L1f8
            r0 = 1
            goto L1f9
        L1f8:
            r0 = 0
        L1f9:
            java.lang.Object r1 = r7.A()
            if (r0 != 0) goto L205
            if (r1 != r12) goto L202
            goto L205
        L202:
            r10 = r23
            goto L229
        L205:
            java.util.List<kotlin.Pair<java.lang.Float, V0.y>> r0 = p242la.C5322b.f63858a
            long r0 = V0.C2558y.f23310h
            r10 = r23
            boolean r0 = V0.C2558y.c(r10, r0)
            if (r0 == 0) goto L215
            bi.x r0 = p042bi.x.f36258a
        L213:
            r1 = r0
            goto L226
        L215:
            mh.z r0 = new mh.z
            r1 = 1059481190(0x3f266666, float:0.65)
            long r1 = V0.C2558y.b(r10, r1)
            r0.<init>(r1)
            java.util.List r0 = Bd.c.l(r0)
            goto L213
        L226:
            r7.t(r1)
        L229:
            java.util.List r1 = (java.util.List) r1
            r2 = 0
            r7.Y(r2)
            O0.i$a r0 = O0.i.a.f14365a
            r2 = 1065353216(0x3f800000, float:1.0)
            O0.i r0 = S.C2062f1.e(r0, r2)
            r2 = r17
            r5 = 1
            O0.i r0 = S.D0.c(r0, r2, r6, r5)
            O0.i r0 = S.C2062f1.f(r0, r9)
            r2 = -1332309150(0xffffffffb0969362, float:-1.0955825E-9)
            r7.P(r2)
            boolean r2 = r7.C(r4)
            boolean r5 = r7.C(r1)
            r2 = r2 | r5
            boolean r5 = r7.O(r13)
            r2 = r2 | r5
            java.lang.Object r5 = r7.A()
            if (r2 != 0) goto L25e
            if (r5 != r12) goto L267
        L25e:
            k8.I r5 = new k8.I
            r2 = 1
            r5.<init>(r4, r1, r13, r2)
            r7.t(r5)
        L267:
            oi.l r5 = (p308oi.l) r5
            r2 = 0
            r7.Y(r2)
            r1 = 0
            r4 = 2
            O0.i r0 = p268mh.C5511h.b(r0, r3, r1, r5, r4)
            S.C2076l.a(r0, r7, r2)
        L276:
            z0.S0 r8 = r7.a0()
            if (r8 == 0) goto L28b
            la.Q0 r0 = new la.Q0
            r2 = r20
            r7 = r26
            r1 = r3
            r5 = r10
            r3 = r14
            r4 = r15
            r0.<init>(r1, r2, r3, r4, r5, r7)
            r8.f85921d = r0
        L28b:
            return
    }

    public static final void g(float r26, int r27, com.apple.android.music.mediaapi.models.MediaEntity r28, java.lang.String r29, p242la.i2 r30, p242la.m2 r31, p506z0.InterfaceC6988n r32) {
            r2 = r27
            r3 = r28
            r5 = r30
            r0 = r31
            java.lang.String r1 = "orientation"
            kotlin.jvm.internal.l.g(r5, r1)
            r1 = 1379428401(0x52386831, float:1.980055E11)
            r4 = r32
            z0.q r8 = r4.i(r1)
            r1 = r2 & 6
            if (r1 != 0) goto L25
            boolean r1 = r8.C(r3)
            if (r1 == 0) goto L22
            r1 = 4
            goto L23
        L22:
            r1 = 2
        L23:
            r1 = r1 | r2
            goto L26
        L25:
            r1 = r2
        L26:
            r4 = r2 & 48
            r6 = 32
            if (r4 != 0) goto L37
            boolean r4 = r8.O(r0)
            if (r4 == 0) goto L34
            r4 = r6
            goto L36
        L34:
            r4 = 16
        L36:
            r1 = r1 | r4
        L37:
            r4 = r2 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L47
            boolean r4 = r8.O(r5)
            if (r4 == 0) goto L44
            r4 = 256(0x100, float:3.59E-43)
            goto L46
        L44:
            r4 = 128(0x80, float:1.8E-43)
        L46:
            r1 = r1 | r4
        L47:
            r4 = r2 & 3072(0xc00, float:4.305E-42)
            r7 = 2048(0x800, float:2.87E-42)
            r13 = r29
            if (r4 != 0) goto L5a
            boolean r4 = r8.O(r13)
            if (r4 == 0) goto L57
            r4 = r7
            goto L59
        L57:
            r4 = 1024(0x400, float:1.435E-42)
        L59:
            r1 = r1 | r4
        L5a:
            r4 = r2 & 24576(0x6000, float:3.4438E-41)
            if (r4 != 0) goto L6d
            r4 = r26
            boolean r9 = r8.d(r4)
            if (r9 == 0) goto L69
            r9 = 16384(0x4000, float:2.2959E-41)
            goto L6b
        L69:
            r9 = 8192(0x2000, float:1.148E-41)
        L6b:
            r1 = r1 | r9
            goto L6f
        L6d:
            r4 = r26
        L6f:
            r9 = r1 & 9363(0x2493, float:1.312E-41)
            r10 = 9362(0x2492, float:1.3119E-41)
            if (r9 != r10) goto L81
            boolean r9 = r8.j()
            if (r9 != 0) goto L7c
            goto L81
        L7c:
            r8.I()
            goto L11c
        L81:
            r9 = 0
            if (r3 == 0) goto L89
            java.lang.String r10 = r3.getId()
            goto L8a
        L89:
            r10 = r9
        L8a:
            if (r3 == 0) goto L91
            com.apple.android.music.mediaapi.models.internals.Attributes r11 = r3.getAttributes()
            goto L92
        L91:
            r11 = r9
        L92:
            if (r3 == 0) goto L99
            java.util.Map r12 = r3.getViews()
            goto L9a
        L99:
            r12 = r9
        L9a:
            r14 = -59979471(0xfffffffffc6cc931, float:-4.9178508E36)
            r8.P(r14)
            boolean r10 = r8.O(r10)
            boolean r11 = r8.O(r11)
            r10 = r10 | r11
            boolean r11 = r8.O(r12)
            r10 = r10 | r11
            r11 = r1 & 112(0x70, float:1.57E-43)
            r12 = 0
            r14 = 1
            if (r11 != r6) goto Lb6
            r6 = r14
            goto Lb7
        Lb6:
            r6 = r12
        Lb7:
            r6 = r6 | r10
            r10 = r1 & 7168(0x1c00, float:1.0045E-41)
            if (r10 != r7) goto Lbe
            r7 = r14
            goto Lbf
        Lbe:
            r7 = r12
        Lbf:
            r6 = r6 | r7
            java.lang.Object r7 = r8.A()
            if (r6 != 0) goto Lca
            z0.n$a$a r6 = p506z0.InterfaceC6988n.a.f86081a
            if (r7 != r6) goto Lcc
        Lca:
            r6 = r9
            goto Lce
        Lcc:
            r6 = r12
            goto L10a
        Lce:
            la.v0 r9 = new la.v0
            if (r3 == 0) goto Ld8
            java.lang.String r7 = r3.getId()
            r10 = r7
            goto Ld9
        Ld8:
            r10 = r6
        Ld9:
            if (r3 == 0) goto Ldf
            java.lang.String r6 = r3.getTitle()
        Ldf:
            r15 = r6
            if (r3 == 0) goto Leb
            boolean r6 = p242la.C5335f0.C(r3)
            if (r6 != r14) goto Leb
            r20 = r14
            goto Led
        Leb:
            r20 = r12
        Led:
            r22 = 0
            r23 = 0
            java.lang.String r11 = r0.f64076a
            r6 = r12
            java.lang.String r12 = r0.f64077b
            r14 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r21 = 0
            r24 = 30608(0x7790, float:4.2891E-41)
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            r8.t(r9)
            r7 = r9
        L10a:
            la.v0 r7 = (p242la.C5382v0) r7
            r8.Y(r6)
            int r1 = r1 >> 3
            r9 = r1 & 7280(0x1c70, float:1.0201E-41)
            r6 = 0
            r25 = r7
            r7 = r4
            r4 = r25
            b(r4, r5, r6, r7, r8, r9)
        L11c:
            z0.S0 r7 = r8.a0()
            if (r7 == 0) goto L131
            la.I0 r0 = new la.I0
            r1 = r26
            r4 = r29
            r5 = r30
            r6 = r31
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        L131:
            return
    }

    public static final void h(p268mh.C5525w r25, p242la.C5382v0 r26, float r27, p242la.i2 r28, p506z0.InterfaceC6988n r29, int r30) {
            r2 = r26
            r3 = r27
            java.lang.String r0 = "orientation"
            r4 = r28
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = 1757355896(0x68bf1f78, float:7.22042E24)
            r1 = r29
            z0.q r9 = r1.i(r0)
            r1 = r25
            boolean r0 = r9.O(r1)
            r11 = 2
            if (r0 == 0) goto L1f
            r0 = 4
            goto L20
        L1f:
            r0 = r11
        L20:
            r0 = r30 | r0
            boolean r5 = r9.O(r2)
            if (r5 == 0) goto L2b
            r5 = 32
            goto L2d
        L2b:
            r5 = 16
        L2d:
            r0 = r0 | r5
            boolean r5 = r9.d(r3)
            if (r5 == 0) goto L37
            r5 = 256(0x100, float:3.59E-43)
            goto L39
        L37:
            r5 = 128(0x80, float:1.8E-43)
        L39:
            r0 = r0 | r5
            r5 = r0 & 1171(0x493, float:1.641E-42)
            r6 = 1170(0x492, float:1.64E-42)
            if (r5 != r6) goto L4c
            boolean r5 = r9.j()
            if (r5 != 0) goto L47
            goto L4c
        L47:
            r9.I()
            goto L1fa
        L4c:
            r12 = 1
            java.lang.String r5 = r2.f64196e
            if (r5 == 0) goto L5a
            boolean r5 = Gj.A.Q(r5)
            if (r5 == 0) goto L58
            goto L5a
        L58:
            r14 = 0
            goto L5b
        L5a:
            r14 = r12
        L5b:
            long r5 = Rb.C1872a.b(r9)
            int[] r7 = la.T0.a.f63744a
            int r8 = r4.ordinal()
            r8 = r7[r8]
            if (r8 == r12) goto L75
            if (r8 != r11) goto L6f
            la.j2 r8 = p242la.T0.f63743b
        L6d:
            r15 = r8
            goto L78
        L6f:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L75:
            la.j2 r8 = p242la.T0.f63742a
            goto L6d
        L78:
            int r8 = r4.ordinal()
            r7 = r7[r8]
            if (r7 == r12) goto L8d
            if (r7 != r11) goto L87
            float r7 = p242la.g2.f63979h
            float r7 = r3 - r7
            goto L93
        L87:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L8d:
            float r7 = p242la.g2.f63977f
            float r7 = r7 + r3
            float r8 = p242la.g2.f63973b
            float r7 = r7 + r8
        L93:
            O1.f r8 = new O1.f
            r8.<init>(r7)
            float r7 = p242la.g2.f63980i
            O1.f r10 = new O1.f
            r10.<init>(r7)
            int r7 = r8.compareTo(r10)
            if (r7 >= 0) goto La6
            r8 = r10
        La6:
            O0.i$a r7 = O0.i.a.f14365a
            r10 = 1065353216(0x3f800000, float:1.0)
            O0.i r10 = S.C2062f1.e(r7, r10)
            float r8 = r8.f14397a
            O0.i r8 = S.C2062f1.f(r10, r8)
            O0.e$a r10 = O0.c.a.f14351n
            S.e$b r11 = S.C2057e.f18734d
            r12 = 54
            S.z r10 = S.C2099x.a(r11, r10, r9, r12)
            long r11 = r9.f86140T
            int r11 = java.lang.Long.hashCode(r11)
            z0.J0 r12 = r9.T()
            O0.i r8 = O0.h.c(r8, r9)
            o1.g$a r17 = p291o1.InterfaceC5563g.f66765I
            r17.getClass()
            o1.E$a r13 = p291o1.InterfaceC5563g.a.f66767b
            r9.G()
            r22 = r0
            boolean r0 = r9.f86139S
            if (r0 == 0) goto Le0
            r9.H(r13)
            goto Le3
        Le0:
            r9.r()
        Le3:
            o1.g$a$c r0 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r10, r0, r9)
            o1.g$a$e r10 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r12, r10, r9)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            o1.g$a$b r12 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r9, r11, r12)
            o1.g$a$a r11 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r9, r11)
            r18 = r5
            o1.g$a$d r5 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r8, r5, r9)
            r6 = 334748460(0x13f3db2c, float:6.1557944E-27)
            r9.P(r6)
            java.lang.String r6 = r2.f64204n
            if (r6 == 0) goto L12f
            int r8 = r22 << 6
            r8 = r8 & 896(0x380, float:1.256E-42)
            r20 = r5
            r5 = 0
            r21 = r10
            r10 = r8
            oi.a<kotlin.Unit> r8 = r2.f64205o
            r3 = r7
            r7 = r1
            r1 = r3
            r23 = r18
            r4 = r20
            r3 = r21
            p242la.C5376t0.c(r5, r6, r7, r8, r9, r10)
            float r5 = r15.f64027a
            O0.i r5 = S.C2062f1.f(r1, r5)
            E1.M.c(r5, r9)
        L12d:
            r5 = 0
            goto L135
        L12f:
            r4 = r5
            r1 = r7
            r3 = r10
            r23 = r18
            goto L12d
        L135:
            r9.Y(r5)
            r6 = 0
            if (r14 != 0) goto L181
            r0 = 1787623240(0x6a8cf748, float:8.520868E25)
            r9.P(r0)
            float r0 = p242la.g2.f63975d
            O0.i r0 = S.C2062f1.s(r1, r0)
            float r3 = p242la.g2.f63976e
            r4 = 1
            O0.i r0 = S.C2062f1.h(r0, r6, r3, r4)
            m1.k$a$e r10 = p252m1.InterfaceC5453k.a.f64980b
            com.apple.android.music.common.coil.a r3 = com.apple.android.music.common.coil.a.PNG
            java.lang.String r3 = r3.a()
            j7.a r6 = p199j7.a.BOUNDED_BOX
            java.lang.String r8 = r6.a()
            r17 = 0
            r19 = 221238(0x36036, float:3.1002E-40)
            r6 = 1077936128(0x40400000, float:3.0)
            java.lang.String r7 = r2.f64196e
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r20 = 0
            r21 = 8128(0x1fc0, float:1.139E-41)
            r18 = r5
            r5 = r0
            r0 = r18
            r18 = r9
            r9 = r3
            Sb.F0.a(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            r9 = r18
            r9.Y(r0)
            goto L1e6
        L181:
            r7 = r5
            r5 = 1
            java.lang.String r8 = r2.f64198g
            if (r8 == 0) goto L1dd
            boolean r10 = Gj.A.Q(r8)
            if (r10 == 0) goto L18e
            goto L1dd
        L18e:
            r10 = 1788405711(0x6a98e7cf, float:9.2425705E25)
            r9.P(r10)
            z0.E1 r10 = Rb.n.f17008c
            java.lang.Object r10 = r9.y(r10)
            bc.l r10 = (p036bc.l) r10
            float r10 = r10.f35817b
            r14 = 2
            O0.i r6 = S.O0.h(r1, r10, r6, r14)
            O0.e r10 = O0.c.a.f14343e
            m1.a0 r10 = S.C2076l.d(r10, r7)
            long r14 = r9.f86140T
            int r14 = java.lang.Long.hashCode(r14)
            z0.J0 r15 = r9.T()
            O0.i r6 = O0.h.c(r6, r9)
            r9.G()
            boolean r5 = r9.f86139S
            if (r5 == 0) goto L1c2
            r9.H(r13)
            goto L1c5
        L1c2:
            r9.r()
        L1c5:
            p506z0.H1.c(r10, r0, r9)
            p506z0.H1.c(r15, r3, r9)
            J3.C1366x.f(r14, r9, r12, r9, r11)
            p506z0.H1.c(r6, r4, r9)
            r0 = 0
            p242la.C5376t0.b(r7, r0, r8, r9)
            r4 = 1
            r9.Y(r4)
            r9.Y(r7)
            goto L1e6
        L1dd:
            r0 = 1788691128(0x6a9d42b8, float:9.505821E25)
            r9.P(r0)
            r9.Y(r7)
        L1e6:
            float r0 = p242la.g2.f63978g
            O0.i r0 = S.C2062f1.f(r1, r0)
            E1.M.c(r0, r9)
            r0 = r22 & 112(0x70, float:1.57E-43)
            r3 = r23
            a(r3, r2, r9, r0)
            r4 = 1
            r9.Y(r4)
        L1fa:
            z0.S0 r6 = r9.a0()
            if (r6 == 0) goto L20f
            la.G0 r0 = new la.G0
            r1 = r25
            r3 = r27
            r4 = r28
            r5 = r30
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f85921d = r0
        L20f:
            return
    }

    public static final void i(p242la.C5382v0 r31, java.lang.String r32, float r33, float r34, float r35, p268mh.C5525w r36, Sb.R2 r37, p308oi.a r38, p308oi.l r39, float r40, Y0.e r41, Y0.e r42, p308oi.a r43, boolean r44, p252m1.InterfaceC5453k r45, float r46, p506z0.InterfaceC6988n r47, int r48) {
            r1 = r31
            r2 = r32
            r0 = r33
            r12 = r36
            r13 = r40
            r14 = r41
            r15 = r42
            r3 = r43
            r4 = r44
            r5 = r46
            r8 = 1174425074(0x46004df2, float:8211.486)
            r9 = r47
            z0.q r9 = r9.i(r8)
            boolean r8 = r9.O(r1)
            if (r8 == 0) goto L25
            r8 = 4
            goto L26
        L25:
            r8 = 2
        L26:
            r8 = r48 | r8
            boolean r16 = r9.O(r2)
            r17 = 16
            if (r16 == 0) goto L33
            r16 = 32
            goto L35
        L33:
            r16 = r17
        L35:
            r8 = r8 | r16
            boolean r16 = r9.d(r0)
            r18 = 128(0x80, float:1.8E-43)
            if (r16 == 0) goto L42
            r16 = 256(0x100, float:3.59E-43)
            goto L44
        L42:
            r16 = r18
        L44:
            r8 = r8 | r16
            r6 = r34
            boolean r20 = r9.d(r6)
            r21 = 1024(0x400, float:1.435E-42)
            r22 = 2048(0x800, float:2.87E-42)
            if (r20 == 0) goto L55
            r20 = r22
            goto L57
        L55:
            r20 = r21
        L57:
            r8 = r8 | r20
            r10 = r35
            boolean r23 = r9.d(r10)
            r24 = 8192(0x2000, float:1.148E-41)
            r25 = 16384(0x4000, float:2.2959E-41)
            if (r23 == 0) goto L68
            r23 = r25
            goto L6a
        L68:
            r23 = r24
        L6a:
            r8 = r8 | r23
            boolean r23 = r9.O(r12)
            r26 = 65536(0x10000, float:9.1835E-41)
            if (r23 == 0) goto L77
            r23 = 131072(0x20000, float:1.83671E-40)
            goto L79
        L77:
            r23 = r26
        L79:
            r8 = r8 | r23
            r7 = r37
            boolean r27 = r9.O(r7)
            if (r27 == 0) goto L86
            r27 = 1048576(0x100000, float:1.469368E-39)
            goto L88
        L86:
            r27 = 524288(0x80000, float:7.34684E-40)
        L88:
            r8 = r8 | r27
            r11 = r38
            boolean r28 = r9.C(r11)
            if (r28 == 0) goto L95
            r28 = 8388608(0x800000, float:1.1754944E-38)
            goto L97
        L95:
            r28 = 4194304(0x400000, float:5.877472E-39)
        L97:
            r8 = r8 | r28
            r2 = r39
            boolean r28 = r9.C(r2)
            if (r28 == 0) goto La4
            r28 = 67108864(0x4000000, float:1.5046328E-36)
            goto La6
        La4:
            r28 = 33554432(0x2000000, float:9.403955E-38)
        La6:
            r8 = r8 | r28
            boolean r28 = r9.d(r13)
            if (r28 == 0) goto Lb1
            r28 = 536870912(0x20000000, float:1.0842022E-19)
            goto Lb3
        Lb1:
            r28 = 268435456(0x10000000, float:2.524355E-29)
        Lb3:
            r28 = r8 | r28
            boolean r8 = r9.C(r14)
            if (r8 == 0) goto Lbd
            r8 = 4
            goto Lbe
        Lbd:
            r8 = 2
        Lbe:
            r29 = 72
            r8 = r29 | r8
            boolean r29 = r9.C(r15)
            if (r29 == 0) goto Lca
            r17 = 32
        Lca:
            r8 = r8 | r17
            boolean r17 = r9.C(r3)
            if (r17 == 0) goto Ld4
            r18 = 256(0x100, float:3.59E-43)
        Ld4:
            r8 = r8 | r18
            boolean r17 = r9.c(r4)
            if (r17 == 0) goto Lde
            r21 = r22
        Lde:
            r8 = r8 | r21
            r11 = r45
            boolean r17 = r9.O(r11)
            if (r17 == 0) goto Lea
            r24 = r25
        Lea:
            r8 = r8 | r24
            boolean r17 = r9.d(r5)
            if (r17 == 0) goto Lf4
            r26 = 131072(0x20000, float:1.83671E-40)
        Lf4:
            r8 = r8 | r26
            r17 = 306783379(0x12492493, float:6.34695E-28)
            r2 = r28 & r17
            r4 = 306783378(0x12492492, float:6.3469493E-28)
            if (r2 != r4) goto L118
            r2 = 74899(0x12493, float:1.04956E-40)
            r2 = r2 & r8
            r4 = 74898(0x12492, float:1.04954E-40)
            if (r2 != r4) goto L118
            boolean r2 = r9.j()
            if (r2 != 0) goto L110
            goto L118
        L110:
            r9.I()
            r7 = r9
            r0 = r12
            r12 = r1
            goto L32b
        L118:
            O0.i$a r2 = O0.i.a.f14365a
            r4 = 1065353216(0x3f800000, float:1.0)
            O0.i r6 = S.C2062f1.e(r2, r4)
            S.e$l r4 = S.C2057e.f18733c
            O0.e$a r7 = O0.c.a.f14350m
            r11 = 0
            S.z r4 = S.C2099x.a(r4, r7, r9, r11)
            long r11 = r9.f86140T
            int r11 = java.lang.Long.hashCode(r11)
            z0.J0 r12 = r9.T()
            O0.i r6 = O0.h.c(r6, r9)
            o1.g$a r17 = p291o1.InterfaceC5563g.f66765I
            r17.getClass()
            o1.E$a r7 = p291o1.InterfaceC5563g.a.f66767b
            r9.G()
            boolean r10 = r9.f86139S
            if (r10 == 0) goto L149
            r9.H(r7)
            goto L14c
        L149:
            r9.r()
        L14c:
            o1.g$a$c r10 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r4, r10, r9)
            o1.g$a$e r4 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r12, r4, r9)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            o1.g$a$b r12 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r9, r11, r12)
            o1.g$a$a r11 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r9, r11)
            o1.g$a$d r1 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r6, r1, r9)
            r6 = 1065353216(0x3f800000, float:1.0)
            O0.i r5 = S.C2062f1.e(r2, r6)
            O0.i r5 = S.C2062f1.f(r5, r0)
            r6 = 145348081(0x8a9d5f1, float:1.0221615E-33)
            r9.P(r6)
            z0.n$a$a r6 = p506z0.InterfaceC6988n.a.f86081a
            if (r44 == 0) goto L1da
            r0 = 145350721(0x8a9e041, float:1.0224039E-33)
            r9.P(r0)
            r0 = r8 & 14
            r13 = 4
            if (r0 == r13) goto L191
            boolean r0 = r9.C(r14)
            if (r0 == 0) goto L18f
            goto L191
        L18f:
            r0 = 0
            goto L192
        L191:
            r0 = 1
        L192:
            r13 = r8 & 896(0x380, float:1.256E-42)
            r21 = r0
            r0 = 256(0x100, float:3.59E-43)
            if (r13 != r0) goto L19c
            r0 = 1
            goto L19d
        L19c:
            r0 = 0
        L19d:
            r0 = r21 | r0
            r13 = r8 & 112(0x70, float:1.57E-43)
            r21 = r0
            r0 = 32
            if (r13 == r0) goto L1b0
            boolean r0 = r9.C(r15)
            if (r0 == 0) goto L1ae
            goto L1b0
        L1ae:
            r0 = 0
            goto L1b1
        L1b0:
            r0 = 1
        L1b1:
            r0 = r21 | r0
            java.lang.Object r13 = r9.A()
            if (r0 != 0) goto L1bb
            if (r13 != r6) goto L1c4
        L1bb:
            Ck.A r13 = new Ck.A
            r0 = 1
            r13.<init>(r14, r3, r15, r0)
            r9.t(r13)
        L1c4:
            oi.l r13 = (p308oi.l) r13
            r0 = 0
            r9.Y(r0)
            O0.i r13 = S0.l.b(r2, r13)
            r0 = r36
            r18 = r8
            r3 = 0
            r8 = 6
            O0.i r13 = Gj.f.k(r13, r0, r3, r8)
        L1d8:
            r8 = 0
            goto L1e1
        L1da:
            r0 = r36
            r18 = r8
            r3 = 0
            r13 = r2
            goto L1d8
        L1e1:
            r9.Y(r8)
            O0.i r5 = r5.d1(r13)
            if (r32 == 0) goto L2bc
            r3 = 212076671(0xca4087f, float:2.5273314E-31)
            r9.P(r3)
            O0.i r3 = Kf.f.g(r5)
            O0.e r5 = O0.c.a.f14343e
            m1.a0 r5 = S.C2076l.d(r5, r8)
            r20 = 57344(0xe000, float:8.0356E-41)
            long r13 = r9.f86140T
            int r13 = java.lang.Long.hashCode(r13)
            z0.J0 r14 = r9.T()
            O0.i r3 = O0.h.c(r3, r9)
            r9.G()
            boolean r8 = r9.f86139S
            if (r8 == 0) goto L216
            r9.H(r7)
            goto L219
        L216:
            r9.r()
        L219:
            p506z0.H1.c(r5, r10, r9)
            p506z0.H1.c(r14, r4, r9)
            J3.C1366x.f(r13, r9, r12, r9, r11)
            p506z0.H1.c(r3, r1, r9)
            r13 = r40
            O0.i r1 = S.C2062f1.f(r2, r13)
            r3 = 1073741824(0x40000000, float:2.0)
            r4 = 1
            O0.i r1 = S.J0.a(r1, r3, r4)
            r3 = 1060367845(0x3f33ede5, float:0.70284873)
            r9.P(r3)
            r3 = 458752(0x70000, float:6.42848E-40)
            r3 = r18 & r3
            r5 = 131072(0x20000, float:1.83671E-40)
            if (r3 != r5) goto L242
            r3 = r4
            goto L243
        L242:
            r3 = 0
        L243:
            java.lang.Object r5 = r9.A()
            if (r3 != 0) goto L24f
            if (r5 != r6) goto L24c
            goto L24f
        L24c:
            r3 = r46
            goto L259
        L24f:
            la.M0 r5 = new la.M0
            r3 = r46
            r5.<init>(r3)
            r9.t(r5)
        L259:
            oi.l r5 = (p308oi.l) r5
            r8 = 0
            r9.Y(r8)
            O0.i r1 = V0.L.a(r1, r5)
            r12 = r31
            r16 = r4
            java.lang.String r4 = r12.f64198g
            Sb.O1 r7 = Sb.O1.PlainTexture
            r5 = r28 & 112(0x70, float:1.57E-43)
            r6 = 221184(0x36000, float:3.09945E-40)
            r5 = r5 | r6
            r19 = 6
            int r6 = r28 >> 6
            r10 = 3670016(0x380000, float:5.142788E-39)
            r6 = r6 & r10
            r10 = r5 | r6
            java.lang.String r5 = r12.f64192a
            java.lang.String r6 = "EditorialHero"
            r11 = 0
            r3 = r32
            r8 = r39
            r14 = r2
            r47 = r18
            r2 = r1
            r1 = 1065353216(0x3f800000, float:1.0)
            Sb.V1.a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r21 = r9
            O0.i r19 = S.C2062f1.d(r14, r1)
            int r2 = r28 >> 18
            r2 = r2 & 14
            r2 = r2 | 3072(0xc00, float:4.305E-42)
            r8 = 6
            int r3 = r47 >> 6
            r3 = r3 & 896(0x380, float:1.256E-42)
            r2 = r2 | r3
            int r3 = r28 >> 9
            r3 = r3 & r20
            r22 = r2 | r3
            int r2 = r12.f64197f
            r16 = r37
            r20 = r38
            r18 = r45
            r17 = r2
            Sb.V2.a(r16, r17, r18, r19, r20, r21, r22)
            r7 = r21
            r9 = 1
            r7.Y(r9)
            r10 = 0
            r7.Y(r10)
            goto L2f5
        L2bc:
            r12 = r31
            r13 = r40
            r14 = r2
            r10 = r8
            r7 = r9
            r47 = r18
            r1 = 1065353216(0x3f800000, float:1.0)
            r8 = 6
            r9 = 1
            r20 = 57344(0xe000, float:8.0356E-41)
            r2 = 214946837(0xccfd415, float:3.2021042E-31)
            r7.P(r2)
            int r2 = r12.f64197f
            int r3 = r28 >> 18
            r3 = r3 & 14
            int r4 = r47 >> 6
            r4 = r4 & 896(0x380, float:1.256E-42)
            r3 = r3 | r4
            int r4 = r28 >> 9
            r4 = r4 & r20
            r22 = r3 | r4
            r16 = r37
            r20 = r38
            r18 = r45
            r17 = r2
            r19 = r5
            r21 = r7
            Sb.V2.a(r16, r17, r18, r19, r20, r21, r22)
            r7.Y(r10)
        L2f5:
            r2 = 145501988(0x8ac2f24, float:1.0362956E-33)
            r7.P(r2)
            if (r44 == 0) goto L325
            O0.i r1 = S.C2062f1.e(r14, r1)
            r3 = 0
            O0.i r6 = Gj.f.k(r1, r0, r3, r8)
            Y0.i r1 = Y0.e.f26541y
            int r1 = r47 >> 3
            r1 = r1 & 14
            r2 = 8
            r1 = r1 | r2
            int r2 = r28 >> 3
            r3 = r2 & 112(0x70, float:1.57E-43)
            r1 = r1 | r3
            r3 = r2 & 896(0x380, float:1.256E-42)
            r1 = r1 | r3
            r2 = r2 & 7168(0x1c00, float:1.0045E-41)
            r8 = r1 | r2
            r3 = r33
            r4 = r34
            r5 = r35
            r2 = r15
            p242la.C5365p0.d(r2, r3, r4, r5, r6, r7, r8)
        L325:
            r7.Y(r10)
            r7.Y(r9)
        L32b:
            z0.S0 r1 = r7.a0()
            if (r1 == 0) goto L35c
            la.N0 r0 = new la.N0
            r2 = r32
            r3 = r33
            r4 = r34
            r5 = r35
            r6 = r36
            r7 = r37
            r8 = r38
            r9 = r39
            r11 = r41
            r14 = r44
            r15 = r45
            r16 = r46
            r17 = r48
            r30 = r1
            r1 = r12
            r10 = r13
            r12 = r42
            r13 = r43
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r1 = r30
            r1.f85921d = r0
        L35c:
            return
    }
}
