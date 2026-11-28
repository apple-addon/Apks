package androidx.glance.appwidget.protobuf;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2883f extends androidx.glance.appwidget.protobuf.AbstractC2880c<java.lang.Boolean> implements java.util.RandomAccess, androidx.glance.appwidget.protobuf.b0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean[] f31276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31277c;

    static {
            androidx.glance.appwidget.protobuf.f r0 = new androidx.glance.appwidget.protobuf.f
            r1 = 0
            boolean[] r2 = new boolean[r1]
            r0.<init>(r2, r1, r1)
            return
    }

    public C2883f() {
            r3 = this;
            r0 = 10
            boolean[] r0 = new boolean[r0]
            r1 = 0
            r2 = 1
            r3.<init>(r0, r1, r2)
            return
    }

    public C2883f(boolean[] r1, int r2, boolean r3) {
            r0 = this;
            r0.<init>(r3)
            r0.f31276b = r1
            r0.f31277c = r2
            return
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int r6, java.lang.Object r7) {
            r5 = this;
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            r5.d()
            if (r6 < 0) goto L43
            int r0 = r5.f31277c
            if (r6 > r0) goto L43
            boolean[] r1 = r5.f31276b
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
            boolean[] r0 = new boolean[r0]
            r2 = 0
            java.lang.System.arraycopy(r1, r2, r0, r2, r6)
            boolean[] r1 = r5.f31276b
            int r2 = r6 + 1
            int r4 = r5.f31277c
            int r4 = r4 - r6
            java.lang.System.arraycopy(r1, r6, r0, r2, r4)
            r5.f31276b = r0
        L34:
            boolean[] r0 = r5.f31276b
            r0[r6] = r7
            int r6 = r5.f31277c
            int r6 = r6 + r3
            r5.f31277c = r6
            int r6 = r5.modCount
            int r6 = r6 + r3
            r5.modCount = r6
            return
        L43:
            java.lang.IndexOutOfBoundsException r7 = new java.lang.IndexOutOfBoundsException
            java.lang.String r0 = "Index:"
            java.lang.String r1 = ", Size:"
            java.lang.StringBuilder r6 = J3.C1334e.c(r6, r0, r1)
            int r5 = r5.f31277c
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            r7.<init>(r5)
            throw r7
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(java.lang.Object r1) {
            r0 = this;
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            r0.e(r1)
            r0 = 1
            return r0
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC2880c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(java.util.Collection<? extends java.lang.Boolean> r6) {
            r5 = this;
            r5.d()
            java.nio.charset.Charset r0 = androidx.glance.appwidget.protobuf.C2902z.f31389a
            r6.getClass()
            boolean r0 = r6 instanceof androidx.glance.appwidget.protobuf.C2883f
            if (r0 != 0) goto L11
            boolean r5 = super.addAll(r6)
            return r5
        L11:
            androidx.glance.appwidget.protobuf.f r6 = (androidx.glance.appwidget.protobuf.C2883f) r6
            int r0 = r6.f31277c
            r1 = 0
            if (r0 != 0) goto L19
            return r1
        L19:
            int r2 = r5.f31277c
            r3 = 2147483647(0x7fffffff, float:NaN)
            int r3 = r3 - r2
            if (r3 < r0) goto L41
            int r2 = r2 + r0
            boolean[] r0 = r5.f31276b
            int r3 = r0.length
            if (r2 <= r3) goto L2d
            boolean[] r0 = java.util.Arrays.copyOf(r0, r2)
            r5.f31276b = r0
        L2d:
            boolean[] r0 = r6.f31276b
            boolean[] r3 = r5.f31276b
            int r4 = r5.f31277c
            int r6 = r6.f31277c
            java.lang.System.arraycopy(r0, r1, r3, r4, r6)
            r5.f31277c = r2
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

    public final void e(boolean r6) {
            r5 = this;
            r5.d()
            int r0 = r5.f31277c
            boolean[] r1 = r5.f31276b
            int r2 = r1.length
            if (r0 != r2) goto L19
            r2 = 3
            r3 = 2
            r4 = 1
            int r2 = J3.F.a(r0, r2, r3, r4)
            boolean[] r2 = new boolean[r2]
            r3 = 0
            java.lang.System.arraycopy(r1, r3, r2, r3, r0)
            r5.f31276b = r2
        L19:
            boolean[] r0 = r5.f31276b
            int r1 = r5.f31277c
            int r2 = r1 + 1
            r5.f31277c = r2
            r0[r1] = r6
            return
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC2880c, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(java.lang.Object r6) {
            r5 = this;
            r0 = 1
            if (r5 != r6) goto L4
            return r0
        L4:
            boolean r1 = r6 instanceof androidx.glance.appwidget.protobuf.C2883f
            if (r1 != 0) goto Ld
            boolean r5 = super.equals(r6)
            return r5
        Ld:
            androidx.glance.appwidget.protobuf.f r6 = (androidx.glance.appwidget.protobuf.C2883f) r6
            int r1 = r5.f31277c
            int r2 = r6.f31277c
            r3 = 0
            if (r1 == r2) goto L17
            return r3
        L17:
            boolean[] r6 = r6.f31276b
            r1 = r3
        L1a:
            int r2 = r5.f31277c
            if (r1 >= r2) goto L2a
            boolean[] r2 = r5.f31276b
            boolean r2 = r2[r1]
            boolean r4 = r6[r1]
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
            int r0 = r3.f31277c
            if (r4 >= r0) goto L7
            return
        L7:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = "Index:"
            java.lang.String r2 = ", Size:"
            java.lang.StringBuilder r4 = J3.C1334e.c(r4, r1, r2)
            int r3 = r3.f31277c
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r0.<init>(r3)
            throw r0
    }

    @Override // java.util.AbstractList, java.util.List
    public final java.lang.Object get(int r1) {
            r0 = this;
            r0.f(r1)
            boolean[] r0 = r0.f31276b
            boolean r0 = r0[r1]
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC2880c, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
            r5 = this;
            r0 = 1
            r1 = 0
            r2 = r0
        L3:
            int r3 = r5.f31277c
            if (r1 >= r3) goto L19
            int r2 = r2 * 31
            boolean[] r3 = r5.f31276b
            boolean r3 = r3[r1]
            java.nio.charset.Charset r4 = androidx.glance.appwidget.protobuf.C2902z.f31389a
            if (r3 == 0) goto L14
            r3 = 1231(0x4cf, float:1.725E-42)
            goto L16
        L14:
            r3 = 1237(0x4d5, float:1.733E-42)
        L16:
            int r2 = r2 + r3
            int r1 = r1 + r0
            goto L3
        L19:
            return r2
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(java.lang.Object r5) {
            r4 = this;
            boolean r0 = r5 instanceof java.lang.Boolean
            r1 = -1
            if (r0 != 0) goto L6
            return r1
        L6:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            int r0 = r4.f31277c
            r2 = 0
        Lf:
            if (r2 >= r0) goto L1b
            boolean[] r3 = r4.f31276b
            boolean r3 = r3[r2]
            if (r3 != r5) goto L18
            return r2
        L18:
            int r2 = r2 + 1
            goto Lf
        L1b:
            return r1
    }

    @Override // androidx.glance.appwidget.protobuf.C2902z.e
    public final androidx.glance.appwidget.protobuf.C2902z.e k(int r3) {
            r2 = this;
            int r0 = r2.f31277c
            if (r3 < r0) goto L13
            androidx.glance.appwidget.protobuf.f r0 = new androidx.glance.appwidget.protobuf.f
            boolean[] r1 = r2.f31276b
            boolean[] r3 = java.util.Arrays.copyOf(r1, r3)
            int r2 = r2.f31277c
            r1 = 1
            r0.<init>(r3, r2, r1)
            return r0
        L13:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            r2.<init>()
            throw r2
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC2880c, java.util.AbstractList, java.util.List
    public final java.lang.Object remove(int r5) {
            r4 = this;
            r4.d()
            r4.f(r5)
            boolean[] r0 = r4.f31276b
            boolean r1 = r0[r5]
            int r2 = r4.f31277c
            int r3 = r2 + (-1)
            if (r5 >= r3) goto L18
            int r3 = r5 + 1
            int r2 = r2 - r5
            int r2 = r2 + (-1)
            java.lang.System.arraycopy(r0, r3, r0, r5, r2)
        L18:
            int r5 = r4.f31277c
            int r5 = r5 + (-1)
            r4.f31277c = r5
            int r5 = r4.modCount
            int r5 = r5 + 1
            r4.modCount = r5
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r1)
            return r4
    }

    @Override // java.util.AbstractList
    public final void removeRange(int r3, int r4) {
            r2 = this;
            r2.d()
            if (r4 < r3) goto L1a
            boolean[] r0 = r2.f31276b
            int r1 = r2.f31277c
            int r1 = r1 - r4
            java.lang.System.arraycopy(r0, r4, r0, r3, r1)
            int r0 = r2.f31277c
            int r4 = r4 - r3
            int r0 = r0 - r4
            r2.f31277c = r0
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
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            r1.d()
            r1.f(r2)
            boolean[] r1 = r1.f31276b
            boolean r0 = r1[r2]
            r1[r2] = r3
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
            r0 = this;
            int r0 = r0.f31277c
            return r0
    }
}
