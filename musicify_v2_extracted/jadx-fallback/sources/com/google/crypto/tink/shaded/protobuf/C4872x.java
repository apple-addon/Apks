package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4872x extends com.google.crypto.tink.shaded.protobuf.AbstractC4852c<java.lang.Integer> implements java.util.RandomAccess, com.google.crypto.tink.shaded.protobuf.Z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f55536b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f55537c;

    static {
            com.google.crypto.tink.shaded.protobuf.x r0 = new com.google.crypto.tink.shaded.protobuf.x
            r1 = 0
            int[] r2 = new int[r1]
            r0.<init>(r2, r1)
            r0.f55419a = r1
            return
    }

    public C4872x() {
            r2 = this;
            r0 = 10
            int[] r0 = new int[r0]
            r1 = 0
            r2.<init>(r0, r1)
            return
    }

    public C4872x(int[] r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f55536b = r1
            r0.f55537c = r2
            return
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int r6, java.lang.Object r7) {
            r5 = this;
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            r5.d()
            if (r6 < 0) goto L43
            int r0 = r5.f55537c
            if (r6 > r0) goto L43
            int[] r1 = r5.f55536b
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
            int[] r0 = new int[r0]
            r2 = 0
            java.lang.System.arraycopy(r1, r2, r0, r2, r6)
            int[] r1 = r5.f55536b
            int r2 = r6 + 1
            int r4 = r5.f55537c
            int r4 = r4 - r6
            java.lang.System.arraycopy(r1, r6, r0, r2, r4)
            r5.f55536b = r0
        L34:
            int[] r0 = r5.f55536b
            r0[r6] = r7
            int r6 = r5.f55537c
            int r6 = r6 + r3
            r5.f55537c = r6
            int r6 = r5.modCount
            int r6 = r6 + r3
            r5.modCount = r6
            return
        L43:
            java.lang.IndexOutOfBoundsException r7 = new java.lang.IndexOutOfBoundsException
            java.lang.String r0 = "Index:"
            java.lang.String r1 = ", Size:"
            java.lang.StringBuilder r6 = J3.C1334e.c(r6, r0, r1)
            int r5 = r5.f55537c
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            r7.<init>(r5)
            throw r7
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4852c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(java.lang.Object r1) {
            r0 = this;
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            r0.e(r1)
            r0 = 1
            return r0
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4852c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(java.util.Collection<? extends java.lang.Integer> r6) {
            r5 = this;
            r5.d()
            java.nio.charset.Charset r0 = com.google.crypto.tink.shaded.protobuf.C4873y.f55538a
            r6.getClass()
            boolean r0 = r6 instanceof com.google.crypto.tink.shaded.protobuf.C4872x
            if (r0 != 0) goto L11
            boolean r5 = super.addAll(r6)
            return r5
        L11:
            com.google.crypto.tink.shaded.protobuf.x r6 = (com.google.crypto.tink.shaded.protobuf.C4872x) r6
            int r0 = r6.f55537c
            r1 = 0
            if (r0 != 0) goto L19
            return r1
        L19:
            int r2 = r5.f55537c
            r3 = 2147483647(0x7fffffff, float:NaN)
            int r3 = r3 - r2
            if (r3 < r0) goto L41
            int r2 = r2 + r0
            int[] r0 = r5.f55536b
            int r3 = r0.length
            if (r2 <= r3) goto L2d
            int[] r0 = java.util.Arrays.copyOf(r0, r2)
            r5.f55536b = r0
        L2d:
            int[] r0 = r6.f55536b
            int[] r3 = r5.f55536b
            int r4 = r5.f55537c
            int r6 = r6.f55537c
            java.lang.System.arraycopy(r0, r1, r3, r4, r6)
            r5.f55537c = r2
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

    public final void e(int r6) {
            r5 = this;
            r5.d()
            int r0 = r5.f55537c
            int[] r1 = r5.f55536b
            int r2 = r1.length
            if (r0 != r2) goto L19
            r2 = 3
            r3 = 2
            r4 = 1
            int r2 = J3.F.a(r0, r2, r3, r4)
            int[] r2 = new int[r2]
            r3 = 0
            java.lang.System.arraycopy(r1, r3, r2, r3, r0)
            r5.f55536b = r2
        L19:
            int[] r0 = r5.f55536b
            int r1 = r5.f55537c
            int r2 = r1 + 1
            r5.f55537c = r2
            r0[r1] = r6
            return
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4852c, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(java.lang.Object r6) {
            r5 = this;
            r0 = 1
            if (r5 != r6) goto L4
            return r0
        L4:
            boolean r1 = r6 instanceof com.google.crypto.tink.shaded.protobuf.C4872x
            if (r1 != 0) goto Ld
            boolean r5 = super.equals(r6)
            return r5
        Ld:
            com.google.crypto.tink.shaded.protobuf.x r6 = (com.google.crypto.tink.shaded.protobuf.C4872x) r6
            int r1 = r5.f55537c
            int r2 = r6.f55537c
            r3 = 0
            if (r1 == r2) goto L17
            return r3
        L17:
            int[] r6 = r6.f55536b
            r1 = r3
        L1a:
            int r2 = r5.f55537c
            if (r1 >= r2) goto L2a
            int[] r2 = r5.f55536b
            r2 = r2[r1]
            r4 = r6[r1]
            if (r2 == r4) goto L27
            return r3
        L27:
            int r1 = r1 + 1
            goto L1a
        L2a:
            return r0
    }

    public final void f(int r4) {
            r3 = this;
            if (r4 < 0) goto L7
            int r0 = r3.f55537c
            if (r4 >= r0) goto L7
            return
        L7:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = "Index:"
            java.lang.String r2 = ", Size:"
            java.lang.StringBuilder r4 = J3.C1334e.c(r4, r1, r2)
            int r3 = r3.f55537c
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r0.<init>(r3)
            throw r0
    }

    @Override // java.util.AbstractList, java.util.List
    public final java.lang.Object get(int r1) {
            r0 = this;
            r0.f(r1)
            int[] r0 = r0.f55536b
            r0 = r0[r1]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4852c, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
            r3 = this;
            r0 = 1
            r1 = 0
        L2:
            int r2 = r3.f55537c
            if (r1 >= r2) goto L10
            int r0 = r0 * 31
            int[] r2 = r3.f55536b
            r2 = r2[r1]
            int r0 = r0 + r2
            int r1 = r1 + 1
            goto L2
        L10:
            return r0
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C4873y.d
    public final com.google.crypto.tink.shaded.protobuf.C4873y.d k(int r3) {
            r2 = this;
            int r0 = r2.f55537c
            if (r3 < r0) goto L12
            com.google.crypto.tink.shaded.protobuf.x r0 = new com.google.crypto.tink.shaded.protobuf.x
            int[] r1 = r2.f55536b
            int[] r3 = java.util.Arrays.copyOf(r1, r3)
            int r2 = r2.f55537c
            r0.<init>(r3, r2)
            return r0
        L12:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            r2.<init>()
            throw r2
    }

    @Override // java.util.AbstractList, java.util.List
    public final java.lang.Object remove(int r5) {
            r4 = this;
            r4.d()
            r4.f(r5)
            int[] r0 = r4.f55536b
            r1 = r0[r5]
            int r2 = r4.f55537c
            int r3 = r2 + (-1)
            if (r5 >= r3) goto L18
            int r3 = r5 + 1
            int r2 = r2 - r5
            int r2 = r2 + (-1)
            java.lang.System.arraycopy(r0, r3, r0, r5, r2)
        L18:
            int r5 = r4.f55537c
            int r5 = r5 + (-1)
            r4.f55537c = r5
            int r5 = r4.modCount
            int r5 = r5 + 1
            r4.modCount = r5
            java.lang.Integer r4 = java.lang.Integer.valueOf(r1)
            return r4
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4852c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(java.lang.Object r5) {
            r4 = this;
            r4.d()
            r0 = 0
            r1 = r0
        L5:
            int r2 = r4.f55537c
            if (r1 >= r2) goto L31
            int[] r2 = r4.f55536b
            r2 = r2[r1]
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            boolean r2 = r5.equals(r2)
            if (r2 == 0) goto L2e
            int[] r5 = r4.f55536b
            int r0 = r1 + 1
            int r2 = r4.f55537c
            int r2 = r2 - r1
            r3 = 1
            int r2 = r2 - r3
            java.lang.System.arraycopy(r5, r0, r5, r1, r2)
            int r5 = r4.f55537c
            int r5 = r5 - r3
            r4.f55537c = r5
            int r5 = r4.modCount
            int r5 = r5 + r3
            r4.modCount = r5
            return r3
        L2e:
            int r1 = r1 + 1
            goto L5
        L31:
            return r0
    }

    @Override // java.util.AbstractList
    public final void removeRange(int r3, int r4) {
            r2 = this;
            r2.d()
            if (r4 < r3) goto L1a
            int[] r0 = r2.f55536b
            int r1 = r2.f55537c
            int r1 = r1 - r4
            java.lang.System.arraycopy(r0, r4, r0, r3, r1)
            int r0 = r2.f55537c
            int r4 = r4 - r3
            int r0 = r0 - r4
            r2.f55537c = r0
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
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r1.d()
            r1.f(r2)
            int[] r1 = r1.f55536b
            r0 = r1[r2]
            r1[r2] = r3
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
            r0 = this;
            int r0 = r0.f55537c
            return r0
    }
}
