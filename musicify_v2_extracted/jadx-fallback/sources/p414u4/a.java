package p414u4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements p414u4.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p414u4.e f76417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f76418b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f76419c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p414u4.h f76420d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f76421e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f76422f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f76423g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f76424h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f76425i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f76426j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f76427k;
    public long l;

    /* JADX INFO: renamed from: u4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public final class C0834a implements Z3.F {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p414u4.a f76428a;

        public C0834a(p414u4.a r1) {
                r0 = this;
                r0.<init>()
                r0.f76428a = r1
                return
        }

        @Override // Z3.F
        public final long getDurationUs() {
                r5 = this;
                u4.a r5 = r5.f76428a
                u4.h r0 = r5.f76420d
                long r1 = r5.f76422f
                r3 = 1000000(0xf4240, double:4.940656E-318)
                long r1 = r1 * r3
                int r5 = r0.f76461i
                long r3 = (long) r5
                long r1 = r1 / r3
                return r1
        }

        @Override // Z3.F
        public final Z3.F.a getSeekPoints(long r14) {
                r13 = this;
                u4.a r13 = r13.f76428a
                u4.h r0 = r13.f76420d
                int r0 = r0.f76461i
                long r0 = (long) r0
                long r0 = r0 * r14
                r2 = 1000000(0xf4240, double:4.940656E-318)
                long r0 = r0 / r2
                java.math.BigInteger r0 = java.math.BigInteger.valueOf(r0)
                long r1 = r13.f76419c
                long r3 = r13.f76418b
                long r5 = r1 - r3
                java.math.BigInteger r5 = java.math.BigInteger.valueOf(r5)
                java.math.BigInteger r0 = r0.multiply(r5)
                long r5 = r13.f76422f
                java.math.BigInteger r5 = java.math.BigInteger.valueOf(r5)
                java.math.BigInteger r0 = r0.divide(r5)
                long r5 = r0.longValue()
                long r5 = r5 + r3
                r3 = 30000(0x7530, double:1.4822E-319)
                long r7 = r5 - r3
                r3 = 1
                long r11 = r1 - r3
                long r9 = r13.f76418b
                long r0 = C3.d0.k(r7, r9, r11)
                Z3.F$a r13 = new Z3.F$a
                Z3.G r2 = new Z3.G
                r2.<init>(r14, r0)
                r13.<init>(r2, r2)
                return r13
        }

        @Override // Z3.F
        public final boolean isSeekable() {
                r0 = this;
                r0 = 1
                return r0
        }
    }

    public a(p414u4.h r3, long r4, long r6, long r8, long r10, boolean r12) {
            r2 = this;
            r2.<init>()
            r0 = 0
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            r1 = 0
            if (r0 < 0) goto L10
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r0 <= 0) goto L10
            r0 = 1
            goto L11
        L10:
            r0 = r1
        L11:
            F3.m.n(r0)
            r2.f76420d = r3
            r2.f76418b = r4
            r2.f76419c = r6
            long r6 = r6 - r4
            int r3 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r3 == 0) goto L25
            if (r12 == 0) goto L22
            goto L25
        L22:
            r2.f76421e = r1
            goto L2a
        L25:
            r2.f76422f = r10
            r3 = 4
            r2.f76421e = r3
        L2a:
            u4.e r3 = new u4.e
            r3.<init>()
            r2.f76417a = r3
            return
    }

    @Override // p414u4.f
    public final long a(Z3.C2802j r29) throws java.io.IOException {
            r28 = this;
            r0 = r28
            r1 = r29
            int r2 = r0.f76421e
            r5 = -1
            r7 = 0
            long r8 = r0.f76419c
            u4.e r10 = r0.f76417a
            r11 = 1
            r12 = 4
            if (r2 == 0) goto Lfa
            if (r2 == r11) goto Lf5
            r8 = 2
            r9 = 3
            if (r2 == r8) goto L29
            if (r2 == r9) goto L22
            if (r2 != r12) goto L1c
            return r5
        L1c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        L22:
            r26 = r5
            r14 = r10
            r15 = 2
            goto Lc7
        L29:
            r15 = 2
            long r13 = r0.f76425i
            r17 = 0
            long r3 = r0.f76426j
            int r2 = (r13 > r3 ? 1 : (r13 == r3 ? 0 : -1))
            if (r2 != 0) goto L3b
        L35:
            r2 = r5
            r26 = r2
        L38:
            r14 = r10
            goto Lbf
        L3b:
            long r13 = r1.f28092d
            boolean r2 = r10.b(r1, r3)
            if (r2 != 0) goto L54
            long r2 = r0.f76425i
            int r4 = (r2 > r13 ? 1 : (r2 == r13 ? 0 : -1))
            if (r4 == 0) goto L4c
            r26 = r5
            goto L38
        L4c:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "No ogg page can be found."
            r0.<init>(r1)
            throw r0
        L54:
            r10.a(r1, r7)
            r1.f28094f = r7
            long r2 = r0.f76424h
            long r7 = r10.f76444b
            long r2 = r2 - r7
            int r11 = r10.f76446d
            int r4 = r10.f76447e
            int r11 = r11 + r4
            int r4 = (r17 > r2 ? 1 : (r17 == r2 ? 0 : -1))
            if (r4 > 0) goto L6f
            r19 = 72000(0x11940, double:3.55727E-319)
            int r4 = (r2 > r19 ? 1 : (r2 == r19 ? 0 : -1))
            if (r4 >= 0) goto L6f
            goto L35
        L6f:
            int r4 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r4 >= 0) goto L78
            r0.f76426j = r13
            r0.l = r7
            goto L83
        L78:
            long r13 = r1.f28092d
            r17 = r13
            long r12 = (long) r11
            long r13 = r17 + r12
            r0.f76425i = r13
            r0.f76427k = r7
        L83:
            long r7 = r0.f76426j
            long r12 = r0.f76425i
            long r17 = r7 - r12
            r20 = 100000(0x186a0, double:4.94066E-319)
            int r14 = (r17 > r20 ? 1 : (r17 == r20 ? 0 : -1))
            if (r14 >= 0) goto L97
            r0.f76426j = r12
            r26 = r5
            r14 = r10
            r2 = r12
            goto Lbf
        L97:
            r26 = r5
            long r5 = (long) r11
            r17 = 1
            if (r4 > 0) goto La1
            r20 = r15
            goto La3
        La1:
            r20 = r17
        La3:
            long r5 = r5 * r20
            r14 = r10
            long r9 = r1.f28092d
            long r9 = r9 - r5
            long r5 = r7 - r12
            long r5 = r5 * r2
            long r2 = r0.l
            r20 = r5
            long r4 = r0.f76427k
            long r2 = r2 - r4
            long r5 = r20 / r2
            long r20 = r5 + r9
            long r24 = r7 - r17
            r22 = r12
            long r2 = C3.d0.k(r20, r22, r24)
        Lbf:
            int r4 = (r2 > r26 ? 1 : (r2 == r26 ? 0 : -1))
            if (r4 == 0) goto Lc4
            return r2
        Lc4:
            r4 = 3
            r0.f76421e = r4
        Lc7:
            r2 = r26
        Lc9:
            r14.b(r1, r2)
            r4 = 0
            r14.a(r1, r4)
            long r2 = r14.f76444b
            long r5 = r0.f76424h
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 <= 0) goto Le2
            r1.f28094f = r4
            r1 = 4
            r0.f76421e = r1
            long r0 = r0.f76427k
            long r0 = r0 + r15
            long r0 = -r0
            return r0
        Le2:
            int r2 = r14.f76446d
            int r3 = r14.f76447e
            int r2 = r2 + r3
            r1.h(r2, r4)
            long r2 = r1.f28092d
            r0.f76425i = r2
            long r2 = r14.f76444b
            r0.f76427k = r2
            r2 = -1
            goto Lc9
        Lf5:
            r14 = r10
            r17 = 0
            r4 = r7
            goto L10e
        Lfa:
            r14 = r10
            r17 = 0
            long r2 = r1.f28092d
            r0.f76423g = r2
            r0.f76421e = r11
            r5 = 65307(0xff1b, double:3.2266E-319)
            long r5 = r8 - r5
            int r2 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r2 <= 0) goto L10d
            return r5
        L10d:
            r4 = 0
        L10e:
            r14.f76443a = r4
            r2 = r17
            r14.f76444b = r2
            r14.f76445c = r4
            r14.f76446d = r4
            r14.f76447e = r4
            r2 = -1
            boolean r5 = r14.b(r1, r2)
            if (r5 == 0) goto L15d
            r14.a(r1, r4)
            int r2 = r14.f76446d
            int r3 = r14.f76447e
            int r2 = r2 + r3
            r1.h(r2, r4)
            long r2 = r14.f76444b
        L12f:
            int r5 = r14.f76443a
            r6 = 4
            r5 = r5 & r6
            if (r5 == r6) goto L155
            r5 = -1
            boolean r7 = r14.b(r1, r5)
            if (r7 == 0) goto L155
            long r12 = r1.f28092d
            int r7 = (r12 > r8 ? 1 : (r12 == r8 ? 0 : -1))
            if (r7 >= 0) goto L155
            boolean r7 = r14.a(r1, r11)
            if (r7 == 0) goto L155
            int r7 = r14.f76446d
            int r10 = r14.f76447e
            int r7 = r7 + r10
            r4 = 0
            r1.h(r7, r4)     // Catch: java.io.EOFException -> L155
            long r2 = r14.f76444b
            goto L12f
        L155:
            r0.f76422f = r2
            r1 = 4
            r0.f76421e = r1
            long r0 = r0.f76423g
            return r0
        L15d:
            java.io.EOFException r0 = new java.io.EOFException
            r0.<init>()
            throw r0
    }

    @Override // p414u4.f
    public final Z3.F createSeekMap() {
            r4 = this;
            long r0 = r4.f76422f
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Le
            u4.a$a r0 = new u4.a$a
            r0.<init>(r4)
            return r0
        Le:
            r4 = 0
            return r4
    }

    @Override // p414u4.f
    public final void startSeek(long r11) {
            r10 = this;
            long r0 = r10.f76422f
            r2 = 1
            long r8 = r0 - r2
            r6 = 0
            r4 = r11
            long r11 = C3.d0.k(r4, r6, r8)
            r10.f76424h = r11
            r11 = 2
            r10.f76421e = r11
            long r11 = r10.f76418b
            r10.f76425i = r11
            long r11 = r10.f76419c
            r10.f76426j = r11
            r11 = 0
            r10.f76427k = r11
            long r11 = r10.f76422f
            r10.l = r11
            return
    }
}
