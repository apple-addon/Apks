package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2847u extends androidx.datastore.preferences.protobuf.AbstractC2830c<java.lang.Float> implements java.util.RandomAccess, androidx.datastore.preferences.protobuf.a0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float[] f30761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f30762c;

    static {
            androidx.datastore.preferences.protobuf.u r0 = new androidx.datastore.preferences.protobuf.u
            r1 = 0
            float[] r2 = new float[r1]
            r0.<init>(r2, r1, r1)
            return
    }

    public C2847u() {
            r3 = this;
            r0 = 10
            float[] r0 = new float[r0]
            r1 = 0
            r2 = 1
            r3.<init>(r0, r1, r2)
            return
    }

    public C2847u(float[] r1, int r2, boolean r3) {
            r0 = this;
            r0.<init>(r3)
            r0.f30761b = r1
            r0.f30762c = r2
            return
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int r6, java.lang.Object r7) {
            r5 = this;
            java.lang.Float r7 = (java.lang.Float) r7
            float r7 = r7.floatValue()
            r5.d()
            if (r6 < 0) goto L43
            int r0 = r5.f30762c
            if (r6 > r0) goto L43
            float[] r1 = r5.f30761b
            int r2 = r1.length
            r3 = 1
            if (r0 >= r2) goto L1c
            int r2 = r6 + 1
            int r0 = r0 - r6
            java.lang.System.arraycopy(r1, r6, r1, r2, r0)
            goto L34
        L1c:
            r2 = 3
            r4 = 2
            int r0 = J3.F.a(r0, r2, r4, r3)
            float[] r0 = new float[r0]
            r2 = 0
            java.lang.System.arraycopy(r1, r2, r0, r2, r6)
            float[] r1 = r5.f30761b
            int r2 = r6 + 1
            int r4 = r5.f30762c
            int r4 = r4 - r6
            java.lang.System.arraycopy(r1, r6, r0, r2, r4)
            r5.f30761b = r0
        L34:
            float[] r0 = r5.f30761b
            r0[r6] = r7
            int r6 = r5.f30762c
            int r6 = r6 + r3
            r5.f30762c = r6
            int r6 = r5.modCount
            int r6 = r6 + r3
            r5.modCount = r6
            return
        L43:
            java.lang.IndexOutOfBoundsException r7 = new java.lang.IndexOutOfBoundsException
            java.lang.String r0 = "Index:"
            java.lang.String r1 = ", Size:"
            java.lang.StringBuilder r6 = J3.C1334e.c(r6, r0, r1)
            int r5 = r5.f30762c
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            r7.<init>(r5)
            throw r7
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(java.lang.Object r1) {
            r0 = this;
            java.lang.Float r1 = (java.lang.Float) r1
            float r1 = r1.floatValue()
            r0.e(r1)
            r0 = 1
            return r0
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2830c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(java.util.Collection<? extends java.lang.Float> r6) {
            r5 = this;
            r5.d()
            java.nio.charset.Charset r0 = androidx.datastore.preferences.protobuf.C2851y.f30768a
            r6.getClass()
            boolean r0 = r6 instanceof androidx.datastore.preferences.protobuf.C2847u
            if (r0 != 0) goto L11
            boolean r5 = super.addAll(r6)
            return r5
        L11:
            androidx.datastore.preferences.protobuf.u r6 = (androidx.datastore.preferences.protobuf.C2847u) r6
            int r0 = r6.f30762c
            r1 = 0
            if (r0 != 0) goto L19
            return r1
        L19:
            int r2 = r5.f30762c
            r3 = 2147483647(0x7fffffff, float:NaN)
            int r3 = r3 - r2
            if (r3 < r0) goto L41
            int r2 = r2 + r0
            float[] r0 = r5.f30761b
            int r3 = r0.length
            if (r2 <= r3) goto L2d
            float[] r0 = java.util.Arrays.copyOf(r0, r2)
            r5.f30761b = r0
        L2d:
            float[] r0 = r6.f30761b
            float[] r3 = r5.f30761b
            int r4 = r5.f30762c
            int r6 = r6.f30762c
            java.lang.System.arraycopy(r0, r1, r3, r4, r6)
            r5.f30762c = r2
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

    public final void e(float r6) {
            r5 = this;
            r5.d()
            int r0 = r5.f30762c
            float[] r1 = r5.f30761b
            int r2 = r1.length
            if (r0 != r2) goto L19
            r2 = 3
            r3 = 2
            r4 = 1
            int r2 = J3.F.a(r0, r2, r3, r4)
            float[] r2 = new float[r2]
            r3 = 0
            java.lang.System.arraycopy(r1, r3, r2, r3, r0)
            r5.f30761b = r2
        L19:
            float[] r0 = r5.f30761b
            int r1 = r5.f30762c
            int r2 = r1 + 1
            r5.f30762c = r2
            r0[r1] = r6
            return
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2830c, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(java.lang.Object r6) {
            r5 = this;
            r0 = 1
            if (r5 != r6) goto L4
            return r0
        L4:
            boolean r1 = r6 instanceof androidx.datastore.preferences.protobuf.C2847u
            if (r1 != 0) goto Ld
            boolean r5 = super.equals(r6)
            return r5
        Ld:
            androidx.datastore.preferences.protobuf.u r6 = (androidx.datastore.preferences.protobuf.C2847u) r6
            int r1 = r5.f30762c
            int r2 = r6.f30762c
            r3 = 0
            if (r1 == r2) goto L17
            return r3
        L17:
            float[] r6 = r6.f30761b
            r1 = r3
        L1a:
            int r2 = r5.f30762c
            if (r1 >= r2) goto L32
            float[] r2 = r5.f30761b
            r2 = r2[r1]
            int r2 = java.lang.Float.floatToIntBits(r2)
            r4 = r6[r1]
            int r4 = java.lang.Float.floatToIntBits(r4)
            if (r2 == r4) goto L2f
            return r3
        L2f:
            int r1 = r1 + 1
            goto L1a
        L32:
            return r0
    }

    public final void f(int r4) {
            r3 = this;
            if (r4 < 0) goto L7
            int r0 = r3.f30762c
            if (r4 >= r0) goto L7
            return
        L7:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = "Index:"
            java.lang.String r2 = ", Size:"
            java.lang.StringBuilder r4 = J3.C1334e.c(r4, r1, r2)
            int r3 = r3.f30762c
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r0.<init>(r3)
            throw r0
    }

    @Override // java.util.AbstractList, java.util.List
    public final java.lang.Object get(int r1) {
            r0 = this;
            r0.f(r1)
            float[] r0 = r0.f30761b
            r0 = r0[r1]
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            return r0
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2830c, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
            r3 = this;
            r0 = 1
            r1 = 0
        L2:
            int r2 = r3.f30762c
            if (r1 >= r2) goto L14
            int r0 = r0 * 31
            float[] r2 = r3.f30761b
            r2 = r2[r1]
            int r2 = java.lang.Float.floatToIntBits(r2)
            int r0 = r0 + r2
            int r1 = r1 + 1
            goto L2
        L14:
            return r0
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(java.lang.Object r5) {
            r4 = this;
            boolean r0 = r5 instanceof java.lang.Float
            r1 = -1
            if (r0 != 0) goto L6
            return r1
        L6:
            java.lang.Float r5 = (java.lang.Float) r5
            float r5 = r5.floatValue()
            int r0 = r4.f30762c
            r2 = 0
        Lf:
            if (r2 >= r0) goto L1d
            float[] r3 = r4.f30761b
            r3 = r3[r2]
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto L1a
            return r2
        L1a:
            int r2 = r2 + 1
            goto Lf
        L1d:
            return r1
    }

    @Override // androidx.datastore.preferences.protobuf.C2851y.c
    public final androidx.datastore.preferences.protobuf.C2851y.c k(int r3) {
            r2 = this;
            int r0 = r2.f30762c
            if (r3 < r0) goto L13
            androidx.datastore.preferences.protobuf.u r0 = new androidx.datastore.preferences.protobuf.u
            float[] r1 = r2.f30761b
            float[] r3 = java.util.Arrays.copyOf(r1, r3)
            int r2 = r2.f30762c
            r1 = 1
            r0.<init>(r3, r2, r1)
            return r0
        L13:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            r2.<init>()
            throw r2
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2830c, java.util.AbstractList, java.util.List
    public final java.lang.Object remove(int r5) {
            r4 = this;
            r4.d()
            r4.f(r5)
            float[] r0 = r4.f30761b
            r1 = r0[r5]
            int r2 = r4.f30762c
            int r3 = r2 + (-1)
            if (r5 >= r3) goto L18
            int r3 = r5 + 1
            int r2 = r2 - r5
            int r2 = r2 + (-1)
            java.lang.System.arraycopy(r0, r3, r0, r5, r2)
        L18:
            int r5 = r4.f30762c
            int r5 = r5 + (-1)
            r4.f30762c = r5
            int r5 = r4.modCount
            int r5 = r5 + 1
            r4.modCount = r5
            java.lang.Float r4 = java.lang.Float.valueOf(r1)
            return r4
    }

    @Override // java.util.AbstractList
    public final void removeRange(int r3, int r4) {
            r2 = this;
            r2.d()
            if (r4 < r3) goto L1a
            float[] r0 = r2.f30761b
            int r1 = r2.f30762c
            int r1 = r1 - r4
            java.lang.System.arraycopy(r0, r4, r0, r3, r1)
            int r0 = r2.f30762c
            int r4 = r4 - r3
            int r0 = r0 - r4
            r2.f30762c = r0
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
    public final java.lang.Object set(int r2, java.lang.Object r3) {
            r1 = this;
            java.lang.Float r3 = (java.lang.Float) r3
            float r3 = r3.floatValue()
            r1.d()
            r1.f(r2)
            float[] r1 = r1.f30761b
            r0 = r1[r2]
            r1[r2] = r3
            java.lang.Float r1 = java.lang.Float.valueOf(r0)
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
            r0 = this;
            int r0 = r0.f30762c
            return r0
    }
}
