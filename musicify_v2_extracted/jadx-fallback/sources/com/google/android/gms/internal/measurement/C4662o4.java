package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.o4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4662o4 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.C4662o4 f53832f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f53834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.Object[] f53835c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f53836d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f53837e;

    static {
            com.google.android.gms.internal.measurement.o4 r0 = new com.google.android.gms.internal.measurement.o4
            r1 = 0
            int[] r2 = new int[r1]
            java.lang.Object[] r3 = new java.lang.Object[r1]
            r0.<init>(r1, r2, r3, r1)
            com.google.android.gms.internal.measurement.C4662o4.f53832f = r0
            return
    }

    public C4662o4() {
            r4 = this;
            r0 = 8
            int[] r1 = new int[r0]
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r2 = 1
            r3 = 0
            r4.<init>(r3, r1, r0, r2)
            return
    }

    public C4662o4(int r2, int[] r3, java.lang.Object[] r4, boolean r5) {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.f53836d = r0
            r1.f53833a = r2
            r1.f53834b = r3
            r1.f53835c = r4
            r1.f53837e = r5
            return
    }

    public final int a() {
            r8 = this;
            r0 = 1
            r1 = 3
            int r2 = r8.f53836d
            r3 = -1
            if (r2 == r3) goto L8
            return r2
        L8:
            r2 = 0
            r3 = r2
        La:
            int r4 = r8.f53833a
            if (r2 >= r4) goto L8c
            int[] r4 = r8.f53834b
            r4 = r4[r2]
            int r5 = r4 >>> 3
            r4 = r4 & 7
            if (r4 == 0) goto L74
            if (r4 == r0) goto L62
            r6 = 2
            if (r4 == r6) goto L55
            if (r4 == r1) goto L42
            r6 = 5
            if (r4 != r6) goto L33
            java.lang.Object[] r4 = r8.f53835c
            r4 = r4[r2]
            java.lang.Integer r4 = (java.lang.Integer) r4
            r4.getClass()
            int r4 = r5 << 3
            r5 = 4
            int r3 = J3.C1342i.a(r4, r5, r3)
            goto L89
        L33:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            int r0 = com.google.android.gms.internal.measurement.B3.f53391a
            com.google.android.gms.internal.measurement.E3 r0 = new com.google.android.gms.internal.measurement.E3
            java.lang.String r1 = "Protocol message tag had invalid wire type."
            r0.<init>(r1)
            r8.<init>(r0)
            throw r8
        L42:
            int r4 = com.google.android.gms.internal.measurement.AbstractC4591e3.l1(r5)
            int r4 = r4 << r0
            java.lang.Object[] r5 = r8.f53835c
            r5 = r5[r2]
            com.google.android.gms.internal.measurement.o4 r5 = (com.google.android.gms.internal.measurement.C4662o4) r5
            int r5 = r5.a()
        L51:
            int r5 = r5 + r4
            int r5 = r5 + r3
            r3 = r5
            goto L89
        L55:
            java.lang.Object[] r4 = r8.f53835c
            r4 = r4[r2]
            com.google.android.gms.internal.measurement.X2 r4 = (com.google.android.gms.internal.measurement.X2) r4
            int r4 = com.google.android.gms.internal.measurement.AbstractC4591e3.j1(r5, r4)
            int r4 = r4 + r3
            r3 = r4
            goto L89
        L62:
            java.lang.Object[] r4 = r8.f53835c
            r4 = r4[r2]
            java.lang.Long r4 = (java.lang.Long) r4
            r4.getClass()
            int r4 = r5 << 3
            r5 = 8
            int r3 = J3.C1342i.a(r4, r5, r3)
            goto L89
        L74:
            java.lang.Object[] r4 = r8.f53835c
            r4 = r4[r2]
            java.lang.Long r4 = (java.lang.Long) r4
            long r6 = r4.longValue()
            int r4 = r5 << 3
            int r4 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r4)
            int r5 = com.google.android.gms.internal.measurement.AbstractC4591e3.k1(r6)
            goto L51
        L89:
            int r2 = r2 + r0
            goto La
        L8c:
            r8.f53836d = r3
            return r3
    }

    public final void b(int r4) {
            r3 = this;
            int[] r0 = r3.f53834b
            int r1 = r0.length
            if (r4 <= r1) goto L21
            int r1 = r3.f53833a
            int r2 = r1 / 2
            int r2 = r2 + r1
            if (r2 >= r4) goto Ld
            goto Le
        Ld:
            r4 = r2
        Le:
            r1 = 8
            if (r4 >= r1) goto L13
            r4 = r1
        L13:
            int[] r0 = java.util.Arrays.copyOf(r0, r4)
            r3.f53834b = r0
            java.lang.Object[] r0 = r3.f53835c
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r0, r4)
            r3.f53835c = r4
        L21:
            return
    }

    public final void c(int r3, java.lang.Object r4) {
            r2 = this;
            boolean r0 = r2.f53837e
            if (r0 == 0) goto L1a
            int r0 = r2.f53833a
            int r0 = r0 + 1
            r2.b(r0)
            int[] r0 = r2.f53834b
            int r1 = r2.f53833a
            r0[r1] = r3
            java.lang.Object[] r3 = r2.f53835c
            r3[r1] = r4
            int r1 = r1 + 1
            r2.f53833a = r1
            return
        L1a:
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            r2.<init>()
            throw r2
    }

    public final void d(com.google.android.gms.internal.measurement.D4 r8) throws java.io.IOException {
            r7 = this;
            r0 = 1
            r1 = 3
            int r2 = r7.f53833a
            if (r2 != 0) goto L8
            goto L82
        L8:
            r8.getClass()
            r2 = 0
        Lc:
            int r3 = r7.f53833a
            if (r2 >= r3) goto L82
            int[] r3 = r7.f53834b
            r3 = r3[r2]
            java.lang.Object[] r4 = r7.f53835c
            r4 = r4[r2]
            int r5 = r3 >>> 3
            r3 = r3 & 7
            if (r3 == 0) goto L72
            if (r3 == r0) goto L63
            r6 = 2
            if (r3 == r6) goto L58
            if (r3 == r1) goto L46
            r6 = 5
            if (r3 != r6) goto L37
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            r4 = r8
            com.google.android.gms.internal.measurement.g3 r4 = (com.google.android.gms.internal.measurement.C4605g3) r4
            com.google.android.gms.internal.measurement.e3$a r4 = r4.f53754a
            r4.t1(r5, r3)
            goto L80
        L37:
            java.lang.RuntimeException r7 = new java.lang.RuntimeException
            int r8 = com.google.android.gms.internal.measurement.B3.f53391a
            com.google.android.gms.internal.measurement.E3 r8 = new com.google.android.gms.internal.measurement.E3
            java.lang.String r0 = "Protocol message tag had invalid wire type."
            r8.<init>(r0)
            r7.<init>(r8)
            throw r7
        L46:
            r3 = r8
            com.google.android.gms.internal.measurement.g3 r3 = (com.google.android.gms.internal.measurement.C4605g3) r3
            com.google.android.gms.internal.measurement.e3$a r3 = r3.f53754a
            r3.F1(r5, r1)
            com.google.android.gms.internal.measurement.o4 r4 = (com.google.android.gms.internal.measurement.C4662o4) r4
            r4.d(r8)
            r4 = 4
            r3.F1(r5, r4)
            goto L80
        L58:
            com.google.android.gms.internal.measurement.X2 r4 = (com.google.android.gms.internal.measurement.X2) r4
            r3 = r8
            com.google.android.gms.internal.measurement.g3 r3 = (com.google.android.gms.internal.measurement.C4605g3) r3
            com.google.android.gms.internal.measurement.e3$a r3 = r3.f53754a
            r3.v1(r5, r4)
            goto L80
        L63:
            java.lang.Long r4 = (java.lang.Long) r4
            long r3 = r4.longValue()
            r6 = r8
            com.google.android.gms.internal.measurement.g3 r6 = (com.google.android.gms.internal.measurement.C4605g3) r6
            com.google.android.gms.internal.measurement.e3$a r6 = r6.f53754a
            r6.u1(r5, r3)
            goto L80
        L72:
            java.lang.Long r4 = (java.lang.Long) r4
            long r3 = r4.longValue()
            r6 = r8
            com.google.android.gms.internal.measurement.g3 r6 = (com.google.android.gms.internal.measurement.C4605g3) r6
            com.google.android.gms.internal.measurement.e3$a r6 = r6.f53754a
            r6.C1(r5, r3)
        L80:
            int r2 = r2 + r0
            goto Lc
        L82:
            return
    }

    public final boolean equals(java.lang.Object r9) {
            r8 = this;
            r0 = 1
            if (r8 != r9) goto L4
            return r0
        L4:
            r1 = 0
            if (r9 != 0) goto L8
            return r1
        L8:
            boolean r2 = r9 instanceof com.google.android.gms.internal.measurement.C4662o4
            if (r2 != 0) goto Ld
            return r1
        Ld:
            com.google.android.gms.internal.measurement.o4 r9 = (com.google.android.gms.internal.measurement.C4662o4) r9
            int r2 = r8.f53833a
            int r3 = r9.f53833a
            if (r2 != r3) goto L3e
            int[] r3 = r8.f53834b
            int[] r4 = r9.f53834b
            r5 = r1
        L1a:
            if (r5 >= r2) goto L26
            r6 = r3[r5]
            r7 = r4[r5]
            if (r6 == r7) goto L23
            goto L3e
        L23:
            int r5 = r5 + 1
            goto L1a
        L26:
            java.lang.Object[] r2 = r8.f53835c
            java.lang.Object[] r9 = r9.f53835c
            int r8 = r8.f53833a
            r3 = r1
        L2d:
            if (r3 >= r8) goto L3d
            r4 = r2[r3]
            r5 = r9[r3]
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L3a
            goto L3e
        L3a:
            int r3 = r3 + 1
            goto L2d
        L3d:
            return r0
        L3e:
            return r1
    }

    public final int hashCode() {
            r8 = this;
            int r0 = r8.f53833a
            int r1 = r0 + 527
            int r1 = r1 * 31
            int[] r2 = r8.f53834b
            r3 = 17
            r4 = 0
            r6 = r3
            r5 = r4
        Ld:
            if (r5 >= r0) goto L17
            int r6 = r6 * 31
            r7 = r2[r5]
            int r6 = r6 + r7
            int r5 = r5 + 1
            goto Ld
        L17:
            int r1 = r1 + r6
            int r1 = r1 * 31
            java.lang.Object[] r0 = r8.f53835c
            int r8 = r8.f53833a
        L1e:
            if (r4 >= r8) goto L2c
            int r3 = r3 * 31
            r2 = r0[r4]
            int r2 = r2.hashCode()
            int r3 = r3 + r2
            int r4 = r4 + 1
            goto L1e
        L2c:
            int r1 = r1 + r3
            return r1
    }
}
