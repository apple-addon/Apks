package G4;

/* JADX INFO: renamed from: G4.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1146n implements G4.InterfaceC1144l {
    public static final float[] l = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G4.N f4827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3.K f4828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean[] f4829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final G4.C1146n.a f4830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final G4.v f4831e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public G4.C1146n.b f4832f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f4833g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public java.lang.String f4834h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Z3.M f4835i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4836j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f4837k;

    /* JADX INFO: renamed from: G4.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final byte[] f4838f = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f4839a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4840b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f4841c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f4842d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte[] f4843e;

        static {
                r0 = 3
                byte[] r0 = new byte[r0]
                r0 = {x000a: FILL_ARRAY_DATA , data: [0, 0, 1} // fill-array
                G4.C1146n.a.f4838f = r0
                return
        }

        public final void a(byte[] r4, int r5, int r6) {
                r3 = this;
                boolean r0 = r3.f4839a
                if (r0 != 0) goto L5
                return
            L5:
                int r6 = r6 - r5
                byte[] r0 = r3.f4843e
                int r1 = r0.length
                int r2 = r3.f4841c
                int r2 = r2 + r6
                if (r1 >= r2) goto L16
                int r2 = r2 * 2
                byte[] r0 = java.util.Arrays.copyOf(r0, r2)
                r3.f4843e = r0
            L16:
                byte[] r0 = r3.f4843e
                int r1 = r3.f4841c
                java.lang.System.arraycopy(r4, r5, r0, r1, r6)
                int r4 = r3.f4841c
                int r4 = r4 + r6
                r3.f4841c = r4
                return
        }
    }

    /* JADX INFO: renamed from: G4.n$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Z3.M f4844a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f4845b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f4846c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f4847d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f4848e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f4849f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f4850g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public long f4851h;

        public b(Z3.M r1) {
                r0 = this;
                r0.<init>()
                r0.f4844a = r1
                return
        }

        public final void a(byte[] r3, int r4, int r5) {
                r2 = this;
                boolean r0 = r2.f4846c
                if (r0 == 0) goto L20
                int r0 = r4 + 1
                int r1 = r2.f4849f
                int r0 = r0 - r1
                if (r0 >= r5) goto L1c
                r3 = r3[r0]
                r3 = r3 & 192(0xc0, float:2.69E-43)
                int r3 = r3 >> 6
                r4 = 0
                if (r3 != 0) goto L16
                r3 = 1
                goto L17
            L16:
                r3 = r4
            L17:
                r2.f4847d = r3
                r2.f4846c = r4
                return
            L1c:
                int r5 = r5 - r4
                int r5 = r5 + r1
                r2.f4849f = r5
            L20:
                return
        }

        public final void b(int r10, long r11, boolean r13) {
                r9 = this;
                long r0 = r9.f4851h
                r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 == 0) goto Ld
                r0 = 1
                goto Le
            Ld:
                r0 = 0
            Le:
                F3.m.y(r0)
                int r0 = r9.f4848e
                r1 = 182(0xb6, float:2.55E-43)
                if (r0 != r1) goto L2d
                if (r13 == 0) goto L2d
                boolean r13 = r9.f4845b
                if (r13 == 0) goto L2d
                long r0 = r9.f4850g
                long r0 = r11 - r0
                int r6 = (int) r0
                boolean r5 = r9.f4847d
                long r3 = r9.f4851h
                r8 = 0
                Z3.M r2 = r9.f4844a
                r7 = r10
                r2.e(r3, r5, r6, r7, r8)
            L2d:
                int r10 = r9.f4848e
                r13 = 179(0xb3, float:2.51E-43)
                if (r10 == r13) goto L35
                r9.f4850g = r11
            L35:
                return
        }
    }

    static {
            r0 = 7
            float[] r0 = new float[r0]
            r0 = {x000a: FILL_ARRAY_DATA , data: [1065353216, 1065353216, 1066115817, 1063828015, 1069166220, 1067132618, 1065353216} // fill-array
            G4.C1146n.l = r0
            return
    }

    public C1146n(G4.N r3) {
            r2 = this;
            r2.<init>()
            r2.f4827a = r3
            r3 = 4
            boolean[] r3 = new boolean[r3]
            r2.f4829c = r3
            G4.n$a r3 = new G4.n$a
            r3.<init>()
            r0 = 128(0x80, float:1.8E-43)
            byte[] r0 = new byte[r0]
            r3.f4843e = r0
            r2.f4830d = r3
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2.f4837k = r0
            G4.v r3 = new G4.v
            r0 = 178(0xb2, float:2.5E-43)
            r3.<init>(r0)
            r2.f4831e = r3
            C3.K r3 = new C3.K
            r3.<init>()
            r2.f4828b = r3
            return
    }

    @Override // G4.InterfaceC1144l
    public final void b(C3.K r22) {
            r21 = this;
            r0 = r21
            r1 = r22
            r3 = 3
            r4 = 1
            G4.n$b r5 = r0.f4832f
            r5.getClass()
            Z3.M r5 = r0.f4835i
            r5.getClass()
            int r5 = r1.f1639b
            int r6 = r1.f1640c
            byte[] r7 = r1.f1638a
            long r8 = r0.f4833g
            int r10 = r1.a()
            long r10 = (long) r10
            long r8 = r8 + r10
            r0.f4833g = r8
            Z3.M r8 = r0.f4835i
            int r9 = r1.a()
            r8.b(r9, r1)
        L29:
            boolean[] r8 = r0.f4829c
            int r8 = D3.g.b(r7, r5, r6, r8)
            G4.n$a r9 = r0.f4830d
            G4.v r10 = r0.f4831e
            if (r8 != r6) goto L47
            boolean r1 = r0.f4836j
            if (r1 != 0) goto L3c
            r9.a(r7, r5, r6)
        L3c:
            G4.n$b r0 = r0.f4832f
            r0.a(r7, r5, r6)
            if (r10 == 0) goto L46
            r10.a(r7, r5, r6)
        L46:
            return
        L47:
            byte[] r11 = r1.f1638a
            int r12 = r8 + 3
            r11 = r11[r12]
            r13 = r11 & 255(0xff, float:3.57E-43)
            int r14 = r8 - r5
            boolean r15 = r0.f4836j
            if (r15 != 0) goto L1f9
            if (r14 <= 0) goto L5a
            r9.a(r7, r5, r8)
        L5a:
            if (r14 >= 0) goto L5e
            int r15 = -r14
            goto L5f
        L5e:
            r15 = 0
        L5f:
            int r3 = r9.f4840b
            if (r3 == 0) goto L1e6
            java.lang.String r17 = "Unexpected start code value"
            if (r3 == r4) goto L1d1
            r4 = 2
            if (r3 == r4) goto L1bc
            r4 = 4
            r2 = 3
            if (r3 == r2) goto L1a0
            if (r3 != r4) goto L19a
            r2 = 179(0xb3, float:2.51E-43)
            if (r13 == r2) goto L7d
            r2 = 181(0xb5, float:2.54E-43)
            if (r13 != r2) goto L79
            goto L7d
        L79:
            r20 = r6
            goto L1f1
        L7d:
            int r2 = r9.f4841c
            int r2 = r2 - r15
            r9.f4841c = r2
            r2 = 0
            r9.f4839a = r2
            Z3.M r2 = r0.f4835i
            int r3 = r9.f4842d
            java.lang.String r11 = r0.f4834h
            r11.getClass()
            byte[] r15 = r9.f4843e
            int r9 = r9.f4841c
            byte[] r9 = java.util.Arrays.copyOf(r15, r9)
            C3.I r15 = new C3.I
            int r4 = r9.length
            r15.<init>(r9, r4)
            r15.p(r3)
            r3 = 4
            r15.p(r3)
            r15.n()
            r4 = 8
            r15.o(r4)
            boolean r17 = r15.f()
            if (r17 == 0) goto Lb8
            r15.o(r3)
            r4 = 3
            r15.o(r4)
        Lb8:
            int r3 = r15.g(r3)
            java.lang.String r19 = "Invalid aspect ratio"
            r4 = 15
            if (r3 != r4) goto Ld7
            r4 = 8
            int r3 = r15.g(r4)
            int r4 = r15.g(r4)
            if (r4 != 0) goto Ld2
            C3.C1005x.g(r19)
            goto Le2
        Ld2:
            float r3 = (float) r3
            float r4 = (float) r4
            float r4 = r3 / r4
            goto Le4
        Ld7:
            r4 = 7
            if (r3 >= r4) goto Ldf
            float[] r4 = G4.C1146n.l
            r4 = r4[r3]
            goto Le4
        Ldf:
            C3.C1005x.g(r19)
        Le2:
            r4 = 1065353216(0x3f800000, float:1.0)
        Le4:
            boolean r3 = r15.f()
            if (r3 == 0) goto L120
            r3 = 2
            r15.o(r3)
            r3 = 1
            r15.o(r3)
            boolean r3 = r15.f()
            if (r3 == 0) goto L120
            r3 = 15
            r15.o(r3)
            r15.n()
            r15.o(r3)
            r15.n()
            r15.o(r3)
            r15.n()
            r3 = 3
            r15.o(r3)
            r3 = 11
            r15.o(r3)
            r15.n()
            r3 = 15
            r15.o(r3)
            r15.n()
        L120:
            r3 = 2
            int r17 = r15.g(r3)
            if (r17 == 0) goto L12c
            java.lang.String r3 = "Unhandled video object layer shape"
            C3.C1005x.g(r3)
        L12c:
            r15.n()
            r3 = 16
            int r3 = r15.g(r3)
            r15.n()
            boolean r17 = r15.f()
            if (r17 == 0) goto L157
            if (r3 != 0) goto L146
            java.lang.String r3 = "Invalid vop_increment_time_resolution"
            C3.C1005x.g(r3)
            goto L157
        L146:
            int r3 = r3 + (-1)
            r17 = r3
            r3 = 0
        L14b:
            if (r17 <= 0) goto L154
            r18 = 1
            int r3 = r3 + 1
            int r17 = r17 >> 1
            goto L14b
        L154:
            r15.o(r3)
        L157:
            r15.n()
            r3 = 13
            r20 = r6
            int r6 = r15.g(r3)
            r15.n()
            int r3 = r15.g(r3)
            r15.n()
            r15.n()
            z3.r$a r15 = new z3.r$a
            r15.<init>()
            r15.f86947a = r11
            java.lang.String r11 = "video/mp2t"
            java.lang.String r11 = p509z3.A.n(r11)
            r15.f86958m = r11
            java.lang.String r11 = "video/mp4v-es"
            java.lang.String r11 = p509z3.A.n(r11)
            r15.f86959n = r11
            r15.f86966u = r6
            r15.f86967v = r3
            r15.f86926A = r4
            java.util.List r3 = java.util.Collections.singletonList(r9)
            r15.f86962q = r3
            J3.C1365w.a(r15, r2)
            r3 = 1
            r0.f4836j = r3
        L198:
            r4 = 3
            goto L1fc
        L19a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        L1a0:
            r20 = r6
            r2 = r11 & 240(0xf0, float:3.36E-43)
            r3 = 32
            if (r2 == r3) goto L1b3
            C3.C1005x.g(r17)
            r2 = 0
            r9.f4839a = r2
            r9.f4841c = r2
            r9.f4840b = r2
            goto L1f1
        L1b3:
            r2 = 0
            int r3 = r9.f4841c
            r9.f4842d = r3
            r3 = 4
            r9.f4840b = r3
            goto L1f1
        L1bc:
            r20 = r6
            r2 = 0
            r3 = 31
            if (r13 <= r3) goto L1cd
            C3.C1005x.g(r17)
            r9.f4839a = r2
            r9.f4841c = r2
            r9.f4840b = r2
            goto L1f1
        L1cd:
            r3 = 3
            r9.f4840b = r3
            goto L1f1
        L1d1:
            r20 = r6
            r2 = 0
            r3 = 181(0xb5, float:2.54E-43)
            if (r13 == r3) goto L1e2
            C3.C1005x.g(r17)
            r9.f4839a = r2
            r9.f4841c = r2
            r9.f4840b = r2
            goto L1f1
        L1e2:
            r3 = 2
            r9.f4840b = r3
            goto L1f1
        L1e6:
            r20 = r6
            r2 = 176(0xb0, float:2.47E-43)
            if (r13 != r2) goto L1f1
            r3 = 1
            r9.f4840b = r3
            r9.f4839a = r3
        L1f1:
            byte[] r2 = G4.C1146n.a.f4838f
            r3 = 0
            r4 = 3
            r9.a(r2, r3, r4)
            goto L1fc
        L1f9:
            r20 = r6
            goto L198
        L1fc:
            G4.n$b r2 = r0.f4832f
            r2.a(r7, r5, r8)
            if (r10 == 0) goto L23c
            if (r14 <= 0) goto L20a
            r10.a(r7, r5, r8)
            r2 = 0
            goto L20b
        L20a:
            int r2 = -r14
        L20b:
            boolean r2 = r10.b(r2)
            if (r2 == 0) goto L229
            byte[] r2 = r10.f4990d
            int r3 = r10.f4991e
            int r2 = D3.g.m(r2, r3)
            int r3 = C3.d0.f1720a
            byte[] r3 = r10.f4990d
            C3.K r5 = r0.f4828b
            r5.L(r3, r2)
            long r2 = r0.f4837k
            G4.N r6 = r0.f4827a
            r6.a(r2, r5)
        L229:
            r2 = 178(0xb2, float:2.5E-43)
            if (r13 != r2) goto L23c
            byte[] r2 = r1.f1638a
            r16 = 2
            int r3 = r8 + 2
            r2 = r2[r3]
            r3 = 1
            if (r2 != r3) goto L23f
            r10.d(r13)
            goto L23f
        L23c:
            r3 = 1
            r16 = 2
        L23f:
            int r6 = r20 - r8
            long r8 = r0.f4833g
            long r10 = (long) r6
            long r8 = r8 - r10
            G4.n$b r2 = r0.f4832f
            boolean r5 = r0.f4836j
            r2.b(r6, r8, r5)
            G4.n$b r2 = r0.f4832f
            long r5 = r0.f4837k
            r2.f4848e = r13
            r8 = 0
            r2.f4847d = r8
            r8 = 182(0xb6, float:2.55E-43)
            if (r13 == r8) goto L260
            r9 = 179(0xb3, float:2.51E-43)
            if (r13 != r9) goto L25e
            goto L260
        L25e:
            r9 = 0
            goto L261
        L260:
            r9 = r3
        L261:
            r2.f4845b = r9
            if (r13 != r8) goto L267
            r8 = r3
            goto L268
        L267:
            r8 = 0
        L268:
            r2.f4846c = r8
            r8 = 0
            r2.f4849f = r8
            r2.f4851h = r5
            r5 = r4
            r4 = r3
            r3 = r5
            r5 = r12
            r6 = r20
            goto L29
    }

    @Override // G4.InterfaceC1144l
    public final void c(boolean r5) {
            r4 = this;
            G4.n$b r0 = r4.f4832f
            r0.getClass()
            if (r5 == 0) goto L1c
            G4.n$b r5 = r4.f4832f
            long r0 = r4.f4833g
            boolean r2 = r4.f4836j
            r3 = 0
            r5.b(r3, r0, r2)
            G4.n$b r4 = r4.f4832f
            r4.f4845b = r3
            r4.f4846c = r3
            r4.f4847d = r3
            r5 = -1
            r4.f4848e = r5
        L1c:
            return
    }

    @Override // G4.InterfaceC1144l
    public final void d(Z3.InterfaceC2808p r3, G4.K.c r4) {
            r2 = this;
            r4.a()
            r4.b()
            java.lang.String r0 = r4.f4711e
            r2.f4834h = r0
            r4.b()
            int r0 = r4.f4710d
            r1 = 2
            Z3.M r0 = r3.track(r0, r1)
            r2.f4835i = r0
            G4.n$b r1 = new G4.n$b
            r1.<init>(r0)
            r2.f4832f = r1
            G4.N r2 = r2.f4827a
            r2.b(r3, r4)
            return
    }

    @Override // G4.InterfaceC1144l
    public final void packetStarted(long r1, int r3) {
            r0 = this;
            r0.f4837k = r1
            return
    }

    @Override // G4.InterfaceC1144l
    public final void seek() {
            r2 = this;
            boolean[] r0 = r2.f4829c
            D3.g.a(r0)
            G4.n$a r0 = r2.f4830d
            r1 = 0
            r0.f4839a = r1
            r0.f4841c = r1
            r0.f4840b = r1
            G4.n$b r0 = r2.f4832f
            if (r0 == 0) goto L1b
            r0.f4845b = r1
            r0.f4846c = r1
            r0.f4847d = r1
            r1 = -1
            r0.f4848e = r1
        L1b:
            G4.v r0 = r2.f4831e
            if (r0 == 0) goto L22
            r0.c()
        L22:
            r0 = 0
            r2.f4833g = r0
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2.f4837k = r0
            return
    }
}
