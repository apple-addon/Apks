package G4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class t implements G4.InterfaceC1144l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3.K f4964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3.I f4965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3.K f4966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4967d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.lang.String f4968e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Z3.M f4969f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public double f4970g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public double f4971h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4972i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4973j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4974k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f4975m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4976n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f4977o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final G4.u.a f4978p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f4979q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f4980r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f4981s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f4982t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f4983u;

    public t() {
            r3 = this;
            r3.<init>()
            r0 = 0
            r3.f4967d = r0
            C3.K r0 = new C3.K
            r1 = 15
            byte[] r1 = new byte[r1]
            r2 = 2
            r0.<init>(r1, r2)
            r3.f4964a = r0
            C3.I r0 = new C3.I
            r0.<init>()
            r3.f4965b = r0
            C3.K r0 = new C3.K
            r0.<init>()
            r3.f4966c = r0
            G4.u$a r0 = new G4.u$a
            r0.<init>()
            r3.f4978p = r0
            r0 = -2147483647(0xffffffff80000001, float:-1.4E-45)
            r3.f4979q = r0
            r0 = -1
            r3.f4980r = r0
            r0 = -1
            r3.f4982t = r0
            r0 = 1
            r3.f4973j = r0
            r3.f4975m = r0
            r0 = -4332462841530417152(0xc3e0000000000000, double:-9.223372036854776E18)
            r3.f4970g = r0
            r3.f4971h = r0
            return
    }

    @Override // G4.InterfaceC1144l
    public final void b(C3.K r24) throws p509z3.B {
            r23 = this;
            r0 = r23
            r1 = r24
            Z3.M r2 = r0.f4969f
            r2.getClass()
        L9:
            int r2 = r1.a()
            if (r2 <= 0) goto L4eb
            int r2 = r0.f4967d
            r3 = 8
            r4 = 3
            r5 = 1
            if (r2 == 0) goto L4ae
            G4.u$a r7 = r0.f4978p
            r8 = 2
            r11 = 24
            r12 = 17
            C3.K r13 = r0.f4966c
            if (r2 == r5) goto L382
            if (r2 != r8) goto L37c
            int r2 = r7.f4984a
            if (r2 == r5) goto L2a
            if (r2 != r12) goto L45
        L2a:
            int r2 = r1.f1639b
            int r14 = r1.a()
            int r15 = r13.a()
            int r14 = java.lang.Math.min(r14, r15)
            byte[] r15 = r13.f1638a
            int r10 = r13.f1639b
            r1.k(r15, r10, r14)
            r13.O(r14)
            r1.N(r2)
        L45:
            int r2 = r1.a()
            int r10 = r7.f4986c
            int r14 = r0.f4976n
            int r10 = r10 - r14
            int r2 = java.lang.Math.min(r2, r10)
            Z3.M r10 = r0.f4969f
            r10.b(r2, r1)
            int r10 = r0.f4976n
            int r10 = r10 + r2
            r0.f4976n = r10
            int r2 = r7.f4986c
            if (r10 != r2) goto L9
            int r2 = r7.f4984a
            if (r2 != r5) goto L315
            C3.I r2 = new C3.I
            byte[] r12 = r13.f1638a
            int r13 = r12.length
            r2.<init>(r12, r13)
            int r12 = r2.g(r3)
            r13 = 5
            int r14 = r2.g(r13)
            r15 = 31
            if (r14 != r15) goto L7f
            int r11 = r2.g(r11)
            goto Lee
        L7f:
            switch(r14) {
                case 0: goto Leb;
                case 1: goto Le7;
                case 2: goto Le3;
                case 3: goto Ldf;
                case 4: goto Ldb;
                case 5: goto Ld8;
                case 6: goto Ld5;
                case 7: goto Ld2;
                case 8: goto Lcf;
                case 9: goto Lcc;
                case 10: goto Lc9;
                case 11: goto Lc6;
                case 12: goto Lc3;
                case 13: goto L82;
                case 14: goto L82;
                case 15: goto Lbf;
                case 16: goto Lbb;
                case 17: goto Lb7;
                case 18: goto Lb3;
                case 19: goto Laf;
                case 20: goto Lac;
                case 21: goto La9;
                case 22: goto La6;
                case 23: goto La3;
                case 24: goto La0;
                case 25: goto L9d;
                case 26: goto L99;
                case 27: goto L95;
                default: goto L82;
            }
        L82:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unsupported sampling rate index "
            r0.<init>(r1)
            r0.append(r14)
            java.lang.String r0 = r0.toString()
            z3.B r0 = p509z3.B.c(r0)
            throw r0
        L95:
            r11 = 9600(0x2580, float:1.3452E-41)
            goto Lee
        L99:
            r11 = 12800(0x3200, float:1.7937E-41)
            goto Lee
        L9d:
            r11 = 14400(0x3840, float:2.0179E-41)
            goto Lee
        La0:
            r11 = 17075(0x42b3, float:2.3927E-41)
            goto Lee
        La3:
            r11 = 19200(0x4b00, float:2.6905E-41)
            goto Lee
        La6:
            r11 = 20000(0x4e20, float:2.8026E-41)
            goto Lee
        La9:
            r11 = 25600(0x6400, float:3.5873E-41)
            goto Lee
        Lac:
            r11 = 28800(0x7080, float:4.0357E-41)
            goto Lee
        Laf:
            r11 = 34150(0x8566, float:4.7854E-41)
            goto Lee
        Lb3:
            r11 = 38400(0x9600, float:5.381E-41)
            goto Lee
        Lb7:
            r11 = 40000(0x9c40, float:5.6052E-41)
            goto Lee
        Lbb:
            r11 = 51200(0xc800, float:7.1746E-41)
            goto Lee
        Lbf:
            r11 = 57600(0xe100, float:8.0715E-41)
            goto Lee
        Lc3:
            r11 = 7350(0x1cb6, float:1.03E-41)
            goto Lee
        Lc6:
            r11 = 8000(0x1f40, float:1.121E-41)
            goto Lee
        Lc9:
            r11 = 11025(0x2b11, float:1.545E-41)
            goto Lee
        Lcc:
            r11 = 12000(0x2ee0, float:1.6816E-41)
            goto Lee
        Lcf:
            r11 = 16000(0x3e80, float:2.2421E-41)
            goto Lee
        Ld2:
            r11 = 22050(0x5622, float:3.0899E-41)
            goto Lee
        Ld5:
            r11 = 24000(0x5dc0, float:3.3631E-41)
            goto Lee
        Ld8:
            r11 = 32000(0x7d00, float:4.4842E-41)
            goto Lee
        Ldb:
            r11 = 44100(0xac44, float:6.1797E-41)
            goto Lee
        Ldf:
            r11 = 48000(0xbb80, float:6.7262E-41)
            goto Lee
        Le3:
            r11 = 64000(0xfa00, float:8.9683E-41)
            goto Lee
        Le7:
            r11 = 88200(0x15888, float:1.23595E-40)
            goto Lee
        Leb:
            r11 = 96000(0x17700, float:1.34525E-40)
        Lee:
            int r14 = r2.g(r4)
            r15 = 4
            java.lang.String r9 = "Unsupported coreSbrFrameLengthIndex "
            if (r14 == 0) goto L11b
            if (r14 == r5) goto L118
            if (r14 == r8) goto L115
            if (r14 == r4) goto L115
            if (r14 != r15) goto L104
            r16 = 4096(0x1000, float:5.74E-42)
        L101:
            r17 = r16
            goto L11e
        L104:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r9)
            r0.append(r14)
            java.lang.String r0 = r0.toString()
            z3.B r0 = p509z3.B.c(r0)
            throw r0
        L115:
            r16 = 2048(0x800, float:2.87E-42)
            goto L101
        L118:
            r16 = 1024(0x400, float:1.435E-42)
            goto L101
        L11b:
            r16 = 768(0x300, float:1.076E-42)
            goto L101
        L11e:
            if (r14 == 0) goto L13f
            if (r14 == r5) goto L13f
            if (r14 == r8) goto L13d
            if (r14 == r4) goto L13b
            if (r14 != r15) goto L12a
            r9 = r5
            goto L140
        L12a:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r9)
            r0.append(r14)
            java.lang.String r0 = r0.toString()
            z3.B r0 = p509z3.B.c(r0)
            throw r0
        L13b:
            r9 = r4
            goto L140
        L13d:
            r9 = r8
            goto L140
        L13f:
            r9 = 0
        L140:
            r2.o(r8)
            G4.u.c(r2)
            int r14 = r2.g(r13)
            r10 = 0
            r18 = 0
        L14d:
            int r6 = r14 + 1
            r19 = r5
            r5 = 16
            if (r10 >= r6) goto L173
            int r6 = r2.g(r4)
            int r5 = G4.u.a(r2, r13, r3, r5)
            int r5 = r5 + 1
            int r18 = r5 + r18
            if (r6 == 0) goto L165
            if (r6 != r8) goto L16e
        L165:
            boolean r5 = r2.f()
            if (r5 == 0) goto L16e
            G4.u.c(r2)
        L16e:
            int r10 = r10 + 1
            r5 = r19
            goto L14d
        L173:
            int r6 = G4.u.a(r2, r15, r3, r5)
            int r6 = r6 + 1
            r2.n()
            r10 = 0
        L17d:
            r20 = 4611686018427387904(0x4000000000000000, double:2.0)
            if (r10 >= r6) goto L244
            int r14 = r2.g(r8)
            if (r14 == 0) goto L225
            r13 = r19
            if (r14 == r13) goto L1ac
            if (r14 == r4) goto L190
        L18d:
            r3 = 5
            goto L239
        L190:
            G4.u.a(r2, r15, r3, r5)
            int r13 = G4.u.a(r2, r15, r3, r5)
            boolean r14 = r2.f()
            if (r14 == 0) goto L1a1
            r14 = 0
            G4.u.a(r2, r3, r5, r14)
        L1a1:
            r2.n()
            if (r13 <= 0) goto L18d
            int r13 = r13 * 8
            r2.o(r13)
            goto L18d
        L1ac:
            r2.o(r4)
            boolean r13 = r2.f()
            if (r13 == 0) goto L1ba
            r14 = 13
            r2.o(r14)
        L1ba:
            if (r13 == 0) goto L1bf
            r2.n()
        L1bf:
            if (r9 <= 0) goto L1c9
            G4.u.b(r2)
            int r13 = r2.g(r8)
            goto L1ca
        L1c9:
            r13 = 0
        L1ca:
            if (r13 <= 0) goto L1ee
            r14 = 6
            r2.o(r14)
            int r5 = r2.g(r8)
            r2.o(r15)
            boolean r22 = r2.f()
            r3 = 5
            if (r22 == 0) goto L1e1
            r2.o(r3)
        L1e1:
            if (r13 == r8) goto L1e5
            if (r13 != r4) goto L1e8
        L1e5:
            r2.o(r14)
        L1e8:
            if (r5 != r8) goto L1ef
            r2.n()
            goto L1ef
        L1ee:
            r3 = 5
        L1ef:
            int r5 = r18 + (-1)
            double r13 = (double) r5
            double r13 = java.lang.Math.log(r13)
            double r20 = java.lang.Math.log(r20)
            double r13 = r13 / r20
            double r13 = java.lang.Math.floor(r13)
            int r5 = (int) r13
            r19 = 1
            int r5 = r5 + 1
            int r13 = r2.g(r8)
            if (r13 <= 0) goto L214
            boolean r14 = r2.f()
            if (r14 == 0) goto L214
            r2.o(r5)
        L214:
            boolean r14 = r2.f()
            if (r14 == 0) goto L21d
            r2.o(r5)
        L21d:
            if (r9 != 0) goto L239
            if (r13 != 0) goto L239
            r2.n()
            goto L239
        L225:
            r3 = r13
            r2.o(r4)
            boolean r5 = r2.f()
            if (r5 == 0) goto L234
            r14 = 13
            r2.o(r14)
        L234:
            if (r9 <= 0) goto L239
            G4.u.b(r2)
        L239:
            int r10 = r10 + 1
            r13 = r3
            r3 = 8
            r5 = 16
            r19 = 1
            goto L17d
        L244:
            boolean r3 = r2.f()
            if (r3 == 0) goto L28a
            r3 = 8
            int r4 = G4.u.a(r2, r8, r15, r3)
            r19 = 1
            int r4 = r4 + 1
            r5 = 0
            r6 = 0
        L256:
            if (r5 >= r4) goto L28b
            r8 = 16
            int r9 = G4.u.a(r2, r15, r3, r8)
            int r10 = G4.u.a(r2, r15, r3, r8)
            r13 = 7
            if (r9 != r13) goto L27f
            int r6 = r2.g(r15)
            int r6 = r6 + 1
            r2.o(r15)
            byte[] r9 = new byte[r6]
            r10 = 0
        L271:
            if (r10 >= r6) goto L27d
            int r13 = r2.g(r3)
            byte r13 = (byte) r13
            r9[r10] = r13
            int r10 = r10 + 1
            goto L271
        L27d:
            r6 = r9
            goto L283
        L27f:
            int r10 = r10 * r3
            r2.o(r10)
        L283:
            int r5 = r5 + 1
            r3 = 8
            r19 = 1
            goto L256
        L28a:
            r6 = 0
        L28b:
            switch(r11) {
                case 14700: goto L2a7;
                case 16000: goto L2a7;
                case 22050: goto L2a9;
                case 24000: goto L2a9;
                case 29400: goto L2a4;
                case 32000: goto L2a4;
                case 44100: goto L2a1;
                case 48000: goto L2a1;
                case 58800: goto L2a4;
                case 64000: goto L2a4;
                case 88200: goto L2a1;
                case 96000: goto L2a1;
                default: goto L28e;
            }
        L28e:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unsupported sampling rate "
            r0.<init>(r1)
            r0.append(r11)
            java.lang.String r0 = r0.toString()
            z3.B r0 = p509z3.B.c(r0)
            throw r0
        L2a1:
            r20 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            goto L2a9
        L2a4:
            r20 = 4609434218613702656(0x3ff8000000000000, double:1.5)
            goto L2a9
        L2a7:
            r20 = 4613937818241073152(0x4008000000000000, double:3.0)
        L2a9:
            double r2 = (double) r11
            double r2 = r2 * r20
            int r2 = (int) r2
            r3 = r17
            double r3 = (double) r3
            double r3 = r3 * r20
            int r3 = (int) r3
            r0.f4979q = r2
            r0.f4980r = r3
            long r2 = r0.f4982t
            long r4 = r7.f4985b
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L310
            r0.f4982t = r4
            java.lang.String r2 = "mhm1"
            r3 = -1
            if (r12 == r3) goto L2d8
            java.lang.Integer r3 = java.lang.Integer.valueOf(r12)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r4 = ".%02X"
            java.lang.String r3 = java.lang.String.format(r4, r3)
            java.lang.String r2 = r2.concat(r3)
        L2d8:
            if (r6 == 0) goto L2e4
            int r3 = r6.length
            if (r3 <= 0) goto L2e4
            byte[] r3 = C3.d0.f1725f
            Uf.l0 r10 = Uf.E.F(r3, r6)
            goto L2e5
        L2e4:
            r10 = 0
        L2e5:
            z3.r$a r3 = new z3.r$a
            r3.<init>()
            java.lang.String r4 = r0.f4968e
            r3.f86947a = r4
            java.lang.String r4 = "video/mp2t"
            java.lang.String r4 = p509z3.A.n(r4)
            r3.f86958m = r4
            java.lang.String r4 = "audio/mhm1"
            java.lang.String r4 = p509z3.A.n(r4)
            r3.f86959n = r4
            int r4 = r0.f4979q
            r3.f86932G = r4
            r3.f86956j = r2
            r3.f86962q = r10
            z3.r r2 = new z3.r
            r2.<init>(r3)
            Z3.M r3 = r0.f4969f
            r3.f(r2)
        L310:
            r13 = 1
            r0.f4983u = r13
        L313:
            r13 = 1
            goto L378
        L315:
            if (r2 != r12) goto L333
            C3.I r2 = new C3.I
            byte[] r3 = r13.f1638a
            int r4 = r3.length
            r2.<init>(r3, r4)
            boolean r3 = r2.f()
            if (r3 == 0) goto L32f
            r2.o(r8)
            r14 = 13
            int r6 = r2.g(r14)
            goto L330
        L32f:
            r6 = 0
        L330:
            r0.f4981s = r6
            goto L313
        L333:
            if (r2 != r8) goto L313
            boolean r2 = r0.f4983u
            if (r2 == 0) goto L33e
            r14 = 0
            r0.f4973j = r14
            r5 = 1
            goto L33f
        L33e:
            r5 = 0
        L33f:
            int r2 = r0.f4980r
            int r3 = r0.f4981s
            int r2 = r2 - r3
            double r2 = (double) r2
            r6 = 4696837146684686336(0x412e848000000000, double:1000000.0)
            double r2 = r2 * r6
            int r4 = r0.f4979q
            double r6 = (double) r4
            double r2 = r2 / r6
            double r6 = r0.f4970g
            long r6 = java.lang.Math.round(r6)
            boolean r4 = r0.f4972i
            if (r4 == 0) goto L361
            r14 = 0
            r0.f4972i = r14
            double r2 = r0.f4971h
            r0.f4970g = r2
            goto L366
        L361:
            double r8 = r0.f4970g
            double r8 = r8 + r2
            r0.f4970g = r8
        L366:
            Z3.M r2 = r0.f4969f
            r3 = r6
            int r6 = r0.f4977o
            r7 = 0
            r8 = 0
            r2.e(r3, r5, r6, r7, r8)
            r14 = 0
            r0.f4983u = r14
            r0.f4981s = r14
            r0.f4977o = r14
            goto L313
        L378:
            r0.f4967d = r13
            goto L9
        L37c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        L382:
            int r2 = r1.a()
            C3.K r3 = r0.f4964a
            int r5 = r3.a()
            int r2 = java.lang.Math.min(r2, r5)
            byte[] r5 = r3.f1638a
            int r6 = r3.f1639b
            r1.k(r5, r6, r2)
            r3.O(r2)
            int r2 = r3.a()
            if (r2 != 0) goto L4a9
            int r2 = r3.f1640c
            byte[] r5 = r3.f1638a
            C3.I r6 = r0.f4965b
            r6.l(r5, r2)
            r6.d()
            r5 = 8
            int r4 = G4.u.a(r6, r4, r5, r5)
            r7.f4984a = r4
            r9 = -1
            if (r4 != r9) goto L3ba
        L3b7:
            r4 = 0
            goto L45a
        L3ba:
            int r4 = java.lang.Math.max(r8, r5)
            r5 = 32
            int r4 = java.lang.Math.max(r4, r5)
            r9 = 63
            if (r4 > r9) goto L3ca
            r4 = 1
            goto L3cb
        L3ca:
            r4 = 0
        L3cb:
            F3.m.n(r4)
            r9 = 3
            r14 = 255(0xff, double:1.26E-321)
            long r11 = Wf.c.a(r9, r14)
            r20 = r9
            r9 = 4294967296(0x100000000, double:2.121995791E-314)
            Wf.c.a(r11, r9)
            int r4 = r6.b()
            if (r4 >= r8) goto L3eb
            r11 = -1
        L3e8:
            r20 = -1
            goto L415
        L3eb:
            long r11 = r6.i(r8)
            int r4 = (r11 > r20 ? 1 : (r11 == r20 ? 0 : -1))
            if (r4 != 0) goto L3e8
            int r4 = r6.b()
            r9 = 8
            r20 = -1
            if (r4 >= r9) goto L400
        L3fd:
            r11 = r20
            goto L415
        L400:
            long r9 = r6.i(r9)
            long r11 = r11 + r9
            int r4 = (r9 > r14 ? 1 : (r9 == r14 ? 0 : -1))
            if (r4 != 0) goto L415
            int r4 = r6.b()
            if (r4 >= r5) goto L410
            goto L3fd
        L410:
            long r4 = r6.i(r5)
            long r11 = r11 + r4
        L415:
            r7.f4985b = r11
            int r4 = (r11 > r20 ? 1 : (r11 == r20 ? 0 : -1))
            if (r4 != 0) goto L41c
            goto L3b7
        L41c:
            r4 = 16
            int r4 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r4 > 0) goto L494
            r4 = 0
            int r4 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r4 != 0) goto L44c
            int r4 = r7.f4984a
            r5 = 1
            if (r4 == r5) goto L444
            if (r4 == r8) goto L43c
            r5 = 17
            if (r4 == r5) goto L434
            goto L44c
        L434:
            java.lang.String r0 = "AudioTruncation packet with invalid packet label 0"
            r1 = 0
            z3.B r0 = p509z3.B.a(r1, r0)
            throw r0
        L43c:
            r1 = 0
            java.lang.String r0 = "Mpegh3daFrame packet with invalid packet label 0"
            z3.B r0 = p509z3.B.a(r1, r0)
            throw r0
        L444:
            r1 = 0
            java.lang.String r0 = "Mpegh3daConfig packet with invalid packet label 0"
            z3.B r0 = p509z3.B.a(r1, r0)
            throw r0
        L44c:
            r4 = 11
            r5 = 24
            int r4 = G4.u.a(r6, r4, r5, r5)
            r7.f4986c = r4
            r9 = -1
            if (r4 == r9) goto L3b7
            r4 = 1
        L45a:
            if (r4 == 0) goto L468
            r14 = 0
            r0.f4976n = r14
            int r5 = r0.f4977o
            int r6 = r7.f4986c
            int r6 = r6 + r2
            int r6 = r6 + r5
            r0.f4977o = r6
            goto L469
        L468:
            r14 = 0
        L469:
            if (r4 == 0) goto L484
            r3.N(r14)
            Z3.M r2 = r0.f4969f
            int r4 = r3.f1640c
            r2.b(r4, r3)
            r3.K(r8)
            int r2 = r7.f4986c
            r13.K(r2)
            r13 = 1
            r0.f4975m = r13
            r0.f4967d = r8
            goto L9
        L484:
            int r2 = r3.f1640c
            r4 = 15
            if (r2 >= r4) goto L9
            int r2 = r2 + 1
            r3.M(r2)
            r14 = 0
            r0.f4975m = r14
            goto L9
        L494:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Contains sub-stream with an invalid packet label "
            r0.<init>(r1)
            long r1 = r7.f4985b
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            z3.B r0 = p509z3.B.c(r0)
            throw r0
        L4a9:
            r14 = 0
            r0.f4975m = r14
            goto L9
        L4ae:
            int r2 = r0.f4974k
            r3 = r2 & 2
            if (r3 != 0) goto L4bb
            int r2 = r1.f1640c
            r1.N(r2)
            goto L9
        L4bb:
            r2 = r2 & 4
            if (r2 != 0) goto L4e6
        L4bf:
            int r2 = r1.a()
            if (r2 <= 0) goto L9
            int r2 = r0.l
            r22 = 8
            int r2 = r2 << 8
            r0.l = r2
            int r3 = r1.A()
            r2 = r2 | r3
            r0.l = r2
            r3 = 16777215(0xffffff, float:2.3509886E-38)
            r2 = r2 & r3
            r3 = 12583333(0xc001a5, float:1.7633005E-38)
            if (r2 != r3) goto L4bf
            int r2 = r1.f1639b
            int r2 = r2 - r4
            r1.N(r2)
            r14 = 0
            r0.l = r14
        L4e6:
            r13 = 1
            r0.f4967d = r13
            goto L9
        L4eb:
            return
    }

    @Override // G4.InterfaceC1144l
    public final void c(boolean r1) {
            r0 = this;
            return
    }

    @Override // G4.InterfaceC1144l
    public final void d(Z3.InterfaceC2808p r2, G4.K.c r3) {
            r1 = this;
            r3.a()
            r3.b()
            java.lang.String r0 = r3.f4711e
            r1.f4968e = r0
            r3.b()
            int r3 = r3.f4710d
            r0 = 1
            Z3.M r2 = r2.track(r3, r0)
            r1.f4969f = r2
            return
    }

    @Override // G4.InterfaceC1144l
    public final void packetStarted(long r3, int r5) {
            r2 = this;
            r2.f4974k = r5
            boolean r5 = r2.f4973j
            if (r5 != 0) goto L11
            int r5 = r2.f4977o
            if (r5 != 0) goto Le
            boolean r5 = r2.f4975m
            if (r5 != 0) goto L11
        Le:
            r5 = 1
            r2.f4972i = r5
        L11:
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r5 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r5 == 0) goto L25
            boolean r5 = r2.f4972i
            if (r5 == 0) goto L22
            double r3 = (double) r3
            r2.f4971h = r3
            return
        L22:
            double r3 = (double) r3
            r2.f4970g = r3
        L25:
            return
    }

    @Override // G4.InterfaceC1144l
    public final void seek() {
            r3 = this;
            r0 = 0
            r3.f4967d = r0
            r3.l = r0
            C3.K r1 = r3.f4964a
            r2 = 2
            r1.K(r2)
            r3.f4976n = r0
            r3.f4977o = r0
            r1 = -2147483647(0xffffffff80000001, float:-1.4E-45)
            r3.f4979q = r1
            r1 = -1
            r3.f4980r = r1
            r3.f4981s = r0
            r1 = -1
            r3.f4982t = r1
            r3.f4983u = r0
            r3.f4972i = r0
            r0 = 1
            r3.f4975m = r0
            r3.f4973j = r0
            r0 = -4332462841530417152(0xc3e0000000000000, double:-9.223372036854776E18)
            r3.f4970g = r0
            r3.f4971h = r0
            return
    }
}
