package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2836i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f30674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f30675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.datastore.preferences.protobuf.C2837j f30676d;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends androidx.datastore.preferences.protobuf.AbstractC2836i {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final byte[] f30677e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f30678f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f30679g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f30680h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f30681i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f30682j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f30683k;

        public a(byte[] r1, int r2, int r3, boolean r4) {
                r0 = this;
                r0.<init>()
                r4 = 2147483647(0x7fffffff, float:NaN)
                r0.f30683k = r4
                r0.f30677e = r1
                int r3 = r3 + r2
                r0.f30678f = r3
                r0.f30680h = r2
                r0.f30681i = r2
                return
        }

        public final long A() throws java.io.IOException {
                r9 = this;
                int r0 = r9.f30680h
                int r1 = r9.f30678f
                int r1 = r1 - r0
                r2 = 8
                if (r1 < r2) goto L5c
                int r1 = r0 + 8
                r9.f30680h = r1
                byte[] r9 = r9.f30677e
                r1 = r9[r0]
                long r3 = (long) r1
                r5 = 255(0xff, double:1.26E-321)
                long r3 = r3 & r5
                int r1 = r0 + 1
                r1 = r9[r1]
                long r7 = (long) r1
                long r7 = r7 & r5
                long r1 = r7 << r2
                long r1 = r1 | r3
                int r3 = r0 + 2
                r3 = r9[r3]
                long r3 = (long) r3
                long r3 = r3 & r5
                r7 = 16
                long r3 = r3 << r7
                long r1 = r1 | r3
                int r3 = r0 + 3
                r3 = r9[r3]
                long r3 = (long) r3
                long r3 = r3 & r5
                r7 = 24
                long r3 = r3 << r7
                long r1 = r1 | r3
                int r3 = r0 + 4
                r3 = r9[r3]
                long r3 = (long) r3
                long r3 = r3 & r5
                r7 = 32
                long r3 = r3 << r7
                long r1 = r1 | r3
                int r3 = r0 + 5
                r3 = r9[r3]
                long r3 = (long) r3
                long r3 = r3 & r5
                r7 = 40
                long r3 = r3 << r7
                long r1 = r1 | r3
                int r3 = r0 + 6
                r3 = r9[r3]
                long r3 = (long) r3
                long r3 = r3 & r5
                r7 = 48
                long r3 = r3 << r7
                long r1 = r1 | r3
                int r0 = r0 + 7
                r9 = r9[r0]
                long r3 = (long) r9
                long r3 = r3 & r5
                r9 = 56
                long r3 = r3 << r9
                long r0 = r1 | r3
                return r0
            L5c:
                androidx.datastore.preferences.protobuf.z r9 = androidx.datastore.preferences.protobuf.C2852z.e()
                throw r9
        }

        public final int B() throws java.io.IOException {
                r7 = this;
                int r0 = r7.f30680h
                int r1 = r7.f30678f
                if (r1 != r0) goto L7
                goto L6b
            L7:
                int r2 = r0 + 1
                byte[] r3 = r7.f30677e
                r4 = r3[r0]
                if (r4 < 0) goto L12
                r7.f30680h = r2
                return r4
            L12:
                int r1 = r1 - r2
                r5 = 9
                if (r1 >= r5) goto L18
                goto L6b
            L18:
                int r1 = r0 + 2
                r2 = r3[r2]
                int r2 = r2 << 7
                r2 = r2 ^ r4
                if (r2 >= 0) goto L24
                r0 = r2 ^ (-128(0xffffffffffffff80, float:NaN))
                goto L79
            L24:
                int r4 = r0 + 3
                r1 = r3[r1]
                int r1 = r1 << 14
                r1 = r1 ^ r2
                if (r1 < 0) goto L31
                r0 = r1 ^ 16256(0x3f80, float:2.278E-41)
            L2f:
                r1 = r4
                goto L79
            L31:
                int r2 = r0 + 4
                r4 = r3[r4]
                int r4 = r4 << 21
                r1 = r1 ^ r4
                if (r1 >= 0) goto L40
                r0 = -2080896(0xffffffffffe03f80, float:NaN)
                r0 = r0 ^ r1
            L3e:
                r1 = r2
                goto L79
            L40:
                int r4 = r0 + 5
                r2 = r3[r2]
                int r5 = r2 << 28
                r1 = r1 ^ r5
                r5 = 266354560(0xfe03f80, float:2.2112565E-29)
                r1 = r1 ^ r5
                if (r2 >= 0) goto L75
                int r2 = r0 + 6
                r4 = r3[r4]
                if (r4 >= 0) goto L77
                int r4 = r0 + 7
                r2 = r3[r2]
                if (r2 >= 0) goto L75
                int r2 = r0 + 8
                r4 = r3[r4]
                if (r4 >= 0) goto L77
                int r4 = r0 + 9
                r2 = r3[r2]
                if (r2 >= 0) goto L75
                int r0 = r0 + 10
                r2 = r3[r4]
                if (r2 >= 0) goto L71
            L6b:
                long r0 = r7.D()
                int r7 = (int) r0
                return r7
            L71:
                r6 = r1
                r1 = r0
                r0 = r6
                goto L79
            L75:
                r0 = r1
                goto L2f
            L77:
                r0 = r1
                goto L3e
            L79:
                r7.f30680h = r1
                return r0
        }

        public final long C() throws java.io.IOException {
                r12 = this;
                int r0 = r12.f30680h
                int r1 = r12.f30678f
                if (r1 != r0) goto L8
                goto Lb6
            L8:
                int r2 = r0 + 1
                byte[] r3 = r12.f30677e
                r4 = r3[r0]
                if (r4 < 0) goto L14
                r12.f30680h = r2
                long r0 = (long) r4
                return r0
            L14:
                int r1 = r1 - r2
                r5 = 9
                if (r1 >= r5) goto L1b
                goto Lb6
            L1b:
                int r1 = r0 + 2
                r2 = r3[r2]
                int r2 = r2 << 7
                r2 = r2 ^ r4
                if (r2 >= 0) goto L29
                r0 = r2 ^ (-128(0xffffffffffffff80, float:NaN))
                long r2 = (long) r0
                goto Lbd
            L29:
                int r4 = r0 + 3
                r1 = r3[r1]
                int r1 = r1 << 14
                r1 = r1 ^ r2
                if (r1 < 0) goto L38
                r0 = r1 ^ 16256(0x3f80, float:2.278E-41)
                long r2 = (long) r0
                r1 = r4
                goto Lbd
            L38:
                int r2 = r0 + 4
                r4 = r3[r4]
                int r4 = r4 << 21
                r1 = r1 ^ r4
                if (r1 >= 0) goto L4b
                r0 = -2080896(0xffffffffffe03f80, float:NaN)
                r0 = r0 ^ r1
                long r0 = (long) r0
            L46:
                r10 = r0
                r1 = r2
                r2 = r10
                goto Lbd
            L4b:
                long r4 = (long) r1
                int r1 = r0 + 5
                r2 = r3[r2]
                long r6 = (long) r2
                r2 = 28
                long r6 = r6 << r2
                long r4 = r4 ^ r6
                r6 = 0
                int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r2 < 0) goto L60
                r2 = 266354560(0xfe03f80, double:1.315966377E-315)
            L5e:
                long r2 = r2 ^ r4
                goto Lbd
            L60:
                int r2 = r0 + 6
                r1 = r3[r1]
                long r8 = (long) r1
                r1 = 35
                long r8 = r8 << r1
                long r4 = r4 ^ r8
                int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r1 >= 0) goto L74
                r0 = -34093383808(0xfffffff80fe03f80, double:NaN)
            L72:
                long r0 = r0 ^ r4
                goto L46
            L74:
                int r1 = r0 + 7
                r2 = r3[r2]
                long r8 = (long) r2
                r2 = 42
                long r8 = r8 << r2
                long r4 = r4 ^ r8
                int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r2 < 0) goto L87
                r2 = 4363953127296(0x3f80fe03f80, double:2.1560793202584E-311)
                goto L5e
            L87:
                int r2 = r0 + 8
                r1 = r3[r1]
                long r8 = (long) r1
                r1 = 49
                long r8 = r8 << r1
                long r4 = r4 ^ r8
                int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r1 >= 0) goto L9a
                r0 = -558586000294016(0xfffe03f80fe03f80, double:NaN)
                goto L72
            L9a:
                int r1 = r0 + 9
                r2 = r3[r2]
                long r8 = (long) r2
                r2 = 56
                long r8 = r8 << r2
                long r4 = r4 ^ r8
                r8 = 71499008037633920(0xfe03f80fe03f80, double:6.838959413692434E-304)
                long r4 = r4 ^ r8
                int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r2 >= 0) goto Lbc
                int r0 = r0 + 10
                r1 = r3[r1]
                long r1 = (long) r1
                int r1 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
                if (r1 >= 0) goto Lbb
            Lb6:
                long r0 = r12.D()
                return r0
            Lbb:
                r1 = r0
            Lbc:
                r2 = r4
            Lbd:
                r12.f30680h = r1
                return r2
        }

        public final long D() throws java.io.IOException {
                r6 = this;
                r0 = 0
                r2 = 0
            L3:
                r3 = 64
                if (r2 >= r3) goto L27
                int r3 = r6.f30680h
                int r4 = r6.f30678f
                if (r3 == r4) goto L22
                int r4 = r3 + 1
                r6.f30680h = r4
                byte[] r4 = r6.f30677e
                r3 = r4[r3]
                r4 = r3 & 127(0x7f, float:1.78E-43)
                long r4 = (long) r4
                long r4 = r4 << r2
                long r0 = r0 | r4
                r3 = r3 & 128(0x80, float:1.8E-43)
                if (r3 != 0) goto L1f
                return r0
            L1f:
                int r2 = r2 + 7
                goto L3
            L22:
                androidx.datastore.preferences.protobuf.z r6 = androidx.datastore.preferences.protobuf.C2852z.e()
                throw r6
            L27:
                androidx.datastore.preferences.protobuf.z r6 = androidx.datastore.preferences.protobuf.C2852z.c()
                throw r6
        }

        public final void E() {
                r3 = this;
                int r0 = r3.f30678f
                int r1 = r3.f30679g
                int r0 = r0 + r1
                r3.f30678f = r0
                int r1 = r3.f30681i
                int r1 = r0 - r1
                int r2 = r3.f30683k
                if (r1 <= r2) goto L16
                int r1 = r1 - r2
                r3.f30679g = r1
                int r0 = r0 - r1
                r3.f30678f = r0
                return
            L16:
                r0 = 0
                r3.f30679g = r0
                return
        }

        public final void F(int r3) throws java.io.IOException {
                r2 = this;
                if (r3 < 0) goto Ld
                int r0 = r2.f30678f
                int r1 = r2.f30680h
                int r0 = r0 - r1
                if (r3 > r0) goto Ld
                int r1 = r1 + r3
                r2.f30680h = r1
                return
            Ld:
                if (r3 >= 0) goto L14
                androidx.datastore.preferences.protobuf.z r2 = androidx.datastore.preferences.protobuf.C2852z.d()
                throw r2
            L14:
                androidx.datastore.preferences.protobuf.z r2 = androidx.datastore.preferences.protobuf.C2852z.e()
                throw r2
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final void a(int r1) throws androidx.datastore.preferences.protobuf.C2852z {
                r0 = this;
                int r0 = r0.f30682j
                if (r0 != r1) goto L5
                return
            L5:
                androidx.datastore.preferences.protobuf.z r0 = new androidx.datastore.preferences.protobuf.z
                java.lang.String r1 = "Protocol message end-group tag did not match expected tag."
                r0.<init>(r1)
                throw r0
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final int b() {
                r1 = this;
                int r0 = r1.f30680h
                int r1 = r1.f30681i
                int r0 = r0 - r1
                return r0
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final boolean c() throws java.io.IOException {
                r1 = this;
                int r0 = r1.f30680h
                int r1 = r1.f30678f
                if (r0 != r1) goto L8
                r1 = 1
                return r1
            L8:
                r1 = 0
                return r1
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final void d(int r1) {
                r0 = this;
                r0.f30683k = r1
                r0.E()
                return
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final int e(int r2) throws androidx.datastore.preferences.protobuf.C2852z {
                r1 = this;
                if (r2 < 0) goto L20
                int r0 = r1.b()
                int r0 = r0 + r2
                if (r0 < 0) goto L18
                int r2 = r1.f30683k
                if (r0 > r2) goto L13
                r1.f30683k = r0
                r1.E()
                return r2
            L13:
                androidx.datastore.preferences.protobuf.z r1 = androidx.datastore.preferences.protobuf.C2852z.e()
                throw r1
            L18:
                androidx.datastore.preferences.protobuf.z r1 = new androidx.datastore.preferences.protobuf.z
                java.lang.String r2 = "Failed to parse the message."
                r1.<init>(r2)
                throw r1
            L20:
                androidx.datastore.preferences.protobuf.z r1 = androidx.datastore.preferences.protobuf.C2852z.d()
                throw r1
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final boolean f() throws java.io.IOException {
                r4 = this;
                long r0 = r4.C()
                r2 = 0
                int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r4 == 0) goto Lc
                r4 = 1
                return r4
            Lc:
                r4 = 0
                return r4
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final androidx.datastore.preferences.protobuf.AbstractC2835h.f g() throws java.io.IOException {
                r4 = this;
                int r0 = r4.B()
                byte[] r1 = r4.f30677e
                if (r0 <= 0) goto L19
                int r2 = r4.f30678f
                int r3 = r4.f30680h
                int r2 = r2 - r3
                if (r0 > r2) goto L19
                androidx.datastore.preferences.protobuf.h$f r1 = androidx.datastore.preferences.protobuf.AbstractC2835h.f(r1, r3, r0)
                int r2 = r4.f30680h
                int r2 = r2 + r0
                r4.f30680h = r2
                return r1
            L19:
                if (r0 != 0) goto L1e
                androidx.datastore.preferences.protobuf.h$f r4 = androidx.datastore.preferences.protobuf.AbstractC2835h.f30667b
                return r4
            L1e:
                if (r0 <= 0) goto L2f
                int r2 = r4.f30678f
                int r3 = r4.f30680h
                int r2 = r2 - r3
                if (r0 > r2) goto L2f
                int r0 = r0 + r3
                r4.f30680h = r0
                byte[] r4 = java.util.Arrays.copyOfRange(r1, r3, r0)
                goto L35
            L2f:
                if (r0 > 0) goto L42
                if (r0 != 0) goto L3d
                byte[] r4 = androidx.datastore.preferences.protobuf.C2851y.f30769b
            L35:
                androidx.datastore.preferences.protobuf.h$f r0 = androidx.datastore.preferences.protobuf.AbstractC2835h.f30667b
                androidx.datastore.preferences.protobuf.h$f r0 = new androidx.datastore.preferences.protobuf.h$f
                r0.<init>(r4)
                return r0
            L3d:
                androidx.datastore.preferences.protobuf.z r4 = androidx.datastore.preferences.protobuf.C2852z.d()
                throw r4
            L42:
                androidx.datastore.preferences.protobuf.z r4 = androidx.datastore.preferences.protobuf.C2852z.e()
                throw r4
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final double h() throws java.io.IOException {
                r2 = this;
                long r0 = r2.A()
                double r0 = java.lang.Double.longBitsToDouble(r0)
                return r0
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final int i() throws java.io.IOException {
                r0 = this;
                int r0 = r0.B()
                return r0
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final int j() throws java.io.IOException {
                r0 = this;
                int r0 = r0.z()
                return r0
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final long k() throws java.io.IOException {
                r2 = this;
                long r0 = r2.A()
                return r0
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final float l() throws java.io.IOException {
                r0 = this;
                int r0 = r0.z()
                float r0 = java.lang.Float.intBitsToFloat(r0)
                return r0
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final int m() throws java.io.IOException {
                r0 = this;
                int r0 = r0.B()
                return r0
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final long n() throws java.io.IOException {
                r2 = this;
                long r0 = r2.C()
                return r0
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final int o() throws java.io.IOException {
                r0 = this;
                int r0 = r0.z()
                return r0
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final long p() throws java.io.IOException {
                r2 = this;
                long r0 = r2.A()
                return r0
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final int q() throws java.io.IOException {
                r1 = this;
                int r1 = r1.B()
                int r0 = r1 >>> 1
                r1 = r1 & 1
                int r1 = -r1
                r1 = r1 ^ r0
                return r1
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final long r() throws java.io.IOException {
                r6 = this;
                long r0 = r6.C()
                r6 = 1
                long r2 = r0 >>> r6
                r4 = 1
                long r0 = r0 & r4
                long r0 = -r0
                long r0 = r0 ^ r2
                return r0
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final java.lang.String s() throws java.io.IOException {
                r5 = this;
                int r0 = r5.B()
                if (r0 <= 0) goto L1c
                int r1 = r5.f30678f
                int r2 = r5.f30680h
                int r1 = r1 - r2
                if (r0 > r1) goto L1c
                java.lang.String r1 = new java.lang.String
                byte[] r3 = r5.f30677e
                java.nio.charset.Charset r4 = androidx.datastore.preferences.protobuf.C2851y.f30768a
                r1.<init>(r3, r2, r0, r4)
                int r2 = r5.f30680h
                int r2 = r2 + r0
                r5.f30680h = r2
                return r1
            L1c:
                if (r0 != 0) goto L21
                java.lang.String r5 = ""
                return r5
            L21:
                if (r0 >= 0) goto L28
                androidx.datastore.preferences.protobuf.z r5 = androidx.datastore.preferences.protobuf.C2852z.d()
                throw r5
            L28:
                androidx.datastore.preferences.protobuf.z r5 = androidx.datastore.preferences.protobuf.C2852z.e()
                throw r5
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final java.lang.String t() throws java.io.IOException {
                r4 = this;
                int r0 = r4.B()
                if (r0 <= 0) goto L1b
                int r1 = r4.f30678f
                int r2 = r4.f30680h
                int r1 = r1 - r2
                if (r0 > r1) goto L1b
                androidx.datastore.preferences.protobuf.p0$b r1 = androidx.datastore.preferences.protobuf.p0.f30748a
                byte[] r3 = r4.f30677e
                java.lang.String r1 = r1.a(r3, r2, r0)
                int r2 = r4.f30680h
                int r2 = r2 + r0
                r4.f30680h = r2
                return r1
            L1b:
                if (r0 != 0) goto L20
                java.lang.String r4 = ""
                return r4
            L20:
                if (r0 > 0) goto L27
                androidx.datastore.preferences.protobuf.z r4 = androidx.datastore.preferences.protobuf.C2852z.d()
                throw r4
            L27:
                androidx.datastore.preferences.protobuf.z r4 = androidx.datastore.preferences.protobuf.C2852z.e()
                throw r4
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final int u() throws java.io.IOException {
                r1 = this;
                boolean r0 = r1.c()
                if (r0 == 0) goto La
                r0 = 0
                r1.f30682j = r0
                return r0
            La:
                int r0 = r1.B()
                r1.f30682j = r0
                int r1 = r0 >>> 3
                if (r1 == 0) goto L15
                return r0
            L15:
                androidx.datastore.preferences.protobuf.z r1 = new androidx.datastore.preferences.protobuf.z
                java.lang.String r0 = "Protocol message contained an invalid tag (zero)."
                r1.<init>(r0)
                throw r1
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final int v() throws java.io.IOException {
                r0 = this;
                int r0 = r0.B()
                return r0
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final long w() throws java.io.IOException {
                r2 = this;
                long r0 = r2.C()
                return r0
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final boolean x(int r6) throws java.io.IOException {
                r5 = this;
                r0 = r6 & 7
                r1 = 1
                r2 = 0
                if (r0 == 0) goto L36
                if (r0 == r1) goto L30
                r3 = 2
                if (r0 == r3) goto L28
                r3 = 4
                r4 = 3
                if (r0 == r4) goto L1e
                if (r0 == r3) goto L1d
                r6 = 5
                if (r0 != r6) goto L18
                r5.F(r3)
                return r1
            L18:
                androidx.datastore.preferences.protobuf.z$a r5 = androidx.datastore.preferences.protobuf.C2852z.b()
                throw r5
            L1d:
                return r2
            L1e:
                r5.y()
                int r6 = r6 >>> r4
                int r6 = r6 << r4
                r6 = r6 | r3
                r5.a(r6)
                return r1
            L28:
                int r6 = r5.B()
                r5.F(r6)
                return r1
            L30:
                r6 = 8
                r5.F(r6)
                return r1
            L36:
                int r6 = r5.f30678f
                int r0 = r5.f30680h
                int r6 = r6 - r0
                byte[] r0 = r5.f30677e
                r3 = 10
                if (r6 < r3) goto L56
            L41:
                if (r2 >= r3) goto L51
                int r6 = r5.f30680h
                int r4 = r6 + 1
                r5.f30680h = r4
                r6 = r0[r6]
                if (r6 < 0) goto L4e
                goto L66
            L4e:
                int r2 = r2 + 1
                goto L41
            L51:
                androidx.datastore.preferences.protobuf.z r5 = androidx.datastore.preferences.protobuf.C2852z.c()
                throw r5
            L56:
                if (r2 >= r3) goto L6f
                int r6 = r5.f30680h
                int r4 = r5.f30678f
                if (r6 == r4) goto L6a
                int r4 = r6 + 1
                r5.f30680h = r4
                r6 = r0[r6]
                if (r6 < 0) goto L67
            L66:
                return r1
            L67:
                int r2 = r2 + 1
                goto L56
            L6a:
                androidx.datastore.preferences.protobuf.z r5 = androidx.datastore.preferences.protobuf.C2852z.e()
                throw r5
            L6f:
                androidx.datastore.preferences.protobuf.z r5 = androidx.datastore.preferences.protobuf.C2852z.c()
                throw r5
        }

        public final int z() throws java.io.IOException {
                r3 = this;
                int r0 = r3.f30680h
                int r1 = r3.f30678f
                int r1 = r1 - r0
                r2 = 4
                if (r1 < r2) goto L2e
                int r1 = r0 + 4
                r3.f30680h = r1
                byte[] r3 = r3.f30677e
                r1 = r3[r0]
                r1 = r1 & 255(0xff, float:3.57E-43)
                int r2 = r0 + 1
                r2 = r3[r2]
                r2 = r2 & 255(0xff, float:3.57E-43)
                int r2 = r2 << 8
                r1 = r1 | r2
                int r2 = r0 + 2
                r2 = r3[r2]
                r2 = r2 & 255(0xff, float:3.57E-43)
                int r2 = r2 << 16
                r1 = r1 | r2
                int r0 = r0 + 3
                r3 = r3[r0]
                r3 = r3 & 255(0xff, float:3.57E-43)
                int r3 = r3 << 24
                r3 = r3 | r1
                return r3
            L2e:
                androidx.datastore.preferences.protobuf.z r3 = androidx.datastore.preferences.protobuf.C2852z.e()
                throw r3
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends androidx.datastore.preferences.protobuf.AbstractC2836i {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final java.io.FileInputStream f30684e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final byte[] f30685f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f30686g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f30687h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f30688i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f30689j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f30690k;
        public int l;

        public b(java.io.FileInputStream r2) {
                r1 = this;
                r1.<init>()
                r0 = 2147483647(0x7fffffff, float:NaN)
                r1.l = r0
                java.nio.charset.Charset r0 = androidx.datastore.preferences.protobuf.C2851y.f30768a
                r1.f30684e = r2
                r2 = 4096(0x1000, float:5.74E-42)
                byte[] r2 = new byte[r2]
                r1.f30685f = r2
                r2 = 0
                r1.f30686g = r2
                r1.f30688i = r2
                r1.f30690k = r2
                return
        }

        public final byte[] A(int r8) throws java.io.IOException {
                r7 = this;
                if (r8 != 0) goto L5
                byte[] r7 = androidx.datastore.preferences.protobuf.C2851y.f30769b
                return r7
            L5:
                if (r8 < 0) goto L74
                int r0 = r7.f30690k
                int r1 = r7.f30688i
                int r2 = r0 + r1
                int r2 = r2 + r8
                int r3 = r7.f30675c
                int r3 = r2 - r3
                if (r3 > 0) goto L6c
                int r3 = r7.l
                if (r2 > r3) goto L62
                int r0 = r7.f30686g
                int r0 = r0 - r1
                int r1 = r8 - r0
                java.io.FileInputStream r2 = r7.f30684e
                r3 = 1
                r4 = 4096(0x1000, float:5.74E-42)
                if (r1 < r4) goto L31
                int r4 = r2.available()     // Catch: androidx.datastore.preferences.protobuf.C2852z -> L2d
                if (r1 > r4) goto L2b
                goto L31
            L2b:
                r7 = 0
                return r7
            L2d:
                r7 = move-exception
                r7.f30770a = r3
                throw r7
            L31:
                byte[] r1 = new byte[r8]
                int r4 = r7.f30688i
                byte[] r5 = r7.f30685f
                r6 = 0
                java.lang.System.arraycopy(r5, r4, r1, r6, r0)
                int r4 = r7.f30690k
                int r5 = r7.f30686g
                int r4 = r4 + r5
                r7.f30690k = r4
                r7.f30688i = r6
                r7.f30686g = r6
            L46:
                if (r0 >= r8) goto L61
                int r4 = r8 - r0
                int r4 = r2.read(r1, r0, r4)     // Catch: androidx.datastore.preferences.protobuf.C2852z -> L5d
                r5 = -1
                if (r4 == r5) goto L58
                int r5 = r7.f30690k
                int r5 = r5 + r4
                r7.f30690k = r5
                int r0 = r0 + r4
                goto L46
            L58:
                androidx.datastore.preferences.protobuf.z r7 = androidx.datastore.preferences.protobuf.C2852z.e()
                throw r7
            L5d:
                r7 = move-exception
                r7.f30770a = r3
                throw r7
            L61:
                return r1
            L62:
                int r3 = r3 - r0
                int r3 = r3 - r1
                r7.J(r3)
                androidx.datastore.preferences.protobuf.z r7 = androidx.datastore.preferences.protobuf.C2852z.e()
                throw r7
            L6c:
                androidx.datastore.preferences.protobuf.z r7 = new androidx.datastore.preferences.protobuf.z
                java.lang.String r8 = "Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit."
                r7.<init>(r8)
                throw r7
            L74:
                androidx.datastore.preferences.protobuf.z r7 = androidx.datastore.preferences.protobuf.C2852z.d()
                throw r7
        }

        public final java.util.ArrayList B(int r7) throws java.io.IOException {
                r6 = this;
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
            L5:
                if (r7 <= 0) goto L2e
                r1 = 4096(0x1000, float:5.74E-42)
                int r1 = java.lang.Math.min(r7, r1)
                byte[] r2 = new byte[r1]
                r3 = 0
            L10:
                if (r3 >= r1) goto L29
                java.io.FileInputStream r4 = r6.f30684e
                int r5 = r1 - r3
                int r4 = r4.read(r2, r3, r5)
                r5 = -1
                if (r4 == r5) goto L24
                int r5 = r6.f30690k
                int r5 = r5 + r4
                r6.f30690k = r5
                int r3 = r3 + r4
                goto L10
            L24:
                androidx.datastore.preferences.protobuf.z r6 = androidx.datastore.preferences.protobuf.C2852z.e()
                throw r6
            L29:
                int r7 = r7 - r1
                r0.add(r2)
                goto L5
            L2e:
                return r0
        }

        public final int C() throws java.io.IOException {
                r3 = this;
                int r0 = r3.f30688i
                int r1 = r3.f30686g
                int r1 = r1 - r0
                r2 = 4
                if (r1 >= r2) goto Ld
                r3.I(r2)
                int r0 = r3.f30688i
            Ld:
                int r1 = r0 + 4
                r3.f30688i = r1
                byte[] r3 = r3.f30685f
                r1 = r3[r0]
                r1 = r1 & 255(0xff, float:3.57E-43)
                int r2 = r0 + 1
                r2 = r3[r2]
                r2 = r2 & 255(0xff, float:3.57E-43)
                int r2 = r2 << 8
                r1 = r1 | r2
                int r2 = r0 + 2
                r2 = r3[r2]
                r2 = r2 & 255(0xff, float:3.57E-43)
                int r2 = r2 << 16
                r1 = r1 | r2
                int r0 = r0 + 3
                r3 = r3[r0]
                r3 = r3 & 255(0xff, float:3.57E-43)
                int r3 = r3 << 24
                r3 = r3 | r1
                return r3
        }

        public final long D() throws java.io.IOException {
                r9 = this;
                int r0 = r9.f30688i
                int r1 = r9.f30686g
                int r1 = r1 - r0
                r2 = 8
                if (r1 >= r2) goto Le
                r9.I(r2)
                int r0 = r9.f30688i
            Le:
                int r1 = r0 + 8
                r9.f30688i = r1
                byte[] r9 = r9.f30685f
                r1 = r9[r0]
                long r3 = (long) r1
                r5 = 255(0xff, double:1.26E-321)
                long r3 = r3 & r5
                int r1 = r0 + 1
                r1 = r9[r1]
                long r7 = (long) r1
                long r7 = r7 & r5
                long r1 = r7 << r2
                long r1 = r1 | r3
                int r3 = r0 + 2
                r3 = r9[r3]
                long r3 = (long) r3
                long r3 = r3 & r5
                r7 = 16
                long r3 = r3 << r7
                long r1 = r1 | r3
                int r3 = r0 + 3
                r3 = r9[r3]
                long r3 = (long) r3
                long r3 = r3 & r5
                r7 = 24
                long r3 = r3 << r7
                long r1 = r1 | r3
                int r3 = r0 + 4
                r3 = r9[r3]
                long r3 = (long) r3
                long r3 = r3 & r5
                r7 = 32
                long r3 = r3 << r7
                long r1 = r1 | r3
                int r3 = r0 + 5
                r3 = r9[r3]
                long r3 = (long) r3
                long r3 = r3 & r5
                r7 = 40
                long r3 = r3 << r7
                long r1 = r1 | r3
                int r3 = r0 + 6
                r3 = r9[r3]
                long r3 = (long) r3
                long r3 = r3 & r5
                r7 = 48
                long r3 = r3 << r7
                long r1 = r1 | r3
                int r0 = r0 + 7
                r9 = r9[r0]
                long r3 = (long) r9
                long r3 = r3 & r5
                r9 = 56
                long r3 = r3 << r9
                long r0 = r1 | r3
                return r0
        }

        public final int E() throws java.io.IOException {
                r7 = this;
                int r0 = r7.f30688i
                int r1 = r7.f30686g
                if (r1 != r0) goto L7
                goto L6b
            L7:
                int r2 = r0 + 1
                byte[] r3 = r7.f30685f
                r4 = r3[r0]
                if (r4 < 0) goto L12
                r7.f30688i = r2
                return r4
            L12:
                int r1 = r1 - r2
                r5 = 9
                if (r1 >= r5) goto L18
                goto L6b
            L18:
                int r1 = r0 + 2
                r2 = r3[r2]
                int r2 = r2 << 7
                r2 = r2 ^ r4
                if (r2 >= 0) goto L24
                r0 = r2 ^ (-128(0xffffffffffffff80, float:NaN))
                goto L79
            L24:
                int r4 = r0 + 3
                r1 = r3[r1]
                int r1 = r1 << 14
                r1 = r1 ^ r2
                if (r1 < 0) goto L31
                r0 = r1 ^ 16256(0x3f80, float:2.278E-41)
            L2f:
                r1 = r4
                goto L79
            L31:
                int r2 = r0 + 4
                r4 = r3[r4]
                int r4 = r4 << 21
                r1 = r1 ^ r4
                if (r1 >= 0) goto L40
                r0 = -2080896(0xffffffffffe03f80, float:NaN)
                r0 = r0 ^ r1
            L3e:
                r1 = r2
                goto L79
            L40:
                int r4 = r0 + 5
                r2 = r3[r2]
                int r5 = r2 << 28
                r1 = r1 ^ r5
                r5 = 266354560(0xfe03f80, float:2.2112565E-29)
                r1 = r1 ^ r5
                if (r2 >= 0) goto L75
                int r2 = r0 + 6
                r4 = r3[r4]
                if (r4 >= 0) goto L77
                int r4 = r0 + 7
                r2 = r3[r2]
                if (r2 >= 0) goto L75
                int r2 = r0 + 8
                r4 = r3[r4]
                if (r4 >= 0) goto L77
                int r4 = r0 + 9
                r2 = r3[r2]
                if (r2 >= 0) goto L75
                int r0 = r0 + 10
                r2 = r3[r4]
                if (r2 >= 0) goto L71
            L6b:
                long r0 = r7.G()
                int r7 = (int) r0
                return r7
            L71:
                r6 = r1
                r1 = r0
                r0 = r6
                goto L79
            L75:
                r0 = r1
                goto L2f
            L77:
                r0 = r1
                goto L3e
            L79:
                r7.f30688i = r1
                return r0
        }

        public final long F() throws java.io.IOException {
                r12 = this;
                int r0 = r12.f30688i
                int r1 = r12.f30686g
                if (r1 != r0) goto L8
                goto Lb6
            L8:
                int r2 = r0 + 1
                byte[] r3 = r12.f30685f
                r4 = r3[r0]
                if (r4 < 0) goto L14
                r12.f30688i = r2
                long r0 = (long) r4
                return r0
            L14:
                int r1 = r1 - r2
                r5 = 9
                if (r1 >= r5) goto L1b
                goto Lb6
            L1b:
                int r1 = r0 + 2
                r2 = r3[r2]
                int r2 = r2 << 7
                r2 = r2 ^ r4
                if (r2 >= 0) goto L29
                r0 = r2 ^ (-128(0xffffffffffffff80, float:NaN))
                long r2 = (long) r0
                goto Lbd
            L29:
                int r4 = r0 + 3
                r1 = r3[r1]
                int r1 = r1 << 14
                r1 = r1 ^ r2
                if (r1 < 0) goto L38
                r0 = r1 ^ 16256(0x3f80, float:2.278E-41)
                long r2 = (long) r0
                r1 = r4
                goto Lbd
            L38:
                int r2 = r0 + 4
                r4 = r3[r4]
                int r4 = r4 << 21
                r1 = r1 ^ r4
                if (r1 >= 0) goto L4b
                r0 = -2080896(0xffffffffffe03f80, float:NaN)
                r0 = r0 ^ r1
                long r0 = (long) r0
            L46:
                r10 = r0
                r1 = r2
                r2 = r10
                goto Lbd
            L4b:
                long r4 = (long) r1
                int r1 = r0 + 5
                r2 = r3[r2]
                long r6 = (long) r2
                r2 = 28
                long r6 = r6 << r2
                long r4 = r4 ^ r6
                r6 = 0
                int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r2 < 0) goto L60
                r2 = 266354560(0xfe03f80, double:1.315966377E-315)
            L5e:
                long r2 = r2 ^ r4
                goto Lbd
            L60:
                int r2 = r0 + 6
                r1 = r3[r1]
                long r8 = (long) r1
                r1 = 35
                long r8 = r8 << r1
                long r4 = r4 ^ r8
                int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r1 >= 0) goto L74
                r0 = -34093383808(0xfffffff80fe03f80, double:NaN)
            L72:
                long r0 = r0 ^ r4
                goto L46
            L74:
                int r1 = r0 + 7
                r2 = r3[r2]
                long r8 = (long) r2
                r2 = 42
                long r8 = r8 << r2
                long r4 = r4 ^ r8
                int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r2 < 0) goto L87
                r2 = 4363953127296(0x3f80fe03f80, double:2.1560793202584E-311)
                goto L5e
            L87:
                int r2 = r0 + 8
                r1 = r3[r1]
                long r8 = (long) r1
                r1 = 49
                long r8 = r8 << r1
                long r4 = r4 ^ r8
                int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r1 >= 0) goto L9a
                r0 = -558586000294016(0xfffe03f80fe03f80, double:NaN)
                goto L72
            L9a:
                int r1 = r0 + 9
                r2 = r3[r2]
                long r8 = (long) r2
                r2 = 56
                long r8 = r8 << r2
                long r4 = r4 ^ r8
                r8 = 71499008037633920(0xfe03f80fe03f80, double:6.838959413692434E-304)
                long r4 = r4 ^ r8
                int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r2 >= 0) goto Lbc
                int r0 = r0 + 10
                r1 = r3[r1]
                long r1 = (long) r1
                int r1 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
                if (r1 >= 0) goto Lbb
            Lb6:
                long r0 = r12.G()
                return r0
            Lbb:
                r1 = r0
            Lbc:
                r2 = r4
            Lbd:
                r12.f30688i = r1
                return r2
        }

        public final long G() throws java.io.IOException {
                r6 = this;
                r0 = 0
                r2 = 0
            L3:
                r3 = 64
                if (r2 >= r3) goto L28
                int r3 = r6.f30688i
                int r4 = r6.f30686g
                if (r3 != r4) goto L11
                r3 = 1
                r6.I(r3)
            L11:
                int r3 = r6.f30688i
                int r4 = r3 + 1
                r6.f30688i = r4
                byte[] r4 = r6.f30685f
                r3 = r4[r3]
                r4 = r3 & 127(0x7f, float:1.78E-43)
                long r4 = (long) r4
                long r4 = r4 << r2
                long r0 = r0 | r4
                r3 = r3 & 128(0x80, float:1.8E-43)
                if (r3 != 0) goto L25
                return r0
            L25:
                int r2 = r2 + 7
                goto L3
            L28:
                androidx.datastore.preferences.protobuf.z r6 = androidx.datastore.preferences.protobuf.C2852z.c()
                throw r6
        }

        public final void H() {
                r3 = this;
                int r0 = r3.f30686g
                int r1 = r3.f30687h
                int r0 = r0 + r1
                r3.f30686g = r0
                int r1 = r3.f30690k
                int r1 = r1 + r0
                int r2 = r3.l
                if (r1 <= r2) goto L15
                int r1 = r1 - r2
                r3.f30687h = r1
                int r0 = r0 - r1
                r3.f30686g = r0
                return
            L15:
                r0 = 0
                r3.f30687h = r0
                return
        }

        public final void I(int r3) throws java.io.IOException {
                r2 = this;
                boolean r0 = r2.K(r3)
                if (r0 != 0) goto L1d
                int r0 = r2.f30675c
                int r1 = r2.f30690k
                int r0 = r0 - r1
                int r2 = r2.f30688i
                int r0 = r0 - r2
                if (r3 <= r0) goto L18
                androidx.datastore.preferences.protobuf.z r2 = new androidx.datastore.preferences.protobuf.z
                java.lang.String r3 = "Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit."
                r2.<init>(r3)
                throw r2
            L18:
                androidx.datastore.preferences.protobuf.z r2 = androidx.datastore.preferences.protobuf.C2852z.e()
                throw r2
            L1d:
                return
        }

        public final void J(int r10) throws java.io.IOException {
                r9 = this;
                int r0 = r9.f30686g
                int r1 = r9.f30688i
                int r0 = r0 - r1
                if (r10 > r0) goto Ld
                if (r10 < 0) goto Ld
                int r1 = r1 + r10
                r9.f30688i = r1
                return
            Ld:
                java.io.FileInputStream r2 = r9.f30684e
                if (r10 < 0) goto L9d
                int r3 = r9.f30690k
                int r4 = r3 + r1
                int r5 = r4 + r10
                int r6 = r9.l
                if (r5 > r6) goto L93
                r9.f30690k = r4
                r1 = 0
                r9.f30686g = r1
                r9.f30688i = r1
            L22:
                r1 = 1
                if (r0 >= r10) goto L6e
                int r3 = r10 - r0
                long r3 = (long) r3
                long r5 = r2.skip(r3)     // Catch: java.lang.Throwable -> L5f androidx.datastore.preferences.protobuf.C2852z -> L61
                r7 = 0
                int r7 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r7 < 0) goto L3c
                int r3 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
                if (r3 > 0) goto L3c
                if (r7 != 0) goto L39
                goto L6e
            L39:
                int r1 = (int) r5
                int r0 = r0 + r1
                goto L22
            L3c:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L5f
                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5f
                r1.<init>()     // Catch: java.lang.Throwable -> L5f
                java.lang.Class r2 = r2.getClass()     // Catch: java.lang.Throwable -> L5f
                r1.append(r2)     // Catch: java.lang.Throwable -> L5f
                java.lang.String r2 = "#skip returned invalid result: "
                r1.append(r2)     // Catch: java.lang.Throwable -> L5f
                r1.append(r5)     // Catch: java.lang.Throwable -> L5f
                java.lang.String r2 = "\nThe InputStream implementation is buggy."
                r1.append(r2)     // Catch: java.lang.Throwable -> L5f
                java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L5f
                r10.<init>(r1)     // Catch: java.lang.Throwable -> L5f
                throw r10     // Catch: java.lang.Throwable -> L5f
            L5f:
                r10 = move-exception
                goto L65
            L61:
                r10 = move-exception
                r10.f30770a = r1     // Catch: java.lang.Throwable -> L5f
                throw r10     // Catch: java.lang.Throwable -> L5f
            L65:
                int r1 = r9.f30690k
                int r1 = r1 + r0
                r9.f30690k = r1
                r9.H()
                throw r10
            L6e:
                int r2 = r9.f30690k
                int r2 = r2 + r0
                r9.f30690k = r2
                r9.H()
                if (r0 >= r10) goto L92
                int r0 = r9.f30686g
                int r2 = r9.f30688i
                int r2 = r0 - r2
                r9.f30688i = r0
                r9.I(r1)
            L83:
                int r0 = r10 - r2
                int r3 = r9.f30686g
                if (r0 <= r3) goto L90
                int r2 = r2 + r3
                r9.f30688i = r3
                r9.I(r1)
                goto L83
            L90:
                r9.f30688i = r0
            L92:
                return
            L93:
                int r6 = r6 - r3
                int r6 = r6 - r1
                r9.J(r6)
                androidx.datastore.preferences.protobuf.z r9 = androidx.datastore.preferences.protobuf.C2852z.e()
                throw r9
            L9d:
                androidx.datastore.preferences.protobuf.z r9 = androidx.datastore.preferences.protobuf.C2852z.d()
                throw r9
        }

        public final boolean K(int r7) throws java.io.IOException {
                r6 = this;
                int r0 = r6.f30688i
                int r1 = r0 + r7
                int r2 = r6.f30686g
                if (r1 <= r2) goto L87
                int r1 = r6.f30690k
                int r3 = r6.f30675c
                int r4 = r3 - r1
                int r4 = r4 - r0
                r5 = 0
                if (r7 <= r4) goto L13
                goto L5f
            L13:
                int r1 = r1 + r0
                int r1 = r1 + r7
                int r4 = r6.l
                if (r1 <= r4) goto L1a
                goto L5f
            L1a:
                byte[] r1 = r6.f30685f
                if (r0 <= 0) goto L30
                if (r2 <= r0) goto L24
                int r2 = r2 - r0
                java.lang.System.arraycopy(r1, r0, r1, r5, r2)
            L24:
                int r2 = r6.f30690k
                int r2 = r2 + r0
                r6.f30690k = r2
                int r2 = r6.f30686g
                int r2 = r2 - r0
                r6.f30686g = r2
                r6.f30688i = r5
            L30:
                int r0 = r6.f30686g
                int r2 = r1.length
                int r2 = r2 - r0
                int r4 = r6.f30690k
                int r3 = r3 - r4
                int r3 = r3 - r0
                int r2 = java.lang.Math.min(r2, r3)
                java.io.FileInputStream r3 = r6.f30684e
                r4 = 1
                int r0 = r3.read(r1, r0, r2)     // Catch: androidx.datastore.preferences.protobuf.C2852z -> L83
                if (r0 == 0) goto L60
                r2 = -1
                if (r0 < r2) goto L60
                int r1 = r1.length
                if (r0 > r1) goto L60
                if (r0 <= 0) goto L5f
                int r1 = r6.f30686g
                int r1 = r1 + r0
                r6.f30686g = r1
                r6.H()
                int r0 = r6.f30686g
                if (r0 < r7) goto L5a
                return r4
            L5a:
                boolean r6 = r6.K(r7)
                return r6
            L5f:
                return r5
            L60:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.StringBuilder r7 = new java.lang.StringBuilder
                r7.<init>()
                java.lang.Class r1 = r3.getClass()
                r7.append(r1)
                java.lang.String r1 = "#read(byte[]) returned invalid result: "
                r7.append(r1)
                r7.append(r0)
                java.lang.String r0 = "\nThe InputStream implementation is buggy."
                r7.append(r0)
                java.lang.String r7 = r7.toString()
                r6.<init>(r7)
                throw r6
            L83:
                r6 = move-exception
                r6.f30770a = r4
                throw r6
            L87:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "refillBuffer() called when "
                java.lang.String r1 = " bytes were already available in buffer"
                java.lang.String r7 = J3.C1358q.d(r7, r0, r1)
                r6.<init>(r7)
                throw r6
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final void a(int r1) throws androidx.datastore.preferences.protobuf.C2852z {
                r0 = this;
                int r0 = r0.f30689j
                if (r0 != r1) goto L5
                return
            L5:
                androidx.datastore.preferences.protobuf.z r0 = new androidx.datastore.preferences.protobuf.z
                java.lang.String r1 = "Protocol message end-group tag did not match expected tag."
                r0.<init>(r1)
                throw r0
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final int b() {
                r1 = this;
                int r0 = r1.f30690k
                int r1 = r1.f30688i
                int r0 = r0 + r1
                return r0
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final boolean c() throws java.io.IOException {
                r2 = this;
                int r0 = r2.f30688i
                int r1 = r2.f30686g
                if (r0 != r1) goto Le
                r0 = 1
                boolean r2 = r2.K(r0)
                if (r2 != 0) goto Le
                return r0
            Le:
                r2 = 0
                return r2
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final void d(int r1) {
                r0 = this;
                r0.l = r1
                r0.H()
                return
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final int e(int r3) throws androidx.datastore.preferences.protobuf.C2852z {
                r2 = this;
                if (r3 < 0) goto L21
                int r0 = r2.f30690k
                int r1 = r2.f30688i
                int r0 = r0 + r1
                int r0 = r0 + r3
                if (r0 < 0) goto L19
                int r3 = r2.l
                if (r0 > r3) goto L14
                r2.l = r0
                r2.H()
                return r3
            L14:
                androidx.datastore.preferences.protobuf.z r2 = androidx.datastore.preferences.protobuf.C2852z.e()
                throw r2
            L19:
                androidx.datastore.preferences.protobuf.z r2 = new androidx.datastore.preferences.protobuf.z
                java.lang.String r3 = "Failed to parse the message."
                r2.<init>(r3)
                throw r2
            L21:
                androidx.datastore.preferences.protobuf.z r2 = androidx.datastore.preferences.protobuf.C2852z.d()
                throw r2
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final boolean f() throws java.io.IOException {
                r4 = this;
                long r0 = r4.F()
                r2 = 0
                int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r4 == 0) goto Lc
                r4 = 1
                return r4
            Lc:
                r4 = 0
                return r4
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final androidx.datastore.preferences.protobuf.AbstractC2835h.f g() throws java.io.IOException {
                r7 = this;
                int r0 = r7.E()
                int r1 = r7.f30686g
                int r2 = r7.f30688i
                int r1 = r1 - r2
                byte[] r3 = r7.f30685f
                if (r0 > r1) goto L19
                if (r0 <= 0) goto L19
                androidx.datastore.preferences.protobuf.h$f r1 = androidx.datastore.preferences.protobuf.AbstractC2835h.f(r3, r2, r0)
                int r2 = r7.f30688i
                int r2 = r2 + r0
                r7.f30688i = r2
                return r1
            L19:
                if (r0 != 0) goto L1e
                androidx.datastore.preferences.protobuf.h$f r7 = androidx.datastore.preferences.protobuf.AbstractC2835h.f30667b
                return r7
            L1e:
                if (r0 < 0) goto L66
                byte[] r1 = r7.A(r0)
                r2 = 0
                if (r1 == 0) goto L2d
                int r7 = r1.length
                androidx.datastore.preferences.protobuf.h$f r7 = androidx.datastore.preferences.protobuf.AbstractC2835h.f(r1, r2, r7)
                return r7
            L2d:
                int r1 = r7.f30688i
                int r4 = r7.f30686g
                int r5 = r4 - r1
                int r6 = r7.f30690k
                int r6 = r6 + r4
                r7.f30690k = r6
                r7.f30688i = r2
                r7.f30686g = r2
                int r4 = r0 - r5
                java.util.ArrayList r7 = r7.B(r4)
                byte[] r0 = new byte[r0]
                java.lang.System.arraycopy(r3, r1, r0, r2, r5)
                java.util.Iterator r7 = r7.iterator()
            L4b:
                boolean r1 = r7.hasNext()
                if (r1 == 0) goto L5e
                java.lang.Object r1 = r7.next()
                byte[] r1 = (byte[]) r1
                int r3 = r1.length
                java.lang.System.arraycopy(r1, r2, r0, r5, r3)
                int r1 = r1.length
                int r5 = r5 + r1
                goto L4b
            L5e:
                androidx.datastore.preferences.protobuf.h$f r7 = androidx.datastore.preferences.protobuf.AbstractC2835h.f30667b
                androidx.datastore.preferences.protobuf.h$f r7 = new androidx.datastore.preferences.protobuf.h$f
                r7.<init>(r0)
                return r7
            L66:
                androidx.datastore.preferences.protobuf.z r7 = androidx.datastore.preferences.protobuf.C2852z.d()
                throw r7
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final double h() throws java.io.IOException {
                r2 = this;
                long r0 = r2.D()
                double r0 = java.lang.Double.longBitsToDouble(r0)
                return r0
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final int i() throws java.io.IOException {
                r0 = this;
                int r0 = r0.E()
                return r0
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final int j() throws java.io.IOException {
                r0 = this;
                int r0 = r0.C()
                return r0
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final long k() throws java.io.IOException {
                r2 = this;
                long r0 = r2.D()
                return r0
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final float l() throws java.io.IOException {
                r0 = this;
                int r0 = r0.C()
                float r0 = java.lang.Float.intBitsToFloat(r0)
                return r0
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final int m() throws java.io.IOException {
                r0 = this;
                int r0 = r0.E()
                return r0
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final long n() throws java.io.IOException {
                r2 = this;
                long r0 = r2.F()
                return r0
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final int o() throws java.io.IOException {
                r0 = this;
                int r0 = r0.C()
                return r0
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final long p() throws java.io.IOException {
                r2 = this;
                long r0 = r2.D()
                return r0
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final int q() throws java.io.IOException {
                r1 = this;
                int r1 = r1.E()
                int r0 = r1 >>> 1
                r1 = r1 & 1
                int r1 = -r1
                r1 = r1 ^ r0
                return r1
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final long r() throws java.io.IOException {
                r6 = this;
                long r0 = r6.F()
                r6 = 1
                long r2 = r0 >>> r6
                r4 = 1
                long r0 = r0 & r4
                long r0 = -r0
                long r0 = r0 ^ r2
                return r0
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final java.lang.String s() throws java.io.IOException {
                r5 = this;
                int r0 = r5.E()
                byte[] r1 = r5.f30685f
                if (r0 <= 0) goto L1c
                int r2 = r5.f30686g
                int r3 = r5.f30688i
                int r2 = r2 - r3
                if (r0 > r2) goto L1c
                java.lang.String r2 = new java.lang.String
                java.nio.charset.Charset r4 = androidx.datastore.preferences.protobuf.C2851y.f30768a
                r2.<init>(r1, r3, r0, r4)
                int r1 = r5.f30688i
                int r1 = r1 + r0
                r5.f30688i = r1
                return r2
            L1c:
                if (r0 != 0) goto L21
                java.lang.String r5 = ""
                return r5
            L21:
                if (r0 < 0) goto L45
                int r2 = r5.f30686g
                if (r0 > r2) goto L39
                r5.I(r0)
                java.lang.String r2 = new java.lang.String
                int r3 = r5.f30688i
                java.nio.charset.Charset r4 = androidx.datastore.preferences.protobuf.C2851y.f30768a
                r2.<init>(r1, r3, r0, r4)
                int r1 = r5.f30688i
                int r1 = r1 + r0
                r5.f30688i = r1
                return r2
            L39:
                java.lang.String r1 = new java.lang.String
                byte[] r5 = r5.z(r0)
                java.nio.charset.Charset r0 = androidx.datastore.preferences.protobuf.C2851y.f30768a
                r1.<init>(r5, r0)
                return r1
            L45:
                androidx.datastore.preferences.protobuf.z r5 = androidx.datastore.preferences.protobuf.C2852z.d()
                throw r5
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final java.lang.String t() throws java.io.IOException {
                r5 = this;
                int r0 = r5.E()
                int r1 = r5.f30688i
                int r2 = r5.f30686g
                int r3 = r2 - r1
                byte[] r4 = r5.f30685f
                if (r0 > r3) goto L15
                if (r0 <= 0) goto L15
                int r2 = r1 + r0
                r5.f30688i = r2
                goto L29
            L15:
                if (r0 != 0) goto L1a
                java.lang.String r5 = ""
                return r5
            L1a:
                if (r0 < 0) goto L30
                r1 = 0
                if (r0 > r2) goto L25
                r5.I(r0)
                r5.f30688i = r0
                goto L29
            L25:
                byte[] r4 = r5.z(r0)
            L29:
                androidx.datastore.preferences.protobuf.p0$b r5 = androidx.datastore.preferences.protobuf.p0.f30748a
                java.lang.String r5 = r5.a(r4, r1, r0)
                return r5
            L30:
                androidx.datastore.preferences.protobuf.z r5 = androidx.datastore.preferences.protobuf.C2852z.d()
                throw r5
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final int u() throws java.io.IOException {
                r1 = this;
                boolean r0 = r1.c()
                if (r0 == 0) goto La
                r0 = 0
                r1.f30689j = r0
                return r0
            La:
                int r0 = r1.E()
                r1.f30689j = r0
                int r1 = r0 >>> 3
                if (r1 == 0) goto L15
                return r0
            L15:
                androidx.datastore.preferences.protobuf.z r1 = new androidx.datastore.preferences.protobuf.z
                java.lang.String r0 = "Protocol message contained an invalid tag (zero)."
                r1.<init>(r0)
                throw r1
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final int v() throws java.io.IOException {
                r0 = this;
                int r0 = r0.E()
                return r0
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final long w() throws java.io.IOException {
                r2 = this;
                long r0 = r2.F()
                return r0
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final boolean x(int r6) throws java.io.IOException {
                r5 = this;
                r0 = r6 & 7
                r1 = 1
                r2 = 0
                if (r0 == 0) goto L36
                if (r0 == r1) goto L30
                r3 = 2
                if (r0 == r3) goto L28
                r3 = 4
                r4 = 3
                if (r0 == r4) goto L1e
                if (r0 == r3) goto L1d
                r6 = 5
                if (r0 != r6) goto L18
                r5.J(r3)
                return r1
            L18:
                androidx.datastore.preferences.protobuf.z$a r5 = androidx.datastore.preferences.protobuf.C2852z.b()
                throw r5
            L1d:
                return r2
            L1e:
                r5.y()
                int r6 = r6 >>> r4
                int r6 = r6 << r4
                r6 = r6 | r3
                r5.a(r6)
                return r1
            L28:
                int r6 = r5.E()
                r5.J(r6)
                return r1
            L30:
                r6 = 8
                r5.J(r6)
                return r1
            L36:
                int r6 = r5.f30686g
                int r0 = r5.f30688i
                int r6 = r6 - r0
                byte[] r0 = r5.f30685f
                r3 = 10
                if (r6 < r3) goto L56
            L41:
                if (r2 >= r3) goto L51
                int r6 = r5.f30688i
                int r4 = r6 + 1
                r5.f30688i = r4
                r6 = r0[r6]
                if (r6 < 0) goto L4e
                goto L6b
            L4e:
                int r2 = r2 + 1
                goto L41
            L51:
                androidx.datastore.preferences.protobuf.z r5 = androidx.datastore.preferences.protobuf.C2852z.c()
                throw r5
            L56:
                if (r2 >= r3) goto L6f
                int r6 = r5.f30688i
                int r4 = r5.f30686g
                if (r6 != r4) goto L61
                r5.I(r1)
            L61:
                int r6 = r5.f30688i
                int r4 = r6 + 1
                r5.f30688i = r4
                r6 = r0[r6]
                if (r6 < 0) goto L6c
            L6b:
                return r1
            L6c:
                int r2 = r2 + 1
                goto L56
            L6f:
                androidx.datastore.preferences.protobuf.z r5 = androidx.datastore.preferences.protobuf.C2852z.c()
                throw r5
        }

        public final byte[] z(int r5) throws java.io.IOException {
                r4 = this;
                byte[] r0 = r4.A(r5)
                if (r0 == 0) goto L7
                return r0
            L7:
                int r0 = r4.f30688i
                int r1 = r4.f30686g
                int r2 = r1 - r0
                int r3 = r4.f30690k
                int r3 = r3 + r1
                r4.f30690k = r3
                r1 = 0
                r4.f30688i = r1
                r4.f30686g = r1
                int r3 = r5 - r2
                java.util.ArrayList r3 = r4.B(r3)
                byte[] r5 = new byte[r5]
                byte[] r4 = r4.f30685f
                java.lang.System.arraycopy(r4, r0, r5, r1, r2)
                java.util.Iterator r4 = r3.iterator()
            L28:
                boolean r0 = r4.hasNext()
                if (r0 == 0) goto L3b
                java.lang.Object r0 = r4.next()
                byte[] r0 = (byte[]) r0
                int r3 = r0.length
                java.lang.System.arraycopy(r0, r1, r5, r2, r3)
                int r0 = r0.length
                int r2 = r2 + r0
                goto L28
            L3b:
                return r5
        }
    }

    public AbstractC2836i() {
            r1 = this;
            r1.<init>()
            r0 = 100
            r1.f30674b = r0
            r0 = 2147483647(0x7fffffff, float:NaN)
            r1.f30675c = r0
            return
    }

    public abstract void a(int r1) throws androidx.datastore.preferences.protobuf.C2852z;

    public abstract int b();

    public abstract boolean c() throws java.io.IOException;

    public abstract void d(int r1);

    public abstract int e(int r1) throws androidx.datastore.preferences.protobuf.C2852z;

    public abstract boolean f() throws java.io.IOException;

    public abstract androidx.datastore.preferences.protobuf.AbstractC2835h.f g() throws java.io.IOException;

    public abstract double h() throws java.io.IOException;

    public abstract int i() throws java.io.IOException;

    public abstract int j() throws java.io.IOException;

    public abstract long k() throws java.io.IOException;

    public abstract float l() throws java.io.IOException;

    public abstract int m() throws java.io.IOException;

    public abstract long n() throws java.io.IOException;

    public abstract int o() throws java.io.IOException;

    public abstract long p() throws java.io.IOException;

    public abstract int q() throws java.io.IOException;

    public abstract long r() throws java.io.IOException;

    public abstract java.lang.String s() throws java.io.IOException;

    public abstract java.lang.String t() throws java.io.IOException;

    public abstract int u() throws java.io.IOException;

    public abstract int v() throws java.io.IOException;

    public abstract long w() throws java.io.IOException;

    public abstract boolean x(int r1) throws java.io.IOException;

    public final void y() throws java.io.IOException {
            r3 = this;
        L0:
            int r0 = r3.u()
            if (r0 != 0) goto L7
            goto L1d
        L7:
            int r1 = r3.f30673a
            int r2 = r3.f30674b
            if (r1 >= r2) goto L1e
            int r1 = r1 + 1
            r3.f30673a = r1
            boolean r0 = r3.x(r0)
            int r1 = r3.f30673a
            int r1 = r1 + (-1)
            r3.f30673a = r1
            if (r0 != 0) goto L0
        L1d:
            return
        L1e:
            androidx.datastore.preferences.protobuf.z r3 = new androidx.datastore.preferences.protobuf.z
            java.lang.String r0 = "Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit."
            r3.<init>(r0)
            throw r3
    }
}
