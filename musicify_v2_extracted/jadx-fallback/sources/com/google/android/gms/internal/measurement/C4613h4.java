package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.h4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4613h4 {
    static {
            return
    }

    public static void a(int r3, java.util.List<java.lang.Boolean> r4, com.google.android.gms.internal.measurement.D4 r5, boolean r6) throws java.io.IOException {
            if (r4 == 0) goto La3
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto La3
            com.google.android.gms.internal.measurement.g3 r5 = (com.google.android.gms.internal.measurement.C4605g3) r5
            r5.getClass()
            boolean r0 = r4 instanceof com.google.android.gms.internal.measurement.V2
            r1 = 2
            r2 = 0
            com.google.android.gms.internal.measurement.e3$a r5 = r5.f53754a
            if (r0 == 0) goto L56
            com.google.android.gms.internal.measurement.V2 r4 = (com.google.android.gms.internal.measurement.V2) r4
            if (r6 == 0) goto L45
            r5.F1(r3, r1)
            r3 = r2
            r6 = r3
        L1e:
            int r0 = r4.f53623c
            if (r3 >= r0) goto L30
            r4.e(r3)
            boolean[] r0 = r4.f53622b
            boolean r0 = r0[r3]
            java.util.logging.Logger r0 = com.google.android.gms.internal.measurement.AbstractC4591e3.f53722c
            int r6 = r6 + 1
            int r3 = r3 + 1
            goto L1e
        L30:
            r5.E1(r6)
        L33:
            int r3 = r4.f53623c
            if (r2 >= r3) goto La3
            r4.e(r2)
            boolean[] r3 = r4.f53622b
            boolean r3 = r3[r2]
            byte r3 = (byte) r3
            r5.q1(r3)
            int r2 = r2 + 1
            goto L33
        L45:
            int r6 = r4.f53623c
            if (r2 >= r6) goto La3
            r4.e(r2)
            boolean[] r6 = r4.f53622b
            boolean r6 = r6[r2]
            r5.x1(r3, r6)
            int r2 = r2 + 1
            goto L45
        L56:
            if (r6 == 0) goto L8d
            r5.F1(r3, r1)
            r3 = r2
            r6 = r3
        L5d:
            int r0 = r4.size()
            if (r3 >= r0) goto L73
            java.lang.Object r0 = r4.get(r3)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            r0.getClass()
            java.util.logging.Logger r0 = com.google.android.gms.internal.measurement.AbstractC4591e3.f53722c
            int r6 = r6 + 1
            int r3 = r3 + 1
            goto L5d
        L73:
            r5.E1(r6)
        L76:
            int r3 = r4.size()
            if (r2 >= r3) goto La3
            java.lang.Object r3 = r4.get(r2)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            byte r3 = (byte) r3
            r5.q1(r3)
            int r2 = r2 + 1
            goto L76
        L8d:
            int r6 = r4.size()
            if (r2 >= r6) goto La3
            java.lang.Object r6 = r4.get(r2)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            r5.x1(r3, r6)
            int r2 = r2 + 1
            goto L8d
        La3:
            return
    }

    public static void b(com.google.android.gms.internal.measurement.C4633k3 r1, java.lang.Object r2, java.lang.Object r3) {
            r1.getClass()
            com.google.android.gms.internal.measurement.t3$d r3 = (com.google.android.gms.internal.measurement.AbstractC4695t3.d) r3
            com.google.android.gms.internal.measurement.m3<com.google.android.gms.internal.measurement.t3$c> r1 = r3.zzc
            com.google.android.gms.internal.measurement.i4 r3 = r1.f53821a
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L41
            com.google.android.gms.internal.measurement.t3$d r2 = (com.google.android.gms.internal.measurement.AbstractC4695t3.d) r2
            com.google.android.gms.internal.measurement.m3 r2 = r2.t()
            r2.getClass()
            com.google.android.gms.internal.measurement.i4 r1 = r1.f53821a
            int r3 = r1.f53757b
            r0 = 0
            if (r3 > 0) goto L38
            java.util.Set r1 = r1.f()
            java.util.Iterator r1 = r1.iterator()
            boolean r3 = r1.hasNext()
            if (r3 != 0) goto L2e
            goto L41
        L2e:
            java.lang.Object r1 = r1.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            r2.b(r1)
            throw r0
        L38:
            r3 = 0
            com.google.android.gms.internal.measurement.j4 r1 = r1.b(r3)
            r2.b(r1)
            throw r0
        L41:
            return
    }

    public static void c(java.lang.Object r7, java.lang.Object r8) {
            com.google.android.gms.internal.measurement.t3 r7 = (com.google.android.gms.internal.measurement.AbstractC4695t3) r7
            com.google.android.gms.internal.measurement.o4 r0 = r7.zzb
            com.google.android.gms.internal.measurement.t3 r8 = (com.google.android.gms.internal.measurement.AbstractC4695t3) r8
            com.google.android.gms.internal.measurement.o4 r8 = r8.zzb
            com.google.android.gms.internal.measurement.o4 r1 = com.google.android.gms.internal.measurement.C4662o4.f53832f
            boolean r2 = r1.equals(r8)
            if (r2 == 0) goto L11
            goto L70
        L11:
            boolean r2 = r1.equals(r0)
            r3 = 0
            if (r2 == 0) goto L42
            int r1 = r0.f53833a
            int r2 = r8.f53833a
            int r1 = r1 + r2
            int[] r2 = r0.f53834b
            int[] r2 = java.util.Arrays.copyOf(r2, r1)
            int[] r4 = r8.f53834b
            int r5 = r0.f53833a
            int r6 = r8.f53833a
            java.lang.System.arraycopy(r4, r3, r2, r5, r6)
            java.lang.Object[] r4 = r0.f53835c
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r4, r1)
            java.lang.Object[] r5 = r8.f53835c
            int r0 = r0.f53833a
            int r8 = r8.f53833a
            java.lang.System.arraycopy(r5, r3, r4, r0, r8)
            com.google.android.gms.internal.measurement.o4 r0 = new com.google.android.gms.internal.measurement.o4
            r8 = 1
            r0.<init>(r1, r2, r4, r8)
            goto L70
        L42:
            r0.getClass()
            boolean r1 = r8.equals(r1)
            if (r1 == 0) goto L4c
            goto L70
        L4c:
            boolean r1 = r0.f53837e
            if (r1 == 0) goto L73
            int r1 = r0.f53833a
            int r2 = r8.f53833a
            int r1 = r1 + r2
            r0.b(r1)
            int[] r2 = r8.f53834b
            int[] r4 = r0.f53834b
            int r5 = r0.f53833a
            int r6 = r8.f53833a
            java.lang.System.arraycopy(r2, r3, r4, r5, r6)
            java.lang.Object[] r2 = r8.f53835c
            java.lang.Object[] r4 = r0.f53835c
            int r5 = r0.f53833a
            int r8 = r8.f53833a
            java.lang.System.arraycopy(r2, r3, r4, r5, r8)
            r0.f53833a = r1
        L70:
            r7.zzb = r0
            return
        L73:
            java.lang.UnsupportedOperationException r7 = new java.lang.UnsupportedOperationException
            r7.<init>()
            throw r7
    }

    public static boolean d(java.lang.Object r0, java.lang.Object r1) {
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

    public static int e(java.util.List<java.lang.Integer> r5) {
            int r0 = r5.size()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            boolean r2 = r5 instanceof com.google.android.gms.internal.measurement.C4716w3
            if (r2 == 0) goto L1f
            com.google.android.gms.internal.measurement.w3 r5 = (com.google.android.gms.internal.measurement.C4716w3) r5
            r2 = r1
        Lf:
            if (r1 >= r0) goto L1e
            int r3 = r5.d(r1)
            long r3 = (long) r3
            int r3 = com.google.android.gms.internal.measurement.AbstractC4591e3.k1(r3)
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
            int r3 = com.google.android.gms.internal.measurement.AbstractC4591e3.k1(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L20
        L35:
            return r2
    }

    public static void f(int r3, java.util.List<java.lang.Double> r4, com.google.android.gms.internal.measurement.D4 r5, boolean r6) throws java.io.IOException {
            if (r4 == 0) goto Lb7
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto Lb7
            com.google.android.gms.internal.measurement.g3 r5 = (com.google.android.gms.internal.measurement.C4605g3) r5
            r5.getClass()
            boolean r0 = r4 instanceof com.google.android.gms.internal.measurement.C4598f3
            r1 = 2
            r2 = 0
            com.google.android.gms.internal.measurement.e3$a r5 = r5.f53754a
            if (r0 == 0) goto L60
            com.google.android.gms.internal.measurement.f3 r4 = (com.google.android.gms.internal.measurement.C4598f3) r4
            if (r6 == 0) goto L48
            r5.F1(r3, r1)
            r3 = r2
            r6 = r3
        L1e:
            int r0 = r4.f53742c
            if (r3 >= r0) goto L30
            r4.e(r3)
            double[] r0 = r4.f53741b
            r0 = r0[r3]
            java.util.logging.Logger r0 = com.google.android.gms.internal.measurement.AbstractC4591e3.f53722c
            int r6 = r6 + 8
            int r3 = r3 + 1
            goto L1e
        L30:
            r5.E1(r6)
        L33:
            int r3 = r4.f53742c
            if (r2 >= r3) goto Lb7
            r4.e(r2)
            double[] r3 = r4.f53741b
            r0 = r3[r2]
            long r0 = java.lang.Double.doubleToRawLongBits(r0)
            r5.y1(r0)
            int r2 = r2 + 1
            goto L33
        L48:
            int r6 = r4.f53742c
            if (r2 >= r6) goto Lb7
            r4.e(r2)
            double[] r6 = r4.f53741b
            r0 = r6[r2]
            r5.getClass()
            long r0 = java.lang.Double.doubleToRawLongBits(r0)
            r5.u1(r3, r0)
            int r2 = r2 + 1
            goto L48
        L60:
            if (r6 == 0) goto L9a
            r5.F1(r3, r1)
            r3 = r2
            r6 = r3
        L67:
            int r0 = r4.size()
            if (r3 >= r0) goto L7d
            java.lang.Object r0 = r4.get(r3)
            java.lang.Double r0 = (java.lang.Double) r0
            r0.getClass()
            java.util.logging.Logger r0 = com.google.android.gms.internal.measurement.AbstractC4591e3.f53722c
            int r6 = r6 + 8
            int r3 = r3 + 1
            goto L67
        L7d:
            r5.E1(r6)
        L80:
            int r3 = r4.size()
            if (r2 >= r3) goto Lb7
            java.lang.Object r3 = r4.get(r2)
            java.lang.Double r3 = (java.lang.Double) r3
            double r0 = r3.doubleValue()
            long r0 = java.lang.Double.doubleToRawLongBits(r0)
            r5.y1(r0)
            int r2 = r2 + 1
            goto L80
        L9a:
            int r6 = r4.size()
            if (r2 >= r6) goto Lb7
            java.lang.Object r6 = r4.get(r2)
            java.lang.Double r6 = (java.lang.Double) r6
            double r0 = r6.doubleValue()
            r5.getClass()
            long r0 = java.lang.Double.doubleToRawLongBits(r0)
            r5.u1(r3, r0)
            int r2 = r2 + 1
            goto L9a
        Lb7:
            return
    }

    public static void g(int r3, java.util.List<java.lang.Integer> r4, com.google.android.gms.internal.measurement.D4 r5, boolean r6) throws java.io.IOException {
            if (r4 == 0) goto L9d
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L9d
            com.google.android.gms.internal.measurement.g3 r5 = (com.google.android.gms.internal.measurement.C4605g3) r5
            r5.getClass()
            boolean r0 = r4 instanceof com.google.android.gms.internal.measurement.C4716w3
            r1 = 2
            r2 = 0
            com.google.android.gms.internal.measurement.e3$a r5 = r5.f53754a
            if (r0 == 0) goto L4e
            com.google.android.gms.internal.measurement.w3 r4 = (com.google.android.gms.internal.measurement.C4716w3) r4
            if (r6 == 0) goto L40
            r5.F1(r3, r1)
            r3 = r2
            r6 = r3
        L1e:
            int r0 = r4.f53916c
            if (r3 >= r0) goto L2f
            int r0 = r4.d(r3)
            long r0 = (long) r0
            int r0 = com.google.android.gms.internal.measurement.AbstractC4591e3.k1(r0)
            int r6 = r6 + r0
            int r3 = r3 + 1
            goto L1e
        L2f:
            r5.E1(r6)
        L32:
            int r3 = r4.f53916c
            if (r2 >= r3) goto L9d
            int r3 = r4.d(r2)
            r5.A1(r3)
            int r2 = r2 + 1
            goto L32
        L40:
            int r6 = r4.f53916c
            if (r2 >= r6) goto L9d
            int r6 = r4.d(r2)
            r5.B1(r3, r6)
            int r2 = r2 + 1
            goto L40
        L4e:
            if (r6 == 0) goto L87
            r5.F1(r3, r1)
            r3 = r2
            r6 = r3
        L55:
            int r0 = r4.size()
            if (r3 >= r0) goto L6e
            java.lang.Object r0 = r4.get(r3)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            long r0 = (long) r0
            int r0 = com.google.android.gms.internal.measurement.AbstractC4591e3.k1(r0)
            int r6 = r6 + r0
            int r3 = r3 + 1
            goto L55
        L6e:
            r5.E1(r6)
        L71:
            int r3 = r4.size()
            if (r2 >= r3) goto L9d
            java.lang.Object r3 = r4.get(r2)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r5.A1(r3)
            int r2 = r2 + 1
            goto L71
        L87:
            int r6 = r4.size()
            if (r2 >= r6) goto L9d
            java.lang.Object r6 = r4.get(r2)
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            r5.B1(r3, r6)
            int r2 = r2 + 1
            goto L87
        L9d:
            return
    }

    public static void h(int r3, java.util.List<java.lang.Integer> r4, com.google.android.gms.internal.measurement.D4 r5, boolean r6) throws java.io.IOException {
            if (r4 == 0) goto L97
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L97
            com.google.android.gms.internal.measurement.g3 r5 = (com.google.android.gms.internal.measurement.C4605g3) r5
            r5.getClass()
            boolean r0 = r4 instanceof com.google.android.gms.internal.measurement.C4716w3
            r1 = 2
            r2 = 0
            com.google.android.gms.internal.measurement.e3$a r5 = r5.f53754a
            if (r0 == 0) goto L4b
            com.google.android.gms.internal.measurement.w3 r4 = (com.google.android.gms.internal.measurement.C4716w3) r4
            if (r6 == 0) goto L3d
            r5.F1(r3, r1)
            r3 = r2
            r6 = r3
        L1e:
            int r0 = r4.f53916c
            if (r3 >= r0) goto L2c
            r4.d(r3)
            java.util.logging.Logger r0 = com.google.android.gms.internal.measurement.AbstractC4591e3.f53722c
            int r6 = r6 + 4
            int r3 = r3 + 1
            goto L1e
        L2c:
            r5.E1(r6)
        L2f:
            int r3 = r4.f53916c
            if (r2 >= r3) goto L97
            int r3 = r4.d(r2)
            r5.r1(r3)
            int r2 = r2 + 1
            goto L2f
        L3d:
            int r6 = r4.f53916c
            if (r2 >= r6) goto L97
            int r6 = r4.d(r2)
            r5.t1(r3, r6)
            int r2 = r2 + 1
            goto L3d
        L4b:
            if (r6 == 0) goto L81
            r5.F1(r3, r1)
            r3 = r2
            r6 = r3
        L52:
            int r0 = r4.size()
            if (r3 >= r0) goto L68
            java.lang.Object r0 = r4.get(r3)
            java.lang.Integer r0 = (java.lang.Integer) r0
            r0.getClass()
            java.util.logging.Logger r0 = com.google.android.gms.internal.measurement.AbstractC4591e3.f53722c
            int r6 = r6 + 4
            int r3 = r3 + 1
            goto L52
        L68:
            r5.E1(r6)
        L6b:
            int r3 = r4.size()
            if (r2 >= r3) goto L97
            java.lang.Object r3 = r4.get(r2)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r5.r1(r3)
            int r2 = r2 + 1
            goto L6b
        L81:
            int r6 = r4.size()
            if (r2 >= r6) goto L97
            java.lang.Object r6 = r4.get(r2)
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            r5.t1(r3, r6)
            int r2 = r2 + 1
            goto L81
        L97:
            return
    }

    public static int i(java.util.List<java.lang.Integer> r5) {
            int r0 = r5.size()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            boolean r2 = r5 instanceof com.google.android.gms.internal.measurement.C4716w3
            if (r2 == 0) goto L1f
            com.google.android.gms.internal.measurement.w3 r5 = (com.google.android.gms.internal.measurement.C4716w3) r5
            r2 = r1
        Lf:
            if (r1 >= r0) goto L1e
            int r3 = r5.d(r1)
            long r3 = (long) r3
            int r3 = com.google.android.gms.internal.measurement.AbstractC4591e3.k1(r3)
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
            int r3 = com.google.android.gms.internal.measurement.AbstractC4591e3.k1(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L20
        L35:
            return r2
    }

    public static void j(int r3, java.util.List<java.lang.Long> r4, com.google.android.gms.internal.measurement.D4 r5, boolean r6) throws java.io.IOException {
            if (r4 == 0) goto L97
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L97
            com.google.android.gms.internal.measurement.g3 r5 = (com.google.android.gms.internal.measurement.C4605g3) r5
            r5.getClass()
            boolean r0 = r4 instanceof com.google.android.gms.internal.measurement.L3
            r1 = 2
            r2 = 0
            com.google.android.gms.internal.measurement.e3$a r5 = r5.f53754a
            if (r0 == 0) goto L4b
            com.google.android.gms.internal.measurement.L3 r4 = (com.google.android.gms.internal.measurement.L3) r4
            if (r6 == 0) goto L3d
            r5.F1(r3, r1)
            r3 = r2
            r6 = r3
        L1e:
            int r0 = r4.f53550c
            if (r3 >= r0) goto L2c
            r4.e(r3)
            java.util.logging.Logger r0 = com.google.android.gms.internal.measurement.AbstractC4591e3.f53722c
            int r6 = r6 + 8
            int r3 = r3 + 1
            goto L1e
        L2c:
            r5.E1(r6)
        L2f:
            int r3 = r4.f53550c
            if (r2 >= r3) goto L97
            long r0 = r4.e(r2)
            r5.y1(r0)
            int r2 = r2 + 1
            goto L2f
        L3d:
            int r6 = r4.f53550c
            if (r2 >= r6) goto L97
            long r0 = r4.e(r2)
            r5.u1(r3, r0)
            int r2 = r2 + 1
            goto L3d
        L4b:
            if (r6 == 0) goto L81
            r5.F1(r3, r1)
            r3 = r2
            r6 = r3
        L52:
            int r0 = r4.size()
            if (r3 >= r0) goto L68
            java.lang.Object r0 = r4.get(r3)
            java.lang.Long r0 = (java.lang.Long) r0
            r0.getClass()
            java.util.logging.Logger r0 = com.google.android.gms.internal.measurement.AbstractC4591e3.f53722c
            int r6 = r6 + 8
            int r3 = r3 + 1
            goto L52
        L68:
            r5.E1(r6)
        L6b:
            int r3 = r4.size()
            if (r2 >= r3) goto L97
            java.lang.Object r3 = r4.get(r2)
            java.lang.Long r3 = (java.lang.Long) r3
            long r0 = r3.longValue()
            r5.y1(r0)
            int r2 = r2 + 1
            goto L6b
        L81:
            int r6 = r4.size()
            if (r2 >= r6) goto L97
            java.lang.Object r6 = r4.get(r2)
            java.lang.Long r6 = (java.lang.Long) r6
            long r0 = r6.longValue()
            r5.u1(r3, r0)
            int r2 = r2 + 1
            goto L81
        L97:
            return
    }

    public static int k(java.util.List<java.lang.Long> r5) {
            int r0 = r5.size()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            boolean r2 = r5 instanceof com.google.android.gms.internal.measurement.L3
            if (r2 == 0) goto L1e
            com.google.android.gms.internal.measurement.L3 r5 = (com.google.android.gms.internal.measurement.L3) r5
            r2 = r1
        Lf:
            if (r1 >= r0) goto L1d
            long r3 = r5.e(r1)
            int r3 = com.google.android.gms.internal.measurement.AbstractC4591e3.k1(r3)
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
            int r3 = com.google.android.gms.internal.measurement.AbstractC4591e3.k1(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L1f
        L33:
            return r2
    }

    public static void l(int r3, java.util.List<java.lang.Float> r4, com.google.android.gms.internal.measurement.D4 r5, boolean r6) throws java.io.IOException {
            if (r4 == 0) goto Lb7
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto Lb7
            com.google.android.gms.internal.measurement.g3 r5 = (com.google.android.gms.internal.measurement.C4605g3) r5
            r5.getClass()
            boolean r0 = r4 instanceof com.google.android.gms.internal.measurement.C4688s3
            r1 = 2
            r2 = 0
            com.google.android.gms.internal.measurement.e3$a r5 = r5.f53754a
            if (r0 == 0) goto L60
            com.google.android.gms.internal.measurement.s3 r4 = (com.google.android.gms.internal.measurement.C4688s3) r4
            if (r6 == 0) goto L48
            r5.F1(r3, r1)
            r3 = r2
            r6 = r3
        L1e:
            int r0 = r4.f53877c
            if (r3 >= r0) goto L30
            r4.e(r3)
            float[] r0 = r4.f53876b
            r0 = r0[r3]
            java.util.logging.Logger r0 = com.google.android.gms.internal.measurement.AbstractC4591e3.f53722c
            int r6 = r6 + 4
            int r3 = r3 + 1
            goto L1e
        L30:
            r5.E1(r6)
        L33:
            int r3 = r4.f53877c
            if (r2 >= r3) goto Lb7
            r4.e(r2)
            float[] r3 = r4.f53876b
            r3 = r3[r2]
            int r3 = java.lang.Float.floatToRawIntBits(r3)
            r5.r1(r3)
            int r2 = r2 + 1
            goto L33
        L48:
            int r6 = r4.f53877c
            if (r2 >= r6) goto Lb7
            r4.e(r2)
            float[] r6 = r4.f53876b
            r6 = r6[r2]
            r5.getClass()
            int r6 = java.lang.Float.floatToRawIntBits(r6)
            r5.t1(r3, r6)
            int r2 = r2 + 1
            goto L48
        L60:
            if (r6 == 0) goto L9a
            r5.F1(r3, r1)
            r3 = r2
            r6 = r3
        L67:
            int r0 = r4.size()
            if (r3 >= r0) goto L7d
            java.lang.Object r0 = r4.get(r3)
            java.lang.Float r0 = (java.lang.Float) r0
            r0.getClass()
            java.util.logging.Logger r0 = com.google.android.gms.internal.measurement.AbstractC4591e3.f53722c
            int r6 = r6 + 4
            int r3 = r3 + 1
            goto L67
        L7d:
            r5.E1(r6)
        L80:
            int r3 = r4.size()
            if (r2 >= r3) goto Lb7
            java.lang.Object r3 = r4.get(r2)
            java.lang.Float r3 = (java.lang.Float) r3
            float r3 = r3.floatValue()
            int r3 = java.lang.Float.floatToRawIntBits(r3)
            r5.r1(r3)
            int r2 = r2 + 1
            goto L80
        L9a:
            int r6 = r4.size()
            if (r2 >= r6) goto Lb7
            java.lang.Object r6 = r4.get(r2)
            java.lang.Float r6 = (java.lang.Float) r6
            float r6 = r6.floatValue()
            r5.getClass()
            int r6 = java.lang.Float.floatToRawIntBits(r6)
            r5.t1(r3, r6)
            int r2 = r2 + 1
            goto L9a
        Lb7:
            return
    }

    public static int m(java.util.List<java.lang.Integer> r5) {
            int r0 = r5.size()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            boolean r2 = r5 instanceof com.google.android.gms.internal.measurement.C4716w3
            if (r2 == 0) goto L23
            com.google.android.gms.internal.measurement.w3 r5 = (com.google.android.gms.internal.measurement.C4716w3) r5
            r2 = r1
        Lf:
            if (r1 >= r0) goto L22
            int r3 = r5.d(r1)
            int r4 = r3 << 1
            int r3 = r3 >> 31
            r3 = r3 ^ r4
            int r3 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r3)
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
            int r3 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L24
        L3d:
            return r2
    }

    public static void n(int r3, java.util.List<java.lang.Integer> r4, com.google.android.gms.internal.measurement.D4 r5, boolean r6) throws java.io.IOException {
            if (r4 == 0) goto L9d
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L9d
            com.google.android.gms.internal.measurement.g3 r5 = (com.google.android.gms.internal.measurement.C4605g3) r5
            r5.getClass()
            boolean r0 = r4 instanceof com.google.android.gms.internal.measurement.C4716w3
            r1 = 2
            r2 = 0
            com.google.android.gms.internal.measurement.e3$a r5 = r5.f53754a
            if (r0 == 0) goto L4e
            com.google.android.gms.internal.measurement.w3 r4 = (com.google.android.gms.internal.measurement.C4716w3) r4
            if (r6 == 0) goto L40
            r5.F1(r3, r1)
            r3 = r2
            r6 = r3
        L1e:
            int r0 = r4.f53916c
            if (r3 >= r0) goto L2f
            int r0 = r4.d(r3)
            long r0 = (long) r0
            int r0 = com.google.android.gms.internal.measurement.AbstractC4591e3.k1(r0)
            int r6 = r6 + r0
            int r3 = r3 + 1
            goto L1e
        L2f:
            r5.E1(r6)
        L32:
            int r3 = r4.f53916c
            if (r2 >= r3) goto L9d
            int r3 = r4.d(r2)
            r5.A1(r3)
            int r2 = r2 + 1
            goto L32
        L40:
            int r6 = r4.f53916c
            if (r2 >= r6) goto L9d
            int r6 = r4.d(r2)
            r5.B1(r3, r6)
            int r2 = r2 + 1
            goto L40
        L4e:
            if (r6 == 0) goto L87
            r5.F1(r3, r1)
            r3 = r2
            r6 = r3
        L55:
            int r0 = r4.size()
            if (r3 >= r0) goto L6e
            java.lang.Object r0 = r4.get(r3)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            long r0 = (long) r0
            int r0 = com.google.android.gms.internal.measurement.AbstractC4591e3.k1(r0)
            int r6 = r6 + r0
            int r3 = r3 + 1
            goto L55
        L6e:
            r5.E1(r6)
        L71:
            int r3 = r4.size()
            if (r2 >= r3) goto L9d
            java.lang.Object r3 = r4.get(r2)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r5.A1(r3)
            int r2 = r2 + 1
            goto L71
        L87:
            int r6 = r4.size()
            if (r2 >= r6) goto L9d
            java.lang.Object r6 = r4.get(r2)
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            r5.B1(r3, r6)
            int r2 = r2 + 1
            goto L87
        L9d:
            return
    }

    public static int o(java.util.List<java.lang.Long> r9) {
            int r0 = r9.size()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            boolean r2 = r9 instanceof com.google.android.gms.internal.measurement.L3
            r3 = 63
            r4 = 1
            if (r2 == 0) goto L25
            com.google.android.gms.internal.measurement.L3 r9 = (com.google.android.gms.internal.measurement.L3) r9
            r2 = r1
        L12:
            if (r1 >= r0) goto L24
            long r5 = r9.e(r1)
            long r7 = r5 << r4
            long r5 = r5 >> r3
            long r5 = r5 ^ r7
            int r5 = com.google.android.gms.internal.measurement.AbstractC4591e3.k1(r5)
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
            int r5 = com.google.android.gms.internal.measurement.AbstractC4591e3.k1(r5)
            int r2 = r2 + r5
            int r1 = r1 + 1
            goto L26
        L3e:
            return r2
    }

    public static void p(int r3, java.util.List<java.lang.Long> r4, com.google.android.gms.internal.measurement.D4 r5, boolean r6) throws java.io.IOException {
            if (r4 == 0) goto L9b
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L9b
            com.google.android.gms.internal.measurement.g3 r5 = (com.google.android.gms.internal.measurement.C4605g3) r5
            r5.getClass()
            boolean r0 = r4 instanceof com.google.android.gms.internal.measurement.L3
            r1 = 2
            r2 = 0
            com.google.android.gms.internal.measurement.e3$a r5 = r5.f53754a
            if (r0 == 0) goto L4d
            com.google.android.gms.internal.measurement.L3 r4 = (com.google.android.gms.internal.measurement.L3) r4
            if (r6 == 0) goto L3f
            r5.F1(r3, r1)
            r3 = r2
            r6 = r3
        L1e:
            int r0 = r4.f53550c
            if (r3 >= r0) goto L2e
            long r0 = r4.e(r3)
            int r0 = com.google.android.gms.internal.measurement.AbstractC4591e3.k1(r0)
            int r6 = r6 + r0
            int r3 = r3 + 1
            goto L1e
        L2e:
            r5.E1(r6)
        L31:
            int r3 = r4.f53550c
            if (r2 >= r3) goto L9b
            long r0 = r4.e(r2)
            r5.D1(r0)
            int r2 = r2 + 1
            goto L31
        L3f:
            int r6 = r4.f53550c
            if (r2 >= r6) goto L9b
            long r0 = r4.e(r2)
            r5.C1(r3, r0)
            int r2 = r2 + 1
            goto L3f
        L4d:
            if (r6 == 0) goto L85
            r5.F1(r3, r1)
            r3 = r2
            r6 = r3
        L54:
            int r0 = r4.size()
            if (r3 >= r0) goto L6c
            java.lang.Object r0 = r4.get(r3)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            int r0 = com.google.android.gms.internal.measurement.AbstractC4591e3.k1(r0)
            int r6 = r6 + r0
            int r3 = r3 + 1
            goto L54
        L6c:
            r5.E1(r6)
        L6f:
            int r3 = r4.size()
            if (r2 >= r3) goto L9b
            java.lang.Object r3 = r4.get(r2)
            java.lang.Long r3 = (java.lang.Long) r3
            long r0 = r3.longValue()
            r5.D1(r0)
            int r2 = r2 + 1
            goto L6f
        L85:
            int r6 = r4.size()
            if (r2 >= r6) goto L9b
            java.lang.Object r6 = r4.get(r2)
            java.lang.Long r6 = (java.lang.Long) r6
            long r0 = r6.longValue()
            r5.C1(r3, r0)
            int r2 = r2 + 1
            goto L85
        L9b:
            return
    }

    public static int q(java.util.List<java.lang.Integer> r4) {
            int r0 = r4.size()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            boolean r2 = r4 instanceof com.google.android.gms.internal.measurement.C4716w3
            if (r2 == 0) goto L1e
            com.google.android.gms.internal.measurement.w3 r4 = (com.google.android.gms.internal.measurement.C4716w3) r4
            r2 = r1
        Lf:
            if (r1 >= r0) goto L1d
            int r3 = r4.d(r1)
            int r3 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r3)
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
            int r3 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L1f
        L33:
            return r2
    }

    public static void r(int r3, java.util.List<java.lang.Integer> r4, com.google.android.gms.internal.measurement.D4 r5, boolean r6) throws java.io.IOException {
            if (r4 == 0) goto L97
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L97
            com.google.android.gms.internal.measurement.g3 r5 = (com.google.android.gms.internal.measurement.C4605g3) r5
            r5.getClass()
            boolean r0 = r4 instanceof com.google.android.gms.internal.measurement.C4716w3
            r1 = 2
            r2 = 0
            com.google.android.gms.internal.measurement.e3$a r5 = r5.f53754a
            if (r0 == 0) goto L4b
            com.google.android.gms.internal.measurement.w3 r4 = (com.google.android.gms.internal.measurement.C4716w3) r4
            if (r6 == 0) goto L3d
            r5.F1(r3, r1)
            r3 = r2
            r6 = r3
        L1e:
            int r0 = r4.f53916c
            if (r3 >= r0) goto L2c
            r4.d(r3)
            java.util.logging.Logger r0 = com.google.android.gms.internal.measurement.AbstractC4591e3.f53722c
            int r6 = r6 + 4
            int r3 = r3 + 1
            goto L1e
        L2c:
            r5.E1(r6)
        L2f:
            int r3 = r4.f53916c
            if (r2 >= r3) goto L97
            int r3 = r4.d(r2)
            r5.r1(r3)
            int r2 = r2 + 1
            goto L2f
        L3d:
            int r6 = r4.f53916c
            if (r2 >= r6) goto L97
            int r6 = r4.d(r2)
            r5.t1(r3, r6)
            int r2 = r2 + 1
            goto L3d
        L4b:
            if (r6 == 0) goto L81
            r5.F1(r3, r1)
            r3 = r2
            r6 = r3
        L52:
            int r0 = r4.size()
            if (r3 >= r0) goto L68
            java.lang.Object r0 = r4.get(r3)
            java.lang.Integer r0 = (java.lang.Integer) r0
            r0.getClass()
            java.util.logging.Logger r0 = com.google.android.gms.internal.measurement.AbstractC4591e3.f53722c
            int r6 = r6 + 4
            int r3 = r3 + 1
            goto L52
        L68:
            r5.E1(r6)
        L6b:
            int r3 = r4.size()
            if (r2 >= r3) goto L97
            java.lang.Object r3 = r4.get(r2)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r5.r1(r3)
            int r2 = r2 + 1
            goto L6b
        L81:
            int r6 = r4.size()
            if (r2 >= r6) goto L97
            java.lang.Object r6 = r4.get(r2)
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            r5.t1(r3, r6)
            int r2 = r2 + 1
            goto L81
        L97:
            return
    }

    public static int s(java.util.List<java.lang.Long> r5) {
            int r0 = r5.size()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            boolean r2 = r5 instanceof com.google.android.gms.internal.measurement.L3
            if (r2 == 0) goto L1e
            com.google.android.gms.internal.measurement.L3 r5 = (com.google.android.gms.internal.measurement.L3) r5
            r2 = r1
        Lf:
            if (r1 >= r0) goto L1d
            long r3 = r5.e(r1)
            int r3 = com.google.android.gms.internal.measurement.AbstractC4591e3.k1(r3)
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
            int r3 = com.google.android.gms.internal.measurement.AbstractC4591e3.k1(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L1f
        L33:
            return r2
    }

    public static void t(int r3, java.util.List<java.lang.Long> r4, com.google.android.gms.internal.measurement.D4 r5, boolean r6) throws java.io.IOException {
            if (r4 == 0) goto L97
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L97
            com.google.android.gms.internal.measurement.g3 r5 = (com.google.android.gms.internal.measurement.C4605g3) r5
            r5.getClass()
            boolean r0 = r4 instanceof com.google.android.gms.internal.measurement.L3
            r1 = 2
            r2 = 0
            com.google.android.gms.internal.measurement.e3$a r5 = r5.f53754a
            if (r0 == 0) goto L4b
            com.google.android.gms.internal.measurement.L3 r4 = (com.google.android.gms.internal.measurement.L3) r4
            if (r6 == 0) goto L3d
            r5.F1(r3, r1)
            r3 = r2
            r6 = r3
        L1e:
            int r0 = r4.f53550c
            if (r3 >= r0) goto L2c
            r4.e(r3)
            java.util.logging.Logger r0 = com.google.android.gms.internal.measurement.AbstractC4591e3.f53722c
            int r6 = r6 + 8
            int r3 = r3 + 1
            goto L1e
        L2c:
            r5.E1(r6)
        L2f:
            int r3 = r4.f53550c
            if (r2 >= r3) goto L97
            long r0 = r4.e(r2)
            r5.y1(r0)
            int r2 = r2 + 1
            goto L2f
        L3d:
            int r6 = r4.f53550c
            if (r2 >= r6) goto L97
            long r0 = r4.e(r2)
            r5.u1(r3, r0)
            int r2 = r2 + 1
            goto L3d
        L4b:
            if (r6 == 0) goto L81
            r5.F1(r3, r1)
            r3 = r2
            r6 = r3
        L52:
            int r0 = r4.size()
            if (r3 >= r0) goto L68
            java.lang.Object r0 = r4.get(r3)
            java.lang.Long r0 = (java.lang.Long) r0
            r0.getClass()
            java.util.logging.Logger r0 = com.google.android.gms.internal.measurement.AbstractC4591e3.f53722c
            int r6 = r6 + 8
            int r3 = r3 + 1
            goto L52
        L68:
            r5.E1(r6)
        L6b:
            int r3 = r4.size()
            if (r2 >= r3) goto L97
            java.lang.Object r3 = r4.get(r2)
            java.lang.Long r3 = (java.lang.Long) r3
            long r0 = r3.longValue()
            r5.y1(r0)
            int r2 = r2 + 1
            goto L6b
        L81:
            int r6 = r4.size()
            if (r2 >= r6) goto L97
            java.lang.Object r6 = r4.get(r2)
            java.lang.Long r6 = (java.lang.Long) r6
            long r0 = r6.longValue()
            r5.u1(r3, r0)
            int r2 = r2 + 1
            goto L81
        L97:
            return
    }

    public static void u(int r3, java.util.List<java.lang.Integer> r4, com.google.android.gms.internal.measurement.D4 r5, boolean r6) throws java.io.IOException {
            if (r4 == 0) goto Lb9
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto Lb9
            com.google.android.gms.internal.measurement.g3 r5 = (com.google.android.gms.internal.measurement.C4605g3) r5
            r5.getClass()
            boolean r0 = r4 instanceof com.google.android.gms.internal.measurement.C4716w3
            r1 = 2
            r2 = 0
            com.google.android.gms.internal.measurement.e3$a r5 = r5.f53754a
            if (r0 == 0) goto L5c
            com.google.android.gms.internal.measurement.w3 r4 = (com.google.android.gms.internal.measurement.C4716w3) r4
            if (r6 == 0) goto L49
            r5.F1(r3, r1)
            r3 = r2
            r6 = r3
        L1e:
            int r0 = r4.f53916c
            if (r3 >= r0) goto L33
            int r0 = r4.d(r3)
            int r1 = r0 << 1
            int r0 = r0 >> 31
            r0 = r0 ^ r1
            int r0 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r0)
            int r6 = r6 + r0
            int r3 = r3 + 1
            goto L1e
        L33:
            r5.E1(r6)
        L36:
            int r3 = r4.f53916c
            if (r2 >= r3) goto Lb9
            int r3 = r4.d(r2)
            int r6 = r3 << 1
            int r3 = r3 >> 31
            r3 = r3 ^ r6
            r5.E1(r3)
            int r2 = r2 + 1
            goto L36
        L49:
            int r6 = r4.f53916c
            if (r2 >= r6) goto Lb9
            int r6 = r4.d(r2)
            int r0 = r6 << 1
            int r6 = r6 >> 31
            r6 = r6 ^ r0
            r5.G1(r3, r6)
            int r2 = r2 + 1
            goto L49
        L5c:
            if (r6 == 0) goto L9e
            r5.F1(r3, r1)
            r3 = r2
            r6 = r3
        L63:
            int r0 = r4.size()
            if (r3 >= r0) goto L80
            java.lang.Object r0 = r4.get(r3)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r1 = r0 << 1
            int r0 = r0 >> 31
            r0 = r0 ^ r1
            int r0 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r0)
            int r6 = r6 + r0
            int r3 = r3 + 1
            goto L63
        L80:
            r5.E1(r6)
        L83:
            int r3 = r4.size()
            if (r2 >= r3) goto Lb9
            java.lang.Object r3 = r4.get(r2)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            int r6 = r3 << 1
            int r3 = r3 >> 31
            r3 = r3 ^ r6
            r5.E1(r3)
            int r2 = r2 + 1
            goto L83
        L9e:
            int r6 = r4.size()
            if (r2 >= r6) goto Lb9
            java.lang.Object r6 = r4.get(r2)
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            int r0 = r6 << 1
            int r6 = r6 >> 31
            r6 = r6 ^ r0
            r5.G1(r3, r6)
            int r2 = r2 + 1
            goto L9e
        Lb9:
            return
    }

    public static void v(int r9, java.util.List<java.lang.Long> r10, com.google.android.gms.internal.measurement.D4 r11, boolean r12) throws java.io.IOException {
            if (r10 == 0) goto Lb6
            boolean r0 = r10.isEmpty()
            if (r0 != 0) goto Lb6
            com.google.android.gms.internal.measurement.g3 r11 = (com.google.android.gms.internal.measurement.C4605g3) r11
            r11.getClass()
            boolean r0 = r10 instanceof com.google.android.gms.internal.measurement.L3
            r1 = 63
            r2 = 1
            r3 = 2
            r4 = 0
            com.google.android.gms.internal.measurement.e3$a r11 = r11.f53754a
            if (r0 == 0) goto L5c
            com.google.android.gms.internal.measurement.L3 r10 = (com.google.android.gms.internal.measurement.L3) r10
            if (r12 == 0) goto L4a
            r11.F1(r9, r3)
            r9 = r4
            r12 = r9
        L21:
            int r0 = r10.f53550c
            if (r9 >= r0) goto L35
            long r5 = r10.e(r9)
            long r7 = r5 << r2
            long r5 = r5 >> r1
            long r5 = r5 ^ r7
            int r0 = com.google.android.gms.internal.measurement.AbstractC4591e3.k1(r5)
            int r12 = r12 + r0
            int r9 = r9 + 1
            goto L21
        L35:
            r11.E1(r12)
        L38:
            int r9 = r10.f53550c
            if (r4 >= r9) goto Lb6
            long r5 = r10.e(r4)
            long r7 = r5 << r2
            long r5 = r5 >> r1
            long r5 = r5 ^ r7
            r11.D1(r5)
            int r4 = r4 + 1
            goto L38
        L4a:
            int r12 = r10.f53550c
            if (r4 >= r12) goto Lb6
            long r5 = r10.e(r4)
            long r7 = r5 << r2
            long r5 = r5 >> r1
            long r5 = r5 ^ r7
            r11.C1(r9, r5)
            int r4 = r4 + 1
            goto L4a
        L5c:
            if (r12 == 0) goto L9c
            r11.F1(r9, r3)
            r9 = r4
            r12 = r9
        L63:
            int r0 = r10.size()
            if (r9 >= r0) goto L7f
            java.lang.Object r0 = r10.get(r9)
            java.lang.Long r0 = (java.lang.Long) r0
            long r5 = r0.longValue()
            long r7 = r5 << r2
            long r5 = r5 >> r1
            long r5 = r5 ^ r7
            int r0 = com.google.android.gms.internal.measurement.AbstractC4591e3.k1(r5)
            int r12 = r12 + r0
            int r9 = r9 + 1
            goto L63
        L7f:
            r11.E1(r12)
        L82:
            int r9 = r10.size()
            if (r4 >= r9) goto Lb6
            java.lang.Object r9 = r10.get(r4)
            java.lang.Long r9 = (java.lang.Long) r9
            long r5 = r9.longValue()
            long r7 = r5 << r2
            long r5 = r5 >> r1
            long r5 = r5 ^ r7
            r11.D1(r5)
            int r4 = r4 + 1
            goto L82
        L9c:
            int r12 = r10.size()
            if (r4 >= r12) goto Lb6
            java.lang.Object r12 = r10.get(r4)
            java.lang.Long r12 = (java.lang.Long) r12
            long r5 = r12.longValue()
            long r7 = r5 << r2
            long r5 = r5 >> r1
            long r5 = r5 ^ r7
            r11.C1(r9, r5)
            int r4 = r4 + 1
            goto L9c
        Lb6:
            return
    }

    public static void w(int r3, java.util.List<java.lang.Integer> r4, com.google.android.gms.internal.measurement.D4 r5, boolean r6) throws java.io.IOException {
            if (r4 == 0) goto L9b
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L9b
            com.google.android.gms.internal.measurement.g3 r5 = (com.google.android.gms.internal.measurement.C4605g3) r5
            r5.getClass()
            boolean r0 = r4 instanceof com.google.android.gms.internal.measurement.C4716w3
            r1 = 2
            r2 = 0
            com.google.android.gms.internal.measurement.e3$a r5 = r5.f53754a
            if (r0 == 0) goto L4d
            com.google.android.gms.internal.measurement.w3 r4 = (com.google.android.gms.internal.measurement.C4716w3) r4
            if (r6 == 0) goto L3f
            r5.F1(r3, r1)
            r3 = r2
            r6 = r3
        L1e:
            int r0 = r4.f53916c
            if (r3 >= r0) goto L2e
            int r0 = r4.d(r3)
            int r0 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r0)
            int r6 = r6 + r0
            int r3 = r3 + 1
            goto L1e
        L2e:
            r5.E1(r6)
        L31:
            int r3 = r4.f53916c
            if (r2 >= r3) goto L9b
            int r3 = r4.d(r2)
            r5.E1(r3)
            int r2 = r2 + 1
            goto L31
        L3f:
            int r6 = r4.f53916c
            if (r2 >= r6) goto L9b
            int r6 = r4.d(r2)
            r5.G1(r3, r6)
            int r2 = r2 + 1
            goto L3f
        L4d:
            if (r6 == 0) goto L85
            r5.F1(r3, r1)
            r3 = r2
            r6 = r3
        L54:
            int r0 = r4.size()
            if (r3 >= r0) goto L6c
            java.lang.Object r0 = r4.get(r3)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r0 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r0)
            int r6 = r6 + r0
            int r3 = r3 + 1
            goto L54
        L6c:
            r5.E1(r6)
        L6f:
            int r3 = r4.size()
            if (r2 >= r3) goto L9b
            java.lang.Object r3 = r4.get(r2)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r5.E1(r3)
            int r2 = r2 + 1
            goto L6f
        L85:
            int r6 = r4.size()
            if (r2 >= r6) goto L9b
            java.lang.Object r6 = r4.get(r2)
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            r5.G1(r3, r6)
            int r2 = r2 + 1
            goto L85
        L9b:
            return
    }

    public static void x(int r3, java.util.List<java.lang.Long> r4, com.google.android.gms.internal.measurement.D4 r5, boolean r6) throws java.io.IOException {
            if (r4 == 0) goto L9b
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L9b
            com.google.android.gms.internal.measurement.g3 r5 = (com.google.android.gms.internal.measurement.C4605g3) r5
            r5.getClass()
            boolean r0 = r4 instanceof com.google.android.gms.internal.measurement.L3
            r1 = 2
            r2 = 0
            com.google.android.gms.internal.measurement.e3$a r5 = r5.f53754a
            if (r0 == 0) goto L4d
            com.google.android.gms.internal.measurement.L3 r4 = (com.google.android.gms.internal.measurement.L3) r4
            if (r6 == 0) goto L3f
            r5.F1(r3, r1)
            r3 = r2
            r6 = r3
        L1e:
            int r0 = r4.f53550c
            if (r3 >= r0) goto L2e
            long r0 = r4.e(r3)
            int r0 = com.google.android.gms.internal.measurement.AbstractC4591e3.k1(r0)
            int r6 = r6 + r0
            int r3 = r3 + 1
            goto L1e
        L2e:
            r5.E1(r6)
        L31:
            int r3 = r4.f53550c
            if (r2 >= r3) goto L9b
            long r0 = r4.e(r2)
            r5.D1(r0)
            int r2 = r2 + 1
            goto L31
        L3f:
            int r6 = r4.f53550c
            if (r2 >= r6) goto L9b
            long r0 = r4.e(r2)
            r5.C1(r3, r0)
            int r2 = r2 + 1
            goto L3f
        L4d:
            if (r6 == 0) goto L85
            r5.F1(r3, r1)
            r3 = r2
            r6 = r3
        L54:
            int r0 = r4.size()
            if (r3 >= r0) goto L6c
            java.lang.Object r0 = r4.get(r3)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            int r0 = com.google.android.gms.internal.measurement.AbstractC4591e3.k1(r0)
            int r6 = r6 + r0
            int r3 = r3 + 1
            goto L54
        L6c:
            r5.E1(r6)
        L6f:
            int r3 = r4.size()
            if (r2 >= r3) goto L9b
            java.lang.Object r3 = r4.get(r2)
            java.lang.Long r3 = (java.lang.Long) r3
            long r0 = r3.longValue()
            r5.D1(r0)
            int r2 = r2 + 1
            goto L6f
        L85:
            int r6 = r4.size()
            if (r2 >= r6) goto L9b
            java.lang.Object r6 = r4.get(r2)
            java.lang.Long r6 = (java.lang.Long) r6
            long r0 = r6.longValue()
            r5.C1(r3, r0)
            int r2 = r2 + 1
            goto L85
        L9b:
            return
    }
}
