package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class W5 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ O0.i f19926a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Sb.X5 f19927b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f19928c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f19929d;

        public a(O0.i r1, Sb.X5 r2, long r3, boolean r5) {
                r0 = this;
                r0.<init>()
                r0.f19926a = r1
                r0.f19927b = r2
                r0.f19928c = r3
                r0.f19929d = r5
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r10, java.lang.Integer r11) {
                r9 = this;
                r7 = r10
                z0.n r7 = (p506z0.InterfaceC6988n) r7
                java.lang.Number r11 = (java.lang.Number) r11
                int r10 = r11.intValue()
                r10 = r10 & 3
                r11 = 2
                if (r10 != r11) goto L19
                boolean r10 = r7.j()
                if (r10 != 0) goto L15
                goto L19
            L15:
                r7.I()
                goto L27
            L19:
                Sb.X5 r1 = r9.f19927b
                O0.i r0 = r9.f19926a
                r8 = 0
                long r2 = r1.f19955b
                long r4 = r9.f19928c
                boolean r6 = r9.f19929d
                Sb.W5.c(r0, r1, r2, r4, r6, r7, r8)
            L27:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Sb.X5 f19930a;

        public b(Sb.X5 r1) {
                r0 = this;
                r0.<init>()
                r0.f19930a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
                r2 = this;
                z0.n r3 = (p506z0.InterfaceC6988n) r3
                java.lang.Number r4 = (java.lang.Number) r4
                int r4 = r4.intValue()
                r4 = r4 & 3
                r0 = 2
                if (r4 != r0) goto L18
                boolean r4 = r3.j()
                if (r4 != 0) goto L14
                goto L18
            L14:
                r3.I()
                goto L20
            L18:
                r4 = 0
                Sb.X5 r2 = r2.f19930a
                r0 = 0
                r1 = 1
                Sb.W5.d(r4, r2, r3, r0, r1)
            L20:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    public static final void a(O0.i r8, long r9, H0.h r11, H0.h r12, p506z0.InterfaceC6988n r13, int r14) {
            r0 = -782197025(0xffffffffd1609edf, float:-6.029613E10)
            z0.q r13 = r13.i(r0)
            r0 = r14 & 6
            if (r0 != 0) goto L16
            boolean r0 = r13.O(r8)
            if (r0 == 0) goto L13
            r0 = 4
            goto L14
        L13:
            r0 = 2
        L14:
            r0 = r0 | r14
            goto L17
        L16:
            r0 = r14
        L17:
            r1 = r14 & 48
            r2 = 32
            if (r1 != 0) goto L28
            boolean r1 = r13.f(r9)
            if (r1 == 0) goto L25
            r1 = r2
            goto L27
        L25:
            r1 = 16
        L27:
            r0 = r0 | r1
        L28:
            r1 = r14 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L38
            boolean r1 = r13.C(r11)
            if (r1 == 0) goto L35
            r1 = 256(0x100, float:3.59E-43)
            goto L37
        L35:
            r1 = 128(0x80, float:1.8E-43)
        L37:
            r0 = r0 | r1
        L38:
            r1 = r14 & 3072(0xc00, float:4.305E-42)
            if (r1 != 0) goto L48
            boolean r1 = r13.C(r12)
            if (r1 == 0) goto L45
            r1 = 2048(0x800, float:2.87E-42)
            goto L47
        L45:
            r1 = 1024(0x400, float:1.435E-42)
        L47:
            r0 = r0 | r1
        L48:
            r1 = r0 & 1171(0x493, float:1.641E-42)
            r3 = 1170(0x492, float:1.64E-42)
            if (r1 != r3) goto L5a
            boolean r1 = r13.j()
            if (r1 != 0) goto L55
            goto L5a
        L55:
            r13.I()
            goto Ld2
        L5a:
            r1 = 2058548404(0x7ab2f4b4, float:4.64596E35)
            r13.P(r1)
            r1 = r0 & 112(0x70, float:1.57E-43)
            r3 = 0
            r4 = 1
            if (r1 != r2) goto L68
            r1 = r4
            goto L69
        L68:
            r1 = r3
        L69:
            java.lang.Object r2 = r13.A()
            if (r1 != 0) goto L73
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r1) goto L7b
        L73:
            Sb.V5 r2 = new Sb.V5
            r2.<init>(r9)
            r13.t(r2)
        L7b:
            m1.a0 r2 = (p252m1.InterfaceC5434a0) r2
            r13.Y(r3)
            long r5 = r13.f86140T
            int r1 = java.lang.Long.hashCode(r5)
            z0.J0 r3 = r13.T()
            O0.i r5 = O0.h.c(r8, r13)
            o1.g$a r6 = p291o1.InterfaceC5563g.f66765I
            r6.getClass()
            o1.E$a r6 = p291o1.InterfaceC5563g.a.f66767b
            r13.G()
            boolean r7 = r13.f86139S
            if (r7 == 0) goto La0
            r13.H(r6)
            goto La3
        La0:
            r13.r()
        La3:
            o1.g$a$c r6 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r2, r6, r13)
            o1.g$a$e r2 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r3, r2, r13)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            o1.g$a$b r2 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r13, r1, r2)
            o1.g$a$a r1 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r13, r1)
            o1.g$a$d r1 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r5, r1, r13)
            int r1 = r0 >> 6
            r1 = r1 & 14
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r11.invoke(r13, r1)
            int r0 = r0 >> 9
            r0 = r0 & 14
            I.B0.g(r0, r12, r13, r4)
        Ld2:
            z0.S0 r13 = r13.a0()
            if (r13 == 0) goto Le4
            Sb.S5 r0 = new Sb.S5
            r1 = r8
            r2 = r9
            r4 = r11
            r5 = r12
            r6 = r14
            r0.<init>(r1, r2, r4, r5, r6)
            r13.f85921d = r0
        Le4:
            return
    }

    public static final void b(O0.i r16, O0.i r17, boolean r18, long r19, Sb.X5 r21, Sb.X5 r22, boolean r23, p506z0.InterfaceC6988n r24, int r25, int r26) {
            r1 = r16
            r9 = r25
            r0 = -13733146(0xffffffffff2e72e6, float:-2.3188226E38)
            r2 = r24
            z0.q r5 = r2.i(r0)
            r0 = r9 & 6
            if (r0 != 0) goto L1c
            boolean r0 = r5.O(r1)
            if (r0 == 0) goto L19
            r0 = 4
            goto L1a
        L19:
            r0 = 2
        L1a:
            r0 = r0 | r9
            goto L1d
        L1c:
            r0 = r9
        L1d:
            r2 = r26 & 2
            if (r2 == 0) goto L26
            r0 = r0 | 48
        L23:
            r3 = r17
            goto L38
        L26:
            r3 = r9 & 48
            if (r3 != 0) goto L23
            r3 = r17
            boolean r4 = r5.O(r3)
            if (r4 == 0) goto L35
            r4 = 32
            goto L37
        L35:
            r4 = 16
        L37:
            r0 = r0 | r4
        L38:
            r4 = r9 & 384(0x180, float:5.38E-43)
            r15 = r18
            if (r4 != 0) goto L4a
            boolean r4 = r5.c(r15)
            if (r4 == 0) goto L47
            r4 = 256(0x100, float:3.59E-43)
            goto L49
        L47:
            r4 = 128(0x80, float:1.8E-43)
        L49:
            r0 = r0 | r4
        L4a:
            r4 = r9 & 3072(0xc00, float:4.305E-42)
            r13 = r19
            if (r4 != 0) goto L5c
            boolean r4 = r5.f(r13)
            if (r4 == 0) goto L59
            r4 = 2048(0x800, float:2.87E-42)
            goto L5b
        L59:
            r4 = 1024(0x400, float:1.435E-42)
        L5b:
            r0 = r0 | r4
        L5c:
            r4 = r9 & 24576(0x6000, float:3.4438E-41)
            r6 = r21
            if (r4 != 0) goto L6e
            boolean r4 = r5.O(r6)
            if (r4 == 0) goto L6b
            r4 = 16384(0x4000, float:2.2959E-41)
            goto L6d
        L6b:
            r4 = 8192(0x2000, float:1.148E-41)
        L6d:
            r0 = r0 | r4
        L6e:
            r4 = r26 & 32
            r7 = 196608(0x30000, float:2.75506E-40)
            if (r4 == 0) goto L78
            r0 = r0 | r7
        L75:
            r7 = r22
            goto L89
        L78:
            r7 = r7 & r9
            if (r7 != 0) goto L75
            r7 = r22
            boolean r8 = r5.O(r7)
            if (r8 == 0) goto L86
            r8 = 131072(0x20000, float:1.83671E-40)
            goto L88
        L86:
            r8 = 65536(0x10000, float:9.1835E-41)
        L88:
            r0 = r0 | r8
        L89:
            r8 = r26 & 64
            r10 = 1572864(0x180000, float:2.204052E-39)
            if (r8 == 0) goto L93
            r0 = r0 | r10
        L90:
            r10 = r23
            goto La4
        L93:
            r10 = r10 & r9
            if (r10 != 0) goto L90
            r10 = r23
            boolean r11 = r5.c(r10)
            if (r11 == 0) goto La1
            r11 = 1048576(0x100000, float:1.469368E-39)
            goto La3
        La1:
            r11 = 524288(0x80000, float:7.34684E-40)
        La3:
            r0 = r0 | r11
        La4:
            r11 = 599187(0x92493, float:8.3964E-40)
            r11 = r11 & r0
            r12 = 599186(0x92492, float:8.39638E-40)
            if (r11 != r12) goto Lbb
            boolean r11 = r5.j()
            if (r11 != 0) goto Lb4
            goto Lbb
        Lb4:
            r5.I()
            r2 = r3
            r8 = r10
            goto L17c
        Lbb:
            if (r2 == 0) goto Lc1
            O0.i$a r2 = O0.i.a.f14365a
            r11 = r2
            goto Lc2
        Lc1:
            r11 = r3
        Lc2:
            if (r4 == 0) goto Lc6
            r2 = 0
            r7 = r2
        Lc6:
            r2 = 0
            if (r8 == 0) goto Lcb
            r8 = r2
            goto Lcc
        Lcb:
            r8 = r10
        Lcc:
            Sb.W5$a r10 = new Sb.W5$a
            r12 = r6
            r10.<init>(r11, r12, r13, r15)
            r3 = -2015699364(0xffffffff87dade5c, float:-3.2931685E-34)
            r4 = 1
            H0.h r3 = H0.i.c(r3, r4, r10, r5)
            r6 = -286326534(0xffffffffeeef00fa, float:-3.698405E28)
            r5.P(r6)
            if (r7 != 0) goto L14f
            S.e$c r0 = S.C2057e.f18735e
            O0.e$a r6 = O0.c.a.f14350m
            r10 = 6
            S.z r0 = S.C2099x.a(r0, r6, r5, r10)
            long r12 = r5.f86140T
            int r6 = java.lang.Long.hashCode(r12)
            z0.J0 r12 = r5.T()
            O0.i r13 = O0.h.c(r1, r5)
            o1.g$a r14 = p291o1.InterfaceC5563g.f66765I
            r14.getClass()
            o1.E$a r14 = p291o1.InterfaceC5563g.a.f66767b
            r5.G()
            boolean r15 = r5.f86139S
            if (r15 == 0) goto L10b
            r5.H(r14)
            goto L10e
        L10b:
            r5.r()
        L10e:
            o1.g$a$c r14 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r0, r14, r5)
            o1.g$a$e r0 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r12, r0, r5)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            o1.g$a$b r6 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r5, r0, r6)
            o1.g$a$a r0 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r5, r0)
            o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r13, r0, r5)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r10)
            r3.invoke(r5, r0)
            r5.Y(r4)
            r5.Y(r2)
            z0.S0 r12 = r5.a0()
            if (r12 == 0) goto L195
            Sb.N5 r0 = new Sb.N5
            r3 = r18
            r4 = r19
            r6 = r21
            r10 = r26
            r2 = r11
            r0.<init>(r1, r2, r3, r4, r6, r7, r8, r9, r10)
            r12.f85921d = r0
            return
        L14f:
            r5.Y(r2)
            Sb.W5$b r1 = new Sb.W5$b
            r1.<init>(r7)
            r2 = 1847388010(0x6e1ce76a, float:1.2139856E28)
            H0.h r1 = H0.i.c(r2, r4, r1, r5)
            if (r8 == 0) goto L162
            r6 = r7
            goto L164
        L162:
            r6 = r21
        L164:
            z1.X r2 = r6.f19956c
            z1.y r2 = r2.f86332b
            long r9 = r2.f86422c
            r2 = r3
            if (r8 == 0) goto L16e
            r3 = r1
        L16e:
            if (r8 == 0) goto L172
            r4 = r2
            goto L173
        L172:
            r4 = r1
        L173:
            r6 = r0 & 14
            r0 = r16
            r1 = r9
            a(r0, r1, r3, r4, r5, r6)
            r2 = r11
        L17c:
            z0.S0 r11 = r5.a0()
            if (r11 == 0) goto L195
            Sb.O5 r0 = new Sb.O5
            r1 = r16
            r3 = r18
            r4 = r19
            r6 = r21
            r9 = r25
            r10 = r26
            r0.<init>(r1, r2, r3, r4, r6, r7, r8, r9, r10)
            r11.f85921d = r0
        L195:
            return
    }

    public static final void c(O0.i r26, Sb.X5 r27, long r28, long r30, boolean r32, p506z0.InterfaceC6988n r33, int r34) {
            r1 = r26
            r2 = r27
            r8 = r34
            r0 = 615988575(0x24b73d5f, float:7.9467566E-17)
            r3 = r33
            z0.q r0 = r3.i(r0)
            r3 = r8 & 6
            if (r3 != 0) goto L1e
            boolean r3 = r0.O(r1)
            if (r3 == 0) goto L1b
            r3 = 4
            goto L1c
        L1b:
            r3 = 2
        L1c:
            r3 = r3 | r8
            goto L1f
        L1e:
            r3 = r8
        L1f:
            r4 = r8 & 48
            if (r4 != 0) goto L2f
            boolean r4 = r0.O(r2)
            if (r4 == 0) goto L2c
            r4 = 32
            goto L2e
        L2c:
            r4 = 16
        L2e:
            r3 = r3 | r4
        L2f:
            r4 = r8 & 384(0x180, float:5.38E-43)
            r14 = r28
            if (r4 != 0) goto L41
            boolean r4 = r0.f(r14)
            if (r4 == 0) goto L3e
            r4 = 256(0x100, float:3.59E-43)
            goto L40
        L3e:
            r4 = 128(0x80, float:1.8E-43)
        L40:
            r3 = r3 | r4
        L41:
            r4 = r8 & 3072(0xc00, float:4.305E-42)
            r5 = r30
            if (r4 != 0) goto L53
            boolean r4 = r0.f(r5)
            if (r4 == 0) goto L50
            r4 = 2048(0x800, float:2.87E-42)
            goto L52
        L50:
            r4 = 1024(0x400, float:1.435E-42)
        L52:
            r3 = r3 | r4
        L53:
            r4 = r8 & 24576(0x6000, float:3.4438E-41)
            r7 = r32
            if (r4 != 0) goto L65
            boolean r4 = r0.c(r7)
            if (r4 == 0) goto L62
            r4 = 16384(0x4000, float:2.2959E-41)
            goto L64
        L62:
            r4 = 8192(0x2000, float:1.148E-41)
        L64:
            r3 = r3 | r4
        L65:
            r4 = r3 & 9363(0x2493, float:1.312E-41)
            r9 = 9362(0x2492, float:1.3119E-41)
            if (r4 != r9) goto L78
            boolean r4 = r0.j()
            if (r4 != 0) goto L72
            goto L78
        L72:
            r0.I()
            r23 = r0
            goto Le9
        L78:
            z1.X r4 = r2.f19956c
            z1.y r4 = r4.f86332b
            long r9 = r4.f86422c
            java.lang.String r4 = "$this$firstLineCenter"
            kotlin.jvm.internal.l.g(r1, r4)
            r4 = 1381352510(0x5255c43e, float:2.295301E11)
            r0.P(r4)
            r4 = -1487777017(0xffffffffa7525307, float:-2.9188364E-15)
            r0.P(r4)
            boolean r4 = r0.f(r9)
            int r11 = r2.f19957d
            boolean r12 = r0.e(r11)
            r4 = r4 | r12
            java.lang.Object r12 = r0.A()
            if (r4 != 0) goto La4
            z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
            if (r12 != r4) goto Lb2
        La4:
            O0.i$a r4 = O0.i.a.f14365a
            Sb.E5 r12 = new Sb.E5
            r12.<init>(r9, r11)
            O0.i r12 = p252m1.O.a(r4, r12)
            r0.t(r12)
        Lb2:
            O0.i r12 = (O0.i) r12
            r4 = 0
            r0.Y(r4)
            O0.i r9 = r1.d1(r12)
            r0.Y(r4)
            int r4 = r3 << 9
            r10 = 458752(0x70000, float:6.42848E-40)
            r4 = r4 & r10
            int r10 = r3 << 12
            r11 = 29360128(0x1c00000, float:7.052966E-38)
            r10 = r10 & r11
            r4 = r4 | r10
            int r3 = r3 << 15
            r10 = 1879048192(0x70000000, float:1.5845633E29)
            r3 = r3 & r10
            r24 = r4 | r3
            r20 = 0
            r22 = 0
            java.lang.String r10 = r2.f19954a
            z1.X r11 = r2.f19956c
            int r12 = r2.f19957d
            r13 = 0
            r16 = 0
            r25 = 1360(0x550, float:1.906E-42)
            r23 = r0
            r18 = r5
            r21 = r7
            Xb.f.a(r9, r10, r11, r12, r13, r14, r16, r18, r20, r21, r22, r23, r24, r25)
        Le9:
            z0.S0 r9 = r23.a0()
            if (r9 == 0) goto Lfc
            Sb.Q5 r0 = new Sb.Q5
            r3 = r28
            r5 = r30
            r7 = r32
            r0.<init>(r1, r2, r3, r5, r7, r8)
            r9.f85921d = r0
        Lfc:
            return
    }

    public static final void d(O0.i r29, Sb.X5 r30, p506z0.InterfaceC6988n r31, int r32, int r33) {
            r0 = r30
            r1 = r32
            r2 = r33
            java.lang.String r3 = "text"
            kotlin.jvm.internal.l.g(r0, r3)
            r3 = -2114095481(0xffffffff81fd7687, float:-9.31076E-38)
            r4 = r31
            z0.q r3 = r4.i(r3)
            r4 = r2 & 1
            if (r4 == 0) goto L1e
            r5 = r1 | 6
            r6 = r5
            r5 = r29
            goto L2a
        L1e:
            r5 = r29
            boolean r6 = r3.O(r5)
            if (r6 == 0) goto L28
            r6 = 4
            goto L29
        L28:
            r6 = 2
        L29:
            r6 = r6 | r1
        L2a:
            boolean r7 = r3.O(r0)
            if (r7 == 0) goto L33
            r7 = 32
            goto L35
        L33:
            r7 = 16
        L35:
            r6 = r6 | r7
            r7 = r6 & 19
            r8 = 18
            if (r7 != r8) goto L49
            boolean r7 = r3.j()
            if (r7 != 0) goto L43
            goto L49
        L43:
            r3.I()
            r25 = r3
            goto L7c
        L49:
            if (r4 == 0) goto L4e
            O0.i$a r4 = O0.i.a.f14365a
            r5 = r4
        L4e:
            int r4 = r6 << 3
            r26 = r4 & 112(0x70, float:1.57E-43)
            r23 = 0
            z1.X r4 = r0.f19956c
            r24 = r4
            java.lang.String r4 = r0.f19954a
            long r6 = r0.f19955b
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r19 = 2
            r20 = 0
            int r8 = r0.f19957d
            r21 = r8
            r8 = 0
            r22 = 0
            r27 = 384(0x180, float:5.38E-43)
            r28 = 110584(0x1aff8, float:1.54961E-40)
            r25 = r3
            p446w0.S5.b(r4, r5, r6, r8, r10, r11, r12, r13, r15, r16, r17, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
        L7c:
            z0.S0 r3 = r25.a0()
            if (r3 == 0) goto L89
            Sb.P5 r4 = new Sb.P5
            r4.<init>(r5, r0, r1, r2)
            r3.f85921d = r4
        L89:
            return
    }

    public static final void e(O0.i r16, O0.i r17, Sb.B5 r18, Sb.X5 r19, Sb.X5 r20, Sb.X5 r21, long r22, boolean r24, p506z0.InterfaceC6988n r25, int r26, int r27) {
            r3 = r18
            java.lang.String r0 = "config"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 2014693033(0x7815c6a9, float:1.2151274E34)
            r1 = r25
            z0.q r12 = r1.i(r0)
            r0 = r27 & 1
            if (r0 == 0) goto L1a
            r1 = r26 | 6
            r2 = r1
            r1 = r16
            goto L27
        L1a:
            r1 = r16
            boolean r2 = r12.O(r1)
            if (r2 == 0) goto L24
            r2 = 4
            goto L25
        L24:
            r2 = 2
        L25:
            r2 = r26 | r2
        L27:
            r4 = r27 & 2
            if (r4 == 0) goto L30
            r2 = r2 | 48
            r5 = r17
            goto L3e
        L30:
            r5 = r17
            boolean r6 = r12.O(r5)
            if (r6 == 0) goto L3b
            r6 = 32
            goto L3d
        L3b:
            r6 = 16
        L3d:
            r2 = r2 | r6
        L3e:
            boolean r6 = r12.O(r3)
            if (r6 == 0) goto L47
            r6 = 256(0x100, float:3.59E-43)
            goto L49
        L47:
            r6 = 128(0x80, float:1.8E-43)
        L49:
            r2 = r2 | r6
            r8 = r19
            boolean r6 = r12.O(r8)
            if (r6 == 0) goto L55
            r6 = 2048(0x800, float:2.87E-42)
            goto L57
        L55:
            r6 = 1024(0x400, float:1.435E-42)
        L57:
            r2 = r2 | r6
            r9 = r20
            boolean r6 = r12.O(r9)
            if (r6 == 0) goto L63
            r6 = 16384(0x4000, float:2.2959E-41)
            goto L65
        L63:
            r6 = 8192(0x2000, float:1.148E-41)
        L65:
            r2 = r2 | r6
            r6 = r27 & 32
            if (r6 == 0) goto L72
            r7 = 196608(0x30000, float:2.75506E-40)
            r2 = r2 | r7
            r7 = r21
        L6f:
            r10 = r22
            goto L81
        L72:
            r7 = r21
            boolean r10 = r12.O(r7)
            if (r10 == 0) goto L7d
            r10 = 131072(0x20000, float:1.83671E-40)
            goto L7f
        L7d:
            r10 = 65536(0x10000, float:9.1835E-41)
        L7f:
            r2 = r2 | r10
            goto L6f
        L81:
            boolean r13 = r12.f(r10)
            if (r13 == 0) goto L8a
            r13 = 1048576(0x100000, float:1.469368E-39)
            goto L8c
        L8a:
            r13 = 524288(0x80000, float:7.34684E-40)
        L8c:
            r2 = r2 | r13
            r13 = r24
            boolean r14 = r12.c(r13)
            if (r14 == 0) goto L98
            r14 = 8388608(0x800000, float:1.1754944E-38)
            goto L9a
        L98:
            r14 = 4194304(0x400000, float:5.877472E-39)
        L9a:
            r2 = r2 | r14
            r14 = 4793491(0x492493, float:6.717112E-39)
            r14 = r14 & r2
            r15 = 4793490(0x492492, float:6.71711E-39)
            if (r14 != r15) goto Lb2
            boolean r14 = r12.j()
            if (r14 != 0) goto Lab
            goto Lb2
        Lab:
            r12.I()
        Lae:
            r2 = r5
            r6 = r7
            goto L135
        Lb2:
            O0.i$a r14 = O0.i.a.f14365a
            if (r0 == 0) goto Lb7
            r1 = r14
        Lb7:
            if (r4 == 0) goto Lba
            r5 = r14
        Lba:
            if (r6 == 0) goto Lbe
            r0 = 0
            goto Lbf
        Lbe:
            r0 = r7
        Lbf:
            boolean r4 = r3 instanceof Sb.B5.a
            r15 = 0
            r7 = 57344(0xe000, float:8.0356E-41)
            if (r4 == 0) goto Lfa
            r4 = 1399642906(0x536cdb1a, float:1.0172882E12)
            r12.P(r4)
            r4 = 1065353216(0x3f800000, float:1.0)
            O0.i r4 = S.C2062f1.e(r1, r4)
            r14 = r2 & 112(0x70, float:1.57E-43)
            r16 = 458752(0x70000, float:6.42848E-40)
            int r6 = r2 >> 15
            r6 = r6 & 896(0x380, float:1.256E-42)
            r6 = r6 | r14
            int r14 = r2 >> 9
            r14 = r14 & 7168(0x1c00, float:1.0045E-41)
            r6 = r6 | r14
            int r2 = r2 << 3
            r7 = r7 & r2
            r6 = r6 | r7
            r2 = r2 & r16
            r2 = r2 | r6
            r14 = 64
            r11 = 0
            r10 = r9
            r6 = r13
            r13 = r2
            r9 = r8
            r7 = r22
            b(r4, r5, r6, r7, r9, r10, r11, r12, r13, r14)
            r12.Y(r15)
            r7 = r0
            r4 = r1
            goto L132
        Lfa:
            r16 = 458752(0x70000, float:6.42848E-40)
            boolean r4 = r3 instanceof Sb.B5.c
            if (r4 == 0) goto L14f
            r4 = 439621595(0x1a3417db, float:3.7242398E-23)
            r12.P(r4)
            r6 = r3
            Sb.B5$c r6 = (Sb.B5.c) r6
            r4 = r2 & 126(0x7e, float:1.77E-43)
            int r8 = r2 >> 6
            r8 = r8 & 7168(0x1c00, float:1.0045E-41)
            r4 = r4 | r8
            int r8 = r2 << 3
            r7 = r7 & r8
            r4 = r4 | r7
            r7 = r8 & r16
            r4 = r4 | r7
            r7 = 3670016(0x380000, float:5.142788E-39)
            r7 = r7 & r2
            r4 = r4 | r7
            r7 = 29360128(0x1c00000, float:7.052966E-38)
            r2 = r2 & r7
            r14 = r4 | r2
            r8 = r19
            r9 = r20
            r10 = r22
            r7 = r0
            r4 = r1
            r13 = r12
            r12 = r24
            f(r4, r5, r6, r7, r8, r9, r10, r12, r13, r14)
            r12 = r13
            r12.Y(r15)
        L132:
            r1 = r4
            goto Lae
        L135:
            z0.S0 r12 = r12.a0()
            if (r12 == 0) goto L14e
            Sb.R5 r0 = new Sb.R5
            r4 = r19
            r5 = r20
            r7 = r22
            r9 = r24
            r10 = r26
            r11 = r27
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r9, r10, r11)
            r12.f85921d = r0
        L14e:
            return
        L14f:
            r0 = 1399641122(0x536cd422, float:1.0171713E12)
            ai.n r0 = J3.A.a(r0, r12, r15)
            throw r0
    }

    public static final void f(O0.i r19, O0.i r20, Sb.B5.c r21, Sb.X5 r22, Sb.X5 r23, Sb.X5 r24, long r25, boolean r27, p506z0.InterfaceC6988n r28, int r29) {
            r1 = r19
            r3 = r21
            r4 = r22
            r5 = r23
            r0 = r24
            r2 = r29
            r6 = 48
            r7 = 1326932932(0x4f1763c4, float:2.5398979E9)
            r8 = r28
            z0.q r12 = r8.i(r7)
            r7 = r2 & 6
            if (r7 != 0) goto L26
            boolean r7 = r12.O(r1)
            if (r7 == 0) goto L23
            r7 = 4
            goto L24
        L23:
            r7 = 2
        L24:
            r7 = r7 | r2
            goto L27
        L26:
            r7 = r2
        L27:
            r8 = r2 & 48
            if (r8 != 0) goto L3a
            r8 = r20
            boolean r9 = r12.O(r8)
            if (r9 == 0) goto L36
            r9 = 32
            goto L38
        L36:
            r9 = 16
        L38:
            r7 = r7 | r9
            goto L3c
        L3a:
            r8 = r20
        L3c:
            r9 = r2 & 384(0x180, float:5.38E-43)
            if (r9 != 0) goto L4c
            boolean r9 = r12.O(r3)
            if (r9 == 0) goto L49
            r9 = 256(0x100, float:3.59E-43)
            goto L4b
        L49:
            r9 = 128(0x80, float:1.8E-43)
        L4b:
            r7 = r7 | r9
        L4c:
            r9 = r2 & 3072(0xc00, float:4.305E-42)
            if (r9 != 0) goto L5c
            boolean r9 = r12.O(r4)
            if (r9 == 0) goto L59
            r9 = 2048(0x800, float:2.87E-42)
            goto L5b
        L59:
            r9 = 1024(0x400, float:1.435E-42)
        L5b:
            r7 = r7 | r9
        L5c:
            r9 = r2 & 24576(0x6000, float:3.4438E-41)
            if (r9 != 0) goto L6c
            boolean r9 = r12.O(r5)
            if (r9 == 0) goto L69
            r9 = 16384(0x4000, float:2.2959E-41)
            goto L6b
        L69:
            r9 = 8192(0x2000, float:1.148E-41)
        L6b:
            r7 = r7 | r9
        L6c:
            r9 = 196608(0x30000, float:2.75506E-40)
            r9 = r9 & r2
            if (r9 != 0) goto L7d
            boolean r9 = r12.O(r0)
            if (r9 == 0) goto L7a
            r9 = 131072(0x20000, float:1.83671E-40)
            goto L7c
        L7a:
            r9 = 65536(0x10000, float:9.1835E-41)
        L7c:
            r7 = r7 | r9
        L7d:
            r9 = 1572864(0x180000, float:2.204052E-39)
            r9 = r9 & r2
            if (r9 != 0) goto L91
            r9 = r25
            boolean r11 = r12.f(r9)
            if (r11 == 0) goto L8d
            r11 = 1048576(0x100000, float:1.469368E-39)
            goto L8f
        L8d:
            r11 = 524288(0x80000, float:7.34684E-40)
        L8f:
            r7 = r7 | r11
            goto L93
        L91:
            r9 = r25
        L93:
            r11 = 12582912(0xc00000, float:1.7632415E-38)
            r11 = r11 & r2
            if (r11 != 0) goto La7
            r11 = r27
            boolean r13 = r12.c(r11)
            if (r13 == 0) goto La3
            r13 = 8388608(0x800000, float:1.1754944E-38)
            goto La5
        La3:
            r13 = 4194304(0x400000, float:5.877472E-39)
        La5:
            r7 = r7 | r13
            goto La9
        La7:
            r11 = r27
        La9:
            r13 = 4793491(0x492493, float:6.717112E-39)
            r13 = r13 & r7
            r14 = 4793490(0x492492, float:6.71711E-39)
            if (r13 != r14) goto Lbf
            boolean r13 = r12.j()
            if (r13 != 0) goto Lb9
            goto Lbf
        Lb9:
            r12.I()
            r6 = r4
            goto L210
        Lbf:
            boolean r13 = r3.f19370e
            if (r13 == 0) goto Lc8
            if (r4 == 0) goto Lc8
            r16 = 1
            goto Lca
        Lc8:
            r16 = 0
        Lca:
            r13 = 1065353216(0x3f800000, float:1.0)
            O0.i r15 = S.C2062f1.e(r1, r13)
            O0.e$b r13 = O0.c.a.f14349k
            S.e$k r14 = S.C2057e.f18731a
            S.a1 r6 = S.Y0.a(r14, r13, r12, r6)
            long r13 = r12.f86140T
            int r13 = java.lang.Long.hashCode(r13)
            z0.J0 r14 = r12.T()
            O0.i r15 = O0.h.c(r15, r12)
            o1.g$a r17 = p291o1.InterfaceC5563g.f66765I
            r17.getClass()
            o1.E$a r1 = p291o1.InterfaceC5563g.a.f66767b
            r12.G()
            boolean r2 = r12.f86139S
            if (r2 == 0) goto Lf8
            r12.H(r1)
            goto Lfb
        Lf8:
            r12.r()
        Lfb:
            o1.g$a$c r2 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r6, r2, r12)
            o1.g$a$e r6 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r14, r6, r12)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            o1.g$a$b r14 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r12, r13, r14)
            o1.g$a$a r13 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r12, r13)
            r17 = r7
            o1.g$a$d r7 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r15, r7, r12)
            O0.i$a r15 = O0.i.a.f14365a
            if (r16 == 0) goto L122
            r18 = 1050253722(0x3e99999a, float:0.3)
            goto L125
        L122:
            r18 = 1055286886(0x3ee66666, float:0.45)
        L125:
            float r4 = r3.f19371f
            float r3 = r4 * r18
            O0.i r3 = S.C2062f1.s(r15, r3)
            r18 = r4
            O0.e r4 = O0.c.a.f14339a
            r8 = 0
            m1.a0 r4 = S.C2076l.d(r4, r8)
            long r8 = r12.f86140T
            int r8 = java.lang.Long.hashCode(r8)
            z0.J0 r9 = r12.T()
            O0.i r3 = O0.h.c(r3, r12)
            r12.G()
            boolean r10 = r12.f86139S
            if (r10 == 0) goto L14f
            r12.H(r1)
            goto L152
        L14f:
            r12.r()
        L152:
            p506z0.H1.c(r4, r2, r12)
            p506z0.H1.c(r9, r6, r12)
            J3.C1366x.f(r8, r12, r14, r12, r13)
            p506z0.H1.c(r3, r7, r12)
            int r1 = r17 >> 3
            r1 = r1 & 14
            int r2 = r17 >> 9
            r3 = r2 & 112(0x70, float:1.57E-43)
            r1 = r1 | r3
            r3 = r2 & 7168(0x1c00, float:1.0045E-41)
            r1 = r1 | r3
            r3 = 57344(0xe000, float:8.0356E-41)
            r2 = r2 & r3
            r13 = r1 | r2
            long r7 = r5.f19955b
            r9 = r25
            r6 = r5
            r1 = 1065353216(0x3f800000, float:1.0)
            r5 = r20
            c(r5, r6, r7, r9, r11, r12, r13)
            r2 = 1
            r12.Y(r2)
            float r2 = Sb.M5.f19642a
            O0.i r3 = S.C2062f1.s(r15, r2)
            E1.M.c(r3, r12)
            r13 = 2139095039(0x7f7fffff, float:3.4028235E38)
            java.lang.String r3 = "invalid weight; must be greater than zero"
            r4 = 0
            if (r16 == 0) goto L1e1
            r6 = -1133555914(0xffffffffbc6f4f36, float:-0.014606288)
            r12.P(r6)
            r6 = -175111284(0xfffffffff590038c, float:-3.651185E32)
            r12.P(r6)
            if (r0 != 0) goto L1a2
            r8 = 0
            goto L1ae
        L1a2:
            r6 = 1048576000(0x3e800000, float:0.25)
            float r6 = r6 * r18
            O0.i r6 = S.C2062f1.s(r15, r6)
            r8 = 0
            d(r6, r0, r12, r8, r8)
        L1ae:
            r12.Y(r8)
            O0.i r2 = S.C2062f1.s(r15, r2)
            E1.M.c(r2, r12)
            if (r22 != 0) goto L1be
            r6 = r22
            r8 = 0
            goto L1dc
        L1be:
            double r6 = (double) r1
            int r2 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r2 <= 0) goto L1c4
            goto L1c7
        L1c4:
            T.a.a(r3)
        L1c7:
            S.x0 r2 = new S.x0
            int r3 = (r1 > r13 ? 1 : (r1 == r13 ? 0 : -1))
            if (r3 <= 0) goto L1cf
        L1cd:
            r1 = 1
            goto L1d1
        L1cf:
            r13 = r1
            goto L1cd
        L1d1:
            r2.<init>(r13, r1)
            r6 = r22
            r8 = 0
            d(r2, r6, r12, r8, r8)
            kotlin.Unit r1 = kotlin.Unit.f62964a
        L1dc:
            r12.Y(r8)
            r1 = 1
            goto L20d
        L1e1:
            r6 = r22
            r2 = -1133041469(0xffffffffbc7728c3, float:-0.015085402)
            r12.P(r2)
            if (r0 != 0) goto L1ee
            r1 = 1
            r8 = 0
            goto L20a
        L1ee:
            double r7 = (double) r1
            int r2 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r2 <= 0) goto L1f4
            goto L1f7
        L1f4:
            T.a.a(r3)
        L1f7:
            S.x0 r2 = new S.x0
            int r3 = (r1 > r13 ? 1 : (r1 == r13 ? 0 : -1))
            if (r3 <= 0) goto L1ff
        L1fd:
            r1 = 1
            goto L201
        L1ff:
            r13 = r1
            goto L1fd
        L201:
            r2.<init>(r13, r1)
            r8 = 0
            d(r2, r0, r12, r8, r8)
            kotlin.Unit r2 = kotlin.Unit.f62964a
        L20a:
            r12.Y(r8)
        L20d:
            r12.Y(r1)
        L210:
            z0.S0 r11 = r12.a0()
            if (r11 == 0) goto L22e
            Sb.T5 r0 = new Sb.T5
            r1 = r19
            r2 = r20
            r3 = r21
            r5 = r23
            r7 = r25
            r9 = r27
            r10 = r29
            r4 = r6
            r6 = r24
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r9, r10)
            r11.f85921d = r0
        L22e:
            return
    }
}
