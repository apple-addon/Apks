package com.google.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.Class<?> f55615a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.protobuf.L0<?, ?> f55616b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.protobuf.L0<?, ?> f55617c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.google.protobuf.O0 f55618d = null;

    static {
            java.lang.Class<com.google.protobuf.I> r0 = com.google.protobuf.I.class
            goto L4
        L3:
            r0 = 0
        L4:
            com.google.protobuf.B0.f55615a = r0
            r0 = 0
            com.google.protobuf.L0 r0 = y(r0)
            com.google.protobuf.B0.f55616b = r0
            r0 = 1
            com.google.protobuf.L0 r0 = y(r0)
            com.google.protobuf.B0.f55617c = r0
            com.google.protobuf.O0 r0 = new com.google.protobuf.O0
            r0.<init>()
            com.google.protobuf.B0.f55618d = r0
            return
    }

    public static boolean A(java.lang.Object r0, java.lang.Object r1) {
            if (r0 == r1) goto Ld
            if (r0 == 0) goto Lb
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lb
            goto Ld
        Lb:
            r0 = 0
            return r0
        Ld:
            r0 = 1
            return r0
    }

    public static <UT, UB> UB B(java.lang.Object r2, int r3, int r4, UB r5, com.google.protobuf.L0<UT, UB> r6) {
            if (r5 != 0) goto L6
            java.lang.Object r5 = r6.f(r2)
        L6:
            long r0 = (long) r4
            r6.e(r3, r0, r5)
            return r5
    }

    public static void C(int r2, java.util.List<java.lang.Boolean> r3, com.google.protobuf.U0 r4, boolean r5) throws java.io.IOException {
            if (r3 == 0) goto L5b
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L5b
            com.google.protobuf.l r4 = (com.google.protobuf.C4898l) r4
            com.google.protobuf.k r4 = r4.f55908a
            r0 = 0
            if (r5 == 0) goto L45
            r5 = 2
            r4.Q(r2, r5)
            r2 = r0
            r5 = r2
        L15:
            int r1 = r3.size()
            if (r2 >= r1) goto L2b
            java.lang.Object r1 = r3.get(r2)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            r1.getClass()
            java.util.logging.Logger r1 = com.google.protobuf.AbstractC4896k.f55893b
            int r5 = r5 + 1
            int r2 = r2 + 1
            goto L15
        L2b:
            r4.S(r5)
        L2e:
            int r2 = r3.size()
            if (r0 >= r2) goto L5b
            java.lang.Object r2 = r3.get(r0)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            byte r2 = (byte) r2
            r4.w(r2)
            int r0 = r0 + 1
            goto L2e
        L45:
            int r5 = r3.size()
            if (r0 >= r5) goto L5b
            java.lang.Object r5 = r3.get(r0)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            r4.x(r2, r5)
            int r0 = r0 + 1
            goto L45
        L5b:
            return
    }

    public static void D(int r3, java.util.List<com.google.protobuf.AbstractC4890h> r4, com.google.protobuf.U0 r5) throws java.io.IOException {
            if (r4 == 0) goto L22
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L22
            com.google.protobuf.l r5 = (com.google.protobuf.C4898l) r5
            r5.getClass()
            r0 = 0
        Le:
            int r1 = r4.size()
            if (r0 >= r1) goto L22
            java.lang.Object r1 = r4.get(r0)
            com.google.protobuf.h r1 = (com.google.protobuf.AbstractC4890h) r1
            com.google.protobuf.k r2 = r5.f55908a
            r2.z(r3, r1)
            int r0 = r0 + 1
            goto Le
        L22:
            return
    }

    public static void E(int r3, java.util.List<java.lang.Double> r4, com.google.protobuf.U0 r5, boolean r6) throws java.io.IOException {
            if (r4 == 0) goto L5e
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L5e
            com.google.protobuf.l r5 = (com.google.protobuf.C4898l) r5
            com.google.protobuf.k r5 = r5.f55908a
            r0 = 0
            if (r6 == 0) goto L48
            r6 = 2
            r5.Q(r3, r6)
            r3 = r0
            r6 = r3
        L15:
            int r1 = r4.size()
            if (r3 >= r1) goto L2b
            java.lang.Object r1 = r4.get(r3)
            java.lang.Double r1 = (java.lang.Double) r1
            r1.getClass()
            java.util.logging.Logger r1 = com.google.protobuf.AbstractC4896k.f55893b
            int r6 = r6 + 8
            int r3 = r3 + 1
            goto L15
        L2b:
            r5.S(r6)
        L2e:
            int r3 = r4.size()
            if (r0 >= r3) goto L5e
            java.lang.Object r3 = r4.get(r0)
            java.lang.Double r3 = (java.lang.Double) r3
            double r1 = r3.doubleValue()
            long r1 = java.lang.Double.doubleToRawLongBits(r1)
            r5.F(r1)
            int r0 = r0 + 1
            goto L2e
        L48:
            int r6 = r4.size()
            if (r0 >= r6) goto L5e
            java.lang.Object r6 = r4.get(r0)
            java.lang.Double r6 = (java.lang.Double) r6
            double r1 = r6.doubleValue()
            r5.B(r3, r1)
            int r0 = r0 + 1
            goto L48
        L5e:
            return
    }

    public static void F(int r2, java.util.List<java.lang.Integer> r3, com.google.protobuf.U0 r4, boolean r5) throws java.io.IOException {
            if (r3 == 0) goto L5c
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L5c
            com.google.protobuf.l r4 = (com.google.protobuf.C4898l) r4
            com.google.protobuf.k r4 = r4.f55908a
            r0 = 0
            if (r5 == 0) goto L46
            r5 = 2
            r4.Q(r2, r5)
            r2 = r0
            r5 = r2
        L15:
            int r1 = r3.size()
            if (r2 >= r1) goto L2d
            java.lang.Object r1 = r3.get(r2)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            int r1 = com.google.protobuf.AbstractC4896k.l(r1)
            int r5 = r5 + r1
            int r2 = r2 + 1
            goto L15
        L2d:
            r4.S(r5)
        L30:
            int r2 = r3.size()
            if (r0 >= r2) goto L5c
            java.lang.Object r2 = r3.get(r0)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r4.I(r2)
            int r0 = r0 + 1
            goto L30
        L46:
            int r5 = r3.size()
            if (r0 >= r5) goto L5c
            java.lang.Object r5 = r3.get(r0)
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            r4.H(r2, r5)
            int r0 = r0 + 1
            goto L46
        L5c:
            return
    }

    public static void G(int r1, java.util.List<java.lang.Integer> r2, com.google.protobuf.U0 r3, boolean r4) throws java.io.IOException {
            if (r2 == 0) goto Ld
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto Ld
            com.google.protobuf.l r3 = (com.google.protobuf.C4898l) r3
            r3.f(r1, r2, r4)
        Ld:
            return
    }

    public static void H(int r1, java.util.List<java.lang.Long> r2, com.google.protobuf.U0 r3, boolean r4) throws java.io.IOException {
            if (r2 == 0) goto Ld
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto Ld
            com.google.protobuf.l r3 = (com.google.protobuf.C4898l) r3
            r3.h(r1, r2, r4)
        Ld:
            return
    }

    public static void I(int r2, java.util.List<java.lang.Float> r3, com.google.protobuf.U0 r4, boolean r5) throws java.io.IOException {
            if (r3 == 0) goto L5e
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L5e
            com.google.protobuf.l r4 = (com.google.protobuf.C4898l) r4
            com.google.protobuf.k r4 = r4.f55908a
            r0 = 0
            if (r5 == 0) goto L48
            r5 = 2
            r4.Q(r2, r5)
            r2 = r0
            r5 = r2
        L15:
            int r1 = r3.size()
            if (r2 >= r1) goto L2b
            java.lang.Object r1 = r3.get(r2)
            java.lang.Float r1 = (java.lang.Float) r1
            r1.getClass()
            java.util.logging.Logger r1 = com.google.protobuf.AbstractC4896k.f55893b
            int r5 = r5 + 4
            int r2 = r2 + 1
            goto L15
        L2b:
            r4.S(r5)
        L2e:
            int r2 = r3.size()
            if (r0 >= r2) goto L5e
            java.lang.Object r2 = r3.get(r0)
            java.lang.Float r2 = (java.lang.Float) r2
            float r2 = r2.floatValue()
            int r2 = java.lang.Float.floatToRawIntBits(r2)
            r4.D(r2)
            int r0 = r0 + 1
            goto L2e
        L48:
            int r5 = r3.size()
            if (r0 >= r5) goto L5e
            java.lang.Object r5 = r3.get(r0)
            java.lang.Float r5 = (java.lang.Float) r5
            float r5 = r5.floatValue()
            r4.G(r5, r2)
            int r0 = r0 + 1
            goto L48
        L5e:
            return
    }

    public static void J(int r2, java.util.List<?> r3, com.google.protobuf.U0 r4, com.google.protobuf.A0 r5) throws java.io.IOException {
            if (r3 == 0) goto L1e
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L1e
            com.google.protobuf.l r4 = (com.google.protobuf.C4898l) r4
            r4.getClass()
            r0 = 0
        Le:
            int r1 = r3.size()
            if (r0 >= r1) goto L1e
            java.lang.Object r1 = r3.get(r0)
            r4.j(r2, r1, r5)
            int r0 = r0 + 1
            goto Le
        L1e:
            return
    }

    public static void K(int r2, java.util.List<java.lang.Integer> r3, com.google.protobuf.U0 r4, boolean r5) throws java.io.IOException {
            if (r3 == 0) goto L5c
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L5c
            com.google.protobuf.l r4 = (com.google.protobuf.C4898l) r4
            com.google.protobuf.k r4 = r4.f55908a
            r0 = 0
            if (r5 == 0) goto L46
            r5 = 2
            r4.Q(r2, r5)
            r2 = r0
            r5 = r2
        L15:
            int r1 = r3.size()
            if (r2 >= r1) goto L2d
            java.lang.Object r1 = r3.get(r2)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            int r1 = com.google.protobuf.AbstractC4896k.l(r1)
            int r5 = r5 + r1
            int r2 = r2 + 1
            goto L15
        L2d:
            r4.S(r5)
        L30:
            int r2 = r3.size()
            if (r0 >= r2) goto L5c
            java.lang.Object r2 = r3.get(r0)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r4.I(r2)
            int r0 = r0 + 1
            goto L30
        L46:
            int r5 = r3.size()
            if (r0 >= r5) goto L5c
            java.lang.Object r5 = r3.get(r0)
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            r4.H(r2, r5)
            int r0 = r0 + 1
            goto L46
        L5c:
            return
    }

    public static void L(int r1, java.util.List<java.lang.Long> r2, com.google.protobuf.U0 r3, boolean r4) throws java.io.IOException {
            if (r2 == 0) goto Ld
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto Ld
            com.google.protobuf.l r3 = (com.google.protobuf.C4898l) r3
            r3.m(r1, r2, r4)
        Ld:
            return
    }

    public static void M(int r2, java.util.List<?> r3, com.google.protobuf.U0 r4, com.google.protobuf.A0 r5) throws java.io.IOException {
            if (r3 == 0) goto L1e
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L1e
            com.google.protobuf.l r4 = (com.google.protobuf.C4898l) r4
            r4.getClass()
            r0 = 0
        Le:
            int r1 = r3.size()
            if (r0 >= r1) goto L1e
            java.lang.Object r1 = r3.get(r0)
            r4.n(r2, r1, r5)
            int r0 = r0 + 1
            goto Le
        L1e:
            return
    }

    public static void N(int r2, java.util.List<java.lang.Integer> r3, com.google.protobuf.U0 r4, boolean r5) throws java.io.IOException {
            if (r3 == 0) goto L5a
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L5a
            com.google.protobuf.l r4 = (com.google.protobuf.C4898l) r4
            com.google.protobuf.k r4 = r4.f55908a
            r0 = 0
            if (r5 == 0) goto L44
            r5 = 2
            r4.Q(r2, r5)
            r2 = r0
            r5 = r2
        L15:
            int r1 = r3.size()
            if (r2 >= r1) goto L2b
            java.lang.Object r1 = r3.get(r2)
            java.lang.Integer r1 = (java.lang.Integer) r1
            r1.getClass()
            java.util.logging.Logger r1 = com.google.protobuf.AbstractC4896k.f55893b
            int r5 = r5 + 4
            int r2 = r2 + 1
            goto L15
        L2b:
            r4.S(r5)
        L2e:
            int r2 = r3.size()
            if (r0 >= r2) goto L5a
            java.lang.Object r2 = r3.get(r0)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r4.D(r2)
            int r0 = r0 + 1
            goto L2e
        L44:
            int r5 = r3.size()
            if (r0 >= r5) goto L5a
            java.lang.Object r5 = r3.get(r0)
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            r4.C(r2, r5)
            int r0 = r0 + 1
            goto L44
        L5a:
            return
    }

    public static void O(int r3, java.util.List<java.lang.Long> r4, com.google.protobuf.U0 r5, boolean r6) throws java.io.IOException {
            if (r4 == 0) goto L5a
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L5a
            com.google.protobuf.l r5 = (com.google.protobuf.C4898l) r5
            com.google.protobuf.k r5 = r5.f55908a
            r0 = 0
            if (r6 == 0) goto L44
            r6 = 2
            r5.Q(r3, r6)
            r3 = r0
            r6 = r3
        L15:
            int r1 = r4.size()
            if (r3 >= r1) goto L2b
            java.lang.Object r1 = r4.get(r3)
            java.lang.Long r1 = (java.lang.Long) r1
            r1.getClass()
            java.util.logging.Logger r1 = com.google.protobuf.AbstractC4896k.f55893b
            int r6 = r6 + 8
            int r3 = r3 + 1
            goto L15
        L2b:
            r5.S(r6)
        L2e:
            int r3 = r4.size()
            if (r0 >= r3) goto L5a
            java.lang.Object r3 = r4.get(r0)
            java.lang.Long r3 = (java.lang.Long) r3
            long r1 = r3.longValue()
            r5.F(r1)
            int r0 = r0 + 1
            goto L2e
        L44:
            int r6 = r4.size()
            if (r0 >= r6) goto L5a
            java.lang.Object r6 = r4.get(r0)
            java.lang.Long r6 = (java.lang.Long) r6
            long r1 = r6.longValue()
            r5.E(r3, r1)
            int r0 = r0 + 1
            goto L44
        L5a:
            return
    }

    public static void P(int r3, java.util.List<java.lang.Integer> r4, com.google.protobuf.U0 r5, boolean r6) throws java.io.IOException {
            if (r4 == 0) goto L6b
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L6b
            com.google.protobuf.l r5 = (com.google.protobuf.C4898l) r5
            com.google.protobuf.k r5 = r5.f55908a
            r0 = 0
            if (r6 == 0) goto L50
            r6 = 2
            r5.Q(r3, r6)
            r3 = r0
            r6 = r3
        L15:
            int r1 = r4.size()
            if (r3 >= r1) goto L32
            java.lang.Object r1 = r4.get(r3)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            int r2 = r1 << 1
            int r1 = r1 >> 31
            r1 = r1 ^ r2
            int r1 = com.google.protobuf.AbstractC4896k.s(r1)
            int r6 = r6 + r1
            int r3 = r3 + 1
            goto L15
        L32:
            r5.S(r6)
        L35:
            int r3 = r4.size()
            if (r0 >= r3) goto L6b
            java.lang.Object r3 = r4.get(r0)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            int r6 = r3 << 1
            int r3 = r3 >> 31
            r3 = r3 ^ r6
            r5.S(r3)
            int r0 = r0 + 1
            goto L35
        L50:
            int r6 = r4.size()
            if (r0 >= r6) goto L6b
            java.lang.Object r6 = r4.get(r0)
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            int r1 = r6 << 1
            int r6 = r6 >> 31
            r6 = r6 ^ r1
            r5.R(r3, r6)
            int r0 = r0 + 1
            goto L50
        L6b:
            return
    }

    public static void Q(int r7, java.util.List<java.lang.Long> r8, com.google.protobuf.U0 r9, boolean r10) throws java.io.IOException {
            if (r8 == 0) goto L6b
            boolean r0 = r8.isEmpty()
            if (r0 != 0) goto L6b
            com.google.protobuf.l r9 = (com.google.protobuf.C4898l) r9
            com.google.protobuf.k r9 = r9.f55908a
            r0 = 63
            r1 = 1
            r2 = 0
            if (r10 == 0) goto L51
            r10 = 2
            r9.Q(r7, r10)
            r7 = r2
            r10 = r7
        L18:
            int r3 = r8.size()
            if (r7 >= r3) goto L34
            java.lang.Object r3 = r8.get(r7)
            java.lang.Long r3 = (java.lang.Long) r3
            long r3 = r3.longValue()
            long r5 = r3 << r1
            long r3 = r3 >> r0
            long r3 = r3 ^ r5
            int r3 = com.google.protobuf.AbstractC4896k.u(r3)
            int r10 = r10 + r3
            int r7 = r7 + 1
            goto L18
        L34:
            r9.S(r10)
        L37:
            int r7 = r8.size()
            if (r2 >= r7) goto L6b
            java.lang.Object r7 = r8.get(r2)
            java.lang.Long r7 = (java.lang.Long) r7
            long r3 = r7.longValue()
            long r5 = r3 << r1
            long r3 = r3 >> r0
            long r3 = r3 ^ r5
            r9.U(r3)
            int r2 = r2 + 1
            goto L37
        L51:
            int r10 = r8.size()
            if (r2 >= r10) goto L6b
            java.lang.Object r10 = r8.get(r2)
            java.lang.Long r10 = (java.lang.Long) r10
            long r3 = r10.longValue()
            long r5 = r3 << r1
            long r3 = r3 >> r0
            long r3 = r3 ^ r5
            r9.T(r7, r3)
            int r2 = r2 + 1
            goto L51
        L6b:
            return
    }

    public static void R(int r4, java.util.List<java.lang.String> r5, com.google.protobuf.U0 r6) throws java.io.IOException {
            if (r5 == 0) goto L45
            boolean r0 = r5.isEmpty()
            if (r0 != 0) goto L45
            com.google.protobuf.l r6 = (com.google.protobuf.C4898l) r6
            r6.getClass()
            boolean r0 = r5 instanceof com.google.protobuf.Q
            com.google.protobuf.k r6 = r6.f55908a
            r1 = 0
            if (r0 == 0) goto L33
            r0 = r5
            com.google.protobuf.Q r0 = (com.google.protobuf.Q) r0
        L17:
            int r2 = r5.size()
            if (r1 >= r2) goto L45
            java.lang.Object r2 = r0.C(r1)
            boolean r3 = r2 instanceof java.lang.String
            if (r3 == 0) goto L2b
            java.lang.String r2 = (java.lang.String) r2
            r6.O(r4, r2)
            goto L30
        L2b:
            com.google.protobuf.h r2 = (com.google.protobuf.AbstractC4890h) r2
            r6.z(r4, r2)
        L30:
            int r1 = r1 + 1
            goto L17
        L33:
            int r0 = r5.size()
            if (r1 >= r0) goto L45
            java.lang.Object r0 = r5.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r6.O(r4, r0)
            int r1 = r1 + 1
            goto L33
        L45:
            return
    }

    public static void S(int r2, java.util.List<java.lang.Integer> r3, com.google.protobuf.U0 r4, boolean r5) throws java.io.IOException {
            if (r3 == 0) goto L5c
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L5c
            com.google.protobuf.l r4 = (com.google.protobuf.C4898l) r4
            com.google.protobuf.k r4 = r4.f55908a
            r0 = 0
            if (r5 == 0) goto L46
            r5 = 2
            r4.Q(r2, r5)
            r2 = r0
            r5 = r2
        L15:
            int r1 = r3.size()
            if (r2 >= r1) goto L2d
            java.lang.Object r1 = r3.get(r2)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            int r1 = com.google.protobuf.AbstractC4896k.s(r1)
            int r5 = r5 + r1
            int r2 = r2 + 1
            goto L15
        L2d:
            r4.S(r5)
        L30:
            int r2 = r3.size()
            if (r0 >= r2) goto L5c
            java.lang.Object r2 = r3.get(r0)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r4.S(r2)
            int r0 = r0 + 1
            goto L30
        L46:
            int r5 = r3.size()
            if (r0 >= r5) goto L5c
            java.lang.Object r5 = r3.get(r0)
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            r4.R(r2, r5)
            int r0 = r0 + 1
            goto L46
        L5c:
            return
    }

    public static void T(int r3, java.util.List<java.lang.Long> r4, com.google.protobuf.U0 r5, boolean r6) throws java.io.IOException {
            if (r4 == 0) goto L5c
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L5c
            com.google.protobuf.l r5 = (com.google.protobuf.C4898l) r5
            com.google.protobuf.k r5 = r5.f55908a
            r0 = 0
            if (r6 == 0) goto L46
            r6 = 2
            r5.Q(r3, r6)
            r3 = r0
            r6 = r3
        L15:
            int r1 = r4.size()
            if (r3 >= r1) goto L2d
            java.lang.Object r1 = r4.get(r3)
            java.lang.Long r1 = (java.lang.Long) r1
            long r1 = r1.longValue()
            int r1 = com.google.protobuf.AbstractC4896k.u(r1)
            int r6 = r6 + r1
            int r3 = r3 + 1
            goto L15
        L2d:
            r5.S(r6)
        L30:
            int r3 = r4.size()
            if (r0 >= r3) goto L5c
            java.lang.Object r3 = r4.get(r0)
            java.lang.Long r3 = (java.lang.Long) r3
            long r1 = r3.longValue()
            r5.U(r1)
            int r0 = r0 + 1
            goto L30
        L46:
            int r6 = r4.size()
            if (r0 >= r6) goto L5c
            java.lang.Object r6 = r4.get(r0)
            java.lang.Long r6 = (java.lang.Long) r6
            long r1 = r6.longValue()
            r5.T(r3, r1)
            int r0 = r0 + 1
            goto L46
        L5c:
            return
    }

    public static int a(int r2, java.util.List<com.google.protobuf.AbstractC4890h> r3) {
            int r0 = r3.size()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            int r2 = com.google.protobuf.AbstractC4896k.q(r2)
            int r2 = r2 * r0
        Ld:
            int r0 = r3.size()
            if (r1 >= r0) goto L21
            java.lang.Object r0 = r3.get(r1)
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            int r0 = com.google.protobuf.AbstractC4896k.d(r0)
            int r2 = r2 + r0
            int r1 = r1 + 1
            goto Ld
        L21:
            return r2
    }

    public static int b(int r1, java.util.List r2) {
            int r0 = r2.size()
            if (r0 != 0) goto L8
            r1 = 0
            return r1
        L8:
            int r2 = c(r2)
            int r1 = com.google.protobuf.AbstractC4896k.q(r1)
            int r1 = r1 * r0
            int r1 = r1 + r2
            return r1
    }

    public static int c(java.util.List<java.lang.Integer> r4) {
            int r0 = r4.size()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            boolean r2 = r4 instanceof com.google.protobuf.J
            if (r2 == 0) goto L1e
            com.google.protobuf.J r4 = (com.google.protobuf.J) r4
            r2 = r1
        Lf:
            if (r1 >= r0) goto L1d
            int r3 = r4.g(r1)
            int r3 = com.google.protobuf.AbstractC4896k.l(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto Lf
        L1d:
            return r2
        L1e:
            r2 = r1
        L1f:
            if (r1 >= r0) goto L33
            java.lang.Object r3 = r4.get(r1)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            int r3 = com.google.protobuf.AbstractC4896k.l(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L1f
        L33:
            return r2
    }

    public static int d(int r0, java.util.List r1) {
            int r1 = r1.size()
            if (r1 != 0) goto L8
            r0 = 0
            return r0
        L8:
            int r0 = com.google.protobuf.AbstractC4896k.g(r0)
            int r0 = r0 * r1
            return r0
    }

    public static int e(java.util.List<?> r0) {
            int r0 = r0.size()
            int r0 = r0 * 4
            return r0
    }

    public static int f(int r0, java.util.List r1) {
            int r1 = r1.size()
            if (r1 != 0) goto L8
            r0 = 0
            return r0
        L8:
            int r0 = com.google.protobuf.AbstractC4896k.h(r0)
            int r0 = r0 * r1
            return r0
    }

    public static int g(java.util.List<?> r0) {
            int r0 = r0.size()
            int r0 = r0 * 8
            return r0
    }

    public static int h(int r1, java.util.List r2) {
            int r0 = r2.size()
            if (r0 != 0) goto L8
            r1 = 0
            return r1
        L8:
            int r2 = i(r2)
            int r1 = com.google.protobuf.AbstractC4896k.q(r1)
            int r1 = r1 * r0
            int r1 = r1 + r2
            return r1
    }

    public static int i(java.util.List<java.lang.Integer> r4) {
            int r0 = r4.size()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            boolean r2 = r4 instanceof com.google.protobuf.J
            if (r2 == 0) goto L1e
            com.google.protobuf.J r4 = (com.google.protobuf.J) r4
            r2 = r1
        Lf:
            if (r1 >= r0) goto L1d
            int r3 = r4.g(r1)
            int r3 = com.google.protobuf.AbstractC4896k.l(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto Lf
        L1d:
            return r2
        L1e:
            r2 = r1
        L1f:
            if (r1 >= r0) goto L33
            java.lang.Object r3 = r4.get(r1)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            int r3 = com.google.protobuf.AbstractC4896k.l(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L1f
        L33:
            return r2
    }

    public static int j(int r1, java.util.List r2) {
            int r0 = r2.size()
            if (r0 != 0) goto L8
            r1 = 0
            return r1
        L8:
            int r0 = k(r2)
            int r2 = r2.size()
            int r1 = com.google.protobuf.AbstractC4896k.q(r1)
            int r1 = r1 * r2
            int r1 = r1 + r0
            return r1
    }

    public static int k(java.util.List<java.lang.Long> r5) {
            int r0 = r5.size()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            boolean r2 = r5 instanceof com.google.protobuf.T
            if (r2 == 0) goto L1e
            com.google.protobuf.T r5 = (com.google.protobuf.T) r5
            r2 = r1
        Lf:
            if (r1 >= r0) goto L1d
            long r3 = r5.g(r1)
            int r3 = com.google.protobuf.AbstractC4896k.u(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto Lf
        L1d:
            return r2
        L1e:
            r2 = r1
        L1f:
            if (r1 >= r0) goto L33
            java.lang.Object r3 = r5.get(r1)
            java.lang.Long r3 = (java.lang.Long) r3
            long r3 = r3.longValue()
            int r3 = com.google.protobuf.AbstractC4896k.u(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L1f
        L33:
            return r2
    }

    public static int l(int r1, java.lang.Object r2, com.google.protobuf.A0 r3) {
            boolean r0 = r2 instanceof com.google.protobuf.O
            if (r0 == 0) goto L10
            com.google.protobuf.O r2 = (com.google.protobuf.O) r2
            int r1 = com.google.protobuf.AbstractC4896k.q(r1)
            int r2 = com.google.protobuf.AbstractC4896k.n(r2)
            int r2 = r2 + r1
            return r2
        L10:
            com.google.protobuf.g0 r2 = (com.google.protobuf.InterfaceC4889g0) r2
            int r1 = com.google.protobuf.AbstractC4896k.q(r1)
            com.google.protobuf.b r2 = (com.google.protobuf.AbstractC4878b) r2
            int r2 = r2.getSerializedSize(r3)
            int r3 = com.google.protobuf.AbstractC4896k.s(r2)
            int r3 = r3 + r2
            int r3 = r3 + r1
            return r3
    }

    public static int m(int r4, java.util.List<?> r5, com.google.protobuf.A0 r6) {
            int r0 = r5.size()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            int r4 = com.google.protobuf.AbstractC4896k.q(r4)
            int r4 = r4 * r0
        Ld:
            if (r1 >= r0) goto L32
            java.lang.Object r2 = r5.get(r1)
            boolean r3 = r2 instanceof com.google.protobuf.O
            if (r3 == 0) goto L20
            com.google.protobuf.O r2 = (com.google.protobuf.O) r2
            int r2 = com.google.protobuf.AbstractC4896k.n(r2)
            int r2 = r2 + r4
            r4 = r2
            goto L2f
        L20:
            com.google.protobuf.g0 r2 = (com.google.protobuf.InterfaceC4889g0) r2
            com.google.protobuf.b r2 = (com.google.protobuf.AbstractC4878b) r2
            int r2 = r2.getSerializedSize(r6)
            int r3 = com.google.protobuf.AbstractC4896k.s(r2)
            int r3 = r3 + r2
            int r3 = r3 + r4
            r4 = r3
        L2f:
            int r1 = r1 + 1
            goto Ld
        L32:
            return r4
    }

    public static int n(int r1, java.util.List r2) {
            int r0 = r2.size()
            if (r0 != 0) goto L8
            r1 = 0
            return r1
        L8:
            int r2 = o(r2)
            int r1 = com.google.protobuf.AbstractC4896k.q(r1)
            int r1 = r1 * r0
            int r1 = r1 + r2
            return r1
    }

    public static int o(java.util.List<java.lang.Integer> r5) {
            int r0 = r5.size()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            boolean r2 = r5 instanceof com.google.protobuf.J
            if (r2 == 0) goto L23
            com.google.protobuf.J r5 = (com.google.protobuf.J) r5
            r2 = r1
        Lf:
            if (r1 >= r0) goto L22
            int r3 = r5.g(r1)
            int r4 = r3 << 1
            int r3 = r3 >> 31
            r3 = r3 ^ r4
            int r3 = com.google.protobuf.AbstractC4896k.s(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto Lf
        L22:
            return r2
        L23:
            r2 = r1
        L24:
            if (r1 >= r0) goto L3d
            java.lang.Object r3 = r5.get(r1)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            int r4 = r3 << 1
            int r3 = r3 >> 31
            r3 = r3 ^ r4
            int r3 = com.google.protobuf.AbstractC4896k.s(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L24
        L3d:
            return r2
    }

    public static int p(int r1, java.util.List r2) {
            int r0 = r2.size()
            if (r0 != 0) goto L8
            r1 = 0
            return r1
        L8:
            int r2 = q(r2)
            int r1 = com.google.protobuf.AbstractC4896k.q(r1)
            int r1 = r1 * r0
            int r1 = r1 + r2
            return r1
    }

    public static int q(java.util.List<java.lang.Long> r9) {
            int r0 = r9.size()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            boolean r2 = r9 instanceof com.google.protobuf.T
            r3 = 63
            r4 = 1
            if (r2 == 0) goto L25
            com.google.protobuf.T r9 = (com.google.protobuf.T) r9
            r2 = r1
        L12:
            if (r1 >= r0) goto L24
            long r5 = r9.g(r1)
            long r7 = r5 << r4
            long r5 = r5 >> r3
            long r5 = r5 ^ r7
            int r5 = com.google.protobuf.AbstractC4896k.u(r5)
            int r2 = r2 + r5
            int r1 = r1 + 1
            goto L12
        L24:
            return r2
        L25:
            r2 = r1
        L26:
            if (r1 >= r0) goto L3e
            java.lang.Object r5 = r9.get(r1)
            java.lang.Long r5 = (java.lang.Long) r5
            long r5 = r5.longValue()
            long r7 = r5 << r4
            long r5 = r5 >> r3
            long r5 = r5 ^ r7
            int r5 = com.google.protobuf.AbstractC4896k.u(r5)
            int r2 = r2 + r5
            int r1 = r1 + 1
            goto L26
        L3e:
            return r2
    }

    public static int r(int r4, java.util.List<?> r5) {
            int r0 = r5.size()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            int r4 = com.google.protobuf.AbstractC4896k.q(r4)
            int r4 = r4 * r0
            boolean r2 = r5 instanceof com.google.protobuf.Q
            if (r2 == 0) goto L31
            com.google.protobuf.Q r5 = (com.google.protobuf.Q) r5
        L13:
            if (r1 >= r0) goto L30
            java.lang.Object r2 = r5.C(r1)
            boolean r3 = r2 instanceof com.google.protobuf.AbstractC4890h
            if (r3 == 0) goto L26
            com.google.protobuf.h r2 = (com.google.protobuf.AbstractC4890h) r2
            int r2 = com.google.protobuf.AbstractC4896k.d(r2)
        L23:
            int r2 = r2 + r4
            r4 = r2
            goto L2d
        L26:
            java.lang.String r2 = (java.lang.String) r2
            int r2 = com.google.protobuf.AbstractC4896k.p(r2)
            goto L23
        L2d:
            int r1 = r1 + 1
            goto L13
        L30:
            return r4
        L31:
            if (r1 >= r0) goto L4e
            java.lang.Object r2 = r5.get(r1)
            boolean r3 = r2 instanceof com.google.protobuf.AbstractC4890h
            if (r3 == 0) goto L44
            com.google.protobuf.h r2 = (com.google.protobuf.AbstractC4890h) r2
            int r2 = com.google.protobuf.AbstractC4896k.d(r2)
        L41:
            int r2 = r2 + r4
            r4 = r2
            goto L4b
        L44:
            java.lang.String r2 = (java.lang.String) r2
            int r2 = com.google.protobuf.AbstractC4896k.p(r2)
            goto L41
        L4b:
            int r1 = r1 + 1
            goto L31
        L4e:
            return r4
    }

    public static int s(int r1, java.util.List r2) {
            int r0 = r2.size()
            if (r0 != 0) goto L8
            r1 = 0
            return r1
        L8:
            int r2 = t(r2)
            int r1 = com.google.protobuf.AbstractC4896k.q(r1)
            int r1 = r1 * r0
            int r1 = r1 + r2
            return r1
    }

    public static int t(java.util.List<java.lang.Integer> r4) {
            int r0 = r4.size()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            boolean r2 = r4 instanceof com.google.protobuf.J
            if (r2 == 0) goto L1e
            com.google.protobuf.J r4 = (com.google.protobuf.J) r4
            r2 = r1
        Lf:
            if (r1 >= r0) goto L1d
            int r3 = r4.g(r1)
            int r3 = com.google.protobuf.AbstractC4896k.s(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto Lf
        L1d:
            return r2
        L1e:
            r2 = r1
        L1f:
            if (r1 >= r0) goto L33
            java.lang.Object r3 = r4.get(r1)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            int r3 = com.google.protobuf.AbstractC4896k.s(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L1f
        L33:
            return r2
    }

    public static int u(int r1, java.util.List r2) {
            int r0 = r2.size()
            if (r0 != 0) goto L8
            r1 = 0
            return r1
        L8:
            int r2 = v(r2)
            int r1 = com.google.protobuf.AbstractC4896k.q(r1)
            int r1 = r1 * r0
            int r1 = r1 + r2
            return r1
    }

    public static int v(java.util.List<java.lang.Long> r5) {
            int r0 = r5.size()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            boolean r2 = r5 instanceof com.google.protobuf.T
            if (r2 == 0) goto L1e
            com.google.protobuf.T r5 = (com.google.protobuf.T) r5
            r2 = r1
        Lf:
            if (r1 >= r0) goto L1d
            long r3 = r5.g(r1)
            int r3 = com.google.protobuf.AbstractC4896k.u(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto Lf
        L1d:
            return r2
        L1e:
            r2 = r1
        L1f:
            if (r1 >= r0) goto L33
            java.lang.Object r3 = r5.get(r1)
            java.lang.Long r3 = (java.lang.Long) r3
            long r3 = r3.longValue()
            int r3 = com.google.protobuf.AbstractC4896k.u(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L1f
        L33:
            return r2
    }

    public static <UT, UB> UB w(java.lang.Object r6, int r7, java.util.List<java.lang.Integer> r8, com.google.protobuf.K.e r9, UB r10, com.google.protobuf.L0<UT, UB> r11) {
            if (r9 != 0) goto L3
            return r10
        L3:
            boolean r0 = r8 instanceof java.util.RandomAccess
            if (r0 == 0) goto L38
            int r0 = r8.size()
            r1 = 0
            r2 = r1
        Ld:
            if (r1 >= r0) goto L2e
            java.lang.Object r3 = r8.get(r1)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r4 = r3.intValue()
            boolean r5 = r9.a(r4)
            if (r5 == 0) goto L27
            if (r1 == r2) goto L24
            r8.set(r2, r3)
        L24:
            int r2 = r2 + 1
            goto L2b
        L27:
            java.lang.Object r10 = B(r6, r7, r4, r10, r11)
        L2b:
            int r1 = r1 + 1
            goto Ld
        L2e:
            if (r2 == r0) goto L37
            java.util.List r6 = r8.subList(r2, r0)
            r6.clear()
        L37:
            return r10
        L38:
            java.util.Iterator r8 = r8.iterator()
        L3c:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L5a
            java.lang.Object r0 = r8.next()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            boolean r1 = r9.a(r0)
            if (r1 != 0) goto L3c
            java.lang.Object r10 = B(r6, r7, r0, r10, r11)
            r8.remove()
            goto L3c
        L5a:
            return r10
    }

    public static java.lang.Object x(java.lang.Class<?> r8, java.lang.String r9) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La7
            r0.<init>()     // Catch: java.lang.Throwable -> La7
            java.lang.String r1 = r8.getName()     // Catch: java.lang.Throwable -> La7
            r0.append(r1)     // Catch: java.lang.Throwable -> La7
            java.lang.String r1 = "$"
            r0.append(r1)     // Catch: java.lang.Throwable -> La7
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La7
            r1.<init>()     // Catch: java.lang.Throwable -> La7
            r2 = 1
            r3 = 0
            r5 = r2
            r4 = r3
        L1a:
            int r6 = r9.length()     // Catch: java.lang.Throwable -> La7
            if (r4 >= r6) goto L60
            char r6 = r9.charAt(r4)     // Catch: java.lang.Throwable -> La7
            r7 = 97
            if (r7 > r6) goto L3a
            r7 = 122(0x7a, float:1.71E-43)
            if (r6 > r7) goto L3a
            if (r5 == 0) goto L35
            int r6 = r6 + (-32)
            char r5 = (char) r6     // Catch: java.lang.Throwable -> La7
            r1.append(r5)     // Catch: java.lang.Throwable -> La7
            goto L38
        L35:
            r1.append(r6)     // Catch: java.lang.Throwable -> La7
        L38:
            r5 = r3
            goto L5d
        L3a:
            r7 = 65
            if (r7 > r6) goto L51
            r7 = 90
            if (r6 > r7) goto L51
            if (r4 != 0) goto L4d
            if (r5 != 0) goto L4d
            int r6 = r6 + 32
            char r5 = (char) r6     // Catch: java.lang.Throwable -> La7
            r1.append(r5)     // Catch: java.lang.Throwable -> La7
            goto L38
        L4d:
            r1.append(r6)     // Catch: java.lang.Throwable -> La7
            goto L38
        L51:
            r5 = 48
            if (r5 > r6) goto L5c
            r5 = 57
            if (r6 > r5) goto L5c
            r1.append(r6)     // Catch: java.lang.Throwable -> La7
        L5c:
            r5 = r2
        L5d:
            int r4 = r4 + 1
            goto L1a
        L60:
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> La7
            r0.append(r1)     // Catch: java.lang.Throwable -> La7
            java.lang.String r1 = "DefaultEntryHolder"
            r0.append(r1)     // Catch: java.lang.Throwable -> La7
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> La7
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch: java.lang.Throwable -> La7
            java.lang.reflect.Field[] r0 = r0.getDeclaredFields()     // Catch: java.lang.Throwable -> La7
            int r1 = r0.length     // Catch: java.lang.Throwable -> La7
            if (r1 != r2) goto L84
            r8 = r0[r3]     // Catch: java.lang.Throwable -> La7
            com.google.protobuf.R0$e r9 = com.google.protobuf.R0.f55808c     // Catch: java.lang.Throwable -> La7
            java.lang.Object r8 = r9.l(r8)     // Catch: java.lang.Throwable -> La7
            return r8
        L84:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> La7
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La7
            r1.<init>()     // Catch: java.lang.Throwable -> La7
            java.lang.String r2 = "Unable to look up map field default entry holder class for "
            r1.append(r2)     // Catch: java.lang.Throwable -> La7
            r1.append(r9)     // Catch: java.lang.Throwable -> La7
            java.lang.String r9 = " in "
            r1.append(r9)     // Catch: java.lang.Throwable -> La7
            java.lang.String r8 = r8.getName()     // Catch: java.lang.Throwable -> La7
            r1.append(r8)     // Catch: java.lang.Throwable -> La7
            java.lang.String r8 = r1.toString()     // Catch: java.lang.Throwable -> La7
            r0.<init>(r8)     // Catch: java.lang.Throwable -> La7
            throw r0     // Catch: java.lang.Throwable -> La7
        La7:
            r8 = move-exception
            java.lang.RuntimeException r9 = new java.lang.RuntimeException
            r9.<init>(r8)
            throw r9
    }

    public static com.google.protobuf.L0<?, ?> y(boolean r3) {
            r0 = 0
            java.lang.Class<com.google.protobuf.P0> r1 = com.google.protobuf.P0.class
            goto L5
        L4:
            r1 = r0
        L5:
            if (r1 != 0) goto L8
            goto L21
        L8:
            java.lang.Class r2 = java.lang.Boolean.TYPE     // Catch: java.lang.Throwable -> L21
            java.lang.Class[] r2 = new java.lang.Class[]{r2}     // Catch: java.lang.Throwable -> L21
            java.lang.reflect.Constructor r1 = r1.getConstructor(r2)     // Catch: java.lang.Throwable -> L21
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)     // Catch: java.lang.Throwable -> L21
            java.lang.Object[] r3 = new java.lang.Object[]{r3}     // Catch: java.lang.Throwable -> L21
            java.lang.Object r3 = r1.newInstance(r3)     // Catch: java.lang.Throwable -> L21
            com.google.protobuf.L0 r3 = (com.google.protobuf.L0) r3     // Catch: java.lang.Throwable -> L21
            return r3
        L21:
            return r0
    }

    public static <T, FT extends com.google.protobuf.D.c<FT>> void z(com.google.protobuf.AbstractC4920y<FT> r2, T r3, T r4) {
            com.google.protobuf.D r4 = r2.c(r4)
            com.google.protobuf.E0<T extends com.google.protobuf.D$c<T>, java.lang.Object> r0 = r4.f55637a
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L40
            com.google.protobuf.D r2 = r2.d(r3)
            r2.getClass()
            r3 = 0
        L14:
            com.google.protobuf.E0<T extends com.google.protobuf.D$c<T>, java.lang.Object> r0 = r4.f55637a
            java.util.List<com.google.protobuf.E0<K, V>$d> r1 = r0.f55651b
            int r1 = r1.size()
            if (r3 >= r1) goto L28
            java.util.Map$Entry r0 = r0.c(r3)
            r2.r(r0)
            int r3 = r3 + 1
            goto L14
        L28:
            java.lang.Iterable r3 = r0.d()
            java.util.Iterator r3 = r3.iterator()
        L30:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L40
            java.lang.Object r4 = r3.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            r2.r(r4)
            goto L30
        L40:
            return
    }
}
