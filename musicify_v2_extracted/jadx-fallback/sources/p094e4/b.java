package p094e4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Z3.InterfaceC2806n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f57100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3.K f57101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f57102c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Z3.s.a f57103d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Z3.InterfaceC2808p f57104e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Z3.M f57105f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f57106g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p509z3.z f57107h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Z3.v f57108i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f57109j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f57110k;
    public p094e4.a l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f57111m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f57112n;

    static {
            return
    }

    public b() {
            r3 = this;
            r3.<init>()
            r0 = 42
            byte[] r0 = new byte[r0]
            r3.f57100a = r0
            C3.K r0 = new C3.K
            r1 = 32768(0x8000, float:4.5918E-41)
            byte[] r1 = new byte[r1]
            r2 = 0
            r0.<init>(r1, r2)
            r3.f57101b = r0
            r3.f57102c = r2
            Z3.s$a r0 = new Z3.s$a
            r0.<init>()
            r3.f57103d = r0
            r3.f57106g = r2
            return
    }

    @Override // Z3.InterfaceC2806n
    public final void a(Z3.InterfaceC2808p r3) {
            r2 = this;
            r2.f57104e = r3
            r0 = 0
            r1 = 1
            Z3.M r0 = r3.track(r0, r1)
            r2.f57105f = r0
            r3.endTracks()
            return
    }

    @Override // Z3.InterfaceC2806n
    public final boolean b(Z3.InterfaceC2807o r5) throws java.io.IOException {
            r4 = this;
            Z3.j r5 = (Z3.C2802j) r5
            G3.f r4 = p274n4.g.f65703c
            Z3.B r0 = new Z3.B
            r0.<init>()
            r1 = 0
            z3.z r4 = r0.a(r5, r4, r1)
            if (r4 == 0) goto L13
            z3.z$a[] r4 = r4.f87227a
            int r4 = r4.length
        L13:
            C3.K r4 = new C3.K
            r0 = 4
            r4.<init>(r0)
            byte[] r2 = r4.f1638a
            r5.peekFully(r2, r1, r0, r1)
            long r4 = r4.C()
            r2 = 1716281667(0x664c6143, double:8.479558103E-315)
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 != 0) goto L2b
            r4 = 1
            return r4
        L2b:
            return r1
    }

    @Override // Z3.InterfaceC2806n
    public final int c(Z3.InterfaceC2807o r31, Z3.E r32) throws java.io.IOException {
            r30 = this;
            r0 = r30
            r1 = 2
            r2 = 1
            int r3 = r0.f57106g
            r4 = 0
            r5 = 0
            if (r3 == 0) goto L3f7
            byte[] r6 = r0.f57100a
            if (r3 == r2) goto L3e5
            r7 = 4
            r8 = 3
            if (r3 == r1) goto L3c0
            r9 = 7
            r10 = 6
            if (r3 == r8) goto L268
            r11 = 0
            r13 = -1
            r6 = 5
            if (r3 == r7) goto L1a4
            if (r3 != r6) goto L19e
            Z3.M r3 = r0.f57105f
            r3.getClass()
            Z3.v r3 = r0.f57108i
            r3.getClass()
            e4.a r3 = r0.l
            if (r3 == 0) goto L3c
            Z3.e$c r6 = r3.f28054c
            if (r6 == 0) goto L3c
            r0 = r31
            Z3.j r0 = (Z3.C2802j) r0
            r1 = r32
            int r0 = r3.a(r0, r1)
            return r0
        L3c:
            long r6 = r0.f57112n
            int r3 = (r6 > r13 ? 1 : (r6 == r13 ? 0 : -1))
            r6 = -1
            if (r3 != 0) goto La3
            Z3.v r3 = r0.f57108i
            r7 = r31
            Z3.j r7 = (Z3.C2802j) r7
            r7.f28094f = r5
            r7 = r31
            Z3.j r7 = (Z3.C2802j) r7
            r7.c(r2, r5)
            byte[] r8 = new byte[r2]
            r7.peekFully(r8, r5, r2, r5)
            r8 = r8[r5]
            r8 = r8 & r2
            if (r8 != r2) goto L5e
            r8 = r2
            goto L5f
        L5e:
            r8 = r5
        L5f:
            r7.c(r1, r5)
            if (r8 == 0) goto L65
            goto L66
        L65:
            r9 = r10
        L66:
            C3.K r1 = new C3.K
            r1.<init>(r9)
            byte[] r10 = r1.f1638a
            r13 = r5
        L6e:
            if (r13 >= r9) goto L7b
            int r14 = r9 - r13
            int r14 = r7.e(r10, r13, r14)
            if (r14 != r6) goto L79
            goto L7b
        L79:
            int r13 = r13 + r14
            goto L6e
        L7b:
            r1.M(r13)
            r7.f28094f = r5
            long r6 = r1.I()     // Catch: java.lang.NumberFormatException -> L95
            if (r8 == 0) goto L87
            goto L8b
        L87:
            int r1 = r3.f28125b
            long r8 = (long) r1
            long r6 = r6 * r8
        L8b:
            long r8 = r3.f28133j
            int r1 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r1 == 0) goto L97
            int r1 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r1 <= 0) goto L97
        L95:
            r2 = r5
            goto L98
        L97:
            r11 = r6
        L98:
            if (r2 == 0) goto L9e
            r0.f57112n = r11
            goto L19d
        L9e:
            z3.B r0 = p509z3.B.a(r4, r4)
            throw r0
        La3:
            C3.K r1 = r0.f57101b
            int r3 = r1.f1640c
            r7 = 1000000(0xf4240, double:4.940656E-318)
            r4 = 32768(0x8000, float:4.5918E-41)
            if (r3 >= r4) goto Le3
            byte[] r9 = r1.f1638a
            int r4 = r4 - r3
            r10 = r31
            Z3.j r10 = (Z3.C2802j) r10
            int r4 = r10.read(r9, r3, r4)
            if (r4 != r6) goto Lbe
            r9 = r2
            goto Lbf
        Lbe:
            r9 = r5
        Lbf:
            if (r9 != 0) goto Lc6
            int r3 = r3 + r4
            r1.M(r3)
            goto Le4
        Lc6:
            int r3 = r1.a()
            if (r3 != 0) goto Le4
            long r1 = r0.f57112n
            long r1 = r1 * r7
            Z3.v r3 = r0.f57108i
            int r4 = C3.d0.f1720a
            int r3 = r3.f28128e
            long r3 = (long) r3
            long r8 = r1 / r3
            Z3.M r7 = r0.f57105f
            int r11 = r0.f57111m
            r13 = 0
            r10 = 1
            r12 = 0
            r7.e(r8, r10, r11, r12, r13)
            return r6
        Le3:
            r9 = r5
        Le4:
            int r3 = r1.f1639b
            int r4 = r0.f57111m
            int r6 = r0.f57109j
            if (r4 >= r6) goto Lf8
            int r6 = r6 - r4
            int r4 = r1.a()
            int r4 = java.lang.Math.min(r6, r4)
            r1.O(r4)
        Lf8:
            Z3.v r4 = r0.f57108i
            r4.getClass()
            int r4 = r1.f1639b
        Lff:
            int r6 = r1.f1640c
            r10 = 16
            int r6 = r6 - r10
            Z3.s$a r11 = r0.f57103d
            if (r4 > r6) goto L11d
            r1.N(r4)
            Z3.v r6 = r0.f57108i
            int r12 = r0.f57110k
            boolean r6 = Z3.s.a(r1, r6, r12, r11)
            if (r6 == 0) goto L11b
            r1.N(r4)
            long r11 = r11.f28121a
            goto L14d
        L11b:
            int r4 = r4 + r2
            goto Lff
        L11d:
            if (r9 == 0) goto L149
        L11f:
            int r6 = r1.f1640c
            int r9 = r0.f57109j
            int r9 = r6 - r9
            if (r4 > r9) goto L145
            r1.N(r4)
            Z3.v r6 = r0.f57108i     // Catch: java.lang.IndexOutOfBoundsException -> L133
            int r9 = r0.f57110k     // Catch: java.lang.IndexOutOfBoundsException -> L133
            boolean r6 = Z3.s.a(r1, r6, r9, r11)     // Catch: java.lang.IndexOutOfBoundsException -> L133
            goto L134
        L133:
            r6 = r5
        L134:
            int r9 = r1.f1639b
            int r12 = r1.f1640c
            if (r9 <= r12) goto L13b
            r6 = r5
        L13b:
            if (r6 == 0) goto L143
            r1.N(r4)
            long r11 = r11.f28121a
            goto L14d
        L143:
            int r4 = r4 + r2
            goto L11f
        L145:
            r1.N(r6)
            goto L14c
        L149:
            r1.N(r4)
        L14c:
            r11 = r13
        L14d:
            int r2 = r1.f1639b
            int r2 = r2 - r3
            r1.N(r3)
            Z3.M r3 = r0.f57105f
            r3.b(r2, r1)
            int r3 = r0.f57111m
            int r3 = r3 + r2
            r0.f57111m = r3
            int r2 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r2 == 0) goto L17e
            long r13 = r0.f57112n
            long r13 = r13 * r7
            Z3.v r2 = r0.f57108i
            int r4 = C3.d0.f1720a
            int r2 = r2.f28128e
            long r6 = (long) r2
            long r16 = r13 / r6
            Z3.M r15 = r0.f57105f
            r21 = 0
            r18 = 1
            r20 = 0
            r19 = r3
            r15.e(r16, r18, r19, r20, r21)
            r0.f57111m = r5
            r0.f57112n = r11
        L17e:
            byte[] r0 = r1.f1638a
            int r0 = r0.length
            int r2 = r1.f1640c
            int r0 = r0 - r2
            int r2 = r1.a()
            if (r2 >= r10) goto L19d
            if (r0 >= r10) goto L19d
            int r0 = r1.a()
            byte[] r2 = r1.f1638a
            int r3 = r1.f1639b
            java.lang.System.arraycopy(r2, r3, r2, r5, r0)
            r1.N(r5)
            r1.M(r0)
        L19d:
            return r5
        L19e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        L1a4:
            r2 = r31
            Z3.j r2 = (Z3.C2802j) r2
            r2.f28094f = r5
            C3.K r2 = new C3.K
            r2.<init>(r1)
            byte[] r3 = r2.f1638a
            r7 = r31
            Z3.j r7 = (Z3.C2802j) r7
            r7.peekFully(r3, r5, r1, r5)
            int r2 = r2.H()
            int r1 = r2 >> 2
            r3 = 16382(0x3ffe, float:2.2956E-41)
            if (r1 != r3) goto L25e
            r7.f28094f = r5
            r0.f57110k = r2
            Z3.p r1 = r0.f57104e
            int r2 = C3.d0.f1720a
            long r2 = r7.f28092d
            Z3.v r4 = r0.f57108i
            r4.getClass()
            Z3.v r4 = r0.f57108i
            Z3.v$a r8 = r4.f28134k
            if (r8 == 0) goto L1e5
            long[] r8 = r8.f28135a
            int r8 = r8.length
            if (r8 <= 0) goto L1e5
            Z3.u r7 = new Z3.u
            r7.<init>(r4, r2)
            r29 = r5
            goto L257
        L1e5:
            long r7 = r7.f28091c
            int r9 = (r7 > r13 ? 1 : (r7 == r13 ? 0 : -1))
            if (r9 == 0) goto L24c
            long r13 = r4.f28133j
            int r9 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r9 <= 0) goto L24c
            e4.a r15 = new e4.a
            int r9 = r0.f57110k
            C2.f r11 = new C2.f
            r11.<init>(r4)
            e4.a$a r12 = new e4.a$a
            r12.<init>(r4, r9)
            long r18 = r4.b()
            int r9 = r4.f28126c
            int r13 = r4.f28127d
            if (r13 <= 0) goto L217
            long r13 = (long) r13
            r29 = r5
            long r5 = (long) r9
            long r13 = r13 + r5
            r5 = 2
            long r13 = r13 / r5
            r5 = 1
            long r13 = r13 + r5
        L214:
            r26 = r13
            goto L234
        L217:
            r29 = r5
            int r5 = r4.f28125b
            int r6 = r4.f28124a
            if (r6 != r5) goto L223
            if (r6 <= 0) goto L223
            long r5 = (long) r6
            goto L225
        L223:
            r5 = 4096(0x1000, double:2.0237E-320)
        L225:
            int r13 = r4.f28130g
            long r13 = (long) r13
            long r5 = r5 * r13
            int r13 = r4.f28131h
            long r13 = (long) r13
            long r5 = r5 * r13
            r13 = 8
            long r5 = r5 / r13
            r13 = 64
            long r13 = r13 + r5
            goto L214
        L234:
            int r28 = java.lang.Math.max(r10, r9)
            long r4 = r4.f28133j
            r22 = r2
            r20 = r4
            r24 = r7
            r16 = r11
            r17 = r12
            r15.<init>(r16, r17, r18, r20, r22, r24, r26, r28)
            r0.l = r15
            Z3.e$a r7 = r15.f28052a
            goto L257
        L24c:
            r29 = r5
            Z3.F$b r7 = new Z3.F$b
            long r2 = r4.b()
            r7.<init>(r2)
        L257:
            r1.b(r7)
            r1 = 5
            r0.f57106g = r1
            return r29
        L25e:
            r1 = r5
            r7.f28094f = r1
            java.lang.String r0 = "First frame does not start with sync code."
            z3.B r0 = p509z3.B.a(r4, r0)
            throw r0
        L268:
            r1 = r5
            Z3.v r2 = r0.f57108i
            r29 = r1
        L26d:
            if (r29 != 0) goto L389
            r3 = r31
            Z3.j r3 = (Z3.C2802j) r3
            r3.f28094f = r1
            C3.I r3 = new C3.I
            byte[] r4 = new byte[r7]
            r3.<init>(r4, r7)
            r5 = r31
            Z3.j r5 = (Z3.C2802j) r5
            r5.peekFully(r4, r1, r7, r1)
            boolean r4 = r3.f()
            int r11 = r3.g(r9)
            r12 = 24
            int r3 = r3.g(r12)
            int r3 = r3 + r7
            if (r11 != 0) goto L2a3
            r2 = 38
            byte[] r3 = new byte[r2]
            r5.readFully(r3, r1, r2, r1)
            Z3.v r1 = new Z3.v
            r1.<init>(r3, r7)
            r2 = r1
            goto L378
        L2a3:
            if (r2 == 0) goto L383
            if (r11 != r8) goto L2de
            C3.K r1 = new C3.K
            r1.<init>(r3)
            byte[] r11 = r1.f1638a
            r12 = 0
            r5.readFully(r11, r12, r3, r12)
            Z3.v$a r23 = Z3.t.a(r1)
            Z3.v r13 = new Z3.v
            long r11 = r2.f28133j
            z3.z r1 = r2.l
            int r14 = r2.f28124a
            int r15 = r2.f28125b
            int r3 = r2.f28126c
            int r5 = r2.f28127d
            int r9 = r2.f28128e
            int r8 = r2.f28130g
            int r2 = r2.f28131h
            r24 = r1
            r20 = r2
            r16 = r3
            r17 = r5
            r19 = r8
            r18 = r9
            r21 = r11
            r13.<init>(r14, r15, r16, r17, r18, r19, r20, r21, r23, r24)
            r2 = r13
            goto L378
        L2de:
            z3.z r1 = r2.l
            if (r11 != r7) goto L32b
            C3.K r8 = new C3.K
            r8.<init>(r3)
            byte[] r9 = r8.f1638a
            r12 = 0
            r5.readFully(r9, r12, r3, r12)
            r8.O(r7)
            Z3.P$a r3 = Z3.P.c(r8, r12, r12)
            java.lang.String[] r3 = r3.f28010a
            java.util.List r3 = java.util.Arrays.asList(r3)
            z3.z r3 = Z3.P.b(r3)
            if (r1 != 0) goto L303
        L300:
            r22 = r3
            goto L308
        L303:
            z3.z r3 = r1.b(r3)
            goto L300
        L308:
            Z3.v r11 = new Z3.v
            long r8 = r2.f28133j
            Z3.v$a r1 = r2.f28134k
            int r12 = r2.f28124a
            int r13 = r2.f28125b
            int r14 = r2.f28126c
            int r15 = r2.f28127d
            int r3 = r2.f28128e
            int r5 = r2.f28130g
            int r2 = r2.f28131h
            r21 = r1
            r18 = r2
            r16 = r3
            r17 = r5
            r19 = r8
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r21, r22)
        L329:
            r2 = r11
            goto L378
        L32b:
            if (r11 != r10) goto L374
            C3.K r8 = new C3.K
            r8.<init>(r3)
            byte[] r9 = r8.f1638a
            r12 = 0
            r5.readFully(r9, r12, r3, r12)
            r8.O(r7)
            l4.a r3 = p237l4.a.b(r8)
            Uf.l0 r3 = Uf.E.E(r3)
            z3.z r5 = new z3.z
            r5.<init>(r3)
            if (r1 != 0) goto L34d
        L34a:
            r22 = r5
            goto L352
        L34d:
            z3.z r5 = r1.b(r5)
            goto L34a
        L352:
            Z3.v r11 = new Z3.v
            long r8 = r2.f28133j
            Z3.v$a r1 = r2.f28134k
            int r12 = r2.f28124a
            int r13 = r2.f28125b
            int r14 = r2.f28126c
            int r15 = r2.f28127d
            int r3 = r2.f28128e
            int r5 = r2.f28130g
            int r2 = r2.f28131h
            r21 = r1
            r18 = r2
            r16 = r3
            r17 = r5
            r19 = r8
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r21, r22)
            goto L329
        L374:
            r12 = 0
            r5.h(r3, r12)
        L378:
            int r1 = C3.d0.f1720a
            r0.f57108i = r2
            r29 = r4
            r1 = 0
            r8 = 3
            r9 = 7
            goto L26d
        L383:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>()
            throw r0
        L389:
            Z3.v r1 = r0.f57108i
            r1.getClass()
            Z3.v r1 = r0.f57108i
            int r1 = r1.f28126c
            int r1 = java.lang.Math.max(r1, r10)
            r0.f57109j = r1
            Z3.v r1 = r0.f57108i
            z3.z r2 = r0.f57107h
            z3.r r1 = r1.c(r6, r2)
            Z3.M r2 = r0.f57105f
            z3.r$a r1 = r1.a()
            java.lang.String r3 = "audio/flac"
            java.lang.String r3 = p509z3.A.n(r3)
            r1.f86958m = r3
            J3.C1365w.a(r1, r2)
            Z3.M r1 = r0.f57105f
            Z3.v r2 = r0.f57108i
            long r2 = r2.b()
            r1.g(r2)
            r0.f57106g = r7
            r12 = 0
            return r12
        L3c0:
            r12 = r5
            C3.K r1 = new C3.K
            r1.<init>(r7)
            byte[] r2 = r1.f1638a
            r3 = r31
            Z3.j r3 = (Z3.C2802j) r3
            r3.readFully(r2, r12, r7, r12)
            long r1 = r1.C()
            r5 = 1716281667(0x664c6143, double:8.479558103E-315)
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 != 0) goto L3de
            r1 = 3
            r0.f57106g = r1
            return r12
        L3de:
            java.lang.String r0 = "Failed to read FLAC stream marker."
            z3.B r0 = p509z3.B.a(r4, r0)
            throw r0
        L3e5:
            r12 = r5
            int r2 = r6.length
            r3 = r31
            Z3.j r3 = (Z3.C2802j) r3
            r3.peekFully(r6, r12, r2, r12)
            r2 = r31
            Z3.j r2 = (Z3.C2802j) r2
            r2.f28094f = r12
            r0.f57106g = r1
            return r12
        L3f7:
            r12 = r5
            r1 = r31
            Z3.j r1 = (Z3.C2802j) r1
            r1.f28094f = r12
            r1 = r31
            Z3.j r1 = (Z3.C2802j) r1
            long r5 = r1.getPeekPosition()
            boolean r3 = r0.f57102c
            if (r3 != 0) goto L40c
            r3 = r4
            goto L40e
        L40c:
            G3.f r3 = p274n4.g.f65703c
        L40e:
            Z3.B r7 = new Z3.B
            r7.<init>()
            r12 = 0
            z3.z r3 = r7.a(r1, r3, r12)
            if (r3 == 0) goto L421
            z3.z$a[] r7 = r3.f87227a
            int r7 = r7.length
            if (r7 != 0) goto L420
            goto L421
        L420:
            r4 = r3
        L421:
            long r7 = r1.getPeekPosition()
            long r7 = r7 - r5
            int r3 = (int) r7
            r12 = 0
            r1.h(r3, r12)
            r0.f57107h = r4
            r0.f57106g = r2
            return r12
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
            r4 = 0
            if (r3 != 0) goto La
            r2.f57106g = r4
            goto L11
        La:
            e4.a r3 = r2.l
            if (r3 == 0) goto L11
            r3.c(r5)
        L11:
            int r3 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r3 != 0) goto L16
            goto L18
        L16:
            r0 = -1
        L18:
            r2.f57112n = r0
            r2.f57111m = r4
            C3.K r2 = r2.f57101b
            r2.K(r4)
            return
    }
}
