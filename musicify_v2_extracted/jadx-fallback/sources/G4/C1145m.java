package G4;

/* JADX INFO: renamed from: G4.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1145m implements G4.InterfaceC1144l {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final double[] f4805r = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.String f4806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Z3.M f4807b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final G4.N f4808c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f4809d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C3.K f4810e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final G4.v f4811f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean[] f4812g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final G4.C1145m.a f4813h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f4814i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4815j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f4816k;
    public long l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f4817m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f4818n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f4819o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f4820p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f4821q;

    /* JADX INFO: renamed from: G4.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final byte[] f4822e = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f4823a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4824b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f4825c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public byte[] f4826d;

        static {
                r0 = 3
                byte[] r0 = new byte[r0]
                r0 = {x000a: FILL_ARRAY_DATA , data: [0, 0, 1} // fill-array
                G4.C1145m.a.f4822e = r0
                return
        }

        public final void a(byte[] r4, int r5, int r6) {
                r3 = this;
                boolean r0 = r3.f4823a
                if (r0 != 0) goto L5
                return
            L5:
                int r6 = r6 - r5
                byte[] r0 = r3.f4826d
                int r1 = r0.length
                int r2 = r3.f4824b
                int r2 = r2 + r6
                if (r1 >= r2) goto L16
                int r2 = r2 * 2
                byte[] r0 = java.util.Arrays.copyOf(r0, r2)
                r3.f4826d = r0
            L16:
                byte[] r0 = r3.f4826d
                int r1 = r3.f4824b
                java.lang.System.arraycopy(r4, r5, r0, r1, r6)
                int r4 = r3.f4824b
                int r4 = r4 + r6
                r3.f4824b = r4
                return
        }
    }

    static {
            r0 = 8
            double[] r0 = new double[r0]
            r0 = {x000a: FILL_ARRAY_DATA , data: [4627441868472394375, 4627448617123184640, 4627730092099895296, 4629129031169960744, 4629137466983448576, 4632233691727265792, 4633632630797331240, 4633641066610819072} // fill-array
            G4.C1145m.f4805r = r0
            return
    }

    public C1145m(G4.N r2, java.lang.String r3) {
            r1 = this;
            r1.<init>()
            r1.f4808c = r2
            r1.f4809d = r3
            r3 = 4
            boolean[] r3 = new boolean[r3]
            r1.f4812g = r3
            G4.m$a r3 = new G4.m$a
            r3.<init>()
            r0 = 128(0x80, float:1.8E-43)
            byte[] r0 = new byte[r0]
            r3.f4826d = r0
            r1.f4813h = r3
            if (r2 == 0) goto L2c
            G4.v r2 = new G4.v
            r3 = 178(0xb2, float:2.5E-43)
            r2.<init>(r3)
            r1.f4811f = r2
            C3.K r2 = new C3.K
            r2.<init>()
            r1.f4810e = r2
            goto L31
        L2c:
            r2 = 0
            r1.f4811f = r2
            r1.f4810e = r2
        L31:
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r1.f4817m = r2
            r1.f4819o = r2
            return
    }

    @Override // G4.InterfaceC1144l
    public final void b(C3.K r29) {
            r28 = this;
            r0 = r28
            r1 = r29
            r5 = 3
            Z3.M r6 = r0.f4807b
            r6.getClass()
            int r6 = r1.f1639b
            int r7 = r1.f1640c
            byte[] r8 = r1.f1638a
            long r9 = r0.f4814i
            int r11 = r1.a()
            long r11 = (long) r11
            long r9 = r9 + r11
            r0.f4814i = r9
            Z3.M r9 = r0.f4807b
            int r10 = r1.a()
            r9.b(r10, r1)
        L23:
            boolean[] r9 = r0.f4812g
            int r9 = D3.g.b(r8, r6, r7, r9)
            G4.m$a r10 = r0.f4813h
            G4.v r11 = r0.f4811f
            if (r9 != r7) goto L3c
            boolean r0 = r0.f4816k
            if (r0 != 0) goto L36
            r10.a(r8, r6, r7)
        L36:
            if (r11 == 0) goto L3b
            r11.a(r8, r6, r7)
        L3b:
            return
        L3c:
            byte[] r12 = r1.f1638a
            int r13 = r9 + 3
            r12 = r12[r13]
            r12 = r12 & 255(0xff, float:3.57E-43)
            int r14 = r9 - r6
            boolean r15 = r0.f4816k
            r16 = 1
            r4 = 0
            if (r15 != 0) goto L161
            if (r14 <= 0) goto L52
            r10.a(r8, r6, r9)
        L52:
            if (r14 >= 0) goto L58
            int r15 = -r14
        L55:
            r17 = 4
            goto L5a
        L58:
            r15 = r4
            goto L55
        L5a:
            boolean r3 = r10.f4823a
            if (r3 == 0) goto L151
            int r3 = r10.f4824b
            int r3 = r3 - r15
            r10.f4824b = r3
            int r15 = r10.f4825c
            if (r15 != 0) goto L6f
            r15 = 181(0xb5, float:2.54E-43)
            if (r12 != r15) goto L6f
            r10.f4825c = r3
            goto L159
        L6f:
            r10.f4823a = r4
            java.lang.String r3 = r0.f4806a
            r3.getClass()
            byte[] r15 = r10.f4826d
            int r4 = r10.f4824b
            byte[] r4 = java.util.Arrays.copyOf(r15, r4)
            r15 = r4[r17]
            r15 = r15 & 255(0xff, float:3.57E-43)
            r18 = 5
            r5 = r4[r18]
            r2 = r5 & 255(0xff, float:3.57E-43)
            r21 = 6
            r22 = r2
            r2 = r4[r21]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r15 = r15 << 4
            int r21 = r22 >> 4
            r15 = r15 | r21
            r5 = r5 & 15
            r21 = r2
            r2 = 8
            int r5 = r5 << r2
            r5 = r5 | r21
            r21 = 7
            r2 = r4[r21]
            r2 = r2 & 240(0xf0, float:3.36E-43)
            int r2 = r2 >> 4
            r23 = r4
            r4 = 2
            if (r2 == r4) goto Lc6
            r4 = 3
            if (r2 == r4) goto Lc0
            r4 = r17
            if (r2 == r4) goto Lb8
            r2 = 1065353216(0x3f800000, float:1.0)
        Lb5:
            r17 = 4
            goto Lcf
        Lb8:
            int r2 = r5 * 121
            float r2 = (float) r2
            int r4 = r15 * 100
        Lbd:
            float r4 = (float) r4
            float r2 = r2 / r4
            goto Lb5
        Lc0:
            int r2 = r5 * 16
            float r2 = (float) r2
            int r4 = r15 * 9
            goto Lbd
        Lc6:
            int r2 = r5 * 4
            float r2 = (float) r2
            r19 = 3
            int r4 = r15 * 3
            float r4 = (float) r4
            float r2 = r2 / r4
        Lcf:
            z3.r$a r4 = new z3.r$a
            r4.<init>()
            r4.f86947a = r3
            java.lang.String r3 = r0.f4809d
            java.lang.String r3 = p509z3.A.n(r3)
            r4.f86958m = r3
            java.lang.String r3 = "video/mpeg2"
            java.lang.String r3 = p509z3.A.n(r3)
            r4.f86959n = r3
            r4.f86966u = r15
            r4.f86967v = r5
            r4.f86926A = r2
            java.util.List r2 = java.util.Collections.singletonList(r23)
            r4.f86962q = r2
            z3.r r2 = new z3.r
            r2.<init>(r4)
            r3 = r23[r21]
            r3 = r3 & 15
            int r3 = r3 + (-1)
            if (r3 < 0) goto L12e
            r4 = 8
            if (r3 >= r4) goto L12e
            double[] r4 = G4.C1145m.f4805r
            r3 = r4[r3]
            int r5 = r10.f4825c
            int r5 = r5 + 9
            r5 = r23[r5]
            r10 = r5 & 96
            int r10 = r10 >> 5
            r5 = r5 & 31
            r21 = r3
            if (r10 == r5) goto L125
            double r3 = (double) r10
            r23 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r3 = r3 + r23
            int r5 = r5 + 1
            r23 = r3
            double r3 = (double) r5
            double r3 = r23 / r3
            double r3 = r3 * r21
        L125:
            r21 = 4696837146684686336(0x412e848000000000, double:1000000.0)
            double r3 = r21 / r3
            long r3 = (long) r3
            goto L130
        L12e:
            r3 = 0
        L130:
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            android.util.Pair r2 = android.util.Pair.create(r2, r3)
            Z3.M r3 = r0.f4807b
            java.lang.Object r4 = r2.first
            z3.r r4 = (p509z3.r) r4
            r3.f(r4)
            java.lang.Object r2 = r2.second
            java.lang.Long r2 = (java.lang.Long) r2
            long r2 = r2.longValue()
            r0.l = r2
            r2 = r16
            r0.f4816k = r2
            r4 = 3
            goto L164
        L151:
            r2 = r16
            r3 = 179(0xb3, float:2.51E-43)
            if (r12 != r3) goto L159
            r10.f4823a = r2
        L159:
            byte[] r2 = G4.C1145m.a.f4822e
            r3 = 0
            r4 = 3
            r10.a(r2, r3, r4)
            goto L164
        L161:
            r4 = r5
            r17 = 4
        L164:
            if (r11 == 0) goto L19f
            if (r14 <= 0) goto L16d
            r11.a(r8, r6, r9)
            r3 = 0
            goto L16e
        L16d:
            int r3 = -r14
        L16e:
            boolean r2 = r11.b(r3)
            if (r2 == 0) goto L18c
            byte[] r2 = r11.f4990d
            int r3 = r11.f4991e
            int r2 = D3.g.m(r2, r3)
            int r3 = C3.d0.f1720a
            byte[] r3 = r11.f4990d
            C3.K r5 = r0.f4810e
            r5.L(r3, r2)
            long r2 = r0.f4819o
            G4.N r6 = r0.f4808c
            r6.a(r2, r5)
        L18c:
            r2 = 178(0xb2, float:2.5E-43)
            if (r12 != r2) goto L19f
            byte[] r2 = r1.f1638a
            r20 = 2
            int r3 = r9 + 2
            r2 = r2[r3]
            r3 = 1
            if (r2 != r3) goto L1a2
            r11.d(r12)
            goto L1a2
        L19f:
            r3 = 1
            r20 = 2
        L1a2:
            if (r12 == 0) goto L1b1
            r2 = 179(0xb3, float:2.51E-43)
            if (r12 != r2) goto L1a9
            goto L1b1
        L1a9:
            r2 = 184(0xb8, float:2.58E-43)
            if (r12 != r2) goto L1af
            r0.f4820p = r3
        L1af:
            r2 = r3
            goto L212
        L1b1:
            int r26 = r7 - r9
            boolean r2 = r0.f4821q
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r2 == 0) goto L1dd
            boolean r2 = r0.f4816k
            if (r2 == 0) goto L1dd
            long r2 = r0.f4819o
            int r9 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r9 == 0) goto L1dd
            boolean r9 = r0.f4820p
            long r10 = r0.f4814i
            long r14 = r0.f4818n
            long r10 = r10 - r14
            int r10 = (int) r10
            int r25 = r10 - r26
            Z3.M r10 = r0.f4807b
            r27 = 0
            r22 = r2
            r24 = r9
            r21 = r10
            r21.e(r22, r24, r25, r26, r27)
        L1dd:
            r2 = r26
            boolean r3 = r0.f4815j
            if (r3 == 0) goto L1eb
            boolean r3 = r0.f4821q
            if (r3 == 0) goto L1e8
            goto L1eb
        L1e8:
            r2 = 1
            r3 = 0
            goto L20d
        L1eb:
            long r9 = r0.f4814i
            long r2 = (long) r2
            long r9 = r9 - r2
            r0.f4818n = r9
            long r2 = r0.f4817m
            int r9 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r9 == 0) goto L1f8
            goto L203
        L1f8:
            long r2 = r0.f4819o
            int r9 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r9 == 0) goto L202
            long r9 = r0.l
            long r2 = r2 + r9
            goto L203
        L202:
            r2 = r5
        L203:
            r0.f4819o = r2
            r3 = 0
            r0.f4820p = r3
            r0.f4817m = r5
            r2 = 1
            r0.f4815j = r2
        L20d:
            if (r12 != 0) goto L210
            r3 = r2
        L210:
            r0.f4821q = r3
        L212:
            r5 = r4
            r6 = r13
            goto L23
    }

    @Override // G4.InterfaceC1144l
    public final void c(boolean r9) {
            r8 = this;
            Z3.M r0 = r8.f4807b
            r0.getClass()
            if (r9 == 0) goto L18
            boolean r4 = r8.f4820p
            long r0 = r8.f4814i
            long r2 = r8.f4818n
            long r0 = r0 - r2
            int r5 = (int) r0
            Z3.M r1 = r8.f4807b
            long r2 = r8.f4819o
            r6 = 0
            r7 = 0
            r1.e(r2, r4, r5, r6, r7)
        L18:
            return
    }

    @Override // G4.InterfaceC1144l
    public final void d(Z3.InterfaceC2808p r3, G4.K.c r4) {
            r2 = this;
            r4.a()
            r4.b()
            java.lang.String r0 = r4.f4711e
            r2.f4806a = r0
            r4.b()
            int r0 = r4.f4710d
            r1 = 2
            Z3.M r0 = r3.track(r0, r1)
            r2.f4807b = r0
            G4.N r2 = r2.f4808c
            if (r2 == 0) goto L1d
            r2.b(r3, r4)
        L1d:
            return
    }

    @Override // G4.InterfaceC1144l
    public final void packetStarted(long r1, int r3) {
            r0 = this;
            r0.f4817m = r1
            return
    }

    @Override // G4.InterfaceC1144l
    public final void seek() {
            r4 = this;
            boolean[] r0 = r4.f4812g
            D3.g.a(r0)
            G4.m$a r0 = r4.f4813h
            r1 = 0
            r0.f4823a = r1
            r0.f4824b = r1
            r0.f4825c = r1
            G4.v r0 = r4.f4811f
            if (r0 == 0) goto L15
            r0.c()
        L15:
            r2 = 0
            r4.f4814i = r2
            r4.f4815j = r1
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r4.f4817m = r0
            r4.f4819o = r0
            return
    }
}
