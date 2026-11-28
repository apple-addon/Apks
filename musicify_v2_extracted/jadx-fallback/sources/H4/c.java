package H4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements Z3.InterfaceC2806n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Z3.InterfaceC2808p f6088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Z3.M f6089b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6090c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f6091d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public H4.c.b f6092e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6093f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f6094g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements H4.c.b {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final int[] f6095m = null;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final int[] f6096n = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Z3.InterfaceC2808p f6097a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Z3.M f6098b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final H4.d f6099c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f6100d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final byte[] f6101e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final C3.K f6102f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f6103g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final p509z3.r f6104h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f6105i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public long f6106j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f6107k;
        public long l;

        static {
                r0 = 16
                int[] r0 = new int[r0]
                r0 = {x0014: FILL_ARRAY_DATA , data: [-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8} // fill-array
                H4.c.a.f6095m = r0
                r0 = 89
                int[] r0 = new int[r0]
                r0 = {x0038: FILL_ARRAY_DATA , data: [7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767} // fill-array
                H4.c.a.f6096n = r0
                return
        }

        public a(Z3.InterfaceC2808p r6, Z3.M r7, H4.d r8) throws p509z3.B {
                r5 = this;
                r5.<init>()
                r5.f6097a = r6
                r5.f6098b = r7
                r5.f6099c = r8
                int r6 = r8.f6117b
                int r7 = r6 / 10
                r0 = 1
                int r7 = java.lang.Math.max(r0, r7)
                r5.f6103g = r7
                C3.K r1 = new C3.K
                byte[] r2 = r8.f6120e
                r1.<init>(r2)
                r1.t()
                int r1 = r1.t()
                r5.f6100d = r1
                int r2 = r8.f6116a
                int r3 = r2 * 4
                int r4 = r8.f6118c
                int r3 = r4 - r3
                int r3 = r3 * 8
                int r8 = r8.f6119d
                int r8 = r8 * r2
                int r3 = r3 / r8
                int r3 = r3 + r0
                if (r1 != r3) goto L72
                int r8 = C3.d0.g(r7, r1)
                int r0 = r8 * r4
                byte[] r0 = new byte[r0]
                r5.f6101e = r0
                C3.K r0 = new C3.K
                int r3 = r1 * 2
                int r3 = r3 * r2
                int r3 = r3 * r8
                r0.<init>(r3)
                r5.f6102f = r0
                int r4 = r4 * r6
                int r4 = r4 * 8
                int r4 = r4 / r1
                z3.r$a r8 = new z3.r$a
                r8.<init>()
                java.lang.String r0 = "audio/raw"
                java.lang.String r0 = p509z3.A.n(r0)
                r8.f86959n = r0
                r8.f86954h = r4
                r8.f86955i = r4
                r0 = 2
                int r7 = r7 * r0
                int r7 = r7 * r2
                r8.f86960o = r7
                r8.f86931F = r2
                r8.f86932G = r6
                r8.f86933H = r0
                z3.r r6 = new z3.r
                r6.<init>(r8)
                r5.f6104h = r6
                return
            L72:
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                java.lang.String r6 = "Expected frames per block: "
                r5.<init>(r6)
                r5.append(r3)
                java.lang.String r6 = "; got: "
                r5.append(r6)
                r5.append(r1)
                java.lang.String r5 = r5.toString()
                r6 = 0
                z3.B r5 = p509z3.B.a(r6, r5)
                throw r5
        }

        @Override // H4.c.b
        public final boolean a(Z3.C2802j r25, long r26) throws java.io.IOException {
                r24 = this;
                r0 = r24
                r1 = r26
                int r3 = r0.f6107k
                H4.d r4 = r0.f6099c
                int r5 = r4.f6116a
                r6 = 2
                int r5 = r5 * r6
                int r3 = r3 / r5
                int r5 = r0.f6103g
                int r3 = r5 - r3
                int r7 = r0.f6100d
                int r3 = C3.d0.g(r3, r7)
                int r8 = r4.f6118c
                int r3 = r3 * r8
                r9 = 0
                int r9 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
                if (r9 != 0) goto L22
            L20:
                r9 = 1
                goto L23
            L22:
                r9 = 0
            L23:
                byte[] r12 = r0.f6101e
                if (r9 != 0) goto L45
                int r13 = r0.f6105i
                if (r13 >= r3) goto L45
                int r13 = r3 - r13
                long r13 = (long) r13
                long r13 = java.lang.Math.min(r13, r1)
                int r13 = (int) r13
                int r14 = r0.f6105i
                r15 = r25
                int r12 = r15.read(r12, r14, r13)
                r13 = -1
                if (r12 != r13) goto L3f
                goto L20
            L3f:
                int r13 = r0.f6105i
                int r13 = r13 + r12
                r0.f6105i = r13
                goto L23
            L45:
                int r1 = r0.f6105i
                int r1 = r1 / r8
                if (r1 <= 0) goto L151
                r2 = 0
            L4b:
                C3.K r3 = r0.f6102f
                if (r2 >= r1) goto L11e
                r13 = 0
            L50:
                int r14 = r4.f6116a
                if (r13 >= r14) goto L110
                byte[] r15 = r3.f1638a
                int r16 = r2 * r8
                int r17 = r13 * 4
                int r17 = r17 + r16
                int r16 = r14 * 4
                int r16 = r16 + r17
                int r18 = r8 / r14
                int r18 = r18 + (-4)
                int r19 = r17 + 1
                r11 = r12[r19]
                r11 = r11 & 255(0xff, float:3.57E-43)
                int r11 = r11 << 8
                r19 = r6
                r6 = r12[r17]
                r6 = r6 & 255(0xff, float:3.57E-43)
                r6 = r6 | r11
                short r6 = (short) r6
                int r17 = r17 + 2
                r11 = r12[r17]
                r11 = r11 & 255(0xff, float:3.57E-43)
                r10 = 88
                int r11 = java.lang.Math.min(r11, r10)
                int[] r20 = H4.c.a.f6096n
                r21 = r20[r11]
                int r22 = r2 * r7
                int r22 = r22 * r14
                int r22 = r22 + r13
                int r22 = r22 * 2
                r10 = r6 & 255(0xff, float:3.57E-43)
                byte r10 = (byte) r10
                r15[r22] = r10
                int r10 = r22 + 1
                r26 = r1
                int r1 = r6 >> 8
                byte r1 = (byte) r1
                r15[r10] = r1
                r1 = r21
                r10 = 0
                r21 = r2
            L9f:
                int r2 = r18 * 2
                if (r10 >= r2) goto L102
                int r2 = r10 / 8
                int r23 = r10 / 2
                int r23 = r23 % 4
                int r2 = r2 * r14
                int r2 = r2 * 4
                int r2 = r2 + r16
                int r2 = r2 + r23
                r2 = r12[r2]
                r27 = r6
                r6 = r2 & 255(0xff, float:3.57E-43)
                int r23 = r10 % 2
                if (r23 != 0) goto Lbd
                r2 = r2 & 15
                goto Lbf
            Lbd:
                int r2 = r6 >> 4
            Lbf:
                r6 = r2 & 7
                r23 = r2
                r17 = r7
                r2 = r19
                r7 = 1
                int r1 = H4.b.a(r6, r2, r7, r1)
                int r1 = r1 >> 3
                r2 = r23 & 8
                if (r2 == 0) goto Ld3
                int r1 = -r1
            Ld3:
                int r6 = r27 + r1
                r1 = -32768(0xffffffffffff8000, float:NaN)
                r2 = 32767(0x7fff, float:4.5916E-41)
                int r6 = C3.d0.j(r6, r1, r2)
                int r1 = r14 * 2
                int r22 = r1 + r22
                r1 = r6 & 255(0xff, float:3.57E-43)
                byte r1 = (byte) r1
                r15[r22] = r1
                int r1 = r22 + 1
                int r2 = r6 >> 8
                byte r2 = (byte) r2
                r15[r1] = r2
                int[] r1 = H4.c.a.f6095m
                r1 = r1[r23]
                int r11 = r11 + r1
                r1 = 0
                r2 = 88
                int r11 = C3.d0.j(r11, r1, r2)
                r1 = r20[r11]
                int r10 = r10 + 1
                r7 = r17
                r19 = 2
                goto L9f
            L102:
                r17 = r7
                r7 = 1
                int r13 = r13 + 1
                r1 = r26
                r7 = r17
                r2 = r21
                r6 = 2
                goto L50
            L110:
                r26 = r1
                r21 = r2
                r17 = r7
                r7 = 1
                int r2 = r21 + 1
                r7 = r17
                r6 = 2
                goto L4b
            L11e:
                r26 = r1
                r17 = r7
                int r7 = r17 * r26
                r19 = 2
                int r7 = r7 * 2
                int r1 = r4.f6116a
                int r7 = r7 * r1
                r1 = 0
                r3.N(r1)
                r3.M(r7)
                int r1 = r0.f6105i
                int r2 = r26 * r8
                int r1 = r1 - r2
                r0.f6105i = r1
                int r1 = r3.f1640c
                Z3.M r2 = r0.f6098b
                r2.b(r1, r3)
                int r2 = r0.f6107k
                int r2 = r2 + r1
                r0.f6107k = r2
                int r1 = r4.f6116a
                r19 = 2
                int r1 = r1 * 2
                int r2 = r2 / r1
                if (r2 < r5) goto L151
                r0.b(r5)
            L151:
                if (r9 == 0) goto L161
                int r1 = r0.f6107k
                int r2 = r4.f6116a
                r19 = 2
                int r2 = r2 * 2
                int r1 = r1 / r2
                if (r1 <= 0) goto L161
                r0.b(r1)
            L161:
                return r9
        }

        public final void b(int r20) {
                r19 = this;
                r0 = r19
                r1 = r20
                long r2 = r0.f6106j
                long r4 = r0.l
                H4.d r11 = r0.f6099c
                int r6 = r11.f6117b
                long r8 = (long) r6
                int r6 = C3.d0.f1720a
                java.math.RoundingMode r10 = java.math.RoundingMode.DOWN
                r6 = 1000000(0xf4240, double:4.940656E-318)
                long r4 = C3.d0.V(r4, r6, r8, r10)
                long r13 = r2 + r4
                int r2 = r1 * 2
                int r3 = r11.f6116a
                int r16 = r2 * r3
                int r2 = r0.f6107k
                int r17 = r2 - r16
                r18 = 0
                Z3.M r12 = r0.f6098b
                r15 = 1
                r12.e(r13, r15, r16, r17, r18)
                long r2 = r0.l
                long r4 = (long) r1
                long r2 = r2 + r4
                r0.l = r2
                int r1 = r0.f6107k
                int r1 = r1 - r16
                r0.f6107k = r1
                return
        }

        @Override // H4.c.b
        public final void init(int r8, long r9) {
                r7 = this;
                H4.f r0 = new H4.f
                long r3 = (long) r8
                H4.d r1 = r7.f6099c
                int r2 = r7.f6100d
                r5 = r9
                r0.<init>(r1, r2, r3, r5)
                Z3.p r8 = r7.f6097a
                r8.b(r0)
                Z3.M r8 = r7.f6098b
                z3.r r7 = r7.f6104h
                r8.f(r7)
                long r9 = r0.f6129e
                r8.g(r9)
                return
        }

        @Override // H4.c.b
        public final void reset(long r2) {
                r1 = this;
                r0 = 0
                r1.f6105i = r0
                r1.f6106j = r2
                r1.f6107k = r0
                r2 = 0
                r1.l = r2
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        boolean a(Z3.C2802j r1, long r2) throws java.io.IOException;

        void init(int r1, long r2) throws p509z3.B;

        void reset(long r1);
    }

    /* JADX INFO: renamed from: H4.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0063c implements H4.c.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Z3.InterfaceC2808p f6108a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Z3.M f6109b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final H4.d f6110c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final p509z3.r f6111d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f6112e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f6113f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f6114g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public long f6115h;

        public C0063c(Z3.InterfaceC2808p r4, Z3.M r5, H4.d r6, java.lang.String r7, int r8) throws p509z3.B {
                r3 = this;
                r3.<init>()
                r3.f6108a = r4
                r3.f6109b = r5
                r3.f6110c = r6
                int r4 = r6.f6119d
                int r5 = r6.f6116a
                int r4 = r4 * r5
                int r4 = r4 / 8
                int r0 = r6.f6118c
                if (r0 != r4) goto L49
                int r6 = r6.f6117b
                int r0 = r6 * r4
                int r1 = r0 * 8
                int r0 = r0 / 10
                int r4 = java.lang.Math.max(r4, r0)
                r3.f6112e = r4
                z3.r$a r0 = new z3.r$a
                r0.<init>()
                java.lang.String r2 = "audio/wav"
                java.lang.String r2 = p509z3.A.n(r2)
                r0.f86958m = r2
                java.lang.String r7 = p509z3.A.n(r7)
                r0.f86959n = r7
                r0.f86954h = r1
                r0.f86955i = r1
                r0.f86960o = r4
                r0.f86931F = r5
                r0.f86932G = r6
                r0.f86933H = r8
                z3.r r4 = new z3.r
                r4.<init>(r0)
                r3.f6111d = r4
                return
            L49:
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                java.lang.String r5 = "Expected block size: "
                r3.<init>(r5)
                r3.append(r4)
                java.lang.String r4 = "; got: "
                r3.append(r4)
                r3.append(r0)
                java.lang.String r3 = r3.toString()
                r4 = 0
                z3.B r3 = p509z3.B.a(r4, r3)
                throw r3
        }

        @Override // H4.c.b
        public final boolean a(Z3.C2802j r19, long r20) throws java.io.IOException {
                r18 = this;
                r0 = r18
                r1 = r20
            L4:
                r3 = 0
                int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                r6 = 1
                if (r5 <= 0) goto L2d
                int r7 = r0.f6114g
                int r8 = r0.f6112e
                if (r7 >= r8) goto L2d
                int r8 = r8 - r7
                long r7 = (long) r8
                long r7 = java.lang.Math.min(r7, r1)
                int r5 = (int) r7
                Z3.M r7 = r0.f6109b
                r8 = r19
                int r5 = r7.a(r8, r5, r6)
                r6 = -1
                if (r5 != r6) goto L25
                r1 = r3
                goto L4
            L25:
                int r3 = r0.f6114g
                int r3 = r3 + r5
                r0.f6114g = r3
                long r3 = (long) r5
                long r1 = r1 - r3
                goto L4
            L2d:
                H4.d r1 = r0.f6110c
                int r2 = r0.f6114g
                int r3 = r1.f6118c
                int r2 = r2 / r3
                if (r2 <= 0) goto L62
                long r7 = r0.f6113f
                long r9 = r0.f6115h
                int r1 = r1.f6117b
                long r13 = (long) r1
                int r1 = C3.d0.f1720a
                java.math.RoundingMode r15 = java.math.RoundingMode.DOWN
                r11 = 1000000(0xf4240, double:4.940656E-318)
                long r9 = C3.d0.V(r9, r11, r13, r15)
                long r12 = r7 + r9
                int r15 = r2 * r3
                int r1 = r0.f6114g
                int r16 = r1 - r15
                r17 = 0
                Z3.M r11 = r0.f6109b
                r14 = 1
                r11.e(r12, r14, r15, r16, r17)
                r1 = r16
                long r3 = r0.f6115h
                long r7 = (long) r2
                long r3 = r3 + r7
                r0.f6115h = r3
                r0.f6114g = r1
            L62:
                if (r5 > 0) goto L65
                return r6
            L65:
                r0 = 0
                return r0
        }

        @Override // H4.c.b
        public final void init(int r8, long r9) {
                r7 = this;
                H4.f r0 = new H4.f
                long r3 = (long) r8
                H4.d r1 = r7.f6110c
                r2 = 1
                r5 = r9
                r0.<init>(r1, r2, r3, r5)
                Z3.p r8 = r7.f6108a
                r8.b(r0)
                Z3.M r8 = r7.f6109b
                z3.r r7 = r7.f6111d
                r8.f(r7)
                long r9 = r0.f6129e
                r8.g(r9)
                return
        }

        @Override // H4.c.b
        public final void reset(long r1) {
                r0 = this;
                r0.f6113f = r1
                r1 = 0
                r0.f6114g = r1
                r1 = 0
                r0.f6115h = r1
                return
        }
    }

    static {
            return
    }

    public c() {
            r3 = this;
            r3.<init>()
            r0 = 0
            r3.f6090c = r0
            r0 = -1
            r3.f6091d = r0
            r2 = -1
            r3.f6093f = r2
            r3.f6094g = r0
            return
    }

    @Override // Z3.InterfaceC2806n
    public final void a(Z3.InterfaceC2808p r3) {
            r2 = this;
            r2.f6088a = r3
            r0 = 0
            r1 = 1
            Z3.M r0 = r3.track(r0, r1)
            r2.f6089b = r0
            r3.endTracks()
            return
    }

    @Override // Z3.InterfaceC2806n
    public final boolean b(Z3.InterfaceC2807o r1) throws java.io.IOException {
            r0 = this;
            Z3.j r1 = (Z3.C2802j) r1
            boolean r0 = H4.e.a(r1)
            return r0
    }

    @Override // Z3.InterfaceC2806n
    public final int c(Z3.InterfaceC2807o r25, Z3.E r26) throws java.io.IOException {
            r24 = this;
            r0 = r24
            Z3.M r1 = r0.f6089b
            r1.getClass()
            int r1 = C3.d0.f1720a
            int r1 = r0.f6090c
            r2 = 0
            r3 = -1
            r4 = 4
            r5 = 1
            if (r1 == 0) goto L2a1
            r6 = 8
            r7 = 2
            r8 = -1
            if (r1 == r5) goto L26b
            r10 = 3
            if (r1 == r7) goto Ld1
            if (r1 == r10) goto L4a
            if (r1 != r4) goto L44
            long r6 = r0.f6094g
            int r1 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r1 == 0) goto L26
            goto L27
        L26:
            r5 = r2
        L27:
            F3.m.y(r5)
            long r4 = r0.f6094g
            r1 = r25
            Z3.j r1 = (Z3.C2802j) r1
            long r6 = r1.f28092d
            long r4 = r4 - r6
            H4.c$b r0 = r0.f6092e
            r0.getClass()
            r1 = r25
            Z3.j r1 = (Z3.C2802j) r1
            boolean r0 = r0.a(r1, r4)
            if (r0 == 0) goto L43
            return r3
        L43:
            return r2
        L44:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        L4a:
            r1 = r25
            Z3.j r1 = (Z3.C2802j) r1
            r1.f28094f = r2
            C3.K r1 = new C3.K
            r1.<init>(r6)
            r3 = r25
            Z3.j r3 = (Z3.C2802j) r3
            r5 = 1684108385(0x64617461, float:1.6635614E22)
            H4.e$a r1 = H4.e.b(r5, r3, r1)
            r3.h(r6, r2)
            long r5 = r3.f28092d
            java.lang.Long r5 = java.lang.Long.valueOf(r5)
            long r6 = r1.f6124b
            java.lang.Long r1 = java.lang.Long.valueOf(r6)
            android.util.Pair r1 = android.util.Pair.create(r5, r1)
            java.lang.Object r5 = r1.first
            java.lang.Long r5 = (java.lang.Long) r5
            int r5 = r5.intValue()
            r0.f6093f = r5
            java.lang.Object r1 = r1.second
            java.lang.Long r1 = (java.lang.Long) r1
            long r5 = r1.longValue()
            long r10 = r0.f6091d
            int r1 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r1 == 0) goto L95
            r12 = 4294967295(0xffffffff, double:2.1219957905E-314)
            int r1 = (r5 > r12 ? 1 : (r5 == r12 ? 0 : -1))
            if (r1 != 0) goto L95
            r5 = r10
        L95:
            int r1 = r0.f6093f
            long r10 = (long) r1
            long r10 = r10 + r5
            r0.f6094g = r10
            long r5 = r3.f28091c
            int r1 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r1 == 0) goto Lc2
            int r1 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r1 <= 0) goto Lc2
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Data exceeds input length: "
            r1.<init>(r3)
            long r7 = r0.f6094g
            r1.append(r7)
            java.lang.String r3 = ", "
            r1.append(r3)
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            C3.C1005x.g(r1)
            r0.f6094g = r5
        Lc2:
            H4.c$b r1 = r0.f6092e
            r1.getClass()
            int r3 = r0.f6093f
            long r5 = r0.f6094g
            r1.init(r3, r5)
            r0.f6090c = r4
            return r2
        Ld1:
            C3.K r1 = new C3.K
            r3 = 16
            r1.<init>(r3)
            r6 = r25
            Z3.j r6 = (Z3.C2802j) r6
            r7 = 1718449184(0x666d7420, float:2.8033575E23)
            H4.e$a r7 = H4.e.b(r7, r6, r1)
            long r7 = r7.f6124b
            r11 = 16
            int r9 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r9 < 0) goto Led
            r9 = r5
            goto Lee
        Led:
            r9 = r2
        Lee:
            F3.m.y(r9)
            byte[] r9 = r1.f1638a
            r6.peekFully(r9, r2, r3, r2)
            r1.N(r2)
            int r6 = r1.t()
            int r13 = r1.t()
            int r14 = r1.s()
            r1.s()
            int r15 = r1.t()
            int r1 = r1.t()
            int r7 = (int) r7
            int r7 = r7 - r3
            r3 = 65534(0xfffe, float:9.1833E-41)
            if (r7 <= 0) goto L1c3
            byte[] r8 = new byte[r7]
            r9 = r25
            Z3.j r9 = (Z3.C2802j) r9
            r9.peekFully(r8, r2, r7, r2)
            if (r6 != r3) goto L1c1
            r9 = 24
            if (r7 != r9) goto L1c1
            C3.K r6 = new C3.K
            r6.<init>(r8)
            r6.t()
            int r7 = r6.t()
            if (r7 == 0) goto L157
            if (r7 != r1) goto L137
            goto L157
        L137:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "validBits ( "
            r0.<init>(r2)
            r0.append(r7)
            java.lang.String r2 = ")  != bitsPerSample( "
            r0.append(r2)
            r0.append(r1)
            java.lang.String r1 = ") are not supported"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            z3.B r0 = p509z3.B.c(r0)
            throw r0
        L157:
            int r7 = r6.s()
            int r9 = r7 >> 18
            if (r9 != 0) goto L1ae
            if (r7 == 0) goto L187
            int r9 = java.lang.Integer.bitCount(r7)
            if (r9 != r13) goto L168
            goto L187
        L168:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "invalid number of channels ("
            r0.<init>(r1)
            int r1 = java.lang.Integer.bitCount(r7)
            r0.append(r1)
            java.lang.String r1 = ") in channel mask "
            r0.append(r1)
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            z3.B r0 = p509z3.B.c(r0)
            throw r0
        L187:
            int r7 = r6.t()
            r9 = 14
            byte[] r11 = new byte[r9]
            r6.k(r11, r2, r9)
            byte[] r6 = H4.e.f6121a
            boolean r6 = java.util.Arrays.equals(r11, r6)
            if (r6 != 0) goto L1aa
            byte[] r6 = H4.e.f6122b
            boolean r6 = java.util.Arrays.equals(r11, r6)
            if (r6 == 0) goto L1a3
            goto L1aa
        L1a3:
            java.lang.String r0 = "invalid wav format extension guid"
            z3.B r0 = p509z3.B.c(r0)
            throw r0
        L1aa:
            r12 = r7
        L1ab:
            r17 = r8
            goto L1c6
        L1ae:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "invalid channel mask "
            r0.<init>(r1)
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            z3.B r0 = p509z3.B.c(r0)
            throw r0
        L1c1:
            r12 = r6
            goto L1ab
        L1c3:
            byte[] r8 = C3.d0.f1725f
            goto L1c1
        L1c6:
            r6 = r25
            Z3.j r6 = (Z3.C2802j) r6
            long r7 = r6.getPeekPosition()
            long r3 = r6.f28092d
            long r7 = r7 - r3
            int r3 = (int) r7
            r6.h(r3, r2)
            H4.d r21 = new H4.d
            r16 = r1
            r11 = r21
            r11.<init>(r12, r13, r14, r15, r16, r17)
            r3 = 17
            if (r12 != r3) goto L1ef
            H4.c$a r1 = new H4.c$a
            Z3.p r3 = r0.f6088a
            Z3.M r4 = r0.f6089b
            r1.<init>(r3, r4, r11)
            r0.f6092e = r1
            goto L255
        L1ef:
            r3 = 6
            if (r12 != r3) goto L20a
            H4.c$c r18 = new H4.c$c
            Z3.p r1 = r0.f6088a
            Z3.M r3 = r0.f6089b
            java.lang.String r22 = "audio/g711-alaw"
            r23 = -1
            r19 = r1
            r20 = r3
            r21 = r11
            r18.<init>(r19, r20, r21, r22, r23)
            r1 = r18
            r0.f6092e = r1
            goto L255
        L20a:
            r21 = r11
            r3 = 7
            if (r12 != r3) goto L225
            H4.c$c r18 = new H4.c$c
            Z3.p r1 = r0.f6088a
            Z3.M r3 = r0.f6089b
            java.lang.String r22 = "audio/g711-mlaw"
            r23 = -1
            r19 = r1
            r20 = r3
            r18.<init>(r19, r20, r21, r22, r23)
            r1 = r18
            r0.f6092e = r1
            goto L255
        L225:
            if (r12 == r5) goto L238
            if (r12 == r10) goto L231
            r9 = 65534(0xfffe, float:9.1833E-41)
            if (r12 == r9) goto L238
        L22e:
            r23 = r2
            goto L240
        L231:
            r3 = 32
            if (r1 != r3) goto L22e
            r23 = 4
            goto L240
        L238:
            java.nio.ByteOrder r3 = java.nio.ByteOrder.LITTLE_ENDIAN
            int r4 = C3.d0.A(r1, r3)
            r23 = r4
        L240:
            if (r23 == 0) goto L258
            H4.c$c r18 = new H4.c$c
            Z3.p r1 = r0.f6088a
            Z3.M r3 = r0.f6089b
            java.lang.String r22 = "audio/raw"
            r19 = r1
            r20 = r3
            r18.<init>(r19, r20, r21, r22, r23)
            r1 = r18
            r0.f6092e = r1
        L255:
            r0.f6090c = r10
            return r2
        L258:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unsupported WAV format type: "
            r0.<init>(r1)
            r0.append(r12)
            java.lang.String r0 = r0.toString()
            z3.B r0 = p509z3.B.c(r0)
            throw r0
        L26b:
            C3.K r1 = new C3.K
            r1.<init>(r6)
            r3 = r25
            Z3.j r3 = (Z3.C2802j) r3
            H4.e$a r4 = H4.e.a.a(r3, r1)
            int r5 = r4.f6123a
            r10 = 1685272116(0x64733634, float:1.7945858E22)
            if (r5 == r10) goto L282
            r3.f28094f = r2
            goto L29c
        L282:
            r3.c(r6, r2)
            r1.N(r2)
            byte[] r3 = r1.f1638a
            r5 = r25
            Z3.j r5 = (Z3.C2802j) r5
            r5.peekFully(r3, r2, r6, r2)
            long r8 = r1.p()
            long r3 = r4.f6124b
            int r1 = (int) r3
            int r1 = r1 + r6
            r5.h(r1, r2)
        L29c:
            r0.f6091d = r8
            r0.f6090c = r7
            return r2
        L2a1:
            r1 = r25
            Z3.j r1 = (Z3.C2802j) r1
            long r6 = r1.f28092d
            r8 = 0
            int r1 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r1 != 0) goto L2af
            r1 = r5
            goto L2b0
        L2af:
            r1 = r2
        L2b0:
            F3.m.y(r1)
            int r1 = r0.f6093f
            if (r1 == r3) goto L2c2
            r3 = r25
            Z3.j r3 = (Z3.C2802j) r3
            r3.h(r1, r2)
            r1 = 4
            r0.f6090c = r1
            return r2
        L2c2:
            r1 = r25
            Z3.j r1 = (Z3.C2802j) r1
            boolean r3 = H4.e.a(r1)
            if (r3 == 0) goto L2da
            long r3 = r1.getPeekPosition()
            long r6 = r1.f28092d
            long r3 = r3 - r6
            int r3 = (int) r3
            r1.h(r3, r2)
            r0.f6090c = r5
            return r2
        L2da:
            java.lang.String r0 = "Unsupported or unrecognized wav file type."
            r1 = 0
            z3.B r0 = p509z3.B.a(r1, r0)
            throw r0
    }

    @Override // Z3.InterfaceC2806n
    public final void release() {
            r0 = this;
            return
    }

    @Override // Z3.InterfaceC2806n
    public final void seek(long r3, long r5) {
            r2 = this;
            r0 = 0
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 != 0) goto L8
            r3 = 0
            goto L9
        L8:
            r3 = 4
        L9:
            r2.f6090c = r3
            H4.c$b r2 = r2.f6092e
            if (r2 == 0) goto L12
            r2.reset(r5)
        L12:
            return
    }
}
