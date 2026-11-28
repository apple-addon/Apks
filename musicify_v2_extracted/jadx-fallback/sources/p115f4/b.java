package p115f4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Z3.InterfaceC2806n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3.K f57876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3.K f57877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3.K f57878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C3.K f57879d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p115f4.c f57880e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Z3.InterfaceC2808p f57881f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f57882g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f57883h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f57884i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f57885j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f57886k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f57887m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f57888n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public p115f4.a f57889o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public p115f4.e f57890p;

    static {
            return
    }

    public b() {
            r3 = this;
            r3.<init>()
            C3.K r0 = new C3.K
            r1 = 4
            r0.<init>(r1)
            r3.f57876a = r0
            C3.K r0 = new C3.K
            r1 = 9
            r0.<init>(r1)
            r3.f57877b = r0
            C3.K r0 = new C3.K
            r1 = 11
            r0.<init>(r1)
            r3.f57878c = r0
            C3.K r0 = new C3.K
            r0.<init>()
            r3.f57879d = r0
            f4.c r0 = new f4.c
            Z3.l r1 = new Z3.l
            r1.<init>()
            r0.<init>(r1)
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0.f57891b = r1
            r1 = 0
            long[] r2 = new long[r1]
            r0.f57892c = r2
            long[] r1 = new long[r1]
            r0.f57893d = r1
            r3.f57880e = r0
            r0 = 1
            r3.f57882g = r0
            return
    }

    @Override // Z3.InterfaceC2806n
    public final void a(Z3.InterfaceC2808p r1) {
            r0 = this;
            r0.f57881f = r1
            return
    }

    @Override // Z3.InterfaceC2806n
    public final boolean b(Z3.InterfaceC2807o r4) throws java.io.IOException {
            r3 = this;
            C3.K r3 = r3.f57876a
            byte[] r0 = r3.f1638a
            Z3.j r4 = (Z3.C2802j) r4
            r1 = 0
            r2 = 3
            r4.peekFully(r0, r1, r2, r1)
            r3.N(r1)
            int r0 = r3.D()
            r2 = 4607062(0x464c56, float:6.455869E-39)
            if (r0 == r2) goto L18
            goto L4c
        L18:
            byte[] r0 = r3.f1638a
            r2 = 2
            r4.peekFully(r0, r1, r2, r1)
            r3.N(r1)
            int r0 = r3.H()
            r0 = r0 & 250(0xfa, float:3.5E-43)
            if (r0 == 0) goto L2a
            goto L4c
        L2a:
            byte[] r0 = r3.f1638a
            r2 = 4
            r4.peekFully(r0, r1, r2, r1)
            r3.N(r1)
            int r0 = r3.m()
            r4.f28094f = r1
            r4.c(r0, r1)
            byte[] r0 = r3.f1638a
            r4.peekFully(r0, r1, r2, r1)
            r3.N(r1)
            int r3 = r3.m()
            if (r3 != 0) goto L4c
            r3 = 1
            return r3
        L4c:
            return r1
    }

    @Override // Z3.InterfaceC2806n
    public final int c(Z3.InterfaceC2807o r32, Z3.E r33) throws java.io.IOException {
            r31 = this;
            r0 = r31
            Z3.p r1 = r0.f57881f
            r1.getClass()
        L7:
            int r1 = r0.f57882g
            r2 = 4
            r3 = 0
            r4 = 1
            r5 = 9
            r6 = 8
            r7 = 2
            if (r1 == r4) goto L400
            r8 = 3
            if (r1 == r7) goto L3f1
            if (r1 == r8) goto L3b4
            if (r1 != r2) goto L3ae
            boolean r1 = r0.f57883h
            r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            f4.c r12 = r0.f57880e
            if (r1 == 0) goto L2d
            long r13 = r0.f57884i
            long r10 = r0.f57887m
            long r13 = r13 + r10
        L2a:
            r18 = r13
            goto L39
        L2d:
            long r10 = r12.f57891b
            int r1 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r1 != 0) goto L36
            r18 = 0
            goto L39
        L36:
            long r13 = r0.f57887m
            goto L2a
        L39:
            int r1 = r0.f57886k
            if (r1 != r6) goto L16e
            f4.a r6 = r0.f57889o
            if (r6 == 0) goto L16e
            boolean r1 = r0.f57888n
            if (r1 != 0) goto L51
            Z3.p r1 = r0.f57881f
            Z3.F$b r5 = new Z3.F$b
            r5.<init>(r8)
            r1.b(r5)
            r0.f57888n = r4
        L51:
            f4.a r1 = r0.f57889o
            r5 = r32
            Z3.j r5 = (Z3.C2802j) r5
            C3.K r5 = r0.f(r5)
            boolean r6 = r1.f57873b
            r10 = 1
            if (r6 != 0) goto Lde
            int r6 = r5.A()
            int r11 = r6 >> 4
            r11 = r11 & 15
            r1.f57875d = r11
            Z3.M r13 = r1.f57894a
            java.lang.String r14 = "video/x-flv"
            r15 = 2
            if (r11 != r15) goto L95
            int r6 = r6 >> r15
            r6 = r6 & 3
            int[] r11 = p115f4.a.f57872e
            r6 = r11[r6]
            z3.r$a r11 = new z3.r$a
            r11.<init>()
            java.lang.String r14 = p509z3.A.n(r14)
            r11.f86958m = r14
            java.lang.String r14 = "audio/mpeg"
            java.lang.String r14 = p509z3.A.n(r14)
            r11.f86959n = r14
            r11.f86931F = r10
            r11.f86932G = r6
            J3.C1365w.a(r11, r13)
            r1.f57874c = r10
            goto Ldb
        L95:
            r6 = 7
            if (r11 == r6) goto Lb8
            r15 = 8
            if (r11 != r15) goto L9d
            goto Lb8
        L9d:
            r6 = 10
            if (r11 != r6) goto La2
            goto Ldb
        La2:
            f4.d$a r0 = new f4.d$a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Audio format not supported: "
            r2.<init>(r3)
            int r1 = r1.f57875d
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.<init>(r1)
            throw r0
        Lb8:
            if (r11 != r6) goto Lbd
            java.lang.String r6 = "audio/g711-alaw"
            goto Lbf
        Lbd:
            java.lang.String r6 = "audio/g711-mlaw"
        Lbf:
            z3.r$a r11 = new z3.r$a
            r11.<init>()
            java.lang.String r14 = p509z3.A.n(r14)
            r11.f86958m = r14
            java.lang.String r6 = p509z3.A.n(r6)
            r11.f86959n = r6
            r11.f86931F = r10
            r6 = 8000(0x1f40, float:1.121E-41)
            r11.f86932G = r6
            J3.C1365w.a(r11, r13)
            r1.f57874c = r10
        Ldb:
            r1.f57873b = r10
            goto Le1
        Lde:
            r5.O(r10)
        Le1:
            int r6 = r1.f57875d
            r10 = 2
            Z3.M r11 = r1.f57894a
            r13 = 1
            if (r6 != r10) goto L100
            int r6 = r5.a()
            r11.b(r6, r5)
            Z3.M r1 = r1.f57894a
            r20 = 1
            r22 = 0
            r23 = 0
            r17 = r1
            r21 = r6
            r17.e(r18, r20, r21, r22, r23)
            goto L169
        L100:
            int r6 = r5.A()
            r10 = 0
            if (r6 != 0) goto L14b
            boolean r14 = r1.f57874c
            if (r14 != 0) goto L14b
            int r6 = r5.a()
            byte[] r14 = new byte[r6]
            r5.k(r14, r10, r6)
            C3.I r5 = new C3.I
            r5.<init>(r14, r6)
            Z3.a$a r5 = Z3.C2793a.b(r5, r10)
            z3.r$a r6 = new z3.r$a
            r6.<init>()
            java.lang.String r15 = "video/x-flv"
            java.lang.String r15 = p509z3.A.n(r15)
            r6.f86958m = r15
            java.lang.String r15 = "audio/mp4a-latm"
            java.lang.String r15 = p509z3.A.n(r15)
            r6.f86959n = r15
            java.lang.String r15 = r5.f28023c
            r6.f86956j = r15
            int r15 = r5.f28022b
            r6.f86931F = r15
            int r5 = r5.f28021a
            r6.f86932G = r5
            java.util.List r5 = java.util.Collections.singletonList(r14)
            r6.f86962q = r5
            J3.C1365w.a(r6, r11)
            r1.f57874c = r13
        L149:
            r13 = r10
            goto L169
        L14b:
            int r14 = r1.f57875d
            r15 = 10
            if (r14 != r15) goto L153
            if (r6 != r13) goto L149
        L153:
            int r6 = r5.a()
            r11.b(r6, r5)
            Z3.M r1 = r1.f57894a
            r20 = 1
            r22 = 0
            r23 = 0
            r17 = r1
            r21 = r6
            r17.e(r18, r20, r21, r22, r23)
        L169:
            r1 = r4
            r16 = r8
            goto L391
        L16e:
            if (r1 != r5) goto L29f
            f4.e r5 = r0.f57890p
            if (r5 == 0) goto L29f
            boolean r1 = r0.f57888n
            if (r1 != 0) goto L184
            Z3.p r1 = r0.f57881f
            Z3.F$b r5 = new Z3.F$b
            r5.<init>(r8)
            r1.b(r5)
            r0.f57888n = r4
        L184:
            f4.e r1 = r0.f57890p
            r5 = r32
            Z3.j r5 = (Z3.C2802j) r5
            C3.K r5 = r0.f(r5)
            r1.getClass()
            int r6 = r5.A()
            int r10 = r6 >> 4
            r10 = r10 & 15
            r6 = r6 & 15
            r11 = 7
            if (r6 != r11) goto L293
            r1.f57900g = r10
            r6 = 5
            if (r10 == r6) goto L1a5
            r6 = 1
            goto L1a6
        L1a5:
            r6 = 0
        L1a6:
            if (r6 == 0) goto L28c
            int r6 = r5.A()
            r10 = 3
            r5.f(r10)
            byte[] r11 = r5.f1638a
            int r13 = r5.f1639b
            int r14 = r13 + 1
            r5.f1639b = r14
            r15 = r11[r13]
            r15 = r15 & 255(0xff, float:3.57E-43)
            int r15 = r15 << 24
            int r15 = r15 >> 8
            r16 = r8
            int r8 = r13 + 2
            r5.f1639b = r8
            r9 = r11[r14]
            r9 = r9 & 255(0xff, float:3.57E-43)
            int r9 = r9 << 8
            r9 = r9 | r15
            int r13 = r13 + r10
            r5.f1639b = r13
            r8 = r11[r8]
            r8 = r8 & 255(0xff, float:3.57E-43)
            r8 = r8 | r9
            long r8 = (long) r8
            r10 = 1000(0x3e8, double:4.94E-321)
            long r8 = r8 * r10
            long r25 = r8 + r18
            r8 = 1
            Z3.M r9 = r1.f57894a
            r10 = 0
            if (r6 != 0) goto L22f
            boolean r11 = r1.f57898e
            if (r11 != 0) goto L22f
            C3.K r6 = new C3.K
            int r11 = r5.a()
            byte[] r11 = new byte[r11]
            r6.<init>(r11)
            int r13 = r5.a()
            r5.k(r11, r10, r13)
            Z3.d r5 = Z3.C2796d.a(r6)
            int r6 = r5.f28042b
            r1.f57897d = r6
            z3.r$a r6 = new z3.r$a
            r6.<init>()
            java.lang.String r11 = "video/x-flv"
            java.lang.String r11 = p509z3.A.n(r11)
            r6.f86958m = r11
            java.lang.String r11 = "video/avc"
            java.lang.String r11 = p509z3.A.n(r11)
            r6.f86959n = r11
            java.lang.String r11 = r5.l
            r6.f86956j = r11
            int r11 = r5.f28043c
            r6.f86966u = r11
            int r11 = r5.f28044d
            r6.f86967v = r11
            float r11 = r5.f28051k
            r6.f86926A = r11
            java.util.ArrayList r5 = r5.f28041a
            r6.f86962q = r5
            J3.C1365w.a(r6, r9)
            r1.f57898e = r8
        L22d:
            r8 = r10
            goto L288
        L22f:
            if (r6 != r8) goto L22d
            boolean r6 = r1.f57898e
            if (r6 == 0) goto L22d
            int r6 = r1.f57900g
            if (r6 != r8) goto L23c
            r27 = r8
            goto L23e
        L23c:
            r27 = r10
        L23e:
            boolean r6 = r1.f57899f
            if (r6 != 0) goto L245
            if (r27 != 0) goto L245
            goto L22d
        L245:
            C3.K r6 = r1.f57896c
            byte[] r11 = r6.f1638a
            r11[r10] = r10
            r11[r8] = r10
            r13 = 2
            r11[r13] = r10
            int r11 = r1.f57897d
            r13 = 4
            int r11 = 4 - r11
            r28 = r10
        L257:
            int r14 = r5.a()
            if (r14 <= 0) goto L27b
            byte[] r14 = r6.f1638a
            int r15 = r1.f57897d
            r5.k(r14, r11, r15)
            r6.N(r10)
            int r14 = r6.E()
            C3.K r15 = r1.f57895b
            r15.N(r10)
            r9.b(r13, r15)
            int r28 = r28 + 4
            r9.b(r14, r5)
            int r28 = r28 + r14
            goto L257
        L27b:
            r30 = 0
            Z3.M r5 = r1.f57894a
            r29 = 0
            r24 = r5
            r24.e(r25, r27, r28, r29, r30)
            r1.f57899f = r8
        L288:
            if (r8 == 0) goto L383
            r13 = r4
            goto L290
        L28c:
            r16 = r8
            goto L383
        L290:
            r1 = r4
            goto L391
        L293:
            f4.d$a r0 = new f4.d$a
            java.lang.String r1 = "Video format not supported: "
            java.lang.String r1 = F9.c.a(r6, r1)
            r0.<init>(r1)
            throw r0
        L29f:
            r16 = r8
            r5 = 18
            if (r1 != r5) goto L386
            boolean r1 = r0.f57888n
            if (r1 != 0) goto L386
            r1 = r32
            Z3.j r1 = (Z3.C2802j) r1
            C3.K r1 = r0.f(r1)
            r12.getClass()
            r12.getClass()
            int r5 = r1.A()
            r6 = 2
            r8 = 0
            if (r5 == r6) goto L2c1
            goto L36d
        L2c1:
            java.lang.String r5 = p115f4.c.c(r1)
            java.lang.String r6 = "onMetaData"
            boolean r5 = r6.equals(r5)
            if (r5 != 0) goto L2cf
            goto L36d
        L2cf:
            int r5 = r1.a()
            if (r5 != 0) goto L2d7
            goto L36d
        L2d7:
            int r5 = r1.A()
            r6 = 8
            if (r5 == r6) goto L2e1
            goto L36d
        L2e1:
            java.util.HashMap r1 = p115f4.c.b(r1)
            java.lang.String r5 = "duration"
            java.lang.Object r5 = r1.get(r5)
            boolean r6 = r5 instanceof java.lang.Double
            r9 = 4696837146684686336(0x412e848000000000, double:1000000.0)
            if (r6 == 0) goto L304
            java.lang.Double r5 = (java.lang.Double) r5
            double r5 = r5.doubleValue()
            r13 = 0
            int r11 = (r5 > r13 ? 1 : (r5 == r13 ? 0 : -1))
            if (r11 <= 0) goto L304
            double r5 = r5 * r9
            long r5 = (long) r5
            r12.f57891b = r5
        L304:
            java.lang.String r5 = "keyframes"
            java.lang.Object r1 = r1.get(r5)
            boolean r5 = r1 instanceof java.util.Map
            if (r5 == 0) goto L36d
            java.util.Map r1 = (java.util.Map) r1
            java.lang.String r5 = "filepositions"
            java.lang.Object r5 = r1.get(r5)
            java.lang.String r6 = "times"
            java.lang.Object r1 = r1.get(r6)
            boolean r6 = r5 instanceof java.util.List
            if (r6 == 0) goto L36d
            boolean r6 = r1 instanceof java.util.List
            if (r6 == 0) goto L36d
            java.util.List r5 = (java.util.List) r5
            java.util.List r1 = (java.util.List) r1
            int r6 = r1.size()
            long[] r11 = new long[r6]
            r12.f57892c = r11
            long[] r11 = new long[r6]
            r12.f57893d = r11
            r11 = r8
        L335:
            if (r11 >= r6) goto L36d
            java.lang.Object r13 = r5.get(r11)
            java.lang.Object r14 = r1.get(r11)
            boolean r15 = r14 instanceof java.lang.Double
            if (r15 == 0) goto L365
            boolean r15 = r13 instanceof java.lang.Double
            if (r15 == 0) goto L365
            long[] r15 = r12.f57892c
            java.lang.Double r14 = (java.lang.Double) r14
            double r18 = r14.doubleValue()
            r20 = r9
            double r9 = r18 * r20
            long r9 = (long) r9
            r15[r11] = r9
            long[] r9 = r12.f57893d
            java.lang.Double r13 = (java.lang.Double) r13
            long r13 = r13.longValue()
            r9[r11] = r13
            int r11 = r11 + 1
            r9 = r20
            goto L335
        L365:
            long[] r1 = new long[r8]
            r12.f57892c = r1
            long[] r1 = new long[r8]
            r12.f57893d = r1
        L36d:
            long r5 = r12.f57891b
            int r1 = (r5 > r16 ? 1 : (r5 == r16 ? 0 : -1))
            if (r1 == 0) goto L383
            Z3.p r1 = r0.f57881f
            Z3.C r8 = new Z3.C
            long[] r9 = r12.f57893d
            long[] r10 = r12.f57892c
            r8.<init>(r5, r9, r10)
            r1.b(r8)
            r0.f57888n = r4
        L383:
            r13 = r3
            goto L290
        L386:
            int r1 = r0.l
            r5 = r32
            Z3.j r5 = (Z3.C2802j) r5
            r5.h(r1, r3)
            r1 = r3
            r13 = r1
        L391:
            boolean r5 = r0.f57883h
            if (r5 != 0) goto L3a7
            if (r13 == 0) goto L3a7
            r0.f57883h = r4
            long r4 = r12.f57891b
            int r4 = (r4 > r16 ? 1 : (r4 == r16 ? 0 : -1))
            if (r4 != 0) goto L3a3
            long r4 = r0.f57887m
            long r10 = -r4
            goto L3a5
        L3a3:
            r10 = 0
        L3a5:
            r0.f57884i = r10
        L3a7:
            r0.f57885j = r2
            r0.f57882g = r7
            if (r1 == 0) goto L7
            return r3
        L3ae:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        L3b4:
            C3.K r1 = r0.f57878c
            byte[] r5 = r1.f1638a
            r6 = 11
            r7 = r32
            Z3.j r7 = (Z3.C2802j) r7
            boolean r4 = r7.readFully(r5, r3, r6, r4)
            if (r4 != 0) goto L3c5
            goto L40e
        L3c5:
            r1.N(r3)
            int r3 = r1.A()
            r0.f57886k = r3
            int r3 = r1.D()
            r0.l = r3
            int r3 = r1.D()
            long r3 = (long) r3
            r0.f57887m = r3
            int r3 = r1.A()
            int r3 = r3 << 24
            long r3 = (long) r3
            long r5 = r0.f57887m
            long r3 = r3 | r5
            r5 = 1000(0x3e8, double:4.94E-321)
            long r3 = r3 * r5
            r0.f57887m = r3
            r1.O(r8)
            r0.f57882g = r2
            goto L7
        L3f1:
            int r1 = r0.f57885j
            r2 = r32
            Z3.j r2 = (Z3.C2802j) r2
            r2.h(r1, r3)
            r0.f57885j = r3
            r0.f57882g = r8
            goto L7
        L400:
            C3.K r1 = r0.f57877b
            byte[] r8 = r1.f1638a
            r9 = r32
            Z3.j r9 = (Z3.C2802j) r9
            boolean r8 = r9.readFully(r8, r3, r5, r4)
            if (r8 != 0) goto L410
        L40e:
            r0 = -1
            return r0
        L410:
            r1.N(r3)
            r1.O(r2)
            int r2 = r1.A()
            r8 = r2 & 4
            if (r8 == 0) goto L420
            r8 = r4
            goto L421
        L420:
            r8 = r3
        L421:
            r2 = r2 & 1
            if (r2 == 0) goto L426
            r3 = r4
        L426:
            if (r8 == 0) goto L439
            f4.a r2 = r0.f57889o
            if (r2 != 0) goto L439
            f4.a r2 = new f4.a
            Z3.p r8 = r0.f57881f
            Z3.M r4 = r8.track(r6, r4)
            r2.<init>(r4)
            r0.f57889o = r2
        L439:
            if (r3 == 0) goto L44c
            f4.e r2 = r0.f57890p
            if (r2 != 0) goto L44c
            f4.e r2 = new f4.e
            Z3.p r3 = r0.f57881f
            Z3.M r3 = r3.track(r5, r7)
            r2.<init>(r3)
            r0.f57890p = r2
        L44c:
            Z3.p r2 = r0.f57881f
            r2.endTracks()
            int r1 = r1.m()
            int r1 = r1 + (-5)
            r0.f57885j = r1
            r0.f57882g = r7
            goto L7
    }

    public final C3.K f(Z3.C2802j r6) throws java.io.IOException {
            r5 = this;
            int r0 = r5.l
            C3.K r1 = r5.f57879d
            byte[] r2 = r1.f1638a
            int r3 = r2.length
            r4 = 0
            if (r0 <= r3) goto L17
            int r2 = r2.length
            int r2 = r2 * 2
            int r0 = java.lang.Math.max(r2, r0)
            byte[] r0 = new byte[r0]
            r1.L(r0, r4)
            goto L1a
        L17:
            r1.N(r4)
        L1a:
            int r0 = r5.l
            r1.M(r0)
            byte[] r0 = r1.f1638a
            int r5 = r5.l
            r6.readFully(r0, r4, r5, r4)
            return r1
    }

    @Override // Z3.InterfaceC2806n
    public final void release() {
            r0 = this;
            return
    }

    @Override // Z3.InterfaceC2806n
    public final void seek(long r1, long r3) {
            r0 = this;
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r2 = 0
            if (r1 != 0) goto Ld
            r1 = 1
            r0.f57882g = r1
            r0.f57883h = r2
            goto L10
        Ld:
            r1 = 3
            r0.f57882g = r1
        L10:
            r0.f57885j = r2
            return
    }
}
