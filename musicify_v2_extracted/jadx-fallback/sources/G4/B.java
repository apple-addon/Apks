package G4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B implements Z3.InterfaceC2806n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3.U f4634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.util.SparseArray<G4.B.a> f4635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3.K f4636c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final G4.z f4637d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4638e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4639f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4640g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f4641h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public G4.y f4642i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Z3.InterfaceC2808p f4643j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f4644k;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final G4.InterfaceC1144l f4645a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C3.U f4646b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final C3.I f4647c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f4648d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f4649e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f4650f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f4651g;

        public a(G4.InterfaceC1144l r2, C3.U r3) {
                r1 = this;
                r1.<init>()
                r1.f4645a = r2
                r1.f4646b = r3
                C3.I r2 = new C3.I
                r3 = 64
                byte[] r0 = new byte[r3]
                r2.<init>(r0, r3)
                r1.f4647c = r2
                return
        }
    }

    static {
            return
    }

    public B() {
            r3 = this;
            C3.U r0 = new C3.U
            r1 = 0
            r0.<init>(r1)
            r3.<init>()
            r3.f4634a = r0
            C3.K r0 = new C3.K
            r1 = 4096(0x1000, float:5.74E-42)
            r0.<init>(r1)
            r3.f4636c = r0
            android.util.SparseArray r0 = new android.util.SparseArray
            r0.<init>()
            r3.f4635b = r0
            G4.z r0 = new G4.z
            r0.<init>()
            r3.f4637d = r0
            return
    }

    @Override // Z3.InterfaceC2806n
    public final void a(Z3.InterfaceC2808p r1) {
            r0 = this;
            r0.f4643j = r1
            return
    }

    @Override // Z3.InterfaceC2806n
    public final boolean b(Z3.InterfaceC2807o r9) throws java.io.IOException {
            r8 = this;
            r8 = 14
            byte[] r0 = new byte[r8]
            Z3.j r9 = (Z3.C2802j) r9
            r1 = 0
            r9.peekFully(r0, r1, r8, r1)
            r8 = r0[r1]
            r8 = r8 & 255(0xff, float:3.57E-43)
            int r8 = r8 << 24
            r2 = 1
            r3 = r0[r2]
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r3 = r3 << 16
            r8 = r8 | r3
            r3 = 2
            r4 = r0[r3]
            r4 = r4 & 255(0xff, float:3.57E-43)
            r5 = 8
            int r4 = r4 << r5
            r8 = r8 | r4
            r4 = 3
            r6 = r0[r4]
            r6 = r6 & 255(0xff, float:3.57E-43)
            r8 = r8 | r6
            r6 = 442(0x1ba, float:6.2E-43)
            if (r6 == r8) goto L2c
            goto L73
        L2c:
            r8 = 4
            r6 = r0[r8]
            r6 = r6 & 196(0xc4, float:2.75E-43)
            r7 = 68
            if (r6 == r7) goto L36
            goto L73
        L36:
            r6 = 6
            r6 = r0[r6]
            r6 = r6 & r8
            if (r6 == r8) goto L3d
            goto L73
        L3d:
            r6 = r0[r5]
            r6 = r6 & r8
            if (r6 == r8) goto L43
            goto L73
        L43:
            r8 = 9
            r8 = r0[r8]
            r8 = r8 & r2
            if (r8 == r2) goto L4b
            goto L73
        L4b:
            r8 = 12
            r8 = r0[r8]
            r8 = r8 & r4
            if (r8 == r4) goto L53
            goto L73
        L53:
            r8 = 13
            r8 = r0[r8]
            r8 = r8 & 7
            r9.c(r8, r1)
            r9.peekFully(r0, r1, r4, r1)
            r8 = r0[r1]
            r8 = r8 & 255(0xff, float:3.57E-43)
            int r8 = r8 << 16
            r9 = r0[r2]
            r9 = r9 & 255(0xff, float:3.57E-43)
            int r9 = r9 << r5
            r8 = r8 | r9
            r9 = r0[r3]
            r9 = r9 & 255(0xff, float:3.57E-43)
            r8 = r8 | r9
            if (r2 != r8) goto L73
            return r2
        L73:
            return r1
    }

    @Override // Z3.InterfaceC2806n
    public final int c(Z3.InterfaceC2807o r26, Z3.E r27) throws java.io.IOException {
            r25 = this;
            r0 = r25
            r1 = r27
            Z3.p r2 = r0.f4643j
            r2.getClass()
            r2 = r26
            Z3.j r2 = (Z3.C2802j) r2
            long r12 = r2.f28091c
            r17 = -1
            int r2 = (r12 > r17 ? 1 : (r12 == r17 ? 0 : -1))
            r3 = 1
            r4 = 4
            r5 = 0
            r6 = 3
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r9 = 442(0x1ba, float:6.2E-43)
            G4.z r10 = r0.f4637d
            if (r2 == 0) goto Lf1
            boolean r11 = r10.f5010c
            if (r11 != 0) goto Lf1
            boolean r0 = r10.f5012e
            C3.K r2 = r10.f5009b
            r11 = 20000(0x4e20, double:9.8813E-320)
            if (r0 != 0) goto L74
            r0 = r26
            Z3.j r0 = (Z3.C2802j) r0
            long r13 = r0.f28091c
            long r11 = java.lang.Math.min(r11, r13)
            int r6 = (int) r11
            long r11 = (long) r6
            long r13 = r13 - r11
            long r11 = r0.f28092d
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 == 0) goto L44
            r1.f27974a = r13
            return r3
        L44:
            r2.K(r6)
            r0.f28094f = r5
            byte[] r1 = r2.f1638a
            r0.peekFully(r1, r5, r6, r5)
            int r0 = r2.f1639b
            int r1 = r2.f1640c
            int r1 = r1 - r4
        L53:
            if (r1 < r0) goto L6f
            byte[] r4 = r2.f1638a
            int r4 = G4.z.b(r4, r1)
            if (r4 != r9) goto L6c
            int r4 = r1 + 4
            r2.N(r4)
            long r11 = G4.z.c(r2)
            int r4 = (r11 > r7 ? 1 : (r11 == r7 ? 0 : -1))
            if (r4 == 0) goto L6c
            r7 = r11
            goto L6f
        L6c:
            int r1 = r1 + (-1)
            goto L53
        L6f:
            r10.f5014g = r7
            r10.f5012e = r3
            return r5
        L74:
            long r13 = r10.f5014g
            int r0 = (r13 > r7 ? 1 : (r13 == r7 ? 0 : -1))
            if (r0 != 0) goto L82
            r0 = r26
            Z3.j r0 = (Z3.C2802j) r0
            r10.a(r0)
            return r5
        L82:
            boolean r0 = r10.f5011d
            if (r0 != 0) goto Lcc
            r0 = r26
            Z3.j r0 = (Z3.C2802j) r0
            long r13 = r0.f28091c
            long r11 = java.lang.Math.min(r11, r13)
            int r4 = (int) r11
            long r11 = r0.f28092d
            long r13 = (long) r5
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 == 0) goto L9b
            r1.f27974a = r13
            return r3
        L9b:
            r2.K(r4)
            r0.f28094f = r5
            byte[] r1 = r2.f1638a
            r0.peekFully(r1, r5, r4, r5)
            int r0 = r2.f1639b
            int r1 = r2.f1640c
        La9:
            int r4 = r1 + (-3)
            if (r0 >= r4) goto Lc7
            byte[] r4 = r2.f1638a
            int r4 = G4.z.b(r4, r0)
            if (r4 != r9) goto Lc4
            int r4 = r0 + 4
            r2.N(r4)
            long r11 = G4.z.c(r2)
            int r4 = (r11 > r7 ? 1 : (r11 == r7 ? 0 : -1))
            if (r4 == 0) goto Lc4
            r7 = r11
            goto Lc7
        Lc4:
            int r0 = r0 + 1
            goto La9
        Lc7:
            r10.f5013f = r7
            r10.f5011d = r3
            return r5
        Lcc:
            long r0 = r10.f5013f
            int r2 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r2 != 0) goto Lda
            r0 = r26
            Z3.j r0 = (Z3.C2802j) r0
            r10.a(r0)
            return r5
        Lda:
            C3.U r2 = r10.f5008a
            long r0 = r2.b(r0)
            long r3 = r10.f5014g
            long r2 = r2.c(r3)
            long r2 = r2 - r0
            r10.f5015h = r2
            r0 = r26
            Z3.j r0 = (Z3.C2802j) r0
            r10.a(r0)
            return r5
        Lf1:
            boolean r11 = r0.f4644k
            if (r11 != 0) goto L141
            r0.f4644k = r3
            r14 = r7
            r8 = r6
            long r6 = r10.f5015h
            int r11 = (r6 > r14 ? 1 : (r6 == r14 ? 0 : -1))
            if (r11 == 0) goto L133
            r11 = r3
            G4.y r3 = new G4.y
            r14 = r4
            Z3.e$b r4 = new Z3.e$b
            r4.<init>()
            r15 = r5
            G4.y$a r5 = new G4.y$a
            C3.U r10 = r10.f5008a
            r5.<init>(r10)
            r19 = 1
            long r19 = r6 + r19
            r16 = 1000(0x3e8, float:1.401E-42)
            r21 = r11
            r10 = 0
            r22 = r14
            r23 = r15
            r14 = 188(0xbc, double:9.3E-322)
            r24 = r2
            r8 = r19
            r2 = r23
            r3.<init>(r4, r5, r6, r8, r10, r12, r14, r16)
            r0.f4642i = r3
            Z3.p r4 = r0.f4643j
            Z3.e$a r3 = r3.f28052a
            r4.b(r3)
            goto L144
        L133:
            r24 = r2
            r2 = r5
            Z3.p r3 = r0.f4643j
            Z3.F$b r4 = new Z3.F$b
            r4.<init>(r6)
            r3.b(r4)
            goto L144
        L141:
            r24 = r2
            r2 = r5
        L144:
            G4.y r3 = r0.f4642i
            if (r3 == 0) goto L155
            Z3.e$c r4 = r3.f28054c
            if (r4 == 0) goto L155
            r0 = r26
            Z3.j r0 = (Z3.C2802j) r0
            int r0 = r3.a(r0, r1)
            return r0
        L155:
            r1 = r26
            Z3.j r1 = (Z3.C2802j) r1
            r1.f28094f = r2
            if (r24 == 0) goto L163
            long r3 = r1.getPeekPosition()
            long r12 = r12 - r3
            goto L165
        L163:
            r12 = r17
        L165:
            int r3 = (r12 > r17 ? 1 : (r12 == r17 ? 0 : -1))
            if (r3 == 0) goto L170
            r3 = 4
            int r3 = (r12 > r3 ? 1 : (r12 == r3 ? 0 : -1))
            if (r3 >= 0) goto L170
            goto L188
        L170:
            C3.K r3 = r0.f4636c
            byte[] r4 = r3.f1638a
            r11 = 1
            r14 = 4
            boolean r4 = r1.peekFully(r4, r2, r14, r11)
            if (r4 != 0) goto L17d
            goto L188
        L17d:
            r3.N(r2)
            int r4 = r3.m()
            r5 = 441(0x1b9, float:6.18E-43)
            if (r4 != r5) goto L18a
        L188:
            r0 = -1
            return r0
        L18a:
            r5 = 442(0x1ba, float:6.2E-43)
            if (r4 != r5) goto L1a6
            byte[] r0 = r3.f1638a
            r4 = 10
            r1.peekFully(r0, r2, r4, r2)
            r0 = 9
            r3.N(r0)
            int r0 = r3.A()
            r0 = r0 & 7
            int r0 = r0 + 14
            r1.h(r0, r2)
            return r2
        L1a6:
            r5 = 443(0x1bb, float:6.21E-43)
            r6 = 2
            r7 = 6
            if (r4 != r5) goto L1bd
            byte[] r0 = r3.f1638a
            r1.peekFully(r0, r2, r6, r2)
            r3.N(r2)
            int r0 = r3.H()
            int r0 = r0 + r7
            r1.h(r0, r2)
            return r2
        L1bd:
            r5 = r4 & (-256(0xffffffffffffff00, float:NaN))
            r8 = 8
            int r5 = r5 >> r8
            r11 = 1
            if (r5 == r11) goto L1c9
            r1.h(r11, r2)
            return r2
        L1c9:
            r5 = r4 & 255(0xff, float:3.57E-43)
            android.util.SparseArray<G4.B$a> r9 = r0.f4635b
            java.lang.Object r10 = r9.get(r5)
            G4.B$a r10 = (G4.B.a) r10
            boolean r11 = r0.f4638e
            if (r11 != 0) goto L24b
            if (r10 != 0) goto L22c
            r11 = 189(0xbd, float:2.65E-43)
            java.lang.String r12 = "video/mp2p"
            if (r5 != r11) goto L1ec
            G4.b r4 = new G4.b
            r4.<init>(r12)
            r11 = 1
            r0.f4639f = r11
            long r11 = r1.f28092d
            r0.f4641h = r11
            goto L214
        L1ec:
            r11 = r4 & 224(0xe0, float:3.14E-43)
            r13 = 192(0xc0, float:2.69E-43)
            r15 = 0
            if (r11 != r13) goto L200
            G4.s r4 = new G4.s
            r4.<init>(r15, r2, r12)
            r11 = 1
            r0.f4639f = r11
            long r11 = r1.f28092d
            r0.f4641h = r11
            goto L214
        L200:
            r4 = r4 & 240(0xf0, float:3.36E-43)
            r11 = 224(0xe0, float:3.14E-43)
            if (r4 != r11) goto L213
            G4.m r4 = new G4.m
            r4.<init>(r15, r12)
            r11 = 1
            r0.f4640g = r11
            long r11 = r1.f28092d
            r0.f4641h = r11
            goto L214
        L213:
            r4 = r15
        L214:
            if (r4 == 0) goto L22c
            G4.K$c r10 = new G4.K$c
            r11 = 256(0x100, float:3.59E-43)
            r10.<init>(r5, r11)
            Z3.p r11 = r0.f4643j
            r4.d(r11, r10)
            G4.B$a r10 = new G4.B$a
            C3.U r11 = r0.f4634a
            r10.<init>(r4, r11)
            r9.put(r5, r10)
        L22c:
            boolean r4 = r0.f4639f
            if (r4 == 0) goto L23a
            boolean r4 = r0.f4640g
            if (r4 == 0) goto L23a
            long r4 = r0.f4641h
            r11 = 8192(0x2000, double:4.0474E-320)
            long r4 = r4 + r11
            goto L23d
        L23a:
            r4 = 1048576(0x100000, double:5.180654E-318)
        L23d:
            long r11 = r1.f28092d
            int r4 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r4 <= 0) goto L24b
            r11 = 1
            r0.f4638e = r11
            Z3.p r0 = r0.f4643j
            r0.endTracks()
        L24b:
            byte[] r0 = r3.f1638a
            r1.peekFully(r0, r2, r6, r2)
            r3.N(r2)
            int r0 = r3.H()
            int r0 = r0 + r7
            if (r10 != 0) goto L25e
            r1.h(r0, r2)
            return r2
        L25e:
            r3.K(r0)
            byte[] r4 = r3.f1638a
            r1.readFully(r4, r2, r0, r2)
            r3.N(r7)
            C3.I r0 = r10.f4647c
            byte[] r1 = r0.f1630a
            r4 = 3
            r3.k(r1, r2, r4)
            r0.m(r2)
            r0.o(r8)
            boolean r1 = r0.f()
            r10.f4648d = r1
            boolean r1 = r0.f()
            r10.f4649e = r1
            r0.o(r7)
            int r1 = r0.g(r8)
            byte[] r5 = r0.f1630a
            r3.k(r5, r2, r1)
            r0.m(r2)
            r5 = 0
            r10.f4651g = r5
            boolean r1 = r10.f4648d
            if (r1 == 0) goto L2f7
            r0.o(r14)
            int r1 = r0.g(r4)
            long r5 = (long) r1
            r1 = 30
            long r5 = r5 << r1
            r11 = 1
            r0.o(r11)
            r7 = 15
            int r8 = r0.g(r7)
            int r8 = r8 << r7
            long r8 = (long) r8
            long r5 = r5 | r8
            r0.o(r11)
            int r8 = r0.g(r7)
            long r8 = (long) r8
            long r5 = r5 | r8
            r0.o(r11)
            boolean r8 = r10.f4650f
            C3.U r9 = r10.f4646b
            if (r8 != 0) goto L2ef
            boolean r8 = r10.f4649e
            if (r8 == 0) goto L2ef
            r0.o(r14)
            int r4 = r0.g(r4)
            long r12 = (long) r4
            long r12 = r12 << r1
            r0.o(r11)
            int r1 = r0.g(r7)
            int r1 = r1 << r7
            r4 = r3
            long r2 = (long) r1
            long r1 = r12 | r2
            r0.o(r11)
            int r3 = r0.g(r7)
            long r7 = (long) r3
            long r1 = r1 | r7
            r0.o(r11)
            r9.b(r1)
            r10.f4650f = r11
            goto L2f0
        L2ef:
            r4 = r3
        L2f0:
            long r0 = r9.b(r5)
            r10.f4651g = r0
            goto L2f8
        L2f7:
            r4 = r3
        L2f8:
            long r0 = r10.f4651g
            G4.l r2 = r10.f4645a
            r2.packetStarted(r0, r14)
            r2.b(r4)
            r15 = 0
            r2.c(r15)
            byte[] r0 = r4.f1638a
            int r0 = r0.length
            r4.M(r0)
            return r15
    }

    @Override // Z3.InterfaceC2806n
    public final void release() {
            r0 = this;
            return
    }

    @Override // Z3.InterfaceC2806n
    public final void seek(long r7, long r9) {
            r6 = this;
            C3.U r7 = r6.f4634a
            monitor-enter(r7)
            long r0 = r7.f1695b     // Catch: java.lang.Throwable -> L51
            monitor-exit(r7)
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r8 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r0 = 1
            r1 = 0
            if (r8 != 0) goto L13
            r8 = r0
            goto L14
        L13:
            r8 = r1
        L14:
            if (r8 != 0) goto L2b
            long r4 = r7.d()
            int r8 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r8 == 0) goto L29
            r2 = 0
            int r8 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r8 == 0) goto L29
            int r8 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r8 == 0) goto L29
            goto L2a
        L29:
            r0 = r1
        L2a:
            r8 = r0
        L2b:
            if (r8 == 0) goto L30
            r7.f(r9)
        L30:
            G4.y r7 = r6.f4642i
            if (r7 == 0) goto L37
            r7.c(r9)
        L37:
            r7 = r1
        L38:
            android.util.SparseArray<G4.B$a> r8 = r6.f4635b
            int r9 = r8.size()
            if (r7 >= r9) goto L50
            java.lang.Object r8 = r8.valueAt(r7)
            G4.B$a r8 = (G4.B.a) r8
            r8.f4650f = r1
            G4.l r8 = r8.f4645a
            r8.seek()
            int r7 = r7 + 1
            goto L38
        L50:
            return
        L51:
            r6 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L51
            throw r6
    }
}
