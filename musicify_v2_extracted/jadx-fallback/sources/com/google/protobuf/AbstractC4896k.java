package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4896k extends com.google.protobuf.AbstractC4888g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.logging.Logger f55893b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f55894c = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.protobuf.C4898l f55895a;

    /* JADX INFO: renamed from: com.google.protobuf.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a extends com.google.protobuf.AbstractC4896k {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f55896d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f55897e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f55898f;

        public a(int r2) {
                r1 = this;
                r1.<init>()
                if (r2 < 0) goto L13
                r0 = 20
                int r2 = java.lang.Math.max(r2, r0)
                byte[] r2 = new byte[r2]
                r1.f55896d = r2
                int r2 = r2.length
                r1.f55897e = r2
                return
            L13:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = "bufferSize must be >= 0"
                r1.<init>(r2)
                throw r1
        }

        public final void V(int r6) {
                r5 = this;
                int r0 = r5.f55898f
                int r1 = r0 + 1
                r5.f55898f = r1
                r2 = r6 & 255(0xff, float:3.57E-43)
                byte r2 = (byte) r2
                byte[] r3 = r5.f55896d
                r3[r0] = r2
                int r2 = r0 + 2
                r5.f55898f = r2
                int r4 = r6 >> 8
                r4 = r4 & 255(0xff, float:3.57E-43)
                byte r4 = (byte) r4
                r3[r1] = r4
                int r1 = r0 + 3
                r5.f55898f = r1
                int r4 = r6 >> 16
                r4 = r4 & 255(0xff, float:3.57E-43)
                byte r4 = (byte) r4
                r3[r2] = r4
                int r0 = r0 + 4
                r5.f55898f = r0
                int r5 = r6 >> 24
                r5 = r5 & 255(0xff, float:3.57E-43)
                byte r5 = (byte) r5
                r3[r1] = r5
                return
        }

        public final void W(long r10) {
                r9 = this;
                int r0 = r9.f55898f
                int r1 = r0 + 1
                r9.f55898f = r1
                r2 = 255(0xff, double:1.26E-321)
                long r4 = r10 & r2
                int r4 = (int) r4
                byte r4 = (byte) r4
                byte[] r5 = r9.f55896d
                r5[r0] = r4
                int r4 = r0 + 2
                r9.f55898f = r4
                r6 = 8
                long r7 = r10 >> r6
                long r7 = r7 & r2
                int r7 = (int) r7
                byte r7 = (byte) r7
                r5[r1] = r7
                int r1 = r0 + 3
                r9.f55898f = r1
                r7 = 16
                long r7 = r10 >> r7
                long r7 = r7 & r2
                int r7 = (int) r7
                byte r7 = (byte) r7
                r5[r4] = r7
                int r4 = r0 + 4
                r9.f55898f = r4
                r7 = 24
                long r7 = r10 >> r7
                long r2 = r2 & r7
                int r2 = (int) r2
                byte r2 = (byte) r2
                r5[r1] = r2
                int r1 = r0 + 5
                r9.f55898f = r1
                r2 = 32
                long r2 = r10 >> r2
                int r2 = (int) r2
                r2 = r2 & 255(0xff, float:3.57E-43)
                byte r2 = (byte) r2
                r5[r4] = r2
                int r2 = r0 + 6
                r9.f55898f = r2
                r3 = 40
                long r3 = r10 >> r3
                int r3 = (int) r3
                r3 = r3 & 255(0xff, float:3.57E-43)
                byte r3 = (byte) r3
                r5[r1] = r3
                int r1 = r0 + 7
                r9.f55898f = r1
                r3 = 48
                long r3 = r10 >> r3
                int r3 = (int) r3
                r3 = r3 & 255(0xff, float:3.57E-43)
                byte r3 = (byte) r3
                r5[r2] = r3
                int r0 = r0 + r6
                r9.f55898f = r0
                r9 = 56
                long r9 = r10 >> r9
                int r9 = (int) r9
                r9 = r9 & 255(0xff, float:3.57E-43)
                byte r9 = (byte) r9
                r5[r1] = r9
                return
        }

        public final void X(int r1, int r2) {
                r0 = this;
                int r1 = r1 << 3
                r1 = r1 | r2
                r0.Y(r1)
                return
        }

        public final void Y(int r5) {
                r4 = this;
                boolean r0 = com.google.protobuf.AbstractC4896k.f55894c
                byte[] r1 = r4.f55896d
                if (r0 == 0) goto L28
            L6:
                r0 = r5 & (-128(0xffffffffffffff80, float:NaN))
                if (r0 != 0) goto L16
                int r0 = r4.f55898f
                int r2 = r0 + 1
                r4.f55898f = r2
                long r2 = (long) r0
                byte r4 = (byte) r5
                com.google.protobuf.R0.k(r1, r2, r4)
                return
            L16:
                int r0 = r4.f55898f
                int r2 = r0 + 1
                r4.f55898f = r2
                long r2 = (long) r0
                r0 = r5 & 127(0x7f, float:1.78E-43)
                r0 = r0 | 128(0x80, float:1.8E-43)
                byte r0 = (byte) r0
                com.google.protobuf.R0.k(r1, r2, r0)
                int r5 = r5 >>> 7
                goto L6
            L28:
                r0 = r5 & (-128(0xffffffffffffff80, float:NaN))
                if (r0 != 0) goto L36
                int r0 = r4.f55898f
                int r2 = r0 + 1
                r4.f55898f = r2
                byte r4 = (byte) r5
                r1[r0] = r4
                return
            L36:
                int r0 = r4.f55898f
                int r2 = r0 + 1
                r4.f55898f = r2
                r2 = r5 & 127(0x7f, float:1.78E-43)
                r2 = r2 | 128(0x80, float:1.8E-43)
                byte r2 = (byte) r2
                r1[r0] = r2
                int r5 = r5 >>> 7
                goto L28
        }

        public final void Z(long r10) {
                r9 = this;
                boolean r0 = com.google.protobuf.AbstractC4896k.f55894c
                r1 = 7
                r2 = 0
                r4 = -128(0xffffffffffffff80, double:NaN)
                byte[] r6 = r9.f55896d
                if (r0 == 0) goto L30
            Lb:
                long r7 = r10 & r4
                int r0 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
                if (r0 != 0) goto L1e
                int r0 = r9.f55898f
                int r1 = r0 + 1
                r9.f55898f = r1
                long r0 = (long) r0
                int r9 = (int) r10
                byte r9 = (byte) r9
                com.google.protobuf.R0.k(r6, r0, r9)
                return
            L1e:
                int r0 = r9.f55898f
                int r7 = r0 + 1
                r9.f55898f = r7
                long r7 = (long) r0
                int r0 = (int) r10
                r0 = r0 & 127(0x7f, float:1.78E-43)
                r0 = r0 | 128(0x80, float:1.8E-43)
                byte r0 = (byte) r0
                com.google.protobuf.R0.k(r6, r7, r0)
                long r10 = r10 >>> r1
                goto Lb
            L30:
                long r7 = r10 & r4
                int r0 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
                if (r0 != 0) goto L41
                int r0 = r9.f55898f
                int r1 = r0 + 1
                r9.f55898f = r1
                int r9 = (int) r10
                byte r9 = (byte) r9
                r6[r0] = r9
                return
            L41:
                int r0 = r9.f55898f
                int r7 = r0 + 1
                r9.f55898f = r7
                int r7 = (int) r10
                r7 = r7 & 127(0x7f, float:1.78E-43)
                r7 = r7 | 128(0x80, float:1.8E-43)
                byte r7 = (byte) r7
                r6[r0] = r7
                long r10 = r10 >>> r1
                goto L30
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.k$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends com.google.protobuf.AbstractC4896k {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f55899d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f55900e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f55901f;

        public b(byte[] r3, int r4) {
                r2 = this;
                r2.<init>()
                int r0 = r3.length
                int r0 = r0 - r4
                r0 = r0 | r4
                r1 = 0
                if (r0 < 0) goto L10
                r2.f55899d = r3
                r2.f55901f = r1
                r2.f55900e = r4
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

        @Override // com.google.protobuf.AbstractC4896k
        public final void A(com.google.protobuf.AbstractC4890h r2) throws java.io.IOException {
                r1 = this;
                int r0 = r2.size()
                r1.S(r0)
                r2.E(r1)
                return
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void C(int r2, int r3) throws java.io.IOException {
                r1 = this;
                r0 = 5
                r1.Q(r2, r0)
                r1.D(r3)
                return
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void D(int r6) throws java.io.IOException {
                r5 = this;
                byte[] r0 = r5.f55899d     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                int r1 = r5.f55901f     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                int r2 = r1 + 1
                r5.f55901f = r2     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                r3 = r6 & 255(0xff, float:3.57E-43)
                byte r3 = (byte) r3     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                r0[r1] = r3     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                int r3 = r1 + 2
                r5.f55901f = r3     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                int r4 = r6 >> 8
                r4 = r4 & 255(0xff, float:3.57E-43)
                byte r4 = (byte) r4     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                r0[r2] = r4     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                int r2 = r1 + 3
                r5.f55901f = r2     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                int r4 = r6 >> 16
                r4 = r4 & 255(0xff, float:3.57E-43)
                byte r4 = (byte) r4     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                r0[r3] = r4     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                int r1 = r1 + 4
                r5.f55901f = r1     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                int r6 = r6 >> 24
                r6 = r6 & 255(0xff, float:3.57E-43)
                byte r6 = (byte) r6     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                r0[r2] = r6     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                return
            L2f:
                r6 = move-exception
                com.google.protobuf.k$c r0 = new com.google.protobuf.k$c
                int r1 = r5.f55901f
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                int r5 = r5.f55900e
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                r2 = 1
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                java.lang.Object[] r5 = new java.lang.Object[]{r1, r5, r2}
                java.lang.String r1 = "Pos: %d, limit: %d, len: %d"
                java.lang.String r5 = java.lang.String.format(r1, r5)
                r0.<init>(r5, r6)
                throw r0
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void E(int r2, long r3) throws java.io.IOException {
                r1 = this;
                r0 = 1
                r1.Q(r2, r0)
                r1.F(r3)
                return
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void F(long r8) throws java.io.IOException {
                r7 = this;
                byte[] r0 = r7.f55899d     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                int r1 = r7.f55901f     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                int r2 = r1 + 1
                r7.f55901f = r2     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                int r3 = (int) r8     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r3 = r3 & 255(0xff, float:3.57E-43)
                byte r3 = (byte) r3     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r0[r1] = r3     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                int r3 = r1 + 2
                r7.f55901f = r3     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r4 = 8
                long r5 = r8 >> r4
                int r5 = (int) r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r5 = r5 & 255(0xff, float:3.57E-43)
                byte r5 = (byte) r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r0[r2] = r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                int r2 = r1 + 3
                r7.f55901f = r2     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r5 = 16
                long r5 = r8 >> r5
                int r5 = (int) r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r5 = r5 & 255(0xff, float:3.57E-43)
                byte r5 = (byte) r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r0[r3] = r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                int r3 = r1 + 4
                r7.f55901f = r3     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r5 = 24
                long r5 = r8 >> r5
                int r5 = (int) r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r5 = r5 & 255(0xff, float:3.57E-43)
                byte r5 = (byte) r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r0[r2] = r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                int r2 = r1 + 5
                r7.f55901f = r2     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r5 = 32
                long r5 = r8 >> r5
                int r5 = (int) r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r5 = r5 & 255(0xff, float:3.57E-43)
                byte r5 = (byte) r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r0[r3] = r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                int r3 = r1 + 6
                r7.f55901f = r3     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r5 = 40
                long r5 = r8 >> r5
                int r5 = (int) r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r5 = r5 & 255(0xff, float:3.57E-43)
                byte r5 = (byte) r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r0[r2] = r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                int r2 = r1 + 7
                r7.f55901f = r2     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r5 = 48
                long r5 = r8 >> r5
                int r5 = (int) r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r5 = r5 & 255(0xff, float:3.57E-43)
                byte r5 = (byte) r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r0[r3] = r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                int r1 = r1 + r4
                r7.f55901f = r1     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r1 = 56
                long r8 = r8 >> r1
                int r8 = (int) r8     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r8 = r8 & 255(0xff, float:3.57E-43)
                byte r8 = (byte) r8     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r0[r2] = r8     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                return
            L6f:
                r8 = move-exception
                com.google.protobuf.k$c r9 = new com.google.protobuf.k$c
                int r0 = r7.f55901f
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                int r7 = r7.f55900e
                java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
                r1 = 1
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                java.lang.Object[] r7 = new java.lang.Object[]{r0, r7, r1}
                java.lang.String r0 = "Pos: %d, limit: %d, len: %d"
                java.lang.String r7 = java.lang.String.format(r0, r7)
                r9.<init>(r7, r8)
                throw r9
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void H(int r2, int r3) throws java.io.IOException {
                r1 = this;
                r0 = 0
                r1.Q(r2, r0)
                r1.I(r3)
                return
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void I(int r3) throws java.io.IOException {
                r2 = this;
                if (r3 < 0) goto L6
                r2.S(r3)
                return
            L6:
                long r0 = (long) r3
                r2.U(r0)
                return
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void J(int r2, com.google.protobuf.InterfaceC4889g0 r3) throws java.io.IOException {
                r1 = this;
                r0 = 2
                r1.Q(r2, r0)
                r1.L(r3)
                return
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void K(int r2, com.google.protobuf.InterfaceC4889g0 r3, com.google.protobuf.A0 r4) throws java.io.IOException {
                r1 = this;
                r0 = 2
                r1.Q(r2, r0)
                r2 = r3
                com.google.protobuf.b r2 = (com.google.protobuf.AbstractC4878b) r2
                int r2 = r2.getSerializedSize(r4)
                r1.S(r2)
                com.google.protobuf.l r1 = r1.f55895a
                r4.e(r3, r1)
                return
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void L(com.google.protobuf.InterfaceC4889g0 r2) throws java.io.IOException {
                r1 = this;
                int r0 = r2.getSerializedSize()
                r1.S(r0)
                r2.writeTo(r1)
                return
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void M(int r4, com.google.protobuf.InterfaceC4889g0 r5) throws java.io.IOException {
                r3 = this;
                r0 = 1
                r1 = 3
                r3.Q(r0, r1)
                r2 = 2
                r3.R(r2, r4)
                r3.J(r1, r5)
                r4 = 4
                r3.Q(r0, r4)
                return
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void N(int r4, com.google.protobuf.AbstractC4890h r5) throws java.io.IOException {
                r3 = this;
                r0 = 1
                r1 = 3
                r3.Q(r0, r1)
                r2 = 2
                r3.R(r2, r4)
                r3.z(r1, r5)
                r4 = 4
                r3.Q(r0, r4)
                return
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void O(int r2, java.lang.String r3) throws java.io.IOException {
                r1 = this;
                r0 = 2
                r1.Q(r2, r0)
                r1.P(r3)
                return
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void P(java.lang.String r7) throws java.io.IOException {
                r6 = this;
                int r0 = r6.f55901f
                int r1 = r7.length()     // Catch: com.google.protobuf.S0.d -> L31 java.lang.IndexOutOfBoundsException -> L49
                int r1 = r1 * 3
                int r1 = com.google.protobuf.AbstractC4896k.s(r1)     // Catch: com.google.protobuf.S0.d -> L31 java.lang.IndexOutOfBoundsException -> L49
                int r2 = r7.length()     // Catch: com.google.protobuf.S0.d -> L31 java.lang.IndexOutOfBoundsException -> L49
                int r2 = com.google.protobuf.AbstractC4896k.s(r2)     // Catch: com.google.protobuf.S0.d -> L31 java.lang.IndexOutOfBoundsException -> L49
                byte[] r3 = r6.f55899d
                if (r2 != r1) goto L33
                int r1 = r0 + r2
                r6.f55901f = r1     // Catch: com.google.protobuf.S0.d -> L31 java.lang.IndexOutOfBoundsException -> L49
                int r4 = r6.V()     // Catch: com.google.protobuf.S0.d -> L31 java.lang.IndexOutOfBoundsException -> L49
                com.google.protobuf.S0$b r5 = com.google.protobuf.S0.f55818a     // Catch: com.google.protobuf.S0.d -> L31 java.lang.IndexOutOfBoundsException -> L49
                int r1 = r5.d(r7, r3, r1, r4)     // Catch: com.google.protobuf.S0.d -> L31 java.lang.IndexOutOfBoundsException -> L49
                r6.f55901f = r0     // Catch: com.google.protobuf.S0.d -> L31 java.lang.IndexOutOfBoundsException -> L49
                int r3 = r1 - r0
                int r3 = r3 - r2
                r6.S(r3)     // Catch: com.google.protobuf.S0.d -> L31 java.lang.IndexOutOfBoundsException -> L49
                r6.f55901f = r1     // Catch: com.google.protobuf.S0.d -> L31 java.lang.IndexOutOfBoundsException -> L49
                return
            L31:
                r1 = move-exception
                goto L50
            L33:
                int r1 = com.google.protobuf.S0.c(r7)     // Catch: com.google.protobuf.S0.d -> L31 java.lang.IndexOutOfBoundsException -> L49
                r6.S(r1)     // Catch: com.google.protobuf.S0.d -> L31 java.lang.IndexOutOfBoundsException -> L49
                int r1 = r6.f55901f     // Catch: com.google.protobuf.S0.d -> L31 java.lang.IndexOutOfBoundsException -> L49
                int r2 = r6.V()     // Catch: com.google.protobuf.S0.d -> L31 java.lang.IndexOutOfBoundsException -> L49
                com.google.protobuf.S0$b r4 = com.google.protobuf.S0.f55818a     // Catch: com.google.protobuf.S0.d -> L31 java.lang.IndexOutOfBoundsException -> L49
                int r1 = r4.d(r7, r3, r1, r2)     // Catch: com.google.protobuf.S0.d -> L31 java.lang.IndexOutOfBoundsException -> L49
                r6.f55901f = r1     // Catch: com.google.protobuf.S0.d -> L31 java.lang.IndexOutOfBoundsException -> L49
                return
            L49:
                r6 = move-exception
                com.google.protobuf.k$c r7 = new com.google.protobuf.k$c
                r7.<init>(r6)
                throw r7
            L50:
                r6.f55901f = r0
                r6.v(r7, r1)
                return
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void Q(int r1, int r2) throws java.io.IOException {
                r0 = this;
                int r1 = r1 << 3
                r1 = r1 | r2
                r0.S(r1)
                return
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void R(int r2, int r3) throws java.io.IOException {
                r1 = this;
                r0 = 0
                r1.Q(r2, r0)
                r1.S(r3)
                return
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void S(int r4) throws java.io.IOException {
                r3 = this;
            L0:
                r0 = r4 & (-128(0xffffffffffffff80, float:NaN))
                byte[] r1 = r3.f55899d
                if (r0 != 0) goto L12
                int r0 = r3.f55901f     // Catch: java.lang.IndexOutOfBoundsException -> L10
                int r2 = r0 + 1
                r3.f55901f = r2     // Catch: java.lang.IndexOutOfBoundsException -> L10
                byte r4 = (byte) r4     // Catch: java.lang.IndexOutOfBoundsException -> L10
                r1[r0] = r4     // Catch: java.lang.IndexOutOfBoundsException -> L10
                return
            L10:
                r4 = move-exception
                goto L22
            L12:
                int r0 = r3.f55901f     // Catch: java.lang.IndexOutOfBoundsException -> L10
                int r2 = r0 + 1
                r3.f55901f = r2     // Catch: java.lang.IndexOutOfBoundsException -> L10
                r2 = r4 & 127(0x7f, float:1.78E-43)
                r2 = r2 | 128(0x80, float:1.8E-43)
                byte r2 = (byte) r2     // Catch: java.lang.IndexOutOfBoundsException -> L10
                r1[r0] = r2     // Catch: java.lang.IndexOutOfBoundsException -> L10
                int r4 = r4 >>> 7
                goto L0
            L22:
                com.google.protobuf.k$c r0 = new com.google.protobuf.k$c
                int r1 = r3.f55901f
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                int r3 = r3.f55900e
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                r2 = 1
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                java.lang.Object[] r3 = new java.lang.Object[]{r1, r3, r2}
                java.lang.String r1 = "Pos: %d, limit: %d, len: %d"
                java.lang.String r3 = java.lang.String.format(r1, r3)
                r0.<init>(r3, r4)
                throw r0
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void T(int r2, long r3) throws java.io.IOException {
                r1 = this;
                r0 = 0
                r1.Q(r2, r0)
                r1.U(r3)
                return
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void U(long r10) throws java.io.IOException {
                r9 = this;
                boolean r0 = com.google.protobuf.AbstractC4896k.f55894c
                r1 = 7
                r2 = 0
                r4 = -128(0xffffffffffffff80, double:NaN)
                byte[] r6 = r9.f55899d
                if (r0 == 0) goto L38
                int r0 = r9.V()
                r7 = 10
                if (r0 < r7) goto L38
            L13:
                long r7 = r10 & r4
                int r0 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
                if (r0 != 0) goto L26
                int r0 = r9.f55901f
                int r1 = r0 + 1
                r9.f55901f = r1
                long r0 = (long) r0
                int r9 = (int) r10
                byte r9 = (byte) r9
                com.google.protobuf.R0.k(r6, r0, r9)
                return
            L26:
                int r0 = r9.f55901f
                int r7 = r0 + 1
                r9.f55901f = r7
                long r7 = (long) r0
                int r0 = (int) r10
                r0 = r0 & 127(0x7f, float:1.78E-43)
                r0 = r0 | 128(0x80, float:1.8E-43)
                byte r0 = (byte) r0
                com.google.protobuf.R0.k(r6, r7, r0)
                long r10 = r10 >>> r1
                goto L13
            L38:
                long r7 = r10 & r4
                int r0 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
                if (r0 != 0) goto L4b
                int r0 = r9.f55901f     // Catch: java.lang.IndexOutOfBoundsException -> L49
                int r1 = r0 + 1
                r9.f55901f = r1     // Catch: java.lang.IndexOutOfBoundsException -> L49
                int r10 = (int) r10     // Catch: java.lang.IndexOutOfBoundsException -> L49
                byte r10 = (byte) r10     // Catch: java.lang.IndexOutOfBoundsException -> L49
                r6[r0] = r10     // Catch: java.lang.IndexOutOfBoundsException -> L49
                return
            L49:
                r10 = move-exception
                goto L5b
            L4b:
                int r0 = r9.f55901f     // Catch: java.lang.IndexOutOfBoundsException -> L49
                int r7 = r0 + 1
                r9.f55901f = r7     // Catch: java.lang.IndexOutOfBoundsException -> L49
                int r7 = (int) r10     // Catch: java.lang.IndexOutOfBoundsException -> L49
                r7 = r7 & 127(0x7f, float:1.78E-43)
                r7 = r7 | 128(0x80, float:1.8E-43)
                byte r7 = (byte) r7     // Catch: java.lang.IndexOutOfBoundsException -> L49
                r6[r0] = r7     // Catch: java.lang.IndexOutOfBoundsException -> L49
                long r10 = r10 >>> r1
                goto L38
            L5b:
                com.google.protobuf.k$c r11 = new com.google.protobuf.k$c
                int r0 = r9.f55901f
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                int r9 = r9.f55900e
                java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
                r1 = 1
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                java.lang.Object[] r9 = new java.lang.Object[]{r0, r9, r1}
                java.lang.String r0 = "Pos: %d, limit: %d, len: %d"
                java.lang.String r9 = java.lang.String.format(r0, r9)
                r11.<init>(r9, r10)
                throw r11
        }

        public final int V() {
                r1 = this;
                int r0 = r1.f55900e
                int r1 = r1.f55901f
                int r0 = r0 - r1
                return r0
        }

        public final void W(byte[] r3, int r4, int r5) throws java.io.IOException {
                r2 = this;
                byte[] r0 = r2.f55899d     // Catch: java.lang.IndexOutOfBoundsException -> Ld
                int r1 = r2.f55901f     // Catch: java.lang.IndexOutOfBoundsException -> Ld
                java.lang.System.arraycopy(r3, r4, r0, r1, r5)     // Catch: java.lang.IndexOutOfBoundsException -> Ld
                int r3 = r2.f55901f     // Catch: java.lang.IndexOutOfBoundsException -> Ld
                int r3 = r3 + r5
                r2.f55901f = r3     // Catch: java.lang.IndexOutOfBoundsException -> Ld
                return
            Ld:
                r3 = move-exception
                com.google.protobuf.k$c r4 = new com.google.protobuf.k$c
                int r0 = r2.f55901f
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                int r2 = r2.f55900e
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                java.lang.Object[] r2 = new java.lang.Object[]{r0, r2, r5}
                java.lang.String r5 = "Pos: %d, limit: %d, len: %d"
                java.lang.String r2 = java.lang.String.format(r5, r2)
                r4.<init>(r2, r3)
                throw r4
        }

        @Override // com.google.protobuf.AbstractC4888g
        public final void a(byte[] r1, int r2, int r3) throws java.io.IOException {
                r0 = this;
                r0.W(r1, r2, r3)
                return
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void w(byte r4) throws java.io.IOException {
                r3 = this;
                byte[] r0 = r3.f55899d     // Catch: java.lang.IndexOutOfBoundsException -> Lb
                int r1 = r3.f55901f     // Catch: java.lang.IndexOutOfBoundsException -> Lb
                int r2 = r1 + 1
                r3.f55901f = r2     // Catch: java.lang.IndexOutOfBoundsException -> Lb
                r0[r1] = r4     // Catch: java.lang.IndexOutOfBoundsException -> Lb
                return
            Lb:
                r4 = move-exception
                com.google.protobuf.k$c r0 = new com.google.protobuf.k$c
                int r1 = r3.f55901f
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                int r3 = r3.f55900e
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                r2 = 1
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                java.lang.Object[] r3 = new java.lang.Object[]{r1, r3, r2}
                java.lang.String r1 = "Pos: %d, limit: %d, len: %d"
                java.lang.String r3 = java.lang.String.format(r1, r3)
                r0.<init>(r3, r4)
                throw r0
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void x(int r2, boolean r3) throws java.io.IOException {
                r1 = this;
                r0 = 0
                r1.Q(r2, r0)
                byte r2 = (byte) r3
                r1.w(r2)
                return
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void y(int r2, byte[] r3) throws java.io.IOException {
                r1 = this;
                r1.S(r2)
                r0 = 0
                r1.W(r3, r0, r2)
                return
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void z(int r2, com.google.protobuf.AbstractC4890h r3) throws java.io.IOException {
                r1 = this;
                r0 = 2
                r1.Q(r2, r0)
                r1.A(r3)
                return
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.k$c */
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

    /* JADX INFO: renamed from: com.google.protobuf.k$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends com.google.protobuf.AbstractC4896k.a {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final java.io.OutputStream f55902g;

        public d(java.io.OutputStream r1, int r2) {
                r0 = this;
                r0.<init>(r2)
                if (r1 == 0) goto L8
                r0.f55902g = r1
                return
            L8:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                java.lang.String r1 = "out"
                r0.<init>(r1)
                throw r0
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void A(com.google.protobuf.AbstractC4890h r2) throws java.io.IOException {
                r1 = this;
                int r0 = r2.size()
                r1.S(r0)
                r2.E(r1)
                return
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void C(int r2, int r3) throws java.io.IOException {
                r1 = this;
                r0 = 14
                r1.b0(r0)
                r0 = 5
                r1.X(r2, r0)
                r1.V(r3)
                return
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void D(int r2) throws java.io.IOException {
                r1 = this;
                r0 = 4
                r1.b0(r0)
                r1.V(r2)
                return
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void E(int r2, long r3) throws java.io.IOException {
                r1 = this;
                r0 = 18
                r1.b0(r0)
                r0 = 1
                r1.X(r2, r0)
                r1.W(r3)
                return
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void F(long r2) throws java.io.IOException {
                r1 = this;
                r0 = 8
                r1.b0(r0)
                r1.W(r2)
                return
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void H(int r2, int r3) throws java.io.IOException {
                r1 = this;
                r0 = 20
                r1.b0(r0)
                r0 = 0
                r1.X(r2, r0)
                if (r3 < 0) goto Lf
                r1.Y(r3)
                return
            Lf:
                long r2 = (long) r3
                r1.Z(r2)
                return
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void I(int r3) throws java.io.IOException {
                r2 = this;
                if (r3 < 0) goto L6
                r2.S(r3)
                return
            L6:
                long r0 = (long) r3
                r2.U(r0)
                return
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void J(int r2, com.google.protobuf.InterfaceC4889g0 r3) throws java.io.IOException {
                r1 = this;
                r0 = 2
                r1.Q(r2, r0)
                r1.L(r3)
                return
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void K(int r2, com.google.protobuf.InterfaceC4889g0 r3, com.google.protobuf.A0 r4) throws java.io.IOException {
                r1 = this;
                r0 = 2
                r1.Q(r2, r0)
                r2 = r3
                com.google.protobuf.b r2 = (com.google.protobuf.AbstractC4878b) r2
                int r2 = r2.getSerializedSize(r4)
                r1.S(r2)
                com.google.protobuf.l r1 = r1.f55895a
                r4.e(r3, r1)
                return
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void L(com.google.protobuf.InterfaceC4889g0 r2) throws java.io.IOException {
                r1 = this;
                int r0 = r2.getSerializedSize()
                r1.S(r0)
                r2.writeTo(r1)
                return
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void M(int r4, com.google.protobuf.InterfaceC4889g0 r5) throws java.io.IOException {
                r3 = this;
                r0 = 1
                r1 = 3
                r3.Q(r0, r1)
                r2 = 2
                r3.R(r2, r4)
                r3.J(r1, r5)
                r4 = 4
                r3.Q(r0, r4)
                return
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void N(int r4, com.google.protobuf.AbstractC4890h r5) throws java.io.IOException {
                r3 = this;
                r0 = 1
                r1 = 3
                r3.Q(r0, r1)
                r2 = 2
                r3.R(r2, r4)
                r3.z(r1, r5)
                r4 = 4
                r3.Q(r0, r4)
                return
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void O(int r2, java.lang.String r3) throws java.io.IOException {
                r1 = this;
                r0 = 2
                r1.Q(r2, r0)
                r1.P(r3)
                return
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void P(java.lang.String r7) throws java.io.IOException {
                r6 = this;
                int r0 = r7.length()     // Catch: com.google.protobuf.S0.d -> L20
                int r0 = r0 * 3
                int r1 = com.google.protobuf.AbstractC4896k.s(r0)     // Catch: com.google.protobuf.S0.d -> L20
                int r2 = r1 + r0
                int r3 = r6.f55897e
                if (r2 <= r3) goto L22
                byte[] r1 = new byte[r0]     // Catch: com.google.protobuf.S0.d -> L20
                com.google.protobuf.S0$b r2 = com.google.protobuf.S0.f55818a     // Catch: com.google.protobuf.S0.d -> L20
                r3 = 0
                int r0 = r2.d(r7, r1, r3, r0)     // Catch: com.google.protobuf.S0.d -> L20
                r6.S(r0)     // Catch: com.google.protobuf.S0.d -> L20
                r6.c0(r1, r3, r0)     // Catch: com.google.protobuf.S0.d -> L20
                return
            L20:
                r0 = move-exception
                goto L6e
            L22:
                int r0 = r6.f55898f     // Catch: com.google.protobuf.S0.d -> L20
                int r0 = r3 - r0
                if (r2 <= r0) goto L2b
                r6.a0()     // Catch: com.google.protobuf.S0.d -> L20
            L2b:
                int r0 = r7.length()     // Catch: com.google.protobuf.S0.d -> L20
                int r0 = com.google.protobuf.AbstractC4896k.s(r0)     // Catch: com.google.protobuf.S0.d -> L20
                int r2 = r6.f55898f     // Catch: com.google.protobuf.S0.d -> L20
                byte[] r4 = r6.f55896d
                if (r0 != r1) goto L53
                int r1 = r2 + r0
                r6.f55898f = r1     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L4f com.google.protobuf.S0.d -> L51
                int r3 = r3 - r1
                com.google.protobuf.S0$b r5 = com.google.protobuf.S0.f55818a     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L4f com.google.protobuf.S0.d -> L51
                int r1 = r5.d(r7, r4, r1, r3)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L4f com.google.protobuf.S0.d -> L51
                r6.f55898f = r2     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L4f com.google.protobuf.S0.d -> L51
                int r3 = r1 - r2
                int r3 = r3 - r0
                r6.Y(r3)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L4f com.google.protobuf.S0.d -> L51
                r6.f55898f = r1     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L4f com.google.protobuf.S0.d -> L51
                goto L64
            L4f:
                r0 = move-exception
                goto L65
            L51:
                r0 = move-exception
                goto L6b
            L53:
                int r0 = com.google.protobuf.S0.c(r7)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L4f com.google.protobuf.S0.d -> L51
                r6.Y(r0)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L4f com.google.protobuf.S0.d -> L51
                int r1 = r6.f55898f     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L4f com.google.protobuf.S0.d -> L51
                com.google.protobuf.S0$b r3 = com.google.protobuf.S0.f55818a     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L4f com.google.protobuf.S0.d -> L51
                int r0 = r3.d(r7, r4, r1, r0)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L4f com.google.protobuf.S0.d -> L51
                r6.f55898f = r0     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L4f com.google.protobuf.S0.d -> L51
            L64:
                return
            L65:
                com.google.protobuf.k$c r1 = new com.google.protobuf.k$c     // Catch: com.google.protobuf.S0.d -> L20
                r1.<init>(r0)     // Catch: com.google.protobuf.S0.d -> L20
                throw r1     // Catch: com.google.protobuf.S0.d -> L20
            L6b:
                r6.f55898f = r2     // Catch: com.google.protobuf.S0.d -> L20
                throw r0     // Catch: com.google.protobuf.S0.d -> L20
            L6e:
                r6.v(r7, r0)
                return
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void Q(int r1, int r2) throws java.io.IOException {
                r0 = this;
                int r1 = r1 << 3
                r1 = r1 | r2
                r0.S(r1)
                return
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void R(int r2, int r3) throws java.io.IOException {
                r1 = this;
                r0 = 20
                r1.b0(r0)
                r0 = 0
                r1.X(r2, r0)
                r1.Y(r3)
                return
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void S(int r2) throws java.io.IOException {
                r1 = this;
                r0 = 5
                r1.b0(r0)
                r1.Y(r2)
                return
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void T(int r2, long r3) throws java.io.IOException {
                r1 = this;
                r0 = 20
                r1.b0(r0)
                r0 = 0
                r1.X(r2, r0)
                r1.Z(r3)
                return
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void U(long r2) throws java.io.IOException {
                r1 = this;
                r0 = 10
                r1.b0(r0)
                r1.Z(r2)
                return
        }

        @Override // com.google.protobuf.AbstractC4888g
        public final void a(byte[] r1, int r2, int r3) throws java.io.IOException {
                r0 = this;
                r0.c0(r1, r2, r3)
                return
        }

        public final void a0() throws java.io.IOException {
                r4 = this;
                int r0 = r4.f55898f
                java.io.OutputStream r1 = r4.f55902g
                byte[] r2 = r4.f55896d
                r3 = 0
                r1.write(r2, r3, r0)
                r4.f55898f = r3
                return
        }

        public final void b0(int r3) throws java.io.IOException {
                r2 = this;
                int r0 = r2.f55897e
                int r1 = r2.f55898f
                int r0 = r0 - r1
                if (r0 >= r3) goto La
                r2.a0()
            La:
                return
        }

        public final void c0(byte[] r5, int r6, int r7) throws java.io.IOException {
                r4 = this;
                int r0 = r4.f55898f
                int r1 = r4.f55897e
                int r2 = r1 - r0
                byte[] r3 = r4.f55896d
                if (r2 < r7) goto L13
                java.lang.System.arraycopy(r5, r6, r3, r0, r7)
                int r5 = r4.f55898f
                int r5 = r5 + r7
                r4.f55898f = r5
                return
            L13:
                java.lang.System.arraycopy(r5, r6, r3, r0, r2)
                int r6 = r6 + r2
                int r7 = r7 - r2
                r4.f55898f = r1
                r4.a0()
                if (r7 > r1) goto L26
                r0 = 0
                java.lang.System.arraycopy(r5, r6, r3, r0, r7)
                r4.f55898f = r7
                goto L2b
            L26:
                java.io.OutputStream r4 = r4.f55902g
                r4.write(r5, r6, r7)
            L2b:
                return
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void w(byte r3) throws java.io.IOException {
                r2 = this;
                int r0 = r2.f55898f
                int r1 = r2.f55897e
                if (r0 != r1) goto L9
                r2.a0()
            L9:
                int r0 = r2.f55898f
                int r1 = r0 + 1
                r2.f55898f = r1
                byte[] r2 = r2.f55896d
                r2[r0] = r3
                return
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void x(int r2, boolean r3) throws java.io.IOException {
                r1 = this;
                r0 = 11
                r1.b0(r0)
                r0 = 0
                r1.X(r2, r0)
                byte r2 = (byte) r3
                int r3 = r1.f55898f
                int r0 = r3 + 1
                r1.f55898f = r0
                byte[] r1 = r1.f55896d
                r1[r3] = r2
                return
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void y(int r2, byte[] r3) throws java.io.IOException {
                r1 = this;
                r1.S(r2)
                r0 = 0
                r1.c0(r3, r0, r2)
                return
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void z(int r2, com.google.protobuf.AbstractC4890h r3) throws java.io.IOException {
                r1 = this;
                r0 = 2
                r1.Q(r2, r0)
                r1.A(r3)
                return
        }
    }

    static {
            java.lang.Class<com.google.protobuf.k> r0 = com.google.protobuf.AbstractC4896k.class
            java.lang.String r0 = r0.getName()
            java.util.logging.Logger r0 = java.util.logging.Logger.getLogger(r0)
            com.google.protobuf.AbstractC4896k.f55893b = r0
            boolean r0 = com.google.protobuf.R0.f55810e
            com.google.protobuf.AbstractC4896k.f55894c = r0
            return
    }

    public AbstractC4896k() {
            r0 = this;
            r0.<init>()
            return
    }

    public static int b(int r0) {
            int r0 = q(r0)
            int r0 = r0 + 1
            return r0
    }

    public static int c(int r0, com.google.protobuf.AbstractC4890h r1) {
            int r0 = q(r0)
            int r1 = d(r1)
            int r1 = r1 + r0
            return r1
    }

    public static int d(com.google.protobuf.AbstractC4890h r1) {
            int r1 = r1.size()
            int r0 = s(r1)
            int r0 = r0 + r1
            return r0
    }

    public static int e(int r0) {
            int r0 = q(r0)
            int r0 = r0 + 8
            return r0
    }

    public static int f(int r0, int r1) {
            int r0 = q(r0)
            int r1 = l(r1)
            int r1 = r1 + r0
            return r1
    }

    public static int g(int r0) {
            int r0 = q(r0)
            int r0 = r0 + 4
            return r0
    }

    public static int h(int r0) {
            int r0 = q(r0)
            int r0 = r0 + 8
            return r0
    }

    public static int i(int r0) {
            int r0 = q(r0)
            int r0 = r0 + 4
            return r0
    }

    @java.lang.Deprecated
    public static int j(int r0, com.google.protobuf.InterfaceC4889g0 r1, com.google.protobuf.A0 r2) {
            int r0 = q(r0)
            int r0 = r0 * 2
            com.google.protobuf.b r1 = (com.google.protobuf.AbstractC4878b) r1
            int r1 = r1.getSerializedSize(r2)
            int r1 = r1 + r0
            return r1
    }

    public static int k(int r0, int r1) {
            int r0 = q(r0)
            int r1 = l(r1)
            int r1 = r1 + r0
            return r1
    }

    public static int l(int r0) {
            if (r0 < 0) goto L7
            int r0 = s(r0)
            return r0
        L7:
            r0 = 10
            return r0
    }

    public static int m(int r0, long r1) {
            int r0 = q(r0)
            int r1 = u(r1)
            int r1 = r1 + r0
            return r1
    }

    public static int n(com.google.protobuf.O r1) {
            com.google.protobuf.h r0 = r1.f55800d
            if (r0 == 0) goto Lb
            com.google.protobuf.h r1 = r1.f55800d
            int r1 = r1.size()
            goto L20
        Lb:
            com.google.protobuf.h r0 = r1.f55797a
            if (r0 == 0) goto L14
            int r1 = r0.size()
            goto L20
        L14:
            com.google.protobuf.g0 r0 = r1.f55799c
            if (r0 == 0) goto L1f
            com.google.protobuf.g0 r1 = r1.f55799c
            int r1 = r1.getSerializedSize()
            goto L20
        L1f:
            r1 = 0
        L20:
            int r0 = s(r1)
            int r0 = r0 + r1
            return r0
    }

    public static int o(int r1, com.google.protobuf.InterfaceC4889g0 r2) {
            int r1 = q(r1)
            int r2 = r2.getSerializedSize()
            int r0 = s(r2)
            int r0 = r0 + r2
            int r0 = r0 + r1
            return r0
    }

    public static int p(java.lang.String r1) {
            int r1 = com.google.protobuf.S0.c(r1)     // Catch: com.google.protobuf.S0.d -> L5
            goto Lc
        L5:
            java.nio.charset.Charset r0 = com.google.protobuf.K.f55772a
            byte[] r1 = r1.getBytes(r0)
            int r1 = r1.length
        Lc:
            int r0 = s(r1)
            int r0 = r0 + r1
            return r0
    }

    public static int q(int r0) {
            int r0 = r0 << 3
            int r0 = s(r0)
            return r0
    }

    public static int r(int r0, int r1) {
            int r0 = q(r0)
            int r1 = s(r1)
            int r1 = r1 + r0
            return r1
    }

    public static int s(int r1) {
            r0 = r1 & (-128(0xffffffffffffff80, float:NaN))
            if (r0 != 0) goto L6
            r1 = 1
            return r1
        L6:
            r0 = r1 & (-16384(0xffffffffffffc000, float:NaN))
            if (r0 != 0) goto Lc
            r1 = 2
            return r1
        Lc:
            r0 = -2097152(0xffffffffffe00000, float:NaN)
            r0 = r0 & r1
            if (r0 != 0) goto L13
            r1 = 3
            return r1
        L13:
            r0 = -268435456(0xfffffffff0000000, float:-1.5845633E29)
            r1 = r1 & r0
            if (r1 != 0) goto L1a
            r1 = 4
            return r1
        L1a:
            r1 = 5
            return r1
    }

    public static int t(int r0, long r1) {
            int r0 = q(r0)
            int r1 = u(r1)
            int r1 = r1 + r0
            return r1
    }

    public static int u(long r6) {
            r0 = -128(0xffffffffffffff80, double:NaN)
            long r0 = r0 & r6
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 != 0) goto Lb
            return r1
        Lb:
            int r0 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r0 >= 0) goto L12
            r6 = 10
            return r6
        L12:
            r4 = -34359738368(0xfffffff800000000, double:NaN)
            long r4 = r4 & r6
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 == 0) goto L21
            r0 = 28
            long r6 = r6 >>> r0
            r0 = 6
            goto L22
        L21:
            r0 = 2
        L22:
            r4 = -2097152(0xffffffffffe00000, double:NaN)
            long r4 = r4 & r6
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 == 0) goto L2f
            int r0 = r0 + 2
            r4 = 14
            long r6 = r6 >>> r4
        L2f:
            r4 = -16384(0xffffffffffffc000, double:NaN)
            long r6 = r6 & r4
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 == 0) goto L37
            int r0 = r0 + r1
        L37:
            return r0
    }

    public abstract void A(com.google.protobuf.AbstractC4890h r1) throws java.io.IOException;

    public final void B(int r1, double r2) throws java.io.IOException {
            r0 = this;
            long r2 = java.lang.Double.doubleToRawLongBits(r2)
            r0.E(r1, r2)
            return
    }

    public abstract void C(int r1, int r2) throws java.io.IOException;

    public abstract void D(int r1) throws java.io.IOException;

    public abstract void E(int r1, long r2) throws java.io.IOException;

    public abstract void F(long r1) throws java.io.IOException;

    public final void G(float r1, int r2) throws java.io.IOException {
            r0 = this;
            int r1 = java.lang.Float.floatToRawIntBits(r1)
            r0.C(r2, r1)
            return
    }

    public abstract void H(int r1, int r2) throws java.io.IOException;

    public abstract void I(int r1) throws java.io.IOException;

    public abstract void J(int r1, com.google.protobuf.InterfaceC4889g0 r2) throws java.io.IOException;

    public abstract void K(int r1, com.google.protobuf.InterfaceC4889g0 r2, com.google.protobuf.A0 r3) throws java.io.IOException;

    public abstract void L(com.google.protobuf.InterfaceC4889g0 r1) throws java.io.IOException;

    public abstract void M(int r1, com.google.protobuf.InterfaceC4889g0 r2) throws java.io.IOException;

    public abstract void N(int r1, com.google.protobuf.AbstractC4890h r2) throws java.io.IOException;

    public abstract void O(int r1, java.lang.String r2) throws java.io.IOException;

    public abstract void P(java.lang.String r1) throws java.io.IOException;

    public abstract void Q(int r1, int r2) throws java.io.IOException;

    public abstract void R(int r1, int r2) throws java.io.IOException;

    public abstract void S(int r1) throws java.io.IOException;

    public abstract void T(int r1, long r2) throws java.io.IOException;

    public abstract void U(long r1) throws java.io.IOException;

    public final void v(java.lang.String r4, com.google.protobuf.S0.d r5) throws java.io.IOException {
            r3 = this;
            java.util.logging.Level r0 = java.util.logging.Level.WARNING
            java.lang.String r1 = "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!"
            java.util.logging.Logger r2 = com.google.protobuf.AbstractC4896k.f55893b
            r2.log(r0, r1, r5)
            java.nio.charset.Charset r5 = com.google.protobuf.K.f55772a
            byte[] r4 = r4.getBytes(r5)
            int r5 = r4.length     // Catch: java.lang.IndexOutOfBoundsException -> L19
            r3.S(r5)     // Catch: java.lang.IndexOutOfBoundsException -> L19
            int r5 = r4.length     // Catch: java.lang.IndexOutOfBoundsException -> L19
            r0 = 0
            r3.a(r4, r0, r5)     // Catch: java.lang.IndexOutOfBoundsException -> L19
            return
        L19:
            r3 = move-exception
            com.google.protobuf.k$c r4 = new com.google.protobuf.k$c
            r4.<init>(r3)
            throw r4
    }

    public abstract void w(byte r1) throws java.io.IOException;

    public abstract void x(int r1, boolean r2) throws java.io.IOException;

    public abstract void y(int r1, byte[] r2) throws java.io.IOException;

    public abstract void z(int r1, com.google.protobuf.AbstractC4890h r2) throws java.io.IOException;
}
