package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.x6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4542x6 extends com.google.android.gms.internal.cast.AbstractC4447l6 implements java.util.RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final double[] f53365d = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double[] f53366b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f53367c;

    static {
            r0 = 0
            double[] r1 = new double[r0]
            com.google.android.gms.internal.cast.C4542x6.f53365d = r1
            com.google.android.gms.internal.cast.x6 r2 = new com.google.android.gms.internal.cast.x6
            r2.<init>(r1, r0, r0)
            return
    }

    public C4542x6() {
            r3 = this;
            double[] r0 = com.google.android.gms.internal.cast.C4542x6.f53365d
            r1 = 0
            r2 = 1
            r3.<init>(r0, r1, r2)
            return
    }

    public C4542x6(double[] r1, int r2, boolean r3) {
            r0 = this;
            r0.<init>(r3)
            r0.f53366b = r1
            r0.f53367c = r2
            return
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int r8, java.lang.Object r9) {
            r7 = this;
            java.lang.Double r9 = (java.lang.Double) r9
            double r0 = r9.doubleValue()
            r7.d()
            if (r8 < 0) goto L45
            int r9 = r7.f53367c
            if (r8 > r9) goto L45
            int r2 = r8 + 1
            double[] r3 = r7.f53366b
            int r4 = r3.length
            r5 = 1
            if (r9 >= r4) goto L1c
            int r9 = r9 - r8
            java.lang.System.arraycopy(r3, r8, r3, r2, r9)
            goto L36
        L1c:
            r9 = 3
            r3 = 2
            r6 = 10
            int r9 = J3.C1346k.a(r4, r9, r3, r5, r6)
            double[] r9 = new double[r9]
            double[] r3 = r7.f53366b
            r4 = 0
            java.lang.System.arraycopy(r3, r4, r9, r4, r8)
            double[] r3 = r7.f53366b
            int r4 = r7.f53367c
            int r4 = r4 - r8
            java.lang.System.arraycopy(r3, r8, r9, r2, r4)
            r7.f53366b = r9
        L36:
            double[] r9 = r7.f53366b
            r9[r8] = r0
            int r8 = r7.f53367c
            int r8 = r8 + r5
            r7.f53367c = r8
            int r8 = r7.modCount
            int r8 = r8 + r5
            r7.modCount = r8
            return
        L45:
            java.lang.IndexOutOfBoundsException r9 = new java.lang.IndexOutOfBoundsException
            int r7 = r7.f53367c
            java.lang.String r0 = "Index:"
            java.lang.String r1 = ", Size:"
            r2 = 13
            java.lang.String r7 = com.google.android.gms.internal.cast.U1.a(r7, r8, r2, r0, r1)
            r9.<init>(r7)
            throw r9
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(java.lang.Object r7) {
            r6 = this;
            java.lang.Double r7 = (java.lang.Double) r7
            double r0 = r7.doubleValue()
            r6.d()
            int r7 = r6.f53367c
            double[] r2 = r6.f53366b
            int r2 = r2.length
            r3 = 1
            if (r7 != r2) goto L25
            r7 = 3
            r4 = 2
            r5 = 10
            int r7 = J3.C1346k.a(r2, r7, r4, r3, r5)
            double[] r7 = new double[r7]
            double[] r2 = r6.f53366b
            int r4 = r6.f53367c
            r5 = 0
            java.lang.System.arraycopy(r2, r5, r7, r5, r4)
            r6.f53366b = r7
        L25:
            double[] r7 = r6.f53366b
            int r2 = r6.f53367c
            int r4 = r2 + 1
            r6.f53367c = r4
            r7[r2] = r0
            return r3
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4447l6, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(java.util.Collection r6) {
            r5 = this;
            r5.d()
            java.nio.charset.Charset r0 = com.google.android.gms.internal.cast.Q6.f52973a
            r6.getClass()
            boolean r0 = r6 instanceof com.google.android.gms.internal.cast.C4542x6
            if (r0 != 0) goto L11
            boolean r5 = super.addAll(r6)
            return r5
        L11:
            com.google.android.gms.internal.cast.x6 r6 = (com.google.android.gms.internal.cast.C4542x6) r6
            int r0 = r6.f53367c
            r1 = 0
            if (r0 != 0) goto L19
            return r1
        L19:
            int r2 = r5.f53367c
            r3 = 2147483647(0x7fffffff, float:NaN)
            int r3 = r3 - r2
            if (r3 < r0) goto L41
            int r2 = r2 + r0
            double[] r0 = r5.f53366b
            int r3 = r0.length
            if (r2 <= r3) goto L2d
            double[] r0 = java.util.Arrays.copyOf(r0, r2)
            r5.f53366b = r0
        L2d:
            double[] r0 = r6.f53366b
            double[] r3 = r5.f53366b
            int r4 = r5.f53367c
            int r6 = r6.f53367c
            java.lang.System.arraycopy(r0, r1, r3, r4, r6)
            r5.f53367c = r2
            int r6 = r5.modCount
            r0 = 1
            int r6 = r6 + r0
            r5.modCount = r6
            return r0
        L41:
            java.lang.OutOfMemoryError r5 = new java.lang.OutOfMemoryError
            r5.<init>()
            throw r5
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(java.lang.Object r1) {
            r0 = this;
            int r0 = r0.indexOf(r1)
            r1 = -1
            if (r0 == r1) goto L9
            r0 = 1
            return r0
        L9:
            r0 = 0
            return r0
    }

    public final void e(int r5) {
            r4 = this;
            if (r5 < 0) goto L7
            int r0 = r4.f53367c
            if (r5 >= r0) goto L7
            return
        L7:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            int r4 = r4.f53367c
            java.lang.String r1 = "Index:"
            java.lang.String r2 = ", Size:"
            r3 = 13
            java.lang.String r4 = com.google.android.gms.internal.cast.U1.a(r4, r5, r3, r1, r2)
            r0.<init>(r4)
            throw r0
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4447l6, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(java.lang.Object r9) {
            r8 = this;
            r0 = 1
            if (r8 != r9) goto L4
            return r0
        L4:
            boolean r1 = r9 instanceof com.google.android.gms.internal.cast.C4542x6
            if (r1 != 0) goto Ld
            boolean r8 = super.equals(r9)
            return r8
        Ld:
            com.google.android.gms.internal.cast.x6 r9 = (com.google.android.gms.internal.cast.C4542x6) r9
            int r1 = r8.f53367c
            int r2 = r9.f53367c
            r3 = 0
            if (r1 == r2) goto L17
            return r3
        L17:
            double[] r9 = r9.f53366b
            r1 = r3
        L1a:
            int r2 = r8.f53367c
            if (r1 >= r2) goto L34
            double[] r2 = r8.f53366b
            r4 = r2[r1]
            long r4 = java.lang.Double.doubleToLongBits(r4)
            r6 = r9[r1]
            long r6 = java.lang.Double.doubleToLongBits(r6)
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 == 0) goto L31
            return r3
        L31:
            int r1 = r1 + 1
            goto L1a
        L34:
            return r0
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ java.lang.Object get(int r1) {
            r0 = this;
            r0.e(r1)
            double[] r0 = r0.f53366b
            r0 = r0[r1]
            java.lang.Double r0 = java.lang.Double.valueOf(r0)
            return r0
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4447l6, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
            r7 = this;
            r0 = 0
            r1 = 1
            r2 = r1
        L3:
            int r3 = r7.f53367c
            if (r0 >= r3) goto L1c
            double[] r3 = r7.f53366b
            r3 = r3[r0]
            long r3 = java.lang.Double.doubleToLongBits(r3)
            int r2 = r2 * 31
            java.nio.charset.Charset r5 = com.google.android.gms.internal.cast.Q6.f52973a
            r5 = 32
            long r5 = r3 >>> r5
            long r3 = r3 ^ r5
            int r3 = (int) r3
            int r2 = r2 + r3
            int r0 = r0 + r1
            goto L3
        L1c:
            return r2
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(java.lang.Object r7) {
            r6 = this;
            boolean r0 = r7 instanceof java.lang.Double
            r1 = -1
            if (r0 != 0) goto L6
            return r1
        L6:
            java.lang.Double r7 = (java.lang.Double) r7
            double r2 = r7.doubleValue()
            int r7 = r6.f53367c
            r0 = 0
        Lf:
            if (r0 >= r7) goto L1d
            double[] r4 = r6.f53366b
            r4 = r4[r0]
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 != 0) goto L1a
            return r0
        L1a:
            int r0 = r0 + 1
            goto Lf
        L1d:
            return r1
    }

    @Override // com.google.android.gms.internal.cast.P6
    public final com.google.android.gms.internal.cast.P6 m(int r3) {
            r2 = this;
            int r0 = r2.f53367c
            if (r3 < r0) goto L18
            if (r3 != 0) goto L9
            double[] r3 = com.google.android.gms.internal.cast.C4542x6.f53365d
            goto Lf
        L9:
            double[] r0 = r2.f53366b
            double[] r3 = java.util.Arrays.copyOf(r0, r3)
        Lf:
            com.google.android.gms.internal.cast.x6 r0 = new com.google.android.gms.internal.cast.x6
            int r2 = r2.f53367c
            r1 = 1
            r0.<init>(r3, r2, r1)
            return r0
        L18:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            r2.<init>()
            throw r2
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4447l6, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ java.lang.Object remove(int r6) {
            r5 = this;
            r5.d()
            r5.e(r6)
            double[] r0 = r5.f53366b
            r1 = r0[r6]
            int r3 = r5.f53367c
            int r4 = r3 + (-1)
            if (r6 >= r4) goto L18
            int r4 = r6 + 1
            int r3 = r3 - r6
            int r3 = r3 + (-1)
            java.lang.System.arraycopy(r0, r4, r0, r6, r3)
        L18:
            int r6 = r5.f53367c
            int r6 = r6 + (-1)
            r5.f53367c = r6
            int r6 = r5.modCount
            int r6 = r6 + 1
            r5.modCount = r6
            java.lang.Double r5 = java.lang.Double.valueOf(r1)
            return r5
    }

    @Override // java.util.AbstractList
    public final void removeRange(int r3, int r4) {
            r2 = this;
            r2.d()
            if (r4 < r3) goto L1a
            double[] r0 = r2.f53366b
            int r1 = r2.f53367c
            int r1 = r1 - r4
            java.lang.System.arraycopy(r0, r4, r0, r3, r1)
            int r0 = r2.f53367c
            int r4 = r4 - r3
            int r0 = r0 - r4
            r2.f53367c = r0
            int r3 = r2.modCount
            int r3 = r3 + 1
            r2.modCount = r3
            return
        L1a:
            java.lang.IndexOutOfBoundsException r2 = new java.lang.IndexOutOfBoundsException
            java.lang.String r3 = "toIndex < fromIndex"
            r2.<init>(r3)
            throw r2
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ java.lang.Object set(int r5, java.lang.Object r6) {
            r4 = this;
            java.lang.Double r6 = (java.lang.Double) r6
            double r0 = r6.doubleValue()
            r4.d()
            r4.e(r5)
            double[] r4 = r4.f53366b
            r2 = r4[r5]
            r4[r5] = r0
            java.lang.Double r4 = java.lang.Double.valueOf(r2)
            return r4
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
            r0 = this;
            int r0 = r0.f53367c
            return r0
    }
}
