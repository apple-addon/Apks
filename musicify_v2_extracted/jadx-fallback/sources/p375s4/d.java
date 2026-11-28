package p375s4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements Z3.InterfaceC2806n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f75189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3.K f75190b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Z3.D.a f75191c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Z3.z f75192d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Z3.B f75193e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Z3.C2804l f75194f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Z3.InterfaceC2808p f75195g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Z3.M f75196h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Z3.M f75197i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f75198j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p509z3.z f75199k;
    public p509z3.z l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f75200m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f75201n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f75202o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f75203p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f75204q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public p375s4.f f75205r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f75206s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f75207t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f75208u;

    static {
            return
    }

    public d() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public d(int r3) {
            r2 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2.<init>(r0)
            return
    }

    public d(long r1) {
            r0 = this;
            r0.<init>()
            r0.f75189a = r1
            C3.K r1 = new C3.K
            r2 = 10
            r1.<init>(r2)
            r0.f75190b = r1
            Z3.D$a r1 = new Z3.D$a
            r1.<init>()
            r0.f75191c = r1
            Z3.z r1 = new Z3.z
            r1.<init>()
            r0.f75192d = r1
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0.f75200m = r1
            Z3.B r1 = new Z3.B
            r1.<init>()
            r0.f75193e = r1
            Z3.l r1 = new Z3.l
            r1.<init>()
            r0.f75194f = r1
            r0.f75197i = r1
            r1 = -1
            r0.f75203p = r1
            return
    }

    @Override // Z3.InterfaceC2806n
    public final void a(Z3.InterfaceC2808p r3) {
            r2 = this;
            r2.f75195g = r3
            r0 = 0
            r1 = 1
            Z3.M r3 = r3.track(r0, r1)
            r2.f75196h = r3
            r2.f75197i = r3
            Z3.p r2 = r2.f75195g
            r2.endTracks()
            return
    }

    @Override // Z3.InterfaceC2806n
    public final boolean b(Z3.InterfaceC2807o r2) throws java.io.IOException {
            r1 = this;
            r0 = 1
            Z3.j r2 = (Z3.C2802j) r2
            boolean r1 = r1.h(r2, r0)
            return r1
    }

    @Override // Z3.InterfaceC2806n
    public final int c(Z3.InterfaceC2807o r53, Z3.E r54) throws java.io.IOException {
            r52 = this;
            r0 = r52
            C3.K r2 = r0.f75190b
            Z3.D$a r4 = r0.f75191c
            r7 = 4
            r8 = 1
            Z3.M r9 = r0.f75196h
            r9.getClass()
            int r9 = C3.d0.f1720a
            int r9 = r0.f75198j
            r13 = 0
            if (r9 != 0) goto L26
            r9 = r53
            Z3.j r9 = (Z3.C2802j) r9     // Catch: java.io.EOFException -> L1c
            r0.h(r9, r13)     // Catch: java.io.EOFException -> L1c
            goto L26
        L1c:
            r8 = r4
            r54 = 0
            r11 = -1
            r13 = -1
            r22 = 1000000(0xf4240, double:4.940656E-318)
            goto L598
        L26:
            s4.f r9 = r0.f75205r
            r22 = 1000000(0xf4240, double:4.940656E-318)
            if (r9 != 0) goto L4b1
            C3.K r9 = new C3.K
            r54 = 0
            int r6 = r4.f27969c
            r9.<init>(r6)
            byte[] r6 = r9.f1638a
            r24 = 0
            int r11 = r4.f27969c
            r12 = r53
            Z3.j r12 = (Z3.C2802j) r12
            r12.peekFully(r6, r13, r11, r13)
            int r6 = r4.f27967a
            r6 = r6 & r8
            r11 = 21
            r12 = 36
            if (r6 == 0) goto L52
            int r6 = r4.f27971e
            if (r6 == r8) goto L59
            r11 = r12
            goto L59
        L52:
            int r6 = r4.f27971e
            if (r6 == r8) goto L57
            goto L59
        L57:
            r11 = 13
        L59:
            int r6 = r9.f1640c
            r16 = 0
            int r5 = r11 + 4
            r17 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r14 = 1447187017(0x56425249, float:5.3414667E13)
            r15 = 1231971951(0x496e666f, float:976486.94)
            r10 = 1483304551(0x58696e67, float:1.02664153E15)
            if (r6 < r5) goto L7b
            r9.N(r11)
            int r5 = r9.m()
            if (r5 == r10) goto L8d
            if (r5 != r15) goto L7b
            goto L8d
        L7b:
            int r5 = r9.f1640c
            r6 = 40
            if (r5 < r6) goto L8c
            r9.N(r12)
            int r5 = r9.m()
            if (r5 != r14) goto L8c
            r5 = r14
            goto L8d
        L8c:
            r5 = r13
        L8d:
            Z3.z r6 = r0.f75192d
            r19 = 1
            if (r5 == r15) goto La4
            if (r5 == r14) goto Lab
            if (r5 == r10) goto La4
            r3 = r53
            Z3.j r3 = (Z3.C2802j) r3
            r3.f28094f = r13
            r28 = r54
            r39 = r2
            r8 = r4
            goto L317
        La4:
            r39 = r2
            r8 = r4
            r26 = -1
            goto L18c
        Lab:
            r5 = r53
            Z3.j r5 = (Z3.C2802j) r5
            long r14 = r5.f28092d
            r10 = 6
            r9.O(r10)
            int r10 = r9.m()
            r26 = -1
            int r11 = r4.f27969c
            long r11 = (long) r11
            long r33 = r14 + r11
            long r10 = (long) r10
            long r10 = r33 + r10
            int r12 = r9.m()
            if (r12 > 0) goto Ld0
            r28 = r54
            r39 = r2
            r8 = r4
            goto L184
        Ld0:
            int r13 = r4.f27970d
            long r7 = (long) r12
            int r12 = r4.f27973g
            r39 = r4
            long r3 = (long) r12
            long r7 = r7 * r3
            long r7 = r7 - r19
            long r31 = C3.d0.T(r13, r7)
            int r3 = r9.H()
            int r4 = r9.H()
            int r7 = r9.H()
            r8 = 2
            r9.O(r8)
            r8 = r39
            int r12 = r8.f27969c
            long r12 = (long) r12
            long r14 = r14 + r12
            long[] r12 = new long[r3]
            long[] r13 = new long[r3]
            r29 = r12
            r12 = 0
        Lfc:
            if (r12 >= r3) goto L13c
            r39 = r2
            long r1 = (long) r12
            long r1 = r1 * r31
            r19 = r1
            long r1 = (long) r3
            long r1 = r19 / r1
            r29[r12] = r1
            r13[r12] = r14
            r1 = 1
            if (r7 == r1) goto L12a
            r1 = 2
            if (r7 == r1) goto L125
            r1 = 3
            if (r7 == r1) goto L120
            r1 = 4
            if (r7 == r1) goto L11b
            r28 = r54
            goto L184
        L11b:
            int r1 = r9.E()
            goto L12e
        L120:
            int r1 = r9.D()
            goto L12e
        L125:
            int r1 = r9.H()
            goto L12e
        L12a:
            int r1 = r9.A()
        L12e:
            long r1 = (long) r1
            r19 = r1
            long r1 = (long) r4
            long r1 = r1 * r19
            long r14 = r14 + r1
            r38 = 1
            int r12 = r12 + 1
            r2 = r39
            goto Lfc
        L13c:
            r39 = r2
            long r1 = r5.f28091c
            int r3 = (r1 > r26 ? 1 : (r1 == r26 ? 0 : -1))
            java.lang.String r4 = ", "
            if (r3 == 0) goto L15a
            int r3 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            if (r3 == 0) goto L15a
            java.lang.String r3 = "VBRI data size mismatch: "
            java.lang.StringBuilder r1 = H.C1151a.g(r1, r3, r4)
            r1.append(r10)
            java.lang.String r1 = r1.toString()
            C3.C1005x.g(r1)
        L15a:
            int r1 = (r10 > r14 ? 1 : (r10 == r14 ? 0 : -1))
            if (r1 == 0) goto L177
            java.lang.String r1 = "VBRI bytes and ToC mismatch (using max): "
            java.lang.StringBuilder r1 = H.C1151a.g(r10, r1, r4)
            r1.append(r14)
            java.lang.String r2 = "\nSeeking will be inaccurate."
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            C3.C1005x.g(r1)
            long r10 = java.lang.Math.max(r10, r14)
        L177:
            r35 = r10
            s4.g r28 = new s4.g
            int r1 = r8.f27972f
            r37 = r1
            r30 = r13
            r28.<init>(r29, r30, r31, r33, r35, r37)
        L184:
            int r1 = r8.f27969c
            r2 = 0
            r5.h(r1, r2)
            goto L317
        L18c:
            int r1 = r9.m()
            r38 = 1
            r2 = r1 & 1
            if (r2 == 0) goto L19d
            int r2 = r9.E()
        L19a:
            r28 = 2
            goto L19f
        L19d:
            r2 = -1
            goto L19a
        L19f:
            r3 = r1 & 2
            if (r3 == 0) goto L1a9
            long r3 = r9.C()
        L1a7:
            r7 = 4
            goto L1ac
        L1a9:
            r3 = r26
            goto L1a7
        L1ac:
            r11 = r1 & 4
            if (r11 != r7) goto L1c6
            r7 = 100
            long[] r11 = new long[r7]
            r12 = 0
        L1b5:
            if (r12 >= r7) goto L1c3
            int r13 = r9.A()
            long r13 = (long) r13
            r11[r12] = r13
            r38 = 1
            int r12 = r12 + 1
            goto L1b5
        L1c3:
            r49 = r11
            goto L1c8
        L1c6:
            r49 = r54
        L1c8:
            r1 = r1 & 8
            if (r1 == 0) goto L1d0
            r1 = 4
            r9.O(r1)
        L1d0:
            int r1 = r9.a()
            r7 = 24
            if (r1 < r7) goto L218
            r1 = 11
            r9.O(r1)
            int r1 = r9.m()
            float r1 = java.lang.Float.intBitsToFloat(r1)
            int r7 = r9.H()
            int r11 = r9.H()
            s4.e$a r7 = s4.e.a.a(r7)
            s4.e$a r11 = s4.e.a.a(r11)
            r12 = 0
            int r12 = (r1 > r12 ? 1 : (r1 == r12 ? 0 : -1))
            if (r12 > 0) goto L202
            if (r7 != 0) goto L202
            if (r11 != 0) goto L202
            r12 = r54
        L200:
            r1 = 2
            goto L208
        L202:
            s4.e r12 = new s4.e
            r12.<init>(r1, r7, r11)
            goto L200
        L208:
            r9.O(r1)
            int r1 = r9.D()
            r7 = 16773120(0xfff000, float:2.3504147E-38)
            r7 = r7 & r1
            int r7 = r7 >> 12
            r1 = r1 & 4095(0xfff, float:5.738E-42)
            goto L21c
        L218:
            r12 = r54
            r1 = -1
            r7 = -1
        L21c:
            long r13 = (long) r2
            int r2 = r8.f27969c
            int r9 = r8.f27970d
            int r11 = r8.f27972f
            int r15 = r8.f27973g
            int r10 = r6.f28140a
            r46 = r11
            r11 = -1
            if (r10 == r11) goto L231
            int r10 = r6.f28141b
            if (r10 == r11) goto L231
            goto L239
        L231:
            if (r7 == r11) goto L239
            if (r1 == r11) goto L239
            r6.f28140a = r7
            r6.f28141b = r1
        L239:
            if (r12 == 0) goto L246
            z3.z r1 = new z3.z
            r7 = 1
            z3.z$a[] r10 = new z3.z.a[r7]
            r10[r16] = r12
            r1.<init>(r10)
            goto L248
        L246:
            r1 = r54
        L248:
            r0.l = r1
            r1 = r53
            Z3.j r1 = (Z3.C2802j) r1
            long r10 = r1.f28092d
            r7 = 0
            r1.h(r2, r7)
            r43 = r2
            long r1 = r1.f28091c
            r7 = 1483304551(0x58696e67, float:1.02664153E15)
            if (r5 != r7) goto L2b6
            int r5 = (r13 > r26 ? 1 : (r13 == r26 ? 0 : -1))
            if (r5 == 0) goto L265
            int r5 = (r13 > r24 ? 1 : (r13 == r24 ? 0 : -1))
            if (r5 != 0) goto L268
        L265:
            r28 = r1
            goto L275
        L268:
            r28 = r1
            long r1 = (long) r15
            long r13 = r13 * r1
            long r13 = r13 - r19
            long r1 = C3.d0.T(r9, r13)
            r44 = r1
            goto L277
        L275:
            r44 = r17
        L277:
            int r1 = (r44 > r17 ? 1 : (r44 == r17 ? 0 : -1))
            if (r1 != 0) goto L27f
        L27b:
            r28 = r54
            goto L317
        L27f:
            int r1 = (r3 > r26 ? 1 : (r3 == r26 ? 0 : -1))
            if (r1 == 0) goto L2aa
            int r1 = (r28 > r26 ? 1 : (r28 == r26 ? 0 : -1))
            if (r1 == 0) goto L2aa
            long r1 = r10 + r3
            int r1 = (r1 > r28 ? 1 : (r1 == r28 ? 0 : -1))
            if (r1 == 0) goto L2aa
            long r1 = r28 - r10
            java.lang.String r5 = "Data size mismatch between stream ("
            java.lang.String r7 = ") and Xing frame ("
            java.lang.StringBuilder r5 = H.C1151a.g(r1, r5, r7)
            r5.append(r3)
            java.lang.String r7 = "), using smaller value."
            r5.append(r7)
            java.lang.String r5 = r5.toString()
            C3.C1005x.f(r5)
            long r3 = java.lang.Math.min(r3, r1)
        L2aa:
            r47 = r3
            s4.h r40 = new s4.h
            r41 = r10
            r40.<init>(r41, r43, r44, r46, r47, r49)
            r28 = r40
            goto L317
        L2b6:
            r28 = r1
            r41 = r10
            r1 = r43
            int r2 = (r13 > r26 ? 1 : (r13 == r26 ? 0 : -1))
            if (r2 == 0) goto L2d0
            int r2 = (r13 > r24 ? 1 : (r13 == r24 ? 0 : -1))
            if (r2 != 0) goto L2c5
            goto L2d0
        L2c5:
            long r10 = (long) r15
            long r10 = r10 * r13
            long r10 = r10 - r19
            long r9 = C3.d0.T(r9, r10)
            r34 = r9
            goto L2d2
        L2d0:
            r34 = r17
        L2d2:
            int r2 = (r34 > r17 ? 1 : (r34 == r17 ? 0 : -1))
            if (r2 != 0) goto L2d7
            goto L27b
        L2d7:
            int r2 = (r3 > r26 ? 1 : (r3 == r26 ? 0 : -1))
            if (r2 == 0) goto L2e4
            long r9 = r41 + r3
            long r11 = (long) r1
            long r3 = r3 - r11
            r44 = r9
        L2e1:
            r30 = r3
            goto L2f0
        L2e4:
            int r2 = (r28 > r26 ? 1 : (r28 == r26 ? 0 : -1))
            if (r2 == 0) goto L27b
            long r2 = r28 - r41
            long r4 = (long) r1
            long r3 = r2 - r4
            r44 = r28
            goto L2e1
        L2f0:
            java.math.RoundingMode r36 = java.math.RoundingMode.HALF_UP
            r32 = 8000000(0x7a1200, double:3.952525E-317)
            long r2 = C3.d0.V(r30, r32, r34, r36)
            r4 = r30
            r7 = r36
            int r48 = Yf.b.i1(r2)
            long r2 = Wf.c.b(r4, r13, r7)
            int r49 = Yf.b.i1(r2)
            s4.a r43 = new s4.a
            long r1 = (long) r1
            long r46 = r41 + r1
            r51 = 1
            r50 = 0
            r43.<init>(r44, r46, r48, r49, r50, r51)
            r28 = r43
        L317:
            z3.z r1 = r0.f75199k
            r2 = r53
            Z3.j r2 = (Z3.C2802j) r2
            long r3 = r2.f28092d
            if (r1 != 0) goto L325
        L321:
            r1 = r54
            goto L3eb
        L325:
            Tf.l r5 = Tf.l.ALWAYS_TRUE
            r5.getClass()
            java.lang.Class<n4.k> r7 = p274n4.k.class
            z3.z$a[] r9 = r1.f87227a
            int r10 = r9.length
            r11 = r16
        L331:
            if (r11 >= r10) goto L356
            r12 = r9[r11]
            java.lang.Class r13 = r12.getClass()
            boolean r13 = r7.isAssignableFrom(r13)
            if (r13 == 0) goto L34c
            java.lang.Object r12 = r7.cast(r12)
            z3.z$a r12 = (z3.z.a) r12
            boolean r13 = r5.apply(r12)
            if (r13 == 0) goto L34c
            goto L34e
        L34c:
            r12 = r54
        L34e:
            if (r12 == 0) goto L351
            goto L358
        L351:
            r38 = 1
            int r11 = r11 + 1
            goto L331
        L356:
            r12 = r54
        L358:
            n4.k r12 = (p274n4.k) r12
            if (r12 != 0) goto L35d
            goto L321
        L35d:
            z3.z$a[] r1 = r1.f87227a
            int r5 = r1.length
            r7 = 0
        L361:
            if (r7 >= r5) goto L38f
            r9 = r1[r7]
            java.lang.Class r10 = r9.getClass()
            java.lang.Class<n4.m> r11 = p274n4.m.class
            boolean r10 = r11.isAssignableFrom(r10)
            if (r10 == 0) goto L385
            java.lang.Object r9 = r11.cast(r9)
            z3.z$a r9 = (z3.z.a) r9
            r10 = r9
            n4.m r10 = (p274n4.m) r10
            java.lang.String r10 = r10.f65708a
            java.lang.String r11 = "TLEN"
            boolean r10 = r10.equals(r11)
            if (r10 == 0) goto L385
            goto L387
        L385:
            r9 = r54
        L387:
            if (r9 == 0) goto L38a
            goto L391
        L38a:
            r38 = 1
            int r7 = r7 + 1
            goto L361
        L38f:
            r9 = r54
        L391:
            n4.m r9 = (p274n4.m) r9
            if (r9 != 0) goto L399
            r9 = r17
            r7 = 0
            goto L3aa
        L399:
            Uf.E<java.lang.String> r1 = r9.f65721c
            r7 = 0
            java.lang.Object r1 = r1.get(r7)
            java.lang.String r1 = (java.lang.String) r1
            long r9 = java.lang.Long.parseLong(r1)
            long r9 = C3.d0.N(r9)
        L3aa:
            int[] r1 = r12.f65716e
            int r5 = r1.length
            r38 = 1
            int r11 = r5 + 1
            long[] r13 = new long[r11]
            long[] r11 = new long[r11]
            r13[r7] = r3
            r11[r7] = r24
            r19 = r24
            r14 = r38
        L3bd:
            if (r14 > r5) goto L3e6
            int r15 = r14 + (-1)
            r21 = r1[r15]
            int r7 = r12.f65714c
            int r7 = r7 + r21
            r29 = r3
            long r3 = (long) r7
            long r3 = r29 + r3
            int[] r7 = r12.f65717f
            r7 = r7[r15]
            int r15 = r12.f65715d
            int r15 = r15 + r7
            r29 = r3
            long r3 = (long) r15
            long r19 = r19 + r3
            r13[r14] = r29
            r11[r14] = r19
            r38 = 1
            int r14 = r14 + 1
            r3 = r29
            r7 = 0
            r38 = 1
            goto L3bd
        L3e6:
            s4.c r1 = new s4.c
            r1.<init>(r9, r13, r11)
        L3eb:
            boolean r3 = r0.f75206s
            if (r3 == 0) goto L3fb
            s4.f$a r1 = new s4.f$a
            r3 = r17
            r1.<init>(r3)
            r13 = r1
            r1 = r39
            r7 = 0
            goto L453
        L3fb:
            r3 = r17
            if (r1 == 0) goto L402
            r28 = r1
            goto L407
        L402:
            if (r28 == 0) goto L405
            goto L407
        L405:
            r28 = r54
        L407:
            r1 = r39
            if (r28 != 0) goto L437
            byte[] r5 = r1.f1638a
            r9 = r16
            r7 = 4
            r2.peekFully(r5, r9, r7, r9)
            r1.N(r9)
            int r5 = r1.m()
            r8.a(r5)
            s4.a r13 = new s4.a
            long r9 = r2.f28092d
            int r5 = r8.f27972f
            int r7 = r8.f27969c
            r21 = 1
            long r14 = r2.f28091c
            r18 = r5
            r19 = r7
            r16 = r9
            r20 = 0
            r13.<init>(r14, r16, r18, r19, r20, r21)
            r7 = r20
            goto L43a
        L437:
            r7 = 0
            r13 = r28
        L43a:
            boolean r5 = r13.isSeekable()
            if (r5 != 0) goto L442
            boolean r5 = r13 instanceof p375s4.a
        L442:
            boolean r5 = r13.isSeekable()
            if (r5 != 0) goto L44a
            boolean r5 = r13 instanceof p375s4.a
        L44a:
            Z3.M r5 = r0.f75196h
            long r9 = r13.getDurationUs()
            r5.g(r9)
        L453:
            r0.f75205r = r13
            Z3.p r5 = r0.f75195g
            r5.b(r13)
            z3.z r5 = r0.f75199k
            if (r5 == 0) goto L467
            z3.z r9 = r0.l
            if (r9 == 0) goto L469
            z3.z r5 = r5.b(r9)
            goto L469
        L467:
            z3.z r5 = r0.l
        L469:
            z3.r$a r9 = new z3.r$a
            r9.<init>()
            java.lang.String r10 = "audio/mpeg"
            java.lang.String r10 = p509z3.A.n(r10)
            r9.f86958m = r10
            java.lang.String r10 = r8.f27968b
            java.lang.String r10 = p509z3.A.n(r10)
            r9.f86959n = r10
            r10 = 4096(0x1000, float:5.74E-42)
            r9.f86960o = r10
            int r10 = r8.f27971e
            r9.f86931F = r10
            int r10 = r8.f27970d
            r9.f86932G = r10
            int r10 = r6.f28140a
            r9.f86934I = r10
            int r6 = r6.f28141b
            r9.f86935J = r6
            r9.f86957k = r5
            s4.f r5 = r0.f75205r
            int r5 = r5.b()
            r6 = -2147483647(0xffffffff80000001, float:-1.4E-45)
            if (r5 == r6) goto L4a7
            s4.f r5 = r0.f75205r
            int r5 = r5.b()
            r9.f86954h = r5
        L4a7:
            Z3.M r5 = r0.f75197i
            J3.C1365w.a(r9, r5)
            long r5 = r2.f28092d
            r0.f75202o = r5
            goto L4d6
        L4b1:
            r1 = r2
            r8 = r4
            r7 = r13
            r54 = 0
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r24 = 0
            long r5 = r0.f75202o
            int r2 = (r5 > r24 ? 1 : (r5 == r24 ? 0 : -1))
            if (r2 == 0) goto L4d6
            r2 = r53
            Z3.j r2 = (Z3.C2802j) r2
            long r9 = r2.f28092d
            int r2 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r2 >= 0) goto L4d6
            long r5 = r5 - r9
            int r2 = (int) r5
            r5 = r53
            Z3.j r5 = (Z3.C2802j) r5
            r5.h(r2, r7)
        L4d6:
            int r2 = r0.f75204q
            if (r2 != 0) goto L543
            r2 = r53
            Z3.j r2 = (Z3.C2802j) r2
            r2.f28094f = r7
            r2 = r53
            Z3.j r2 = (Z3.C2802j) r2
            boolean r5 = r0.g(r2)
            if (r5 == 0) goto L4ec
            goto L56c
        L4ec:
            r1.N(r7)
            int r1 = r1.m()
            int r5 = r0.f75198j
            long r5 = (long) r5
            r9 = -128000(0xfffffffffffe0c00, float:NaN)
            r9 = r9 & r1
            long r9 = (long) r9
            r11 = -128000(0xfffffffffffe0c00, double:NaN)
            long r5 = r5 & r11
            int r5 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r5 != 0) goto L50a
            int r5 = Z3.D.a(r1)
            r11 = -1
            if (r5 != r11) goto L50c
        L50a:
            r1 = 1
            goto L557
        L50c:
            r8.a(r1)
            long r5 = r0.f75200m
            int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r1 != 0) goto L533
            s4.f r1 = r0.f75205r
            long r5 = r2.f28092d
            long r5 = r1.getTimeUs(r5)
            r0.f75200m = r5
            long r5 = r0.f75189a
            int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r1 == 0) goto L533
            s4.f r1 = r0.f75205r
            r3 = r24
            long r3 = r1.getTimeUs(r3)
            long r9 = r0.f75200m
            long r5 = r5 - r3
            long r5 = r5 + r9
            r0.f75200m = r5
        L533:
            int r1 = r8.f27969c
            r0.f75204q = r1
            long r2 = r2.f28092d
            long r4 = (long) r1
            long r2 = r2 + r4
            r0.f75203p = r2
            s4.f r1 = r0.f75205r
            boolean r2 = r1 instanceof p375s4.b
            if (r2 != 0) goto L545
        L543:
            r1 = 1
            goto L55f
        L545:
            s4.b r1 = (p375s4.b) r1
            long r2 = r0.f75201n
            int r0 = r8.f27973g
            long r4 = (long) r0
            long r2 = r2 + r4
            long r2 = r2 * r22
            int r0 = r8.f27970d
            long r4 = (long) r0
            long r2 = r2 / r4
            r1.getClass()
            throw r54
        L557:
            r2.h(r1, r7)
            r0.f75198j = r7
        L55c:
            r13 = r7
            r11 = -1
            goto L598
        L55f:
            Z3.M r2 = r0.f75197i
            int r3 = r0.f75204q
            r4 = r53
            int r1 = r2.a(r4, r3, r1)
            r11 = -1
            if (r1 != r11) goto L56f
        L56c:
            r11 = -1
            r13 = -1
            goto L598
        L56f:
            int r2 = r0.f75204q
            int r2 = r2 - r1
            r0.f75204q = r2
            if (r2 <= 0) goto L577
            goto L55c
        L577:
            Z3.M r9 = r0.f75197i
            long r1 = r0.f75201n
            long r3 = r0.f75200m
            long r1 = r1 * r22
            int r5 = r8.f27970d
            long r5 = (long) r5
            long r1 = r1 / r5
            long r10 = r1 + r3
            int r13 = r8.f27969c
            r14 = 0
            r15 = 0
            r12 = 1
            r9.e(r10, r12, r13, r14, r15)
            long r1 = r0.f75201n
            int r3 = r8.f27973g
            long r3 = (long) r3
            long r1 = r1 + r3
            r0.f75201n = r1
            r0.f75204q = r7
            goto L55c
        L598:
            if (r13 != r11) goto L5bc
            s4.f r1 = r0.f75205r
            boolean r2 = r1 instanceof p375s4.b
            if (r2 == 0) goto L5bc
            long r2 = r0.f75201n
            long r4 = r0.f75200m
            long r2 = r2 * r22
            int r6 = r8.f27970d
            long r6 = (long) r6
            long r2 = r2 / r6
            long r2 = r2 + r4
            long r4 = r1.getDurationUs()
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 != 0) goto L5b4
            goto L5bc
        L5b4:
            s4.f r0 = r0.f75205r
            s4.b r0 = (p375s4.b) r0
            r0.getClass()
            throw r54
        L5bc:
            return r13
    }

    public final void f() {
            r10 = this;
            s4.f r0 = r10.f75205r
            boolean r1 = r0 instanceof p375s4.a
            if (r1 == 0) goto L4e
            Z3.i r0 = (Z3.C2801i) r0
            boolean r0 = r0.isSeekable()
            if (r0 == 0) goto L4e
            long r0 = r10.f75203p
            r2 = -1
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L4e
            s4.f r2 = r10.f75205r
            long r2 = r2.getDataEndPosition()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L4e
            s4.f r0 = r10.f75205r
            s4.a r0 = (p375s4.a) r0
            long r2 = r10.f75203p
            s4.a r1 = new s4.a
            boolean r8 = r0.l
            long r4 = r0.f75182i
            r9 = 0
            int r6 = r0.f75183j
            int r7 = r0.f75184k
            r1.<init>(r2, r4, r6, r7, r8, r9)
            r10.f75205r = r1
            Z3.p r0 = r10.f75195g
            r0.getClass()
            s4.f r1 = r10.f75205r
            r0.b(r1)
            Z3.M r0 = r10.f75196h
            r0.getClass()
            s4.f r10 = r10.f75205r
            long r1 = r10.getDurationUs()
            r0.g(r1)
        L4e:
            return
    }

    public final boolean g(Z3.C2802j r9) throws java.io.IOException {
            r8 = this;
            s4.f r0 = r8.f75205r
            r1 = 1
            if (r0 == 0) goto L1b
            long r2 = r0.getDataEndPosition()
            r4 = -1
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L1b
            long r4 = r9.getPeekPosition()
            r6 = 4
            long r2 = r2 - r6
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 <= 0) goto L1b
            goto L27
        L1b:
            C3.K r8 = r8.f75190b     // Catch: java.io.EOFException -> L27
            byte[] r8 = r8.f1638a     // Catch: java.io.EOFException -> L27
            r0 = 0
            r2 = 4
            boolean r8 = r9.peekFully(r8, r0, r2, r1)     // Catch: java.io.EOFException -> L27
            r8 = r8 ^ r1
            return r8
        L27:
            return r1
    }

    public final boolean h(Z3.C2802j r17, boolean r18) throws java.io.IOException {
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = 0
            r1.f28094f = r2
            long r3 = r1.f28092d
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            r4 = 131072(0x20000, float:1.83671E-40)
            if (r3 != 0) goto L2f
            Z3.B r3 = r0.f75193e
            r5 = 0
            z3.z r3 = r3.a(r1, r5, r4)
            r0.f75199k = r3
            if (r3 == 0) goto L21
            Z3.z r5 = r0.f75192d
            r5.b(r3)
        L21:
            long r5 = r1.getPeekPosition()
            int r3 = (int) r5
            if (r18 != 0) goto L2b
            r1.h(r3, r2)
        L2b:
            r5 = r2
        L2c:
            r6 = r5
            r7 = r6
            goto L32
        L2f:
            r3 = r2
            r5 = r3
            goto L2c
        L32:
            boolean r8 = r16.g(r17)
            r9 = 1
            if (r8 == 0) goto L45
            if (r6 <= 0) goto L3c
            goto L94
        L3c:
            r0.f()
            java.io.EOFException r0 = new java.io.EOFException
            r0.<init>()
            throw r0
        L45:
            C3.K r8 = r0.f75190b
            r8.N(r2)
            int r8 = r8.m()
            if (r5 == 0) goto L5e
            long r10 = (long) r5
            r12 = -128000(0xfffffffffffe0c00, float:NaN)
            r12 = r12 & r8
            long r12 = (long) r12
            r14 = -128000(0xfffffffffffe0c00, double:NaN)
            long r10 = r10 & r14
            int r10 = (r12 > r10 ? 1 : (r12 == r10 ? 0 : -1))
            if (r10 != 0) goto L65
        L5e:
            int r10 = Z3.D.a(r8)
            r11 = -1
            if (r10 != r11) goto L86
        L65:
            int r5 = r7 + 1
            if (r7 != r4) goto L75
            if (r18 == 0) goto L6c
            return r2
        L6c:
            r0.f()
            java.io.EOFException r0 = new java.io.EOFException
            r0.<init>()
            throw r0
        L75:
            if (r18 == 0) goto L7f
            r1.f28094f = r2
            int r6 = r3 + r5
            r1.c(r6, r2)
            goto L82
        L7f:
            r1.h(r9, r2)
        L82:
            r6 = r2
            r7 = r5
            r5 = r6
            goto L32
        L86:
            int r6 = r6 + 1
            if (r6 != r9) goto L91
            Z3.D$a r5 = r0.f75191c
            r5.a(r8)
            r5 = r8
            goto La0
        L91:
            r8 = 4
            if (r6 != r8) goto La0
        L94:
            if (r18 == 0) goto L9b
            int r3 = r3 + r7
            r1.h(r3, r2)
            goto L9d
        L9b:
            r1.f28094f = r2
        L9d:
            r0.f75198j = r5
            return r9
        La0:
            int r10 = r10 + (-4)
            r1.c(r10, r2)
            goto L32
    }

    @Override // Z3.InterfaceC2806n
    public final void release() {
            r0 = this;
            return
    }

    @Override // Z3.InterfaceC2806n
    public final void seek(long r3, long r5) {
            r2 = this;
            r3 = 0
            r2.f75198j = r3
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2.f75200m = r0
            r0 = 0
            r2.f75201n = r0
            r2.f75204q = r3
            r3 = -1
            r2.f75203p = r3
            r2.f75208u = r5
            s4.f r2 = r2.f75205r
            boolean r3 = r2 instanceof p375s4.b
            if (r3 != 0) goto L1d
            return
        L1d:
            s4.b r2 = (p375s4.b) r2
            r2.getClass()
            r2 = 0
            throw r2
    }
}
