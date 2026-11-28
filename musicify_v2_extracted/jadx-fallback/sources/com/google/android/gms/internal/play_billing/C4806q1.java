package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.q1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4806q1 extends com.google.android.gms.internal.play_billing.L0 implements java.util.RandomAccess, com.google.android.gms.internal.play_billing.InterfaceC4817t1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f54158d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.google.android.gms.internal.play_billing.C4806q1 f54159e = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f54160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f54161c;

    static {
            r0 = 0
            int[] r1 = new int[r0]
            com.google.android.gms.internal.play_billing.C4806q1.f54158d = r1
            com.google.android.gms.internal.play_billing.q1 r2 = new com.google.android.gms.internal.play_billing.q1
            r2.<init>(r1, r0, r0)
            com.google.android.gms.internal.play_billing.C4806q1.f54159e = r2
            return
    }

    public C4806q1() {
            r3 = this;
            int[] r0 = com.google.android.gms.internal.play_billing.C4806q1.f54158d
            r1 = 0
            r2 = 1
            r3.<init>(r0, r1, r2)
            return
    }

    public C4806q1(int[] r1, int r2, boolean r3) {
            r0 = this;
            r0.<init>(r3)
            r0.f54160b = r1
            r0.f54161c = r2
            return
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int r7, java.lang.Object r8) {
            r6 = this;
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r8 = r8.intValue()
            r6.a()
            if (r7 < 0) goto L45
            int r0 = r6.f54161c
            if (r7 > r0) goto L45
            int r1 = r7 + 1
            int[] r2 = r6.f54160b
            int r3 = r2.length
            r4 = 1
            if (r0 >= r3) goto L1c
            int r0 = r0 - r7
            java.lang.System.arraycopy(r2, r7, r2, r1, r0)
            goto L36
        L1c:
            r0 = 3
            r2 = 2
            r5 = 10
            int r0 = J3.C1346k.a(r3, r0, r2, r4, r5)
            int[] r0 = new int[r0]
            int[] r2 = r6.f54160b
            r3 = 0
            java.lang.System.arraycopy(r2, r3, r0, r3, r7)
            int[] r2 = r6.f54160b
            int r3 = r6.f54161c
            int r3 = r3 - r7
            java.lang.System.arraycopy(r2, r7, r0, r1, r3)
            r6.f54160b = r0
        L36:
            int[] r0 = r6.f54160b
            r0[r7] = r8
            int r7 = r6.f54161c
            int r7 = r7 + r4
            r6.f54161c = r7
            int r7 = r6.modCount
            int r7 = r7 + r4
            r6.modCount = r7
            return
        L45:
            java.lang.IndexOutOfBoundsException r8 = new java.lang.IndexOutOfBoundsException
            int r6 = r6.f54161c
            java.lang.String r0 = "Index:"
            java.lang.String r1 = ", Size:"
            java.lang.String r6 = J3.r.d(r7, r6, r0, r1)
            r8.<init>(r6)
            throw r8
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(java.lang.Object r1) {
            r0 = this;
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            r0.f(r1)
            r0 = 1
            return r0
    }

    @Override // com.google.android.gms.internal.play_billing.L0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(java.util.Collection r6) {
            r5 = this;
            r5.a()
            r6.getClass()
            boolean r0 = r6 instanceof com.google.android.gms.internal.play_billing.C4806q1
            if (r0 != 0) goto Lf
            boolean r5 = super.addAll(r6)
            return r5
        Lf:
            com.google.android.gms.internal.play_billing.q1 r6 = (com.google.android.gms.internal.play_billing.C4806q1) r6
            int r0 = r6.f54161c
            r1 = 0
            if (r0 != 0) goto L17
            return r1
        L17:
            int r2 = r5.f54161c
            r3 = 2147483647(0x7fffffff, float:NaN)
            int r3 = r3 - r2
            if (r3 < r0) goto L3f
            int r2 = r2 + r0
            int[] r0 = r5.f54160b
            int r3 = r0.length
            if (r2 <= r3) goto L2b
            int[] r0 = java.util.Arrays.copyOf(r0, r2)
            r5.f54160b = r0
        L2b:
            int[] r0 = r6.f54160b
            int[] r3 = r5.f54160b
            int r4 = r5.f54161c
            int r6 = r6.f54161c
            java.lang.System.arraycopy(r0, r1, r3, r4, r6)
            r5.f54161c = r2
            int r6 = r5.modCount
            r0 = 1
            int r6 = r6 + r0
            r5.modCount = r6
            return r0
        L3f:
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

    public final int d(int r1) {
            r0 = this;
            r0.g(r1)
            int[] r0 = r0.f54160b
            r0 = r0[r1]
            return r0
    }

    public final com.google.android.gms.internal.play_billing.C4806q1 e(int r3) {
            r2 = this;
            int r0 = r2.f54161c
            if (r3 < r0) goto L18
            if (r3 != 0) goto L9
            int[] r3 = com.google.android.gms.internal.play_billing.C4806q1.f54158d
            goto Lf
        L9:
            int[] r0 = r2.f54160b
            int[] r3 = java.util.Arrays.copyOf(r0, r3)
        Lf:
            com.google.android.gms.internal.play_billing.q1 r0 = new com.google.android.gms.internal.play_billing.q1
            int r2 = r2.f54161c
            r1 = 1
            r0.<init>(r3, r2, r1)
            return r0
        L18:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            r2.<init>()
            throw r2
    }

    @Override // com.google.android.gms.internal.play_billing.L0, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(java.lang.Object r6) {
            r5 = this;
            r0 = 1
            if (r5 != r6) goto L4
            return r0
        L4:
            boolean r1 = r6 instanceof com.google.android.gms.internal.play_billing.C4806q1
            if (r1 != 0) goto Ld
            boolean r5 = super.equals(r6)
            return r5
        Ld:
            com.google.android.gms.internal.play_billing.q1 r6 = (com.google.android.gms.internal.play_billing.C4806q1) r6
            int r1 = r5.f54161c
            int r2 = r6.f54161c
            r3 = 0
            if (r1 == r2) goto L17
            return r3
        L17:
            int[] r6 = r6.f54160b
            r1 = r3
        L1a:
            int r2 = r5.f54161c
            if (r1 >= r2) goto L2a
            int[] r2 = r5.f54160b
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

    public final void f(int r6) {
            r5 = this;
            r5.a()
            int r0 = r5.f54161c
            int[] r1 = r5.f54160b
            int r1 = r1.length
            if (r0 != r1) goto L1f
            r0 = 3
            r2 = 2
            r3 = 1
            r4 = 10
            int r0 = J3.C1346k.a(r1, r0, r2, r3, r4)
            int[] r0 = new int[r0]
            int[] r1 = r5.f54160b
            int r2 = r5.f54161c
            r3 = 0
            java.lang.System.arraycopy(r1, r3, r0, r3, r2)
            r5.f54160b = r0
        L1f:
            int[] r0 = r5.f54160b
            int r1 = r5.f54161c
            int r2 = r1 + 1
            r5.f54161c = r2
            r0[r1] = r6
            return
    }

    public final void g(int r4) {
            r3 = this;
            if (r4 < 0) goto L7
            int r0 = r3.f54161c
            if (r4 >= r0) goto L7
            return
        L7:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            int r3 = r3.f54161c
            java.lang.String r1 = "Index:"
            java.lang.String r2 = ", Size:"
            java.lang.String r3 = J3.r.d(r4, r3, r1, r2)
            r0.<init>(r3)
            throw r0
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ java.lang.Object get(int r1) {
            r0 = this;
            r0.g(r1)
            int[] r0 = r0.f54160b
            r0 = r0[r1]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
            r3 = this;
            r0 = 0
            r1 = 1
        L2:
            int r2 = r3.f54161c
            if (r0 >= r2) goto L10
            int r1 = r1 * 31
            int[] r2 = r3.f54160b
            r2 = r2[r0]
            int r1 = r1 + r2
            int r0 = r0 + 1
            goto L2
        L10:
            return r1
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(java.lang.Object r5) {
            r4 = this;
            boolean r0 = r5 instanceof java.lang.Integer
            r1 = -1
            if (r0 != 0) goto L6
            return r1
        L6:
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            int r0 = r4.f54161c
            r2 = 0
        Lf:
            if (r2 >= r0) goto L1b
            int[] r3 = r4.f54160b
            r3 = r3[r2]
            if (r3 != r5) goto L18
            return r2
        L18:
            int r2 = r2 + 1
            goto Lf
        L1b:
            return r1
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC4821u1
    public final /* bridge */ /* synthetic */ com.google.android.gms.internal.play_billing.InterfaceC4821u1 p(int r1) {
            r0 = this;
            com.google.android.gms.internal.play_billing.q1 r0 = r0.e(r1)
            return r0
    }

    @Override // com.google.android.gms.internal.play_billing.L0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ java.lang.Object remove(int r5) {
            r4 = this;
            r4.a()
            r4.g(r5)
            int[] r0 = r4.f54160b
            r1 = r0[r5]
            int r2 = r4.f54161c
            int r3 = r2 + (-1)
            if (r5 >= r3) goto L18
            int r3 = r5 + 1
            int r2 = r2 - r5
            int r2 = r2 + (-1)
            java.lang.System.arraycopy(r0, r3, r0, r5, r2)
        L18:
            int r5 = r4.f54161c
            int r5 = r5 + (-1)
            r4.f54161c = r5
            int r5 = r4.modCount
            int r5 = r5 + 1
            r4.modCount = r5
            java.lang.Integer r4 = java.lang.Integer.valueOf(r1)
            return r4
    }

    @Override // java.util.AbstractList
    public final void removeRange(int r3, int r4) {
            r2 = this;
            r2.a()
            if (r4 < r3) goto L1a
            int[] r0 = r2.f54160b
            int r1 = r2.f54161c
            int r1 = r1 - r4
            java.lang.System.arraycopy(r0, r4, r0, r3, r1)
            int r0 = r2.f54161c
            int r4 = r4 - r3
            int r0 = r0 - r4
            r2.f54161c = r0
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
    public final /* bridge */ /* synthetic */ java.lang.Object set(int r2, java.lang.Object r3) {
            r1 = this;
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r1.a()
            r1.g(r2)
            int[] r1 = r1.f54160b
            r0 = r1[r2]
            r1[r2] = r3
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
            r0 = this;
            int r0 = r0.f54161c
            return r0
    }
}
