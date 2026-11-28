package G4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p implements G4.InterfaceC1144l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G4.F f4899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.String f4900b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Z3.M f4901c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public G4.p.a f4902d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4903e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean[] f4904f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final G4.v f4905g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final G4.v f4906h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final G4.v f4907i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final G4.v f4908j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final G4.v f4909k;
    public long l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f4910m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C3.K f4911n;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Z3.M f4912a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f4913b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f4914c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f4915d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f4916e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f4917f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f4918g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f4919h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f4920i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f4921j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public long f4922k;
        public long l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f4923m;

        public a(Z3.M r1) {
                r0 = this;
                r0.<init>()
                r0.f4912a = r1
                return
        }

        public final void a(int r10) {
                r9 = this;
                long r1 = r9.l
                r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r0 == 0) goto L21
                long r3 = r9.f4913b
                long r5 = r9.f4922k
                int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r0 != 0) goto L14
                goto L21
            L14:
                r7 = r3
                boolean r3 = r9.f4923m
                long r4 = r7 - r5
                int r4 = (int) r4
                Z3.M r0 = r9.f4912a
                r6 = 0
                r5 = r10
                r0.e(r1, r3, r4, r5, r6)
            L21:
                return
        }
    }

    public p(G4.F r3) {
            r2 = this;
            r2.<init>()
            r2.f4899a = r3
            r3 = 3
            boolean[] r3 = new boolean[r3]
            r2.f4904f = r3
            G4.v r3 = new G4.v
            r0 = 32
            r3.<init>(r0)
            r2.f4905g = r3
            G4.v r3 = new G4.v
            r0 = 33
            r3.<init>(r0)
            r2.f4906h = r3
            G4.v r3 = new G4.v
            r0 = 34
            r3.<init>(r0)
            r2.f4907i = r3
            G4.v r3 = new G4.v
            r0 = 39
            r3.<init>(r0)
            r2.f4908j = r3
            G4.v r3 = new G4.v
            r0 = 40
            r3.<init>(r0)
            r2.f4909k = r3
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2.f4910m = r0
            C3.K r3 = new C3.K
            r3.<init>()
            r2.f4911n = r3
            return
    }

    public final void a(long r21, int r23, int r24, long r25) {
            r20 = this;
            r0 = r20
            r1 = r24
            r2 = r25
            G4.p$a r4 = r0.f4902d
            boolean r5 = r0.f4903e
            boolean r6 = r4.f4921j
            r7 = 0
            r8 = 1
            if (r6 == 0) goto L1b
            boolean r6 = r4.f4918g
            if (r6 == 0) goto L1b
            boolean r5 = r4.f4914c
            r4.f4923m = r5
            r4.f4921j = r7
            goto L41
        L1b:
            boolean r6 = r4.f4919h
            if (r6 != 0) goto L23
            boolean r6 = r4.f4918g
            if (r6 == 0) goto L41
        L23:
            if (r5 == 0) goto L33
            boolean r5 = r4.f4920i
            if (r5 == 0) goto L33
            long r5 = r4.f4913b
            long r5 = r21 - r5
            int r5 = (int) r5
            int r5 = r23 + r5
            r4.a(r5)
        L33:
            long r5 = r4.f4913b
            r4.f4922k = r5
            long r5 = r4.f4916e
            r4.l = r5
            boolean r5 = r4.f4914c
            r4.f4923m = r5
            r4.f4920i = r8
        L41:
            boolean r4 = r0.f4903e
            G4.F r5 = r0.f4899a
            D3.j r5 = r5.f4662c
            if (r4 != 0) goto L11b
            G4.v r4 = r0.f4905g
            r4.b(r1)
            G4.v r6 = r0.f4906h
            r6.b(r1)
            G4.v r9 = r0.f4907i
            r9.b(r1)
            boolean r10 = r4.f4989c
            if (r10 == 0) goto L11b
            boolean r10 = r6.f4989c
            if (r10 == 0) goto L11b
            boolean r10 = r9.f4989c
            if (r10 == 0) goto L11b
            java.lang.String r10 = r0.f4900b
            int r11 = r4.f4991e
            int r12 = r6.f4991e
            int r12 = r12 + r11
            int r13 = r9.f4991e
            int r12 = r12 + r13
            byte[] r12 = new byte[r12]
            byte[] r13 = r4.f4990d
            java.lang.System.arraycopy(r13, r7, r12, r7, r11)
            byte[] r11 = r6.f4990d
            int r13 = r4.f4991e
            int r14 = r6.f4991e
            java.lang.System.arraycopy(r11, r7, r12, r13, r14)
            byte[] r11 = r9.f4990d
            int r4 = r4.f4991e
            int r13 = r6.f4991e
            int r4 = r4 + r13
            int r9 = r9.f4991e
            java.lang.System.arraycopy(r11, r7, r12, r4, r9)
            byte[] r4 = r6.f4990d
            int r6 = r6.f4991e
            r9 = 3
            r11 = 0
            D3.g$h r4 = D3.g.i(r4, r9, r6, r11)
            D3.g$c r6 = r4.f2583b
            if (r6 == 0) goto Lae
            int r15 = r6.f2568c
            int r9 = r6.f2569d
            int r13 = r6.f2566a
            boolean r14 = r6.f2567b
            int[] r11 = r6.f2570e
            int r6 = r6.f2571f
            r18 = r6
            r16 = r9
            r17 = r11
            java.lang.String r11 = C3.C0994l.a(r13, r14, r15, r16, r17, r18)
        Lae:
            z3.r$a r6 = new z3.r$a
            r6.<init>()
            r6.f86947a = r10
            java.lang.String r9 = "video/mp2t"
            java.lang.String r9 = p509z3.A.n(r9)
            r6.f86958m = r9
            java.lang.String r9 = "video/hevc"
            java.lang.String r9 = p509z3.A.n(r9)
            r6.f86959n = r9
            r6.f86956j = r11
            int r9 = r4.f2586e
            r6.f86966u = r9
            int r9 = r4.f2587f
            r6.f86967v = r9
            int r9 = r4.f2588g
            r6.w = r9
            int r9 = r4.f2589h
            r6.f86968x = r9
            int r9 = r4.f2584c
            int r17 = r9 + 8
            int r9 = r4.f2585d
            int r18 = r9 + 8
            z3.l r13 = new z3.l
            int r14 = r4.f2592k
            int r15 = r4.l
            int r9 = r4.f2593m
            r19 = 0
            r16 = r9
            r13.<init>(r14, r15, r16, r17, r18, r19)
            r6.f86929D = r13
            float r9 = r4.f2590i
            r6.f86926A = r9
            int r9 = r4.f2591j
            r6.f86961p = r9
            int r4 = r4.f2582a
            int r4 = r4 + r8
            r6.f86930E = r4
            java.util.List r4 = java.util.Collections.singletonList(r12)
            r6.f86962q = r4
            z3.r r4 = new z3.r
            r4.<init>(r6)
            Z3.M r6 = r0.f4901c
            r6.f(r4)
            r6 = -1
            int r4 = r4.f86917q
            if (r4 == r6) goto L113
            r7 = r8
        L113:
            F3.m.y(r7)
            r5.c(r4)
            r0.f4903e = r8
        L11b:
            G4.v r4 = r0.f4908j
            boolean r6 = r4.b(r1)
            r7 = 5
            C3.K r8 = r0.f4911n
            if (r6 == 0) goto L139
            byte[] r6 = r4.f4990d
            int r9 = r4.f4991e
            int r6 = D3.g.m(r6, r9)
            byte[] r4 = r4.f4990d
            r8.L(r4, r6)
            r8.O(r7)
            r5.a(r2, r8)
        L139:
            G4.v r0 = r0.f4909k
            boolean r1 = r0.b(r1)
            if (r1 == 0) goto L154
            byte[] r1 = r0.f4990d
            int r4 = r0.f4991e
            int r1 = D3.g.m(r1, r4)
            byte[] r0 = r0.f4990d
            r8.L(r0, r1)
            r8.O(r7)
            r5.a(r2, r8)
        L154:
            return
    }

    @Override // G4.InterfaceC1144l
    public final void b(C3.K r17) {
            r16 = this;
            r0 = r16
            r7 = r17
            r8 = 3
            Z3.M r1 = r0.f4901c
            r1.getClass()
            int r1 = C3.d0.f1720a
        Lc:
            int r1 = r7.a()
            if (r1 <= 0) goto L7a
            int r1 = r7.f1639b
            int r9 = r7.f1640c
            byte[] r10 = r7.f1638a
            long r2 = r0.l
            int r4 = r7.a()
            long r4 = (long) r4
            long r2 = r2 + r4
            r0.l = r2
            Z3.M r2 = r0.f4901c
            int r3 = r7.a()
            r2.b(r3, r7)
        L2b:
            if (r1 >= r9) goto L77
            boolean[] r2 = r0.f4904f
            int r2 = D3.g.b(r10, r1, r9, r2)
            if (r2 != r9) goto L39
            r0.e(r10, r1, r9)
            return
        L39:
            int r3 = r2 + 3
            r3 = r10[r3]
            r3 = r3 & 126(0x7e, float:1.77E-43)
            int r11 = r3 >> 1
            if (r2 <= 0) goto L4f
            int r3 = r2 + (-1)
            r3 = r10[r3]
            if (r3 != 0) goto L4f
            int r2 = r2 + (-1)
            r3 = 4
            r13 = r3
        L4d:
            r12 = r2
            goto L51
        L4f:
            r13 = r8
            goto L4d
        L51:
            int r2 = r12 - r1
            if (r2 <= 0) goto L58
            r0.e(r10, r1, r12)
        L58:
            int r3 = r9 - r12
            long r4 = r0.l
            long r14 = (long) r3
            long r4 = r4 - r14
            if (r2 >= 0) goto L63
            int r1 = -r2
        L61:
            r14 = r4
            goto L65
        L63:
            r1 = 0
            goto L61
        L65:
            long r5 = r0.f4910m
            r4 = r1
            r1 = r14
            r0.a(r1, r3, r4, r5)
            long r5 = r0.f4910m
            r4 = r11
            r0.f(r1, r3, r4, r5)
            int r1 = r12 + r13
            r0 = r16
            goto L2b
        L77:
            r0 = r16
            goto Lc
        L7a:
            return
    }

    @Override // G4.InterfaceC1144l
    public final void c(boolean r8) {
            r7 = this;
            Z3.M r1 = r7.f4901c
            r1.getClass()
            int r1 = C3.d0.f1720a
            if (r8 == 0) goto L24
            G4.F r1 = r7.f4899a
            r2 = 0
            D3.j r1 = r1.f4662c
            r1.b(r2)
            long r1 = r7.l
            long r5 = r7.f4910m
            r3 = 0
            r4 = 0
            r0 = r7
            r0.a(r1, r3, r4, r5)
            long r1 = r7.l
            long r5 = r7.f4910m
            r4 = 48
            r0.f(r1, r3, r4, r5)
        L24:
            return
    }

    @Override // G4.InterfaceC1144l
    public final void d(Z3.InterfaceC2808p r3, G4.K.c r4) {
            r2 = this;
            r4.a()
            r4.b()
            java.lang.String r0 = r4.f4711e
            r2.f4900b = r0
            r4.b()
            int r0 = r4.f4710d
            r1 = 2
            Z3.M r0 = r3.track(r0, r1)
            r2.f4901c = r0
            G4.p$a r1 = new G4.p$a
            r1.<init>(r0)
            r2.f4902d = r1
            G4.F r2 = r2.f4899a
            r2.a(r3, r4)
            return
    }

    public final void e(byte[] r4, int r5, int r6) {
            r3 = this;
            G4.p$a r0 = r3.f4902d
            boolean r1 = r0.f4917f
            if (r1 == 0) goto L21
            int r1 = r5 + 2
            int r2 = r0.f4915d
            int r1 = r1 - r2
            if (r1 >= r6) goto L1c
            r1 = r4[r1]
            r1 = r1 & 128(0x80, float:1.8E-43)
            r2 = 0
            if (r1 == 0) goto L16
            r1 = 1
            goto L17
        L16:
            r1 = r2
        L17:
            r0.f4918g = r1
            r0.f4917f = r2
            goto L21
        L1c:
            int r1 = r6 - r5
            int r1 = r1 + r2
            r0.f4915d = r1
        L21:
            boolean r0 = r3.f4903e
            if (r0 != 0) goto L34
            G4.v r0 = r3.f4905g
            r0.a(r4, r5, r6)
            G4.v r0 = r3.f4906h
            r0.a(r4, r5, r6)
            G4.v r0 = r3.f4907i
            r0.a(r4, r5, r6)
        L34:
            G4.v r0 = r3.f4908j
            r0.a(r4, r5, r6)
            G4.v r3 = r3.f4909k
            r3.a(r4, r5, r6)
            return
    }

    public final void f(long r4, int r6, int r7, long r8) {
            r3 = this;
            G4.p$a r0 = r3.f4902d
            boolean r1 = r3.f4903e
            r2 = 0
            r0.f4918g = r2
            r0.f4919h = r2
            r0.f4916e = r8
            r0.f4915d = r2
            r0.f4913b = r4
            r4 = 32
            r5 = 1
            if (r7 < r4) goto L39
            r8 = 40
            if (r7 != r8) goto L19
            goto L39
        L19:
            boolean r8 = r0.f4920i
            if (r8 == 0) goto L28
            boolean r8 = r0.f4921j
            if (r8 != 0) goto L28
            if (r1 == 0) goto L26
            r0.a(r6)
        L26:
            r0.f4920i = r2
        L28:
            if (r4 > r7) goto L2e
            r4 = 35
            if (r7 <= r4) goto L32
        L2e:
            r4 = 39
            if (r7 != r4) goto L39
        L32:
            boolean r4 = r0.f4921j
            r4 = r4 ^ r5
            r0.f4919h = r4
            r0.f4921j = r5
        L39:
            r4 = 16
            if (r7 < r4) goto L43
            r4 = 21
            if (r7 > r4) goto L43
            r4 = r5
            goto L44
        L43:
            r4 = r2
        L44:
            r0.f4914c = r4
            if (r4 != 0) goto L4c
            r4 = 9
            if (r7 > r4) goto L4d
        L4c:
            r2 = r5
        L4d:
            r0.f4917f = r2
            boolean r4 = r3.f4903e
            if (r4 != 0) goto L62
            G4.v r4 = r3.f4905g
            r4.d(r7)
            G4.v r4 = r3.f4906h
            r4.d(r7)
            G4.v r4 = r3.f4907i
            r4.d(r7)
        L62:
            G4.v r4 = r3.f4908j
            r4.d(r7)
            G4.v r3 = r3.f4909k
            r3.d(r7)
            return
    }

    @Override // G4.InterfaceC1144l
    public final void packetStarted(long r1, int r3) {
            r0 = this;
            r0.f4910m = r1
            return
    }

    @Override // G4.InterfaceC1144l
    public final void seek() {
            r2 = this;
            r0 = 0
            r2.l = r0
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2.f4910m = r0
            boolean[] r0 = r2.f4904f
            D3.g.a(r0)
            G4.v r0 = r2.f4905g
            r0.c()
            G4.v r0 = r2.f4906h
            r0.c()
            G4.v r0 = r2.f4907i
            r0.c()
            G4.v r0 = r2.f4908j
            r0.c()
            G4.v r0 = r2.f4909k
            r0.c()
            G4.F r0 = r2.f4899a
            D3.j r0 = r0.f4662c
            r1 = 0
            r0.b(r1)
            G4.p$a r2 = r2.f4902d
            if (r2 == 0) goto L3f
            r2.f4917f = r1
            r2.f4918g = r1
            r2.f4919h = r1
            r2.f4920i = r1
            r2.f4921j = r1
        L3f:
            return
    }
}
