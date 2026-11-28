package androidx.glance.appwidget.protobuf;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2889l extends androidx.glance.appwidget.protobuf.AbstractC2884g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.logging.Logger f31335b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f31336c = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.glance.appwidget.protobuf.C2890m f31337a;

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a extends androidx.glance.appwidget.protobuf.AbstractC2889l {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f31338d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f31339e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f31340f;

        public a(int r2) {
                r1 = this;
                r1.<init>()
                if (r2 < 0) goto L13
                r0 = 20
                int r2 = java.lang.Math.max(r2, r0)
                byte[] r2 = new byte[r2]
                r1.f31338d = r2
                int r2 = r2.length
                r1.f31339e = r2
                return
            L13:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = "bufferSize must be >= 0"
                r1.<init>(r2)
                throw r1
        }

        public final void D(int r6) {
                r5 = this;
                int r0 = r5.f31340f
                int r1 = r0 + 1
                r5.f31340f = r1
                r2 = r6 & 255(0xff, float:3.57E-43)
                byte r2 = (byte) r2
                byte[] r3 = r5.f31338d
                r3[r0] = r2
                int r2 = r0 + 2
                r5.f31340f = r2
                int r4 = r6 >> 8
                r4 = r4 & 255(0xff, float:3.57E-43)
                byte r4 = (byte) r4
                r3[r1] = r4
                int r1 = r0 + 3
                r5.f31340f = r1
                int r4 = r6 >> 16
                r4 = r4 & 255(0xff, float:3.57E-43)
                byte r4 = (byte) r4
                r3[r2] = r4
                int r0 = r0 + 4
                r5.f31340f = r0
                int r5 = r6 >> 24
                r5 = r5 & 255(0xff, float:3.57E-43)
                byte r5 = (byte) r5
                r3[r1] = r5
                return
        }

        public final void E(long r10) {
                r9 = this;
                int r0 = r9.f31340f
                int r1 = r0 + 1
                r9.f31340f = r1
                r2 = 255(0xff, double:1.26E-321)
                long r4 = r10 & r2
                int r4 = (int) r4
                byte r4 = (byte) r4
                byte[] r5 = r9.f31338d
                r5[r0] = r4
                int r4 = r0 + 2
                r9.f31340f = r4
                r6 = 8
                long r7 = r10 >> r6
                long r7 = r7 & r2
                int r7 = (int) r7
                byte r7 = (byte) r7
                r5[r1] = r7
                int r1 = r0 + 3
                r9.f31340f = r1
                r7 = 16
                long r7 = r10 >> r7
                long r7 = r7 & r2
                int r7 = (int) r7
                byte r7 = (byte) r7
                r5[r4] = r7
                int r4 = r0 + 4
                r9.f31340f = r4
                r7 = 24
                long r7 = r10 >> r7
                long r2 = r2 & r7
                int r2 = (int) r2
                byte r2 = (byte) r2
                r5[r1] = r2
                int r1 = r0 + 5
                r9.f31340f = r1
                r2 = 32
                long r2 = r10 >> r2
                int r2 = (int) r2
                r2 = r2 & 255(0xff, float:3.57E-43)
                byte r2 = (byte) r2
                r5[r4] = r2
                int r2 = r0 + 6
                r9.f31340f = r2
                r3 = 40
                long r3 = r10 >> r3
                int r3 = (int) r3
                r3 = r3 & 255(0xff, float:3.57E-43)
                byte r3 = (byte) r3
                r5[r1] = r3
                int r1 = r0 + 7
                r9.f31340f = r1
                r3 = 48
                long r3 = r10 >> r3
                int r3 = (int) r3
                r3 = r3 & 255(0xff, float:3.57E-43)
                byte r3 = (byte) r3
                r5[r2] = r3
                int r0 = r0 + r6
                r9.f31340f = r0
                r9 = 56
                long r9 = r10 >> r9
                int r9 = (int) r9
                r9 = r9 & 255(0xff, float:3.57E-43)
                byte r9 = (byte) r9
                r5[r1] = r9
                return
        }

        public final void F(int r1, int r2) {
                r0 = this;
                int r1 = r1 << 3
                r1 = r1 | r2
                r0.G(r1)
                return
        }

        public final void G(int r5) {
                r4 = this;
                boolean r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.f31336c
                byte[] r1 = r4.f31338d
                if (r0 == 0) goto L28
            L6:
                r0 = r5 & (-128(0xffffffffffffff80, float:NaN))
                if (r0 != 0) goto L16
                int r0 = r4.f31340f
                int r2 = r0 + 1
                r4.f31340f = r2
                long r2 = (long) r0
                byte r4 = (byte) r5
                androidx.glance.appwidget.protobuf.p0.k(r1, r2, r4)
                return
            L16:
                int r0 = r4.f31340f
                int r2 = r0 + 1
                r4.f31340f = r2
                long r2 = (long) r0
                r0 = r5 | 128(0x80, float:1.8E-43)
                r0 = r0 & 255(0xff, float:3.57E-43)
                byte r0 = (byte) r0
                androidx.glance.appwidget.protobuf.p0.k(r1, r2, r0)
                int r5 = r5 >>> 7
                goto L6
            L28:
                r0 = r5 & (-128(0xffffffffffffff80, float:NaN))
                if (r0 != 0) goto L36
                int r0 = r4.f31340f
                int r2 = r0 + 1
                r4.f31340f = r2
                byte r4 = (byte) r5
                r1[r0] = r4
                return
            L36:
                int r0 = r4.f31340f
                int r2 = r0 + 1
                r4.f31340f = r2
                r2 = r5 | 128(0x80, float:1.8E-43)
                r2 = r2 & 255(0xff, float:3.57E-43)
                byte r2 = (byte) r2
                r1[r0] = r2
                int r5 = r5 >>> 7
                goto L28
        }

        public final void H(long r10) {
                r9 = this;
                boolean r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.f31336c
                r1 = 7
                r2 = 0
                r4 = -128(0xffffffffffffff80, double:NaN)
                byte[] r6 = r9.f31338d
                if (r0 == 0) goto L30
            Lb:
                long r7 = r10 & r4
                int r0 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
                if (r0 != 0) goto L1e
                int r0 = r9.f31340f
                int r1 = r0 + 1
                r9.f31340f = r1
                long r0 = (long) r0
                int r9 = (int) r10
                byte r9 = (byte) r9
                androidx.glance.appwidget.protobuf.p0.k(r6, r0, r9)
                return
            L1e:
                int r0 = r9.f31340f
                int r7 = r0 + 1
                r9.f31340f = r7
                long r7 = (long) r0
                int r0 = (int) r10
                r0 = r0 | 128(0x80, float:1.8E-43)
                r0 = r0 & 255(0xff, float:3.57E-43)
                byte r0 = (byte) r0
                androidx.glance.appwidget.protobuf.p0.k(r6, r7, r0)
                long r10 = r10 >>> r1
                goto Lb
            L30:
                long r7 = r10 & r4
                int r0 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
                if (r0 != 0) goto L41
                int r0 = r9.f31340f
                int r1 = r0 + 1
                r9.f31340f = r1
                int r9 = (int) r10
                byte r9 = (byte) r9
                r6[r0] = r9
                return
            L41:
                int r0 = r9.f31340f
                int r7 = r0 + 1
                r9.f31340f = r7
                int r7 = (int) r10
                r7 = r7 | 128(0x80, float:1.8E-43)
                r7 = r7 & 255(0xff, float:3.57E-43)
                byte r7 = (byte) r7
                r6[r0] = r7
                long r10 = r10 >>> r1
                goto L30
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.l$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends androidx.glance.appwidget.protobuf.AbstractC2889l {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f31341d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f31342e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f31343f;

        public b(byte[] r3, int r4) {
                r2 = this;
                r2.<init>()
                int r0 = r3.length
                int r0 = r0 - r4
                r0 = r0 | r4
                r1 = 0
                if (r0 < 0) goto L10
                r2.f31341d = r3
                r2.f31343f = r1
                r2.f31342e = r4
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

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void A(int r4) throws java.io.IOException {
                r3 = this;
            L0:
                r0 = r4 & (-128(0xffffffffffffff80, float:NaN))
                byte[] r1 = r3.f31341d
                if (r0 != 0) goto L12
                int r0 = r3.f31343f     // Catch: java.lang.IndexOutOfBoundsException -> L10
                int r2 = r0 + 1
                r3.f31343f = r2     // Catch: java.lang.IndexOutOfBoundsException -> L10
                byte r4 = (byte) r4     // Catch: java.lang.IndexOutOfBoundsException -> L10
                r1[r0] = r4     // Catch: java.lang.IndexOutOfBoundsException -> L10
                return
            L10:
                r4 = move-exception
                goto L22
            L12:
                int r0 = r3.f31343f     // Catch: java.lang.IndexOutOfBoundsException -> L10
                int r2 = r0 + 1
                r3.f31343f = r2     // Catch: java.lang.IndexOutOfBoundsException -> L10
                r2 = r4 | 128(0x80, float:1.8E-43)
                r2 = r2 & 255(0xff, float:3.57E-43)
                byte r2 = (byte) r2     // Catch: java.lang.IndexOutOfBoundsException -> L10
                r1[r0] = r2     // Catch: java.lang.IndexOutOfBoundsException -> L10
                int r4 = r4 >>> 7
                goto L0
            L22:
                androidx.glance.appwidget.protobuf.l$c r0 = new androidx.glance.appwidget.protobuf.l$c
                int r1 = r3.f31343f
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                int r3 = r3.f31342e
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                r2 = 1
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                java.lang.Object[] r3 = new java.lang.Object[]{r1, r3, r2}
                java.lang.String r1 = "Pos: %d, limit: %d, len: %d"
                java.lang.String r3 = java.lang.String.format(r1, r3)
                r0.<init>(r3, r4)
                throw r0
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void B(int r2, long r3) throws java.io.IOException {
                r1 = this;
                r0 = 0
                r1.y(r2, r0)
                r1.C(r3)
                return
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void C(long r10) throws java.io.IOException {
                r9 = this;
                boolean r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.f31336c
                r1 = 7
                r2 = 0
                r4 = -128(0xffffffffffffff80, double:NaN)
                byte[] r6 = r9.f31341d
                if (r0 == 0) goto L38
                int r0 = r9.D()
                r7 = 10
                if (r0 < r7) goto L38
            L13:
                long r7 = r10 & r4
                int r0 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
                if (r0 != 0) goto L26
                int r0 = r9.f31343f
                int r1 = r0 + 1
                r9.f31343f = r1
                long r0 = (long) r0
                int r9 = (int) r10
                byte r9 = (byte) r9
                androidx.glance.appwidget.protobuf.p0.k(r6, r0, r9)
                return
            L26:
                int r0 = r9.f31343f
                int r7 = r0 + 1
                r9.f31343f = r7
                long r7 = (long) r0
                int r0 = (int) r10
                r0 = r0 | 128(0x80, float:1.8E-43)
                r0 = r0 & 255(0xff, float:3.57E-43)
                byte r0 = (byte) r0
                androidx.glance.appwidget.protobuf.p0.k(r6, r7, r0)
                long r10 = r10 >>> r1
                goto L13
            L38:
                long r7 = r10 & r4
                int r0 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
                if (r0 != 0) goto L4b
                int r0 = r9.f31343f     // Catch: java.lang.IndexOutOfBoundsException -> L49
                int r1 = r0 + 1
                r9.f31343f = r1     // Catch: java.lang.IndexOutOfBoundsException -> L49
                int r10 = (int) r10     // Catch: java.lang.IndexOutOfBoundsException -> L49
                byte r10 = (byte) r10     // Catch: java.lang.IndexOutOfBoundsException -> L49
                r6[r0] = r10     // Catch: java.lang.IndexOutOfBoundsException -> L49
                return
            L49:
                r10 = move-exception
                goto L5b
            L4b:
                int r0 = r9.f31343f     // Catch: java.lang.IndexOutOfBoundsException -> L49
                int r7 = r0 + 1
                r9.f31343f = r7     // Catch: java.lang.IndexOutOfBoundsException -> L49
                int r7 = (int) r10     // Catch: java.lang.IndexOutOfBoundsException -> L49
                r7 = r7 | 128(0x80, float:1.8E-43)
                r7 = r7 & 255(0xff, float:3.57E-43)
                byte r7 = (byte) r7     // Catch: java.lang.IndexOutOfBoundsException -> L49
                r6[r0] = r7     // Catch: java.lang.IndexOutOfBoundsException -> L49
                long r10 = r10 >>> r1
                goto L38
            L5b:
                androidx.glance.appwidget.protobuf.l$c r11 = new androidx.glance.appwidget.protobuf.l$c
                int r0 = r9.f31343f
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                int r9 = r9.f31342e
                java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
                r1 = 1
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                java.lang.Object[] r9 = new java.lang.Object[]{r0, r9, r1}
                java.lang.String r0 = "Pos: %d, limit: %d, len: %d"
                java.lang.String r9 = java.lang.String.format(r0, r9)
                r11.<init>(r9, r10)
                throw r11
        }

        public final int D() {
                r1 = this;
                int r0 = r1.f31342e
                int r1 = r1.f31343f
                int r0 = r0 - r1
                return r0
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2884g
        public final void a(byte[] r3, int r4, int r5) throws java.io.IOException {
                r2 = this;
                byte[] r0 = r2.f31341d     // Catch: java.lang.IndexOutOfBoundsException -> Ld
                int r1 = r2.f31343f     // Catch: java.lang.IndexOutOfBoundsException -> Ld
                java.lang.System.arraycopy(r3, r4, r0, r1, r5)     // Catch: java.lang.IndexOutOfBoundsException -> Ld
                int r3 = r2.f31343f     // Catch: java.lang.IndexOutOfBoundsException -> Ld
                int r3 = r3 + r5
                r2.f31343f = r3     // Catch: java.lang.IndexOutOfBoundsException -> Ld
                return
            Ld:
                r3 = move-exception
                androidx.glance.appwidget.protobuf.l$c r4 = new androidx.glance.appwidget.protobuf.l$c
                int r0 = r2.f31343f
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                int r2 = r2.f31342e
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                java.lang.Object[] r2 = new java.lang.Object[]{r0, r2, r5}
                java.lang.String r5 = "Pos: %d, limit: %d, len: %d"
                java.lang.String r2 = java.lang.String.format(r5, r2)
                r4.<init>(r2, r3)
                throw r4
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void l(byte r4) throws java.io.IOException {
                r3 = this;
                byte[] r0 = r3.f31341d     // Catch: java.lang.IndexOutOfBoundsException -> Lb
                int r1 = r3.f31343f     // Catch: java.lang.IndexOutOfBoundsException -> Lb
                int r2 = r1 + 1
                r3.f31343f = r2     // Catch: java.lang.IndexOutOfBoundsException -> Lb
                r0[r1] = r4     // Catch: java.lang.IndexOutOfBoundsException -> Lb
                return
            Lb:
                r4 = move-exception
                androidx.glance.appwidget.protobuf.l$c r0 = new androidx.glance.appwidget.protobuf.l$c
                int r1 = r3.f31343f
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                int r3 = r3.f31342e
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                r2 = 1
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                java.lang.Object[] r3 = new java.lang.Object[]{r1, r3, r2}
                java.lang.String r1 = "Pos: %d, limit: %d, len: %d"
                java.lang.String r3 = java.lang.String.format(r1, r3)
                r0.<init>(r3, r4)
                throw r0
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void m(int r2, boolean r3) throws java.io.IOException {
                r1 = this;
                r0 = 0
                r1.y(r2, r0)
                byte r2 = (byte) r3
                r1.l(r2)
                return
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void n(int r2, androidx.glance.appwidget.protobuf.AbstractC2886i r3) throws java.io.IOException {
                r1 = this;
                r0 = 2
                r1.y(r2, r0)
                int r2 = r3.size()
                r1.A(r2)
                r3.s(r1)
                return
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void o(int r2, int r3) throws java.io.IOException {
                r1 = this;
                r0 = 5
                r1.y(r2, r0)
                r1.p(r3)
                return
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void p(int r6) throws java.io.IOException {
                r5 = this;
                byte[] r0 = r5.f31341d     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                int r1 = r5.f31343f     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                int r2 = r1 + 1
                r5.f31343f = r2     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                r3 = r6 & 255(0xff, float:3.57E-43)
                byte r3 = (byte) r3     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                r0[r1] = r3     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                int r3 = r1 + 2
                r5.f31343f = r3     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                int r4 = r6 >> 8
                r4 = r4 & 255(0xff, float:3.57E-43)
                byte r4 = (byte) r4     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                r0[r2] = r4     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                int r2 = r1 + 3
                r5.f31343f = r2     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                int r4 = r6 >> 16
                r4 = r4 & 255(0xff, float:3.57E-43)
                byte r4 = (byte) r4     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                r0[r3] = r4     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                int r1 = r1 + 4
                r5.f31343f = r1     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                int r6 = r6 >> 24
                r6 = r6 & 255(0xff, float:3.57E-43)
                byte r6 = (byte) r6     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                r0[r2] = r6     // Catch: java.lang.IndexOutOfBoundsException -> L2f
                return
            L2f:
                r6 = move-exception
                androidx.glance.appwidget.protobuf.l$c r0 = new androidx.glance.appwidget.protobuf.l$c
                int r1 = r5.f31343f
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                int r5 = r5.f31342e
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                r2 = 1
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                java.lang.Object[] r5 = new java.lang.Object[]{r1, r5, r2}
                java.lang.String r1 = "Pos: %d, limit: %d, len: %d"
                java.lang.String r5 = java.lang.String.format(r1, r5)
                r0.<init>(r5, r6)
                throw r0
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void q(int r2, long r3) throws java.io.IOException {
                r1 = this;
                r0 = 1
                r1.y(r2, r0)
                r1.r(r3)
                return
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void r(long r8) throws java.io.IOException {
                r7 = this;
                byte[] r0 = r7.f31341d     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                int r1 = r7.f31343f     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                int r2 = r1 + 1
                r7.f31343f = r2     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                int r3 = (int) r8     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r3 = r3 & 255(0xff, float:3.57E-43)
                byte r3 = (byte) r3     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r0[r1] = r3     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                int r3 = r1 + 2
                r7.f31343f = r3     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r4 = 8
                long r5 = r8 >> r4
                int r5 = (int) r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r5 = r5 & 255(0xff, float:3.57E-43)
                byte r5 = (byte) r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r0[r2] = r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                int r2 = r1 + 3
                r7.f31343f = r2     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r5 = 16
                long r5 = r8 >> r5
                int r5 = (int) r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r5 = r5 & 255(0xff, float:3.57E-43)
                byte r5 = (byte) r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r0[r3] = r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                int r3 = r1 + 4
                r7.f31343f = r3     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r5 = 24
                long r5 = r8 >> r5
                int r5 = (int) r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r5 = r5 & 255(0xff, float:3.57E-43)
                byte r5 = (byte) r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r0[r2] = r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                int r2 = r1 + 5
                r7.f31343f = r2     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r5 = 32
                long r5 = r8 >> r5
                int r5 = (int) r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r5 = r5 & 255(0xff, float:3.57E-43)
                byte r5 = (byte) r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r0[r3] = r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                int r3 = r1 + 6
                r7.f31343f = r3     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r5 = 40
                long r5 = r8 >> r5
                int r5 = (int) r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r5 = r5 & 255(0xff, float:3.57E-43)
                byte r5 = (byte) r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r0[r2] = r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                int r2 = r1 + 7
                r7.f31343f = r2     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r5 = 48
                long r5 = r8 >> r5
                int r5 = (int) r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r5 = r5 & 255(0xff, float:3.57E-43)
                byte r5 = (byte) r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r0[r3] = r5     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                int r1 = r1 + r4
                r7.f31343f = r1     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r1 = 56
                long r8 = r8 >> r1
                int r8 = (int) r8     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r8 = r8 & 255(0xff, float:3.57E-43)
                byte r8 = (byte) r8     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                r0[r2] = r8     // Catch: java.lang.IndexOutOfBoundsException -> L6f
                return
            L6f:
                r8 = move-exception
                androidx.glance.appwidget.protobuf.l$c r9 = new androidx.glance.appwidget.protobuf.l$c
                int r0 = r7.f31343f
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                int r7 = r7.f31342e
                java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
                r1 = 1
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                java.lang.Object[] r7 = new java.lang.Object[]{r0, r7, r1}
                java.lang.String r0 = "Pos: %d, limit: %d, len: %d"
                java.lang.String r7 = java.lang.String.format(r0, r7)
                r9.<init>(r7, r8)
                throw r9
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void s(int r2, int r3) throws java.io.IOException {
                r1 = this;
                r0 = 0
                r1.y(r2, r0)
                r1.t(r3)
                return
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void t(int r3) throws java.io.IOException {
                r2 = this;
                if (r3 < 0) goto L6
                r2.A(r3)
                return
            L6:
                long r0 = (long) r3
                r2.C(r0)
                return
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void u(int r2, androidx.glance.appwidget.protobuf.S r3, androidx.glance.appwidget.protobuf.g0 r4) throws java.io.IOException {
                r1 = this;
                r0 = 2
                r1.y(r2, r0)
                r2 = r3
                androidx.glance.appwidget.protobuf.a r2 = (androidx.glance.appwidget.protobuf.AbstractC2878a) r2
                int r2 = r2.e(r4)
                r1.A(r2)
                androidx.glance.appwidget.protobuf.m r1 = r1.f31337a
                r4.f(r3, r1)
                return
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void v(int r4, androidx.glance.appwidget.protobuf.S r5) throws java.io.IOException {
                r3 = this;
                r0 = 1
                r1 = 3
                r3.y(r0, r1)
                r2 = 2
                r3.z(r2, r4)
                r3.y(r1, r2)
                int r4 = r5.getSerializedSize()
                r3.A(r4)
                r5.b(r3)
                r4 = 4
                r3.y(r0, r4)
                return
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void w(int r4, androidx.glance.appwidget.protobuf.AbstractC2886i r5) throws java.io.IOException {
                r3 = this;
                r0 = 1
                r1 = 3
                r3.y(r0, r1)
                r2 = 2
                r3.z(r2, r4)
                r3.n(r1, r5)
                r4 = 4
                r3.y(r0, r4)
                return
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void x(int r6, java.lang.String r7) throws java.io.IOException {
                r5 = this;
                r0 = 2
                r5.y(r6, r0)
                int r6 = r5.f31343f
                int r0 = r7.length()     // Catch: androidx.glance.appwidget.protobuf.q0.d -> L35 java.lang.IndexOutOfBoundsException -> L4d
                int r0 = r0 * 3
                int r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.i(r0)     // Catch: androidx.glance.appwidget.protobuf.q0.d -> L35 java.lang.IndexOutOfBoundsException -> L4d
                int r1 = r7.length()     // Catch: androidx.glance.appwidget.protobuf.q0.d -> L35 java.lang.IndexOutOfBoundsException -> L4d
                int r1 = androidx.glance.appwidget.protobuf.AbstractC2889l.i(r1)     // Catch: androidx.glance.appwidget.protobuf.q0.d -> L35 java.lang.IndexOutOfBoundsException -> L4d
                byte[] r2 = r5.f31341d
                if (r1 != r0) goto L37
                int r0 = r6 + r1
                r5.f31343f = r0     // Catch: androidx.glance.appwidget.protobuf.q0.d -> L35 java.lang.IndexOutOfBoundsException -> L4d
                int r3 = r5.D()     // Catch: androidx.glance.appwidget.protobuf.q0.d -> L35 java.lang.IndexOutOfBoundsException -> L4d
                androidx.glance.appwidget.protobuf.q0$b r4 = androidx.glance.appwidget.protobuf.q0.f31368a     // Catch: androidx.glance.appwidget.protobuf.q0.d -> L35 java.lang.IndexOutOfBoundsException -> L4d
                int r0 = r4.b(r7, r2, r0, r3)     // Catch: androidx.glance.appwidget.protobuf.q0.d -> L35 java.lang.IndexOutOfBoundsException -> L4d
                r5.f31343f = r6     // Catch: androidx.glance.appwidget.protobuf.q0.d -> L35 java.lang.IndexOutOfBoundsException -> L4d
                int r2 = r0 - r6
                int r2 = r2 - r1
                r5.A(r2)     // Catch: androidx.glance.appwidget.protobuf.q0.d -> L35 java.lang.IndexOutOfBoundsException -> L4d
                r5.f31343f = r0     // Catch: androidx.glance.appwidget.protobuf.q0.d -> L35 java.lang.IndexOutOfBoundsException -> L4d
                return
            L35:
                r0 = move-exception
                goto L54
            L37:
                int r0 = androidx.glance.appwidget.protobuf.q0.b(r7)     // Catch: androidx.glance.appwidget.protobuf.q0.d -> L35 java.lang.IndexOutOfBoundsException -> L4d
                r5.A(r0)     // Catch: androidx.glance.appwidget.protobuf.q0.d -> L35 java.lang.IndexOutOfBoundsException -> L4d
                int r0 = r5.f31343f     // Catch: androidx.glance.appwidget.protobuf.q0.d -> L35 java.lang.IndexOutOfBoundsException -> L4d
                int r1 = r5.D()     // Catch: androidx.glance.appwidget.protobuf.q0.d -> L35 java.lang.IndexOutOfBoundsException -> L4d
                androidx.glance.appwidget.protobuf.q0$b r3 = androidx.glance.appwidget.protobuf.q0.f31368a     // Catch: androidx.glance.appwidget.protobuf.q0.d -> L35 java.lang.IndexOutOfBoundsException -> L4d
                int r0 = r3.b(r7, r2, r0, r1)     // Catch: androidx.glance.appwidget.protobuf.q0.d -> L35 java.lang.IndexOutOfBoundsException -> L4d
                r5.f31343f = r0     // Catch: androidx.glance.appwidget.protobuf.q0.d -> L35 java.lang.IndexOutOfBoundsException -> L4d
                return
            L4d:
                r5 = move-exception
                androidx.glance.appwidget.protobuf.l$c r6 = new androidx.glance.appwidget.protobuf.l$c
                r6.<init>(r5)
                throw r6
            L54:
                r5.f31343f = r6
                r5.k(r7, r0)
                return
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void y(int r1, int r2) throws java.io.IOException {
                r0 = this;
                int r1 = r1 << 3
                r1 = r1 | r2
                r0.A(r1)
                return
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void z(int r2, int r3) throws java.io.IOException {
                r1 = this;
                r0 = 0
                r1.y(r2, r0)
                r1.A(r3)
                return
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.l$c */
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

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.l$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends androidx.glance.appwidget.protobuf.AbstractC2889l.a {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final K2.o0 f31344g;

        public d(K2.o0 r1, int r2) {
                r0 = this;
                r0.<init>(r2)
                r0.f31344g = r1
                return
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void A(int r2) throws java.io.IOException {
                r1 = this;
                r0 = 5
                r1.J(r0)
                r1.G(r2)
                return
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void B(int r2, long r3) throws java.io.IOException {
                r1 = this;
                r0 = 20
                r1.J(r0)
                r0 = 0
                r1.F(r2, r0)
                r1.H(r3)
                return
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void C(long r2) throws java.io.IOException {
                r1 = this;
                r0 = 10
                r1.J(r0)
                r1.H(r2)
                return
        }

        public final void I() throws java.io.IOException {
                r4 = this;
                int r0 = r4.f31340f
                K2.o0 r1 = r4.f31344g
                byte[] r2 = r4.f31338d
                r3 = 0
                r1.write(r2, r3, r0)
                r4.f31340f = r3
                return
        }

        public final void J(int r3) throws java.io.IOException {
                r2 = this;
                int r0 = r2.f31339e
                int r1 = r2.f31340f
                int r0 = r0 - r1
                if (r0 >= r3) goto La
                r2.I()
            La:
                return
        }

        public final void K(byte[] r5, int r6, int r7) throws java.io.IOException {
                r4 = this;
                int r0 = r4.f31340f
                int r1 = r4.f31339e
                int r2 = r1 - r0
                byte[] r3 = r4.f31338d
                if (r2 < r7) goto L13
                java.lang.System.arraycopy(r5, r6, r3, r0, r7)
                int r5 = r4.f31340f
                int r5 = r5 + r7
                r4.f31340f = r5
                return
            L13:
                java.lang.System.arraycopy(r5, r6, r3, r0, r2)
                int r6 = r6 + r2
                int r7 = r7 - r2
                r4.f31340f = r1
                r4.I()
                if (r7 > r1) goto L26
                r0 = 0
                java.lang.System.arraycopy(r5, r6, r3, r0, r7)
                r4.f31340f = r7
                goto L2b
            L26:
                K2.o0 r4 = r4.f31344g
                r4.write(r5, r6, r7)
            L2b:
                return
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2884g
        public final void a(byte[] r1, int r2, int r3) throws java.io.IOException {
                r0 = this;
                r0.K(r1, r2, r3)
                return
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void l(byte r3) throws java.io.IOException {
                r2 = this;
                int r0 = r2.f31340f
                int r1 = r2.f31339e
                if (r0 != r1) goto L9
                r2.I()
            L9:
                int r0 = r2.f31340f
                int r1 = r0 + 1
                r2.f31340f = r1
                byte[] r2 = r2.f31338d
                r2[r0] = r3
                return
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void m(int r2, boolean r3) throws java.io.IOException {
                r1 = this;
                r0 = 11
                r1.J(r0)
                r0 = 0
                r1.F(r2, r0)
                byte r2 = (byte) r3
                int r3 = r1.f31340f
                int r0 = r3 + 1
                r1.f31340f = r0
                byte[] r1 = r1.f31338d
                r1[r3] = r2
                return
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void n(int r2, androidx.glance.appwidget.protobuf.AbstractC2886i r3) throws java.io.IOException {
                r1 = this;
                r0 = 2
                r1.y(r2, r0)
                int r2 = r3.size()
                r1.A(r2)
                r3.s(r1)
                return
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void o(int r2, int r3) throws java.io.IOException {
                r1 = this;
                r0 = 14
                r1.J(r0)
                r0 = 5
                r1.F(r2, r0)
                r1.D(r3)
                return
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void p(int r2) throws java.io.IOException {
                r1 = this;
                r0 = 4
                r1.J(r0)
                r1.D(r2)
                return
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void q(int r2, long r3) throws java.io.IOException {
                r1 = this;
                r0 = 18
                r1.J(r0)
                r0 = 1
                r1.F(r2, r0)
                r1.E(r3)
                return
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void r(long r2) throws java.io.IOException {
                r1 = this;
                r0 = 8
                r1.J(r0)
                r1.E(r2)
                return
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void s(int r2, int r3) throws java.io.IOException {
                r1 = this;
                r0 = 20
                r1.J(r0)
                r0 = 0
                r1.F(r2, r0)
                if (r3 < 0) goto Lf
                r1.G(r3)
                return
            Lf:
                long r2 = (long) r3
                r1.H(r2)
                return
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void t(int r3) throws java.io.IOException {
                r2 = this;
                if (r3 < 0) goto L6
                r2.A(r3)
                return
            L6:
                long r0 = (long) r3
                r2.C(r0)
                return
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void u(int r2, androidx.glance.appwidget.protobuf.S r3, androidx.glance.appwidget.protobuf.g0 r4) throws java.io.IOException {
                r1 = this;
                r0 = 2
                r1.y(r2, r0)
                r2 = r3
                androidx.glance.appwidget.protobuf.a r2 = (androidx.glance.appwidget.protobuf.AbstractC2878a) r2
                int r2 = r2.e(r4)
                r1.A(r2)
                androidx.glance.appwidget.protobuf.m r1 = r1.f31337a
                r4.f(r3, r1)
                return
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void v(int r4, androidx.glance.appwidget.protobuf.S r5) throws java.io.IOException {
                r3 = this;
                r0 = 1
                r1 = 3
                r3.y(r0, r1)
                r2 = 2
                r3.z(r2, r4)
                r3.y(r1, r2)
                int r4 = r5.getSerializedSize()
                r3.A(r4)
                r5.b(r3)
                r4 = 4
                r3.y(r0, r4)
                return
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void w(int r4, androidx.glance.appwidget.protobuf.AbstractC2886i r5) throws java.io.IOException {
                r3 = this;
                r0 = 1
                r1 = 3
                r3.y(r0, r1)
                r2 = 2
                r3.z(r2, r4)
                r3.n(r1, r5)
                r4 = 4
                r3.y(r0, r4)
                return
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void x(int r6, java.lang.String r7) throws java.io.IOException {
                r5 = this;
                r0 = 2
                r5.y(r6, r0)
                int r6 = r7.length()     // Catch: androidx.glance.appwidget.protobuf.q0.d -> L24
                int r6 = r6 * 3
                int r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.i(r6)     // Catch: androidx.glance.appwidget.protobuf.q0.d -> L24
                int r1 = r0 + r6
                int r2 = r5.f31339e
                if (r1 <= r2) goto L26
                byte[] r0 = new byte[r6]     // Catch: androidx.glance.appwidget.protobuf.q0.d -> L24
                androidx.glance.appwidget.protobuf.q0$b r1 = androidx.glance.appwidget.protobuf.q0.f31368a     // Catch: androidx.glance.appwidget.protobuf.q0.d -> L24
                r2 = 0
                int r6 = r1.b(r7, r0, r2, r6)     // Catch: androidx.glance.appwidget.protobuf.q0.d -> L24
                r5.A(r6)     // Catch: androidx.glance.appwidget.protobuf.q0.d -> L24
                r5.K(r0, r2, r6)     // Catch: androidx.glance.appwidget.protobuf.q0.d -> L24
                return
            L24:
                r6 = move-exception
                goto L72
            L26:
                int r6 = r5.f31340f     // Catch: androidx.glance.appwidget.protobuf.q0.d -> L24
                int r6 = r2 - r6
                if (r1 <= r6) goto L2f
                r5.I()     // Catch: androidx.glance.appwidget.protobuf.q0.d -> L24
            L2f:
                int r6 = r7.length()     // Catch: androidx.glance.appwidget.protobuf.q0.d -> L24
                int r6 = androidx.glance.appwidget.protobuf.AbstractC2889l.i(r6)     // Catch: androidx.glance.appwidget.protobuf.q0.d -> L24
                int r1 = r5.f31340f     // Catch: androidx.glance.appwidget.protobuf.q0.d -> L24
                byte[] r3 = r5.f31338d
                if (r6 != r0) goto L57
                int r0 = r1 + r6
                r5.f31340f = r0     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L53 androidx.glance.appwidget.protobuf.q0.d -> L55
                int r2 = r2 - r0
                androidx.glance.appwidget.protobuf.q0$b r4 = androidx.glance.appwidget.protobuf.q0.f31368a     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L53 androidx.glance.appwidget.protobuf.q0.d -> L55
                int r0 = r4.b(r7, r3, r0, r2)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L53 androidx.glance.appwidget.protobuf.q0.d -> L55
                r5.f31340f = r1     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L53 androidx.glance.appwidget.protobuf.q0.d -> L55
                int r2 = r0 - r1
                int r2 = r2 - r6
                r5.G(r2)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L53 androidx.glance.appwidget.protobuf.q0.d -> L55
                r5.f31340f = r0     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L53 androidx.glance.appwidget.protobuf.q0.d -> L55
                return
            L53:
                r6 = move-exception
                goto L69
            L55:
                r6 = move-exception
                goto L6f
            L57:
                int r6 = androidx.glance.appwidget.protobuf.q0.b(r7)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L53 androidx.glance.appwidget.protobuf.q0.d -> L55
                r5.G(r6)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L53 androidx.glance.appwidget.protobuf.q0.d -> L55
                int r0 = r5.f31340f     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L53 androidx.glance.appwidget.protobuf.q0.d -> L55
                androidx.glance.appwidget.protobuf.q0$b r2 = androidx.glance.appwidget.protobuf.q0.f31368a     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L53 androidx.glance.appwidget.protobuf.q0.d -> L55
                int r6 = r2.b(r7, r3, r0, r6)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L53 androidx.glance.appwidget.protobuf.q0.d -> L55
                r5.f31340f = r6     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L53 androidx.glance.appwidget.protobuf.q0.d -> L55
                return
            L69:
                androidx.glance.appwidget.protobuf.l$c r0 = new androidx.glance.appwidget.protobuf.l$c     // Catch: androidx.glance.appwidget.protobuf.q0.d -> L24
                r0.<init>(r6)     // Catch: androidx.glance.appwidget.protobuf.q0.d -> L24
                throw r0     // Catch: androidx.glance.appwidget.protobuf.q0.d -> L24
            L6f:
                r5.f31340f = r1     // Catch: androidx.glance.appwidget.protobuf.q0.d -> L24
                throw r6     // Catch: androidx.glance.appwidget.protobuf.q0.d -> L24
            L72:
                r5.k(r7, r6)
                return
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void y(int r1, int r2) throws java.io.IOException {
                r0 = this;
                int r1 = r1 << 3
                r1 = r1 | r2
                r0.A(r1)
                return
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2889l
        public final void z(int r2, int r3) throws java.io.IOException {
                r1 = this;
                r0 = 20
                r1.J(r0)
                r0 = 0
                r1.F(r2, r0)
                r1.G(r3)
                return
        }
    }

    static {
            java.lang.Class<androidx.glance.appwidget.protobuf.l> r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.class
            java.lang.String r0 = r0.getName()
            java.util.logging.Logger r0 = java.util.logging.Logger.getLogger(r0)
            androidx.glance.appwidget.protobuf.AbstractC2889l.f31335b = r0
            boolean r0 = androidx.glance.appwidget.protobuf.p0.f31364e
            androidx.glance.appwidget.protobuf.AbstractC2889l.f31336c = r0
            return
    }

    public AbstractC2889l() {
            r0 = this;
            r0.<init>()
            return
    }

    public static int b(int r0, androidx.glance.appwidget.protobuf.AbstractC2886i r1) {
            int r0 = h(r0)
            int r1 = c(r1)
            int r1 = r1 + r0
            return r1
    }

    public static int c(androidx.glance.appwidget.protobuf.AbstractC2886i r1) {
            int r1 = r1.size()
            int r0 = i(r1)
            int r0 = r0 + r1
            return r0
    }

    public static int d(androidx.glance.appwidget.protobuf.D r1) {
            androidx.glance.appwidget.protobuf.i r0 = r1.f31226b
            if (r0 == 0) goto Lb
            androidx.glance.appwidget.protobuf.i r1 = r1.f31226b
            int r1 = r1.size()
            goto L17
        Lb:
            androidx.glance.appwidget.protobuf.S r0 = r1.f31225a
            if (r0 == 0) goto L16
            androidx.glance.appwidget.protobuf.S r1 = r1.f31225a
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
            int r1 = androidx.glance.appwidget.protobuf.q0.b(r1)     // Catch: androidx.glance.appwidget.protobuf.q0.d -> L5
            goto Lc
        L5:
            java.nio.charset.Charset r0 = androidx.glance.appwidget.protobuf.C2902z.f31389a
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

    public abstract void A(int r1) throws java.io.IOException;

    public abstract void B(int r1, long r2) throws java.io.IOException;

    public abstract void C(long r1) throws java.io.IOException;

    public final void k(java.lang.String r4, androidx.glance.appwidget.protobuf.q0.d r5) throws java.io.IOException {
            r3 = this;
            java.util.logging.Level r0 = java.util.logging.Level.WARNING
            java.lang.String r1 = "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!"
            java.util.logging.Logger r2 = androidx.glance.appwidget.protobuf.AbstractC2889l.f31335b
            r2.log(r0, r1, r5)
            java.nio.charset.Charset r5 = androidx.glance.appwidget.protobuf.C2902z.f31389a
            byte[] r4 = r4.getBytes(r5)
            int r5 = r4.length     // Catch: java.lang.IndexOutOfBoundsException -> L19
            r3.A(r5)     // Catch: java.lang.IndexOutOfBoundsException -> L19
            int r5 = r4.length     // Catch: java.lang.IndexOutOfBoundsException -> L19
            r0 = 0
            r3.a(r4, r0, r5)     // Catch: java.lang.IndexOutOfBoundsException -> L19
            return
        L19:
            r3 = move-exception
            androidx.glance.appwidget.protobuf.l$c r4 = new androidx.glance.appwidget.protobuf.l$c
            r4.<init>(r3)
            throw r4
    }

    public abstract void l(byte r1) throws java.io.IOException;

    public abstract void m(int r1, boolean r2) throws java.io.IOException;

    public abstract void n(int r1, androidx.glance.appwidget.protobuf.AbstractC2886i r2) throws java.io.IOException;

    public abstract void o(int r1, int r2) throws java.io.IOException;

    public abstract void p(int r1) throws java.io.IOException;

    public abstract void q(int r1, long r2) throws java.io.IOException;

    public abstract void r(long r1) throws java.io.IOException;

    public abstract void s(int r1, int r2) throws java.io.IOException;

    public abstract void t(int r1) throws java.io.IOException;

    public abstract void u(int r1, androidx.glance.appwidget.protobuf.S r2, androidx.glance.appwidget.protobuf.g0 r3) throws java.io.IOException;

    public abstract void v(int r1, androidx.glance.appwidget.protobuf.S r2) throws java.io.IOException;

    public abstract void w(int r1, androidx.glance.appwidget.protobuf.AbstractC2886i r2) throws java.io.IOException;

    public abstract void x(int r1, java.lang.String r2) throws java.io.IOException;

    public abstract void y(int r1, int r2) throws java.io.IOException;

    public abstract void z(int r1, int r2) throws java.io.IOException;
}
