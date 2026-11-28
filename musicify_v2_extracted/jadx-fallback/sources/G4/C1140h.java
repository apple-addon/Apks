package G4;

/* JADX INFO: renamed from: G4.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1140h implements G4.InterfaceC1144l {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final byte[] f4759x = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f4760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3.I f4761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3.K f4762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f4763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4764e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.String f4765f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.lang.String f4766g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Z3.M f4767h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Z3.M f4768i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4769j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4770k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f4771m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4772n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f4773o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f4774p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f4775q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f4776r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f4777s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f4778t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f4779u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Z3.M f4780v;
    public long w;

    static {
            r0 = 3
            byte[] r0 = new byte[r0]
            r0 = {x000a: FILL_ARRAY_DATA , data: [73, 68, 51} // fill-array
            G4.C1140h.f4759x = r0
            return
    }

    public C1140h(java.lang.String r4, java.lang.String r5, int r6, boolean r7) {
            r3 = this;
            r3.<init>()
            C3.I r0 = new C3.I
            r1 = 7
            byte[] r2 = new byte[r1]
            r0.<init>(r2, r1)
            r3.f4761b = r0
            C3.K r0 = new C3.K
            byte[] r1 = G4.C1140h.f4759x
            r2 = 10
            byte[] r1 = java.util.Arrays.copyOf(r1, r2)
            r0.<init>(r1)
            r3.f4762c = r0
            r0 = -1
            r3.f4773o = r0
            r3.f4774p = r0
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r3.f4777s = r0
            r3.f4779u = r0
            r3.f4760a = r7
            r3.f4763d = r4
            r3.f4764e = r6
            r3.f4765f = r5
            r4 = 0
            r3.f4769j = r4
            r3.f4770k = r4
            r4 = 256(0x100, float:3.59E-43)
            r3.l = r4
            return
    }

    @Override // G4.InterfaceC1144l
    public final void b(C3.K r24) throws p509z3.B {
            r23 = this;
            r0 = r23
            r1 = r24
            r2 = 0
            r3 = -1
            r5 = 2
            r6 = 1
            Z3.M r7 = r0.f4767h
            r7.getClass()
            int r7 = C3.d0.f1720a
        Lf:
            int r7 = r1.a()
            if (r7 <= 0) goto L34d
            int r7 = r0.f4769j
            C3.I r8 = r0.f4761b
            r9 = 256(0x100, float:3.59E-43)
            r10 = 4
            r11 = 3
            r12 = 13
            C3.K r13 = r0.f4762c
            if (r7 == 0) goto L1d0
            if (r7 == r6) goto L193
            r14 = 10
            if (r7 == r5) goto L159
            if (r7 == r11) goto L7a
            if (r7 != r10) goto L74
            int r7 = r1.a()
            int r8 = r0.f4778t
            int r10 = r0.f4770k
            int r8 = r8 - r10
            int r7 = java.lang.Math.min(r7, r8)
            Z3.M r8 = r0.f4780v
            r8.b(r7, r1)
            int r8 = r0.f4770k
            int r8 = r8 + r7
            r0.f4770k = r8
            int r7 = r0.f4778t
            if (r8 != r7) goto Lf
            long r7 = r0.f4779u
            r10 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r7 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r7 == 0) goto L55
            r7 = r6
            goto L56
        L55:
            r7 = r2
        L56:
            F3.m.y(r7)
            Z3.M r10 = r0.f4780v
            long r11 = r0.f4779u
            int r14 = r0.f4778t
            r13 = 1
            r15 = 0
            r16 = 0
            r10.e(r11, r13, r14, r15, r16)
            long r7 = r0.f4779u
            long r10 = r0.w
            long r7 = r7 + r10
            r0.f4779u = r7
            r0.f4769j = r2
            r0.f4770k = r2
            r0.l = r9
            goto Lf
        L74:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        L7a:
            boolean r7 = r0.f4771m
            r9 = 5
            if (r7 == 0) goto L81
            r7 = 7
            goto L82
        L81:
            r7 = r9
        L82:
            byte[] r13 = r8.f1630a
            int r15 = r1.a()
            r16 = 7
            int r4 = r0.f4770k
            int r4 = r7 - r4
            int r4 = java.lang.Math.min(r15, r4)
            int r15 = r0.f4770k
            r1.k(r13, r15, r4)
            int r13 = r0.f4770k
            int r13 = r13 + r4
            r0.f4770k = r13
            if (r13 != r7) goto Lf
            r8.m(r2)
            boolean r4 = r0.f4776r
            if (r4 != 0) goto L137
            int r4 = r8.g(r5)
            int r4 = r4 + r6
            if (r4 == r5) goto Lc3
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r13 = "Detected audio object type: "
            r7.<init>(r13)
            r7.append(r4)
            java.lang.String r4 = ", but assuming AAC LC."
            r7.append(r4)
            java.lang.String r4 = r7.toString()
            C3.C1005x.g(r4)
            r4 = r5
        Lc3:
            r8.o(r9)
            int r7 = r8.g(r11)
            int r9 = r0.f4774p
            int r4 = r4 << r11
            r4 = r4 & 248(0xf8, float:3.48E-43)
            int r13 = r9 >> 1
            r13 = r13 & 7
            r4 = r4 | r13
            byte r4 = (byte) r4
            int r9 = r9 << 7
            r9 = r9 & 128(0x80, float:1.8E-43)
            int r7 = r7 << r11
            r7 = r7 & 120(0x78, float:1.68E-43)
            r7 = r7 | r9
            byte r7 = (byte) r7
            byte[] r9 = new byte[r5]
            r9[r2] = r4
            r9[r6] = r7
            C3.I r4 = new C3.I
            r4.<init>(r9, r5)
            Z3.a$a r4 = Z3.C2793a.b(r4, r2)
            z3.r$a r7 = new z3.r$a
            r7.<init>()
            java.lang.String r11 = r0.f4766g
            r7.f86947a = r11
            java.lang.String r11 = r0.f4765f
            java.lang.String r11 = p509z3.A.n(r11)
            r7.f86958m = r11
            java.lang.String r11 = "audio/mp4a-latm"
            java.lang.String r11 = p509z3.A.n(r11)
            r7.f86959n = r11
            java.lang.String r11 = r4.f28023c
            r7.f86956j = r11
            int r11 = r4.f28022b
            r7.f86931F = r11
            int r4 = r4.f28021a
            r7.f86932G = r4
            java.util.List r4 = java.util.Collections.singletonList(r9)
            r7.f86962q = r4
            java.lang.String r4 = r0.f4763d
            r7.f86950d = r4
            int r4 = r0.f4764e
            r7.f86952f = r4
            z3.r r4 = new z3.r
            r4.<init>(r7)
            int r7 = r4.f86886H
            long r13 = (long) r7
            r17 = 1024000000(0x3d090000, double:5.059232213E-315)
            long r13 = r17 / r13
            r0.f4777s = r13
            Z3.M r7 = r0.f4767h
            r7.f(r4)
            r0.f4776r = r6
            goto L13a
        L137:
            r8.o(r14)
        L13a:
            r8.o(r10)
            int r4 = r8.g(r12)
            int r7 = r4 + (-7)
            boolean r8 = r0.f4771m
            if (r8 == 0) goto L149
            int r7 = r4 + (-9)
        L149:
            Z3.M r4 = r0.f4767h
            long r8 = r0.f4777s
            r0.f4769j = r10
            r0.f4770k = r2
            r0.f4780v = r4
            r0.w = r8
            r0.f4778t = r7
            goto Lf
        L159:
            r16 = 7
            byte[] r4 = r13.f1638a
            int r7 = r1.a()
            int r8 = r0.f4770k
            int r8 = 10 - r8
            int r7 = java.lang.Math.min(r7, r8)
            int r8 = r0.f4770k
            r1.k(r4, r8, r7)
            int r4 = r0.f4770k
            int r4 = r4 + r7
            r0.f4770k = r4
            if (r4 != r14) goto Lf
            Z3.M r4 = r0.f4768i
            r4.b(r14, r13)
            r4 = 6
            r13.N(r4)
            Z3.M r4 = r0.f4768i
            int r7 = r13.z()
            int r7 = r7 + r14
            r0.f4769j = r10
            r0.f4770k = r14
            r0.f4780v = r4
            r8 = 0
            r0.w = r8
            r0.f4778t = r7
            goto Lf
        L193:
            r16 = 7
            int r4 = r1.a()
            if (r4 != 0) goto L19d
            goto Lf
        L19d:
            byte[] r4 = r8.f1630a
            byte[] r7 = r1.f1638a
            int r12 = r1.f1639b
            r7 = r7[r12]
            r4[r2] = r7
            r8.m(r5)
            int r4 = r8.g(r10)
            int r7 = r0.f4774p
            if (r7 == r3) goto L1be
            if (r4 == r7) goto L1be
            r0.f4772n = r2
            r0.f4769j = r2
            r0.f4770k = r2
            r0.l = r9
            goto Lf
        L1be:
            boolean r7 = r0.f4772n
            if (r7 != 0) goto L1ca
            r0.f4772n = r6
            int r7 = r0.f4775q
            r0.f4773o = r7
            r0.f4774p = r4
        L1ca:
            r0.f4769j = r11
            r0.f4770k = r2
            goto Lf
        L1d0:
            r16 = 7
            byte[] r4 = r1.f1638a
            int r7 = r1.f1639b
            int r14 = r1.f1640c
        L1d8:
            if (r7 >= r14) goto L342
            int r15 = r7 + 1
            r9 = r4[r7]
            r18 = r11
            r11 = r9 & 255(0xff, float:3.57E-43)
            int r12 = r0.l
            r5 = 512(0x200, float:7.17E-43)
            if (r12 != r5) goto L2e4
            byte r12 = (byte) r11
            r12 = r12 & 255(0xff, float:3.57E-43)
            r20 = 65280(0xff00, float:9.1477E-41)
            r12 = r20 | r12
            r21 = 65526(0xfff6, float:9.1821E-41)
            r12 = r12 & r21
            r5 = 65520(0xfff0, float:9.1813E-41)
            if (r12 != r5) goto L2e4
            boolean r12 = r0.f4772n
            if (r12 != 0) goto L2b5
            int r12 = r7 + (-1)
            r1.N(r7)
            byte[] r5 = r8.f1630a
            int r3 = r1.a()
            if (r3 >= r6) goto L210
            r22 = r6
        L20d:
            r2 = -1
            goto L2b2
        L210:
            r1.k(r5, r2, r6)
            r8.m(r10)
            int r3 = r8.g(r6)
            int r5 = r0.f4773o
            r10 = -1
            if (r5 == r10) goto L226
            if (r3 == r5) goto L226
            r22 = r6
            r2 = r10
            goto L2b2
        L226:
            int r5 = r0.f4774p
            if (r5 == r10) goto L24e
            byte[] r5 = r8.f1630a
            int r10 = r1.a()
            if (r10 >= r6) goto L237
            r22 = r6
        L234:
            r2 = -1
            goto L2b8
        L237:
            r1.k(r5, r2, r6)
            r5 = 2
            r8.m(r5)
            r5 = 4
            int r10 = r8.g(r5)
            r22 = r6
            int r6 = r0.f4774p
            if (r10 == r6) goto L24a
        L249:
            goto L20d
        L24a:
            r1.N(r15)
            goto L251
        L24e:
            r22 = r6
            r5 = 4
        L251:
            byte[] r6 = r8.f1630a
            int r10 = r1.a()
            if (r10 >= r5) goto L25a
        L259:
            goto L234
        L25a:
            r1.k(r6, r2, r5)
            r6 = 14
            r8.m(r6)
            r6 = 13
            int r10 = r8.g(r6)
            r5 = r16
            if (r10 >= r5) goto L26d
            goto L249
        L26d:
            byte[] r5 = r1.f1638a
            int r6 = r1.f1640c
            int r12 = r12 + r10
            if (r12 < r6) goto L275
            goto L259
        L275:
            r10 = r5[r12]
            r2 = -1
            if (r10 != r2) goto L293
            int r12 = r12 + 1
            if (r12 != r6) goto L27f
            goto L2b8
        L27f:
            r5 = r5[r12]
            r6 = r5 & 255(0xff, float:3.57E-43)
            r6 = r20 | r6
            r6 = r6 & r21
            r10 = 65520(0xfff0, float:9.1813E-41)
            if (r6 != r10) goto L2b2
            r5 = r5 & 8
            int r5 = r5 >> 3
            if (r5 != r3) goto L2b2
            goto L2b8
        L293:
            r3 = 73
            if (r10 == r3) goto L298
            goto L2b2
        L298:
            int r3 = r12 + 1
            if (r3 != r6) goto L29d
            goto L2b8
        L29d:
            r3 = r5[r3]
            r10 = 68
            if (r3 == r10) goto L2a4
            goto L2b2
        L2a4:
            r19 = 2
            int r12 = r12 + 2
            if (r12 != r6) goto L2ab
            goto L2b8
        L2ab:
            r3 = r5[r12]
            r5 = 51
            if (r3 != r5) goto L2b2
            goto L2b8
        L2b2:
            r3 = r22
            goto L2e6
        L2b5:
            r2 = r3
            r22 = r6
        L2b8:
            r3 = r9 & 8
            int r3 = r3 >> 3
            r0.f4775q = r3
            r3 = r9 & 1
            if (r3 != 0) goto L2c5
            r3 = r22
            goto L2c6
        L2c5:
            r3 = 0
        L2c6:
            r0.f4771m = r3
            boolean r3 = r0.f4772n
            if (r3 != 0) goto L2d4
            r3 = r22
            r0.f4769j = r3
            r4 = 0
            r0.f4770k = r4
            goto L2dd
        L2d4:
            r5 = r18
            r3 = r22
            r4 = 0
            r0.f4769j = r5
            r0.f4770k = r4
        L2dd:
            r1.N(r15)
            r5 = 2
            r10 = 0
            goto L348
        L2e4:
            r2 = r3
            r3 = r6
        L2e6:
            int r5 = r0.l
            r6 = r5 | r11
            r9 = 329(0x149, float:4.61E-43)
            if (r6 == r9) goto L32c
            r9 = 511(0x1ff, float:7.16E-43)
            if (r6 == r9) goto L322
            r9 = 836(0x344, float:1.171E-42)
            if (r6 == r9) goto L318
            r9 = 1075(0x433, float:1.506E-42)
            if (r6 == r9) goto L308
            r6 = 256(0x100, float:3.59E-43)
            if (r5 == r6) goto L304
            r0.l = r6
            r5 = 2
            r9 = 3
            r10 = 0
            goto L336
        L304:
            r5 = 2
            r9 = 3
            r10 = 0
            goto L335
        L308:
            r5 = 2
            r0.f4769j = r5
            r9 = 3
            r0.f4770k = r9
            r10 = 0
            r0.f4778t = r10
            r13.N(r10)
            r1.N(r15)
            goto L348
        L318:
            r5 = 2
            r6 = 256(0x100, float:3.59E-43)
            r9 = 3
            r10 = 0
            r7 = 1024(0x400, float:1.435E-42)
            r0.l = r7
            goto L335
        L322:
            r5 = 2
            r6 = 256(0x100, float:3.59E-43)
            r7 = 512(0x200, float:7.17E-43)
            r9 = 3
            r10 = 0
            r0.l = r7
            goto L335
        L32c:
            r5 = 2
            r6 = 256(0x100, float:3.59E-43)
            r9 = 3
            r10 = 0
            r7 = 768(0x300, float:1.076E-42)
            r0.l = r7
        L335:
            r7 = r15
        L336:
            r11 = r9
            r12 = 13
            r16 = 7
            r9 = r6
            r6 = r3
            r3 = r2
            r2 = r10
            r10 = 4
            goto L1d8
        L342:
            r10 = r2
            r2 = r3
            r3 = r6
            r1.N(r7)
        L348:
            r6 = r3
            r3 = r2
            r2 = r10
            goto Lf
        L34d:
            return
    }

    @Override // G4.InterfaceC1144l
    public final void c(boolean r1) {
            r0 = this;
            return
    }

    @Override // G4.InterfaceC1144l
    public final void d(Z3.InterfaceC2808p r3, G4.K.c r4) {
            r2 = this;
            r4.a()
            r4.b()
            java.lang.String r0 = r4.f4711e
            r2.f4766g = r0
            r4.b()
            int r0 = r4.f4710d
            r1 = 1
            Z3.M r0 = r3.track(r0, r1)
            r2.f4767h = r0
            r2.f4780v = r0
            boolean r0 = r2.f4760a
            if (r0 == 0) goto L4b
            r4.a()
            r4.b()
            int r0 = r4.f4710d
            r1 = 5
            Z3.M r3 = r3.track(r0, r1)
            r2.f4768i = r3
            z3.r$a r0 = new z3.r$a
            r0.<init>()
            r4.b()
            java.lang.String r4 = r4.f4711e
            r0.f86947a = r4
            java.lang.String r2 = r2.f4765f
            java.lang.String r2 = p509z3.A.n(r2)
            r0.f86958m = r2
            java.lang.String r2 = "application/id3"
            java.lang.String r2 = p509z3.A.n(r2)
            r0.f86959n = r2
            J3.C1365w.a(r0, r3)
            return
        L4b:
            Z3.l r3 = new Z3.l
            r3.<init>()
            r2.f4768i = r3
            return
    }

    @Override // G4.InterfaceC1144l
    public final void packetStarted(long r1, int r3) {
            r0 = this;
            r0.f4779u = r1
            return
    }

    @Override // G4.InterfaceC1144l
    public final void seek() {
            r2 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2.f4779u = r0
            r0 = 0
            r2.f4772n = r0
            r2.f4769j = r0
            r2.f4770k = r0
            r0 = 256(0x100, float:3.59E-43)
            r2.l = r0
            return
    }
}
