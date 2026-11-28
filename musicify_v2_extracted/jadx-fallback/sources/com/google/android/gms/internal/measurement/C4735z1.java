package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.z1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4735z1 {
    public static double a(double r3) {
            boolean r0 = java.lang.Double.isNaN(r3)
            r1 = 0
            if (r0 == 0) goto L9
            return r1
        L9:
            boolean r0 = java.lang.Double.isInfinite(r3)
            if (r0 != 0) goto L29
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto L29
            r1 = -9223372036854775808
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 != 0) goto L1a
            goto L29
        L1a:
            if (r0 <= 0) goto L1e
            r0 = 1
            goto L1f
        L1e:
            r0 = -1
        L1f:
            double r0 = (double) r0
            double r3 = java.lang.Math.abs(r3)
            double r3 = java.lang.Math.floor(r3)
            double r3 = r3 * r0
        L29:
            return r3
    }

    public static com.google.android.gms.internal.measurement.T b(java.lang.String r2) {
            if (r2 == 0) goto L11
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L11
            int r0 = java.lang.Integer.parseInt(r2)
            com.google.android.gms.internal.measurement.T r0 = com.google.android.gms.internal.measurement.T.a(r0)
            goto L12
        L11:
            r0 = 0
        L12:
            if (r0 == 0) goto L15
            return r0
        L15:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Unsupported commandId "
            java.lang.String r2 = A.b.e(r1, r2)
            r0.<init>(r2)
            throw r0
    }

    public static java.lang.Object c(com.google.android.gms.internal.measurement.InterfaceC4671q r3) {
            com.google.android.gms.internal.measurement.o r0 = com.google.android.gms.internal.measurement.InterfaceC4671q.w
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto La
            r3 = 0
            return r3
        La:
            com.google.android.gms.internal.measurement.x r0 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53848v
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L15
            java.lang.String r3 = ""
            return r3
        L15:
            boolean r0 = r3 instanceof com.google.android.gms.internal.measurement.C4664p
            if (r0 == 0) goto L20
            com.google.android.gms.internal.measurement.p r3 = (com.google.android.gms.internal.measurement.C4664p) r3
            java.util.HashMap r3 = d(r3)
            return r3
        L20:
            boolean r0 = r3 instanceof com.google.android.gms.internal.measurement.C4601g
            if (r0 == 0) goto L5b
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.google.android.gms.internal.measurement.g r3 = (com.google.android.gms.internal.measurement.C4601g) r3
            r3.getClass()
            r1 = 0
        L2f:
            int r2 = r3.A()
            if (r1 >= r2) goto L5a
            int r2 = r3.A()
            if (r1 >= r2) goto L4e
            int r2 = r1 + 1
            com.google.android.gms.internal.measurement.q r1 = r3.u(r1)
            com.google.android.gms.internal.measurement.q r1 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r1
            java.lang.Object r1 = c(r1)
            if (r1 == 0) goto L4c
            r0.add(r1)
        L4c:
            r1 = r2
            goto L2f
        L4e:
            java.util.NoSuchElementException r3 = new java.util.NoSuchElementException
            java.lang.String r0 = "Out of bounds index: "
            java.lang.String r0 = F9.c.a(r1, r0)
            r3.<init>(r0)
            throw r3
        L5a:
            return r0
        L5b:
            java.lang.Double r0 = r3.d()
            boolean r0 = r0.isNaN()
            if (r0 != 0) goto L6a
            java.lang.Double r3 = r3.d()
            return r3
        L6a:
            java.lang.String r3 = r3.e()
            return r3
    }

    public static java.util.HashMap d(com.google.android.gms.internal.measurement.C4664p r4) {
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r4.getClass()
            java.util.ArrayList r1 = new java.util.ArrayList
            java.util.HashMap r2 = r4.f53839a
            java.util.Set r2 = r2.keySet()
            r1.<init>(r2)
            java.util.Iterator r1 = r1.iterator()
        L17:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L31
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            com.google.android.gms.internal.measurement.q r3 = r4.n(r2)
            java.lang.Object r3 = c(r3)
            if (r3 == 0) goto L17
            r0.put(r2, r3)
            goto L17
        L31:
            return r0
    }

    public static void e(int r2, java.lang.String r3, java.util.List r4) {
            int r0 = r4.size()
            if (r0 != r2) goto L7
            return
        L7:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            int r4 = r4.size()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r3)
            java.lang.String r3 = " operation requires "
            r1.append(r3)
            r1.append(r2)
            java.lang.String r2 = " parameters found "
            r1.append(r2)
            r1.append(r4)
            java.lang.String r2 = r1.toString()
            r0.<init>(r2)
            throw r0
    }

    public static void f(com.google.android.gms.internal.measurement.T r0, int r1, java.util.ArrayList r2) {
            java.lang.String r0 = r0.name()
            e(r1, r0, r2)
            return
    }

    public static void g(com.google.android.gms.internal.measurement.C4646m2 r5) {
            java.lang.String r0 = "runtime.counter"
            com.google.android.gms.internal.measurement.q r1 = r5.c(r0)
            java.lang.Double r1 = r1.d()
            double r1 = r1.doubleValue()
            r3 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r1 = r1 + r3
            int r1 = i(r1)
            r2 = 1000000(0xf4240, float:1.401298E-39)
            if (r1 > r2) goto L28
            com.google.android.gms.internal.measurement.j r2 = new com.google.android.gms.internal.measurement.j
            double r3 = (double) r1
            java.lang.Double r1 = java.lang.Double.valueOf(r3)
            r2.<init>(r1)
            r5.g(r0, r2)
            return
        L28:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "Instructions allowed exceeded"
            r5.<init>(r0)
            throw r5
    }

    public static boolean h(com.google.android.gms.internal.measurement.InterfaceC4671q r4, com.google.android.gms.internal.measurement.InterfaceC4671q r5) {
            java.lang.Class r0 = r4.getClass()
            java.lang.Class r1 = r5.getClass()
            boolean r0 = r0.equals(r1)
            r1 = 0
            if (r0 != 0) goto L10
            return r1
        L10:
            boolean r0 = r4 instanceof com.google.android.gms.internal.measurement.C4719x
            r2 = 1
            if (r0 != 0) goto L6f
            boolean r0 = r4 instanceof com.google.android.gms.internal.measurement.C4657o
            if (r0 == 0) goto L1a
            goto L6f
        L1a:
            boolean r0 = r4 instanceof com.google.android.gms.internal.measurement.C4622j
            if (r0 == 0) goto L49
            java.lang.Double r0 = r4.d()
            double r2 = r0.doubleValue()
            boolean r0 = java.lang.Double.isNaN(r2)
            if (r0 != 0) goto L48
            java.lang.Double r0 = r5.d()
            double r2 = r0.doubleValue()
            boolean r0 = java.lang.Double.isNaN(r2)
            if (r0 == 0) goto L3b
            goto L48
        L3b:
            java.lang.Double r4 = r4.d()
            java.lang.Double r5 = r5.d()
            boolean r4 = r4.equals(r5)
            return r4
        L48:
            return r1
        L49:
            boolean r0 = r4 instanceof com.google.android.gms.internal.measurement.C4684s
            if (r0 == 0) goto L5a
            java.lang.String r4 = r4.e()
            java.lang.String r5 = r5.e()
            boolean r4 = r4.equals(r5)
            return r4
        L5a:
            boolean r0 = r4 instanceof com.google.android.gms.internal.measurement.C4608h
            if (r0 == 0) goto L6b
            java.lang.Boolean r4 = r4.f()
            java.lang.Boolean r5 = r5.f()
            boolean r4 = r4.equals(r5)
            return r4
        L6b:
            if (r4 != r5) goto L6e
            return r2
        L6e:
            return r1
        L6f:
            return r2
    }

    public static int i(double r2) {
            boolean r0 = java.lang.Double.isNaN(r2)
            if (r0 != 0) goto L28
            boolean r0 = java.lang.Double.isInfinite(r2)
            if (r0 != 0) goto L28
            r0 = 0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto L13
            goto L28
        L13:
            if (r0 <= 0) goto L17
            r0 = 1
            goto L18
        L17:
            r0 = -1
        L18:
            double r0 = (double) r0
            double r2 = java.lang.Math.abs(r2)
            double r2 = java.lang.Math.floor(r2)
            double r2 = r2 * r0
            r0 = 4751297606875873280(0x41f0000000000000, double:4.294967296E9)
            double r2 = r2 % r0
            long r2 = (long) r2
            int r2 = (int) r2
            return r2
        L28:
            r2 = 0
            return r2
    }

    public static void j(int r2, java.lang.String r3, java.util.List r4) {
            int r0 = r4.size()
            if (r0 < r2) goto L7
            return
        L7:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            int r4 = r4.size()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r3)
            java.lang.String r3 = " operation requires at least "
            r1.append(r3)
            r1.append(r2)
            java.lang.String r2 = " parameters found "
            r1.append(r2)
            r1.append(r4)
            java.lang.String r2 = r1.toString()
            r0.<init>(r2)
            throw r0
    }

    public static void k(com.google.android.gms.internal.measurement.T r0, int r1, java.util.ArrayList r2) {
            java.lang.String r0 = r0.name()
            j(r1, r0, r2)
            return
    }

    public static boolean l(com.google.android.gms.internal.measurement.InterfaceC4671q r5) {
            r0 = 0
            if (r5 != 0) goto L4
            return r0
        L4:
            java.lang.Double r5 = r5.d()
            boolean r1 = r5.isNaN()
            if (r1 != 0) goto L2c
            double r1 = r5.doubleValue()
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 < 0) goto L2c
            double r1 = r5.doubleValue()
            double r1 = java.lang.Math.floor(r1)
            java.lang.Double r1 = java.lang.Double.valueOf(r1)
            boolean r5 = r5.equals(r1)
            if (r5 == 0) goto L2c
            r5 = 1
            return r5
        L2c:
            return r0
    }

    public static void m(int r2, java.lang.String r3, java.util.ArrayList r4) {
            int r0 = r4.size()
            if (r0 > r2) goto L7
            return
        L7:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            int r4 = r4.size()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r3)
            java.lang.String r3 = " operation requires at most "
            r1.append(r3)
            r1.append(r2)
            java.lang.String r2 = " parameters found "
            r1.append(r2)
            r1.append(r4)
            java.lang.String r2 = r1.toString()
            r0.<init>(r2)
            throw r0
    }
}
