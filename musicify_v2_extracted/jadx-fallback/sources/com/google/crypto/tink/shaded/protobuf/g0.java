package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.Class<?> f55438a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.crypto.tink.shaded.protobuf.l0<?, ?> f55439b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.crypto.tink.shaded.protobuf.l0<?, ?> f55440c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.google.crypto.tink.shaded.protobuf.n0 f55441d = null;

    static {
            java.lang.String r0 = "com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3"
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch: java.lang.Throwable -> L7
            goto L8
        L7:
            r0 = 0
        L8:
            com.google.crypto.tink.shaded.protobuf.g0.f55438a = r0
            r0 = 0
            com.google.crypto.tink.shaded.protobuf.l0 r0 = x(r0)
            com.google.crypto.tink.shaded.protobuf.g0.f55439b = r0
            r0 = 1
            com.google.crypto.tink.shaded.protobuf.l0 r0 = x(r0)
            com.google.crypto.tink.shaded.protobuf.g0.f55440c = r0
            com.google.crypto.tink.shaded.protobuf.n0 r0 = new com.google.crypto.tink.shaded.protobuf.n0
            r0.<init>()
            com.google.crypto.tink.shaded.protobuf.g0.f55441d = r0
            return
    }

    public static <UT, UB> UB A(int r2, int r3, UB r4, com.google.crypto.tink.shaded.protobuf.l0<UT, UB> r5) {
            if (r4 != 0) goto L6
            com.google.crypto.tink.shaded.protobuf.m0 r4 = r5.m()
        L6:
            long r0 = (long) r3
            r5.e(r2, r0, r4)
            return r4
    }

    public static void B(int r2, java.util.List<java.lang.Boolean> r3, com.google.crypto.tink.shaded.protobuf.t0 r4, boolean r5) throws java.io.IOException {
            if (r3 == 0) goto L5b
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L5b
            com.google.crypto.tink.shaded.protobuf.l r4 = (com.google.crypto.tink.shaded.protobuf.C4861l) r4
            com.google.crypto.tink.shaded.protobuf.k$a r4 = r4.f55490a
            r0 = 0
            if (r5 == 0) goto L45
            r5 = 2
            r4.H1(r2, r5)
            r2 = r0
            r5 = r2
        L15:
            int r1 = r3.size()
            if (r2 >= r1) goto L2b
            java.lang.Object r1 = r3.get(r2)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            r1.getClass()
            java.util.logging.Logger r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.f55484c
            int r5 = r5 + 1
            int r2 = r2 + 1
            goto L15
        L2b:
            r4.J1(r5)
        L2e:
            int r2 = r3.size()
            if (r0 >= r2) goto L5b
            java.lang.Object r2 = r3.get(r0)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            byte r2 = (byte) r2
            r4.w1(r2)
            int r0 = r0 + 1
            goto L2e
        L45:
            int r5 = r3.size()
            if (r0 >= r5) goto L5b
            java.lang.Object r5 = r3.get(r0)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            r4.x1(r2, r5)
            int r0 = r0 + 1
            goto L45
        L5b:
            return
    }

    public static void C(int r3, java.util.List<com.google.crypto.tink.shaded.protobuf.AbstractC4857h> r4, com.google.crypto.tink.shaded.protobuf.t0 r5) throws java.io.IOException {
            if (r4 == 0) goto L22
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L22
            com.google.crypto.tink.shaded.protobuf.l r5 = (com.google.crypto.tink.shaded.protobuf.C4861l) r5
            r5.getClass()
            r0 = 0
        Le:
            int r1 = r4.size()
            if (r0 >= r1) goto L22
            java.lang.Object r1 = r4.get(r0)
            com.google.crypto.tink.shaded.protobuf.h r1 = (com.google.crypto.tink.shaded.protobuf.AbstractC4857h) r1
            com.google.crypto.tink.shaded.protobuf.k$a r2 = r5.f55490a
            r2.y1(r3, r1)
            int r0 = r0 + 1
            goto Le
        L22:
            return
    }

    public static void D(int r3, java.util.List<java.lang.Double> r4, com.google.crypto.tink.shaded.protobuf.t0 r5, boolean r6) throws java.io.IOException {
            if (r4 == 0) goto L65
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L65
            com.google.crypto.tink.shaded.protobuf.l r5 = (com.google.crypto.tink.shaded.protobuf.C4861l) r5
            com.google.crypto.tink.shaded.protobuf.k$a r5 = r5.f55490a
            r0 = 0
            if (r6 == 0) goto L48
            r6 = 2
            r5.H1(r3, r6)
            r3 = r0
            r6 = r3
        L15:
            int r1 = r4.size()
            if (r3 >= r1) goto L2b
            java.lang.Object r1 = r4.get(r3)
            java.lang.Double r1 = (java.lang.Double) r1
            r1.getClass()
            java.util.logging.Logger r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.f55484c
            int r6 = r6 + 8
            int r3 = r3 + 1
            goto L15
        L2b:
            r5.J1(r6)
        L2e:
            int r3 = r4.size()
            if (r0 >= r3) goto L65
            java.lang.Object r3 = r4.get(r0)
            java.lang.Double r3 = (java.lang.Double) r3
            double r1 = r3.doubleValue()
            long r1 = java.lang.Double.doubleToRawLongBits(r1)
            r5.C1(r1)
            int r0 = r0 + 1
            goto L2e
        L48:
            int r6 = r4.size()
            if (r0 >= r6) goto L65
            java.lang.Object r6 = r4.get(r0)
            java.lang.Double r6 = (java.lang.Double) r6
            double r1 = r6.doubleValue()
            r5.getClass()
            long r1 = java.lang.Double.doubleToRawLongBits(r1)
            r5.B1(r3, r1)
            int r0 = r0 + 1
            goto L48
        L65:
            return
    }

    public static void E(int r2, java.util.List<java.lang.Integer> r3, com.google.crypto.tink.shaded.protobuf.t0 r4, boolean r5) throws java.io.IOException {
            if (r3 == 0) goto L5c
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L5c
            com.google.crypto.tink.shaded.protobuf.l r4 = (com.google.crypto.tink.shaded.protobuf.C4861l) r4
            com.google.crypto.tink.shaded.protobuf.k$a r4 = r4.f55490a
            r0 = 0
            if (r5 == 0) goto L46
            r5 = 2
            r4.H1(r2, r5)
            r2 = r0
            r5 = r2
        L15:
            int r1 = r3.size()
            if (r2 >= r1) goto L2d
            java.lang.Object r1 = r3.get(r2)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            int r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.m1(r1)
            int r5 = r5 + r1
            int r2 = r2 + 1
            goto L15
        L2d:
            r4.J1(r5)
        L30:
            int r2 = r3.size()
            if (r0 >= r2) goto L5c
            java.lang.Object r2 = r3.get(r0)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r4.E1(r2)
            int r0 = r0 + 1
            goto L30
        L46:
            int r5 = r3.size()
            if (r0 >= r5) goto L5c
            java.lang.Object r5 = r3.get(r0)
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            r4.D1(r2, r5)
            int r0 = r0 + 1
            goto L46
        L5c:
            return
    }

    public static void F(int r2, java.util.List<java.lang.Integer> r3, com.google.crypto.tink.shaded.protobuf.t0 r4, boolean r5) throws java.io.IOException {
            if (r3 == 0) goto L5a
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L5a
            com.google.crypto.tink.shaded.protobuf.l r4 = (com.google.crypto.tink.shaded.protobuf.C4861l) r4
            com.google.crypto.tink.shaded.protobuf.k$a r4 = r4.f55490a
            r0 = 0
            if (r5 == 0) goto L44
            r5 = 2
            r4.H1(r2, r5)
            r2 = r0
            r5 = r2
        L15:
            int r1 = r3.size()
            if (r2 >= r1) goto L2b
            java.lang.Object r1 = r3.get(r2)
            java.lang.Integer r1 = (java.lang.Integer) r1
            r1.getClass()
            java.util.logging.Logger r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.f55484c
            int r5 = r5 + 4
            int r2 = r2 + 1
            goto L15
        L2b:
            r4.J1(r5)
        L2e:
            int r2 = r3.size()
            if (r0 >= r2) goto L5a
            java.lang.Object r2 = r3.get(r0)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r4.A1(r2)
            int r0 = r0 + 1
            goto L2e
        L44:
            int r5 = r3.size()
            if (r0 >= r5) goto L5a
            java.lang.Object r5 = r3.get(r0)
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            r4.z1(r2, r5)
            int r0 = r0 + 1
            goto L44
        L5a:
            return
    }

    public static void G(int r3, java.util.List<java.lang.Long> r4, com.google.crypto.tink.shaded.protobuf.t0 r5, boolean r6) throws java.io.IOException {
            if (r4 == 0) goto L5a
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L5a
            com.google.crypto.tink.shaded.protobuf.l r5 = (com.google.crypto.tink.shaded.protobuf.C4861l) r5
            com.google.crypto.tink.shaded.protobuf.k$a r5 = r5.f55490a
            r0 = 0
            if (r6 == 0) goto L44
            r6 = 2
            r5.H1(r3, r6)
            r3 = r0
            r6 = r3
        L15:
            int r1 = r4.size()
            if (r3 >= r1) goto L2b
            java.lang.Object r1 = r4.get(r3)
            java.lang.Long r1 = (java.lang.Long) r1
            r1.getClass()
            java.util.logging.Logger r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.f55484c
            int r6 = r6 + 8
            int r3 = r3 + 1
            goto L15
        L2b:
            r5.J1(r6)
        L2e:
            int r3 = r4.size()
            if (r0 >= r3) goto L5a
            java.lang.Object r3 = r4.get(r0)
            java.lang.Long r3 = (java.lang.Long) r3
            long r1 = r3.longValue()
            r5.C1(r1)
            int r0 = r0 + 1
            goto L2e
        L44:
            int r6 = r4.size()
            if (r0 >= r6) goto L5a
            java.lang.Object r6 = r4.get(r0)
            java.lang.Long r6 = (java.lang.Long) r6
            long r1 = r6.longValue()
            r5.B1(r3, r1)
            int r0 = r0 + 1
            goto L44
        L5a:
            return
    }

    public static void H(int r2, java.util.List<java.lang.Float> r3, com.google.crypto.tink.shaded.protobuf.t0 r4, boolean r5) throws java.io.IOException {
            if (r3 == 0) goto L65
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L65
            com.google.crypto.tink.shaded.protobuf.l r4 = (com.google.crypto.tink.shaded.protobuf.C4861l) r4
            com.google.crypto.tink.shaded.protobuf.k$a r4 = r4.f55490a
            r0 = 0
            if (r5 == 0) goto L48
            r5 = 2
            r4.H1(r2, r5)
            r2 = r0
            r5 = r2
        L15:
            int r1 = r3.size()
            if (r2 >= r1) goto L2b
            java.lang.Object r1 = r3.get(r2)
            java.lang.Float r1 = (java.lang.Float) r1
            r1.getClass()
            java.util.logging.Logger r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.f55484c
            int r5 = r5 + 4
            int r2 = r2 + 1
            goto L15
        L2b:
            r4.J1(r5)
        L2e:
            int r2 = r3.size()
            if (r0 >= r2) goto L65
            java.lang.Object r2 = r3.get(r0)
            java.lang.Float r2 = (java.lang.Float) r2
            float r2 = r2.floatValue()
            int r2 = java.lang.Float.floatToRawIntBits(r2)
            r4.A1(r2)
            int r0 = r0 + 1
            goto L2e
        L48:
            int r5 = r3.size()
            if (r0 >= r5) goto L65
            java.lang.Object r5 = r3.get(r0)
            java.lang.Float r5 = (java.lang.Float) r5
            float r5 = r5.floatValue()
            r4.getClass()
            int r5 = java.lang.Float.floatToRawIntBits(r5)
            r4.z1(r2, r5)
            int r0 = r0 + 1
            goto L48
        L65:
            return
    }

    public static void I(int r2, java.util.List<?> r3, com.google.crypto.tink.shaded.protobuf.t0 r4, com.google.crypto.tink.shaded.protobuf.f0 r5) throws java.io.IOException {
            if (r3 == 0) goto L1e
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L1e
            com.google.crypto.tink.shaded.protobuf.l r4 = (com.google.crypto.tink.shaded.protobuf.C4861l) r4
            r4.getClass()
            r0 = 0
        Le:
            int r1 = r3.size()
            if (r0 >= r1) goto L1e
            java.lang.Object r1 = r3.get(r0)
            r4.h(r2, r1, r5)
            int r0 = r0 + 1
            goto Le
        L1e:
            return
    }

    public static void J(int r2, java.util.List<java.lang.Integer> r3, com.google.crypto.tink.shaded.protobuf.t0 r4, boolean r5) throws java.io.IOException {
            if (r3 == 0) goto L5c
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L5c
            com.google.crypto.tink.shaded.protobuf.l r4 = (com.google.crypto.tink.shaded.protobuf.C4861l) r4
            com.google.crypto.tink.shaded.protobuf.k$a r4 = r4.f55490a
            r0 = 0
            if (r5 == 0) goto L46
            r5 = 2
            r4.H1(r2, r5)
            r2 = r0
            r5 = r2
        L15:
            int r1 = r3.size()
            if (r2 >= r1) goto L2d
            java.lang.Object r1 = r3.get(r2)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            int r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.m1(r1)
            int r5 = r5 + r1
            int r2 = r2 + 1
            goto L15
        L2d:
            r4.J1(r5)
        L30:
            int r2 = r3.size()
            if (r0 >= r2) goto L5c
            java.lang.Object r2 = r3.get(r0)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r4.E1(r2)
            int r0 = r0 + 1
            goto L30
        L46:
            int r5 = r3.size()
            if (r0 >= r5) goto L5c
            java.lang.Object r5 = r3.get(r0)
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            r4.D1(r2, r5)
            int r0 = r0 + 1
            goto L46
        L5c:
            return
    }

    public static void K(int r3, java.util.List<java.lang.Long> r4, com.google.crypto.tink.shaded.protobuf.t0 r5, boolean r6) throws java.io.IOException {
            if (r4 == 0) goto L5c
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L5c
            com.google.crypto.tink.shaded.protobuf.l r5 = (com.google.crypto.tink.shaded.protobuf.C4861l) r5
            com.google.crypto.tink.shaded.protobuf.k$a r5 = r5.f55490a
            r0 = 0
            if (r6 == 0) goto L46
            r6 = 2
            r5.H1(r3, r6)
            r3 = r0
            r6 = r3
        L15:
            int r1 = r4.size()
            if (r3 >= r1) goto L2d
            java.lang.Object r1 = r4.get(r3)
            java.lang.Long r1 = (java.lang.Long) r1
            long r1 = r1.longValue()
            int r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.u1(r1)
            int r6 = r6 + r1
            int r3 = r3 + 1
            goto L15
        L2d:
            r5.J1(r6)
        L30:
            int r3 = r4.size()
            if (r0 >= r3) goto L5c
            java.lang.Object r3 = r4.get(r0)
            java.lang.Long r3 = (java.lang.Long) r3
            long r1 = r3.longValue()
            r5.L1(r1)
            int r0 = r0 + 1
            goto L30
        L46:
            int r6 = r4.size()
            if (r0 >= r6) goto L5c
            java.lang.Object r6 = r4.get(r0)
            java.lang.Long r6 = (java.lang.Long) r6
            long r1 = r6.longValue()
            r5.K1(r3, r1)
            int r0 = r0 + 1
            goto L46
        L5c:
            return
    }

    public static void L(int r2, java.util.List<?> r3, com.google.crypto.tink.shaded.protobuf.t0 r4, com.google.crypto.tink.shaded.protobuf.f0 r5) throws java.io.IOException {
            if (r3 == 0) goto L1e
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L1e
            com.google.crypto.tink.shaded.protobuf.l r4 = (com.google.crypto.tink.shaded.protobuf.C4861l) r4
            r4.getClass()
            r0 = 0
        Le:
            int r1 = r3.size()
            if (r0 >= r1) goto L1e
            java.lang.Object r1 = r3.get(r0)
            r4.k(r2, r1, r5)
            int r0 = r0 + 1
            goto Le
        L1e:
            return
    }

    public static void M(int r2, java.util.List<java.lang.Integer> r3, com.google.crypto.tink.shaded.protobuf.t0 r4, boolean r5) throws java.io.IOException {
            if (r3 == 0) goto L5a
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L5a
            com.google.crypto.tink.shaded.protobuf.l r4 = (com.google.crypto.tink.shaded.protobuf.C4861l) r4
            com.google.crypto.tink.shaded.protobuf.k$a r4 = r4.f55490a
            r0 = 0
            if (r5 == 0) goto L44
            r5 = 2
            r4.H1(r2, r5)
            r2 = r0
            r5 = r2
        L15:
            int r1 = r3.size()
            if (r2 >= r1) goto L2b
            java.lang.Object r1 = r3.get(r2)
            java.lang.Integer r1 = (java.lang.Integer) r1
            r1.getClass()
            java.util.logging.Logger r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.f55484c
            int r5 = r5 + 4
            int r2 = r2 + 1
            goto L15
        L2b:
            r4.J1(r5)
        L2e:
            int r2 = r3.size()
            if (r0 >= r2) goto L5a
            java.lang.Object r2 = r3.get(r0)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r4.A1(r2)
            int r0 = r0 + 1
            goto L2e
        L44:
            int r5 = r3.size()
            if (r0 >= r5) goto L5a
            java.lang.Object r5 = r3.get(r0)
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            r4.z1(r2, r5)
            int r0 = r0 + 1
            goto L44
        L5a:
            return
    }

    public static void N(int r3, java.util.List<java.lang.Long> r4, com.google.crypto.tink.shaded.protobuf.t0 r5, boolean r6) throws java.io.IOException {
            if (r4 == 0) goto L5a
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L5a
            com.google.crypto.tink.shaded.protobuf.l r5 = (com.google.crypto.tink.shaded.protobuf.C4861l) r5
            com.google.crypto.tink.shaded.protobuf.k$a r5 = r5.f55490a
            r0 = 0
            if (r6 == 0) goto L44
            r6 = 2
            r5.H1(r3, r6)
            r3 = r0
            r6 = r3
        L15:
            int r1 = r4.size()
            if (r3 >= r1) goto L2b
            java.lang.Object r1 = r4.get(r3)
            java.lang.Long r1 = (java.lang.Long) r1
            r1.getClass()
            java.util.logging.Logger r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.f55484c
            int r6 = r6 + 8
            int r3 = r3 + 1
            goto L15
        L2b:
            r5.J1(r6)
        L2e:
            int r3 = r4.size()
            if (r0 >= r3) goto L5a
            java.lang.Object r3 = r4.get(r0)
            java.lang.Long r3 = (java.lang.Long) r3
            long r1 = r3.longValue()
            r5.C1(r1)
            int r0 = r0 + 1
            goto L2e
        L44:
            int r6 = r4.size()
            if (r0 >= r6) goto L5a
            java.lang.Object r6 = r4.get(r0)
            java.lang.Long r6 = (java.lang.Long) r6
            long r1 = r6.longValue()
            r5.B1(r3, r1)
            int r0 = r0 + 1
            goto L44
        L5a:
            return
    }

    public static void O(int r3, java.util.List<java.lang.Integer> r4, com.google.crypto.tink.shaded.protobuf.t0 r5, boolean r6) throws java.io.IOException {
            if (r4 == 0) goto L6b
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L6b
            com.google.crypto.tink.shaded.protobuf.l r5 = (com.google.crypto.tink.shaded.protobuf.C4861l) r5
            com.google.crypto.tink.shaded.protobuf.k$a r5 = r5.f55490a
            r0 = 0
            if (r6 == 0) goto L50
            r6 = 2
            r5.H1(r3, r6)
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
            int r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.t1(r1)
            int r6 = r6 + r1
            int r3 = r3 + 1
            goto L15
        L32:
            r5.J1(r6)
        L35:
            int r3 = r4.size()
            if (r0 >= r3) goto L6b
            java.lang.Object r3 = r4.get(r0)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            int r6 = r3 << 1
            int r3 = r3 >> 31
            r3 = r3 ^ r6
            r5.J1(r3)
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
            r5.I1(r3, r6)
            int r0 = r0 + 1
            goto L50
        L6b:
            return
    }

    public static void P(int r7, java.util.List<java.lang.Long> r8, com.google.crypto.tink.shaded.protobuf.t0 r9, boolean r10) throws java.io.IOException {
            if (r8 == 0) goto L6b
            boolean r0 = r8.isEmpty()
            if (r0 != 0) goto L6b
            com.google.crypto.tink.shaded.protobuf.l r9 = (com.google.crypto.tink.shaded.protobuf.C4861l) r9
            com.google.crypto.tink.shaded.protobuf.k$a r9 = r9.f55490a
            r0 = 63
            r1 = 1
            r2 = 0
            if (r10 == 0) goto L51
            r10 = 2
            r9.H1(r7, r10)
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
            int r3 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.u1(r3)
            int r10 = r10 + r3
            int r7 = r7 + 1
            goto L18
        L34:
            r9.J1(r10)
        L37:
            int r7 = r8.size()
            if (r2 >= r7) goto L6b
            java.lang.Object r7 = r8.get(r2)
            java.lang.Long r7 = (java.lang.Long) r7
            long r3 = r7.longValue()
            long r5 = r3 << r1
            long r3 = r3 >> r0
            long r3 = r3 ^ r5
            r9.L1(r3)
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
            r9.K1(r7, r3)
            int r2 = r2 + 1
            goto L51
        L6b:
            return
    }

    public static void Q(int r4, java.util.List<java.lang.String> r5, com.google.crypto.tink.shaded.protobuf.t0 r6) throws java.io.IOException {
            if (r5 == 0) goto L45
            boolean r0 = r5.isEmpty()
            if (r0 != 0) goto L45
            com.google.crypto.tink.shaded.protobuf.l r6 = (com.google.crypto.tink.shaded.protobuf.C4861l) r6
            r6.getClass()
            boolean r0 = r5 instanceof com.google.crypto.tink.shaded.protobuf.E
            com.google.crypto.tink.shaded.protobuf.k$a r6 = r6.f55490a
            r1 = 0
            if (r0 == 0) goto L33
            r0 = r5
            com.google.crypto.tink.shaded.protobuf.E r0 = (com.google.crypto.tink.shaded.protobuf.E) r0
        L17:
            int r2 = r5.size()
            if (r1 >= r2) goto L45
            java.lang.Object r2 = r0.C(r1)
            boolean r3 = r2 instanceof java.lang.String
            if (r3 == 0) goto L2b
            java.lang.String r2 = (java.lang.String) r2
            r6.G1(r4, r2)
            goto L30
        L2b:
            com.google.crypto.tink.shaded.protobuf.h r2 = (com.google.crypto.tink.shaded.protobuf.AbstractC4857h) r2
            r6.y1(r4, r2)
        L30:
            int r1 = r1 + 1
            goto L17
        L33:
            int r0 = r5.size()
            if (r1 >= r0) goto L45
            java.lang.Object r0 = r5.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r6.G1(r4, r0)
            int r1 = r1 + 1
            goto L33
        L45:
            return
    }

    public static void R(int r2, java.util.List<java.lang.Integer> r3, com.google.crypto.tink.shaded.protobuf.t0 r4, boolean r5) throws java.io.IOException {
            if (r3 == 0) goto L5c
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L5c
            com.google.crypto.tink.shaded.protobuf.l r4 = (com.google.crypto.tink.shaded.protobuf.C4861l) r4
            com.google.crypto.tink.shaded.protobuf.k$a r4 = r4.f55490a
            r0 = 0
            if (r5 == 0) goto L46
            r5 = 2
            r4.H1(r2, r5)
            r2 = r0
            r5 = r2
        L15:
            int r1 = r3.size()
            if (r2 >= r1) goto L2d
            java.lang.Object r1 = r3.get(r2)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            int r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.t1(r1)
            int r5 = r5 + r1
            int r2 = r2 + 1
            goto L15
        L2d:
            r4.J1(r5)
        L30:
            int r2 = r3.size()
            if (r0 >= r2) goto L5c
            java.lang.Object r2 = r3.get(r0)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r4.J1(r2)
            int r0 = r0 + 1
            goto L30
        L46:
            int r5 = r3.size()
            if (r0 >= r5) goto L5c
            java.lang.Object r5 = r3.get(r0)
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            r4.I1(r2, r5)
            int r0 = r0 + 1
            goto L46
        L5c:
            return
    }

    public static void S(int r3, java.util.List<java.lang.Long> r4, com.google.crypto.tink.shaded.protobuf.t0 r5, boolean r6) throws java.io.IOException {
            if (r4 == 0) goto L5c
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L5c
            com.google.crypto.tink.shaded.protobuf.l r5 = (com.google.crypto.tink.shaded.protobuf.C4861l) r5
            com.google.crypto.tink.shaded.protobuf.k$a r5 = r5.f55490a
            r0 = 0
            if (r6 == 0) goto L46
            r6 = 2
            r5.H1(r3, r6)
            r3 = r0
            r6 = r3
        L15:
            int r1 = r4.size()
            if (r3 >= r1) goto L2d
            java.lang.Object r1 = r4.get(r3)
            java.lang.Long r1 = (java.lang.Long) r1
            long r1 = r1.longValue()
            int r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.u1(r1)
            int r6 = r6 + r1
            int r3 = r3 + 1
            goto L15
        L2d:
            r5.J1(r6)
        L30:
            int r3 = r4.size()
            if (r0 >= r3) goto L5c
            java.lang.Object r3 = r4.get(r0)
            java.lang.Long r3 = (java.lang.Long) r3
            long r1 = r3.longValue()
            r5.L1(r1)
            int r0 = r0 + 1
            goto L30
        L46:
            int r6 = r4.size()
            if (r0 >= r6) goto L5c
            java.lang.Object r6 = r4.get(r0)
            java.lang.Long r6 = (java.lang.Long) r6
            long r1 = r6.longValue()
            r5.K1(r3, r1)
            int r0 = r0 + 1
            goto L46
        L5c:
            return
    }

    public static int a(int r2, java.util.List<com.google.crypto.tink.shaded.protobuf.AbstractC4857h> r3) {
            int r0 = r3.size()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            int r2 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r2)
            int r2 = r2 * r0
        Ld:
            int r0 = r3.size()
            if (r1 >= r0) goto L21
            java.lang.Object r0 = r3.get(r1)
            com.google.crypto.tink.shaded.protobuf.h r0 = (com.google.crypto.tink.shaded.protobuf.AbstractC4857h) r0
            int r0 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.i1(r0)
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
            int r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r1)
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
            boolean r2 = r4 instanceof com.google.crypto.tink.shaded.protobuf.C4872x
            if (r2 == 0) goto L21
            com.google.crypto.tink.shaded.protobuf.x r4 = (com.google.crypto.tink.shaded.protobuf.C4872x) r4
            r2 = r1
        Lf:
            if (r1 >= r0) goto L20
            r4.f(r1)
            int[] r3 = r4.f55536b
            r3 = r3[r1]
            int r3 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.m1(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto Lf
        L20:
            return r2
        L21:
            r2 = r1
        L22:
            if (r1 >= r0) goto L36
            java.lang.Object r3 = r4.get(r1)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            int r3 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.m1(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L22
        L36:
            return r2
    }

    public static int d(int r0, java.util.List r1) {
            int r1 = r1.size()
            if (r1 != 0) goto L8
            r0 = 0
            return r0
        L8:
            int r0 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.j1(r0)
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
            int r0 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.k1(r0)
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
            int r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r1)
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
            boolean r2 = r4 instanceof com.google.crypto.tink.shaded.protobuf.C4872x
            if (r2 == 0) goto L21
            com.google.crypto.tink.shaded.protobuf.x r4 = (com.google.crypto.tink.shaded.protobuf.C4872x) r4
            r2 = r1
        Lf:
            if (r1 >= r0) goto L20
            r4.f(r1)
            int[] r3 = r4.f55536b
            r3 = r3[r1]
            int r3 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.m1(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto Lf
        L20:
            return r2
        L21:
            r2 = r1
        L22:
            if (r1 >= r0) goto L36
            java.lang.Object r3 = r4.get(r1)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            int r3 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.m1(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L22
        L36:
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
            int r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r1)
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
            boolean r2 = r5 instanceof com.google.crypto.tink.shaded.protobuf.G
            if (r2 == 0) goto L21
            com.google.crypto.tink.shaded.protobuf.G r5 = (com.google.crypto.tink.shaded.protobuf.G) r5
            r2 = r1
        Lf:
            if (r1 >= r0) goto L20
            r5.f(r1)
            long[] r3 = r5.f55384b
            r3 = r3[r1]
            int r3 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.u1(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto Lf
        L20:
            return r2
        L21:
            r2 = r1
        L22:
            if (r1 >= r0) goto L36
            java.lang.Object r3 = r5.get(r1)
            java.lang.Long r3 = (java.lang.Long) r3
            long r3 = r3.longValue()
            int r3 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.u1(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L22
        L36:
            return r2
    }

    public static int l(int r2, java.lang.Object r3, com.google.crypto.tink.shaded.protobuf.f0 r4) {
            boolean r0 = r3 instanceof com.google.crypto.tink.shaded.protobuf.C
            if (r0 == 0) goto L10
            com.google.crypto.tink.shaded.protobuf.C r3 = (com.google.crypto.tink.shaded.protobuf.C) r3
            int r2 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r2)
            int r3 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.n1(r3)
            int r3 = r3 + r2
            return r3
        L10:
            com.google.crypto.tink.shaded.protobuf.P r3 = (com.google.crypto.tink.shaded.protobuf.P) r3
            int r2 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r2)
            com.google.crypto.tink.shaded.protobuf.a r3 = (com.google.crypto.tink.shaded.protobuf.AbstractC4850a) r3
            int r0 = r3.d()
            r1 = -1
            if (r0 != r1) goto L26
            int r0 = r4.i(r3)
            r3.g(r0)
        L26:
            int r3 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.t1(r0)
            int r3 = r3 + r0
            int r3 = r3 + r2
            return r3
    }

    public static int m(int r5, java.util.List<?> r6, com.google.crypto.tink.shaded.protobuf.f0 r7) {
            int r0 = r6.size()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            int r5 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r5)
            int r5 = r5 * r0
        Ld:
            if (r1 >= r0) goto L3b
            java.lang.Object r2 = r6.get(r1)
            boolean r3 = r2 instanceof com.google.crypto.tink.shaded.protobuf.C
            if (r3 == 0) goto L20
            com.google.crypto.tink.shaded.protobuf.C r2 = (com.google.crypto.tink.shaded.protobuf.C) r2
            int r2 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.n1(r2)
        L1d:
            int r2 = r2 + r5
            r5 = r2
            goto L38
        L20:
            com.google.crypto.tink.shaded.protobuf.P r2 = (com.google.crypto.tink.shaded.protobuf.P) r2
            com.google.crypto.tink.shaded.protobuf.a r2 = (com.google.crypto.tink.shaded.protobuf.AbstractC4850a) r2
            int r3 = r2.d()
            r4 = -1
            if (r3 != r4) goto L32
            int r3 = r7.i(r2)
            r2.g(r3)
        L32:
            int r2 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.t1(r3)
            int r2 = r2 + r3
            goto L1d
        L38:
            int r1 = r1 + 1
            goto Ld
        L3b:
            return r5
    }

    public static int n(int r1, java.util.List r2) {
            int r0 = r2.size()
            if (r0 != 0) goto L8
            r1 = 0
            return r1
        L8:
            int r2 = o(r2)
            int r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r1)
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
            boolean r2 = r5 instanceof com.google.crypto.tink.shaded.protobuf.C4872x
            if (r2 == 0) goto L26
            com.google.crypto.tink.shaded.protobuf.x r5 = (com.google.crypto.tink.shaded.protobuf.C4872x) r5
            r2 = r1
        Lf:
            if (r1 >= r0) goto L25
            r5.f(r1)
            int[] r3 = r5.f55536b
            r3 = r3[r1]
            int r4 = r3 << 1
            int r3 = r3 >> 31
            r3 = r3 ^ r4
            int r3 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.t1(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto Lf
        L25:
            return r2
        L26:
            r2 = r1
        L27:
            if (r1 >= r0) goto L40
            java.lang.Object r3 = r5.get(r1)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            int r4 = r3 << 1
            int r3 = r3 >> 31
            r3 = r3 ^ r4
            int r3 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.t1(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L27
        L40:
            return r2
    }

    public static int p(int r1, java.util.List r2) {
            int r0 = r2.size()
            if (r0 != 0) goto L8
            r1 = 0
            return r1
        L8:
            int r2 = q(r2)
            int r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r1)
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
            boolean r2 = r9 instanceof com.google.crypto.tink.shaded.protobuf.G
            r3 = 63
            r4 = 1
            if (r2 == 0) goto L28
            com.google.crypto.tink.shaded.protobuf.G r9 = (com.google.crypto.tink.shaded.protobuf.G) r9
            r2 = r1
        L12:
            if (r1 >= r0) goto L27
            r9.f(r1)
            long[] r5 = r9.f55384b
            r5 = r5[r1]
            long r7 = r5 << r4
            long r5 = r5 >> r3
            long r5 = r5 ^ r7
            int r5 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.u1(r5)
            int r2 = r2 + r5
            int r1 = r1 + 1
            goto L12
        L27:
            return r2
        L28:
            r2 = r1
        L29:
            if (r1 >= r0) goto L41
            java.lang.Object r5 = r9.get(r1)
            java.lang.Long r5 = (java.lang.Long) r5
            long r5 = r5.longValue()
            long r7 = r5 << r4
            long r5 = r5 >> r3
            long r5 = r5 ^ r7
            int r5 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.u1(r5)
            int r2 = r2 + r5
            int r1 = r1 + 1
            goto L29
        L41:
            return r2
    }

    public static int r(int r4, java.util.List<?> r5) {
            int r0 = r5.size()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            int r4 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r4)
            int r4 = r4 * r0
            boolean r2 = r5 instanceof com.google.crypto.tink.shaded.protobuf.E
            if (r2 == 0) goto L31
            com.google.crypto.tink.shaded.protobuf.E r5 = (com.google.crypto.tink.shaded.protobuf.E) r5
        L13:
            if (r1 >= r0) goto L30
            java.lang.Object r2 = r5.C(r1)
            boolean r3 = r2 instanceof com.google.crypto.tink.shaded.protobuf.AbstractC4857h
            if (r3 == 0) goto L26
            com.google.crypto.tink.shaded.protobuf.h r2 = (com.google.crypto.tink.shaded.protobuf.AbstractC4857h) r2
            int r2 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.i1(r2)
        L23:
            int r2 = r2 + r4
            r4 = r2
            goto L2d
        L26:
            java.lang.String r2 = (java.lang.String) r2
            int r2 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.o1(r2)
            goto L23
        L2d:
            int r1 = r1 + 1
            goto L13
        L30:
            return r4
        L31:
            if (r1 >= r0) goto L4e
            java.lang.Object r2 = r5.get(r1)
            boolean r3 = r2 instanceof com.google.crypto.tink.shaded.protobuf.AbstractC4857h
            if (r3 == 0) goto L44
            com.google.crypto.tink.shaded.protobuf.h r2 = (com.google.crypto.tink.shaded.protobuf.AbstractC4857h) r2
            int r2 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.i1(r2)
        L41:
            int r2 = r2 + r4
            r4 = r2
            goto L4b
        L44:
            java.lang.String r2 = (java.lang.String) r2
            int r2 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.o1(r2)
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
            int r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r1)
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
            boolean r2 = r4 instanceof com.google.crypto.tink.shaded.protobuf.C4872x
            if (r2 == 0) goto L21
            com.google.crypto.tink.shaded.protobuf.x r4 = (com.google.crypto.tink.shaded.protobuf.C4872x) r4
            r2 = r1
        Lf:
            if (r1 >= r0) goto L20
            r4.f(r1)
            int[] r3 = r4.f55536b
            r3 = r3[r1]
            int r3 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.t1(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto Lf
        L20:
            return r2
        L21:
            r2 = r1
        L22:
            if (r1 >= r0) goto L36
            java.lang.Object r3 = r4.get(r1)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            int r3 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.t1(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L22
        L36:
            return r2
    }

    public static int u(int r1, java.util.List r2) {
            int r0 = r2.size()
            if (r0 != 0) goto L8
            r1 = 0
            return r1
        L8:
            int r2 = v(r2)
            int r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r1)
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
            boolean r2 = r5 instanceof com.google.crypto.tink.shaded.protobuf.G
            if (r2 == 0) goto L21
            com.google.crypto.tink.shaded.protobuf.G r5 = (com.google.crypto.tink.shaded.protobuf.G) r5
            r2 = r1
        Lf:
            if (r1 >= r0) goto L20
            r5.f(r1)
            long[] r3 = r5.f55384b
            r3 = r3[r1]
            int r3 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.u1(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto Lf
        L20:
            return r2
        L21:
            r2 = r1
        L22:
            if (r1 >= r0) goto L36
            java.lang.Object r3 = r5.get(r1)
            java.lang.Long r3 = (java.lang.Long) r3
            long r3 = r3.longValue()
            int r3 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.u1(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L22
        L36:
            return r2
    }

    public static <UT, UB> UB w(int r6, java.util.List<java.lang.Integer> r7, com.google.crypto.tink.shaded.protobuf.C4873y.c r8, UB r9, com.google.crypto.tink.shaded.protobuf.l0<UT, UB> r10) {
            if (r8 != 0) goto L3
            return r9
        L3:
            boolean r0 = r7 instanceof java.util.RandomAccess
            if (r0 == 0) goto L38
            int r0 = r7.size()
            r1 = 0
            r2 = r1
        Ld:
            if (r1 >= r0) goto L2e
            java.lang.Object r3 = r7.get(r1)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r4 = r3.intValue()
            boolean r5 = r8.a()
            if (r5 == 0) goto L27
            if (r1 == r2) goto L24
            r7.set(r2, r3)
        L24:
            int r2 = r2 + 1
            goto L2b
        L27:
            java.lang.Object r9 = A(r6, r4, r9, r10)
        L2b:
            int r1 = r1 + 1
            goto Ld
        L2e:
            if (r2 == r0) goto L37
            java.util.List r6 = r7.subList(r2, r0)
            r6.clear()
        L37:
            return r9
        L38:
            java.util.Iterator r7 = r7.iterator()
        L3c:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L5a
            java.lang.Object r0 = r7.next()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            boolean r1 = r8.a()
            if (r1 != 0) goto L3c
            java.lang.Object r9 = A(r6, r0, r9, r10)
            r7.remove()
            goto L3c
        L5a:
            return r9
    }

    public static com.google.crypto.tink.shaded.protobuf.l0<?, ?> x(boolean r3) {
            r0 = 0
            java.lang.String r1 = "com.google.crypto.tink.shaded.protobuf.UnknownFieldSetSchema"
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: java.lang.Throwable -> L8
            goto L9
        L8:
            r1 = r0
        L9:
            if (r1 != 0) goto Lc
            goto L25
        Lc:
            java.lang.Class r2 = java.lang.Boolean.TYPE     // Catch: java.lang.Throwable -> L25
            java.lang.Class[] r2 = new java.lang.Class[]{r2}     // Catch: java.lang.Throwable -> L25
            java.lang.reflect.Constructor r1 = r1.getConstructor(r2)     // Catch: java.lang.Throwable -> L25
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)     // Catch: java.lang.Throwable -> L25
            java.lang.Object[] r3 = new java.lang.Object[]{r3}     // Catch: java.lang.Throwable -> L25
            java.lang.Object r3 = r1.newInstance(r3)     // Catch: java.lang.Throwable -> L25
            com.google.crypto.tink.shaded.protobuf.l0 r3 = (com.google.crypto.tink.shaded.protobuf.l0) r3     // Catch: java.lang.Throwable -> L25
            return r3
        L25:
            return r0
    }

    public static void y(com.google.crypto.tink.shaded.protobuf.AbstractC4865p r1, com.google.crypto.tink.shaded.protobuf.AbstractC4871w r2, com.google.crypto.tink.shaded.protobuf.AbstractC4871w r3) {
            com.google.crypto.tink.shaded.protobuf.s r3 = r1.c(r3)
            com.google.crypto.tink.shaded.protobuf.h0 r0 = r3.f55522a
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L40
            com.google.crypto.tink.shaded.protobuf.s r1 = r1.d(r2)
            r1.getClass()
            com.google.crypto.tink.shaded.protobuf.h0 r2 = r3.f55522a
            java.util.List<com.google.crypto.tink.shaded.protobuf.i0<K, V>$d> r3 = r2.f55460b
            int r3 = r3.size()
            r0 = 0
            if (r3 > 0) goto L37
            java.lang.Iterable r2 = r2.d()
            java.util.Iterator r2 = r2.iterator()
            boolean r3 = r2.hasNext()
            if (r3 != 0) goto L2d
            goto L40
        L2d:
            java.lang.Object r2 = r2.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            r1.g(r2)
            throw r0
        L37:
            r3 = 0
            java.util.Map$Entry r2 = r2.c(r3)
            r1.g(r2)
            throw r0
        L40:
            return
    }

    public static boolean z(java.lang.Object r0, java.lang.Object r1) {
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
}
