package p057cb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class L0 {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f36751a = null;

        static {
                com.apple.android.music.model.SocialProfileStatus[] r0 = com.apple.android.music.model.SocialProfileStatus.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.model.SocialProfileStatus r1 = com.apple.android.music.model.SocialProfileStatus.PROFILE_FOLLOWING     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.model.SocialProfileStatus r1 = com.apple.android.music.model.SocialProfileStatus.PROFILE_FOLLOW_REQUESTED     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.model.SocialProfileStatus r1 = com.apple.android.music.model.SocialProfileStatus.PROFILE_SELF     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                cb.L0.a.f36751a = r0
                return
        }
    }

    public static final void a(p308oi.a<kotlin.Unit> r11, p506z0.InterfaceC6988n r12, int r13) {
            r0 = -920593921(0xffffffffc920d9ff, float:-658847.94)
            z0.q r8 = r12.i(r0)
            boolean r12 = r8.C(r11)
            r0 = 2
            if (r12 == 0) goto L10
            r12 = 4
            goto L11
        L10:
            r12 = r0
        L11:
            r12 = r12 | r13
            r1 = r12 & 3
            if (r1 != r0) goto L23
            boolean r0 = r8.j()
            if (r0 != 0) goto L1d
            goto L23
        L1d:
            r8.I()
            r2 = r11
            goto Lb6
        L23:
            O0.i$a r0 = O0.i.a.f14365a
            r1 = 1065353216(0x3f800000, float:1.0)
            O0.i r1 = S.C2062f1.e(r0, r1)
            r2 = 2131165414(0x7f0700e6, float:1.7945044E38)
            float r3 = E1.M.f(r8, r2)
            float r2 = E1.M.f(r8, r2)
            float r4 = p057cb.A.f36654k
            r5 = 2131165647(0x7f0701cf, float:1.7945517E38)
            float r5 = E1.M.f(r8, r5)
            O0.i r1 = S.O0.i(r1, r3, r4, r2, r5)
            O0.e$a r2 = O0.c.a.f14351n
            S.e$l r3 = S.C2057e.f18733c
            r4 = 48
            S.z r2 = S.C2099x.a(r3, r2, r8, r4)
            long r3 = r8.f86140T
            int r3 = java.lang.Long.hashCode(r3)
            z0.J0 r4 = r8.T()
            O0.i r1 = O0.h.c(r1, r8)
            o1.g$a r5 = p291o1.InterfaceC5563g.f66765I
            r5.getClass()
            o1.E$a r5 = p291o1.InterfaceC5563g.a.f66767b
            r8.G()
            boolean r6 = r8.f86139S
            if (r6 == 0) goto L6d
            r8.H(r5)
            goto L70
        L6d:
            r8.r()
        L70:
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
            r1 = 2132018530(0x7f140562, float:1.967537E38)
            java.lang.String r1 = O1.q.s(r8, r1)
            z0.E1 r2 = Rb.n.f17009d
            java.lang.Object r2 = r8.y(r2)
            bc.a r2 = (p036bc.a) r2
            long r5 = r2.f35623J
            float r2 = p057cb.A.l
            O0.i r3 = S.C2062f1.f(r0, r2)
            int r12 = r12 << 3
            r12 = r12 & 112(0x70, float:1.57E-43)
            r9 = r12 | 384(0x180, float:5.38E-43)
            r4 = 0
            r7 = 0
            r10 = 40
            r2 = r11
            Sb.C2288t3.a(r1, r2, r3, r4, r5, r7, r8, r9, r10)
            r11 = 1
            r8.Y(r11)
        Lb6:
            z0.S0 r11 = r8.a0()
            if (r11 == 0) goto Lc4
            cb.C0 r12 = new cb.C0
            r0 = 0
            r12.<init>(r13, r0, r2)
            r11.f85921d = r12
        Lc4:
            return
    }

    public static final void b(p308oi.a r34, int r35, p506z0.InterfaceC6988n r36, int r37) {
            r0 = r34
            r1 = r35
            r2 = r37
            r3 = 1529274853(0x5b26e1e5, float:4.697322E16)
            r4 = r36
            z0.q r9 = r4.i(r3)
            boolean r3 = r9.e(r1)
            r4 = 2
            if (r3 == 0) goto L18
            r3 = 4
            goto L19
        L18:
            r3 = r4
        L19:
            r3 = r3 | r2
            boolean r5 = r9.C(r0)
            r6 = 32
            if (r5 == 0) goto L24
            r5 = r6
            goto L26
        L24:
            r5 = 16
        L26:
            r3 = r3 | r5
            r5 = r3 & 19
            r7 = 18
            if (r5 != r7) goto L39
            boolean r5 = r9.j()
            if (r5 != 0) goto L34
            goto L39
        L34:
            r9.I()
            goto L1c6
        L39:
            O0.i$a r5 = O0.i.a.f14365a
            r7 = 1065353216(0x3f800000, float:1.0)
            O0.i r8 = S.C2062f1.e(r5, r7)
            float r10 = p057cb.A.f36652i
            O0.i r8 = S.C2062f1.f(r8, r10)
            r10 = 2131100656(0x7f0603f0, float:1.78137E38)
            long r10 = p411u1.a.a(r9, r10)
            V0.a0$a r12 = V0.a0.f23213a
            O0.i r13 = K.C1565w.b(r8, r10, r12)
            r8 = 1504242157(0x59a8e9ed, float:5.943125E15)
            r9.P(r8)
            r3 = r3 & 112(0x70, float:1.57E-43)
            r8 = 0
            r10 = 1
            if (r3 != r6) goto L62
            r3 = r10
            goto L63
        L62:
            r3 = r8
        L63:
            java.lang.Object r6 = r9.A()
            if (r3 != 0) goto L6d
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r6 != r3) goto L76
        L6d:
            cb.B0 r6 = new cb.B0
            r3 = 0
            r6.<init>(r3, r0)
            r9.t(r6)
        L76:
            r17 = r6
            oi.a r17 = (p308oi.a) r17
            r9.Y(r8)
            r15 = 0
            r16 = 0
            r14 = 0
            r18 = 15
            O0.i r3 = K.U.c(r13, r14, r15, r16, r17, r18)
            r6 = 2131165498(0x7f07013a, float:1.7945215E38)
            float r6 = E1.M.f(r9, r6)
            r8 = 0
            O0.i r3 = S.O0.h(r3, r6, r8, r4)
            O0.e$b r4 = O0.c.a.f14349k
            S.e$k r6 = S.C2057e.f18731a
            r8 = 48
            S.a1 r4 = S.Y0.a(r6, r4, r9, r8)
            long r11 = r9.f86140T
            int r6 = java.lang.Long.hashCode(r11)
            z0.J0 r8 = r9.T()
            O0.i r3 = O0.h.c(r3, r9)
            o1.g$a r11 = p291o1.InterfaceC5563g.f66765I
            r11.getClass()
            o1.E$a r11 = p291o1.InterfaceC5563g.a.f66767b
            r9.G()
            boolean r12 = r9.f86139S
            if (r12 == 0) goto Lbd
            r9.H(r11)
            goto Lc0
        Lbd:
            r9.r()
        Lc0:
            o1.g$a$c r11 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r4, r11, r9)
            o1.g$a$e r4 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r8, r4, r9)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r6)
            o1.g$a$b r6 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r9, r4, r6)
            o1.g$a$a r4 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r9, r4)
            o1.g$a$d r4 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r3, r4, r9)
            r3 = 2132019861(0x7f140a95, float:1.9678069E38)
            java.lang.String r4 = O1.q.s(r9, r3)
            z0.E1 r3 = Rb.n.f17010e
            java.lang.Object r6 = r9.y(r3)
            bc.g r6 = (p036bc.g) r6
            g8.a r6 = r6.f35707j
            z1.X r24 = r6.d(r9)
            z0.E1 r6 = Rb.n.f17009d
            java.lang.Object r8 = r9.y(r6)
            bc.a r8 = (p036bc.a) r8
            long r11 = r8.f35667z
            double r13 = (double) r7
            r15 = 0
            int r8 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r8 <= 0) goto L105
        L103:
            r8 = r5
            goto L10b
        L105:
            java.lang.String r8 = "invalid weight; must be greater than zero"
            T.a.a(r8)
            goto L103
        L10b:
            S.x0 r5 = new S.x0
            r5.<init>(r7, r10)
            r23 = 0
            r26 = 0
            r7 = r8
            r25 = r9
            r8 = 0
            r13 = r10
            r10 = 0
            r14 = r6
            r32 = r11
            r12 = r7
            r6 = r32
            r11 = 0
            r15 = r12
            r12 = 0
            r16 = r13
            r17 = r14
            r13 = 0
            r18 = r15
            r15 = 0
            r19 = r16
            r16 = 0
            r21 = r17
            r20 = r18
            r17 = 0
            r22 = r19
            r19 = 0
            r27 = r20
            r20 = 0
            r28 = r21
            r21 = 0
            r29 = r22
            r22 = 0
            r30 = r27
            r27 = 0
            r31 = r28
            r28 = 131064(0x1fff8, float:1.8366E-40)
            r0 = r30
            r1 = r31
            p446w0.S5.b(r4, r5, r6, r8, r10, r11, r12, r13, r15, r16, r17, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            r9 = r25
            java.lang.String r4 = java.lang.String.valueOf(r35)
            java.lang.Object r3 = r9.y(r3)
            bc.g r3 = (p036bc.g) r3
            g8.a r3 = r3.f35713q
            z1.X r24 = r3.d(r9)
            java.lang.Object r3 = r9.y(r1)
            bc.a r3 = (p036bc.a) r3
            long r6 = r3.f35614A
            r23 = 0
            r26 = 0
            r5 = 0
            r25 = r9
            r8 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r27 = 0
            r28 = 131066(0x1fffa, float:1.83663E-40)
            p446w0.S5.b(r4, r5, r6, r8, r10, r11, r12, r13, r15, r16, r17, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            r9 = r25
            float r3 = p057cb.A.f36655m
            O0.i r3 = S.C2062f1.s(r0, r3)
            E1.M.c(r3, r9)
            r3 = 2131231969(0x7f0804e1, float:1.8080034E38)
            r4 = 6
            Z0.c r4 = p411u1.c.a(r3, r9, r4)
            java.lang.Object r1 = r9.y(r1)
            bc.a r1 = (p036bc.a) r1
            long r7 = r1.f35642b
            float r1 = p057cb.A.f36653j
            O0.i r0 = S.C2062f1.n(r0, r1)
            float r1 = p057cb.A.f36656n
            O0.i r6 = S.O0.f(r0, r1)
            r11 = 0
            r5 = 0
            r10 = 440(0x1b8, float:6.17E-43)
            p446w0.R1.b(r4, r5, r6, r7, r9, r10, r11)
            r13 = 1
            r9.Y(r13)
        L1c6:
            z0.S0 r0 = r9.a0()
            if (r0 == 0) goto L1d7
            Sb.Y0 r1 = new Sb.Y0
            r3 = r34
            r4 = r35
            r1.<init>(r4, r2, r3)
            r0.f85921d = r1
        L1d7:
            return
    }

    public static final void c(p506z0.InterfaceC6988n r27, int r28) {
            r0 = r28
            r1 = 538974655(0x202019bf, float:1.3561046E-19)
            r2 = r27
            z0.q r1 = r2.i(r1)
            if (r0 != 0) goto L1a
            boolean r2 = r1.j()
            if (r2 != 0) goto L14
            goto L1a
        L14:
            r1.I()
            r23 = r1
            goto L74
        L1a:
            r2 = 2132019882(0x7f140aaa, float:1.9678111E38)
            java.lang.String r2 = O1.q.s(r1, r2)
            z0.E1 r3 = Rb.n.f17010e
            java.lang.Object r3 = r1.y(r3)
            bc.g r3 = (p036bc.g) r3
            g8.a r3 = r3.f35716t
            z1.X r22 = r3.d(r1)
            z0.E1 r3 = Rb.n.f17009d
            java.lang.Object r3 = r1.y(r3)
            bc.a r3 = (p036bc.a) r3
            long r4 = r3.f35614A
            O0.i$a r3 = O0.i.a.f14365a
            r6 = 1065353216(0x3f800000, float:1.0)
            O0.i r3 = S.C2062f1.e(r3, r6)
            r6 = 2131165647(0x7f0701cf, float:1.7945517E38)
            float r6 = E1.M.f(r1, r6)
            float r7 = p057cb.A.f36658p
            O0.i r3 = S.O0.g(r3, r6, r7)
            K1.h r14 = new K1.h
            r6 = 3
            r14.<init>(r6)
            r21 = 0
            r24 = 0
            r6 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r13 = 0
            r15 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r25 = 0
            r26 = 130040(0x1fbf8, float:1.82225E-40)
            r23 = r1
            p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
        L74:
            z0.S0 r1 = r23.a0()
            if (r1 == 0) goto L81
            cb.A0 r2 = new cb.A0
            r2.<init>(r0)
            r1.f85921d = r2
        L81:
            return
    }

    public static final void d(p013ab.c r40, p308oi.a<kotlin.Unit> r41, p308oi.a<kotlin.Unit> r42, p506z0.InterfaceC6988n r43, int r44) {
            r0 = r40
            r2 = r41
            r11 = r42
            r1 = -1386704965(0xffffffffad588fbb, float:-1.2310093E-11)
            r3 = r43
            z0.q r8 = r3.i(r1)
            boolean r1 = r8.O(r0)
            if (r1 == 0) goto L17
            r1 = 4
            goto L18
        L17:
            r1 = 2
        L18:
            r1 = r44 | r1
            boolean r3 = r8.C(r2)
            if (r3 == 0) goto L23
            r3 = 32
            goto L25
        L23:
            r3 = 16
        L25:
            r1 = r1 | r3
            boolean r3 = r8.C(r11)
            if (r3 == 0) goto L2f
            r3 = 256(0x100, float:3.59E-43)
            goto L31
        L2f:
            r3 = 128(0x80, float:1.8E-43)
        L31:
            r1 = r1 | r3
            r3 = r1 & 147(0x93, float:2.06E-43)
            r4 = 146(0x92, float:2.05E-43)
            if (r3 != r4) goto L46
            boolean r3 = r8.j()
            if (r3 != 0) goto L3f
            goto L46
        L3f:
            r8.I()
            r13 = r2
            r2 = r11
            goto L43a
        L46:
            O0.i$a r14 = O0.i.a.f14365a
            r3 = 1065353216(0x3f800000, float:1.0)
            O0.i r4 = S.C2062f1.e(r14, r3)
            java.util.WeakHashMap<android.view.View, S.w1> r5 = S.w1.f18866x
            S.w1 r5 = S.w1.a.c(r8)
            S.b r5 = r5.f18872f
            O0.i r15 = S.y1.c(r4, r5)
            float r17 = p057cb.A.f36644a
            float r19 = p057cb.A.f36651h
            r16 = 0
            r18 = 0
            r20 = 5
            O0.i r4 = S.O0.j(r15, r16, r17, r18, r19, r20)
            O0.e$a r5 = O0.c.a.f14351n
            S.e$l r6 = S.C2057e.f18733c
            r7 = 48
            S.z r5 = S.C2099x.a(r6, r5, r8, r7)
            long r6 = r8.f86140T
            int r6 = java.lang.Long.hashCode(r6)
            z0.J0 r7 = r8.T()
            O0.i r4 = O0.h.c(r4, r8)
            o1.g$a r9 = p291o1.InterfaceC5563g.f66765I
            r9.getClass()
            o1.E$a r9 = p291o1.InterfaceC5563g.a.f66767b
            r8.G()
            boolean r10 = r8.f86139S
            if (r10 == 0) goto L92
            r8.H(r9)
            goto L95
        L92:
            r8.r()
        L95:
            o1.g$a$c r10 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r5, r10, r8)
            o1.g$a$e r5 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r7, r5, r8)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            o1.g$a$b r7 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r8, r6, r7)
            o1.g$a$a r6 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r8, r6)
            o1.g$a$d r15 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r4, r15, r8)
            float r4 = p057cb.A.f36648e
            O0.i r4 = S.C2062f1.f(r14, r4)
            E1.M.c(r4, r8)
            float r4 = p057cb.A.f36645b
            O0.i r4 = S.C2062f1.n(r14, r4)
            O0.e r13 = O0.c.a.f14343e
            r3 = 0
            r38 = r1
            m1.a0 r1 = S.C2076l.d(r13, r3)
            r17 = r4
            long r3 = r8.f86140T
            int r3 = java.lang.Long.hashCode(r3)
            z0.J0 r4 = r8.T()
            r2 = r17
            O0.i r2 = O0.h.c(r2, r8)
            r8.G()
            boolean r11 = r8.f86139S
            if (r11 == 0) goto Le7
            r8.H(r9)
            goto Lea
        Le7:
            r8.r()
        Lea:
            p506z0.H1.c(r1, r10, r8)
            p506z0.H1.c(r4, r5, r8)
            J3.C1366x.f(r3, r8, r7, r8, r6)
            p506z0.H1.c(r2, r15, r8)
            S.q r1 = S.C2086q.f18836a
            r2 = 2131100528(0x7f060370, float:1.781344E38)
            long r2 = p411u1.a.a(r8, r2)
            V0.y r4 = new V0.y
            r4.<init>(r2)
            r2 = 2131100529(0x7f060371, float:1.7813442E38)
            long r2 = p411u1.a.a(r8, r2)
            V0.y r11 = new V0.y
            r11.<init>(r2)
            V0.y[] r2 = new V0.C2558y[]{r4, r11}
            java.util.List r2 = p042bi.o.t(r2)
            r3 = 14
            r11 = 0
            V0.S r2 = V0.AbstractC2555v.a.g(r2, r11, r11, r3)
            r3 = 1065353216(0x3f800000, float:1.0)
            O0.i r4 = S.C2062f1.d(r14, r3)
            a0.g r3 = p003a0.h.f28635a
            O0.i r4 = Kf.f.f(r4, r3)
            r11 = 0
            r12 = 6
            O0.i r2 = K.C1565w.a(r4, r2, r11, r12)
            r4 = 0
            m1.a0 r11 = S.C2076l.d(r13, r4)
            r17 = r13
            long r12 = r8.f86140T
            int r12 = java.lang.Long.hashCode(r12)
            z0.J0 r13 = r8.T()
            O0.i r2 = O0.h.c(r2, r8)
            r8.G()
            boolean r4 = r8.f86139S
            if (r4 == 0) goto L151
            r8.H(r9)
            goto L154
        L151:
            r8.r()
        L154:
            p506z0.H1.c(r11, r10, r8)
            p506z0.H1.c(r13, r5, r8)
            J3.C1366x.f(r12, r8, r7, r8, r6)
            p506z0.H1.c(r2, r15, r8)
            java.lang.String r2 = r0.f28946d
            r11 = 1
            java.lang.String r12 = r0.f28944b
            if (r2 == 0) goto L18f
            r2 = 89506755(0x555c3c3, float:1.00511676E-35)
            r8.P(r2)
            m1.k$a$a r6 = p252m1.InterfaceC5453k.a.f64979a
            r2 = 1065353216(0x3f800000, float:1.0)
            O0.i r2 = S.C2062f1.d(r14, r2)
            O0.i r5 = Kf.f.f(r2, r3)
            r7 = 0
            r9 = 1572912(0x180030, float:2.204119E-39)
            java.lang.String r3 = r0.f28946d
            r4 = 0
            r10 = 4024(0xfb8, float:5.639E-42)
            r2 = 0
            Y5.r.b(r3, r4, r5, r6, r7, r8, r9, r10)
            r8.Y(r2)
            r3 = r14
            r4 = r17
            r5 = 2
            goto L258
        L18f:
            r2 = 0
            r3 = 89869517(0x55b4ccd, float:1.03114366E-35)
            r8.P(r3)
            java.lang.CharSequence r3 = Gj.A.k0(r12)
            java.lang.String r3 = r3.toString()
            java.lang.String r4 = " "
            java.lang.String[] r4 = new java.lang.String[]{r4}
            r5 = 6
            java.util.List r3 = Gj.A.a0(r3, r4, r5)
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r3 = r3.iterator()
        L1b4:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L1cb
            java.lang.Object r5 = r3.next()
            r6 = r5
            java.lang.String r6 = (java.lang.String) r6
            int r6 = r6.length()
            if (r6 <= 0) goto L1b4
            r4.add(r5)
            goto L1b4
        L1cb:
            int r3 = r4.size()
            r5 = 2
            if (r3 < r5) goto L1ff
            java.lang.Object r3 = r4.get(r2)
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            char r3 = Gj.B.n0(r3)
            char r3 = java.lang.Character.toUpperCase(r3)
            java.lang.Object r4 = r4.get(r11)
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            char r4 = Gj.B.n0(r4)
            char r4 = java.lang.Character.toUpperCase(r4)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r3)
            r6.append(r4)
            java.lang.String r3 = r6.toString()
        L1fd:
            r13 = r3
            goto L21b
        L1ff:
            int r3 = r4.size()
            if (r3 != r11) goto L218
            java.lang.Object r3 = r4.get(r2)
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            char r3 = Gj.B.n0(r3)
            char r3 = java.lang.Character.toUpperCase(r3)
            java.lang.String r3 = java.lang.String.valueOf(r3)
            goto L1fd
        L218:
            java.lang.String r3 = ""
            goto L1fd
        L21b:
            z0.E1 r3 = Rb.n.f17010e
            java.lang.Object r3 = r8.y(r3)
            bc.g r3 = (p036bc.g) r3
            g8.a r3 = r3.f35699b
            z1.X r33 = r3.d(r8)
            long r15 = V0.C2558y.f23307e
            r32 = 0
            r35 = 384(0x180, float:5.38E-43)
            r3 = r14
            r14 = 0
            r4 = r17
            r17 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r36 = 0
            r37 = 131066(0x1fffa, float:1.83663E-40)
            r34 = r8
            p446w0.S5.b(r13, r14, r15, r17, r19, r20, r21, r22, r24, r25, r26, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37)
            r8.Y(r2)
        L258:
            r8.Y(r11)
            r6 = -331253608(0xffffffffec417898, float:-9.355687E26)
            r8.P(r6)
            boolean r6 = r0.f28949g
            if (r6 == 0) goto L2ef
            float r6 = p057cb.A.f36646c
            O0.i r6 = S.C2062f1.n(r3, r6)
            O0.e r7 = O0.c.a.f14347i
            O0.i r1 = r1.a(r6, r7)
            a0.g r6 = p003a0.h.f28635a
            O0.i r1 = Kf.f.f(r1, r6)
            z0.E1 r6 = Rb.n.f17009d
            java.lang.Object r6 = r8.y(r6)
            bc.a r6 = (p036bc.a) r6
            long r6 = r6.f35642b
            V0.a0$a r9 = V0.a0.f23213a
            O0.i r1 = K.C1565w.b(r1, r6, r9)
            m1.a0 r4 = S.C2076l.d(r4, r2)
            long r6 = r8.f86140T
            int r6 = java.lang.Long.hashCode(r6)
            z0.J0 r7 = r8.T()
            O0.i r1 = O0.h.c(r1, r8)
            o1.g$a r9 = p291o1.InterfaceC5563g.f66765I
            r9.getClass()
            o1.E$a r9 = p291o1.InterfaceC5563g.a.f66767b
            r8.G()
            boolean r10 = r8.f86139S
            if (r10 == 0) goto L2ab
            r8.H(r9)
            goto L2ae
        L2ab:
            r8.r()
        L2ae:
            o1.g$a$c r9 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r4, r9, r8)
            o1.g$a$e r4 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r7, r4, r8)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r6)
            o1.g$a$b r6 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r8, r4, r6)
            o1.g$a$a r4 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r8, r4)
            o1.g$a$d r4 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r1, r4, r8)
            r1 = 2131232388(0x7f080684, float:1.8080884E38)
            r4 = 6
            Z0.c r1 = p411u1.c.a(r1, r8, r4)
            long r6 = V0.C2558y.f23307e
            float r4 = p057cb.A.f36647d
            O0.i r4 = S.C2062f1.n(r3, r4)
            r10 = 0
            r9 = r5
            r5 = r4
            r4 = 0
            r13 = r9
            r9 = 3512(0xdb8, float:4.921E-42)
            r39 = r3
            r3 = r1
            r1 = r13
            r13 = r39
            p446w0.R1.b(r3, r4, r5, r6, r8, r9, r10)
            r8.Y(r11)
            goto L2f1
        L2ef:
            r13 = r3
            r1 = r5
        L2f1:
            r8.Y(r2)
            r8.Y(r11)
            float r3 = p057cb.A.f36649f
            O0.i r3 = S.C2062f1.f(r13, r3)
            E1.M.c(r3, r8)
            z0.E1 r3 = Rb.n.f17010e
            java.lang.Object r4 = r8.y(r3)
            bc.g r4 = (p036bc.g) r4
            g8.a r4 = r4.f35699b
            z1.X r33 = r4.d(r8)
            z0.E1 r4 = Rb.n.f17009d
            java.lang.Object r5 = r8.y(r4)
            bc.a r5 = (p036bc.a) r5
            long r5 = r5.f35667z
            r7 = 2131166147(0x7f0703c3, float:1.7946531E38)
            float r9 = E1.M.f(r8, r7)
            r10 = 0
            O0.i r14 = S.O0.h(r13, r9, r10, r1)
            r32 = 0
            r35 = 0
            r17 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r28 = 2
            r29 = 0
            r30 = 1
            r31 = 0
            r36 = 24960(0x6180, float:3.4976E-41)
            r37 = 110584(0x1aff8, float:1.54961E-40)
            r15 = r5
            r34 = r8
            r5 = r13
            r13 = r12
            p446w0.S5.b(r13, r14, r15, r17, r19, r20, r21, r22, r24, r25, r26, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37)
            r6 = -1264294164(0xffffffffb4a466ec, float:-3.0622266E-7)
            r8.P(r6)
            java.lang.String r6 = r0.f28945c
            if (r6 == 0) goto L3a8
            int r9 = r6.length()
            if (r9 != 0) goto L35e
            goto L3a8
        L35e:
            java.lang.String r9 = "@"
            java.lang.String r13 = r9.concat(r6)
            java.lang.Object r3 = r8.y(r3)
            bc.g r3 = (p036bc.g) r3
            g8.a r3 = r3.l
            z1.X r33 = r3.d(r8)
            java.lang.Object r3 = r8.y(r4)
            bc.a r3 = (p036bc.a) r3
            long r9 = r3.f35614A
            float r3 = E1.M.f(r8, r7)
            r6 = 0
            O0.i r14 = S.O0.h(r5, r3, r6, r1)
            r32 = 0
            r35 = 0
            r17 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r28 = 2
            r29 = 0
            r30 = 1
            r31 = 0
            r36 = 24960(0x6180, float:3.4976E-41)
            r37 = 110584(0x1aff8, float:1.54961E-40)
            r34 = r8
            r15 = r9
            p446w0.S5.b(r13, r14, r15, r17, r19, r20, r21, r22, r24, r25, r26, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37)
        L3a8:
            r8.Y(r2)
            float r3 = p057cb.A.f36650g
            O0.i r3 = S.C2062f1.f(r5, r3)
            E1.M.c(r3, r8)
            int[] r3 = cb.L0.a.f36751a
            com.apple.android.music.model.SocialProfileStatus r5 = r0.f28947e
            int r6 = r5.ordinal()
            r6 = r3[r6]
            r7 = 3
            if (r6 != r7) goto L3ef
            r1 = -1264275029(0xffffffffb4a4b1ab, float:-3.067665E-7)
            r8.P(r1)
            r1 = 2132019847(0x7f140a87, float:1.967804E38)
            java.lang.String r1 = O1.q.s(r8, r1)
            java.lang.Object r3 = r8.y(r4)
            bc.a r3 = (p036bc.a) r3
            long r5 = r3.f35623J
            Sb.u3 r7 = Sb.EnumC2295u3.Filled
            r3 = 196608(0x30000, float:2.75506E-40)
            r4 = r38 & 112(0x70, float:1.57E-43)
            r9 = r4 | r3
            r3 = 0
            r4 = 0
            r10 = 12
            r12 = r2
            r2 = r41
            Sb.C2288t3.a(r1, r2, r3, r4, r5, r7, r8, r9, r10)
            r13 = r2
            r8.Y(r12)
            r2 = r42
            goto L437
        L3ef:
            r13 = r41
            r12 = r2
            r2 = -1264265287(0xffffffffb4a4d7b9, float:-3.070434E-7)
            r8.P(r2)
            int r2 = r5.ordinal()
            r2 = r3[r2]
            if (r2 == r11) goto L40a
            if (r2 == r1) goto L406
            r2 = 2132019888(0x7f140ab0, float:1.9678124E38)
            goto L40d
        L406:
            r2 = 2132019885(0x7f140aad, float:1.9678118E38)
            goto L40d
        L40a:
            r2 = 2132019886(0x7f140aae, float:1.967812E38)
        L40d:
            java.lang.String r2 = O1.q.s(r8, r2)
            int r4 = r5.ordinal()
            r3 = r3[r4]
            if (r3 == r11) goto L421
            if (r3 == r1) goto L41e
            Sb.u3 r1 = Sb.EnumC2295u3.Filled
            goto L423
        L41e:
            Sb.u3 r1 = Sb.EnumC2295u3.OutlinedSecondary
            goto L423
        L421:
            Sb.u3 r1 = Sb.EnumC2295u3.OutlinedKey
        L423:
            int r3 = r38 >> 3
            r9 = r3 & 112(0x70, float:1.57E-43)
            r4 = 0
            r5 = 0
            r3 = 0
            r10 = 28
            r7 = r1
            r1 = r2
            r2 = r42
            Sb.C2288t3.a(r1, r2, r3, r4, r5, r7, r8, r9, r10)
            r8.Y(r12)
        L437:
            r8.Y(r11)
        L43a:
            z0.S0 r1 = r8.a0()
            if (r1 == 0) goto L449
            cb.z0 r3 = new cb.z0
            r12 = r44
            r3.<init>(r0, r13, r2, r12)
            r1.f85921d = r3
        L449:
            return
    }

    public static final void e(p013ab.g r45, p308oi.a r46, p308oi.a r47, p308oi.a r48, p308oi.a r49, p308oi.l r50, p308oi.q r51, p308oi.p r52, p308oi.l r53, p308oi.a r54, p308oi.l r55, p506z0.InterfaceC6988n r56, int r57) {
            r1 = r45
            r11 = r46
            r3 = r47
            r4 = r48
            r5 = r49
            r6 = r50
            r7 = r51
            r8 = r52
            r9 = r53
            r10 = r54
            r12 = r55
            java.lang.String r0 = "uiState"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "onBackClick"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "onEditClick"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "onFollowClick"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "onFollowRequestsClick"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "onSeeAllClick"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "onItemClick"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "onItemLongClick"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "onPersonClick"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "onFindMoreFriendsClick"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "onMenuClick"
            kotlin.jvm.internal.l.g(r12, r0)
            r0 = -860537262(0xffffffffccb53e52, float:-9.502376E7)
            r2 = r56
            z0.q r0 = r2.i(r0)
            boolean r2 = r0.O(r1)
            if (r2 == 0) goto L5e
            r2 = 4
            goto L5f
        L5e:
            r2 = 2
        L5f:
            r2 = r57 | r2
            boolean r16 = r0.C(r11)
            if (r16 == 0) goto L6a
            r16 = 32
            goto L6c
        L6a:
            r16 = 16
        L6c:
            r2 = r2 | r16
            boolean r16 = r0.C(r3)
            r39 = 14
            if (r16 == 0) goto L79
            r16 = 256(0x100, float:3.59E-43)
            goto L7b
        L79:
            r16 = 128(0x80, float:1.8E-43)
        L7b:
            r2 = r2 | r16
            boolean r16 = r0.C(r4)
            if (r16 == 0) goto L86
            r16 = 2048(0x800, float:2.87E-42)
            goto L88
        L86:
            r16 = 1024(0x400, float:1.435E-42)
        L88:
            r2 = r2 | r16
            boolean r16 = r0.C(r5)
            if (r16 == 0) goto L93
            r16 = 16384(0x4000, float:2.2959E-41)
            goto L95
        L93:
            r16 = 8192(0x2000, float:1.148E-41)
        L95:
            r2 = r2 | r16
            boolean r16 = r0.C(r6)
            if (r16 == 0) goto La0
            r16 = 131072(0x20000, float:1.83671E-40)
            goto La2
        La0:
            r16 = 65536(0x10000, float:9.1835E-41)
        La2:
            r2 = r2 | r16
            boolean r16 = r0.C(r7)
            if (r16 == 0) goto Lad
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto Laf
        Lad:
            r16 = 524288(0x80000, float:7.34684E-40)
        Laf:
            r2 = r2 | r16
            boolean r16 = r0.C(r8)
            if (r16 == 0) goto Lba
            r16 = 8388608(0x800000, float:1.1754944E-38)
            goto Lbc
        Lba:
            r16 = 4194304(0x400000, float:5.877472E-39)
        Lbc:
            r2 = r2 | r16
            boolean r16 = r0.C(r9)
            if (r16 == 0) goto Lc7
            r16 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lc9
        Lc7:
            r16 = 33554432(0x2000000, float:9.403955E-38)
        Lc9:
            r2 = r2 | r16
            boolean r16 = r0.C(r10)
            if (r16 == 0) goto Ld4
            r16 = 536870912(0x20000000, float:1.0842022E-19)
            goto Ld6
        Ld4:
            r16 = 268435456(0x10000000, float:2.524355E-29)
        Ld6:
            r2 = r2 | r16
            boolean r16 = r0.C(r12)
            if (r16 == 0) goto Le1
            r16 = 4
            goto Le3
        Le1:
            r16 = 2
        Le3:
            r23 = 306783379(0x12492493, float:6.34695E-28)
            r13 = r2 & r23
            r15 = 306783378(0x12492492, float:6.3469493E-28)
            r14 = 3
            if (r13 != r15) goto L100
            r13 = r16 & 3
            r15 = 2
            if (r13 != r15) goto L100
            boolean r13 = r0.j()
            if (r13 != 0) goto Lfa
            goto L100
        Lfa:
            r0.I()
            r15 = r0
            goto L3b1
        L100:
            boolean r13 = r1 instanceof ab.g.c
            if (r13 == 0) goto L10b
            r16 = r1
            ab.g$c r16 = (ab.g.c) r16
            r15 = r16
            goto L10c
        L10b:
            r15 = 0
        L10c:
            if (r15 == 0) goto L13c
            java.util.ArrayList r15 = r15.f28963a
            if (r15 == 0) goto L13c
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            java.util.Iterator r15 = r15.iterator()
        L11b:
            boolean r26 = r15.hasNext()
            if (r26 == 0) goto L131
            java.lang.Object r3 = r15.next()
            boolean r4 = r3 instanceof ab.f.c
            if (r4 == 0) goto L12c
            r14.add(r3)
        L12c:
            r3 = r47
            r4 = r48
            goto L11b
        L131:
            java.lang.Object r3 = p042bi.v.d0(r14)
            ab.f$c r3 = (ab.f.c) r3
            if (r3 == 0) goto L13c
            ab.c r3 = r3.f28955a
            goto L13d
        L13c:
            r3 = 0
        L13d:
            r4 = 1180032753(0x4655def1, float:13687.735)
            r0.P(r4)
            java.lang.Object r4 = r0.A()
            z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a
            if (r4 != r14) goto L153
            cb.P r4 = new cb.P
            r4.<init>()
            r0.t(r4)
        L153:
            cb.P r4 = (p057cb.P) r4
            r15 = 0
            r0.Y(r15)
            O0.i$a r15 = O0.i.a.f14365a
            r27 = r13
            r13 = 1065353216(0x3f800000, float:1.0)
            r40 = r3
            O0.i r3 = S.C2062f1.d(r15, r13)
            O0.e r13 = O0.c.a.f14339a
            r28 = r4
            r4 = 0
            m1.a0 r13 = S.C2076l.d(r13, r4)
            long r4 = r0.f86140T
            int r4 = java.lang.Long.hashCode(r4)
            z0.J0 r5 = r0.T()
            O0.i r3 = O0.h.c(r3, r0)
            o1.g$a r29 = p291o1.InterfaceC5563g.f66765I
            r29.getClass()
            r29 = r4
            o1.E$a r4 = p291o1.InterfaceC5563g.a.f66767b
            r0.G()
            boolean r6 = r0.f86139S
            if (r6 == 0) goto L190
            r0.H(r4)
            goto L193
        L190:
            r0.r()
        L193:
            o1.g$a$c r4 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r13, r4, r0)
            o1.g$a$e r4 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r5, r4, r0)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r29)
            o1.g$a$b r5 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r0, r4, r5)
            o1.g$a$a r4 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r0, r4)
            o1.g$a$d r4 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r3, r4, r0)
            S.q r3 = S.C2086q.f18836a
            mh.w r13 = Gj.f.m(r0)
            boolean r4 = r1 instanceof ab.g.b
            O0.e r5 = O0.c.a.f14343e
            if (r4 == 0) goto L1f4
            r2 = 1169474412(0x45b4c36c, float:5784.4277)
            r0.P(r2)
            z0.E1 r2 = Rb.n.f17009d
            java.lang.Object r2 = r0.y(r2)
            bc.a r2 = (p036bc.a) r2
            long r6 = r2.f35623J
            O0.i r14 = r3.a(r15, r5)
            r20 = 0
            r21 = 0
            r17 = 0
            r18 = 0
            r23 = 0
            r24 = 60
            r43 = r6
            r7 = r15
            r15 = r43
            r22 = r0
            r0 = 0
            r6 = 0
            p446w0.C6522w3.a(r14, r15, r17, r18, r20, r21, r22, r23, r24)
            r15 = r22
            r15.Y(r0)
            r11 = r0
        L1ee:
            r42 = r7
            r41 = r40
            goto L345
        L1f4:
            r7 = r15
            r6 = 0
            r15 = r0
            r0 = 0
            boolean r4 = r1 instanceof ab.g.a
            if (r4 == 0) goto L267
            r2 = 1169734378(0x45b8baea, float:5911.3643)
            r15.P(r2)
            r2 = 2132018567(0x7f140587, float:1.9675444E38)
            java.lang.String r14 = O1.q.s(r15, r2)
            z0.E1 r2 = Rb.n.f17010e
            java.lang.Object r2 = r15.y(r2)
            bc.g r2 = (p036bc.g) r2
            g8.a r2 = r2.l
            z1.X r34 = r2.d(r15)
            z0.E1 r2 = Rb.n.f17009d
            java.lang.Object r2 = r15.y(r2)
            bc.a r2 = (p036bc.a) r2
            long r0 = r2.f35614A
            O0.i r2 = r3.a(r7, r5)
            r3 = 2131165647(0x7f0701cf, float:1.7945517E38)
            float r3 = E1.M.f(r15, r3)
            O0.i r2 = S.O0.f(r2, r3)
            K1.h r3 = new K1.h
            r5 = 3
            r3.<init>(r5)
            r33 = 0
            r36 = 0
            r18 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r25 = 0
            r27 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r37 = 0
            r38 = 130040(0x1fbf8, float:1.82225E-40)
            r16 = r0
            r26 = r3
            r35 = r15
            r15 = r2
            p446w0.S5.b(r14, r15, r16, r18, r20, r21, r22, r23, r25, r26, r27, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38)
            r15 = r35
            r4 = 0
            r15.Y(r4)
            r11 = r4
            goto L1ee
        L267:
            r4 = r0
            if (r27 == 0) goto L3d5
            r0 = 1170385595(0x45c2aabb, float:6229.3413)
            r15.P(r0)
            r0 = 1065353216(0x3f800000, float:1.0)
            O0.i r1 = S.C2062f1.d(r7, r0)
            r0 = 6
            r3 = 0
            O0.i r16 = Gj.f.k(r1, r13, r3, r0)
            Sb.v r1 = Sb.C2298v.f20504a
            r1.getClass()
            r1 = 48
            r5 = 1
            S.T0 r25 = Sb.C2298v.d(r3, r15, r1, r5)
            r1 = 1146140736(0x4450b840, float:834.8789)
            r15.P(r1)
            r1 = r2 & 14
            r0 = 4
            if (r1 != r0) goto L295
            r0 = r5
            goto L296
        L295:
            r0 = r4
        L296:
            r1 = r2 & 896(0x380, float:1.256E-42)
            r3 = 256(0x100, float:3.59E-43)
            if (r1 != r3) goto L29e
            r1 = r5
            goto L29f
        L29e:
            r1 = r4
        L29f:
            r0 = r0 | r1
            r1 = r2 & 7168(0x1c00, float:1.0045E-41)
            r3 = 2048(0x800, float:2.87E-42)
            if (r1 != r3) goto L2a8
            r1 = r5
            goto L2a9
        L2a8:
            r1 = r4
        L2a9:
            r0 = r0 | r1
            r1 = 57344(0xe000, float:8.0356E-41)
            r1 = r1 & r2
            r3 = 16384(0x4000, float:2.2959E-41)
            if (r1 != r3) goto L2b4
            r1 = r5
            goto L2b5
        L2b4:
            r1 = r4
        L2b5:
            r0 = r0 | r1
            r1 = 458752(0x70000, float:6.42848E-40)
            r1 = r1 & r2
            r3 = 131072(0x20000, float:1.83671E-40)
            if (r1 != r3) goto L2bf
            r1 = r5
            goto L2c0
        L2bf:
            r1 = r4
        L2c0:
            r0 = r0 | r1
            r1 = 3670016(0x380000, float:5.142788E-39)
            r1 = r1 & r2
            r3 = 1048576(0x100000, float:1.469368E-39)
            if (r1 != r3) goto L2ca
            r1 = r5
            goto L2cb
        L2ca:
            r1 = r4
        L2cb:
            r0 = r0 | r1
            r1 = 29360128(0x1c00000, float:7.052966E-38)
            r1 = r1 & r2
            r3 = 8388608(0x800000, float:1.1754944E-38)
            if (r1 != r3) goto L2d5
            r1 = r5
            goto L2d6
        L2d5:
            r1 = r4
        L2d6:
            r0 = r0 | r1
            r1 = 234881024(0xe000000, float:1.5777218E-30)
            r1 = r1 & r2
            r3 = 67108864(0x4000000, float:1.5046328E-36)
            if (r1 != r3) goto L2e0
            r1 = r5
            goto L2e1
        L2e0:
            r1 = r4
        L2e1:
            r0 = r0 | r1
            r1 = 1879048192(0x70000000, float:1.5845633E29)
            r1 = r1 & r2
            r2 = 536870912(0x20000000, float:1.0842022E-19)
            if (r1 != r2) goto L2eb
            r1 = r5
            goto L2ec
        L2eb:
            r1 = r4
        L2ec:
            r0 = r0 | r1
            java.lang.Object r1 = r15.A()
            if (r0 != 0) goto L2fd
            if (r1 != r14) goto L2f6
            goto L2fd
        L2f6:
            r11 = r4
            r14 = r6
            r42 = r7
            r41 = r40
            goto L31e
        L2fd:
            cb.x0 r0 = new cb.x0
            r1 = r10
            r10 = r9
            r9 = r1
            r1 = r45
            r2 = r47
            r3 = r48
            r5 = r50
            r11 = r4
            r14 = r6
            r42 = r7
            r7 = r8
            r8 = r28
            r41 = r40
            r4 = r49
            r6 = r51
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r15.t(r0)
            r1 = r0
        L31e:
            r22 = r1
            oi.l r22 = (p308oi.l) r22
            r15.Y(r11)
            r20 = 0
            r21 = 0
            r35 = r15
            r15 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r24 = 0
            r6 = r14
            r14 = r16
            r16 = r25
            r25 = 506(0x1fa, float:7.09E-43)
            r23 = r35
            U.C2403c.a(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            r15 = r23
            r15.Y(r11)
        L345:
            java.util.WeakHashMap<android.view.View, S.w1> r0 = S.w1.f18866x
            S.w1 r0 = S.w1.a.c(r15)
            S.b r0 = r0.f18872f
            S.m0 r0 = S.x1.b(r0, r15)
            float r0 = r0.d()
            r7 = r42
            r1 = 1065353216(0x3f800000, float:1.0)
            O0.i r1 = S.C2062f1.e(r7, r1)
            r2 = 6
            r3 = 0
            O0.i r1 = Gj.f.k(r1, r13, r3, r2)
            float r4 = p057cb.A.f36644a
            float r0 = r0 + r4
            O0.i r0 = S.C2062f1.f(r1, r0)
            r1 = 2131099697(0x7f060031, float:1.7811755E38)
            long r4 = p411u1.a.a(r15, r1)
            V0.y r1 = new V0.y
            r1.<init>(r4)
            long r4 = V0.C2558y.f23310h
            V0.y r7 = new V0.y
            r7.<init>(r4)
            V0.y[] r1 = new V0.C2558y[]{r1, r7}
            java.util.List r1 = p042bi.o.t(r1)
            r4 = r39
            V0.S r1 = V0.AbstractC2555v.a.g(r1, r3, r3, r4)
            O0.i r0 = K.C1565w.a(r0, r1, r6, r2)
            S.C2076l.a(r0, r15, r11)
            z0.E1 r0 = Rb.n.f17007b
            z0.P0 r0 = r0.b(r13)
            cb.I0 r1 = new cb.I0
            r11 = r46
            r3 = r41
            r1.<init>(r3, r12, r11)
            r2 = -181805364(0xfffffffff529decc, float:-2.1533619E32)
            r5 = 1
            H0.h r1 = H0.i.c(r2, r5, r1, r15)
            r2 = 56
            p506z0.F.a(r0, r1, r15, r2)
            r15.Y(r5)
        L3b1:
            z0.S0 r13 = r15.a0()
            if (r13 == 0) goto L3d4
            cb.y0 r0 = new cb.y0
            r1 = r45
            r3 = r47
            r4 = r48
            r5 = r49
            r6 = r50
            r7 = r51
            r8 = r52
            r9 = r53
            r10 = r54
            r2 = r11
            r11 = r12
            r12 = r57
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r13.f85921d = r0
        L3d4:
            return
        L3d5:
            r11 = r4
            r0 = 1146106319(0x445031cf, float:832.77826)
            ai.n r0 = J3.A.a(r0, r15, r11)
            throw r0
    }
}
