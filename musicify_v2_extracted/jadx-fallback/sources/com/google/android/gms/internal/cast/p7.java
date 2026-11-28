package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p7 extends com.google.android.gms.internal.cast.AbstractC4447l6 implements java.util.RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.lang.Object[] f53244d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.google.android.gms.internal.cast.p7 f53245e = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Object[] f53246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f53247c;

    static {
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            com.google.android.gms.internal.cast.p7.f53244d = r1
            com.google.android.gms.internal.cast.p7 r2 = new com.google.android.gms.internal.cast.p7
            r2.<init>(r1, r0, r0)
            com.google.android.gms.internal.cast.p7.f53245e = r2
            return
    }

    public p7() {
            r3 = this;
            java.lang.Object[] r0 = com.google.android.gms.internal.cast.p7.f53244d
            r1 = 0
            r2 = 1
            r3.<init>(r0, r1, r2)
            return
    }

    public p7(java.lang.Object[] r1, int r2, boolean r3) {
            r0 = this;
            r0.<init>(r3)
            r0.f53246b = r1
            r0.f53247c = r2
            return
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int r7, java.lang.Object r8) {
            r6 = this;
            r6.d()
            if (r7 < 0) goto L3f
            int r0 = r6.f53247c
            if (r7 > r0) goto L3f
            int r1 = r7 + 1
            java.lang.Object[] r2 = r6.f53246b
            int r3 = r2.length
            r4 = 1
            if (r0 >= r3) goto L16
            int r0 = r0 - r7
            java.lang.System.arraycopy(r2, r7, r2, r1, r0)
            goto L30
        L16:
            r0 = 3
            r2 = 2
            r5 = 10
            int r0 = J3.C1346k.a(r3, r0, r2, r4, r5)
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.Object[] r2 = r6.f53246b
            r3 = 0
            java.lang.System.arraycopy(r2, r3, r0, r3, r7)
            java.lang.Object[] r2 = r6.f53246b
            int r3 = r6.f53247c
            int r3 = r3 - r7
            java.lang.System.arraycopy(r2, r7, r0, r1, r3)
            r6.f53246b = r0
        L30:
            java.lang.Object[] r0 = r6.f53246b
            r0[r7] = r8
            int r7 = r6.f53247c
            int r7 = r7 + r4
            r6.f53247c = r7
            int r7 = r6.modCount
            int r7 = r7 + r4
            r6.modCount = r7
            return
        L3f:
            java.lang.IndexOutOfBoundsException r8 = new java.lang.IndexOutOfBoundsException
            int r6 = r6.f53247c
            java.lang.String r0 = "Index:"
            java.lang.String r1 = ", Size:"
            r2 = 13
            java.lang.String r6 = com.google.android.gms.internal.cast.U1.a(r6, r7, r2, r0, r1)
            r8.<init>(r6)
            throw r8
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(java.lang.Object r6) {
            r5 = this;
            r5.d()
            int r0 = r5.f53247c
            java.lang.Object[] r1 = r5.f53246b
            int r1 = r1.length
            r2 = 1
            if (r0 != r1) goto L1b
            r0 = 3
            r3 = 2
            r4 = 10
            int r0 = J3.C1346k.a(r1, r0, r3, r2, r4)
            java.lang.Object[] r1 = r5.f53246b
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r1, r0)
            r5.f53246b = r0
        L1b:
            java.lang.Object[] r0 = r5.f53246b
            int r1 = r5.f53247c
            int r3 = r1 + 1
            r5.f53247c = r3
            r0[r1] = r6
            int r6 = r5.modCount
            int r6 = r6 + r2
            r5.modCount = r6
            return r2
    }

    public final void e(int r5) {
            r4 = this;
            if (r5 < 0) goto L7
            int r0 = r4.f53247c
            if (r5 >= r0) goto L7
            return
        L7:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            int r4 = r4.f53247c
            java.lang.String r1 = "Index:"
            java.lang.String r2 = ", Size:"
            r3 = 13
            java.lang.String r4 = com.google.android.gms.internal.cast.U1.a(r4, r5, r3, r1, r2)
            r0.<init>(r4)
            throw r0
    }

    @Override // java.util.AbstractList, java.util.List
    public final java.lang.Object get(int r1) {
            r0 = this;
            r0.e(r1)
            java.lang.Object[] r0 = r0.f53246b
            r0 = r0[r1]
            return r0
    }

    @Override // com.google.android.gms.internal.cast.P6
    public final /* bridge */ /* synthetic */ com.google.android.gms.internal.cast.P6 m(int r3) {
            r2 = this;
            int r0 = r2.f53247c
            if (r3 < r0) goto L18
            if (r3 != 0) goto L9
            java.lang.Object[] r3 = com.google.android.gms.internal.cast.p7.f53244d
            goto Lf
        L9:
            java.lang.Object[] r0 = r2.f53246b
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r0, r3)
        Lf:
            com.google.android.gms.internal.cast.p7 r0 = new com.google.android.gms.internal.cast.p7
            int r2 = r2.f53247c
            r1 = 1
            r0.<init>(r3, r2, r1)
            return r0
        L18:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            r2.<init>()
            throw r2
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4447l6, java.util.AbstractList, java.util.List
    public final java.lang.Object remove(int r5) {
            r4 = this;
            r4.d()
            r4.e(r5)
            java.lang.Object[] r0 = r4.f53246b
            r1 = r0[r5]
            int r2 = r4.f53247c
            int r3 = r2 + (-1)
            if (r5 >= r3) goto L18
            int r3 = r5 + 1
            int r2 = r2 - r5
            int r2 = r2 + (-1)
            java.lang.System.arraycopy(r0, r3, r0, r5, r2)
        L18:
            int r5 = r4.f53247c
            int r5 = r5 + (-1)
            r4.f53247c = r5
            int r5 = r4.modCount
            int r5 = r5 + 1
            r4.modCount = r5
            return r1
    }

    @Override // java.util.AbstractList, java.util.List
    public final java.lang.Object set(int r3, java.lang.Object r4) {
            r2 = this;
            r2.d()
            r2.e(r3)
            java.lang.Object[] r0 = r2.f53246b
            r1 = r0[r3]
            r0[r3] = r4
            int r3 = r2.modCount
            int r3 = r3 + 1
            r2.modCount = r3
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
            r0 = this;
            int r0 = r0.f53247c
            return r0
    }
}
