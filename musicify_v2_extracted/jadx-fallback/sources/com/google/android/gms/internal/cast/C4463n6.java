package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.n6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4463n6 extends com.google.android.gms.internal.cast.AbstractC4447l6 implements java.util.RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean[] f53216d = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean[] f53217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f53218c;

    static {
            r0 = 0
            boolean[] r1 = new boolean[r0]
            com.google.android.gms.internal.cast.C4463n6.f53216d = r1
            com.google.android.gms.internal.cast.n6 r2 = new com.google.android.gms.internal.cast.n6
            r2.<init>(r1, r0, r0)
            return
    }

    public C4463n6() {
            r3 = this;
            boolean[] r0 = com.google.android.gms.internal.cast.C4463n6.f53216d
            r1 = 0
            r2 = 1
            r3.<init>(r0, r1, r2)
            return
    }

    public C4463n6(boolean[] r1, int r2, boolean r3) {
            r0 = this;
            r0.<init>(r3)
            r0.f53217b = r1
            r0.f53218c = r2
            return
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int r7, java.lang.Object r8) {
            r6 = this;
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            r6.d()
            if (r7 < 0) goto L45
            int r0 = r6.f53218c
            if (r7 > r0) goto L45
            int r1 = r7 + 1
            boolean[] r2 = r6.f53217b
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
            boolean[] r0 = new boolean[r0]
            boolean[] r2 = r6.f53217b
            r3 = 0
            java.lang.System.arraycopy(r2, r3, r0, r3, r7)
            boolean[] r2 = r6.f53217b
            int r3 = r6.f53218c
            int r3 = r3 - r7
            java.lang.System.arraycopy(r2, r7, r0, r1, r3)
            r6.f53217b = r0
        L36:
            boolean[] r0 = r6.f53217b
            r0[r7] = r8
            int r7 = r6.f53218c
            int r7 = r7 + r4
            r6.f53218c = r7
            int r7 = r6.modCount
            int r7 = r7 + r4
            r6.modCount = r7
            return
        L45:
            java.lang.IndexOutOfBoundsException r8 = new java.lang.IndexOutOfBoundsException
            int r6 = r6.f53218c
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
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            r5.d()
            int r0 = r5.f53218c
            boolean[] r1 = r5.f53217b
            int r1 = r1.length
            r2 = 1
            if (r0 != r1) goto L25
            r0 = 3
            r3 = 2
            r4 = 10
            int r0 = J3.C1346k.a(r1, r0, r3, r2, r4)
            boolean[] r0 = new boolean[r0]
            boolean[] r1 = r5.f53217b
            int r3 = r5.f53218c
            r4 = 0
            java.lang.System.arraycopy(r1, r4, r0, r4, r3)
            r5.f53217b = r0
        L25:
            boolean[] r0 = r5.f53217b
            int r1 = r5.f53218c
            int r3 = r1 + 1
            r5.f53218c = r3
            r0[r1] = r6
            return r2
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4447l6, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(java.util.Collection r6) {
            r5 = this;
            r5.d()
            java.nio.charset.Charset r0 = com.google.android.gms.internal.cast.Q6.f52973a
            r6.getClass()
            boolean r0 = r6 instanceof com.google.android.gms.internal.cast.C4463n6
            if (r0 != 0) goto L11
            boolean r5 = super.addAll(r6)
            return r5
        L11:
            com.google.android.gms.internal.cast.n6 r6 = (com.google.android.gms.internal.cast.C4463n6) r6
            int r0 = r6.f53218c
            r1 = 0
            if (r0 != 0) goto L19
            return r1
        L19:
            int r2 = r5.f53218c
            r3 = 2147483647(0x7fffffff, float:NaN)
            int r3 = r3 - r2
            if (r3 < r0) goto L41
            int r2 = r2 + r0
            boolean[] r0 = r5.f53217b
            int r3 = r0.length
            if (r2 <= r3) goto L2d
            boolean[] r0 = java.util.Arrays.copyOf(r0, r2)
            r5.f53217b = r0
        L2d:
            boolean[] r0 = r6.f53217b
            boolean[] r3 = r5.f53217b
            int r4 = r5.f53218c
            int r6 = r6.f53218c
            java.lang.System.arraycopy(r0, r1, r3, r4, r6)
            r5.f53218c = r2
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
            int r0 = r4.f53218c
            if (r5 >= r0) goto L7
            return
        L7:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            int r4 = r4.f53218c
            java.lang.String r1 = "Index:"
            java.lang.String r2 = ", Size:"
            r3 = 13
            java.lang.String r4 = com.google.android.gms.internal.cast.U1.a(r4, r5, r3, r1, r2)
            r0.<init>(r4)
            throw r0
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4447l6, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(java.lang.Object r6) {
            r5 = this;
            r0 = 1
            if (r5 != r6) goto L4
            return r0
        L4:
            boolean r1 = r6 instanceof com.google.android.gms.internal.cast.C4463n6
            if (r1 != 0) goto Ld
            boolean r5 = super.equals(r6)
            return r5
        Ld:
            com.google.android.gms.internal.cast.n6 r6 = (com.google.android.gms.internal.cast.C4463n6) r6
            int r1 = r5.f53218c
            int r2 = r6.f53218c
            r3 = 0
            if (r1 == r2) goto L17
            return r3
        L17:
            boolean[] r6 = r6.f53217b
            r1 = r3
        L1a:
            int r2 = r5.f53218c
            if (r1 >= r2) goto L2a
            boolean[] r2 = r5.f53217b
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
    public final /* synthetic */ java.lang.Object get(int r1) {
            r0 = this;
            r0.e(r1)
            boolean[] r0 = r0.f53217b
            boolean r0 = r0[r1]
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4447l6, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
            r5 = this;
            r0 = 0
            r1 = 1
            r2 = r1
        L3:
            int r3 = r5.f53218c
            if (r0 >= r3) goto L19
            int r2 = r2 * 31
            boolean[] r3 = r5.f53217b
            boolean r3 = r3[r0]
            java.nio.charset.Charset r4 = com.google.android.gms.internal.cast.Q6.f52973a
            if (r3 == 0) goto L14
            r3 = 1231(0x4cf, float:1.725E-42)
            goto L16
        L14:
            r3 = 1237(0x4d5, float:1.733E-42)
        L16:
            int r2 = r2 + r3
            int r0 = r0 + r1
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
            int r0 = r4.f53218c
            r2 = 0
        Lf:
            if (r2 >= r0) goto L1b
            boolean[] r3 = r4.f53217b
            boolean r3 = r3[r2]
            if (r3 != r5) goto L18
            return r2
        L18:
            int r2 = r2 + 1
            goto Lf
        L1b:
            return r1
    }

    @Override // com.google.android.gms.internal.cast.P6
    public final com.google.android.gms.internal.cast.P6 m(int r3) {
            r2 = this;
            int r0 = r2.f53218c
            if (r3 < r0) goto L18
            if (r3 != 0) goto L9
            boolean[] r3 = com.google.android.gms.internal.cast.C4463n6.f53216d
            goto Lf
        L9:
            boolean[] r0 = r2.f53217b
            boolean[] r3 = java.util.Arrays.copyOf(r0, r3)
        Lf:
            com.google.android.gms.internal.cast.n6 r0 = new com.google.android.gms.internal.cast.n6
            int r2 = r2.f53218c
            r1 = 1
            r0.<init>(r3, r2, r1)
            return r0
        L18:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            r2.<init>()
            throw r2
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4447l6, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ java.lang.Object remove(int r5) {
            r4 = this;
            r4.d()
            r4.e(r5)
            boolean[] r0 = r4.f53217b
            boolean r1 = r0[r5]
            int r2 = r4.f53218c
            int r3 = r2 + (-1)
            if (r5 >= r3) goto L18
            int r3 = r5 + 1
            int r2 = r2 - r5
            int r2 = r2 + (-1)
            java.lang.System.arraycopy(r0, r3, r0, r5, r2)
        L18:
            int r5 = r4.f53218c
            int r5 = r5 + (-1)
            r4.f53218c = r5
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
            boolean[] r0 = r2.f53217b
            int r1 = r2.f53218c
            int r1 = r1 - r4
            java.lang.System.arraycopy(r0, r4, r0, r3, r1)
            int r0 = r2.f53218c
            int r4 = r4 - r3
            int r0 = r0 - r4
            r2.f53218c = r0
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
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            r1.d()
            r1.e(r2)
            boolean[] r1 = r1.f53217b
            boolean r0 = r1[r2]
            r1[r2] = r3
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
            r0 = this;
            int r0 = r0.f53218c
            return r0
    }
}
