package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4591e3 extends p082de.AbstractC4927f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.util.logging.Logger f53722c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f53723d = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.gms.internal.measurement.C4605g3 f53724b;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e3$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends com.google.android.gms.internal.measurement.AbstractC4591e3 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final byte[] f53725e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f53726f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f53727g;

        public a(byte[] r3, int r4) {
                r2 = this;
                r2.<init>()
                int r0 = r3.length
                int r0 = r0 - r4
                r0 = r0 | r4
                if (r0 < 0) goto L10
                r2.f53725e = r3
                r3 = 0
                r2.f53727g = r3
                r2.f53726f = r4
                return
            L10:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.util.Locale r0 = java.util.Locale.US
                int r3 = r3.length
                java.lang.String r0 = "Array range is invalid. Buffer.length="
                java.lang.String r1 = ", offset=0, length="
                java.lang.String r3 = J3.r.d(r3, r4, r0, r1)
                r2.<init>(r3)
                throw r2
        }

        public final void A1(int r3) throws java.io.IOException {
                r2 = this;
                if (r3 < 0) goto L6
                r2.E1(r3)
                return
            L6:
                long r0 = (long) r3
                r2.D1(r0)
                return
        }

        public final void B1(int r2, int r3) throws java.io.IOException {
                r1 = this;
                r0 = 0
                r1.F1(r2, r0)
                r1.A1(r3)
                return
        }

        public final void C1(int r2, long r3) throws java.io.IOException {
                r1 = this;
                r0 = 0
                r1.F1(r2, r0)
                r1.D1(r3)
                return
        }

        public final void D1(long r13) throws java.io.IOException {
                r12 = this;
                int r0 = r12.f53727g
                boolean r1 = com.google.android.gms.internal.measurement.AbstractC4591e3.f53723d
                r2 = 7
                r3 = 0
                r5 = -128(0xffffffffffffff80, double:NaN)
                byte[] r7 = r12.f53725e
                if (r1 == 0) goto L3b
                int r1 = r12.o1()
                r8 = 10
                if (r1 < r8) goto L3b
            L15:
                long r8 = r13 & r5
                int r1 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
                if (r1 != 0) goto L29
                int r1 = r0 + 1
                long r2 = (long) r0
                int r13 = (int) r13
                byte r13 = (byte) r13
                long r4 = com.google.android.gms.internal.measurement.C4676q4.f53865f
                long r4 = r4 + r2
                com.google.android.gms.internal.measurement.q4$b r14 = com.google.android.gms.internal.measurement.C4676q4.f53862c
                r14.c(r7, r4, r13)
                goto L47
            L29:
                int r1 = r0 + 1
                long r8 = (long) r0
                int r0 = (int) r13
                r0 = r0 | 128(0x80, float:1.8E-43)
                byte r0 = (byte) r0
                long r10 = com.google.android.gms.internal.measurement.C4676q4.f53865f
                long r10 = r10 + r8
                com.google.android.gms.internal.measurement.q4$b r8 = com.google.android.gms.internal.measurement.C4676q4.f53862c
                r8.c(r7, r10, r0)
                long r13 = r13 >>> r2
                r0 = r1
                goto L15
            L3b:
                long r8 = r13 & r5
                int r1 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
                if (r1 != 0) goto L4c
                int r1 = r0 + 1
                int r13 = (int) r13
                byte r13 = (byte) r13
                r7[r0] = r13     // Catch: java.lang.IndexOutOfBoundsException -> L4a
            L47:
                r12.f53727g = r1
                return
            L4a:
                r13 = move-exception
                goto L57
            L4c:
                int r1 = r0 + 1
                int r8 = (int) r13
                r8 = r8 | 128(0x80, float:1.8E-43)
                byte r8 = (byte) r8
                r7[r0] = r8     // Catch: java.lang.IndexOutOfBoundsException -> L4a
                long r13 = r13 >>> r2
                r0 = r1
                goto L3b
            L57:
                com.google.android.gms.internal.measurement.e3$b r14 = new com.google.android.gms.internal.measurement.e3$b
                int r12 = r12.f53726f
                r0 = 1
                r14.<init>(r1, r12, r0, r13)
                throw r14
        }

        public final void E1(int r5) throws java.io.IOException {
                r4 = this;
                int r0 = r4.f53727g
            L2:
                r1 = r5 & (-128(0xffffffffffffff80, float:NaN))
                byte[] r2 = r4.f53725e
                if (r1 != 0) goto L12
                int r1 = r0 + 1
                byte r5 = (byte) r5
                r2[r0] = r5     // Catch: java.lang.IndexOutOfBoundsException -> L10
                r4.f53727g = r1
                return
            L10:
                r5 = move-exception
                goto L1d
            L12:
                int r1 = r0 + 1
                r3 = r5 | 128(0x80, float:1.8E-43)
                byte r3 = (byte) r3
                r2[r0] = r3     // Catch: java.lang.IndexOutOfBoundsException -> L10
                int r5 = r5 >>> 7
                r0 = r1
                goto L2
            L1d:
                com.google.android.gms.internal.measurement.e3$b r0 = new com.google.android.gms.internal.measurement.e3$b
                int r4 = r4.f53726f
                r2 = 1
                r0.<init>(r1, r4, r2, r5)
                throw r0
        }

        public final void F1(int r1, int r2) throws java.io.IOException {
                r0 = this;
                int r1 = r1 << 3
                r1 = r1 | r2
                r0.E1(r1)
                return
        }

        public final void G1(int r2, int r3) throws java.io.IOException {
                r1 = this;
                r0 = 0
                r1.F1(r2, r0)
                r1.E1(r3)
                return
        }

        public final int o1() {
                r1 = this;
                int r0 = r1.f53726f
                int r1 = r1.f53727g
                int r0 = r0 - r1
                return r0
        }

        public final void q1(byte r4) throws java.io.IOException {
                r3 = this;
                int r0 = r3.f53727g
                byte[] r1 = r3.f53725e     // Catch: java.lang.IndexOutOfBoundsException -> Le
                int r2 = r0 + 1
                r1[r0] = r4     // Catch: java.lang.IndexOutOfBoundsException -> Lb
                r3.f53727g = r2
                return
            Lb:
                r4 = move-exception
                r0 = r2
                goto Lf
            Le:
                r4 = move-exception
            Lf:
                com.google.android.gms.internal.measurement.e3$b r1 = new com.google.android.gms.internal.measurement.e3$b
                int r3 = r3.f53726f
                r2 = 1
                r1.<init>(r0, r3, r2, r4)
                throw r1
        }

        public final void r1(int r6) throws java.io.IOException {
                r5 = this;
                int r0 = r5.f53727g
                r1 = 4
                byte[] r2 = r5.f53725e     // Catch: java.lang.IndexOutOfBoundsException -> L20
                byte r3 = (byte) r6     // Catch: java.lang.IndexOutOfBoundsException -> L20
                r2[r0] = r3     // Catch: java.lang.IndexOutOfBoundsException -> L20
                int r3 = r0 + 1
                int r4 = r6 >> 8
                byte r4 = (byte) r4     // Catch: java.lang.IndexOutOfBoundsException -> L20
                r2[r3] = r4     // Catch: java.lang.IndexOutOfBoundsException -> L20
                int r3 = r0 + 2
                int r4 = r6 >> 16
                byte r4 = (byte) r4     // Catch: java.lang.IndexOutOfBoundsException -> L20
                r2[r3] = r4     // Catch: java.lang.IndexOutOfBoundsException -> L20
                int r3 = r0 + 3
                int r6 = r6 >> 24
                r2[r3] = r6     // Catch: java.lang.IndexOutOfBoundsException -> L20
                int r0 = r0 + r1
                r5.f53727g = r0
                return
            L20:
                r6 = move-exception
                com.google.android.gms.internal.measurement.e3$b r2 = new com.google.android.gms.internal.measurement.e3$b
                int r5 = r5.f53726f
                r2.<init>(r0, r5, r1, r6)
                throw r2
        }

        public final void t1(int r2, int r3) throws java.io.IOException {
                r1 = this;
                r0 = 5
                r1.F1(r2, r0)
                r1.r1(r3)
                return
        }

        public final void u1(int r2, long r3) throws java.io.IOException {
                r1 = this;
                r0 = 1
                r1.F1(r2, r0)
                r1.y1(r3)
                return
        }

        public final void v1(int r2, com.google.android.gms.internal.measurement.X2 r3) throws java.io.IOException {
                r1 = this;
                r0 = 2
                r1.F1(r2, r0)
                int r2 = r3.r()
                r1.E1(r2)
                r3.n(r1)
                return
        }

        public final void w1(int r8, java.lang.String r9) throws java.io.IOException {
                r7 = this;
                r0 = 2
                r7.F1(r8, r0)
                int r8 = r7.f53727g
                int r0 = r9.length()     // Catch: com.google.android.gms.internal.measurement.C4717w4 -> L33 java.lang.IndexOutOfBoundsException -> L4a
                int r0 = r0 * 3
                int r0 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r0)     // Catch: com.google.android.gms.internal.measurement.C4717w4 -> L33 java.lang.IndexOutOfBoundsException -> L4a
                int r1 = r9.length()     // Catch: com.google.android.gms.internal.measurement.C4717w4 -> L33 java.lang.IndexOutOfBoundsException -> L4a
                int r1 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r1)     // Catch: com.google.android.gms.internal.measurement.C4717w4 -> L33 java.lang.IndexOutOfBoundsException -> L4a
                byte[] r2 = r7.f53725e
                if (r1 != r0) goto L36
                int r0 = r8 + r1
                r7.f53727g = r0     // Catch: com.google.android.gms.internal.measurement.C4717w4 -> L33 java.lang.IndexOutOfBoundsException -> L4a
                int r3 = r7.o1()     // Catch: com.google.android.gms.internal.measurement.C4717w4 -> L33 java.lang.IndexOutOfBoundsException -> L4a
                int r0 = com.google.android.gms.internal.measurement.C4689s4.b(r9, r2, r0, r3)     // Catch: com.google.android.gms.internal.measurement.C4717w4 -> L33 java.lang.IndexOutOfBoundsException -> L4a
                r7.f53727g = r8     // Catch: com.google.android.gms.internal.measurement.C4717w4 -> L33 java.lang.IndexOutOfBoundsException -> L4a
                int r2 = r0 - r8
                int r2 = r2 - r1
                r7.E1(r2)     // Catch: com.google.android.gms.internal.measurement.C4717w4 -> L33 java.lang.IndexOutOfBoundsException -> L4a
                r7.f53727g = r0     // Catch: com.google.android.gms.internal.measurement.C4717w4 -> L33 java.lang.IndexOutOfBoundsException -> L4a
                return
            L33:
                r0 = move-exception
                r6 = r0
                goto L52
            L36:
                int r0 = com.google.android.gms.internal.measurement.C4689s4.a(r9)     // Catch: com.google.android.gms.internal.measurement.C4717w4 -> L33 java.lang.IndexOutOfBoundsException -> L4a
                r7.E1(r0)     // Catch: com.google.android.gms.internal.measurement.C4717w4 -> L33 java.lang.IndexOutOfBoundsException -> L4a
                int r0 = r7.f53727g     // Catch: com.google.android.gms.internal.measurement.C4717w4 -> L33 java.lang.IndexOutOfBoundsException -> L4a
                int r1 = r7.o1()     // Catch: com.google.android.gms.internal.measurement.C4717w4 -> L33 java.lang.IndexOutOfBoundsException -> L4a
                int r0 = com.google.android.gms.internal.measurement.C4689s4.b(r9, r2, r0, r1)     // Catch: com.google.android.gms.internal.measurement.C4717w4 -> L33 java.lang.IndexOutOfBoundsException -> L4a
                r7.f53727g = r0     // Catch: com.google.android.gms.internal.measurement.C4717w4 -> L33 java.lang.IndexOutOfBoundsException -> L4a
                return
            L4a:
                r0 = move-exception
                r7 = r0
                com.google.android.gms.internal.measurement.e3$b r8 = new com.google.android.gms.internal.measurement.e3$b
                r8.<init>(r7)
                throw r8
            L52:
                r7.f53727g = r8
                java.util.logging.Level r2 = java.util.logging.Level.WARNING
                java.util.logging.Logger r1 = com.google.android.gms.internal.measurement.AbstractC4591e3.f53722c
                java.lang.String r3 = "com.google.protobuf.CodedOutputStream"
                java.lang.String r4 = "inefficientWriteStringNoTag"
                java.lang.String r5 = "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!"
                r1.logp(r2, r3, r4, r5, r6)
                java.nio.charset.Charset r8 = com.google.android.gms.internal.measurement.C4709v3.f53901a
                byte[] r8 = r9.getBytes(r8)
                int r9 = r8.length     // Catch: java.lang.IndexOutOfBoundsException -> L71
                r7.E1(r9)     // Catch: java.lang.IndexOutOfBoundsException -> L71
                int r9 = r8.length     // Catch: java.lang.IndexOutOfBoundsException -> L71
                r0 = 0
                r7.z1(r8, r0, r9)     // Catch: java.lang.IndexOutOfBoundsException -> L71
                return
            L71:
                r0 = move-exception
                r7 = r0
                com.google.android.gms.internal.measurement.e3$b r8 = new com.google.android.gms.internal.measurement.e3$b
                r8.<init>(r7)
                throw r8
        }

        public final void x1(int r2, boolean r3) throws java.io.IOException {
                r1 = this;
                r0 = 0
                r1.F1(r2, r0)
                byte r2 = (byte) r3
                r1.q1(r2)
                return
        }

        public final void y1(long r7) throws java.io.IOException {
                r6 = this;
                int r0 = r6.f53727g
                r1 = 8
                byte[] r2 = r6.f53725e     // Catch: java.lang.IndexOutOfBoundsException -> L51
                int r3 = (int) r7     // Catch: java.lang.IndexOutOfBoundsException -> L51
                byte r3 = (byte) r3     // Catch: java.lang.IndexOutOfBoundsException -> L51
                r2[r0] = r3     // Catch: java.lang.IndexOutOfBoundsException -> L51
                int r3 = r0 + 1
                long r4 = r7 >> r1
                int r4 = (int) r4     // Catch: java.lang.IndexOutOfBoundsException -> L51
                byte r4 = (byte) r4     // Catch: java.lang.IndexOutOfBoundsException -> L51
                r2[r3] = r4     // Catch: java.lang.IndexOutOfBoundsException -> L51
                int r3 = r0 + 2
                r4 = 16
                long r4 = r7 >> r4
                int r4 = (int) r4     // Catch: java.lang.IndexOutOfBoundsException -> L51
                byte r4 = (byte) r4     // Catch: java.lang.IndexOutOfBoundsException -> L51
                r2[r3] = r4     // Catch: java.lang.IndexOutOfBoundsException -> L51
                int r3 = r0 + 3
                r4 = 24
                long r4 = r7 >> r4
                int r4 = (int) r4     // Catch: java.lang.IndexOutOfBoundsException -> L51
                byte r4 = (byte) r4     // Catch: java.lang.IndexOutOfBoundsException -> L51
                r2[r3] = r4     // Catch: java.lang.IndexOutOfBoundsException -> L51
                int r3 = r0 + 4
                r4 = 32
                long r4 = r7 >> r4
                int r4 = (int) r4     // Catch: java.lang.IndexOutOfBoundsException -> L51
                byte r4 = (byte) r4     // Catch: java.lang.IndexOutOfBoundsException -> L51
                r2[r3] = r4     // Catch: java.lang.IndexOutOfBoundsException -> L51
                int r3 = r0 + 5
                r4 = 40
                long r4 = r7 >> r4
                int r4 = (int) r4     // Catch: java.lang.IndexOutOfBoundsException -> L51
                byte r4 = (byte) r4     // Catch: java.lang.IndexOutOfBoundsException -> L51
                r2[r3] = r4     // Catch: java.lang.IndexOutOfBoundsException -> L51
                int r3 = r0 + 6
                r4 = 48
                long r4 = r7 >> r4
                int r4 = (int) r4     // Catch: java.lang.IndexOutOfBoundsException -> L51
                byte r4 = (byte) r4     // Catch: java.lang.IndexOutOfBoundsException -> L51
                r2[r3] = r4     // Catch: java.lang.IndexOutOfBoundsException -> L51
                int r3 = r0 + 7
                r4 = 56
                long r7 = r7 >> r4
                int r7 = (int) r7     // Catch: java.lang.IndexOutOfBoundsException -> L51
                byte r7 = (byte) r7     // Catch: java.lang.IndexOutOfBoundsException -> L51
                r2[r3] = r7     // Catch: java.lang.IndexOutOfBoundsException -> L51
                int r0 = r0 + r1
                r6.f53727g = r0
                return
            L51:
                r7 = move-exception
                com.google.android.gms.internal.measurement.e3$b r8 = new com.google.android.gms.internal.measurement.e3$b
                int r6 = r6.f53726f
                r8.<init>(r0, r6, r1, r7)
                throw r8
        }

        public final void z1(byte[] r3, int r4, int r5) throws java.io.IOException {
                r2 = this;
                byte[] r0 = r2.f53725e     // Catch: java.lang.IndexOutOfBoundsException -> Ld
                int r1 = r2.f53727g     // Catch: java.lang.IndexOutOfBoundsException -> Ld
                java.lang.System.arraycopy(r3, r4, r0, r1, r5)     // Catch: java.lang.IndexOutOfBoundsException -> Ld
                int r3 = r2.f53727g
                int r3 = r3 + r5
                r2.f53727g = r3
                return
            Ld:
                r3 = move-exception
                com.google.android.gms.internal.measurement.e3$b r4 = new com.google.android.gms.internal.measurement.e3$b
                int r0 = r2.f53727g
                int r2 = r2.f53726f
                r4.<init>(r0, r2, r5, r3)
                throw r4
        }
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e3$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends java.io.IOException {
        public b(int r5, int r6, int r7, java.lang.IndexOutOfBoundsException r8) {
                r4 = this;
                long r0 = (long) r5
                long r5 = (long) r6
                java.util.Locale r2 = java.util.Locale.US
                java.lang.String r2 = "Pos: "
                java.lang.String r3 = ", limit: "
                java.lang.StringBuilder r0 = H.C1151a.g(r0, r2, r3)
                r0.append(r5)
                java.lang.String r5 = ", len: "
                r0.append(r5)
                r0.append(r7)
                java.lang.String r5 = r0.toString()
                java.lang.String r6 = "CodedOutputStream was writing to a flat byte array and ran out of space.: "
                java.lang.String r5 = r6.concat(r5)
                r4.<init>(r5, r8)
                return
        }

        public b(java.lang.IndexOutOfBoundsException r2) {
                r1 = this;
                java.lang.String r0 = "CodedOutputStream was writing to a flat byte array and ran out of space."
                r1.<init>(r0, r2)
                return
        }
    }

    static {
            java.lang.Class<com.google.android.gms.internal.measurement.e3> r0 = com.google.android.gms.internal.measurement.AbstractC4591e3.class
            java.lang.String r0 = r0.getName()
            java.util.logging.Logger r0 = java.util.logging.Logger.getLogger(r0)
            com.google.android.gms.internal.measurement.AbstractC4591e3.f53722c = r0
            boolean r0 = com.google.android.gms.internal.measurement.C4676q4.f53864e
            com.google.android.gms.internal.measurement.AbstractC4591e3.f53723d = r0
            return
    }

    public AbstractC4591e3() {
            r1 = this;
            r0 = 12
            r1.<init>(r0)
            return
    }

    @java.lang.Deprecated
    public static int h1(int r0, com.google.android.gms.internal.measurement.T3 r1, com.google.android.gms.internal.measurement.InterfaceC4599f4 r2) {
            int r0 = r0 << 3
            int r0 = m1(r0)
            int r0 = r0 << 1
            com.google.android.gms.internal.measurement.Q2 r1 = (com.google.android.gms.internal.measurement.Q2) r1
            int r1 = r1.d(r2)
            int r1 = r1 + r0
            return r1
    }

    public static int i1(java.lang.String r1) {
            int r1 = com.google.android.gms.internal.measurement.C4689s4.a(r1)     // Catch: com.google.android.gms.internal.measurement.C4717w4 -> L5
            goto Lc
        L5:
            java.nio.charset.Charset r0 = com.google.android.gms.internal.measurement.C4709v3.f53901a
            byte[] r1 = r1.getBytes(r0)
            int r1 = r1.length
        Lc:
            int r0 = m1(r1)
            int r0 = r0 + r1
            return r0
    }

    public static int j1(int r0, com.google.android.gms.internal.measurement.X2 r1) {
            int r0 = r0 << 3
            int r0 = m1(r0)
            int r1 = r1.r()
            int r0 = J3.C1342i.a(r1, r1, r0)
            return r0
    }

    public static int k1(long r0) {
            int r0 = java.lang.Long.numberOfLeadingZeros(r0)
            int r0 = r0 * 9
            int r0 = 640 - r0
            int r0 = r0 >>> 6
            return r0
    }

    public static int l1(int r0) {
            int r0 = r0 << 3
            int r0 = m1(r0)
            return r0
    }

    public static int m1(int r0) {
            int r0 = java.lang.Integer.numberOfLeadingZeros(r0)
            int r0 = r0 * 9
            int r0 = 352 - r0
            int r0 = r0 >>> 6
            return r0
    }

    public static int n1(int r0, int r1) {
            int r0 = r0 << 3
            int r0 = m1(r0)
            int r1 = m1(r1)
            int r1 = r1 + r0
            return r1
    }
}
