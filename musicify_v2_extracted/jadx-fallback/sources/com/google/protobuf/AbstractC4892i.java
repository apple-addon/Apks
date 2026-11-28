package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4892i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f55863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f55864b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f55865c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.protobuf.C4894j f55866d;

    /* JADX INFO: renamed from: com.google.protobuf.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends com.google.protobuf.AbstractC4892i {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final byte[] f55867e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f55868f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f55869g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f55870h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f55871i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f55872j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f55873k;

        public a(byte[] r1, int r2, int r3, boolean r4) {
                r0 = this;
                r0.<init>()
                r4 = 2147483647(0x7fffffff, float:NaN)
                r0.f55873k = r4
                r0.f55867e = r1
                int r3 = r3 + r2
                r0.f55868f = r3
                r0.f55870h = r2
                r0.f55871i = r2
                return
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final long A() throws java.io.IOException {
                r2 = this;
                long r0 = r2.K()
                return r0
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int B() throws java.io.IOException {
                r0 = this;
                int r0 = r0.x()
                int r0 = com.google.protobuf.AbstractC4892i.c(r0)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final long C() throws java.io.IOException {
                r2 = this;
                long r0 = r2.L()
                long r0 = com.google.protobuf.AbstractC4892i.d(r0)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final java.lang.String D() throws java.io.IOException {
                r5 = this;
                int r0 = r5.x()
                if (r0 <= 0) goto L1c
                int r1 = r5.f55868f
                int r2 = r5.f55870h
                int r1 = r1 - r2
                if (r0 > r1) goto L1c
                java.lang.String r1 = new java.lang.String
                byte[] r3 = r5.f55867e
                java.nio.charset.Charset r4 = com.google.protobuf.K.f55772a
                r1.<init>(r3, r2, r0, r4)
                int r2 = r5.f55870h
                int r2 = r2 + r0
                r5.f55870h = r2
                return r1
            L1c:
                if (r0 != 0) goto L21
                java.lang.String r5 = ""
                return r5
            L21:
                if (r0 >= 0) goto L28
                com.google.protobuf.L r5 = com.google.protobuf.L.f()
                throw r5
            L28:
                com.google.protobuf.L r5 = com.google.protobuf.L.h()
                throw r5
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final java.lang.String E() throws java.io.IOException {
                r4 = this;
                int r0 = r4.x()
                if (r0 <= 0) goto L1b
                int r1 = r4.f55868f
                int r2 = r4.f55870h
                int r1 = r1 - r2
                if (r0 > r1) goto L1b
                com.google.protobuf.S0$b r1 = com.google.protobuf.S0.f55818a
                byte[] r3 = r4.f55867e
                java.lang.String r1 = r1.a(r3, r2, r0)
                int r2 = r4.f55870h
                int r2 = r2 + r0
                r4.f55870h = r2
                return r1
            L1b:
                if (r0 != 0) goto L20
                java.lang.String r4 = ""
                return r4
            L20:
                if (r0 > 0) goto L27
                com.google.protobuf.L r4 = com.google.protobuf.L.f()
                throw r4
            L27:
                com.google.protobuf.L r4 = com.google.protobuf.L.h()
                throw r4
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int F() throws java.io.IOException {
                r1 = this;
                boolean r0 = r1.g()
                if (r0 == 0) goto La
                r0 = 0
                r1.f55872j = r0
                return r0
            La:
                int r0 = r1.x()
                r1.f55872j = r0
                int r1 = r0 >>> 3
                if (r1 == 0) goto L15
                return r0
            L15:
                com.google.protobuf.L r1 = com.google.protobuf.L.b()
                throw r1
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int G() throws java.io.IOException {
                r0 = this;
                int r0 = r0.x()
                return r0
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final long H() throws java.io.IOException {
                r2 = this;
                long r0 = r2.L()
                return r0
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final boolean I(int r6) throws java.io.IOException {
                r5 = this;
                r0 = r6 & 7
                r1 = 1
                r2 = 0
                if (r0 == 0) goto L3f
                if (r0 == r1) goto L39
                r3 = 2
                if (r0 == r3) goto L31
                r3 = 4
                r4 = 3
                if (r0 == r4) goto L1e
                if (r0 == r3) goto L1d
                r6 = 5
                if (r0 != r6) goto L18
                r5.O(r3)
                return r1
            L18:
                com.google.protobuf.L$a r5 = com.google.protobuf.L.d()
                throw r5
            L1d:
                return r2
            L1e:
                int r0 = r5.F()
                if (r0 == 0) goto L2a
                boolean r0 = r5.I(r0)
                if (r0 != 0) goto L1e
            L2a:
                int r6 = r6 >>> r4
                int r6 = r6 << r4
                r6 = r6 | r3
                r5.a(r6)
                return r1
            L31:
                int r6 = r5.x()
                r5.O(r6)
                return r1
            L39:
                r6 = 8
                r5.O(r6)
                return r1
            L3f:
                int r6 = r5.f55868f
                int r0 = r5.f55870h
                int r6 = r6 - r0
                byte[] r0 = r5.f55867e
                r3 = 10
                if (r6 < r3) goto L5f
            L4a:
                if (r2 >= r3) goto L5a
                int r6 = r5.f55870h
                int r4 = r6 + 1
                r5.f55870h = r4
                r6 = r0[r6]
                if (r6 < 0) goto L57
                goto L6f
            L57:
                int r2 = r2 + 1
                goto L4a
            L5a:
                com.google.protobuf.L r5 = com.google.protobuf.L.e()
                throw r5
            L5f:
                if (r2 >= r3) goto L78
                int r6 = r5.f55870h
                int r4 = r5.f55868f
                if (r6 == r4) goto L73
                int r4 = r6 + 1
                r5.f55870h = r4
                r6 = r0[r6]
                if (r6 < 0) goto L70
            L6f:
                return r1
            L70:
                int r2 = r2 + 1
                goto L5f
            L73:
                com.google.protobuf.L r5 = com.google.protobuf.L.h()
                throw r5
            L78:
                com.google.protobuf.L r5 = com.google.protobuf.L.e()
                throw r5
        }

        public final int J() throws java.io.IOException {
                r3 = this;
                int r0 = r3.f55870h
                int r1 = r3.f55868f
                int r1 = r1 - r0
                r2 = 4
                if (r1 < r2) goto L2e
                int r1 = r0 + 4
                r3.f55870h = r1
                byte[] r3 = r3.f55867e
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
                com.google.protobuf.L r3 = com.google.protobuf.L.h()
                throw r3
        }

        public final long K() throws java.io.IOException {
                r9 = this;
                int r0 = r9.f55870h
                int r1 = r9.f55868f
                int r1 = r1 - r0
                r2 = 8
                if (r1 < r2) goto L5c
                int r1 = r0 + 8
                r9.f55870h = r1
                byte[] r9 = r9.f55867e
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
                com.google.protobuf.L r9 = com.google.protobuf.L.h()
                throw r9
        }

        public final long L() throws java.io.IOException {
                r12 = this;
                int r0 = r12.f55870h
                int r1 = r12.f55868f
                if (r1 != r0) goto L8
                goto Lb6
            L8:
                int r2 = r0 + 1
                byte[] r3 = r12.f55867e
                r4 = r3[r0]
                if (r4 < 0) goto L14
                r12.f55870h = r2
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
                long r0 = r12.M()
                return r0
            Lbb:
                r1 = r0
            Lbc:
                r2 = r4
            Lbd:
                r12.f55870h = r1
                return r2
        }

        public final long M() throws java.io.IOException {
                r6 = this;
                r0 = 0
                r2 = 0
            L3:
                r3 = 64
                if (r2 >= r3) goto L27
                int r3 = r6.f55870h
                int r4 = r6.f55868f
                if (r3 == r4) goto L22
                int r4 = r3 + 1
                r6.f55870h = r4
                byte[] r4 = r6.f55867e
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
                com.google.protobuf.L r6 = com.google.protobuf.L.h()
                throw r6
            L27:
                com.google.protobuf.L r6 = com.google.protobuf.L.e()
                throw r6
        }

        public final void N() {
                r3 = this;
                int r0 = r3.f55868f
                int r1 = r3.f55869g
                int r0 = r0 + r1
                r3.f55868f = r0
                int r1 = r3.f55871i
                int r1 = r0 - r1
                int r2 = r3.f55873k
                if (r1 <= r2) goto L16
                int r1 = r1 - r2
                r3.f55869g = r1
                int r0 = r0 - r1
                r3.f55868f = r0
                return
            L16:
                r0 = 0
                r3.f55869g = r0
                return
        }

        public final void O(int r3) throws java.io.IOException {
                r2 = this;
                if (r3 < 0) goto Ld
                int r0 = r2.f55868f
                int r1 = r2.f55870h
                int r0 = r0 - r1
                if (r3 > r0) goto Ld
                int r1 = r1 + r3
                r2.f55870h = r1
                return
            Ld:
                if (r3 >= 0) goto L14
                com.google.protobuf.L r2 = com.google.protobuf.L.f()
                throw r2
            L14:
                com.google.protobuf.L r2 = com.google.protobuf.L.h()
                throw r2
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final void a(int r1) throws com.google.protobuf.L {
                r0 = this;
                int r0 = r0.f55872j
                if (r0 != r1) goto L5
                return
            L5:
                com.google.protobuf.L r0 = com.google.protobuf.L.a()
                throw r0
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int e() {
                r2 = this;
                int r0 = r2.f55873k
                r1 = 2147483647(0x7fffffff, float:NaN)
                if (r0 != r1) goto L9
                r2 = -1
                return r2
            L9:
                int r2 = r2.f()
                int r0 = r0 - r2
                return r0
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int f() {
                r1 = this;
                int r0 = r1.f55870h
                int r1 = r1.f55871i
                int r0 = r0 - r1
                return r0
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final boolean g() throws java.io.IOException {
                r1 = this;
                int r0 = r1.f55870h
                int r1 = r1.f55868f
                if (r0 != r1) goto L8
                r1 = 1
                return r1
            L8:
                r1 = 0
                return r1
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final void j(int r1) {
                r0 = this;
                r0.f55873k = r1
                r0.N()
                return
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int k(int r2) throws com.google.protobuf.L {
                r1 = this;
                if (r2 < 0) goto L1d
                int r0 = r1.f()
                int r0 = r0 + r2
                if (r0 < 0) goto L18
                int r2 = r1.f55873k
                if (r0 > r2) goto L13
                r1.f55873k = r0
                r1.N()
                return r2
            L13:
                com.google.protobuf.L r1 = com.google.protobuf.L.h()
                throw r1
            L18:
                com.google.protobuf.L r1 = com.google.protobuf.L.g()
                throw r1
            L1d:
                com.google.protobuf.L r1 = com.google.protobuf.L.f()
                throw r1
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final boolean l() throws java.io.IOException {
                r4 = this;
                long r0 = r4.L()
                r2 = 0
                int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r4 == 0) goto Lc
                r4 = 1
                return r4
            Lc:
                r4 = 0
                return r4
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final com.google.protobuf.AbstractC4890h.C0647h m() throws java.io.IOException {
                r4 = this;
                int r0 = r4.x()
                byte[] r1 = r4.f55867e
                if (r0 <= 0) goto L19
                int r2 = r4.f55868f
                int r3 = r4.f55870h
                int r2 = r2 - r3
                if (r0 > r2) goto L19
                com.google.protobuf.h$h r1 = com.google.protobuf.AbstractC4890h.f(r1, r3, r0)
                int r2 = r4.f55870h
                int r2 = r2 + r0
                r4.f55870h = r2
                return r1
            L19:
                if (r0 != 0) goto L1e
                com.google.protobuf.h$h r4 = com.google.protobuf.AbstractC4890h.f55854b
                return r4
            L1e:
                if (r0 <= 0) goto L2f
                int r2 = r4.f55868f
                int r3 = r4.f55870h
                int r2 = r2 - r3
                if (r0 > r2) goto L2f
                int r0 = r0 + r3
                r4.f55870h = r0
                byte[] r4 = java.util.Arrays.copyOfRange(r1, r3, r0)
                goto L35
            L2f:
                if (r0 > 0) goto L42
                if (r0 != 0) goto L3d
                byte[] r4 = com.google.protobuf.K.f55774c
            L35:
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.f55854b
                com.google.protobuf.h$h r0 = new com.google.protobuf.h$h
                r0.<init>(r4)
                return r0
            L3d:
                com.google.protobuf.L r4 = com.google.protobuf.L.f()
                throw r4
            L42:
                com.google.protobuf.L r4 = com.google.protobuf.L.h()
                throw r4
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final double n() throws java.io.IOException {
                r2 = this;
                long r0 = r2.K()
                double r0 = java.lang.Double.longBitsToDouble(r0)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int o() throws java.io.IOException {
                r0 = this;
                int r0 = r0.x()
                return r0
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int p() throws java.io.IOException {
                r0 = this;
                int r0 = r0.J()
                return r0
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final long q() throws java.io.IOException {
                r2 = this;
                long r0 = r2.K()
                return r0
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final float r() throws java.io.IOException {
                r0 = this;
                int r0 = r0.J()
                float r0 = java.lang.Float.intBitsToFloat(r0)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final void s(int r2, com.google.protobuf.InterfaceC4889g0.a r3, com.google.protobuf.C4919x r4) throws java.io.IOException {
                r1 = this;
                r1.b()
                int r0 = r1.f55863a
                int r0 = r0 + 1
                r1.f55863a = r0
                r3.mergeFrom(r1, r4)
                int r2 = r2 << 3
                r2 = r2 | 4
                r1.a(r2)
                int r2 = r1.f55863a
                int r2 = r2 + (-1)
                r1.f55863a = r2
                return
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int t() throws java.io.IOException {
                r0 = this;
                int r0 = r0.x()
                return r0
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final long u() throws java.io.IOException {
                r2 = this;
                long r0 = r2.L()
                return r0
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final <T extends com.google.protobuf.InterfaceC4889g0> T v(com.google.protobuf.InterfaceC4912s0<T> r3, com.google.protobuf.C4919x r4) throws java.io.IOException {
                r2 = this;
                int r0 = r2.x()
                r2.b()
                int r0 = r2.k(r0)
                int r1 = r2.f55863a
                int r1 = r1 + 1
                r2.f55863a = r1
                java.lang.Object r3 = r3.parsePartialFrom(r2, r4)
                com.google.protobuf.g0 r3 = (com.google.protobuf.InterfaceC4889g0) r3
                r4 = 0
                r2.a(r4)
                int r4 = r2.f55863a
                int r4 = r4 + (-1)
                r2.f55863a = r4
                int r4 = r2.e()
                if (r4 != 0) goto L2b
                r2.j(r0)
                return r3
            L2b:
                com.google.protobuf.L r2 = com.google.protobuf.L.h()
                throw r2
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final void w(com.google.protobuf.InterfaceC4889g0.a r3, com.google.protobuf.C4919x r4) throws java.io.IOException {
                r2 = this;
                int r0 = r2.x()
                r2.b()
                int r0 = r2.k(r0)
                int r1 = r2.f55863a
                int r1 = r1 + 1
                r2.f55863a = r1
                r3.mergeFrom(r2, r4)
                r3 = 0
                r2.a(r3)
                int r3 = r2.f55863a
                int r3 = r3 + (-1)
                r2.f55863a = r3
                int r3 = r2.e()
                if (r3 != 0) goto L28
                r2.j(r0)
                return
            L28:
                com.google.protobuf.L r2 = com.google.protobuf.L.h()
                throw r2
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int x() throws java.io.IOException {
                r7 = this;
                int r0 = r7.f55870h
                int r1 = r7.f55868f
                if (r1 != r0) goto L7
                goto L6b
            L7:
                int r2 = r0 + 1
                byte[] r3 = r7.f55867e
                r4 = r3[r0]
                if (r4 < 0) goto L12
                r7.f55870h = r2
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
                long r0 = r7.M()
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
                r7.f55870h = r1
                return r0
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int z() throws java.io.IOException {
                r0 = this;
                int r0 = r0.J()
                return r0
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.i$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends com.google.protobuf.AbstractC4892i {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final java.io.InputStream f55874e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final byte[] f55875f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f55876g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f55877h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f55878i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f55879j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f55880k;
        public int l;

        public b(java.io.InputStream r2) {
                r1 = this;
                r1.<init>()
                r0 = 2147483647(0x7fffffff, float:NaN)
                r1.l = r0
                java.lang.String r0 = "input"
                com.google.protobuf.K.a(r2, r0)
                r1.f55874e = r2
                r2 = 4096(0x1000, float:5.74E-42)
                byte[] r2 = new byte[r2]
                r1.f55875f = r2
                r2 = 0
                r1.f55876g = r2
                r1.f55878i = r2
                r1.f55880k = r2
                return
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final long A() throws java.io.IOException {
                r2 = this;
                long r0 = r2.N()
                return r0
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int B() throws java.io.IOException {
                r0 = this;
                int r0 = r0.x()
                int r0 = com.google.protobuf.AbstractC4892i.c(r0)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final long C() throws java.io.IOException {
                r2 = this;
                long r0 = r2.O()
                long r0 = com.google.protobuf.AbstractC4892i.d(r0)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final java.lang.String D() throws java.io.IOException {
                r5 = this;
                int r0 = r5.x()
                byte[] r1 = r5.f55875f
                if (r0 <= 0) goto L1c
                int r2 = r5.f55876g
                int r3 = r5.f55878i
                int r2 = r2 - r3
                if (r0 > r2) goto L1c
                java.lang.String r2 = new java.lang.String
                java.nio.charset.Charset r4 = com.google.protobuf.K.f55772a
                r2.<init>(r1, r3, r0, r4)
                int r1 = r5.f55878i
                int r1 = r1 + r0
                r5.f55878i = r1
                return r2
            L1c:
                if (r0 != 0) goto L21
                java.lang.String r5 = ""
                return r5
            L21:
                int r2 = r5.f55876g
                if (r0 > r2) goto L37
                r5.R(r0)
                java.lang.String r2 = new java.lang.String
                int r3 = r5.f55878i
                java.nio.charset.Charset r4 = com.google.protobuf.K.f55772a
                r2.<init>(r1, r3, r0, r4)
                int r1 = r5.f55878i
                int r1 = r1 + r0
                r5.f55878i = r1
                return r2
            L37:
                java.lang.String r1 = new java.lang.String
                byte[] r5 = r5.J(r0)
                java.nio.charset.Charset r0 = com.google.protobuf.K.f55772a
                r1.<init>(r5, r0)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final java.lang.String E() throws java.io.IOException {
                r5 = this;
                int r0 = r5.x()
                int r1 = r5.f55878i
                int r2 = r5.f55876g
                int r3 = r2 - r1
                byte[] r4 = r5.f55875f
                if (r0 > r3) goto L15
                if (r0 <= 0) goto L15
                int r2 = r1 + r0
                r5.f55878i = r2
                goto L27
            L15:
                if (r0 != 0) goto L1a
                java.lang.String r5 = ""
                return r5
            L1a:
                r1 = 0
                if (r0 > r2) goto L23
                r5.R(r0)
                r5.f55878i = r0
                goto L27
            L23:
                byte[] r4 = r5.J(r0)
            L27:
                com.google.protobuf.S0$b r5 = com.google.protobuf.S0.f55818a
                java.lang.String r5 = r5.a(r4, r1, r0)
                return r5
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int F() throws java.io.IOException {
                r1 = this;
                boolean r0 = r1.g()
                if (r0 == 0) goto La
                r0 = 0
                r1.f55879j = r0
                return r0
            La:
                int r0 = r1.x()
                r1.f55879j = r0
                int r1 = r0 >>> 3
                if (r1 == 0) goto L15
                return r0
            L15:
                com.google.protobuf.L r1 = com.google.protobuf.L.b()
                throw r1
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int G() throws java.io.IOException {
                r0 = this;
                int r0 = r0.x()
                return r0
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final long H() throws java.io.IOException {
                r2 = this;
                long r0 = r2.O()
                return r0
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final boolean I(int r6) throws java.io.IOException {
                r5 = this;
                r0 = r6 & 7
                r1 = 1
                r2 = 0
                if (r0 == 0) goto L3f
                if (r0 == r1) goto L39
                r3 = 2
                if (r0 == r3) goto L31
                r3 = 4
                r4 = 3
                if (r0 == r4) goto L1e
                if (r0 == r3) goto L1d
                r6 = 5
                if (r0 != r6) goto L18
                r5.S(r3)
                return r1
            L18:
                com.google.protobuf.L$a r5 = com.google.protobuf.L.d()
                throw r5
            L1d:
                return r2
            L1e:
                int r0 = r5.F()
                if (r0 == 0) goto L2a
                boolean r0 = r5.I(r0)
                if (r0 != 0) goto L1e
            L2a:
                int r6 = r6 >>> r4
                int r6 = r6 << r4
                r6 = r6 | r3
                r5.a(r6)
                return r1
            L31:
                int r6 = r5.x()
                r5.S(r6)
                return r1
            L39:
                r6 = 8
                r5.S(r6)
                return r1
            L3f:
                int r6 = r5.f55876g
                int r0 = r5.f55878i
                int r6 = r6 - r0
                byte[] r0 = r5.f55875f
                r3 = 10
                if (r6 < r3) goto L5f
            L4a:
                if (r2 >= r3) goto L5a
                int r6 = r5.f55878i
                int r4 = r6 + 1
                r5.f55878i = r4
                r6 = r0[r6]
                if (r6 < 0) goto L57
                goto L74
            L57:
                int r2 = r2 + 1
                goto L4a
            L5a:
                com.google.protobuf.L r5 = com.google.protobuf.L.e()
                throw r5
            L5f:
                if (r2 >= r3) goto L78
                int r6 = r5.f55878i
                int r4 = r5.f55876g
                if (r6 != r4) goto L6a
                r5.R(r1)
            L6a:
                int r6 = r5.f55878i
                int r4 = r6 + 1
                r5.f55878i = r4
                r6 = r0[r6]
                if (r6 < 0) goto L75
            L74:
                return r1
            L75:
                int r2 = r2 + 1
                goto L5f
            L78:
                com.google.protobuf.L r5 = com.google.protobuf.L.e()
                throw r5
        }

        public final byte[] J(int r5) throws java.io.IOException {
                r4 = this;
                byte[] r0 = r4.K(r5)
                if (r0 == 0) goto L7
                return r0
            L7:
                int r0 = r4.f55878i
                int r1 = r4.f55876g
                int r2 = r1 - r0
                int r3 = r4.f55880k
                int r3 = r3 + r1
                r4.f55880k = r3
                r1 = 0
                r4.f55878i = r1
                r4.f55876g = r1
                int r3 = r5 - r2
                java.util.ArrayList r3 = r4.L(r3)
                byte[] r5 = new byte[r5]
                byte[] r4 = r4.f55875f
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

        public final byte[] K(int r7) throws java.io.IOException {
                r6 = this;
                if (r7 != 0) goto L5
                byte[] r6 = com.google.protobuf.K.f55774c
                return r6
            L5:
                if (r7 < 0) goto L6b
                int r0 = r6.f55880k
                int r1 = r6.f55878i
                int r2 = r0 + r1
                int r2 = r2 + r7
                int r3 = r6.f55865c
                int r3 = r2 - r3
                if (r3 > 0) goto L63
                int r3 = r6.l
                if (r2 > r3) goto L59
                int r0 = r6.f55876g
                int r0 = r0 - r1
                int r1 = r7 - r0
                r2 = 4096(0x1000, float:5.74E-42)
                java.io.InputStream r3 = r6.f55874e
                if (r1 < r2) goto L2c
                int r2 = r3.available()
                if (r1 > r2) goto L2a
                goto L2c
            L2a:
                r6 = 0
                return r6
            L2c:
                byte[] r1 = new byte[r7]
                int r2 = r6.f55878i
                byte[] r4 = r6.f55875f
                r5 = 0
                java.lang.System.arraycopy(r4, r2, r1, r5, r0)
                int r2 = r6.f55880k
                int r4 = r6.f55876g
                int r2 = r2 + r4
                r6.f55880k = r2
                r6.f55878i = r5
                r6.f55876g = r5
            L41:
                if (r0 >= r7) goto L58
                int r2 = r7 - r0
                int r2 = r3.read(r1, r0, r2)
                r4 = -1
                if (r2 == r4) goto L53
                int r4 = r6.f55880k
                int r4 = r4 + r2
                r6.f55880k = r4
                int r0 = r0 + r2
                goto L41
            L53:
                com.google.protobuf.L r6 = com.google.protobuf.L.h()
                throw r6
            L58:
                return r1
            L59:
                int r3 = r3 - r0
                int r3 = r3 - r1
                r6.S(r3)
                com.google.protobuf.L r6 = com.google.protobuf.L.h()
                throw r6
            L63:
                com.google.protobuf.L r6 = new com.google.protobuf.L
                java.lang.String r7 = "Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit."
                r6.<init>(r7)
                throw r6
            L6b:
                com.google.protobuf.L r6 = com.google.protobuf.L.f()
                throw r6
        }

        public final java.util.ArrayList L(int r7) throws java.io.IOException {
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
                java.io.InputStream r4 = r6.f55874e
                int r5 = r1 - r3
                int r4 = r4.read(r2, r3, r5)
                r5 = -1
                if (r4 == r5) goto L24
                int r5 = r6.f55880k
                int r5 = r5 + r4
                r6.f55880k = r5
                int r3 = r3 + r4
                goto L10
            L24:
                com.google.protobuf.L r6 = com.google.protobuf.L.h()
                throw r6
            L29:
                int r7 = r7 - r1
                r0.add(r2)
                goto L5
            L2e:
                return r0
        }

        public final int M() throws java.io.IOException {
                r3 = this;
                int r0 = r3.f55878i
                int r1 = r3.f55876g
                int r1 = r1 - r0
                r2 = 4
                if (r1 >= r2) goto Ld
                r3.R(r2)
                int r0 = r3.f55878i
            Ld:
                int r1 = r0 + 4
                r3.f55878i = r1
                byte[] r3 = r3.f55875f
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

        public final long N() throws java.io.IOException {
                r9 = this;
                int r0 = r9.f55878i
                int r1 = r9.f55876g
                int r1 = r1 - r0
                r2 = 8
                if (r1 >= r2) goto Le
                r9.R(r2)
                int r0 = r9.f55878i
            Le:
                int r1 = r0 + 8
                r9.f55878i = r1
                byte[] r9 = r9.f55875f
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

        public final long O() throws java.io.IOException {
                r12 = this;
                int r0 = r12.f55878i
                int r1 = r12.f55876g
                if (r1 != r0) goto L8
                goto Lb6
            L8:
                int r2 = r0 + 1
                byte[] r3 = r12.f55875f
                r4 = r3[r0]
                if (r4 < 0) goto L14
                r12.f55878i = r2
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
                long r0 = r12.P()
                return r0
            Lbb:
                r1 = r0
            Lbc:
                r2 = r4
            Lbd:
                r12.f55878i = r1
                return r2
        }

        public final long P() throws java.io.IOException {
                r6 = this;
                r0 = 0
                r2 = 0
            L3:
                r3 = 64
                if (r2 >= r3) goto L28
                int r3 = r6.f55878i
                int r4 = r6.f55876g
                if (r3 != r4) goto L11
                r3 = 1
                r6.R(r3)
            L11:
                int r3 = r6.f55878i
                int r4 = r3 + 1
                r6.f55878i = r4
                byte[] r4 = r6.f55875f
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
                com.google.protobuf.L r6 = com.google.protobuf.L.e()
                throw r6
        }

        public final void Q() {
                r3 = this;
                int r0 = r3.f55876g
                int r1 = r3.f55877h
                int r0 = r0 + r1
                r3.f55876g = r0
                int r1 = r3.f55880k
                int r1 = r1 + r0
                int r2 = r3.l
                if (r1 <= r2) goto L15
                int r1 = r1 - r2
                r3.f55877h = r1
                int r0 = r0 - r1
                r3.f55876g = r0
                return
            L15:
                r0 = 0
                r3.f55877h = r0
                return
        }

        public final void R(int r3) throws java.io.IOException {
                r2 = this;
                boolean r0 = r2.T(r3)
                if (r0 != 0) goto L1d
                int r0 = r2.f55865c
                int r1 = r2.f55880k
                int r0 = r0 - r1
                int r2 = r2.f55878i
                int r0 = r0 - r2
                if (r3 <= r0) goto L18
                com.google.protobuf.L r2 = new com.google.protobuf.L
                java.lang.String r3 = "Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit."
                r2.<init>(r3)
                throw r2
            L18:
                com.google.protobuf.L r2 = com.google.protobuf.L.h()
                throw r2
            L1d:
                return
        }

        public final void S(int r10) throws java.io.IOException {
                r9 = this;
                int r0 = r9.f55876g
                int r1 = r9.f55878i
                int r2 = r0 - r1
                if (r10 > r2) goto Le
                if (r10 < 0) goto Le
                int r1 = r1 + r10
                r9.f55878i = r1
                return
            Le:
                java.io.InputStream r2 = r9.f55874e
                if (r10 < 0) goto L9a
                int r3 = r9.f55880k
                int r4 = r3 + r1
                int r5 = r4 + r10
                int r6 = r9.l
                if (r5 > r6) goto L90
                r9.f55880k = r4
                int r0 = r0 - r1
                r1 = 0
                r9.f55876g = r1
                r9.f55878i = r1
            L24:
                if (r0 >= r10) goto L6a
                int r1 = r10 - r0
                long r3 = (long) r1
                long r5 = r2.skip(r3)     // Catch: java.lang.Throwable -> L60
                r7 = 0
                int r1 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r1 < 0) goto L3d
                int r3 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
                if (r3 > 0) goto L3d
                if (r1 != 0) goto L3a
                goto L6a
            L3a:
                int r1 = (int) r5     // Catch: java.lang.Throwable -> L60
                int r0 = r0 + r1
                goto L24
            L3d:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L60
                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L60
                r1.<init>()     // Catch: java.lang.Throwable -> L60
                java.lang.Class r2 = r2.getClass()     // Catch: java.lang.Throwable -> L60
                r1.append(r2)     // Catch: java.lang.Throwable -> L60
                java.lang.String r2 = "#skip returned invalid result: "
                r1.append(r2)     // Catch: java.lang.Throwable -> L60
                r1.append(r5)     // Catch: java.lang.Throwable -> L60
                java.lang.String r2 = "\nThe InputStream implementation is buggy."
                r1.append(r2)     // Catch: java.lang.Throwable -> L60
                java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L60
                r10.<init>(r1)     // Catch: java.lang.Throwable -> L60
                throw r10     // Catch: java.lang.Throwable -> L60
            L60:
                r10 = move-exception
                int r1 = r9.f55880k
                int r1 = r1 + r0
                r9.f55880k = r1
                r9.Q()
                throw r10
            L6a:
                int r1 = r9.f55880k
                int r1 = r1 + r0
                r9.f55880k = r1
                r9.Q()
                if (r0 >= r10) goto L8f
                int r0 = r9.f55876g
                int r1 = r9.f55878i
                int r1 = r0 - r1
                r9.f55878i = r0
                r0 = 1
                r9.R(r0)
            L80:
                int r2 = r10 - r1
                int r3 = r9.f55876g
                if (r2 <= r3) goto L8d
                int r1 = r1 + r3
                r9.f55878i = r3
                r9.R(r0)
                goto L80
            L8d:
                r9.f55878i = r2
            L8f:
                return
            L90:
                int r6 = r6 - r3
                int r6 = r6 - r1
                r9.S(r6)
                com.google.protobuf.L r9 = com.google.protobuf.L.h()
                throw r9
            L9a:
                com.google.protobuf.L r9 = com.google.protobuf.L.f()
                throw r9
        }

        public final boolean T(int r7) throws java.io.IOException {
                r6 = this;
                int r0 = r6.f55878i
                int r1 = r0 + r7
                int r2 = r6.f55876g
                if (r1 <= r2) goto L83
                int r1 = r6.f55880k
                int r3 = r6.f55865c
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
                byte[] r1 = r6.f55875f
                if (r0 <= 0) goto L30
                if (r2 <= r0) goto L24
                int r2 = r2 - r0
                java.lang.System.arraycopy(r1, r0, r1, r5, r2)
            L24:
                int r2 = r6.f55880k
                int r2 = r2 + r0
                r6.f55880k = r2
                int r2 = r6.f55876g
                int r2 = r2 - r0
                r6.f55876g = r2
                r6.f55878i = r5
            L30:
                int r0 = r6.f55876g
                int r2 = r1.length
                int r2 = r2 - r0
                int r4 = r6.f55880k
                int r3 = r3 - r4
                int r3 = r3 - r0
                int r2 = java.lang.Math.min(r2, r3)
                java.io.InputStream r3 = r6.f55874e
                int r0 = r3.read(r1, r0, r2)
                if (r0 == 0) goto L60
                r2 = -1
                if (r0 < r2) goto L60
                int r1 = r1.length
                if (r0 > r1) goto L60
                if (r0 <= 0) goto L5f
                int r1 = r6.f55876g
                int r1 = r1 + r0
                r6.f55876g = r1
                r6.Q()
                int r0 = r6.f55876g
                if (r0 < r7) goto L5a
                r6 = 1
                return r6
            L5a:
                boolean r6 = r6.T(r7)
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
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "refillBuffer() called when "
                java.lang.String r1 = " bytes were already available in buffer"
                java.lang.String r7 = J3.C1358q.d(r7, r0, r1)
                r6.<init>(r7)
                throw r6
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final void a(int r1) throws com.google.protobuf.L {
                r0 = this;
                int r0 = r0.f55879j
                if (r0 != r1) goto L5
                return
            L5:
                com.google.protobuf.L r0 = com.google.protobuf.L.a()
                throw r0
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int e() {
                r2 = this;
                int r0 = r2.l
                r1 = 2147483647(0x7fffffff, float:NaN)
                if (r0 != r1) goto L9
                r2 = -1
                return r2
            L9:
                int r1 = r2.f55880k
                int r2 = r2.f55878i
                int r1 = r1 + r2
                int r0 = r0 - r1
                return r0
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int f() {
                r1 = this;
                int r0 = r1.f55880k
                int r1 = r1.f55878i
                int r0 = r0 + r1
                return r0
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final boolean g() throws java.io.IOException {
                r2 = this;
                int r0 = r2.f55878i
                int r1 = r2.f55876g
                if (r0 != r1) goto Le
                r0 = 1
                boolean r2 = r2.T(r0)
                if (r2 != 0) goto Le
                return r0
            Le:
                r2 = 0
                return r2
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final void j(int r1) {
                r0 = this;
                r0.l = r1
                r0.Q()
                return
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int k(int r3) throws com.google.protobuf.L {
                r2 = this;
                if (r3 < 0) goto L17
                int r0 = r2.f55880k
                int r1 = r2.f55878i
                int r0 = r0 + r1
                int r0 = r0 + r3
                int r3 = r2.l
                if (r0 > r3) goto L12
                r2.l = r0
                r2.Q()
                return r3
            L12:
                com.google.protobuf.L r2 = com.google.protobuf.L.h()
                throw r2
            L17:
                com.google.protobuf.L r2 = com.google.protobuf.L.f()
                throw r2
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final boolean l() throws java.io.IOException {
                r4 = this;
                long r0 = r4.O()
                r2 = 0
                int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r4 == 0) goto Lc
                r4 = 1
                return r4
            Lc:
                r4 = 0
                return r4
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final com.google.protobuf.AbstractC4890h.C0647h m() throws java.io.IOException {
                r7 = this;
                int r0 = r7.x()
                int r1 = r7.f55876g
                int r2 = r7.f55878i
                int r1 = r1 - r2
                byte[] r3 = r7.f55875f
                if (r0 > r1) goto L19
                if (r0 <= 0) goto L19
                com.google.protobuf.h$h r1 = com.google.protobuf.AbstractC4890h.f(r3, r2, r0)
                int r2 = r7.f55878i
                int r2 = r2 + r0
                r7.f55878i = r2
                return r1
            L19:
                if (r0 != 0) goto L1e
                com.google.protobuf.h$h r7 = com.google.protobuf.AbstractC4890h.f55854b
                return r7
            L1e:
                byte[] r1 = r7.K(r0)
                r2 = 0
                if (r1 == 0) goto L2b
                int r7 = r1.length
                com.google.protobuf.h$h r7 = com.google.protobuf.AbstractC4890h.f(r1, r2, r7)
                return r7
            L2b:
                int r1 = r7.f55878i
                int r4 = r7.f55876g
                int r5 = r4 - r1
                int r6 = r7.f55880k
                int r6 = r6 + r4
                r7.f55880k = r6
                r7.f55878i = r2
                r7.f55876g = r2
                int r4 = r0 - r5
                java.util.ArrayList r7 = r7.L(r4)
                byte[] r0 = new byte[r0]
                java.lang.System.arraycopy(r3, r1, r0, r2, r5)
                java.util.Iterator r7 = r7.iterator()
            L49:
                boolean r1 = r7.hasNext()
                if (r1 == 0) goto L5c
                java.lang.Object r1 = r7.next()
                byte[] r1 = (byte[]) r1
                int r3 = r1.length
                java.lang.System.arraycopy(r1, r2, r0, r5, r3)
                int r1 = r1.length
                int r5 = r5 + r1
                goto L49
            L5c:
                com.google.protobuf.h$h r7 = com.google.protobuf.AbstractC4890h.f55854b
                com.google.protobuf.h$h r7 = new com.google.protobuf.h$h
                r7.<init>(r0)
                return r7
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final double n() throws java.io.IOException {
                r2 = this;
                long r0 = r2.N()
                double r0 = java.lang.Double.longBitsToDouble(r0)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int o() throws java.io.IOException {
                r0 = this;
                int r0 = r0.x()
                return r0
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int p() throws java.io.IOException {
                r0 = this;
                int r0 = r0.M()
                return r0
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final long q() throws java.io.IOException {
                r2 = this;
                long r0 = r2.N()
                return r0
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final float r() throws java.io.IOException {
                r0 = this;
                int r0 = r0.M()
                float r0 = java.lang.Float.intBitsToFloat(r0)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final void s(int r2, com.google.protobuf.InterfaceC4889g0.a r3, com.google.protobuf.C4919x r4) throws java.io.IOException {
                r1 = this;
                r1.b()
                int r0 = r1.f55863a
                int r0 = r0 + 1
                r1.f55863a = r0
                r3.mergeFrom(r1, r4)
                int r2 = r2 << 3
                r2 = r2 | 4
                r1.a(r2)
                int r2 = r1.f55863a
                int r2 = r2 + (-1)
                r1.f55863a = r2
                return
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int t() throws java.io.IOException {
                r0 = this;
                int r0 = r0.x()
                return r0
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final long u() throws java.io.IOException {
                r2 = this;
                long r0 = r2.O()
                return r0
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final <T extends com.google.protobuf.InterfaceC4889g0> T v(com.google.protobuf.InterfaceC4912s0<T> r3, com.google.protobuf.C4919x r4) throws java.io.IOException {
                r2 = this;
                int r0 = r2.x()
                r2.b()
                int r0 = r2.k(r0)
                int r1 = r2.f55863a
                int r1 = r1 + 1
                r2.f55863a = r1
                java.lang.Object r3 = r3.parsePartialFrom(r2, r4)
                com.google.protobuf.g0 r3 = (com.google.protobuf.InterfaceC4889g0) r3
                r4 = 0
                r2.a(r4)
                int r4 = r2.f55863a
                int r4 = r4 + (-1)
                r2.f55863a = r4
                int r4 = r2.e()
                if (r4 != 0) goto L2b
                r2.j(r0)
                return r3
            L2b:
                com.google.protobuf.L r2 = com.google.protobuf.L.h()
                throw r2
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final void w(com.google.protobuf.InterfaceC4889g0.a r3, com.google.protobuf.C4919x r4) throws java.io.IOException {
                r2 = this;
                int r0 = r2.x()
                r2.b()
                int r0 = r2.k(r0)
                int r1 = r2.f55863a
                int r1 = r1 + 1
                r2.f55863a = r1
                r3.mergeFrom(r2, r4)
                r3 = 0
                r2.a(r3)
                int r3 = r2.f55863a
                int r3 = r3 + (-1)
                r2.f55863a = r3
                int r3 = r2.e()
                if (r3 != 0) goto L28
                r2.j(r0)
                return
            L28:
                com.google.protobuf.L r2 = com.google.protobuf.L.h()
                throw r2
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int x() throws java.io.IOException {
                r7 = this;
                int r0 = r7.f55878i
                int r1 = r7.f55876g
                if (r1 != r0) goto L7
                goto L6b
            L7:
                int r2 = r0 + 1
                byte[] r3 = r7.f55875f
                r4 = r3[r0]
                if (r4 < 0) goto L12
                r7.f55878i = r2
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
                long r0 = r7.P()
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
                r7.f55878i = r1
                return r0
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int z() throws java.io.IOException {
                r0 = this;
                int r0 = r0.M()
                return r0
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.i$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends com.google.protobuf.AbstractC4892i {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final java.nio.ByteBuffer f55881e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final long f55882f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f55883g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public long f55884h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final long f55885i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f55886j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f55887k;
        public int l;

        public c(java.nio.ByteBuffer r5, boolean r6) {
                r4 = this;
                r4.<init>()
                r6 = 2147483647(0x7fffffff, float:NaN)
                r4.l = r6
                r4.f55881e = r5
                com.google.protobuf.R0$e r6 = com.google.protobuf.R0.f55808c
                long r0 = com.google.protobuf.R0.f55812g
                long r0 = r6.j(r0, r5)
                r4.f55882f = r0
                int r6 = r5.limit()
                long r2 = (long) r6
                long r2 = r2 + r0
                r4.f55883g = r2
                int r5 = r5.position()
                long r5 = (long) r5
                long r0 = r0 + r5
                r4.f55884h = r0
                r4.f55885i = r0
                return
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final long A() throws java.io.IOException {
                r2 = this;
                long r0 = r2.K()
                return r0
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int B() throws java.io.IOException {
                r0 = this;
                int r0 = r0.x()
                int r0 = com.google.protobuf.AbstractC4892i.c(r0)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final long C() throws java.io.IOException {
                r2 = this;
                long r0 = r2.L()
                long r0 = com.google.protobuf.AbstractC4892i.d(r0)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final java.lang.String D() throws java.io.IOException {
                r11 = this;
                int r0 = r11.x()
                if (r0 <= 0) goto L25
                long r1 = r11.f55883g
                long r4 = r11.f55884h
                long r1 = r1 - r4
                int r1 = (int) r1
                if (r0 > r1) goto L25
                byte[] r6 = new byte[r0]
                long r9 = (long) r0
                com.google.protobuf.R0$e r3 = com.google.protobuf.R0.f55808c
                r7 = 0
                r3.c(r4, r6, r7, r9)
                java.lang.String r0 = new java.lang.String
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                r0.<init>(r6, r1)
                long r1 = r11.f55884h
                long r1 = r1 + r9
                r11.f55884h = r1
                return r0
            L25:
                if (r0 != 0) goto L2a
                java.lang.String r11 = ""
                return r11
            L2a:
                if (r0 >= 0) goto L31
                com.google.protobuf.L r11 = com.google.protobuf.L.f()
                throw r11
            L31:
                com.google.protobuf.L r11 = com.google.protobuf.L.h()
                throw r11
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final java.lang.String E() throws java.io.IOException {
                r6 = this;
                int r0 = r6.x()
                if (r0 <= 0) goto L1f
                long r1 = r6.f55883g
                long r3 = r6.f55884h
                long r1 = r1 - r3
                int r1 = (int) r1
                if (r0 > r1) goto L1f
                long r1 = r6.f55882f
                long r3 = r3 - r1
                int r1 = (int) r3
                java.nio.ByteBuffer r2 = r6.f55881e
                java.lang.String r1 = com.google.protobuf.S0.b(r2, r1, r0)
                long r2 = r6.f55884h
                long r4 = (long) r0
                long r2 = r2 + r4
                r6.f55884h = r2
                return r1
            L1f:
                if (r0 != 0) goto L24
                java.lang.String r6 = ""
                return r6
            L24:
                if (r0 > 0) goto L2b
                com.google.protobuf.L r6 = com.google.protobuf.L.f()
                throw r6
            L2b:
                com.google.protobuf.L r6 = com.google.protobuf.L.h()
                throw r6
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int F() throws java.io.IOException {
                r1 = this;
                boolean r0 = r1.g()
                if (r0 == 0) goto La
                r0 = 0
                r1.f55887k = r0
                return r0
            La:
                int r0 = r1.x()
                r1.f55887k = r0
                int r1 = r0 >>> 3
                if (r1 == 0) goto L15
                return r0
            L15:
                com.google.protobuf.L r1 = com.google.protobuf.L.b()
                throw r1
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int G() throws java.io.IOException {
                r0 = this;
                int r0 = r0.x()
                return r0
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final long H() throws java.io.IOException {
                r2 = this;
                long r0 = r2.L()
                return r0
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final boolean I(int r10) throws java.io.IOException {
                r9 = this;
                r0 = r10 & 7
                r1 = 1
                r2 = 0
                if (r0 == 0) goto L3f
                if (r0 == r1) goto L39
                r3 = 2
                if (r0 == r3) goto L31
                r3 = 4
                r4 = 3
                if (r0 == r4) goto L1e
                if (r0 == r3) goto L1d
                r10 = 5
                if (r0 != r10) goto L18
                r9.O(r3)
                return r1
            L18:
                com.google.protobuf.L$a r9 = com.google.protobuf.L.d()
                throw r9
            L1d:
                return r2
            L1e:
                int r0 = r9.F()
                if (r0 == 0) goto L2a
                boolean r0 = r9.I(r0)
                if (r0 != 0) goto L1e
            L2a:
                int r10 = r10 >>> r4
                int r10 = r10 << r4
                r10 = r10 | r3
                r9.a(r10)
                return r1
            L31:
                int r10 = r9.x()
                r9.O(r10)
                return r1
            L39:
                r10 = 8
                r9.O(r10)
                return r1
            L3f:
                long r3 = r9.f55883g
                long r5 = r9.f55884h
                long r3 = r3 - r5
                int r10 = (int) r3
                r3 = 1
                r0 = 10
                if (r10 < r0) goto L64
            L4b:
                if (r2 >= r0) goto L5f
                long r5 = r9.f55884h
                long r7 = r5 + r3
                r9.f55884h = r7
                com.google.protobuf.R0$e r10 = com.google.protobuf.R0.f55808c
                byte r10 = r10.e(r5)
                if (r10 < 0) goto L5c
                goto L7a
            L5c:
                int r2 = r2 + 1
                goto L4b
            L5f:
                com.google.protobuf.L r9 = com.google.protobuf.L.e()
                throw r9
            L64:
                if (r2 >= r0) goto L83
                long r5 = r9.f55884h
                long r7 = r9.f55883g
                int r10 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r10 == 0) goto L7e
                long r7 = r5 + r3
                r9.f55884h = r7
                com.google.protobuf.R0$e r10 = com.google.protobuf.R0.f55808c
                byte r10 = r10.e(r5)
                if (r10 < 0) goto L7b
            L7a:
                return r1
            L7b:
                int r2 = r2 + 1
                goto L64
            L7e:
                com.google.protobuf.L r9 = com.google.protobuf.L.h()
                throw r9
            L83:
                com.google.protobuf.L r9 = com.google.protobuf.L.e()
                throw r9
        }

        public final int J() throws java.io.IOException {
                r6 = this;
                long r0 = r6.f55884h
                long r2 = r6.f55883g
                long r2 = r2 - r0
                r4 = 4
                int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r2 < 0) goto L3b
                long r4 = r4 + r0
                r6.f55884h = r4
                com.google.protobuf.R0$e r6 = com.google.protobuf.R0.f55808c
                byte r2 = r6.e(r0)
                r2 = r2 & 255(0xff, float:3.57E-43)
                r3 = 1
                long r3 = r3 + r0
                byte r3 = r6.e(r3)
                r3 = r3 & 255(0xff, float:3.57E-43)
                int r3 = r3 << 8
                r2 = r2 | r3
                r3 = 2
                long r3 = r3 + r0
                byte r3 = r6.e(r3)
                r3 = r3 & 255(0xff, float:3.57E-43)
                int r3 = r3 << 16
                r2 = r2 | r3
                r3 = 3
                long r0 = r0 + r3
                byte r6 = r6.e(r0)
                r6 = r6 & 255(0xff, float:3.57E-43)
                int r6 = r6 << 24
                r6 = r6 | r2
                return r6
            L3b:
                com.google.protobuf.L r6 = com.google.protobuf.L.h()
                throw r6
        }

        public final long K() throws java.io.IOException {
                r9 = this;
                long r0 = r9.f55884h
                long r2 = r9.f55883g
                long r2 = r2 - r0
                r4 = 8
                int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r2 < 0) goto L74
                long r4 = r4 + r0
                r9.f55884h = r4
                com.google.protobuf.R0$e r9 = com.google.protobuf.R0.f55808c
                byte r2 = r9.e(r0)
                long r2 = (long) r2
                r4 = 255(0xff, double:1.26E-321)
                long r2 = r2 & r4
                r6 = 1
                long r6 = r6 + r0
                byte r6 = r9.e(r6)
                long r6 = (long) r6
                long r6 = r6 & r4
                r8 = 8
                long r6 = r6 << r8
                long r2 = r2 | r6
                r6 = 2
                long r6 = r6 + r0
                byte r6 = r9.e(r6)
                long r6 = (long) r6
                long r6 = r6 & r4
                r8 = 16
                long r6 = r6 << r8
                long r2 = r2 | r6
                r6 = 3
                long r6 = r6 + r0
                byte r6 = r9.e(r6)
                long r6 = (long) r6
                long r6 = r6 & r4
                r8 = 24
                long r6 = r6 << r8
                long r2 = r2 | r6
                r6 = 4
                long r6 = r6 + r0
                byte r6 = r9.e(r6)
                long r6 = (long) r6
                long r6 = r6 & r4
                r8 = 32
                long r6 = r6 << r8
                long r2 = r2 | r6
                r6 = 5
                long r6 = r6 + r0
                byte r6 = r9.e(r6)
                long r6 = (long) r6
                long r6 = r6 & r4
                r8 = 40
                long r6 = r6 << r8
                long r2 = r2 | r6
                r6 = 6
                long r6 = r6 + r0
                byte r6 = r9.e(r6)
                long r6 = (long) r6
                long r6 = r6 & r4
                r8 = 48
                long r6 = r6 << r8
                long r2 = r2 | r6
                r6 = 7
                long r0 = r0 + r6
                byte r9 = r9.e(r0)
                long r0 = (long) r9
                long r0 = r0 & r4
                r9 = 56
                long r0 = r0 << r9
                long r0 = r0 | r2
                return r0
            L74:
                com.google.protobuf.L r9 = com.google.protobuf.L.h()
                throw r9
        }

        public final long L() throws java.io.IOException {
                r14 = this;
                long r0 = r14.f55884h
                long r2 = r14.f55883g
                int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r2 != 0) goto La
                goto Ld6
            La:
                r2 = 1
                long r2 = r2 + r0
                com.google.protobuf.R0$e r4 = com.google.protobuf.R0.f55808c
                byte r5 = r4.e(r0)
                if (r5 < 0) goto L19
                r14.f55884h = r2
                long r0 = (long) r5
                return r0
            L19:
                long r6 = r14.f55883g
                long r6 = r6 - r2
                r8 = 9
                int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                if (r6 >= 0) goto L24
                goto Ld6
            L24:
                r6 = 2
                long r6 = r6 + r0
                byte r2 = r4.e(r2)
                int r2 = r2 << 7
                r2 = r2 ^ r5
                if (r2 >= 0) goto L35
                r0 = r2 ^ (-128(0xffffffffffffff80, float:NaN))
            L32:
                long r0 = (long) r0
                goto Le0
            L35:
                r10 = 3
                long r10 = r10 + r0
                byte r3 = r4.e(r6)
                int r3 = r3 << 14
                r2 = r2 ^ r3
                if (r2 < 0) goto L47
                r0 = r2 ^ 16256(0x3f80, float:2.278E-41)
                long r0 = (long) r0
            L44:
                r6 = r10
                goto Le0
            L47:
                r5 = 4
                long r6 = r0 + r5
                byte r3 = r4.e(r10)
                int r3 = r3 << 21
                r2 = r2 ^ r3
                if (r2 >= 0) goto L59
                r0 = -2080896(0xffffffffffe03f80, float:NaN)
                r0 = r0 ^ r2
                goto L32
            L59:
                long r2 = (long) r2
                r10 = 5
                long r10 = r10 + r0
                byte r5 = r4.e(r6)
                long r5 = (long) r5
                r7 = 28
                long r5 = r5 << r7
                long r2 = r2 ^ r5
                r5 = 0
                int r7 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
                if (r7 < 0) goto L71
                r0 = 266354560(0xfe03f80, double:1.315966377E-315)
            L6f:
                long r0 = r0 ^ r2
                goto L44
            L71:
                r12 = 6
                long r12 = r12 + r0
                byte r7 = r4.e(r10)
                long r10 = (long) r7
                r7 = 35
                long r10 = r10 << r7
                long r2 = r2 ^ r10
                int r7 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
                if (r7 >= 0) goto L89
                r0 = -34093383808(0xfffffff80fe03f80, double:NaN)
            L86:
                long r0 = r0 ^ r2
                r6 = r12
                goto Le0
            L89:
                r10 = 7
                long r10 = r10 + r0
                byte r7 = r4.e(r12)
                long r12 = (long) r7
                r7 = 42
                long r12 = r12 << r7
                long r2 = r2 ^ r12
                int r7 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
                if (r7 < 0) goto L9f
                r0 = 4363953127296(0x3f80fe03f80, double:2.1560793202584E-311)
                goto L6f
            L9f:
                r12 = 8
                long r12 = r12 + r0
                byte r7 = r4.e(r10)
                long r10 = (long) r7
                r7 = 49
                long r10 = r10 << r7
                long r2 = r2 ^ r10
                int r7 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
                if (r7 >= 0) goto Lb5
                r0 = -558586000294016(0xfffe03f80fe03f80, double:NaN)
                goto L86
            Lb5:
                long r7 = r0 + r8
                byte r9 = r4.e(r12)
                long r9 = (long) r9
                r11 = 56
                long r9 = r9 << r11
                long r2 = r2 ^ r9
                r9 = 71499008037633920(0xfe03f80fe03f80, double:6.838959413692434E-304)
                long r2 = r2 ^ r9
                int r9 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
                if (r9 >= 0) goto Lde
                r9 = 10
                long r0 = r0 + r9
                byte r4 = r4.e(r7)
                long r7 = (long) r4
                int r4 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
                if (r4 >= 0) goto Ldb
            Ld6:
                long r0 = r14.M()
                return r0
            Ldb:
                r6 = r0
                r0 = r2
                goto Le0
            Lde:
                r0 = r2
                r6 = r7
            Le0:
                r14.f55884h = r6
                return r0
        }

        public final long M() throws java.io.IOException {
                r7 = this;
                r0 = 0
                r2 = 0
            L3:
                r3 = 64
                if (r2 >= r3) goto L2c
                long r3 = r7.f55884h
                long r5 = r7.f55883g
                int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r5 == 0) goto L27
                r5 = 1
                long r5 = r5 + r3
                r7.f55884h = r5
                com.google.protobuf.R0$e r5 = com.google.protobuf.R0.f55808c
                byte r3 = r5.e(r3)
                r4 = r3 & 127(0x7f, float:1.78E-43)
                long r4 = (long) r4
                long r4 = r4 << r2
                long r0 = r0 | r4
                r3 = r3 & 128(0x80, float:1.8E-43)
                if (r3 != 0) goto L24
                return r0
            L24:
                int r2 = r2 + 7
                goto L3
            L27:
                com.google.protobuf.L r7 = com.google.protobuf.L.h()
                throw r7
            L2c:
                com.google.protobuf.L r7 = com.google.protobuf.L.e()
                throw r7
        }

        public final void N() {
                r4 = this;
                long r0 = r4.f55883g
                int r2 = r4.f55886j
                long r2 = (long) r2
                long r0 = r0 + r2
                r4.f55883g = r0
                long r2 = r4.f55885i
                long r2 = r0 - r2
                int r2 = (int) r2
                int r3 = r4.l
                if (r2 <= r3) goto L19
                int r2 = r2 - r3
                r4.f55886j = r2
                long r2 = (long) r2
                long r0 = r0 - r2
                r4.f55883g = r0
                return
            L19:
                r0 = 0
                r4.f55886j = r0
                return
        }

        public final void O(int r5) throws java.io.IOException {
                r4 = this;
                if (r5 < 0) goto Lf
                long r0 = r4.f55883g
                long r2 = r4.f55884h
                long r0 = r0 - r2
                int r0 = (int) r0
                if (r5 > r0) goto Lf
                long r0 = (long) r5
                long r2 = r2 + r0
                r4.f55884h = r2
                return
            Lf:
                if (r5 >= 0) goto L16
                com.google.protobuf.L r4 = com.google.protobuf.L.f()
                throw r4
            L16:
                com.google.protobuf.L r4 = com.google.protobuf.L.h()
                throw r4
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final void a(int r1) throws com.google.protobuf.L {
                r0 = this;
                int r0 = r0.f55887k
                if (r0 != r1) goto L5
                return
            L5:
                com.google.protobuf.L r0 = com.google.protobuf.L.a()
                throw r0
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int e() {
                r2 = this;
                int r0 = r2.l
                r1 = 2147483647(0x7fffffff, float:NaN)
                if (r0 != r1) goto L9
                r2 = -1
                return r2
            L9:
                int r2 = r2.f()
                int r0 = r0 - r2
                return r0
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int f() {
                r4 = this;
                long r0 = r4.f55884h
                long r2 = r4.f55885i
                long r0 = r0 - r2
                int r4 = (int) r0
                return r4
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final boolean g() throws java.io.IOException {
                r4 = this;
                long r0 = r4.f55884h
                long r2 = r4.f55883g
                int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r4 != 0) goto La
                r4 = 1
                return r4
            La:
                r4 = 0
                return r4
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final void j(int r1) {
                r0 = this;
                r0.l = r1
                r0.N()
                return
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int k(int r2) throws com.google.protobuf.L {
                r1 = this;
                if (r2 < 0) goto L16
                int r0 = r1.f()
                int r0 = r0 + r2
                int r2 = r1.l
                if (r0 > r2) goto L11
                r1.l = r0
                r1.N()
                return r2
            L11:
                com.google.protobuf.L r1 = com.google.protobuf.L.h()
                throw r1
            L16:
                com.google.protobuf.L r1 = com.google.protobuf.L.f()
                throw r1
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final boolean l() throws java.io.IOException {
                r4 = this;
                long r0 = r4.L()
                r2 = 0
                int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r4 == 0) goto Lc
                r4 = 1
                return r4
            Lc:
                r4 = 0
                return r4
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final com.google.protobuf.AbstractC4890h.C0647h m() throws java.io.IOException {
                r11 = this;
                int r0 = r11.x()
                if (r0 <= 0) goto L25
                long r1 = r11.f55883g
                long r4 = r11.f55884h
                long r1 = r1 - r4
                int r1 = (int) r1
                if (r0 > r1) goto L25
                byte[] r6 = new byte[r0]
                long r9 = (long) r0
                com.google.protobuf.R0$e r3 = com.google.protobuf.R0.f55808c
                r7 = 0
                r3.c(r4, r6, r7, r9)
                long r0 = r11.f55884h
                long r0 = r0 + r9
                r11.f55884h = r0
                com.google.protobuf.h$h r11 = com.google.protobuf.AbstractC4890h.f55854b
                com.google.protobuf.h$h r11 = new com.google.protobuf.h$h
                r11.<init>(r6)
                return r11
            L25:
                if (r0 != 0) goto L2a
                com.google.protobuf.h$h r11 = com.google.protobuf.AbstractC4890h.f55854b
                return r11
            L2a:
                if (r0 >= 0) goto L31
                com.google.protobuf.L r11 = com.google.protobuf.L.f()
                throw r11
            L31:
                com.google.protobuf.L r11 = com.google.protobuf.L.h()
                throw r11
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final double n() throws java.io.IOException {
                r2 = this;
                long r0 = r2.K()
                double r0 = java.lang.Double.longBitsToDouble(r0)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int o() throws java.io.IOException {
                r0 = this;
                int r0 = r0.x()
                return r0
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int p() throws java.io.IOException {
                r0 = this;
                int r0 = r0.J()
                return r0
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final long q() throws java.io.IOException {
                r2 = this;
                long r0 = r2.K()
                return r0
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final float r() throws java.io.IOException {
                r0 = this;
                int r0 = r0.J()
                float r0 = java.lang.Float.intBitsToFloat(r0)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final void s(int r2, com.google.protobuf.InterfaceC4889g0.a r3, com.google.protobuf.C4919x r4) throws java.io.IOException {
                r1 = this;
                r1.b()
                int r0 = r1.f55863a
                int r0 = r0 + 1
                r1.f55863a = r0
                r3.mergeFrom(r1, r4)
                int r2 = r2 << 3
                r2 = r2 | 4
                r1.a(r2)
                int r2 = r1.f55863a
                int r2 = r2 + (-1)
                r1.f55863a = r2
                return
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int t() throws java.io.IOException {
                r0 = this;
                int r0 = r0.x()
                return r0
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final long u() throws java.io.IOException {
                r2 = this;
                long r0 = r2.L()
                return r0
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final <T extends com.google.protobuf.InterfaceC4889g0> T v(com.google.protobuf.InterfaceC4912s0<T> r3, com.google.protobuf.C4919x r4) throws java.io.IOException {
                r2 = this;
                int r0 = r2.x()
                r2.b()
                int r0 = r2.k(r0)
                int r1 = r2.f55863a
                int r1 = r1 + 1
                r2.f55863a = r1
                java.lang.Object r3 = r3.parsePartialFrom(r2, r4)
                com.google.protobuf.g0 r3 = (com.google.protobuf.InterfaceC4889g0) r3
                r4 = 0
                r2.a(r4)
                int r4 = r2.f55863a
                int r4 = r4 + (-1)
                r2.f55863a = r4
                int r4 = r2.e()
                if (r4 != 0) goto L2b
                r2.j(r0)
                return r3
            L2b:
                com.google.protobuf.L r2 = com.google.protobuf.L.h()
                throw r2
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final void w(com.google.protobuf.InterfaceC4889g0.a r3, com.google.protobuf.C4919x r4) throws java.io.IOException {
                r2 = this;
                int r0 = r2.x()
                r2.b()
                int r0 = r2.k(r0)
                int r1 = r2.f55863a
                int r1 = r1 + 1
                r2.f55863a = r1
                r3.mergeFrom(r2, r4)
                r3 = 0
                r2.a(r3)
                int r3 = r2.f55863a
                int r3 = r3 + (-1)
                r2.f55863a = r3
                int r3 = r2.e()
                if (r3 != 0) goto L28
                r2.j(r0)
                return
            L28:
                com.google.protobuf.L r2 = com.google.protobuf.L.h()
                throw r2
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int x() throws java.io.IOException {
                r12 = this;
                long r0 = r12.f55884h
                long r2 = r12.f55883g
                int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r2 != 0) goto La
                goto L93
            La:
                r2 = 1
                long r2 = r2 + r0
                com.google.protobuf.R0$e r4 = com.google.protobuf.R0.f55808c
                byte r5 = r4.e(r0)
                if (r5 < 0) goto L18
                r12.f55884h = r2
                return r5
            L18:
                long r6 = r12.f55883g
                long r6 = r6 - r2
                r8 = 9
                int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                if (r6 >= 0) goto L23
                goto L93
            L23:
                r6 = 2
                long r6 = r6 + r0
                byte r2 = r4.e(r2)
                int r2 = r2 << 7
                r2 = r2 ^ r5
                if (r2 >= 0) goto L33
                r0 = r2 ^ (-128(0xffffffffffffff80, float:NaN))
                goto La0
            L33:
                r10 = 3
                long r10 = r10 + r0
                byte r3 = r4.e(r6)
                int r3 = r3 << 14
                r2 = r2 ^ r3
                if (r2 < 0) goto L43
                r0 = r2 ^ 16256(0x3f80, float:2.278E-41)
            L41:
                r6 = r10
                goto La0
            L43:
                r5 = 4
                long r6 = r0 + r5
                byte r3 = r4.e(r10)
                int r3 = r3 << 21
                r2 = r2 ^ r3
                if (r2 >= 0) goto L55
                r0 = -2080896(0xffffffffffe03f80, float:NaN)
                r0 = r0 ^ r2
                goto La0
            L55:
                r10 = 5
                long r10 = r10 + r0
                byte r3 = r4.e(r6)
                int r5 = r3 << 28
                r2 = r2 ^ r5
                r5 = 266354560(0xfe03f80, float:2.2112565E-29)
                r2 = r2 ^ r5
                if (r3 >= 0) goto L9e
                r5 = 6
                long r6 = r0 + r5
                byte r3 = r4.e(r10)
                if (r3 >= 0) goto L99
                r10 = 7
                long r10 = r10 + r0
                byte r3 = r4.e(r6)
                if (r3 >= 0) goto L9e
                r5 = 8
                long r6 = r0 + r5
                byte r3 = r4.e(r10)
                if (r3 >= 0) goto L99
                long r8 = r8 + r0
                byte r3 = r4.e(r6)
                if (r3 >= 0) goto L9b
                r5 = 10
                long r6 = r0 + r5
                byte r0 = r4.e(r8)
                if (r0 >= 0) goto L99
            L93:
                long r0 = r12.M()
                int r12 = (int) r0
                return r12
            L99:
                r0 = r2
                goto La0
            L9b:
                r0 = r2
                r6 = r8
                goto La0
            L9e:
                r0 = r2
                goto L41
            La0:
                r12.f55884h = r6
                return r0
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int z() throws java.io.IOException {
                r0 = this;
                int r0 = r0.J()
                return r0
        }
    }

    public AbstractC4892i() {
            r1 = this;
            r1.<init>()
            r0 = 100
            r1.f55864b = r0
            r0 = 2147483647(0x7fffffff, float:NaN)
            r1.f55865c = r0
            return
    }

    public static int c(int r1) {
            int r0 = r1 >>> 1
            r1 = r1 & 1
            int r1 = -r1
            r1 = r1 ^ r0
            return r1
    }

    public static long d(long r4) {
            r0 = 1
            long r0 = r4 >>> r0
            r2 = 1
            long r4 = r4 & r2
            long r4 = -r4
            long r4 = r4 ^ r0
            return r4
    }

    public static com.google.protobuf.AbstractC4892i.a h(byte[] r1, int r2, int r3, boolean r4) {
            com.google.protobuf.i$a r0 = new com.google.protobuf.i$a
            r0.<init>(r1, r2, r3, r4)
            r0.k(r3)     // Catch: com.google.protobuf.L -> L9
            return r0
        L9:
            r1 = move-exception
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            r2.<init>(r1)
            throw r2
    }

    public static com.google.protobuf.AbstractC4892i i(java.io.InputStream r2) {
            if (r2 != 0) goto Lb
            byte[] r2 = com.google.protobuf.K.f55774c
            int r0 = r2.length
            r1 = 0
            com.google.protobuf.i$a r2 = h(r2, r1, r0, r1)
            return r2
        Lb:
            com.google.protobuf.i$b r0 = new com.google.protobuf.i$b
            r0.<init>(r2)
            return r0
    }

    public static int y(int r3, java.io.InputStream r4) throws java.io.IOException {
            r0 = r3 & 128(0x80, float:1.8E-43)
            if (r0 != 0) goto L5
            return r3
        L5:
            r3 = r3 & 127(0x7f, float:1.78E-43)
            r0 = 7
        L8:
            r1 = 32
            r2 = -1
            if (r0 >= r1) goto L24
            int r1 = r4.read()
            if (r1 == r2) goto L1f
            r2 = r1 & 127(0x7f, float:1.78E-43)
            int r2 = r2 << r0
            r3 = r3 | r2
            r1 = r1 & 128(0x80, float:1.8E-43)
            if (r1 != 0) goto L1c
            return r3
        L1c:
            int r0 = r0 + 7
            goto L8
        L1f:
            com.google.protobuf.L r3 = com.google.protobuf.L.h()
            throw r3
        L24:
            r1 = 64
            if (r0 >= r1) goto L3b
            int r1 = r4.read()
            if (r1 == r2) goto L36
            r1 = r1 & 128(0x80, float:1.8E-43)
            if (r1 != 0) goto L33
            return r3
        L33:
            int r0 = r0 + 7
            goto L24
        L36:
            com.google.protobuf.L r3 = com.google.protobuf.L.h()
            throw r3
        L3b:
            com.google.protobuf.L r3 = com.google.protobuf.L.e()
            throw r3
    }

    public abstract long A() throws java.io.IOException;

    public abstract int B() throws java.io.IOException;

    public abstract long C() throws java.io.IOException;

    public abstract java.lang.String D() throws java.io.IOException;

    public abstract java.lang.String E() throws java.io.IOException;

    public abstract int F() throws java.io.IOException;

    public abstract int G() throws java.io.IOException;

    public abstract long H() throws java.io.IOException;

    public abstract boolean I(int r1) throws java.io.IOException;

    public abstract void a(int r1) throws com.google.protobuf.L;

    public final void b() throws com.google.protobuf.L {
            r1 = this;
            int r0 = r1.f55863a
            int r1 = r1.f55864b
            if (r0 >= r1) goto L7
            return
        L7:
            com.google.protobuf.L r1 = new com.google.protobuf.L
            java.lang.String r0 = "Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit."
            r1.<init>(r0)
            throw r1
    }

    public abstract int e();

    public abstract int f();

    public abstract boolean g() throws java.io.IOException;

    public abstract void j(int r1);

    public abstract int k(int r1) throws com.google.protobuf.L;

    public abstract boolean l() throws java.io.IOException;

    public abstract com.google.protobuf.AbstractC4890h.C0647h m() throws java.io.IOException;

    public abstract double n() throws java.io.IOException;

    public abstract int o() throws java.io.IOException;

    public abstract int p() throws java.io.IOException;

    public abstract long q() throws java.io.IOException;

    public abstract float r() throws java.io.IOException;

    public abstract void s(int r1, com.google.protobuf.InterfaceC4889g0.a r2, com.google.protobuf.C4919x r3) throws java.io.IOException;

    public abstract int t() throws java.io.IOException;

    public abstract long u() throws java.io.IOException;

    public abstract <T extends com.google.protobuf.InterfaceC4889g0> T v(com.google.protobuf.InterfaceC4912s0<T> r1, com.google.protobuf.C4919x r2) throws java.io.IOException;

    public abstract void w(com.google.protobuf.InterfaceC4889g0.a r1, com.google.protobuf.C4919x r2) throws java.io.IOException;

    public abstract int x() throws java.io.IOException;

    public abstract int z() throws java.io.IOException;
}
