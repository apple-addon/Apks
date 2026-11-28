package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4860k extends p082de.AbstractC4927f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.util.logging.Logger f55484c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f55485d = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.crypto.tink.shaded.protobuf.C4861l f55486b;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends com.google.crypto.tink.shaded.protobuf.AbstractC4860k {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final byte[] f55487e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f55488f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f55489g;

        public a(byte[] r3, int r4) {
                r2 = this;
                r2.<init>()
                int r0 = r3.length
                int r0 = r0 - r4
                r0 = r0 | r4
                r1 = 0
                if (r0 < 0) goto L10
                r2.f55487e = r3
                r2.f55489g = r1
                r2.f55488f = r4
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

        public final void A1(int r6) throws java.io.IOException {
                r5 = this;
                byte[] r0 = r5.f55487e     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                int r1 = r5.f55489g     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                int r2 = r1 + 1
                r5.f55489g = r2     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                r3 = r6 & 255(0xff, float:3.57E-43)
                byte r3 = (byte) r3     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                r0[r1] = r3     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                int r3 = r1 + 2
                r5.f55489g = r3     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                int r4 = r6 >> 8
                r4 = r4 & 255(0xff, float:3.57E-43)
                byte r4 = (byte) r4     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                r0[r2] = r4     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                int r2 = r1 + 3
                r5.f55489g = r2     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                int r4 = r6 >> 16
                r4 = r4 & 255(0xff, float:3.57E-43)
                byte r4 = (byte) r4     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                r0[r3] = r4     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                int r1 = r1 + 4
                r5.f55489g = r1     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                int r6 = r6 >> 24
                r6 = r6 & 255(0xff, float:3.57E-43)
                byte r6 = (byte) r6     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                r0[r2] = r6     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                return
            L2f:
                r6 = move-exception
                com.google.crypto.tink.shaded.protobuf.k$b r0 = new com.google.crypto.tink.shaded.protobuf.k$b
                int r1 = r5.f55489g
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                int r5 = r5.f55488f
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                r2 = 1
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                java.lang.Object[] r5 = new java.lang.Object[]{r1, r5, r2}
                java.lang.String r1 = "Pos: %d, limit: %d, len: %d"
                java.lang.String r5 = java.lang.String.format(r1, r5)
                r0.<init>(r5, r6)
                throw r0
        }

        public final void B1(int r2, long r3) throws java.io.IOException {
                r1 = this;
                r0 = 1
                r1.H1(r2, r0)
                r1.C1(r3)
                return
        }

        public final void C1(long r8) throws java.io.IOException {
                r7 = this;
                byte[] r0 = r7.f55487e     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                int r1 = r7.f55489g     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                int r2 = r1 + 1
                r7.f55489g = r2     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                int r3 = (int) r8     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r3 = r3 & 255(0xff, float:3.57E-43)
                byte r3 = (byte) r3     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r0[r1] = r3     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                int r3 = r1 + 2
                r7.f55489g = r3     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r4 = 8
                long r5 = r8 >> r4
                int r5 = (int) r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r5 = r5 & 255(0xff, float:3.57E-43)
                byte r5 = (byte) r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r0[r2] = r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                int r2 = r1 + 3
                r7.f55489g = r2     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r5 = 16
                long r5 = r8 >> r5
                int r5 = (int) r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r5 = r5 & 255(0xff, float:3.57E-43)
                byte r5 = (byte) r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r0[r3] = r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                int r3 = r1 + 4
                r7.f55489g = r3     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r5 = 24
                long r5 = r8 >> r5
                int r5 = (int) r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r5 = r5 & 255(0xff, float:3.57E-43)
                byte r5 = (byte) r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r0[r2] = r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                int r2 = r1 + 5
                r7.f55489g = r2     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r5 = 32
                long r5 = r8 >> r5
                int r5 = (int) r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r5 = r5 & 255(0xff, float:3.57E-43)
                byte r5 = (byte) r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r0[r3] = r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                int r3 = r1 + 6
                r7.f55489g = r3     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r5 = 40
                long r5 = r8 >> r5
                int r5 = (int) r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r5 = r5 & 255(0xff, float:3.57E-43)
                byte r5 = (byte) r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r0[r2] = r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                int r2 = r1 + 7
                r7.f55489g = r2     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r5 = 48
                long r5 = r8 >> r5
                int r5 = (int) r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r5 = r5 & 255(0xff, float:3.57E-43)
                byte r5 = (byte) r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r0[r3] = r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                int r1 = r1 + r4
                r7.f55489g = r1     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r1 = 56
                long r8 = r8 >> r1
                int r8 = (int) r8     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r8 = r8 & 255(0xff, float:3.57E-43)
                byte r8 = (byte) r8     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r0[r2] = r8     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                return
            L6f:
                r8 = move-exception
                com.google.crypto.tink.shaded.protobuf.k$b r9 = new com.google.crypto.tink.shaded.protobuf.k$b
                int r0 = r7.f55489g
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                int r7 = r7.f55488f
                java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
                r1 = 1
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                java.lang.Object[] r7 = new java.lang.Object[]{r0, r7, r1}
                java.lang.String r0 = "Pos: %d, limit: %d, len: %d"
                java.lang.String r7 = java.lang.String.format(r0, r7)
                r9.<init>(r7, r8)
                throw r9
        }

        public final void D1(int r2, int r3) throws java.io.IOException {
                r1 = this;
                r0 = 0
                r1.H1(r2, r0)
                r1.E1(r3)
                return
        }

        public final void E1(int r3) throws java.io.IOException {
                r2 = this;
                if (r3 < 0) goto L6
                r2.J1(r3)
                return
            L6:
                long r0 = (long) r3
                r2.L1(r0)
                return
        }

        public final void F1(byte[] r3, int r4, int r5) throws java.io.IOException {
                r2 = this;
                byte[] r0 = r2.f55487e     // Catch: java.lang.IndexOutOfBoundsException -> Ld
                int r1 = r2.f55489g     // Catch: java.lang.IndexOutOfBoundsException -> Ld
                java.lang.System.arraycopy(r3, r4, r0, r1, r5)     // Catch: java.lang.IndexOutOfBoundsException -> Ld
                int r3 = r2.f55489g     // Catch: java.lang.IndexOutOfBoundsException -> Ld
                int r3 = r3 + r5
                r2.f55489g = r3     // Catch: java.lang.IndexOutOfBoundsException -> Ld
                return
            Ld:
                r3 = move-exception
                com.google.crypto.tink.shaded.protobuf.k$b r4 = new com.google.crypto.tink.shaded.protobuf.k$b
                int r0 = r2.f55489g
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                int r2 = r2.f55488f
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                java.lang.Object[] r2 = new java.lang.Object[]{r0, r2, r5}
                java.lang.String r5 = "Pos: %d, limit: %d, len: %d"
                java.lang.String r2 = java.lang.String.format(r5, r2)
                r4.<init>(r2, r3)
                throw r4
        }

        public final void G1(int r6, java.lang.String r7) throws java.io.IOException {
                r5 = this;
                r0 = 2
                r5.H1(r6, r0)
                int r6 = r5.f55489g
                int r0 = r7.length()     // Catch: com.google.crypto.tink.shaded.protobuf.q0.d -> L35 java.lang.IndexOutOfBoundsException -> L4d
                int r0 = r0 * 3
                int r0 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.t1(r0)     // Catch: com.google.crypto.tink.shaded.protobuf.q0.d -> L35 java.lang.IndexOutOfBoundsException -> L4d
                int r1 = r7.length()     // Catch: com.google.crypto.tink.shaded.protobuf.q0.d -> L35 java.lang.IndexOutOfBoundsException -> L4d
                int r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.t1(r1)     // Catch: com.google.crypto.tink.shaded.protobuf.q0.d -> L35 java.lang.IndexOutOfBoundsException -> L4d
                byte[] r2 = r5.f55487e
                if (r1 != r0) goto L37
                int r0 = r6 + r1
                r5.f55489g = r0     // Catch: com.google.crypto.tink.shaded.protobuf.q0.d -> L35 java.lang.IndexOutOfBoundsException -> L4d
                int r3 = r5.v1()     // Catch: com.google.crypto.tink.shaded.protobuf.q0.d -> L35 java.lang.IndexOutOfBoundsException -> L4d
                com.google.crypto.tink.shaded.protobuf.q0$b r4 = com.google.crypto.tink.shaded.protobuf.q0.f55518a     // Catch: com.google.crypto.tink.shaded.protobuf.q0.d -> L35 java.lang.IndexOutOfBoundsException -> L4d
                int r0 = r4.b(r7, r2, r0, r3)     // Catch: com.google.crypto.tink.shaded.protobuf.q0.d -> L35 java.lang.IndexOutOfBoundsException -> L4d
                r5.f55489g = r6     // Catch: com.google.crypto.tink.shaded.protobuf.q0.d -> L35 java.lang.IndexOutOfBoundsException -> L4d
                int r2 = r0 - r6
                int r2 = r2 - r1
                r5.J1(r2)     // Catch: com.google.crypto.tink.shaded.protobuf.q0.d -> L35 java.lang.IndexOutOfBoundsException -> L4d
                r5.f55489g = r0     // Catch: com.google.crypto.tink.shaded.protobuf.q0.d -> L35 java.lang.IndexOutOfBoundsException -> L4d
                return
            L35:
                r0 = move-exception
                goto L54
            L37:
                int r0 = com.google.crypto.tink.shaded.protobuf.q0.b(r7)     // Catch: com.google.crypto.tink.shaded.protobuf.q0.d -> L35 java.lang.IndexOutOfBoundsException -> L4d
                r5.J1(r0)     // Catch: com.google.crypto.tink.shaded.protobuf.q0.d -> L35 java.lang.IndexOutOfBoundsException -> L4d
                int r0 = r5.f55489g     // Catch: com.google.crypto.tink.shaded.protobuf.q0.d -> L35 java.lang.IndexOutOfBoundsException -> L4d
                int r1 = r5.v1()     // Catch: com.google.crypto.tink.shaded.protobuf.q0.d -> L35 java.lang.IndexOutOfBoundsException -> L4d
                com.google.crypto.tink.shaded.protobuf.q0$b r3 = com.google.crypto.tink.shaded.protobuf.q0.f55518a     // Catch: com.google.crypto.tink.shaded.protobuf.q0.d -> L35 java.lang.IndexOutOfBoundsException -> L4d
                int r0 = r3.b(r7, r2, r0, r1)     // Catch: com.google.crypto.tink.shaded.protobuf.q0.d -> L35 java.lang.IndexOutOfBoundsException -> L4d
                r5.f55489g = r0     // Catch: com.google.crypto.tink.shaded.protobuf.q0.d -> L35 java.lang.IndexOutOfBoundsException -> L4d
                return
            L4d:
                r5 = move-exception
                com.google.crypto.tink.shaded.protobuf.k$b r6 = new com.google.crypto.tink.shaded.protobuf.k$b
                r6.<init>(r5)
                throw r6
            L54:
                r5.f55489g = r6
                java.util.logging.Level r6 = java.util.logging.Level.WARNING
                java.lang.String r1 = "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!"
                java.util.logging.Logger r2 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.f55484c
                r2.log(r6, r1, r0)
                java.nio.charset.Charset r6 = com.google.crypto.tink.shaded.protobuf.C4873y.f55538a
                byte[] r6 = r7.getBytes(r6)
                int r7 = r6.length     // Catch: com.google.crypto.tink.shaded.protobuf.AbstractC4860k.b -> L6f java.lang.IndexOutOfBoundsException -> L71
                r5.J1(r7)     // Catch: com.google.crypto.tink.shaded.protobuf.AbstractC4860k.b -> L6f java.lang.IndexOutOfBoundsException -> L71
                int r7 = r6.length     // Catch: com.google.crypto.tink.shaded.protobuf.AbstractC4860k.b -> L6f java.lang.IndexOutOfBoundsException -> L71
                r0 = 0
                r5.F1(r6, r0, r7)     // Catch: com.google.crypto.tink.shaded.protobuf.AbstractC4860k.b -> L6f java.lang.IndexOutOfBoundsException -> L71
                return
            L6f:
                r5 = move-exception
                throw r5
            L71:
                r5 = move-exception
                com.google.crypto.tink.shaded.protobuf.k$b r6 = new com.google.crypto.tink.shaded.protobuf.k$b
                r6.<init>(r5)
                throw r6
        }

        public final void H1(int r1, int r2) throws java.io.IOException {
                r0 = this;
                int r1 = r1 << 3
                r1 = r1 | r2
                r0.J1(r1)
                return
        }

        public final void I1(int r2, int r3) throws java.io.IOException {
                r1 = this;
                r0 = 0
                r1.H1(r2, r0)
                r1.J1(r3)
                return
        }

        public final void J1(int r5) throws java.io.IOException {
                r4 = this;
                boolean r0 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.f55485d
                byte[] r1 = r4.f55487e
                if (r0 == 0) goto L9b
                boolean r0 = com.google.crypto.tink.shaded.protobuf.C4853d.a()
                if (r0 != 0) goto L9b
                int r0 = r4.v1()
                r2 = 5
                if (r0 < r2) goto L9b
                r0 = r5 & (-128(0xffffffffffffff80, float:NaN))
                if (r0 != 0) goto L23
                int r0 = r4.f55489g
                int r2 = r0 + 1
                r4.f55489g = r2
                long r2 = (long) r0
                byte r4 = (byte) r5
                com.google.crypto.tink.shaded.protobuf.p0.j(r1, r2, r4)
                return
            L23:
                int r0 = r4.f55489g
                int r2 = r0 + 1
                r4.f55489g = r2
                long r2 = (long) r0
                r0 = r5 | 128(0x80, float:1.8E-43)
                byte r0 = (byte) r0
                com.google.crypto.tink.shaded.protobuf.p0.j(r1, r2, r0)
                int r0 = r5 >>> 7
                r2 = r0 & (-128(0xffffffffffffff80, float:NaN))
                if (r2 != 0) goto L42
                int r5 = r4.f55489g
                int r2 = r5 + 1
                r4.f55489g = r2
                long r4 = (long) r5
                byte r0 = (byte) r0
                com.google.crypto.tink.shaded.protobuf.p0.j(r1, r4, r0)
                return
            L42:
                int r2 = r4.f55489g
                int r3 = r2 + 1
                r4.f55489g = r3
                long r2 = (long) r2
                r0 = r0 | 128(0x80, float:1.8E-43)
                byte r0 = (byte) r0
                com.google.crypto.tink.shaded.protobuf.p0.j(r1, r2, r0)
                int r0 = r5 >>> 14
                r2 = r0 & (-128(0xffffffffffffff80, float:NaN))
                if (r2 != 0) goto L61
                int r5 = r4.f55489g
                int r2 = r5 + 1
                r4.f55489g = r2
                long r4 = (long) r5
                byte r0 = (byte) r0
                com.google.crypto.tink.shaded.protobuf.p0.j(r1, r4, r0)
                return
            L61:
                int r2 = r4.f55489g
                int r3 = r2 + 1
                r4.f55489g = r3
                long r2 = (long) r2
                r0 = r0 | 128(0x80, float:1.8E-43)
                byte r0 = (byte) r0
                com.google.crypto.tink.shaded.protobuf.p0.j(r1, r2, r0)
                int r0 = r5 >>> 21
                r2 = r0 & (-128(0xffffffffffffff80, float:NaN))
                if (r2 != 0) goto L80
                int r5 = r4.f55489g
                int r2 = r5 + 1
                r4.f55489g = r2
                long r4 = (long) r5
                byte r0 = (byte) r0
                com.google.crypto.tink.shaded.protobuf.p0.j(r1, r4, r0)
                return
            L80:
                int r2 = r4.f55489g
                int r3 = r2 + 1
                r4.f55489g = r3
                long r2 = (long) r2
                r0 = r0 | 128(0x80, float:1.8E-43)
                byte r0 = (byte) r0
                com.google.crypto.tink.shaded.protobuf.p0.j(r1, r2, r0)
                int r5 = r5 >>> 28
                int r0 = r4.f55489g
                int r2 = r0 + 1
                r4.f55489g = r2
                long r2 = (long) r0
                byte r4 = (byte) r5
                com.google.crypto.tink.shaded.protobuf.p0.j(r1, r2, r4)
                return
            L9b:
                r0 = r5 & (-128(0xffffffffffffff80, float:NaN))
                if (r0 != 0) goto Lab
                int r0 = r4.f55489g     // Catch: java.lang.IndexOutOfBoundsException -> La9
                int r2 = r0 + 1
                r4.f55489g = r2     // Catch: java.lang.IndexOutOfBoundsException -> La9
                byte r5 = (byte) r5     // Catch: java.lang.IndexOutOfBoundsException -> La9
                r1[r0] = r5     // Catch: java.lang.IndexOutOfBoundsException -> La9
                return
            La9:
                r5 = move-exception
                goto Lbb
            Lab:
                int r0 = r4.f55489g     // Catch: java.lang.IndexOutOfBoundsException -> La9
                int r2 = r0 + 1
                r4.f55489g = r2     // Catch: java.lang.IndexOutOfBoundsException -> La9
                r2 = r5 & 127(0x7f, float:1.78E-43)
                r2 = r2 | 128(0x80, float:1.8E-43)
                byte r2 = (byte) r2     // Catch: java.lang.IndexOutOfBoundsException -> La9
                r1[r0] = r2     // Catch: java.lang.IndexOutOfBoundsException -> La9
                int r5 = r5 >>> 7
                goto L9b
            Lbb:
                com.google.crypto.tink.shaded.protobuf.k$b r0 = new com.google.crypto.tink.shaded.protobuf.k$b
                int r1 = r4.f55489g
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                int r4 = r4.f55488f
                java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
                r2 = 1
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                java.lang.Object[] r4 = new java.lang.Object[]{r1, r4, r2}
                java.lang.String r1 = "Pos: %d, limit: %d, len: %d"
                java.lang.String r4 = java.lang.String.format(r1, r4)
                r0.<init>(r4, r5)
                throw r0
        }

        public final void K1(int r2, long r3) throws java.io.IOException {
                r1 = this;
                r0 = 0
                r1.H1(r2, r0)
                r1.L1(r3)
                return
        }

        public final void L1(long r10) throws java.io.IOException {
                r9 = this;
                boolean r0 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.f55485d
                r1 = 7
                r2 = 0
                r4 = -128(0xffffffffffffff80, double:NaN)
                byte[] r6 = r9.f55487e
                if (r0 == 0) goto L38
                int r0 = r9.v1()
                r7 = 10
                if (r0 < r7) goto L38
            L13:
                long r7 = r10 & r4
                int r0 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
                if (r0 != 0) goto L26
                int r0 = r9.f55489g
                int r1 = r0 + 1
                r9.f55489g = r1
                long r0 = (long) r0
                int r9 = (int) r10
                byte r9 = (byte) r9
                com.google.crypto.tink.shaded.protobuf.p0.j(r6, r0, r9)
                return
            L26:
                int r0 = r9.f55489g
                int r7 = r0 + 1
                r9.f55489g = r7
                long r7 = (long) r0
                int r0 = (int) r10
                r0 = r0 & 127(0x7f, float:1.78E-43)
                r0 = r0 | 128(0x80, float:1.8E-43)
                byte r0 = (byte) r0
                com.google.crypto.tink.shaded.protobuf.p0.j(r6, r7, r0)
                long r10 = r10 >>> r1
                goto L13
            L38:
                long r7 = r10 & r4
                int r0 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
                if (r0 != 0) goto L4b
                int r0 = r9.f55489g     // Catch: java.lang.IndexOutOfBoundsException -> L49
                int r1 = r0 + 1
                r9.f55489g = r1     // Catch: java.lang.IndexOutOfBoundsException -> L49
                int r10 = (int) r10     // Catch: java.lang.IndexOutOfBoundsException -> L49
                byte r10 = (byte) r10     // Catch: java.lang.IndexOutOfBoundsException -> L49
                r6[r0] = r10     // Catch: java.lang.IndexOutOfBoundsException -> L49
                return
            L49:
                r10 = move-exception
                goto L5b
            L4b:
                int r0 = r9.f55489g     // Catch: java.lang.IndexOutOfBoundsException -> L49
                int r7 = r0 + 1
                r9.f55489g = r7     // Catch: java.lang.IndexOutOfBoundsException -> L49
                int r7 = (int) r10     // Catch: java.lang.IndexOutOfBoundsException -> L49
                r7 = r7 & 127(0x7f, float:1.78E-43)
                r7 = r7 | 128(0x80, float:1.8E-43)
                byte r7 = (byte) r7     // Catch: java.lang.IndexOutOfBoundsException -> L49
                r6[r0] = r7     // Catch: java.lang.IndexOutOfBoundsException -> L49
                long r10 = r10 >>> r1
                goto L38
            L5b:
                com.google.crypto.tink.shaded.protobuf.k$b r11 = new com.google.crypto.tink.shaded.protobuf.k$b
                int r0 = r9.f55489g
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                int r9 = r9.f55488f
                java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
                r1 = 1
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                java.lang.Object[] r9 = new java.lang.Object[]{r0, r9, r1}
                java.lang.String r0 = "Pos: %d, limit: %d, len: %d"
                java.lang.String r9 = java.lang.String.format(r0, r9)
                r11.<init>(r9, r10)
                throw r11
        }

        public final int v1() {
                r1 = this;
                int r0 = r1.f55488f
                int r1 = r1.f55489g
                int r0 = r0 - r1
                return r0
        }

        public final void w1(byte r4) throws java.io.IOException {
                r3 = this;
                byte[] r0 = r3.f55487e     // Catch: java.lang.IndexOutOfBoundsException -> Lb
                int r1 = r3.f55489g     // Catch: java.lang.IndexOutOfBoundsException -> Lb
                int r2 = r1 + 1
                r3.f55489g = r2     // Catch: java.lang.IndexOutOfBoundsException -> Lb
                r0[r1] = r4     // Catch: java.lang.IndexOutOfBoundsException -> Lb
                return
            Lb:
                r4 = move-exception
                com.google.crypto.tink.shaded.protobuf.k$b r0 = new com.google.crypto.tink.shaded.protobuf.k$b
                int r1 = r3.f55489g
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                int r3 = r3.f55488f
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                r2 = 1
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                java.lang.Object[] r3 = new java.lang.Object[]{r1, r3, r2}
                java.lang.String r1 = "Pos: %d, limit: %d, len: %d"
                java.lang.String r3 = java.lang.String.format(r1, r3)
                r0.<init>(r3, r4)
                throw r0
        }

        public final void x1(int r2, boolean r3) throws java.io.IOException {
                r1 = this;
                r0 = 0
                r1.H1(r2, r0)
                byte r2 = (byte) r3
                r1.w1(r2)
                return
        }

        public final void y1(int r2, com.google.crypto.tink.shaded.protobuf.AbstractC4857h r3) throws java.io.IOException {
                r1 = this;
                r0 = 2
                r1.H1(r2, r0)
                int r2 = r3.size()
                r1.J1(r2)
                r3.B(r1)
                return
        }

        public final void z1(int r2, int r3) throws java.io.IOException {
                r1 = this;
                r0 = 5
                r1.H1(r2, r0)
                r1.A1(r3)
                return
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.k$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends java.io.IOException {
        private static final long serialVersionUID = -6947486886997889499L;

        public b(java.lang.IndexOutOfBoundsException r2) {
                r1 = this;
                java.lang.String r0 = "CodedOutputStream was writing to a flat byte array and ran out of space."
                r1.<init>(r0, r2)
                return
        }

        public b(java.lang.String r2, java.lang.IndexOutOfBoundsException r3) {
                r1 = this;
                java.lang.String r0 = "CodedOutputStream was writing to a flat byte array and ran out of space.: "
                java.lang.String r2 = r0.concat(r2)
                r1.<init>(r2, r3)
                return
        }
    }

    static {
            java.lang.Class<com.google.crypto.tink.shaded.protobuf.k> r0 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.class
            java.lang.String r0 = r0.getName()
            java.util.logging.Logger r0 = java.util.logging.Logger.getLogger(r0)
            com.google.crypto.tink.shaded.protobuf.AbstractC4860k.f55484c = r0
            boolean r0 = com.google.crypto.tink.shaded.protobuf.p0.f55513f
            com.google.crypto.tink.shaded.protobuf.AbstractC4860k.f55485d = r0
            return
    }

    public AbstractC4860k() {
            r1 = this;
            r0 = 13
            r1.<init>(r0)
            return
    }

    public static int h1(int r0, com.google.crypto.tink.shaded.protobuf.AbstractC4857h r1) {
            int r0 = q1(r0)
            int r1 = i1(r1)
            int r1 = r1 + r0
            return r1
    }

    public static int i1(com.google.crypto.tink.shaded.protobuf.AbstractC4857h r1) {
            int r1 = r1.size()
            int r0 = t1(r1)
            int r0 = r0 + r1
            return r0
    }

    public static int j1(int r0) {
            int r0 = q1(r0)
            int r0 = r0 + 4
            return r0
    }

    public static int k1(int r0) {
            int r0 = q1(r0)
            int r0 = r0 + 8
            return r0
    }

    @java.lang.Deprecated
    public static int l1(int r2, com.google.crypto.tink.shaded.protobuf.P r3, com.google.crypto.tink.shaded.protobuf.f0 r4) {
            int r2 = q1(r2)
            int r2 = r2 * 2
            com.google.crypto.tink.shaded.protobuf.a r3 = (com.google.crypto.tink.shaded.protobuf.AbstractC4850a) r3
            int r0 = r3.d()
            r1 = -1
            if (r0 != r1) goto L16
            int r0 = r4.i(r3)
            r3.g(r0)
        L16:
            int r0 = r0 + r2
            return r0
    }

    public static int m1(int r0) {
            if (r0 < 0) goto L7
            int r0 = t1(r0)
            return r0
        L7:
            r0 = 10
            return r0
    }

    public static int n1(com.google.crypto.tink.shaded.protobuf.C r1) {
            com.google.crypto.tink.shaded.protobuf.h r0 = r1.f55379b
            if (r0 == 0) goto Lb
            com.google.crypto.tink.shaded.protobuf.h r1 = r1.f55379b
            int r1 = r1.size()
            goto L17
        Lb:
            com.google.crypto.tink.shaded.protobuf.P r0 = r1.f55378a
            if (r0 == 0) goto L16
            com.google.crypto.tink.shaded.protobuf.P r1 = r1.f55378a
            int r1 = r1.getSerializedSize()
            goto L17
        L16:
            r1 = 0
        L17:
            int r0 = t1(r1)
            int r0 = r0 + r1
            return r0
    }

    public static int o1(java.lang.String r1) {
            int r1 = com.google.crypto.tink.shaded.protobuf.q0.b(r1)     // Catch: com.google.crypto.tink.shaded.protobuf.q0.d -> L5
            goto Lc
        L5:
            java.nio.charset.Charset r0 = com.google.crypto.tink.shaded.protobuf.C4873y.f55538a
            byte[] r1 = r1.getBytes(r0)
            int r1 = r1.length
        Lc:
            int r0 = t1(r1)
            int r0 = r0 + r1
            return r0
    }

    public static int q1(int r0) {
            int r0 = r0 << 3
            int r0 = t1(r0)
            return r0
    }

    public static int r1(int r0, int r1) {
            int r0 = q1(r0)
            int r1 = t1(r1)
            int r1 = r1 + r0
            return r1
    }

    public static int t1(int r1) {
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

    public static int u1(long r6) {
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
}
