package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class V2 extends com.google.android.gms.internal.measurement.S2<java.lang.Boolean> implements com.google.android.gms.internal.measurement.InterfaceC4571b4, java.util.RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean[] f53621d = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean[] f53622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f53623c;

    static {
            r0 = 0
            boolean[] r1 = new boolean[r0]
            com.google.android.gms.internal.measurement.V2.f53621d = r1
            com.google.android.gms.internal.measurement.V2 r2 = new com.google.android.gms.internal.measurement.V2
            r2.<init>(r1, r0, r0)
            return
    }

    public V2() {
            r3 = this;
            boolean[] r0 = com.google.android.gms.internal.measurement.V2.f53621d
            r1 = 0
            r2 = 1
            r3.<init>(r0, r1, r2)
            return
    }

    public V2(boolean[] r1, int r2, boolean r3) {
            r0 = this;
            r0.<init>(r3)
            r0.f53622b = r1
            r0.f53623c = r2
            return
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int r6, java.lang.Object r7) {
            r5 = this;
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            r5.a()
            if (r6 < 0) goto L48
            int r0 = r5.f53623c
            if (r6 > r0) goto L48
            boolean[] r1 = r5.f53622b
            int r2 = r1.length
            r3 = 1
            if (r0 >= r2) goto L1c
            int r2 = r6 + 1
            int r0 = r0 - r6
            java.lang.System.arraycopy(r1, r6, r1, r2, r0)
            goto L39
        L1c:
            int r0 = r1.length
            r1 = 3
            r2 = 2
            r4 = 10
            int r0 = J3.C1346k.a(r0, r1, r2, r3, r4)
            boolean[] r0 = new boolean[r0]
            boolean[] r1 = r5.f53622b
            r2 = 0
            java.lang.System.arraycopy(r1, r2, r0, r2, r6)
            boolean[] r1 = r5.f53622b
            int r2 = r6 + 1
            int r4 = r5.f53623c
            int r4 = r4 - r6
            java.lang.System.arraycopy(r1, r6, r0, r2, r4)
            r5.f53622b = r0
        L39:
            boolean[] r0 = r5.f53622b
            r0[r6] = r7
            int r6 = r5.f53623c
            int r6 = r6 + r3
            r5.f53623c = r6
            int r6 = r5.modCount
            int r6 = r6 + r3
            r5.modCount = r6
            return
        L48:
            java.lang.IndexOutOfBoundsException r7 = new java.lang.IndexOutOfBoundsException
            int r5 = r5.f53623c
            java.lang.String r0 = "Index:"
            java.lang.String r1 = ", Size:"
            java.lang.String r5 = J3.r.d(r6, r5, r0, r1)
            r7.<init>(r5)
            throw r7
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(java.lang.Object r1) {
            r0 = this;
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            r0.d(r1)
            r0 = 1
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.S2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(java.util.Collection<? extends java.lang.Boolean> r6) {
            r5 = this;
            r5.a()
            java.nio.charset.Charset r0 = com.google.android.gms.internal.measurement.C4709v3.f53901a
            r6.getClass()
            boolean r0 = r6 instanceof com.google.android.gms.internal.measurement.V2
            if (r0 != 0) goto L11
            boolean r5 = super.addAll(r6)
            return r5
        L11:
            com.google.android.gms.internal.measurement.V2 r6 = (com.google.android.gms.internal.measurement.V2) r6
            int r0 = r6.f53623c
            r1 = 0
            if (r0 != 0) goto L19
            return r1
        L19:
            int r2 = r5.f53623c
            r3 = 2147483647(0x7fffffff, float:NaN)
            int r3 = r3 - r2
            if (r3 < r0) goto L41
            int r2 = r2 + r0
            boolean[] r0 = r5.f53622b
            int r3 = r0.length
            if (r2 <= r3) goto L2d
            boolean[] r0 = java.util.Arrays.copyOf(r0, r2)
            r5.f53622b = r0
        L2d:
            boolean[] r0 = r6.f53622b
            boolean[] r3 = r5.f53622b
            int r4 = r5.f53623c
            int r6 = r6.f53623c
            java.lang.System.arraycopy(r0, r1, r3, r4, r6)
            r5.f53623c = r2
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

    public final void d(boolean r6) {
            r5 = this;
            r5.a()
            int r0 = r5.f53623c
            boolean[] r1 = r5.f53622b
            int r2 = r1.length
            if (r0 != r2) goto L20
            int r0 = r1.length
            r1 = 3
            r2 = 2
            r3 = 1
            r4 = 10
            int r0 = J3.C1346k.a(r0, r1, r2, r3, r4)
            boolean[] r0 = new boolean[r0]
            boolean[] r1 = r5.f53622b
            int r2 = r5.f53623c
            r3 = 0
            java.lang.System.arraycopy(r1, r3, r0, r3, r2)
            r5.f53622b = r0
        L20:
            boolean[] r0 = r5.f53622b
            int r1 = r5.f53623c
            int r2 = r1 + 1
            r5.f53623c = r2
            r0[r1] = r6
            return
    }

    public final void e(int r4) {
            r3 = this;
            if (r4 < 0) goto L7
            int r0 = r3.f53623c
            if (r4 >= r0) goto L7
            return
        L7:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            int r3 = r3.f53623c
            java.lang.String r1 = "Index:"
            java.lang.String r2 = ", Size:"
            java.lang.String r3 = J3.r.d(r4, r3, r1, r2)
            r0.<init>(r3)
            throw r0
    }

    @Override // com.google.android.gms.internal.measurement.S2, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(java.lang.Object r6) {
            r5 = this;
            r0 = 1
            if (r5 != r6) goto L4
            return r0
        L4:
            boolean r1 = r6 instanceof com.google.android.gms.internal.measurement.V2
            if (r1 != 0) goto Ld
            boolean r5 = super.equals(r6)
            return r5
        Ld:
            com.google.android.gms.internal.measurement.V2 r6 = (com.google.android.gms.internal.measurement.V2) r6
            int r1 = r5.f53623c
            int r2 = r6.f53623c
            r3 = 0
            if (r1 == r2) goto L17
            return r3
        L17:
            boolean[] r6 = r6.f53622b
            r1 = r3
        L1a:
            int r2 = r5.f53623c
            if (r1 >= r2) goto L2a
            boolean[] r2 = r5.f53622b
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

    @Override // java.util.AbstractList, java.util.List
    public final java.lang.Object get(int r1) {
            r0 = this;
            r0.e(r1)
            boolean[] r0 = r0.f53622b
            boolean r0 = r0[r1]
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.S2, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
            r5 = this;
            r0 = 1
            r1 = 0
            r2 = r0
        L3:
            int r3 = r5.f53623c
            if (r1 >= r3) goto L19
            int r2 = r2 * 31
            boolean[] r3 = r5.f53622b
            boolean r3 = r3[r1]
            java.nio.charset.Charset r4 = com.google.android.gms.internal.measurement.C4709v3.f53901a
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
            int r0 = r4.f53623c
            r2 = 0
        Lf:
            if (r2 >= r0) goto L1b
            boolean[] r3 = r4.f53622b
            boolean r3 = r3[r2]
            if (r3 != r5) goto L18
            return r2
        L18:
            int r2 = r2 + 1
            goto Lf
        L1b:
            return r1
    }

    @Override // com.google.android.gms.internal.measurement.C3
    public final /* synthetic */ com.google.android.gms.internal.measurement.C3 l(int r3) {
            r2 = this;
            int r0 = r2.f53623c
            if (r3 < r0) goto L18
            if (r3 != 0) goto L9
            boolean[] r3 = com.google.android.gms.internal.measurement.V2.f53621d
            goto Lf
        L9:
            boolean[] r0 = r2.f53622b
            boolean[] r3 = java.util.Arrays.copyOf(r0, r3)
        Lf:
            com.google.android.gms.internal.measurement.V2 r0 = new com.google.android.gms.internal.measurement.V2
            int r2 = r2.f53623c
            r1 = 1
            r0.<init>(r3, r2, r1)
            return r0
        L18:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            r2.<init>()
            throw r2
    }

    @Override // com.google.android.gms.internal.measurement.S2, java.util.AbstractList, java.util.List
    public final /* synthetic */ java.lang.Object remove(int r5) {
            r4 = this;
            r4.a()
            r4.e(r5)
            boolean[] r0 = r4.f53622b
            boolean r1 = r0[r5]
            int r2 = r4.f53623c
            int r3 = r2 + (-1)
            if (r5 >= r3) goto L18
            int r3 = r5 + 1
            int r2 = r2 - r5
            int r2 = r2 + (-1)
            java.lang.System.arraycopy(r0, r3, r0, r5, r2)
        L18:
            int r5 = r4.f53623c
            int r5 = r5 + (-1)
            r4.f53623c = r5
            int r5 = r4.modCount
            int r5 = r5 + 1
            r4.modCount = r5
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r1)
            return r4
    }

    @Override // java.util.AbstractList
    public final void removeRange(int r3, int r4) {
            r2 = this;
            r2.a()
            if (r4 < r3) goto L1a
            boolean[] r0 = r2.f53622b
            int r1 = r2.f53623c
            int r1 = r1 - r4
            java.lang.System.arraycopy(r0, r4, r0, r3, r1)
            int r0 = r2.f53623c
            int r4 = r4 - r3
            int r0 = r0 - r4
            r2.f53623c = r0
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
    public final /* synthetic */ java.lang.Object set(int r2, java.lang.Object r3) {
            r1 = this;
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            r1.a()
            r1.e(r2)
            boolean[] r1 = r1.f53622b
            boolean r0 = r1[r2]
            r1[r2] = r3
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
            r0 = this;
            int r0 = r0.f53623c
            return r0
    }
}
