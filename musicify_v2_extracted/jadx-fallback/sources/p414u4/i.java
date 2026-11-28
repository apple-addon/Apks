package p414u4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i extends p414u4.h {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public u4.i.a f76467n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f76468o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f76469p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Z3.P.c f76470q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Z3.P.a f76471r;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Z3.P.c f76472a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Z3.P.a f76473b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f76474c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Z3.P.b[] f76475d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f76476e;

        public a(Z3.P.c r1, Z3.P.a r2, byte[] r3, Z3.P.b[] r4, int r5) {
                r0 = this;
                r0.<init>()
                r0.f76472a = r1
                r0.f76473b = r2
                r0.f76474c = r3
                r0.f76475d = r4
                r0.f76476e = r5
                return
        }
    }

    @Override // p414u4.h
    public final void a(long r3) {
            r2 = this;
            r2.f76459g = r3
            r0 = 0
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            r4 = 0
            if (r3 == 0) goto Lb
            r3 = 1
            goto Lc
        Lb:
            r3 = r4
        Lc:
            r2.f76469p = r3
            Z3.P$c r3 = r2.f76470q
            if (r3 == 0) goto L14
            int r4 = r3.f28016e
        L14:
            r2.f76468o = r4
            return
    }

    @Override // p414u4.h
    public final long b(C3.K r12) {
            r11 = this;
            byte[] r0 = r12.f1638a
            r1 = 0
            r0 = r0[r1]
            r2 = r0 & 1
            r3 = 1
            if (r2 != r3) goto Ld
            r11 = -1
            return r11
        Ld:
            u4.i$a r2 = r11.f76467n
            r2.getClass()
            int r0 = r0 >> r3
            r4 = 8
            int r5 = r2.f76476e
            int r5 = 8 - r5
            r6 = 255(0xff, float:3.57E-43)
            int r5 = r6 >>> r5
            r0 = r0 & r5
            Z3.P$b[] r5 = r2.f76475d
            r0 = r5[r0]
            boolean r0 = r0.f28011a
            Z3.P$c r2 = r2.f76472a
            if (r0 != 0) goto L2b
            int r0 = r2.f28016e
            goto L2d
        L2b:
            int r0 = r2.f28017f
        L2d:
            boolean r2 = r11.f76469p
            if (r2 == 0) goto L36
            int r1 = r11.f76468o
            int r1 = r1 + r0
            int r1 = r1 / 4
        L36:
            long r1 = (long) r1
            byte[] r5 = r12.f1638a
            int r6 = r5.length
            int r7 = r12.f1640c
            int r7 = r7 + 4
            if (r6 >= r7) goto L49
            byte[] r5 = java.util.Arrays.copyOf(r5, r7)
            int r6 = r5.length
            r12.L(r5, r6)
            goto L4c
        L49:
            r12.M(r7)
        L4c:
            byte[] r5 = r12.f1638a
            int r12 = r12.f1640c
            int r6 = r12 + (-4)
            r7 = 255(0xff, double:1.26E-321)
            long r9 = r1 & r7
            int r9 = (int) r9
            byte r9 = (byte) r9
            r5[r6] = r9
            int r6 = r12 + (-3)
            long r9 = r1 >>> r4
            long r9 = r9 & r7
            int r4 = (int) r9
            byte r4 = (byte) r4
            r5[r6] = r4
            int r4 = r12 + (-2)
            r6 = 16
            long r9 = r1 >>> r6
            long r9 = r9 & r7
            int r6 = (int) r9
            byte r6 = (byte) r6
            r5[r4] = r6
            int r12 = r12 - r3
            r4 = 24
            long r9 = r1 >>> r4
            long r6 = r9 & r7
            int r4 = (int) r6
            byte r4 = (byte) r4
            r5[r12] = r4
            r11.f76469p = r3
            r11.f76468o = r0
            return r1
    }

    @Override // p414u4.h
    public final boolean c(C3.K r22, long r23, u4.h.a r25) throws java.io.IOException {
            r21 = this;
            r0 = r21
            r1 = r22
            r2 = r25
            u4.i$a r3 = r0.f76467n
            r4 = 0
            if (r3 == 0) goto L11
            z3.r r0 = r2.f76465a
            r0.getClass()
            return r4
        L11:
            Z3.P$c r6 = r0.f76470q
            r3 = 1
            r5 = 4
            r7 = -1
            if (r6 != 0) goto L68
            Z3.P.d(r3, r1, r4)
            r1.s()
            int r10 = r1.A()
            int r11 = r1.s()
            int r4 = r1.o()
            if (r4 > 0) goto L2e
            r12 = r7
            goto L2f
        L2e:
            r12 = r4
        L2f:
            int r4 = r1.o()
            if (r4 > 0) goto L37
            r13 = r7
            goto L38
        L37:
            r13 = r4
        L38:
            r1.o()
            int r4 = r1.A()
            r6 = r4 & 15
            double r6 = (double) r6
            r14 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r6 = java.lang.Math.pow(r14, r6)
            int r6 = (int) r6
            r4 = r4 & 240(0xf0, float:3.36E-43)
            int r4 = r4 >> r5
            double r4 = (double) r4
            double r4 = java.lang.Math.pow(r14, r4)
            int r15 = (int) r4
            r1.A()
            byte[] r4 = r1.f1638a
            int r1 = r1.f1640c
            byte[] r16 = java.util.Arrays.copyOf(r4, r1)
            Z3.P$c r9 = new Z3.P$c
            r14 = r6
            r9.<init>(r10, r11, r12, r13, r14, r15, r16)
            r0.f76470q = r9
        L65:
            r8 = 0
            goto L36f
        L68:
            r9 = r7
            Z3.P$a r7 = r0.f76471r
            if (r7 != 0) goto L74
            Z3.P$a r1 = Z3.P.c(r1, r3, r3)
            r0.f76471r = r1
            goto L65
        L74:
            int r10 = r1.f1640c
            byte[] r11 = new byte[r10]
            byte[] r12 = r1.f1638a
            java.lang.System.arraycopy(r12, r4, r11, r4, r10)
            r10 = 5
            Z3.P.d(r10, r1, r4)
            int r12 = r1.A()
            int r12 = r12 + r3
            Z3.O r13 = new Z3.O
            byte[] r14 = r1.f1638a
            r13.<init>(r14)
            int r1 = r1.f1639b
            r14 = 8
            int r1 = r1 * r14
            r13.c(r1)
            r1 = r4
        L96:
            r15 = 24
            r4 = 2
            r9 = 16
            if (r1 >= r12) goto L154
            r22 = r14
            int r14 = r13.b(r15)
            r8 = 5653314(0x564342, float:7.92198E-39)
            if (r14 != r8) goto L139
            int r8 = r13.b(r9)
            int r9 = r13.b(r15)
            boolean r14 = r13.a()
            if (r14 != 0) goto Lcf
            boolean r14 = r13.a()
            r15 = 0
        Lbb:
            if (r15 >= r9) goto Le1
            if (r14 == 0) goto Lc9
            boolean r17 = r13.a()
            if (r17 == 0) goto Lcc
            r13.c(r10)
            goto Lcc
        Lc9:
            r13.c(r10)
        Lcc:
            int r15 = r15 + 1
            goto Lbb
        Lcf:
            r13.c(r10)
            r14 = 0
        Ld3:
            if (r14 >= r9) goto Le1
            int r15 = r9 - r14
            int r15 = Z3.P.a(r15)
            int r15 = r13.b(r15)
            int r14 = r14 + r15
            goto Ld3
        Le1:
            int r14 = r13.b(r5)
            if (r14 > r4) goto L125
            if (r14 == r3) goto Leb
            if (r14 != r4) goto L11d
        Leb:
            r4 = 32
            r13.c(r4)
            r13.c(r4)
            int r4 = r13.b(r5)
            int r4 = r4 + r3
            r13.c(r3)
            if (r14 != r3) goto L114
            if (r8 == 0) goto L111
            long r14 = (long) r9
            long r8 = (long) r8
            double r14 = (double) r14
            r17 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r8 = (double) r8
            double r8 = r17 / r8
            double r8 = java.lang.Math.pow(r14, r8)
            double r8 = java.lang.Math.floor(r8)
            long r8 = (long) r8
            goto L117
        L111:
            r8 = 0
            goto L117
        L114:
            long r14 = (long) r9
            long r8 = (long) r8
            long r8 = r8 * r14
        L117:
            long r14 = (long) r4
            long r8 = r8 * r14
            int r4 = (int) r8
            r13.c(r4)
        L11d:
            int r1 = r1 + 1
            r14 = r22
            r4 = 0
            r9 = -1
            goto L96
        L125:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "lookup type greater than 2 not decodable: "
            r0.<init>(r1)
            r0.append(r14)
            java.lang.String r0 = r0.toString()
            r1 = 0
            z3.B r0 = p509z3.B.a(r1, r0)
            throw r0
        L139:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "expected code book to start with [0x56, 0x43, 0x42] at "
            r0.<init>(r1)
            int r1 = r13.f28008c
            int r1 = r1 * 8
            int r2 = r13.f28009d
            int r1 = r1 + r2
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = 0
            z3.B r0 = p509z3.B.a(r1, r0)
            throw r0
        L154:
            r22 = r14
            r1 = 6
            int r8 = r13.b(r1)
            int r8 = r8 + r3
            r12 = 0
        L15d:
            if (r12 >= r8) goto L170
            int r14 = r13.b(r9)
            if (r14 != 0) goto L168
            int r12 = r12 + 1
            goto L15d
        L168:
            java.lang.String r0 = "placeholder of time domain transforms not zeroed out"
            r1 = 0
            z3.B r0 = p509z3.B.a(r1, r0)
            throw r0
        L170:
            int r8 = r13.b(r1)
            int r8 = r8 + r3
            r12 = 0
        L176:
            r14 = 3
            if (r12 >= r8) goto L233
            int r15 = r13.b(r9)
            if (r15 == 0) goto L1fb
            if (r15 != r3) goto L1e7
            int r15 = r13.b(r10)
            r18 = r3
            int[] r3 = new int[r15]
            r1 = -1
            r10 = 0
        L18b:
            if (r10 >= r15) goto L19b
            int r9 = r13.b(r5)
            r3[r10] = r9
            if (r9 <= r1) goto L196
            r1 = r9
        L196:
            int r10 = r10 + 1
            r9 = 16
            goto L18b
        L19b:
            int r1 = r1 + 1
            int[] r9 = new int[r1]
            r10 = 0
        L1a0:
            if (r10 >= r1) goto L1ca
            int r20 = r13.b(r14)
            int r20 = r20 + 1
            r9[r10] = r20
            int r20 = r13.b(r4)
            r14 = r22
            if (r20 <= 0) goto L1b5
            r13.c(r14)
        L1b5:
            r5 = 0
        L1b6:
            int r4 = r18 << r20
            if (r5 >= r4) goto L1c2
            r13.c(r14)
            int r5 = r5 + 1
            r14 = 8
            goto L1b6
        L1c2:
            int r10 = r10 + 1
            r22 = 8
            r4 = 2
            r5 = 4
            r14 = 3
            goto L1a0
        L1ca:
            r13.c(r4)
            r1 = 4
            int r4 = r13.b(r1)
            r1 = 0
            r5 = 0
            r10 = 0
        L1d5:
            if (r1 >= r15) goto L223
            r14 = r3[r1]
            r14 = r9[r14]
            int r5 = r5 + r14
        L1dc:
            if (r10 >= r5) goto L1e4
            r13.c(r4)
            int r10 = r10 + 1
            goto L1dc
        L1e4:
            int r1 = r1 + 1
            goto L1d5
        L1e7:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "floor type greater than 1 not decodable: "
            r0.<init>(r1)
            r0.append(r15)
            java.lang.String r0 = r0.toString()
            r1 = 0
            z3.B r0 = p509z3.B.a(r1, r0)
            throw r0
        L1fb:
            r14 = r22
            r18 = r3
            r13.c(r14)
            r1 = 16
            r13.c(r1)
            r13.c(r1)
            r1 = 6
            r13.c(r1)
            r13.c(r14)
            r1 = 4
            int r3 = r13.b(r1)
            int r3 = r3 + 1
            r1 = 0
        L219:
            if (r1 >= r3) goto L223
            r13.c(r14)
            int r1 = r1 + 1
            r14 = 8
            goto L219
        L223:
            int r12 = r12 + 1
            r3 = r18
            r22 = 8
            r1 = 6
            r4 = 2
            r5 = 4
            r9 = 16
            r10 = 5
            r15 = 24
            goto L176
        L233:
            r18 = r3
            int r3 = r13.b(r1)
            int r3 = r3 + 1
            r4 = 0
        L23c:
            if (r4 >= r3) goto L2a8
            r5 = 16
            int r8 = r13.b(r5)
            r5 = 2
            if (r8 > r5) goto L2a0
            r5 = 24
            r13.c(r5)
            r13.c(r5)
            r13.c(r5)
            int r8 = r13.b(r1)
            int r8 = r8 + 1
            r14 = 8
            r13.c(r14)
            int[] r1 = new int[r8]
            r9 = 0
        L260:
            if (r9 >= r8) goto L27f
            r10 = 3
            int r12 = r13.b(r10)
            boolean r15 = r13.a()
            if (r15 == 0) goto L273
            r15 = 5
            int r17 = r13.b(r15)
            goto L276
        L273:
            r15 = 5
            r17 = 0
        L276:
            int r17 = r17 * 8
            int r17 = r17 + r12
            r1[r9] = r17
            int r9 = r9 + 1
            goto L260
        L27f:
            r10 = 3
            r15 = 5
            r9 = 0
        L282:
            if (r9 >= r8) goto L29c
            r12 = 0
        L285:
            if (r12 >= r14) goto L297
            r17 = r1[r9]
            int r19 = r18 << r12
            r17 = r17 & r19
            if (r17 == 0) goto L292
            r13.c(r14)
        L292:
            int r12 = r12 + 1
            r14 = 8
            goto L285
        L297:
            int r9 = r9 + 1
            r14 = 8
            goto L282
        L29c:
            int r4 = r4 + 1
            r1 = 6
            goto L23c
        L2a0:
            java.lang.String r0 = "residueType greater than 2 is not decodable"
            r1 = 0
            z3.B r0 = p509z3.B.a(r1, r0)
            throw r0
        L2a8:
            int r3 = r13.b(r1)
            int r3 = r3 + 1
            r1 = 0
        L2af:
            if (r1 >= r3) goto L337
            r5 = 16
            int r4 = r13.b(r5)
            if (r4 == 0) goto L2cd
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r8 = "mapping type other than 0 not supported: "
            r5.<init>(r8)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            C3.C1005x.d(r4)
            r5 = 2
            r10 = 4
            goto L32a
        L2cd:
            boolean r4 = r13.a()
            if (r4 == 0) goto L2db
            r4 = 4
            int r5 = r13.b(r4)
            int r4 = r5 + 1
            goto L2dd
        L2db:
            r4 = r18
        L2dd:
            boolean r5 = r13.a()
            int r8 = r6.f28012a
            if (r5 == 0) goto L303
            r14 = 8
            int r5 = r13.b(r14)
            int r5 = r5 + 1
            r9 = 0
        L2ee:
            if (r9 >= r5) goto L303
            int r10 = r8 + (-1)
            int r12 = Z3.P.a(r10)
            r13.c(r12)
            int r10 = Z3.P.a(r10)
            r13.c(r10)
            int r9 = r9 + 1
            goto L2ee
        L303:
            r5 = 2
            int r9 = r13.b(r5)
            if (r9 != 0) goto L32f
            r9 = r18
            if (r4 <= r9) goto L318
            r9 = 0
        L30f:
            if (r9 >= r8) goto L318
            r10 = 4
            r13.c(r10)
            int r9 = r9 + 1
            goto L30f
        L318:
            r10 = 4
            r8 = 0
        L31a:
            if (r8 >= r4) goto L32a
            r14 = 8
            r13.c(r14)
            r13.c(r14)
            r13.c(r14)
            int r8 = r8 + 1
            goto L31a
        L32a:
            int r1 = r1 + 1
            r18 = 1
            goto L2af
        L32f:
            java.lang.String r0 = "to reserved bits must be zero after mapping coupling steps"
            r1 = 0
            z3.B r0 = p509z3.B.a(r1, r0)
            throw r0
        L337:
            r1 = 6
            int r1 = r13.b(r1)
            int r3 = r1 + 1
            Z3.P$b[] r9 = new Z3.P.b[r3]
            r4 = 0
        L341:
            if (r4 >= r3) goto L35e
            boolean r5 = r13.a()
            r8 = 16
            r13.b(r8)
            r13.b(r8)
            r14 = 8
            r13.b(r14)
            Z3.P$b r10 = new Z3.P$b
            r10.<init>(r5)
            r9[r4] = r10
            int r4 = r4 + 1
            goto L341
        L35e:
            boolean r3 = r13.a()
            if (r3 == 0) goto L3c6
            int r10 = Z3.P.a(r1)
            u4.i$a r5 = new u4.i$a
            r8 = r11
            r5.<init>(r6, r7, r8, r9, r10)
            r8 = r5
        L36f:
            r0.f76467n = r8
            if (r8 != 0) goto L376
            r18 = 1
            return r18
        L376:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            Z3.P$c r1 = r8.f76472a
            byte[] r3 = r1.f28018g
            r0.add(r3)
            byte[] r3 = r8.f76474c
            r0.add(r3)
            Z3.P$a r3 = r8.f76473b
            java.lang.String[] r3 = r3.f28010a
            Uf.l0 r3 = Uf.E.A(r3)
            z3.z r3 = Z3.P.b(r3)
            z3.r$a r4 = new z3.r$a
            r4.<init>()
            java.lang.String r5 = "audio/ogg"
            java.lang.String r5 = p509z3.A.n(r5)
            r4.f86958m = r5
            java.lang.String r5 = "audio/vorbis"
            java.lang.String r5 = p509z3.A.n(r5)
            r4.f86959n = r5
            int r5 = r1.f28015d
            r4.f86954h = r5
            int r5 = r1.f28014c
            r4.f86955i = r5
            int r5 = r1.f28012a
            r4.f86931F = r5
            int r1 = r1.f28013b
            r4.f86932G = r1
            r4.f86962q = r0
            r4.f86957k = r3
            z3.r r0 = new z3.r
            r0.<init>(r4)
            r2.f76465a = r0
            r18 = 1
            return r18
        L3c6:
            java.lang.String r0 = "framing bit after modes not set as expected"
            r1 = 0
            z3.B r0 = p509z3.B.a(r1, r0)
            throw r0
    }

    @Override // p414u4.h
    public final void d(boolean r1) {
            r0 = this;
            super.d(r1)
            if (r1 == 0) goto Lc
            r1 = 0
            r0.f76467n = r1
            r0.f76470q = r1
            r0.f76471r = r1
        Lc:
            r1 = 0
            r0.f76468o = r1
            r0.f76469p = r1
            return
    }
}
