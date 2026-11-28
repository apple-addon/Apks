package com.google.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class T extends com.google.protobuf.AbstractC4882d<java.lang.Long> implements com.google.protobuf.K.i, java.util.RandomAccess, com.google.protobuf.InterfaceC4914t0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.google.protobuf.T f55819d = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long[] f55820b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f55821c;

    static {
            com.google.protobuf.T r0 = new com.google.protobuf.T
            r1 = 0
            long[] r2 = new long[r1]
            r0.<init>(r2, r1)
            com.google.protobuf.T.f55819d = r0
            r0.f55848a = r1
            return
    }

    public T() {
            r2 = this;
            r0 = 10
            long[] r0 = new long[r0]
            r1 = 0
            r2.<init>(r0, r1)
            return
    }

    public T(long[] r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f55820b = r1
            r0.f55821c = r2
            return
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int r7, java.lang.Object r8) {
            r6 = this;
            java.lang.Long r8 = (java.lang.Long) r8
            long r0 = r8.longValue()
            r6.d()
            if (r7 < 0) goto L43
            int r8 = r6.f55821c
            if (r7 > r8) goto L43
            long[] r2 = r6.f55820b
            int r3 = r2.length
            r4 = 1
            if (r8 >= r3) goto L1c
            int r3 = r7 + 1
            int r8 = r8 - r7
            java.lang.System.arraycopy(r2, r7, r2, r3, r8)
            goto L34
        L1c:
            r3 = 3
            r5 = 2
            int r8 = J3.F.a(r8, r3, r5, r4)
            long[] r8 = new long[r8]
            r3 = 0
            java.lang.System.arraycopy(r2, r3, r8, r3, r7)
            long[] r2 = r6.f55820b
            int r3 = r7 + 1
            int r5 = r6.f55821c
            int r5 = r5 - r7
            java.lang.System.arraycopy(r2, r7, r8, r3, r5)
            r6.f55820b = r8
        L34:
            long[] r8 = r6.f55820b
            r8[r7] = r0
            int r7 = r6.f55821c
            int r7 = r7 + r4
            r6.f55821c = r7
            int r7 = r6.modCount
            int r7 = r7 + r4
            r6.modCount = r7
            return
        L43:
            java.lang.IndexOutOfBoundsException r8 = new java.lang.IndexOutOfBoundsException
            java.lang.String r0 = "Index:"
            java.lang.String r1 = ", Size:"
            java.lang.StringBuilder r7 = J3.C1334e.c(r7, r0, r1)
            int r6 = r6.f55821c
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            r8.<init>(r6)
            throw r8
    }

    @Override // com.google.protobuf.AbstractC4882d, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(java.lang.Object r3) {
            r2 = this;
            java.lang.Long r3 = (java.lang.Long) r3
            long r0 = r3.longValue()
            r2.e(r0)
            r2 = 1
            return r2
    }

    @Override // com.google.protobuf.AbstractC4882d, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(java.util.Collection<? extends java.lang.Long> r6) {
            r5 = this;
            r5.d()
            java.nio.charset.Charset r0 = com.google.protobuf.K.f55772a
            r6.getClass()
            boolean r0 = r6 instanceof com.google.protobuf.T
            if (r0 != 0) goto L11
            boolean r5 = super.addAll(r6)
            return r5
        L11:
            com.google.protobuf.T r6 = (com.google.protobuf.T) r6
            int r0 = r6.f55821c
            r1 = 0
            if (r0 != 0) goto L19
            return r1
        L19:
            int r2 = r5.f55821c
            r3 = 2147483647(0x7fffffff, float:NaN)
            int r3 = r3 - r2
            if (r3 < r0) goto L41
            int r2 = r2 + r0
            long[] r0 = r5.f55820b
            int r3 = r0.length
            if (r2 <= r3) goto L2d
            long[] r0 = java.util.Arrays.copyOf(r0, r2)
            r5.f55820b = r0
        L2d:
            long[] r0 = r6.f55820b
            long[] r3 = r5.f55820b
            int r4 = r5.f55821c
            int r6 = r6.f55821c
            java.lang.System.arraycopy(r0, r1, r3, r4, r6)
            r5.f55821c = r2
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

    public final void e(long r6) {
            r5 = this;
            r5.d()
            int r0 = r5.f55821c
            long[] r1 = r5.f55820b
            int r2 = r1.length
            if (r0 != r2) goto L19
            r2 = 3
            r3 = 2
            r4 = 1
            int r2 = J3.F.a(r0, r2, r3, r4)
            long[] r2 = new long[r2]
            r3 = 0
            java.lang.System.arraycopy(r1, r3, r2, r3, r0)
            r5.f55820b = r2
        L19:
            long[] r0 = r5.f55820b
            int r1 = r5.f55821c
            int r2 = r1 + 1
            r5.f55821c = r2
            r0[r1] = r6
            return
    }

    @Override // com.google.protobuf.AbstractC4882d, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(java.lang.Object r9) {
            r8 = this;
            r0 = 1
            if (r8 != r9) goto L4
            return r0
        L4:
            boolean r1 = r9 instanceof com.google.protobuf.T
            if (r1 != 0) goto Ld
            boolean r8 = super.equals(r9)
            return r8
        Ld:
            com.google.protobuf.T r9 = (com.google.protobuf.T) r9
            int r1 = r8.f55821c
            int r2 = r9.f55821c
            r3 = 0
            if (r1 == r2) goto L17
            return r3
        L17:
            long[] r9 = r9.f55820b
            r1 = r3
        L1a:
            int r2 = r8.f55821c
            if (r1 >= r2) goto L2c
            long[] r2 = r8.f55820b
            r4 = r2[r1]
            r6 = r9[r1]
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 == 0) goto L29
            return r3
        L29:
            int r1 = r1 + 1
            goto L1a
        L2c:
            return r0
    }

    public final void f(int r4) {
            r3 = this;
            if (r4 < 0) goto L7
            int r0 = r3.f55821c
            if (r4 >= r0) goto L7
            return
        L7:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = "Index:"
            java.lang.String r2 = ", Size:"
            java.lang.StringBuilder r4 = J3.C1334e.c(r4, r1, r2)
            int r3 = r3.f55821c
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r0.<init>(r3)
            throw r0
    }

    public final long g(int r1) {
            r0 = this;
            r0.f(r1)
            long[] r0 = r0.f55820b
            r0 = r0[r1]
            return r0
    }

    @Override // java.util.AbstractList, java.util.List
    public final java.lang.Object get(int r1) {
            r0 = this;
            long r0 = r0.g(r1)
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            return r0
    }

    @Override // com.google.protobuf.AbstractC4882d, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
            r4 = this;
            r0 = 1
            r1 = 0
        L2:
            int r2 = r4.f55821c
            if (r1 >= r2) goto L14
            int r0 = r0 * 31
            long[] r2 = r4.f55820b
            r2 = r2[r1]
            int r2 = com.google.protobuf.K.c(r2)
            int r0 = r0 + r2
            int r1 = r1 + 1
            goto L2
        L14:
            return r0
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(java.lang.Object r7) {
            r6 = this;
            boolean r0 = r7 instanceof java.lang.Long
            r1 = -1
            if (r0 != 0) goto L6
            return r1
        L6:
            java.lang.Long r7 = (java.lang.Long) r7
            long r2 = r7.longValue()
            int r7 = r6.f55821c
            r0 = 0
        Lf:
            if (r0 >= r7) goto L1d
            long[] r4 = r6.f55820b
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

    @Override // com.google.protobuf.K.j
    public final com.google.protobuf.K.j<java.lang.Long> k(int r3) {
            r2 = this;
            int r0 = r2.f55821c
            if (r3 < r0) goto L12
            com.google.protobuf.T r0 = new com.google.protobuf.T
            long[] r1 = r2.f55820b
            long[] r3 = java.util.Arrays.copyOf(r1, r3)
            int r2 = r2.f55821c
            r0.<init>(r3, r2)
            return r0
        L12:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            r2.<init>()
            throw r2
    }

    @Override // com.google.protobuf.AbstractC4882d, java.util.AbstractList, java.util.List
    public final java.lang.Object remove(int r6) {
            r5 = this;
            r5.d()
            r5.f(r6)
            long[] r0 = r5.f55820b
            r1 = r0[r6]
            int r3 = r5.f55821c
            int r4 = r3 + (-1)
            if (r6 >= r4) goto L18
            int r4 = r6 + 1
            int r3 = r3 - r6
            int r3 = r3 + (-1)
            java.lang.System.arraycopy(r0, r4, r0, r6, r3)
        L18:
            int r6 = r5.f55821c
            int r6 = r6 + (-1)
            r5.f55821c = r6
            int r6 = r5.modCount
            int r6 = r6 + 1
            r5.modCount = r6
            java.lang.Long r5 = java.lang.Long.valueOf(r1)
            return r5
    }

    @Override // java.util.AbstractList
    public final void removeRange(int r3, int r4) {
            r2 = this;
            r2.d()
            if (r4 < r3) goto L1a
            long[] r0 = r2.f55820b
            int r1 = r2.f55821c
            int r1 = r1 - r4
            java.lang.System.arraycopy(r0, r4, r0, r3, r1)
            int r0 = r2.f55821c
            int r4 = r4 - r3
            int r0 = r0 - r4
            r2.f55821c = r0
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
    public final java.lang.Object set(int r5, java.lang.Object r6) {
            r4 = this;
            java.lang.Long r6 = (java.lang.Long) r6
            long r0 = r6.longValue()
            r4.d()
            r4.f(r5)
            long[] r4 = r4.f55820b
            r2 = r4[r5]
            r4[r5] = r0
            java.lang.Long r4 = java.lang.Long.valueOf(r2)
            return r4
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
            r0 = this;
            int r0 = r0.f55821c
            return r0
    }
}
