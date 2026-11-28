package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Gj.r f54041a = null;

    static {
            int r0 = com.google.android.gms.internal.play_billing.M0.f53976a
            Gj.r r0 = new Gj.r
            r1 = 7
            r0.<init>(r1)
            com.google.android.gms.internal.play_billing.U1.f54041a = r0
            return
    }

    public static void a(int r3, java.util.List r4, com.google.android.gms.internal.play_billing.Y0 r5, boolean r6) throws java.io.IOException {
            if (r4 == 0) goto Lb4
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto Lb4
            boolean r0 = r4 instanceof com.google.android.gms.internal.play_billing.C4806q1
            com.google.android.gms.internal.play_billing.W0 r5 = r5.f54059a
            r1 = 2
            r2 = 0
            if (r0 == 0) goto L57
            com.google.android.gms.internal.play_billing.q1 r4 = (com.google.android.gms.internal.play_billing.C4806q1) r4
            if (r6 == 0) goto L44
            r5.q(r3, r1)
            r3 = r2
            r6 = r3
        L19:
            int r0 = r4.f54161c
            if (r3 >= r0) goto L2e
            int r0 = r4.d(r3)
            int r1 = r0 + r0
            int r0 = r0 >> 31
            r0 = r0 ^ r1
            int r0 = com.google.android.gms.internal.play_billing.W0.v(r0)
            int r6 = r6 + r0
            int r3 = r3 + 1
            goto L19
        L2e:
            r5.s(r6)
        L31:
            int r3 = r4.f54161c
            if (r2 >= r3) goto Lb4
            int r3 = r4.d(r2)
            int r6 = r3 + r3
            int r3 = r3 >> 31
            r3 = r3 ^ r6
            r5.s(r3)
            int r2 = r2 + 1
            goto L31
        L44:
            int r6 = r4.f54161c
            if (r2 >= r6) goto Lb4
            int r6 = r4.d(r2)
            int r0 = r6 + r6
            int r6 = r6 >> 31
            r6 = r6 ^ r0
            r5.r(r3, r6)
            int r2 = r2 + 1
            goto L44
        L57:
            if (r6 == 0) goto L99
            r5.q(r3, r1)
            r3 = r2
            r6 = r3
        L5e:
            int r0 = r4.size()
            if (r3 >= r0) goto L7b
            java.lang.Object r0 = r4.get(r3)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r1 = r0 + r0
            int r0 = r0 >> 31
            r0 = r0 ^ r1
            int r0 = com.google.android.gms.internal.play_billing.W0.v(r0)
            int r6 = r6 + r0
            int r3 = r3 + 1
            goto L5e
        L7b:
            r5.s(r6)
        L7e:
            int r3 = r4.size()
            if (r2 >= r3) goto Lb4
            java.lang.Object r3 = r4.get(r2)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            int r6 = r3 + r3
            int r3 = r3 >> 31
            r3 = r3 ^ r6
            r5.s(r3)
            int r2 = r2 + 1
            goto L7e
        L99:
            int r6 = r4.size()
            if (r2 >= r6) goto Lb4
            java.lang.Object r6 = r4.get(r2)
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            int r0 = r6 + r6
            int r6 = r6 >> 31
            r6 = r6 ^ r0
            r5.r(r3, r6)
            int r2 = r2 + 1
            goto L99
        Lb4:
            return
    }

    public static void b(int r6, java.util.List r7, com.google.android.gms.internal.play_billing.Y0 r8, boolean r9) throws java.io.IOException {
            if (r7 == 0) goto Lb0
            boolean r0 = r7.isEmpty()
            if (r0 != 0) goto Lb0
            boolean r0 = r7 instanceof com.google.android.gms.internal.play_billing.G1
            com.google.android.gms.internal.play_billing.W0 r8 = r8.f54059a
            r1 = 2
            r2 = 63
            r3 = 0
            if (r0 == 0) goto L56
            com.google.android.gms.internal.play_billing.G1 r7 = (com.google.android.gms.internal.play_billing.G1) r7
            if (r9 == 0) goto L44
            r8.q(r6, r1)
            r6 = r3
            r9 = r6
        L1b:
            int r0 = r7.f53956c
            if (r6 >= r0) goto L2f
            long r0 = r7.d(r6)
            long r4 = r0 + r0
            long r0 = r0 >> r2
            long r0 = r0 ^ r4
            int r0 = com.google.android.gms.internal.play_billing.W0.w(r0)
            int r9 = r9 + r0
            int r6 = r6 + 1
            goto L1b
        L2f:
            r8.s(r9)
        L32:
            int r6 = r7.f53956c
            if (r3 >= r6) goto Lb0
            long r0 = r7.d(r3)
            long r4 = r0 + r0
            long r0 = r0 >> r2
            long r0 = r0 ^ r4
            r8.u(r0)
            int r3 = r3 + 1
            goto L32
        L44:
            int r9 = r7.f53956c
            if (r3 >= r9) goto Lb0
            long r0 = r7.d(r3)
            long r4 = r0 + r0
            long r0 = r0 >> r2
            long r0 = r0 ^ r4
            r8.t(r6, r0)
            int r3 = r3 + 1
            goto L44
        L56:
            if (r9 == 0) goto L96
            r8.q(r6, r1)
            r6 = r3
            r9 = r6
        L5d:
            int r0 = r7.size()
            if (r6 >= r0) goto L79
            java.lang.Object r0 = r7.get(r6)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            long r4 = r0 + r0
            long r0 = r0 >> r2
            long r0 = r0 ^ r4
            int r0 = com.google.android.gms.internal.play_billing.W0.w(r0)
            int r9 = r9 + r0
            int r6 = r6 + 1
            goto L5d
        L79:
            r8.s(r9)
        L7c:
            int r6 = r7.size()
            if (r3 >= r6) goto Lb0
            java.lang.Object r6 = r7.get(r3)
            java.lang.Long r6 = (java.lang.Long) r6
            long r0 = r6.longValue()
            long r4 = r0 + r0
            long r0 = r0 >> r2
            long r0 = r0 ^ r4
            r8.u(r0)
            int r3 = r3 + 1
            goto L7c
        L96:
            int r9 = r7.size()
            if (r3 >= r9) goto Lb0
            java.lang.Object r9 = r7.get(r3)
            java.lang.Long r9 = (java.lang.Long) r9
            long r0 = r9.longValue()
            long r4 = r0 + r0
            long r0 = r0 >> r2
            long r0 = r0 ^ r4
            r8.t(r6, r0)
            int r3 = r3 + 1
            goto L96
        Lb0:
            return
    }

    public static void c(int r3, java.util.List r4, com.google.android.gms.internal.play_billing.Y0 r5, boolean r6) throws java.io.IOException {
            if (r4 == 0) goto L96
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L96
            boolean r0 = r4 instanceof com.google.android.gms.internal.play_billing.C4806q1
            com.google.android.gms.internal.play_billing.W0 r5 = r5.f54059a
            r1 = 2
            r2 = 0
            if (r0 == 0) goto L48
            com.google.android.gms.internal.play_billing.q1 r4 = (com.google.android.gms.internal.play_billing.C4806q1) r4
            if (r6 == 0) goto L3a
            r5.q(r3, r1)
            r3 = r2
            r6 = r3
        L19:
            int r0 = r4.f54161c
            if (r3 >= r0) goto L29
            int r0 = r4.d(r3)
            int r0 = com.google.android.gms.internal.play_billing.W0.v(r0)
            int r6 = r6 + r0
            int r3 = r3 + 1
            goto L19
        L29:
            r5.s(r6)
        L2c:
            int r3 = r4.f54161c
            if (r2 >= r3) goto L96
            int r3 = r4.d(r2)
            r5.s(r3)
            int r2 = r2 + 1
            goto L2c
        L3a:
            int r6 = r4.f54161c
            if (r2 >= r6) goto L96
            int r6 = r4.d(r2)
            r5.r(r3, r6)
            int r2 = r2 + 1
            goto L3a
        L48:
            if (r6 == 0) goto L80
            r5.q(r3, r1)
            r3 = r2
            r6 = r3
        L4f:
            int r0 = r4.size()
            if (r3 >= r0) goto L67
            java.lang.Object r0 = r4.get(r3)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r0 = com.google.android.gms.internal.play_billing.W0.v(r0)
            int r6 = r6 + r0
            int r3 = r3 + 1
            goto L4f
        L67:
            r5.s(r6)
        L6a:
            int r3 = r4.size()
            if (r2 >= r3) goto L96
            java.lang.Object r3 = r4.get(r2)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r5.s(r3)
            int r2 = r2 + 1
            goto L6a
        L80:
            int r6 = r4.size()
            if (r2 >= r6) goto L96
            java.lang.Object r6 = r4.get(r2)
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            r5.r(r3, r6)
            int r2 = r2 + 1
            goto L80
        L96:
            return
    }

    public static void d(int r3, java.util.List r4, com.google.android.gms.internal.play_billing.Y0 r5, boolean r6) throws java.io.IOException {
            if (r4 == 0) goto L96
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L96
            boolean r0 = r4 instanceof com.google.android.gms.internal.play_billing.G1
            com.google.android.gms.internal.play_billing.W0 r5 = r5.f54059a
            r1 = 2
            r2 = 0
            if (r0 == 0) goto L48
            com.google.android.gms.internal.play_billing.G1 r4 = (com.google.android.gms.internal.play_billing.G1) r4
            if (r6 == 0) goto L3a
            r5.q(r3, r1)
            r3 = r2
            r6 = r3
        L19:
            int r0 = r4.f53956c
            if (r3 >= r0) goto L29
            long r0 = r4.d(r3)
            int r0 = com.google.android.gms.internal.play_billing.W0.w(r0)
            int r6 = r6 + r0
            int r3 = r3 + 1
            goto L19
        L29:
            r5.s(r6)
        L2c:
            int r3 = r4.f53956c
            if (r2 >= r3) goto L96
            long r0 = r4.d(r2)
            r5.u(r0)
            int r2 = r2 + 1
            goto L2c
        L3a:
            int r6 = r4.f53956c
            if (r2 >= r6) goto L96
            long r0 = r4.d(r2)
            r5.t(r3, r0)
            int r2 = r2 + 1
            goto L3a
        L48:
            if (r6 == 0) goto L80
            r5.q(r3, r1)
            r3 = r2
            r6 = r3
        L4f:
            int r0 = r4.size()
            if (r3 >= r0) goto L67
            java.lang.Object r0 = r4.get(r3)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            int r0 = com.google.android.gms.internal.play_billing.W0.w(r0)
            int r6 = r6 + r0
            int r3 = r3 + 1
            goto L4f
        L67:
            r5.s(r6)
        L6a:
            int r3 = r4.size()
            if (r2 >= r3) goto L96
            java.lang.Object r3 = r4.get(r2)
            java.lang.Long r3 = (java.lang.Long) r3
            long r0 = r3.longValue()
            r5.u(r0)
            int r2 = r2 + 1
            goto L6a
        L80:
            int r6 = r4.size()
            if (r2 >= r6) goto L96
            java.lang.Object r6 = r4.get(r2)
            java.lang.Long r6 = (java.lang.Long) r6
            long r0 = r6.longValue()
            r5.t(r3, r0)
            int r2 = r2 + 1
            goto L80
        L96:
            return
    }

    public static boolean e(java.lang.Object r2, java.lang.Object r3) {
            r0 = 1
            if (r2 == r3) goto Le
            r1 = 0
            if (r2 == 0) goto Ld
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto Ld
            return r0
        Ld:
            return r1
        Le:
            return r0
    }

    public static int f(java.util.List r5) {
            int r0 = r5.size()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            boolean r2 = r5 instanceof com.google.android.gms.internal.play_billing.C4806q1
            if (r2 == 0) goto L1f
            com.google.android.gms.internal.play_billing.q1 r5 = (com.google.android.gms.internal.play_billing.C4806q1) r5
            r2 = r1
        Lf:
            if (r1 >= r0) goto L1e
            int r3 = r5.d(r1)
            long r3 = (long) r3
            int r3 = com.google.android.gms.internal.play_billing.W0.w(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto Lf
        L1e:
            return r2
        L1f:
            r2 = r1
        L20:
            if (r1 >= r0) goto L35
            java.lang.Object r3 = r5.get(r1)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            long r3 = (long) r3
            int r3 = com.google.android.gms.internal.play_billing.W0.w(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L20
        L35:
            return r2
    }

    public static int g(int r0, java.util.List r1) {
            int r1 = r1.size()
            if (r1 != 0) goto L8
            r0 = 0
            return r0
        L8:
            int r0 = r0 << 3
            int r0 = com.google.android.gms.internal.play_billing.W0.v(r0)
            int r0 = r0 + 4
            int r0 = r0 * r1
            return r0
    }

    public static int h(int r0, java.util.List r1) {
            int r1 = r1.size()
            if (r1 != 0) goto L8
            r0 = 0
            return r0
        L8:
            int r0 = r0 << 3
            int r0 = com.google.android.gms.internal.play_billing.W0.v(r0)
            int r0 = r0 + 8
            int r0 = r0 * r1
            return r0
    }

    public static int i(java.util.List r5) {
            int r0 = r5.size()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            boolean r2 = r5 instanceof com.google.android.gms.internal.play_billing.C4806q1
            if (r2 == 0) goto L1f
            com.google.android.gms.internal.play_billing.q1 r5 = (com.google.android.gms.internal.play_billing.C4806q1) r5
            r2 = r1
        Lf:
            if (r1 >= r0) goto L1e
            int r3 = r5.d(r1)
            long r3 = (long) r3
            int r3 = com.google.android.gms.internal.play_billing.W0.w(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto Lf
        L1e:
            return r2
        L1f:
            r2 = r1
        L20:
            if (r1 >= r0) goto L35
            java.lang.Object r3 = r5.get(r1)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            long r3 = (long) r3
            int r3 = com.google.android.gms.internal.play_billing.W0.w(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L20
        L35:
            return r2
    }

    public static int j(java.util.List r5) {
            int r0 = r5.size()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            boolean r2 = r5 instanceof com.google.android.gms.internal.play_billing.G1
            if (r2 == 0) goto L1e
            com.google.android.gms.internal.play_billing.G1 r5 = (com.google.android.gms.internal.play_billing.G1) r5
            r2 = r1
        Lf:
            if (r1 >= r0) goto L1d
            long r3 = r5.d(r1)
            int r3 = com.google.android.gms.internal.play_billing.W0.w(r3)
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
            int r3 = com.google.android.gms.internal.play_billing.W0.w(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L1f
        L33:
            return r2
    }

    public static int k(java.util.List r5) {
            int r0 = r5.size()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            boolean r2 = r5 instanceof com.google.android.gms.internal.play_billing.C4806q1
            if (r2 == 0) goto L23
            com.google.android.gms.internal.play_billing.q1 r5 = (com.google.android.gms.internal.play_billing.C4806q1) r5
            r2 = r1
        Lf:
            if (r1 >= r0) goto L22
            int r3 = r5.d(r1)
            int r4 = r3 + r3
            int r3 = r3 >> 31
            r3 = r3 ^ r4
            int r3 = com.google.android.gms.internal.play_billing.W0.v(r3)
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
            int r4 = r3 + r3
            int r3 = r3 >> 31
            r3 = r3 ^ r4
            int r3 = com.google.android.gms.internal.play_billing.W0.v(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L24
        L3d:
            return r2
    }

    public static int l(java.util.List r8) {
            int r0 = r8.size()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            boolean r2 = r8 instanceof com.google.android.gms.internal.play_billing.G1
            r3 = 63
            if (r2 == 0) goto L24
            com.google.android.gms.internal.play_billing.G1 r8 = (com.google.android.gms.internal.play_billing.G1) r8
            r2 = r1
        L11:
            if (r1 >= r0) goto L23
            long r4 = r8.d(r1)
            long r6 = r4 + r4
            long r4 = r4 >> r3
            long r4 = r4 ^ r6
            int r4 = com.google.android.gms.internal.play_billing.W0.w(r4)
            int r2 = r2 + r4
            int r1 = r1 + 1
            goto L11
        L23:
            return r2
        L24:
            r2 = r1
        L25:
            if (r1 >= r0) goto L3d
            java.lang.Object r4 = r8.get(r1)
            java.lang.Long r4 = (java.lang.Long) r4
            long r4 = r4.longValue()
            long r6 = r4 + r4
            long r4 = r4 >> r3
            long r4 = r4 ^ r6
            int r4 = com.google.android.gms.internal.play_billing.W0.w(r4)
            int r2 = r2 + r4
            int r1 = r1 + 1
            goto L25
        L3d:
            return r2
    }

    public static int m(java.util.List r4) {
            int r0 = r4.size()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            boolean r2 = r4 instanceof com.google.android.gms.internal.play_billing.C4806q1
            if (r2 == 0) goto L1e
            com.google.android.gms.internal.play_billing.q1 r4 = (com.google.android.gms.internal.play_billing.C4806q1) r4
            r2 = r1
        Lf:
            if (r1 >= r0) goto L1d
            int r3 = r4.d(r1)
            int r3 = com.google.android.gms.internal.play_billing.W0.v(r3)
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
            int r3 = com.google.android.gms.internal.play_billing.W0.v(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L1f
        L33:
            return r2
    }

    public static int n(java.util.List r5) {
            int r0 = r5.size()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            boolean r2 = r5 instanceof com.google.android.gms.internal.play_billing.G1
            if (r2 == 0) goto L1e
            com.google.android.gms.internal.play_billing.G1 r5 = (com.google.android.gms.internal.play_billing.G1) r5
            r2 = r1
        Lf:
            if (r1 >= r0) goto L1d
            long r3 = r5.d(r1)
            int r3 = com.google.android.gms.internal.play_billing.W0.w(r3)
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
            int r3 = com.google.android.gms.internal.play_billing.W0.w(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L1f
        L33:
            return r2
    }

    public static void o(java.lang.Object r7, java.lang.Object r8) {
            com.google.android.gms.internal.play_billing.p1 r7 = (com.google.android.gms.internal.play_billing.AbstractC4802p1) r7
            com.google.android.gms.internal.play_billing.f2 r0 = r7.zzc
            com.google.android.gms.internal.play_billing.p1 r8 = (com.google.android.gms.internal.play_billing.AbstractC4802p1) r8
            com.google.android.gms.internal.play_billing.f2 r8 = r8.zzc
            com.google.android.gms.internal.play_billing.f2 r1 = com.google.android.gms.internal.play_billing.C4763f2.f54101f
            boolean r2 = r1.equals(r8)
            if (r2 != 0) goto L76
            boolean r2 = r1.equals(r0)
            r3 = 0
            if (r2 == 0) goto L41
            int r1 = r0.f54102a
            int r2 = r8.f54102a
            int r1 = r1 + r2
            int[] r2 = r0.f54103b
            int[] r2 = java.util.Arrays.copyOf(r2, r1)
            int[] r4 = r8.f54103b
            int r5 = r0.f54102a
            int r6 = r8.f54102a
            java.lang.System.arraycopy(r4, r3, r2, r5, r6)
            java.lang.Object[] r4 = r0.f54104c
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r4, r1)
            java.lang.Object[] r5 = r8.f54104c
            int r0 = r0.f54102a
            int r8 = r8.f54102a
            java.lang.System.arraycopy(r5, r3, r4, r0, r8)
            com.google.android.gms.internal.play_billing.f2 r0 = new com.google.android.gms.internal.play_billing.f2
            r8 = 1
            r0.<init>(r1, r2, r4, r8)
            goto L76
        L41:
            r0.getClass()
            boolean r1 = r8.equals(r1)
            if (r1 == 0) goto L4b
            goto L76
        L4b:
            boolean r1 = r0.f54106e
            if (r1 == 0) goto L70
            int r1 = r0.f54102a
            int r2 = r8.f54102a
            int r1 = r1 + r2
            r0.e(r1)
            int[] r2 = r8.f54103b
            int[] r4 = r0.f54103b
            int r5 = r0.f54102a
            int r6 = r8.f54102a
            java.lang.System.arraycopy(r2, r3, r4, r5, r6)
            java.lang.Object[] r2 = r8.f54104c
            java.lang.Object[] r4 = r0.f54104c
            int r5 = r0.f54102a
            int r8 = r8.f54102a
            java.lang.System.arraycopy(r2, r3, r4, r5, r8)
            r0.f54102a = r1
            goto L76
        L70:
            java.lang.UnsupportedOperationException r7 = new java.lang.UnsupportedOperationException
            r7.<init>()
            throw r7
        L76:
            r7.zzc = r0
            return
    }

    public static void p(int r3, java.util.List r4, com.google.android.gms.internal.play_billing.Y0 r5, boolean r6) throws java.io.IOException {
            if (r4 == 0) goto L98
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L98
            boolean r0 = r4 instanceof com.google.android.gms.internal.play_billing.P0
            com.google.android.gms.internal.play_billing.W0 r5 = r5.f54059a
            r1 = 2
            r2 = 0
            if (r0 == 0) goto L4e
            com.google.android.gms.internal.play_billing.P0 r4 = (com.google.android.gms.internal.play_billing.P0) r4
            if (r6 == 0) goto L3d
            r5.q(r3, r1)
            r3 = r2
            r6 = r3
        L19:
            int r0 = r4.f54010c
            if (r3 >= r0) goto L29
            r4.e(r3)
            boolean[] r0 = r4.f54009b
            boolean r0 = r0[r3]
            int r6 = r6 + 1
            int r3 = r3 + 1
            goto L19
        L29:
            r5.s(r6)
        L2c:
            int r3 = r4.f54010c
            if (r2 >= r3) goto L98
            r4.e(r2)
            boolean[] r3 = r4.f54009b
            boolean r3 = r3[r2]
            r5.c(r3)
            int r2 = r2 + 1
            goto L2c
        L3d:
            int r6 = r4.f54010c
            if (r2 >= r6) goto L98
            r4.e(r2)
            boolean[] r6 = r4.f54009b
            boolean r6 = r6[r2]
            r5.e(r3, r6)
            int r2 = r2 + 1
            goto L3d
        L4e:
            if (r6 == 0) goto L82
            r5.q(r3, r1)
            r3 = r2
            r6 = r3
        L55:
            int r0 = r4.size()
            if (r3 >= r0) goto L69
            java.lang.Object r0 = r4.get(r3)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            r0.getClass()
            int r6 = r6 + 1
            int r3 = r3 + 1
            goto L55
        L69:
            r5.s(r6)
        L6c:
            int r3 = r4.size()
            if (r2 >= r3) goto L98
            java.lang.Object r3 = r4.get(r2)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            r5.c(r3)
            int r2 = r2 + 1
            goto L6c
        L82:
            int r6 = r4.size()
            if (r2 >= r6) goto L98
            java.lang.Object r6 = r4.get(r2)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            r5.e(r3, r6)
            int r2 = r2 + 1
            goto L82
        L98:
            return
    }

    public static void q(int r3, java.util.List r4, com.google.android.gms.internal.play_billing.Y0 r5, boolean r6) throws java.io.IOException {
            if (r4 == 0) goto La8
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto La8
            boolean r0 = r4 instanceof com.google.android.gms.internal.play_billing.Z0
            com.google.android.gms.internal.play_billing.W0 r5 = r5.f54059a
            r1 = 2
            r2 = 0
            if (r0 == 0) goto L56
            com.google.android.gms.internal.play_billing.Z0 r4 = (com.google.android.gms.internal.play_billing.Z0) r4
            if (r6 == 0) goto L41
            r5.q(r3, r1)
            r3 = r2
            r6 = r3
        L19:
            int r0 = r4.f54063c
            if (r3 >= r0) goto L29
            r4.e(r3)
            double[] r0 = r4.f54062b
            r0 = r0[r3]
            int r6 = r6 + 8
            int r3 = r3 + 1
            goto L19
        L29:
            r5.s(r6)
        L2c:
            int r3 = r4.f54063c
            if (r2 >= r3) goto La8
            r4.e(r2)
            double[] r3 = r4.f54062b
            r0 = r3[r2]
            long r0 = java.lang.Double.doubleToRawLongBits(r0)
            r5.k(r0)
            int r2 = r2 + 1
            goto L2c
        L41:
            int r6 = r4.f54063c
            if (r2 >= r6) goto La8
            r4.e(r2)
            double[] r6 = r4.f54062b
            r0 = r6[r2]
            long r0 = java.lang.Double.doubleToRawLongBits(r0)
            r5.j(r3, r0)
            int r2 = r2 + 1
            goto L41
        L56:
            if (r6 == 0) goto L8e
            r5.q(r3, r1)
            r3 = r2
            r6 = r3
        L5d:
            int r0 = r4.size()
            if (r3 >= r0) goto L71
            java.lang.Object r0 = r4.get(r3)
            java.lang.Double r0 = (java.lang.Double) r0
            r0.getClass()
            int r6 = r6 + 8
            int r3 = r3 + 1
            goto L5d
        L71:
            r5.s(r6)
        L74:
            int r3 = r4.size()
            if (r2 >= r3) goto La8
            java.lang.Object r3 = r4.get(r2)
            java.lang.Double r3 = (java.lang.Double) r3
            double r0 = r3.doubleValue()
            long r0 = java.lang.Double.doubleToRawLongBits(r0)
            r5.k(r0)
            int r2 = r2 + 1
            goto L74
        L8e:
            int r6 = r4.size()
            if (r2 >= r6) goto La8
            java.lang.Object r6 = r4.get(r2)
            java.lang.Double r6 = (java.lang.Double) r6
            double r0 = r6.doubleValue()
            long r0 = java.lang.Double.doubleToRawLongBits(r0)
            r5.j(r3, r0)
            int r2 = r2 + 1
            goto L8e
        La8:
            return
    }

    public static void r(int r3, java.util.List r4, com.google.android.gms.internal.play_billing.Y0 r5, boolean r6) throws java.io.IOException {
            if (r4 == 0) goto L98
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L98
            boolean r0 = r4 instanceof com.google.android.gms.internal.play_billing.C4806q1
            com.google.android.gms.internal.play_billing.W0 r5 = r5.f54059a
            r1 = 2
            r2 = 0
            if (r0 == 0) goto L49
            com.google.android.gms.internal.play_billing.q1 r4 = (com.google.android.gms.internal.play_billing.C4806q1) r4
            if (r6 == 0) goto L3b
            r5.q(r3, r1)
            r3 = r2
            r6 = r3
        L19:
            int r0 = r4.f54161c
            if (r3 >= r0) goto L2a
            int r0 = r4.d(r3)
            long r0 = (long) r0
            int r0 = com.google.android.gms.internal.play_billing.W0.w(r0)
            int r6 = r6 + r0
            int r3 = r3 + 1
            goto L19
        L2a:
            r5.s(r6)
        L2d:
            int r3 = r4.f54161c
            if (r2 >= r3) goto L98
            int r3 = r4.d(r2)
            r5.m(r3)
            int r2 = r2 + 1
            goto L2d
        L3b:
            int r6 = r4.f54161c
            if (r2 >= r6) goto L98
            int r6 = r4.d(r2)
            r5.l(r3, r6)
            int r2 = r2 + 1
            goto L3b
        L49:
            if (r6 == 0) goto L82
            r5.q(r3, r1)
            r3 = r2
            r6 = r3
        L50:
            int r0 = r4.size()
            if (r3 >= r0) goto L69
            java.lang.Object r0 = r4.get(r3)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            long r0 = (long) r0
            int r0 = com.google.android.gms.internal.play_billing.W0.w(r0)
            int r6 = r6 + r0
            int r3 = r3 + 1
            goto L50
        L69:
            r5.s(r6)
        L6c:
            int r3 = r4.size()
            if (r2 >= r3) goto L98
            java.lang.Object r3 = r4.get(r2)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r5.m(r3)
            int r2 = r2 + 1
            goto L6c
        L82:
            int r6 = r4.size()
            if (r2 >= r6) goto L98
            java.lang.Object r6 = r4.get(r2)
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            r5.l(r3, r6)
            int r2 = r2 + 1
            goto L82
        L98:
            return
    }

    public static void s(int r3, java.util.List r4, com.google.android.gms.internal.play_billing.Y0 r5, boolean r6) throws java.io.IOException {
            if (r4 == 0) goto L8e
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L8e
            boolean r0 = r4 instanceof com.google.android.gms.internal.play_billing.C4806q1
            com.google.android.gms.internal.play_billing.W0 r5 = r5.f54059a
            r1 = 2
            r2 = 0
            if (r0 == 0) goto L44
            com.google.android.gms.internal.play_billing.q1 r4 = (com.google.android.gms.internal.play_billing.C4806q1) r4
            if (r6 == 0) goto L36
            r5.q(r3, r1)
            r3 = r2
            r6 = r3
        L19:
            int r0 = r4.f54161c
            if (r3 >= r0) goto L25
            r4.d(r3)
            int r6 = r6 + 4
            int r3 = r3 + 1
            goto L19
        L25:
            r5.s(r6)
        L28:
            int r3 = r4.f54161c
            if (r2 >= r3) goto L8e
            int r3 = r4.d(r2)
            r5.i(r3)
            int r2 = r2 + 1
            goto L28
        L36:
            int r6 = r4.f54161c
            if (r2 >= r6) goto L8e
            int r6 = r4.d(r2)
            r5.h(r3, r6)
            int r2 = r2 + 1
            goto L36
        L44:
            if (r6 == 0) goto L78
            r5.q(r3, r1)
            r3 = r2
            r6 = r3
        L4b:
            int r0 = r4.size()
            if (r3 >= r0) goto L5f
            java.lang.Object r0 = r4.get(r3)
            java.lang.Integer r0 = (java.lang.Integer) r0
            r0.getClass()
            int r6 = r6 + 4
            int r3 = r3 + 1
            goto L4b
        L5f:
            r5.s(r6)
        L62:
            int r3 = r4.size()
            if (r2 >= r3) goto L8e
            java.lang.Object r3 = r4.get(r2)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r5.i(r3)
            int r2 = r2 + 1
            goto L62
        L78:
            int r6 = r4.size()
            if (r2 >= r6) goto L8e
            java.lang.Object r6 = r4.get(r2)
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            r5.h(r3, r6)
            int r2 = r2 + 1
            goto L78
        L8e:
            return
    }

    public static void t(int r3, java.util.List r4, com.google.android.gms.internal.play_billing.Y0 r5, boolean r6) throws java.io.IOException {
            if (r4 == 0) goto L8e
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L8e
            boolean r0 = r4 instanceof com.google.android.gms.internal.play_billing.G1
            com.google.android.gms.internal.play_billing.W0 r5 = r5.f54059a
            r1 = 2
            r2 = 0
            if (r0 == 0) goto L44
            com.google.android.gms.internal.play_billing.G1 r4 = (com.google.android.gms.internal.play_billing.G1) r4
            if (r6 == 0) goto L36
            r5.q(r3, r1)
            r3 = r2
            r6 = r3
        L19:
            int r0 = r4.f53956c
            if (r3 >= r0) goto L25
            r4.d(r3)
            int r6 = r6 + 8
            int r3 = r3 + 1
            goto L19
        L25:
            r5.s(r6)
        L28:
            int r3 = r4.f53956c
            if (r2 >= r3) goto L8e
            long r0 = r4.d(r2)
            r5.k(r0)
            int r2 = r2 + 1
            goto L28
        L36:
            int r6 = r4.f53956c
            if (r2 >= r6) goto L8e
            long r0 = r4.d(r2)
            r5.j(r3, r0)
            int r2 = r2 + 1
            goto L36
        L44:
            if (r6 == 0) goto L78
            r5.q(r3, r1)
            r3 = r2
            r6 = r3
        L4b:
            int r0 = r4.size()
            if (r3 >= r0) goto L5f
            java.lang.Object r0 = r4.get(r3)
            java.lang.Long r0 = (java.lang.Long) r0
            r0.getClass()
            int r6 = r6 + 8
            int r3 = r3 + 1
            goto L4b
        L5f:
            r5.s(r6)
        L62:
            int r3 = r4.size()
            if (r2 >= r3) goto L8e
            java.lang.Object r3 = r4.get(r2)
            java.lang.Long r3 = (java.lang.Long) r3
            long r0 = r3.longValue()
            r5.k(r0)
            int r2 = r2 + 1
            goto L62
        L78:
            int r6 = r4.size()
            if (r2 >= r6) goto L8e
            java.lang.Object r6 = r4.get(r2)
            java.lang.Long r6 = (java.lang.Long) r6
            long r0 = r6.longValue()
            r5.j(r3, r0)
            int r2 = r2 + 1
            goto L78
        L8e:
            return
    }

    public static void u(int r3, java.util.List r4, com.google.android.gms.internal.play_billing.Y0 r5, boolean r6) throws java.io.IOException {
            if (r4 == 0) goto La8
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto La8
            boolean r0 = r4 instanceof com.google.android.gms.internal.play_billing.C4778j1
            com.google.android.gms.internal.play_billing.W0 r5 = r5.f54059a
            r1 = 2
            r2 = 0
            if (r0 == 0) goto L56
            com.google.android.gms.internal.play_billing.j1 r4 = (com.google.android.gms.internal.play_billing.C4778j1) r4
            if (r6 == 0) goto L41
            r5.q(r3, r1)
            r3 = r2
            r6 = r3
        L19:
            int r0 = r4.f54117c
            if (r3 >= r0) goto L29
            r4.e(r3)
            float[] r0 = r4.f54116b
            r0 = r0[r3]
            int r6 = r6 + 4
            int r3 = r3 + 1
            goto L19
        L29:
            r5.s(r6)
        L2c:
            int r3 = r4.f54117c
            if (r2 >= r3) goto La8
            r4.e(r2)
            float[] r3 = r4.f54116b
            r3 = r3[r2]
            int r3 = java.lang.Float.floatToRawIntBits(r3)
            r5.i(r3)
            int r2 = r2 + 1
            goto L2c
        L41:
            int r6 = r4.f54117c
            if (r2 >= r6) goto La8
            r4.e(r2)
            float[] r6 = r4.f54116b
            r6 = r6[r2]
            int r6 = java.lang.Float.floatToRawIntBits(r6)
            r5.h(r3, r6)
            int r2 = r2 + 1
            goto L41
        L56:
            if (r6 == 0) goto L8e
            r5.q(r3, r1)
            r3 = r2
            r6 = r3
        L5d:
            int r0 = r4.size()
            if (r3 >= r0) goto L71
            java.lang.Object r0 = r4.get(r3)
            java.lang.Float r0 = (java.lang.Float) r0
            r0.getClass()
            int r6 = r6 + 4
            int r3 = r3 + 1
            goto L5d
        L71:
            r5.s(r6)
        L74:
            int r3 = r4.size()
            if (r2 >= r3) goto La8
            java.lang.Object r3 = r4.get(r2)
            java.lang.Float r3 = (java.lang.Float) r3
            float r3 = r3.floatValue()
            int r3 = java.lang.Float.floatToRawIntBits(r3)
            r5.i(r3)
            int r2 = r2 + 1
            goto L74
        L8e:
            int r6 = r4.size()
            if (r2 >= r6) goto La8
            java.lang.Object r6 = r4.get(r2)
            java.lang.Float r6 = (java.lang.Float) r6
            float r6 = r6.floatValue()
            int r6 = java.lang.Float.floatToRawIntBits(r6)
            r5.h(r3, r6)
            int r2 = r2 + 1
            goto L8e
        La8:
            return
    }

    public static void v(int r3, java.util.List r4, com.google.android.gms.internal.play_billing.Y0 r5, boolean r6) throws java.io.IOException {
            if (r4 == 0) goto L98
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L98
            boolean r0 = r4 instanceof com.google.android.gms.internal.play_billing.C4806q1
            com.google.android.gms.internal.play_billing.W0 r5 = r5.f54059a
            r1 = 2
            r2 = 0
            if (r0 == 0) goto L49
            com.google.android.gms.internal.play_billing.q1 r4 = (com.google.android.gms.internal.play_billing.C4806q1) r4
            if (r6 == 0) goto L3b
            r5.q(r3, r1)
            r3 = r2
            r6 = r3
        L19:
            int r0 = r4.f54161c
            if (r3 >= r0) goto L2a
            int r0 = r4.d(r3)
            long r0 = (long) r0
            int r0 = com.google.android.gms.internal.play_billing.W0.w(r0)
            int r6 = r6 + r0
            int r3 = r3 + 1
            goto L19
        L2a:
            r5.s(r6)
        L2d:
            int r3 = r4.f54161c
            if (r2 >= r3) goto L98
            int r3 = r4.d(r2)
            r5.m(r3)
            int r2 = r2 + 1
            goto L2d
        L3b:
            int r6 = r4.f54161c
            if (r2 >= r6) goto L98
            int r6 = r4.d(r2)
            r5.l(r3, r6)
            int r2 = r2 + 1
            goto L3b
        L49:
            if (r6 == 0) goto L82
            r5.q(r3, r1)
            r3 = r2
            r6 = r3
        L50:
            int r0 = r4.size()
            if (r3 >= r0) goto L69
            java.lang.Object r0 = r4.get(r3)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            long r0 = (long) r0
            int r0 = com.google.android.gms.internal.play_billing.W0.w(r0)
            int r6 = r6 + r0
            int r3 = r3 + 1
            goto L50
        L69:
            r5.s(r6)
        L6c:
            int r3 = r4.size()
            if (r2 >= r3) goto L98
            java.lang.Object r3 = r4.get(r2)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r5.m(r3)
            int r2 = r2 + 1
            goto L6c
        L82:
            int r6 = r4.size()
            if (r2 >= r6) goto L98
            java.lang.Object r6 = r4.get(r2)
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            r5.l(r3, r6)
            int r2 = r2 + 1
            goto L82
        L98:
            return
    }

    public static void w(int r3, java.util.List r4, com.google.android.gms.internal.play_billing.Y0 r5, boolean r6) throws java.io.IOException {
            if (r4 == 0) goto L96
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L96
            boolean r0 = r4 instanceof com.google.android.gms.internal.play_billing.G1
            com.google.android.gms.internal.play_billing.W0 r5 = r5.f54059a
            r1 = 2
            r2 = 0
            if (r0 == 0) goto L48
            com.google.android.gms.internal.play_billing.G1 r4 = (com.google.android.gms.internal.play_billing.G1) r4
            if (r6 == 0) goto L3a
            r5.q(r3, r1)
            r3 = r2
            r6 = r3
        L19:
            int r0 = r4.f53956c
            if (r3 >= r0) goto L29
            long r0 = r4.d(r3)
            int r0 = com.google.android.gms.internal.play_billing.W0.w(r0)
            int r6 = r6 + r0
            int r3 = r3 + 1
            goto L19
        L29:
            r5.s(r6)
        L2c:
            int r3 = r4.f53956c
            if (r2 >= r3) goto L96
            long r0 = r4.d(r2)
            r5.u(r0)
            int r2 = r2 + 1
            goto L2c
        L3a:
            int r6 = r4.f53956c
            if (r2 >= r6) goto L96
            long r0 = r4.d(r2)
            r5.t(r3, r0)
            int r2 = r2 + 1
            goto L3a
        L48:
            if (r6 == 0) goto L80
            r5.q(r3, r1)
            r3 = r2
            r6 = r3
        L4f:
            int r0 = r4.size()
            if (r3 >= r0) goto L67
            java.lang.Object r0 = r4.get(r3)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            int r0 = com.google.android.gms.internal.play_billing.W0.w(r0)
            int r6 = r6 + r0
            int r3 = r3 + 1
            goto L4f
        L67:
            r5.s(r6)
        L6a:
            int r3 = r4.size()
            if (r2 >= r3) goto L96
            java.lang.Object r3 = r4.get(r2)
            java.lang.Long r3 = (java.lang.Long) r3
            long r0 = r3.longValue()
            r5.u(r0)
            int r2 = r2 + 1
            goto L6a
        L80:
            int r6 = r4.size()
            if (r2 >= r6) goto L96
            java.lang.Object r6 = r4.get(r2)
            java.lang.Long r6 = (java.lang.Long) r6
            long r0 = r6.longValue()
            r5.t(r3, r0)
            int r2 = r2 + 1
            goto L80
        L96:
            return
    }

    public static void x(int r3, java.util.List r4, com.google.android.gms.internal.play_billing.Y0 r5, boolean r6) throws java.io.IOException {
            if (r4 == 0) goto L8e
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L8e
            boolean r0 = r4 instanceof com.google.android.gms.internal.play_billing.C4806q1
            com.google.android.gms.internal.play_billing.W0 r5 = r5.f54059a
            r1 = 2
            r2 = 0
            if (r0 == 0) goto L44
            com.google.android.gms.internal.play_billing.q1 r4 = (com.google.android.gms.internal.play_billing.C4806q1) r4
            if (r6 == 0) goto L36
            r5.q(r3, r1)
            r3 = r2
            r6 = r3
        L19:
            int r0 = r4.f54161c
            if (r3 >= r0) goto L25
            r4.d(r3)
            int r6 = r6 + 4
            int r3 = r3 + 1
            goto L19
        L25:
            r5.s(r6)
        L28:
            int r3 = r4.f54161c
            if (r2 >= r3) goto L8e
            int r3 = r4.d(r2)
            r5.i(r3)
            int r2 = r2 + 1
            goto L28
        L36:
            int r6 = r4.f54161c
            if (r2 >= r6) goto L8e
            int r6 = r4.d(r2)
            r5.h(r3, r6)
            int r2 = r2 + 1
            goto L36
        L44:
            if (r6 == 0) goto L78
            r5.q(r3, r1)
            r3 = r2
            r6 = r3
        L4b:
            int r0 = r4.size()
            if (r3 >= r0) goto L5f
            java.lang.Object r0 = r4.get(r3)
            java.lang.Integer r0 = (java.lang.Integer) r0
            r0.getClass()
            int r6 = r6 + 4
            int r3 = r3 + 1
            goto L4b
        L5f:
            r5.s(r6)
        L62:
            int r3 = r4.size()
            if (r2 >= r3) goto L8e
            java.lang.Object r3 = r4.get(r2)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r5.i(r3)
            int r2 = r2 + 1
            goto L62
        L78:
            int r6 = r4.size()
            if (r2 >= r6) goto L8e
            java.lang.Object r6 = r4.get(r2)
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            r5.h(r3, r6)
            int r2 = r2 + 1
            goto L78
        L8e:
            return
    }

    public static void y(int r3, java.util.List r4, com.google.android.gms.internal.play_billing.Y0 r5, boolean r6) throws java.io.IOException {
            if (r4 == 0) goto L8e
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L8e
            boolean r0 = r4 instanceof com.google.android.gms.internal.play_billing.G1
            com.google.android.gms.internal.play_billing.W0 r5 = r5.f54059a
            r1 = 2
            r2 = 0
            if (r0 == 0) goto L44
            com.google.android.gms.internal.play_billing.G1 r4 = (com.google.android.gms.internal.play_billing.G1) r4
            if (r6 == 0) goto L36
            r5.q(r3, r1)
            r3 = r2
            r6 = r3
        L19:
            int r0 = r4.f53956c
            if (r3 >= r0) goto L25
            r4.d(r3)
            int r6 = r6 + 8
            int r3 = r3 + 1
            goto L19
        L25:
            r5.s(r6)
        L28:
            int r3 = r4.f53956c
            if (r2 >= r3) goto L8e
            long r0 = r4.d(r2)
            r5.k(r0)
            int r2 = r2 + 1
            goto L28
        L36:
            int r6 = r4.f53956c
            if (r2 >= r6) goto L8e
            long r0 = r4.d(r2)
            r5.j(r3, r0)
            int r2 = r2 + 1
            goto L36
        L44:
            if (r6 == 0) goto L78
            r5.q(r3, r1)
            r3 = r2
            r6 = r3
        L4b:
            int r0 = r4.size()
            if (r3 >= r0) goto L5f
            java.lang.Object r0 = r4.get(r3)
            java.lang.Long r0 = (java.lang.Long) r0
            r0.getClass()
            int r6 = r6 + 8
            int r3 = r3 + 1
            goto L4b
        L5f:
            r5.s(r6)
        L62:
            int r3 = r4.size()
            if (r2 >= r3) goto L8e
            java.lang.Object r3 = r4.get(r2)
            java.lang.Long r3 = (java.lang.Long) r3
            long r0 = r3.longValue()
            r5.k(r0)
            int r2 = r2 + 1
            goto L62
        L78:
            int r6 = r4.size()
            if (r2 >= r6) goto L8e
            java.lang.Object r6 = r4.get(r2)
            java.lang.Long r6 = (java.lang.Long) r6
            long r0 = r6.longValue()
            r5.j(r3, r0)
            int r2 = r2 + 1
            goto L78
        L8e:
            return
    }
}
