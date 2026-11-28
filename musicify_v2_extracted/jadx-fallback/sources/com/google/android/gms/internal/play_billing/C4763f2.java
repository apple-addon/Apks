package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.f2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4763f2 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.google.android.gms.internal.play_billing.C4763f2 f54101f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f54102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f54103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.Object[] f54104c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f54105d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f54106e;

    static {
            com.google.android.gms.internal.play_billing.f2 r0 = new com.google.android.gms.internal.play_billing.f2
            r1 = 0
            int[] r2 = new int[r1]
            java.lang.Object[] r3 = new java.lang.Object[r1]
            r0.<init>(r1, r2, r3, r1)
            com.google.android.gms.internal.play_billing.C4763f2.f54101f = r0
            return
    }

    public C4763f2() {
            r4 = this;
            r0 = 8
            int[] r1 = new int[r0]
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r2 = 1
            r3 = 0
            r4.<init>(r3, r1, r0, r2)
            return
    }

    public C4763f2(int r2, int[] r3, java.lang.Object[] r4, boolean r5) {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.f54105d = r0
            r1.f54102a = r2
            r1.f54103b = r3
            r1.f54104c = r4
            r1.f54106e = r5
            return
    }

    public static com.google.android.gms.internal.play_billing.C4763f2 b() {
            com.google.android.gms.internal.play_billing.f2 r0 = new com.google.android.gms.internal.play_billing.f2
            r1 = 8
            int[] r2 = new int[r1]
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r3 = 1
            r4 = 0
            r0.<init>(r4, r2, r1, r3)
            return r0
    }

    public final int a() {
            r5 = this;
            int r0 = r5.f54105d
            r1 = -1
            if (r0 != r1) goto L98
            r0 = 0
            r1 = r0
        L7:
            int r2 = r5.f54102a
            if (r0 >= r2) goto L95
            int[] r2 = r5.f54103b
            r2 = r2[r0]
            int r3 = r2 >>> 3
            r2 = r2 & 7
            if (r2 == 0) goto L7c
            r4 = 1
            if (r2 == r4) goto L6a
            r4 = 2
            if (r2 == r4) goto L55
            r4 = 3
            if (r2 == r4) goto L40
            r4 = 5
            if (r2 != r4) goto L35
            int r2 = r3 << 3
            java.lang.Object[] r3 = r5.f54104c
            r3 = r3[r0]
            java.lang.Integer r3 = (java.lang.Integer) r3
            r3.getClass()
            int r2 = com.google.android.gms.internal.play_billing.W0.v(r2)
            int r2 = r2 + 4
        L32:
            int r2 = r2 + r1
            r1 = r2
            goto L91
        L35:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            com.google.android.gms.internal.play_billing.A1 r0 = new com.google.android.gms.internal.play_billing.A1
            r0.<init>()
            r5.<init>(r0)
            throw r5
        L40:
            int r2 = r3 << 3
            int r2 = com.google.android.gms.internal.play_billing.W0.v(r2)
            int r2 = r2 + r2
            java.lang.Object[] r3 = r5.f54104c
            r3 = r3[r0]
            com.google.android.gms.internal.play_billing.f2 r3 = (com.google.android.gms.internal.play_billing.C4763f2) r3
            int r3 = r3.a()
        L51:
            int r3 = r3 + r2
            int r3 = r3 + r1
            r1 = r3
            goto L91
        L55:
            int r2 = r3 << 3
            java.lang.Object[] r3 = r5.f54104c
            r3 = r3[r0]
            com.google.android.gms.internal.play_billing.U0 r3 = (com.google.android.gms.internal.play_billing.U0) r3
            int r2 = com.google.android.gms.internal.play_billing.W0.v(r2)
            int r3 = r3.f()
            int r1 = A.b.a(r3, r3, r2, r1)
            goto L91
        L6a:
            int r2 = r3 << 3
            java.lang.Object[] r3 = r5.f54104c
            r3 = r3[r0]
            java.lang.Long r3 = (java.lang.Long) r3
            r3.getClass()
            int r2 = com.google.android.gms.internal.play_billing.W0.v(r2)
            int r2 = r2 + 8
            goto L32
        L7c:
            int r2 = r3 << 3
            java.lang.Object[] r3 = r5.f54104c
            r3 = r3[r0]
            java.lang.Long r3 = (java.lang.Long) r3
            long r3 = r3.longValue()
            int r2 = com.google.android.gms.internal.play_billing.W0.v(r2)
            int r3 = com.google.android.gms.internal.play_billing.W0.w(r3)
            goto L51
        L91:
            int r0 = r0 + 1
            goto L7
        L95:
            r5.f54105d = r1
            return r1
        L98:
            return r0
    }

    public final void c(int r3, java.lang.Object r4) {
            r2 = this;
            boolean r0 = r2.f54106e
            if (r0 == 0) goto L1a
            int r0 = r2.f54102a
            int r0 = r0 + 1
            r2.e(r0)
            int[] r0 = r2.f54103b
            int r1 = r2.f54102a
            r0[r1] = r3
            java.lang.Object[] r3 = r2.f54104c
            r3[r1] = r4
            int r1 = r1 + 1
            r2.f54102a = r1
            return
        L1a:
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            r2.<init>()
            throw r2
    }

    public final void d(com.google.android.gms.internal.play_billing.Y0 r7) throws java.io.IOException {
            r6 = this;
            int r0 = r6.f54102a
            if (r0 == 0) goto L63
            r0 = 0
        L5:
            int r1 = r6.f54102a
            if (r0 >= r1) goto L63
            int[] r1 = r6.f54103b
            r1 = r1[r0]
            java.lang.Object[] r2 = r6.f54104c
            r2 = r2[r0]
            int r3 = r1 >>> 3
            r1 = r1 & 7
            com.google.android.gms.internal.play_billing.W0 r4 = r7.f54059a
            if (r1 == 0) goto L57
            r5 = 1
            if (r1 == r5) goto L4d
            r5 = 2
            if (r1 == r5) goto L47
            r5 = 3
            if (r1 == r5) goto L3a
            r5 = 5
            if (r1 != r5) goto L2f
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r1 = r2.intValue()
            r4.h(r3, r1)
            goto L60
        L2f:
            java.lang.RuntimeException r6 = new java.lang.RuntimeException
            com.google.android.gms.internal.play_billing.A1 r7 = new com.google.android.gms.internal.play_billing.A1
            r7.<init>()
            r6.<init>(r7)
            throw r6
        L3a:
            r4.q(r3, r5)
            com.google.android.gms.internal.play_billing.f2 r2 = (com.google.android.gms.internal.play_billing.C4763f2) r2
            r2.d(r7)
            r1 = 4
            r4.q(r3, r1)
            goto L60
        L47:
            com.google.android.gms.internal.play_billing.U0 r2 = (com.google.android.gms.internal.play_billing.U0) r2
            r4.f(r3, r2)
            goto L60
        L4d:
            java.lang.Long r2 = (java.lang.Long) r2
            long r1 = r2.longValue()
            r4.j(r3, r1)
            goto L60
        L57:
            java.lang.Long r2 = (java.lang.Long) r2
            long r1 = r2.longValue()
            r4.t(r3, r1)
        L60:
            int r0 = r0 + 1
            goto L5
        L63:
            return
    }

    public final void e(int r4) {
            r3 = this;
            int[] r0 = r3.f54103b
            int r1 = r0.length
            if (r4 <= r1) goto L20
            int r1 = r3.f54102a
            int r2 = r1 / 2
            int r2 = r2 + r1
            if (r2 < r4) goto Ld
            r4 = r2
        Ld:
            r1 = 8
            if (r4 >= r1) goto L12
            r4 = r1
        L12:
            int[] r0 = java.util.Arrays.copyOf(r0, r4)
            r3.f54103b = r0
            java.lang.Object[] r0 = r3.f54104c
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r0, r4)
            r3.f54104c = r4
        L20:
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
            boolean r2 = r9 instanceof com.google.android.gms.internal.play_billing.C4763f2
            if (r2 != 0) goto Ld
            return r1
        Ld:
            com.google.android.gms.internal.play_billing.f2 r9 = (com.google.android.gms.internal.play_billing.C4763f2) r9
            int r2 = r8.f54102a
            int r3 = r9.f54102a
            if (r2 != r3) goto L3d
            int[] r3 = r8.f54103b
            int[] r4 = r9.f54103b
            r5 = r1
        L1a:
            if (r5 >= r2) goto L26
            r6 = r3[r5]
            r7 = r4[r5]
            if (r6 == r7) goto L23
            goto L3d
        L23:
            int r5 = r5 + 1
            goto L1a
        L26:
            java.lang.Object[] r2 = r8.f54104c
            java.lang.Object[] r9 = r9.f54104c
            int r8 = r8.f54102a
            r3 = r1
        L2d:
            if (r3 >= r8) goto L3c
            r4 = r2[r3]
            r5 = r9[r3]
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L3d
            int r3 = r3 + 1
            goto L2d
        L3c:
            return r0
        L3d:
            return r1
    }

    public final int hashCode() {
            r8 = this;
            int r0 = r8.f54102a
            int r1 = r0 + 527
            int[] r2 = r8.f54103b
            r3 = 0
            r4 = 17
            r5 = r3
            r6 = r4
        Lb:
            if (r5 >= r0) goto L15
            int r6 = r6 * 31
            r7 = r2[r5]
            int r6 = r6 + r7
            int r5 = r5 + 1
            goto Lb
        L15:
            r0 = 31
            int r0 = H4.b.a(r1, r0, r6, r0)
            java.lang.Object[] r1 = r8.f54104c
            int r8 = r8.f54102a
        L1f:
            if (r3 >= r8) goto L2d
            int r4 = r4 * 31
            r2 = r1[r3]
            int r2 = r2.hashCode()
            int r4 = r4 + r2
            int r3 = r3 + 1
            goto L1f
        L2d:
            int r0 = r0 + r4
            return r0
    }
}
