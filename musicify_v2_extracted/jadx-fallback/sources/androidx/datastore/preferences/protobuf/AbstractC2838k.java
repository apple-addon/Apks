package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2838k extends androidx.datastore.preferences.protobuf.AbstractC2833f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.logging.Logger f30715b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f30716c = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.datastore.preferences.protobuf.C2839l f30717a;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a extends androidx.datastore.preferences.protobuf.AbstractC2838k {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f30718d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f30719e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f30720f;

        public a(int r2) {
                r1 = this;
                r1.<init>()
                if (r2 < 0) goto L13
                r0 = 20
                int r2 = java.lang.Math.max(r2, r0)
                byte[] r2 = new byte[r2]
                r1.f30718d = r2
                int r2 = r2.length
                r1.f30719e = r2
                return
            L13:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = "bufferSize must be >= 0"
                r1.<init>(r2)
                throw r1
        }

        public final void H(int r6) {
                r5 = this;
                int r0 = r5.f30720f
                int r1 = r0 + 1
                r5.f30720f = r1
                r2 = r6 & 255(0xff, float:3.57E-43)
                byte r2 = (byte) r2
                byte[] r3 = r5.f30718d
                r3[r0] = r2
                int r2 = r0 + 2
                r5.f30720f = r2
                int r4 = r6 >> 8
                r4 = r4 & 255(0xff, float:3.57E-43)
                byte r4 = (byte) r4
                r3[r1] = r4
                int r1 = r0 + 3
                r5.f30720f = r1
                int r4 = r6 >> 16
                r4 = r4 & 255(0xff, float:3.57E-43)
                byte r4 = (byte) r4
                r3[r2] = r4
                int r0 = r0 + 4
                r5.f30720f = r0
                int r5 = r6 >> 24
                r5 = r5 & 255(0xff, float:3.57E-43)
                byte r5 = (byte) r5
                r3[r1] = r5
                return
        }

        public final void I(long r10) {
                r9 = this;
                int r0 = r9.f30720f
                int r1 = r0 + 1
                r9.f30720f = r1
                r2 = 255(0xff, double:1.26E-321)
                long r4 = r10 & r2
                int r4 = (int) r4
                byte r4 = (byte) r4
                byte[] r5 = r9.f30718d
                r5[r0] = r4
                int r4 = r0 + 2
                r9.f30720f = r4
                r6 = 8
                long r7 = r10 >> r6
                long r7 = r7 & r2
                int r7 = (int) r7
                byte r7 = (byte) r7
                r5[r1] = r7
                int r1 = r0 + 3
                r9.f30720f = r1
                r7 = 16
                long r7 = r10 >> r7
                long r7 = r7 & r2
                int r7 = (int) r7
                byte r7 = (byte) r7
                r5[r4] = r7
                int r4 = r0 + 4
                r9.f30720f = r4
                r7 = 24
                long r7 = r10 >> r7
                long r2 = r2 & r7
                int r2 = (int) r2
                byte r2 = (byte) r2
                r5[r1] = r2
                int r1 = r0 + 5
                r9.f30720f = r1
                r2 = 32
                long r2 = r10 >> r2
                int r2 = (int) r2
                r2 = r2 & 255(0xff, float:3.57E-43)
                byte r2 = (byte) r2
                r5[r4] = r2
                int r2 = r0 + 6
                r9.f30720f = r2
                r3 = 40
                long r3 = r10 >> r3
                int r3 = (int) r3
                r3 = r3 & 255(0xff, float:3.57E-43)
                byte r3 = (byte) r3
                r5[r1] = r3
                int r1 = r0 + 7
                r9.f30720f = r1
                r3 = 48
                long r3 = r10 >> r3
                int r3 = (int) r3
                r3 = r3 & 255(0xff, float:3.57E-43)
                byte r3 = (byte) r3
                r5[r2] = r3
                int r0 = r0 + r6
                r9.f30720f = r0
                r9 = 56
                long r9 = r10 >> r9
                int r9 = (int) r9
                r9 = r9 & 255(0xff, float:3.57E-43)
                byte r9 = (byte) r9
                r5[r1] = r9
                return
        }

        public final void J(int r1, int r2) {
                r0 = this;
                int r1 = r1 << 3
                r1 = r1 | r2
                r0.K(r1)
                return
        }

        public final void K(int r5) {
                r4 = this;
                boolean r0 = androidx.datastore.preferences.protobuf.AbstractC2838k.f30716c
                byte[] r1 = r4.f30718d
                if (r0 == 0) goto L28
            L6:
                r0 = r5 & (-128(0xffffffffffffff80, float:NaN))
                if (r0 != 0) goto L16
                int r0 = r4.f30720f
                int r2 = r0 + 1
                r4.f30720f = r2
                long r2 = (long) r0
                byte r4 = (byte) r5
                androidx.datastore.preferences.protobuf.o0.j(r1, r2, r4)
                return
            L16:
                int r0 = r4.f30720f
                int r2 = r0 + 1
                r4.f30720f = r2
                long r2 = (long) r0
                r0 = r5 | 128(0x80, float:1.8E-43)
                r0 = r0 & 255(0xff, float:3.57E-43)
                byte r0 = (byte) r0
                androidx.datastore.preferences.protobuf.o0.j(r1, r2, r0)
                int r5 = r5 >>> 7
                goto L6
            L28:
                r0 = r5 & (-128(0xffffffffffffff80, float:NaN))
                if (r0 != 0) goto L36
                int r0 = r4.f30720f
                int r2 = r0 + 1
                r4.f30720f = r2
                byte r4 = (byte) r5
                r1[r0] = r4
                return
            L36:
                int r0 = r4.f30720f
                int r2 = r0 + 1
                r4.f30720f = r2
                r2 = r5 | 128(0x80, float:1.8E-43)
                r2 = r2 & 255(0xff, float:3.57E-43)
                byte r2 = (byte) r2
                r1[r0] = r2
                int r5 = r5 >>> 7
                goto L28
        }

        public final void L(long r10) {
                r9 = this;
                boolean r0 = androidx.datastore.preferences.protobuf.AbstractC2838k.f30716c
                r1 = 7
                r2 = 0
                r4 = -128(0xffffffffffffff80, double:NaN)
                byte[] r6 = r9.f30718d
                if (r0 == 0) goto L30
            Lb:
                long r7 = r10 & r4
                int r0 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
                if (r0 != 0) goto L1e
                int r0 = r9.f30720f
                int r1 = r0 + 1
                r9.f30720f = r1
                long r0 = (long) r0
                int r9 = (int) r10
                byte r9 = (byte) r9
                androidx.datastore.preferences.protobuf.o0.j(r6, r0, r9)
                return
            L1e:
                int r0 = r9.f30720f
                int r7 = r0 + 1
                r9.f30720f = r7
                long r7 = (long) r0
                int r0 = (int) r10
                r0 = r0 | 128(0x80, float:1.8E-43)
                r0 = r0 & 255(0xff, float:3.57E-43)
                byte r0 = (byte) r0
                androidx.datastore.preferences.protobuf.o0.j(r6, r7, r0)
                long r10 = r10 >>> r1
                goto Lb
            L30:
                long r7 = r10 & r4
                int r0 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
                if (r0 != 0) goto L41
                int r0 = r9.f30720f
                int r1 = r0 + 1
                r9.f30720f = r1
                int r9 = (int) r10
                byte r9 = (byte) r9
                r6[r0] = r9
                return
            L41:
                int r0 = r9.f30720f
                int r7 = r0 + 1
                r9.f30720f = r7
                int r7 = (int) r10
                r7 = r7 | 128(0x80, float:1.8E-43)
                r7 = r7 & 255(0xff, float:3.57E-43)
                byte r7 = (byte) r7
                r6[r0] = r7
                long r10 = r10 >>> r1
                goto L30
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.k$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends androidx.datastore.preferences.protobuf.AbstractC2838k {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f30721d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f30722e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f30723f;

        public b(byte[] r3, int r4) {
                r2 = this;
                r2.<init>()
                int r0 = r3.length
                int r0 = r0 - r4
                r0 = r0 | r4
                r1 = 0
                if (r0 < 0) goto L10
                r2.f30721d = r3
                r2.f30723f = r1
                r2.f30722e = r4
                return
            L10:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                int r3 = r3.length
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
                java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
                java.lang.Object[] r3 = new java.lang.Object[]{r3, r0, r4}
                java.lang.String r4 = "Array range is invalid. Buffer.length=%d, offset=%d, length=%d"
                java.lang.String r3 = java.lang.String.format(r4, r3)
                r2.<init>(r3)
                throw r2
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void A(int r2, java.lang.String r3) throws java.io.IOException {
                r1 = this;
                r0 = 2
                r1.C(r2, r0)
                r1.B(r3)
                return
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void B(java.lang.String r7) throws java.io.IOException {
                r6 = this;
                int r0 = r6.f30723f
                int r1 = r7.length()     // Catch: androidx.datastore.preferences.protobuf.p0.d -> L30 java.lang.IndexOutOfBoundsException -> L45
                int r1 = r1 * 3
                int r1 = androidx.datastore.preferences.protobuf.AbstractC2838k.i(r1)     // Catch: androidx.datastore.preferences.protobuf.p0.d -> L30 java.lang.IndexOutOfBoundsException -> L45
                int r2 = r7.length()     // Catch: androidx.datastore.preferences.protobuf.p0.d -> L30 java.lang.IndexOutOfBoundsException -> L45
                int r2 = androidx.datastore.preferences.protobuf.AbstractC2838k.i(r2)     // Catch: androidx.datastore.preferences.protobuf.p0.d -> L30 java.lang.IndexOutOfBoundsException -> L45
                int r3 = r6.f30722e
                byte[] r4 = r6.f30721d
                if (r2 != r1) goto L32
                int r1 = r0 + r2
                r6.f30723f = r1     // Catch: androidx.datastore.preferences.protobuf.p0.d -> L30 java.lang.IndexOutOfBoundsException -> L45
                int r3 = r3 - r1
                androidx.datastore.preferences.protobuf.p0$b r5 = androidx.datastore.preferences.protobuf.p0.f30748a     // Catch: androidx.datastore.preferences.protobuf.p0.d -> L30 java.lang.IndexOutOfBoundsException -> L45
                int r1 = r5.b(r7, r4, r1, r3)     // Catch: androidx.datastore.preferences.protobuf.p0.d -> L30 java.lang.IndexOutOfBoundsException -> L45
                r6.f30723f = r0     // Catch: androidx.datastore.preferences.protobuf.p0.d -> L30 java.lang.IndexOutOfBoundsException -> L45
                int r3 = r1 - r0
                int r3 = r3 - r2
                r6.E(r3)     // Catch: androidx.datastore.preferences.protobuf.p0.d -> L30 java.lang.IndexOutOfBoundsException -> L45
                r6.f30723f = r1     // Catch: androidx.datastore.preferences.protobuf.p0.d -> L30 java.lang.IndexOutOfBoundsException -> L45
                return
            L30:
                r1 = move-exception
                goto L4c
            L32:
                int r1 = androidx.datastore.preferences.protobuf.p0.a(r7)     // Catch: androidx.datastore.preferences.protobuf.p0.d -> L30 java.lang.IndexOutOfBoundsException -> L45
                r6.E(r1)     // Catch: androidx.datastore.preferences.protobuf.p0.d -> L30 java.lang.IndexOutOfBoundsException -> L45
                int r1 = r6.f30723f     // Catch: androidx.datastore.preferences.protobuf.p0.d -> L30 java.lang.IndexOutOfBoundsException -> L45
                int r3 = r3 - r1
                androidx.datastore.preferences.protobuf.p0$b r2 = androidx.datastore.preferences.protobuf.p0.f30748a     // Catch: androidx.datastore.preferences.protobuf.p0.d -> L30 java.lang.IndexOutOfBoundsException -> L45
                int r1 = r2.b(r7, r4, r1, r3)     // Catch: androidx.datastore.preferences.protobuf.p0.d -> L30 java.lang.IndexOutOfBoundsException -> L45
                r6.f30723f = r1     // Catch: androidx.datastore.preferences.protobuf.p0.d -> L30 java.lang.IndexOutOfBoundsException -> L45
                return
            L45:
                r6 = move-exception
                androidx.datastore.preferences.protobuf.k$c r7 = new androidx.datastore.preferences.protobuf.k$c
                r7.<init>(r6)
                throw r7
            L4c:
                r6.f30723f = r0
                r6.k(r7, r1)
                return
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void C(int r1, int r2) throws java.io.IOException {
                r0 = this;
                int r1 = r1 << 3
                r1 = r1 | r2
                r0.E(r1)
                return
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void D(int r2, int r3) throws java.io.IOException {
                r1 = this;
                r0 = 0
                r1.C(r2, r0)
                r1.E(r3)
                return
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void E(int r4) throws java.io.IOException {
                r3 = this;
            L0:
                r0 = r4 & (-128(0xffffffffffffff80, float:NaN))
                byte[] r1 = r3.f30721d
                if (r0 != 0) goto L12
                int r0 = r3.f30723f     // Catch: java.lang.IndexOutOfBoundsException -> L10
                int r2 = r0 + 1
                r3.f30723f = r2     // Catch: java.lang.IndexOutOfBoundsException -> L10
                byte r4 = (byte) r4     // Catch: java.lang.IndexOutOfBoundsException -> L10
                r1[r0] = r4     // Catch: java.lang.IndexOutOfBoundsException -> L10
                return
            L10:
                r4 = move-exception
                goto L22
            L12:
                int r0 = r3.f30723f     // Catch: java.lang.IndexOutOfBoundsException -> L10
                int r2 = r0 + 1
                r3.f30723f = r2     // Catch: java.lang.IndexOutOfBoundsException -> L10
                r2 = r4 | 128(0x80, float:1.8E-43)
                r2 = r2 & 255(0xff, float:3.57E-43)
                byte r2 = (byte) r2     // Catch: java.lang.IndexOutOfBoundsException -> L10
                r1[r0] = r2     // Catch: java.lang.IndexOutOfBoundsException -> L10
                int r4 = r4 >>> 7
                goto L0
            L22:
                androidx.datastore.preferences.protobuf.k$c r0 = new androidx.datastore.preferences.protobuf.k$c
                int r1 = r3.f30723f
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                int r3 = r3.f30722e
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                r2 = 1
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                java.lang.Object[] r3 = new java.lang.Object[]{r1, r3, r2}
                java.lang.String r1 = "Pos: %d, limit: %d, len: %d"
                java.lang.String r3 = java.lang.String.format(r1, r3)
                r0.<init>(r3, r4)
                throw r0
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void F(int r2, long r3) throws java.io.IOException {
                r1 = this;
                r0 = 0
                r1.C(r2, r0)
                r1.G(r3)
                return
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void G(long r11) throws java.io.IOException {
                r10 = this;
                boolean r0 = androidx.datastore.preferences.protobuf.AbstractC2838k.f30716c
                int r1 = r10.f30722e
                r2 = 7
                r3 = 0
                r5 = -128(0xffffffffffffff80, double:NaN)
                byte[] r7 = r10.f30721d
                if (r0 == 0) goto L3a
                int r0 = r10.f30723f
                int r0 = r1 - r0
                r8 = 10
                if (r0 < r8) goto L3a
            L15:
                long r0 = r11 & r5
                int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
                if (r0 != 0) goto L28
                int r0 = r10.f30723f
                int r1 = r0 + 1
                r10.f30723f = r1
                long r0 = (long) r0
                int r10 = (int) r11
                byte r10 = (byte) r10
                androidx.datastore.preferences.protobuf.o0.j(r7, r0, r10)
                return
            L28:
                int r0 = r10.f30723f
                int r1 = r0 + 1
                r10.f30723f = r1
                long r0 = (long) r0
                int r8 = (int) r11
                r8 = r8 | 128(0x80, float:1.8E-43)
                r8 = r8 & 255(0xff, float:3.57E-43)
                byte r8 = (byte) r8
                androidx.datastore.preferences.protobuf.o0.j(r7, r0, r8)
                long r11 = r11 >>> r2
                goto L15
            L3a:
                long r8 = r11 & r5
                int r0 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
                if (r0 != 0) goto L4d
                int r0 = r10.f30723f     // Catch: java.lang.IndexOutOfBoundsException -> L4b
                int r2 = r0 + 1
                r10.f30723f = r2     // Catch: java.lang.IndexOutOfBoundsException -> L4b
                int r11 = (int) r11     // Catch: java.lang.IndexOutOfBoundsException -> L4b
                byte r11 = (byte) r11     // Catch: java.lang.IndexOutOfBoundsException -> L4b
                r7[r0] = r11     // Catch: java.lang.IndexOutOfBoundsException -> L4b
                return
            L4b:
                r11 = move-exception
                goto L5d
            L4d:
                int r0 = r10.f30723f     // Catch: java.lang.IndexOutOfBoundsException -> L4b
                int r8 = r0 + 1
                r10.f30723f = r8     // Catch: java.lang.IndexOutOfBoundsException -> L4b
                int r8 = (int) r11     // Catch: java.lang.IndexOutOfBoundsException -> L4b
                r8 = r8 | 128(0x80, float:1.8E-43)
                r8 = r8 & 255(0xff, float:3.57E-43)
                byte r8 = (byte) r8     // Catch: java.lang.IndexOutOfBoundsException -> L4b
                r7[r0] = r8     // Catch: java.lang.IndexOutOfBoundsException -> L4b
                long r11 = r11 >>> r2
                goto L3a
            L5d:
                androidx.datastore.preferences.protobuf.k$c r12 = new androidx.datastore.preferences.protobuf.k$c
                int r10 = r10.f30723f
                java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
                java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
                r1 = 1
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                java.lang.Object[] r10 = new java.lang.Object[]{r10, r0, r1}
                java.lang.String r0 = "Pos: %d, limit: %d, len: %d"
                java.lang.String r10 = java.lang.String.format(r0, r10)
                r12.<init>(r10, r11)
                throw r12
        }

        public final void H(byte[] r3, int r4, int r5) throws java.io.IOException {
                r2 = this;
                byte[] r0 = r2.f30721d     // Catch: java.lang.IndexOutOfBoundsException -> Ld
                int r1 = r2.f30723f     // Catch: java.lang.IndexOutOfBoundsException -> Ld
                java.lang.System.arraycopy(r3, r4, r0, r1, r5)     // Catch: java.lang.IndexOutOfBoundsException -> Ld
                int r3 = r2.f30723f     // Catch: java.lang.IndexOutOfBoundsException -> Ld
                int r3 = r3 + r5
                r2.f30723f = r3     // Catch: java.lang.IndexOutOfBoundsException -> Ld
                return
            Ld:
                r3 = move-exception
                androidx.datastore.preferences.protobuf.k$c r4 = new androidx.datastore.preferences.protobuf.k$c
                int r0 = r2.f30723f
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                int r2 = r2.f30722e
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                java.lang.Object[] r2 = new java.lang.Object[]{r0, r2, r5}
                java.lang.String r5 = "Pos: %d, limit: %d, len: %d"
                java.lang.String r2 = java.lang.String.format(r5, r2)
                r4.<init>(r2, r3)
                throw r4
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2833f
        public final void a(byte[] r1, int r2, int r3) throws java.io.IOException {
                r0 = this;
                r0.H(r1, r2, r3)
                return
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void l(byte r4) throws java.io.IOException {
                r3 = this;
                byte[] r0 = r3.f30721d     // Catch: java.lang.IndexOutOfBoundsException -> Lb
                int r1 = r3.f30723f     // Catch: java.lang.IndexOutOfBoundsException -> Lb
                int r2 = r1 + 1
                r3.f30723f = r2     // Catch: java.lang.IndexOutOfBoundsException -> Lb
                r0[r1] = r4     // Catch: java.lang.IndexOutOfBoundsException -> Lb
                return
            Lb:
                r4 = move-exception
                androidx.datastore.preferences.protobuf.k$c r0 = new androidx.datastore.preferences.protobuf.k$c
                int r1 = r3.f30723f
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                int r3 = r3.f30722e
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                r2 = 1
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                java.lang.Object[] r3 = new java.lang.Object[]{r1, r3, r2}
                java.lang.String r1 = "Pos: %d, limit: %d, len: %d"
                java.lang.String r3 = java.lang.String.format(r1, r3)
                r0.<init>(r3, r4)
                throw r0
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void m(int r2, boolean r3) throws java.io.IOException {
                r1 = this;
                r0 = 0
                r1.C(r2, r0)
                byte r2 = (byte) r3
                r1.l(r2)
                return
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void n(int r2, byte[] r3) throws java.io.IOException {
                r1 = this;
                r1.E(r2)
                r0 = 0
                r1.H(r3, r0, r2)
                return
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void o(int r2, androidx.datastore.preferences.protobuf.AbstractC2835h r3) throws java.io.IOException {
                r1 = this;
                r0 = 2
                r1.C(r2, r0)
                r1.p(r3)
                return
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void p(androidx.datastore.preferences.protobuf.AbstractC2835h r2) throws java.io.IOException {
                r1 = this;
                int r0 = r2.size()
                r1.E(r0)
                r2.s(r1)
                return
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void q(int r2, int r3) throws java.io.IOException {
                r1 = this;
                r0 = 5
                r1.C(r2, r0)
                r1.r(r3)
                return
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void r(int r6) throws java.io.IOException {
                r5 = this;
                byte[] r0 = r5.f30721d     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                int r1 = r5.f30723f     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                int r2 = r1 + 1
                r5.f30723f = r2     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                r3 = r6 & 255(0xff, float:3.57E-43)
                byte r3 = (byte) r3     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                r0[r1] = r3     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                int r3 = r1 + 2
                r5.f30723f = r3     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                int r4 = r6 >> 8
                r4 = r4 & 255(0xff, float:3.57E-43)
                byte r4 = (byte) r4     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                r0[r2] = r4     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                int r2 = r1 + 3
                r5.f30723f = r2     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                int r4 = r6 >> 16
                r4 = r4 & 255(0xff, float:3.57E-43)
                byte r4 = (byte) r4     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                r0[r3] = r4     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                int r1 = r1 + 4
                r5.f30723f = r1     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                int r6 = r6 >> 24
                r6 = r6 & 255(0xff, float:3.57E-43)
                byte r6 = (byte) r6     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                r0[r2] = r6     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                return
            L2f:
                r6 = move-exception
                androidx.datastore.preferences.protobuf.k$c r0 = new androidx.datastore.preferences.protobuf.k$c
                int r1 = r5.f30723f
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                int r5 = r5.f30722e
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                r2 = 1
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                java.lang.Object[] r5 = new java.lang.Object[]{r1, r5, r2}
                java.lang.String r1 = "Pos: %d, limit: %d, len: %d"
                java.lang.String r5 = java.lang.String.format(r1, r5)
                r0.<init>(r5, r6)
                throw r0
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void s(int r2, long r3) throws java.io.IOException {
                r1 = this;
                r0 = 1
                r1.C(r2, r0)
                r1.t(r3)
                return
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void t(long r8) throws java.io.IOException {
                r7 = this;
                byte[] r0 = r7.f30721d     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                int r1 = r7.f30723f     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                int r2 = r1 + 1
                r7.f30723f = r2     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                int r3 = (int) r8     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r3 = r3 & 255(0xff, float:3.57E-43)
                byte r3 = (byte) r3     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r0[r1] = r3     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                int r3 = r1 + 2
                r7.f30723f = r3     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r4 = 8
                long r5 = r8 >> r4
                int r5 = (int) r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r5 = r5 & 255(0xff, float:3.57E-43)
                byte r5 = (byte) r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r0[r2] = r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                int r2 = r1 + 3
                r7.f30723f = r2     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r5 = 16
                long r5 = r8 >> r5
                int r5 = (int) r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r5 = r5 & 255(0xff, float:3.57E-43)
                byte r5 = (byte) r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r0[r3] = r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                int r3 = r1 + 4
                r7.f30723f = r3     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r5 = 24
                long r5 = r8 >> r5
                int r5 = (int) r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r5 = r5 & 255(0xff, float:3.57E-43)
                byte r5 = (byte) r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r0[r2] = r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                int r2 = r1 + 5
                r7.f30723f = r2     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r5 = 32
                long r5 = r8 >> r5
                int r5 = (int) r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r5 = r5 & 255(0xff, float:3.57E-43)
                byte r5 = (byte) r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r0[r3] = r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                int r3 = r1 + 6
                r7.f30723f = r3     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r5 = 40
                long r5 = r8 >> r5
                int r5 = (int) r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r5 = r5 & 255(0xff, float:3.57E-43)
                byte r5 = (byte) r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r0[r2] = r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                int r2 = r1 + 7
                r7.f30723f = r2     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r5 = 48
                long r5 = r8 >> r5
                int r5 = (int) r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r5 = r5 & 255(0xff, float:3.57E-43)
                byte r5 = (byte) r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r0[r3] = r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                int r1 = r1 + r4
                r7.f30723f = r1     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r1 = 56
                long r8 = r8 >> r1
                int r8 = (int) r8     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r8 = r8 & 255(0xff, float:3.57E-43)
                byte r8 = (byte) r8     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r0[r2] = r8     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                return
            L6f:
                r8 = move-exception
                androidx.datastore.preferences.protobuf.k$c r9 = new androidx.datastore.preferences.protobuf.k$c
                int r0 = r7.f30723f
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                int r7 = r7.f30722e
                java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
                r1 = 1
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                java.lang.Object[] r7 = new java.lang.Object[]{r0, r7, r1}
                java.lang.String r0 = "Pos: %d, limit: %d, len: %d"
                java.lang.String r7 = java.lang.String.format(r0, r7)
                r9.<init>(r7, r8)
                throw r9
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void u(int r2, int r3) throws java.io.IOException {
                r1 = this;
                r0 = 0
                r1.C(r2, r0)
                r1.v(r3)
                return
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void v(int r3) throws java.io.IOException {
                r2 = this;
                if (r3 < 0) goto L6
                r2.E(r3)
                return
            L6:
                long r0 = (long) r3
                r2.G(r0)
                return
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void w(int r2, androidx.datastore.preferences.protobuf.Q r3, androidx.datastore.preferences.protobuf.f0 r4) throws java.io.IOException {
                r1 = this;
                r0 = 2
                r1.C(r2, r0)
                r2 = r3
                androidx.datastore.preferences.protobuf.a r2 = (androidx.datastore.preferences.protobuf.AbstractC2828a) r2
                int r2 = r2.d(r4)
                r1.E(r2)
                androidx.datastore.preferences.protobuf.l r1 = r1.f30717a
                r4.h(r3, r1)
                return
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void x(androidx.datastore.preferences.protobuf.Q r2) throws java.io.IOException {
                r1 = this;
                int r0 = r2.getSerializedSize()
                r1.E(r0)
                r2.b(r1)
                return
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void y(int r4, androidx.datastore.preferences.protobuf.Q r5) throws java.io.IOException {
                r3 = this;
                r0 = 1
                r1 = 3
                r3.C(r0, r1)
                r2 = 2
                r3.D(r2, r4)
                r3.C(r1, r2)
                r3.x(r5)
                r4 = 4
                r3.C(r0, r4)
                return
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void z(int r4, androidx.datastore.preferences.protobuf.AbstractC2835h r5) throws java.io.IOException {
                r3 = this;
                r0 = 1
                r1 = 3
                r3.C(r0, r1)
                r2 = 2
                r3.D(r2, r4)
                r3.o(r1, r5)
                r4 = 4
                r3.C(r0, r4)
                return
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.k$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c extends java.io.IOException {
        private static final long serialVersionUID = -6947486886997889499L;

        public c(java.lang.IndexOutOfBoundsException r2) {
                r1 = this;
                java.lang.String r0 = "CodedOutputStream was writing to a flat byte array and ran out of space."
                r1.<init>(r0, r2)
                return
        }

        public c(java.lang.String r2, java.lang.IndexOutOfBoundsException r3) {
                r1 = this;
                java.lang.String r0 = "CodedOutputStream was writing to a flat byte array and ran out of space.: "
                java.lang.String r2 = r0.concat(r2)
                r1.<init>(r2, r3)
                return
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.k$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends androidx.datastore.preferences.protobuf.AbstractC2838k.a {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final K2.o0 f30724g;

        public d(K2.o0 r1, int r2) {
                r0 = this;
                r0.<init>(r2)
                r0.f30724g = r1
                return
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void A(int r2, java.lang.String r3) throws java.io.IOException {
                r1 = this;
                r0 = 2
                r1.C(r2, r0)
                r1.B(r3)
                return
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void B(java.lang.String r7) throws java.io.IOException {
                r6 = this;
                int r0 = r7.length()     // Catch: androidx.datastore.preferences.protobuf.p0.d -> L20
                int r0 = r0 * 3
                int r1 = androidx.datastore.preferences.protobuf.AbstractC2838k.i(r0)     // Catch: androidx.datastore.preferences.protobuf.p0.d -> L20
                int r2 = r1 + r0
                int r3 = r6.f30719e
                if (r2 <= r3) goto L22
                byte[] r1 = new byte[r0]     // Catch: androidx.datastore.preferences.protobuf.p0.d -> L20
                androidx.datastore.preferences.protobuf.p0$b r2 = androidx.datastore.preferences.protobuf.p0.f30748a     // Catch: androidx.datastore.preferences.protobuf.p0.d -> L20
                r3 = 0
                int r0 = r2.b(r7, r1, r3, r0)     // Catch: androidx.datastore.preferences.protobuf.p0.d -> L20
                r6.E(r0)     // Catch: androidx.datastore.preferences.protobuf.p0.d -> L20
                r6.O(r1, r3, r0)     // Catch: androidx.datastore.preferences.protobuf.p0.d -> L20
                return
            L20:
                r0 = move-exception
                goto L6e
            L22:
                int r0 = r6.f30720f     // Catch: androidx.datastore.preferences.protobuf.p0.d -> L20
                int r0 = r3 - r0
                if (r2 <= r0) goto L2b
                r6.M()     // Catch: androidx.datastore.preferences.protobuf.p0.d -> L20
            L2b:
                int r0 = r7.length()     // Catch: androidx.datastore.preferences.protobuf.p0.d -> L20
                int r0 = androidx.datastore.preferences.protobuf.AbstractC2838k.i(r0)     // Catch: androidx.datastore.preferences.protobuf.p0.d -> L20
                int r2 = r6.f30720f     // Catch: androidx.datastore.preferences.protobuf.p0.d -> L20
                byte[] r4 = r6.f30718d
                if (r0 != r1) goto L53
                int r1 = r2 + r0
                r6.f30720f = r1     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L4f androidx.datastore.preferences.protobuf.p0.d -> L51
                int r3 = r3 - r1
                androidx.datastore.preferences.protobuf.p0$b r5 = androidx.datastore.preferences.protobuf.p0.f30748a     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L4f androidx.datastore.preferences.protobuf.p0.d -> L51
                int r1 = r5.b(r7, r4, r1, r3)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L4f androidx.datastore.preferences.protobuf.p0.d -> L51
                r6.f30720f = r2     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L4f androidx.datastore.preferences.protobuf.p0.d -> L51
                int r3 = r1 - r2
                int r3 = r3 - r0
                r6.K(r3)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L4f androidx.datastore.preferences.protobuf.p0.d -> L51
                r6.f30720f = r1     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L4f androidx.datastore.preferences.protobuf.p0.d -> L51
                goto L64
            L4f:
                r0 = move-exception
                goto L65
            L51:
                r0 = move-exception
                goto L6b
            L53:
                int r0 = androidx.datastore.preferences.protobuf.p0.a(r7)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L4f androidx.datastore.preferences.protobuf.p0.d -> L51
                r6.K(r0)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L4f androidx.datastore.preferences.protobuf.p0.d -> L51
                int r1 = r6.f30720f     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L4f androidx.datastore.preferences.protobuf.p0.d -> L51
                androidx.datastore.preferences.protobuf.p0$b r3 = androidx.datastore.preferences.protobuf.p0.f30748a     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L4f androidx.datastore.preferences.protobuf.p0.d -> L51
                int r0 = r3.b(r7, r4, r1, r0)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L4f androidx.datastore.preferences.protobuf.p0.d -> L51
                r6.f30720f = r0     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L4f androidx.datastore.preferences.protobuf.p0.d -> L51
            L64:
                return
            L65:
                androidx.datastore.preferences.protobuf.k$c r1 = new androidx.datastore.preferences.protobuf.k$c     // Catch: androidx.datastore.preferences.protobuf.p0.d -> L20
                r1.<init>(r0)     // Catch: androidx.datastore.preferences.protobuf.p0.d -> L20
                throw r1     // Catch: androidx.datastore.preferences.protobuf.p0.d -> L20
            L6b:
                r6.f30720f = r2     // Catch: androidx.datastore.preferences.protobuf.p0.d -> L20
                throw r0     // Catch: androidx.datastore.preferences.protobuf.p0.d -> L20
            L6e:
                r6.k(r7, r0)
                return
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void C(int r1, int r2) throws java.io.IOException {
                r0 = this;
                int r1 = r1 << 3
                r1 = r1 | r2
                r0.E(r1)
                return
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void D(int r2, int r3) throws java.io.IOException {
                r1 = this;
                r0 = 20
                r1.N(r0)
                r0 = 0
                r1.J(r2, r0)
                r1.K(r3)
                return
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void E(int r2) throws java.io.IOException {
                r1 = this;
                r0 = 5
                r1.N(r0)
                r1.K(r2)
                return
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void F(int r2, long r3) throws java.io.IOException {
                r1 = this;
                r0 = 20
                r1.N(r0)
                r0 = 0
                r1.J(r2, r0)
                r1.L(r3)
                return
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void G(long r2) throws java.io.IOException {
                r1 = this;
                r0 = 10
                r1.N(r0)
                r1.L(r2)
                return
        }

        public final void M() throws java.io.IOException {
                r4 = this;
                int r0 = r4.f30720f
                K2.o0 r1 = r4.f30724g
                byte[] r2 = r4.f30718d
                r3 = 0
                r1.write(r2, r3, r0)
                r4.f30720f = r3
                return
        }

        public final void N(int r3) throws java.io.IOException {
                r2 = this;
                int r0 = r2.f30719e
                int r1 = r2.f30720f
                int r0 = r0 - r1
                if (r0 >= r3) goto La
                r2.M()
            La:
                return
        }

        public final void O(byte[] r5, int r6, int r7) throws java.io.IOException {
                r4 = this;
                int r0 = r4.f30720f
                int r1 = r4.f30719e
                int r2 = r1 - r0
                byte[] r3 = r4.f30718d
                if (r2 < r7) goto L13
                java.lang.System.arraycopy(r5, r6, r3, r0, r7)
                int r5 = r4.f30720f
                int r5 = r5 + r7
                r4.f30720f = r5
                return
            L13:
                java.lang.System.arraycopy(r5, r6, r3, r0, r2)
                int r6 = r6 + r2
                int r7 = r7 - r2
                r4.f30720f = r1
                r4.M()
                if (r7 > r1) goto L26
                r0 = 0
                java.lang.System.arraycopy(r5, r6, r3, r0, r7)
                r4.f30720f = r7
                goto L2b
            L26:
                K2.o0 r4 = r4.f30724g
                r4.write(r5, r6, r7)
            L2b:
                return
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2833f
        public final void a(byte[] r1, int r2, int r3) throws java.io.IOException {
                r0 = this;
                r0.O(r1, r2, r3)
                return
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void l(byte r3) throws java.io.IOException {
                r2 = this;
                int r0 = r2.f30720f
                int r1 = r2.f30719e
                if (r0 != r1) goto L9
                r2.M()
            L9:
                int r0 = r2.f30720f
                int r1 = r0 + 1
                r2.f30720f = r1
                byte[] r2 = r2.f30718d
                r2[r0] = r3
                return
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void m(int r2, boolean r3) throws java.io.IOException {
                r1 = this;
                r0 = 11
                r1.N(r0)
                r0 = 0
                r1.J(r2, r0)
                byte r2 = (byte) r3
                int r3 = r1.f30720f
                int r0 = r3 + 1
                r1.f30720f = r0
                byte[] r1 = r1.f30718d
                r1[r3] = r2
                return
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void n(int r2, byte[] r3) throws java.io.IOException {
                r1 = this;
                r1.E(r2)
                r0 = 0
                r1.O(r3, r0, r2)
                return
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void o(int r2, androidx.datastore.preferences.protobuf.AbstractC2835h r3) throws java.io.IOException {
                r1 = this;
                r0 = 2
                r1.C(r2, r0)
                r1.p(r3)
                return
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void p(androidx.datastore.preferences.protobuf.AbstractC2835h r2) throws java.io.IOException {
                r1 = this;
                int r0 = r2.size()
                r1.E(r0)
                r2.s(r1)
                return
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void q(int r2, int r3) throws java.io.IOException {
                r1 = this;
                r0 = 14
                r1.N(r0)
                r0 = 5
                r1.J(r2, r0)
                r1.H(r3)
                return
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void r(int r2) throws java.io.IOException {
                r1 = this;
                r0 = 4
                r1.N(r0)
                r1.H(r2)
                return
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void s(int r2, long r3) throws java.io.IOException {
                r1 = this;
                r0 = 18
                r1.N(r0)
                r0 = 1
                r1.J(r2, r0)
                r1.I(r3)
                return
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void t(long r2) throws java.io.IOException {
                r1 = this;
                r0 = 8
                r1.N(r0)
                r1.I(r2)
                return
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void u(int r2, int r3) throws java.io.IOException {
                r1 = this;
                r0 = 20
                r1.N(r0)
                r0 = 0
                r1.J(r2, r0)
                if (r3 < 0) goto Lf
                r1.K(r3)
                return
            Lf:
                long r2 = (long) r3
                r1.L(r2)
                return
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void v(int r3) throws java.io.IOException {
                r2 = this;
                if (r3 < 0) goto L6
                r2.E(r3)
                return
            L6:
                long r0 = (long) r3
                r2.G(r0)
                return
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void w(int r2, androidx.datastore.preferences.protobuf.Q r3, androidx.datastore.preferences.protobuf.f0 r4) throws java.io.IOException {
                r1 = this;
                r0 = 2
                r1.C(r2, r0)
                r2 = r3
                androidx.datastore.preferences.protobuf.a r2 = (androidx.datastore.preferences.protobuf.AbstractC2828a) r2
                int r2 = r2.d(r4)
                r1.E(r2)
                androidx.datastore.preferences.protobuf.l r1 = r1.f30717a
                r4.h(r3, r1)
                return
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void x(androidx.datastore.preferences.protobuf.Q r2) throws java.io.IOException {
                r1 = this;
                int r0 = r2.getSerializedSize()
                r1.E(r0)
                r2.b(r1)
                return
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void y(int r4, androidx.datastore.preferences.protobuf.Q r5) throws java.io.IOException {
                r3 = this;
                r0 = 1
                r1 = 3
                r3.C(r0, r1)
                r2 = 2
                r3.D(r2, r4)
                r3.C(r1, r2)
                r3.x(r5)
                r4 = 4
                r3.C(r0, r4)
                return
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2838k
        public final void z(int r4, androidx.datastore.preferences.protobuf.AbstractC2835h r5) throws java.io.IOException {
                r3 = this;
                r0 = 1
                r1 = 3
                r3.C(r0, r1)
                r2 = 2
                r3.D(r2, r4)
                r3.o(r1, r5)
                r4 = 4
                r3.C(r0, r4)
                return
        }
    }

    static {
            java.lang.Class<androidx.datastore.preferences.protobuf.k> r0 = androidx.datastore.preferences.protobuf.AbstractC2838k.class
            java.lang.String r0 = r0.getName()
            java.util.logging.Logger r0 = java.util.logging.Logger.getLogger(r0)
            androidx.datastore.preferences.protobuf.AbstractC2838k.f30715b = r0
            boolean r0 = androidx.datastore.preferences.protobuf.o0.f30744e
            androidx.datastore.preferences.protobuf.AbstractC2838k.f30716c = r0
            return
    }

    public AbstractC2838k() {
            r0 = this;
            r0.<init>()
            return
    }

    public static int b(int r0, androidx.datastore.preferences.protobuf.AbstractC2835h r1) {
            int r0 = h(r0)
            int r1 = c(r1)
            int r1 = r1 + r0
            return r1
    }

    public static int c(androidx.datastore.preferences.protobuf.AbstractC2835h r1) {
            int r1 = r1.size()
            int r0 = i(r1)
            int r0 = r0 + r1
            return r0
    }

    public static int d(androidx.datastore.preferences.protobuf.C r1) {
            androidx.datastore.preferences.protobuf.h r0 = r1.f30606b
            if (r0 == 0) goto Lb
            androidx.datastore.preferences.protobuf.h r1 = r1.f30606b
            int r1 = r1.size()
            goto L17
        Lb:
            androidx.datastore.preferences.protobuf.Q r0 = r1.f30605a
            if (r0 == 0) goto L16
            androidx.datastore.preferences.protobuf.Q r1 = r1.f30605a
            int r1 = r1.getSerializedSize()
            goto L17
        L16:
            r1 = 0
        L17:
            int r0 = i(r1)
            int r0 = r0 + r1
            return r0
    }

    public static int e(int r1) {
            int r0 = r1 << 1
            int r1 = r1 >> 31
            r1 = r1 ^ r0
            int r1 = i(r1)
            return r1
    }

    public static int f(long r3) {
            r0 = 1
            long r0 = r3 << r0
            r2 = 63
            long r3 = r3 >> r2
            long r3 = r3 ^ r0
            int r3 = j(r3)
            return r3
    }

    public static int g(java.lang.String r1) {
            int r1 = androidx.datastore.preferences.protobuf.p0.a(r1)     // Catch: androidx.datastore.preferences.protobuf.p0.d -> L5
            goto Lc
        L5:
            java.nio.charset.Charset r0 = androidx.datastore.preferences.protobuf.C2851y.f30768a
            byte[] r1 = r1.getBytes(r0)
            int r1 = r1.length
        Lc:
            int r0 = i(r1)
            int r0 = r0 + r1
            return r0
    }

    public static int h(int r0) {
            int r0 = r0 << 3
            int r0 = i(r0)
            return r0
    }

    public static int i(int r0) {
            int r0 = java.lang.Integer.numberOfLeadingZeros(r0)
            int r0 = r0 * 9
            int r0 = 352 - r0
            int r0 = r0 >>> 6
            return r0
    }

    public static int j(long r0) {
            int r0 = java.lang.Long.numberOfLeadingZeros(r0)
            int r0 = r0 * 9
            int r0 = 640 - r0
            int r0 = r0 >>> 6
            return r0
    }

    public abstract void A(int r1, java.lang.String r2) throws java.io.IOException;

    public abstract void B(java.lang.String r1) throws java.io.IOException;

    public abstract void C(int r1, int r2) throws java.io.IOException;

    public abstract void D(int r1, int r2) throws java.io.IOException;

    public abstract void E(int r1) throws java.io.IOException;

    public abstract void F(int r1, long r2) throws java.io.IOException;

    public abstract void G(long r1) throws java.io.IOException;

    public final void k(java.lang.String r4, androidx.datastore.preferences.protobuf.p0.d r5) throws java.io.IOException {
            r3 = this;
            java.util.logging.Level r0 = java.util.logging.Level.WARNING
            java.lang.String r1 = "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!"
            java.util.logging.Logger r2 = androidx.datastore.preferences.protobuf.AbstractC2838k.f30715b
            r2.log(r0, r1, r5)
            java.nio.charset.Charset r5 = androidx.datastore.preferences.protobuf.C2851y.f30768a
            byte[] r4 = r4.getBytes(r5)
            int r5 = r4.length     // Catch: java.lang.IndexOutOfBoundsException -> L19
            r3.E(r5)     // Catch: java.lang.IndexOutOfBoundsException -> L19
            int r5 = r4.length     // Catch: java.lang.IndexOutOfBoundsException -> L19
            r0 = 0
            r3.a(r4, r0, r5)     // Catch: java.lang.IndexOutOfBoundsException -> L19
            return
        L19:
            r3 = move-exception
            androidx.datastore.preferences.protobuf.k$c r4 = new androidx.datastore.preferences.protobuf.k$c
            r4.<init>(r3)
            throw r4
    }

    public abstract void l(byte r1) throws java.io.IOException;

    public abstract void m(int r1, boolean r2) throws java.io.IOException;

    public abstract void n(int r1, byte[] r2) throws java.io.IOException;

    public abstract void o(int r1, androidx.datastore.preferences.protobuf.AbstractC2835h r2) throws java.io.IOException;

    public abstract void p(androidx.datastore.preferences.protobuf.AbstractC2835h r1) throws java.io.IOException;

    public abstract void q(int r1, int r2) throws java.io.IOException;

    public abstract void r(int r1) throws java.io.IOException;

    public abstract void s(int r1, long r2) throws java.io.IOException;

    public abstract void t(long r1) throws java.io.IOException;

    public abstract void u(int r1, int r2) throws java.io.IOException;

    public abstract void v(int r1) throws java.io.IOException;

    public abstract void w(int r1, androidx.datastore.preferences.protobuf.Q r2, androidx.datastore.preferences.protobuf.f0 r3) throws java.io.IOException;

    public abstract void x(androidx.datastore.preferences.protobuf.Q r1) throws java.io.IOException;

    public abstract void y(int r1, androidx.datastore.preferences.protobuf.Q r2) throws java.io.IOException;

    public abstract void z(int r1, androidx.datastore.preferences.protobuf.AbstractC2835h r2) throws java.io.IOException;
}
