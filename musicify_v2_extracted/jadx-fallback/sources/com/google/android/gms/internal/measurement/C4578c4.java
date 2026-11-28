package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4578c4<E> extends com.google.android.gms.internal.measurement.S2<E> implements java.util.RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.lang.Object[] f53701d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.C4578c4<java.lang.Object> f53702e = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public E[] f53703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f53704c;

    static {
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            com.google.android.gms.internal.measurement.C4578c4.f53701d = r1
            com.google.android.gms.internal.measurement.c4 r2 = new com.google.android.gms.internal.measurement.c4
            r2.<init>(r1, r0, r0)
            com.google.android.gms.internal.measurement.C4578c4.f53702e = r2
            return
    }

    public C4578c4() {
            r3 = this;
            java.lang.Object[] r0 = com.google.android.gms.internal.measurement.C4578c4.f53701d
            r1 = 0
            r2 = 1
            r3.<init>(r0, r1, r2)
            return
    }

    public C4578c4(E[] r1, int r2, boolean r3) {
            r0 = this;
            r0.<init>(r3)
            r0.f53703b = r1
            r0.f53704c = r2
            return
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int r6, E r7) {
            r5 = this;
            r5.a()
            if (r6 < 0) goto L42
            int r0 = r5.f53704c
            if (r6 > r0) goto L42
            E[] r1 = r5.f53703b
            int r2 = r1.length
            r3 = 1
            if (r0 >= r2) goto L16
            int r2 = r6 + 1
            int r0 = r0 - r6
            java.lang.System.arraycopy(r1, r6, r1, r2, r0)
            goto L33
        L16:
            int r0 = r1.length
            r1 = 3
            r2 = 2
            r4 = 10
            int r0 = J3.C1346k.a(r0, r1, r2, r3, r4)
            java.lang.Object[] r0 = new java.lang.Object[r0]
            E[] r1 = r5.f53703b
            r2 = 0
            java.lang.System.arraycopy(r1, r2, r0, r2, r6)
            E[] r1 = r5.f53703b
            int r2 = r6 + 1
            int r4 = r5.f53704c
            int r4 = r4 - r6
            java.lang.System.arraycopy(r1, r6, r0, r2, r4)
            r5.f53703b = r0
        L33:
            E[] r0 = r5.f53703b
            r0[r6] = r7
            int r6 = r5.f53704c
            int r6 = r6 + r3
            r5.f53704c = r6
            int r6 = r5.modCount
            int r6 = r6 + r3
            r5.modCount = r6
            return
        L42:
            java.lang.IndexOutOfBoundsException r7 = new java.lang.IndexOutOfBoundsException
            int r5 = r5.f53704c
            java.lang.String r0 = "Index:"
            java.lang.String r1 = ", Size:"
            java.lang.String r5 = J3.r.d(r6, r5, r0, r1)
            r7.<init>(r5)
            throw r7
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E r6) {
            r5 = this;
            r5.a()
            int r0 = r5.f53704c
            E[] r1 = r5.f53703b
            int r2 = r1.length
            r3 = 1
            if (r0 != r2) goto L1c
            int r0 = r1.length
            r1 = 3
            r2 = 2
            r4 = 10
            int r0 = J3.C1346k.a(r0, r1, r2, r3, r4)
            E[] r1 = r5.f53703b
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r1, r0)
            r5.f53703b = r0
        L1c:
            E[] r0 = r5.f53703b
            int r1 = r5.f53704c
            int r2 = r1 + 1
            r5.f53704c = r2
            r0[r1] = r6
            int r6 = r5.modCount
            int r6 = r6 + r3
            r5.modCount = r6
            return r3
    }

    public final void d(int r4) {
            r3 = this;
            if (r4 < 0) goto L7
            int r0 = r3.f53704c
            if (r4 >= r0) goto L7
            return
        L7:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            int r3 = r3.f53704c
            java.lang.String r1 = "Index:"
            java.lang.String r2 = ", Size:"
            java.lang.String r3 = J3.r.d(r4, r3, r1, r2)
            r0.<init>(r3)
            throw r0
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int r1) {
            r0 = this;
            r0.d(r1)
            E[] r0 = r0.f53703b
            r0 = r0[r1]
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.C3
    public final /* synthetic */ com.google.android.gms.internal.measurement.C3 l(int r3) {
            r2 = this;
            int r0 = r2.f53704c
            if (r3 < r0) goto L18
            if (r3 != 0) goto L9
            java.lang.Object[] r3 = com.google.android.gms.internal.measurement.C4578c4.f53701d
            goto Lf
        L9:
            E[] r0 = r2.f53703b
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r0, r3)
        Lf:
            com.google.android.gms.internal.measurement.c4 r0 = new com.google.android.gms.internal.measurement.c4
            int r2 = r2.f53704c
            r1 = 1
            r0.<init>(r3, r2, r1)
            return r0
        L18:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            r2.<init>()
            throw r2
    }

    @Override // com.google.android.gms.internal.measurement.S2, java.util.AbstractList, java.util.List
    public final E remove(int r5) {
            r4 = this;
            r4.a()
            r4.d(r5)
            E[] r0 = r4.f53703b
            r1 = r0[r5]
            int r2 = r4.f53704c
            int r3 = r2 + (-1)
            if (r5 >= r3) goto L18
            int r3 = r5 + 1
            int r2 = r2 - r5
            int r2 = r2 + (-1)
            java.lang.System.arraycopy(r0, r3, r0, r5, r2)
        L18:
            int r5 = r4.f53704c
            int r5 = r5 + (-1)
            r4.f53704c = r5
            int r5 = r4.modCount
            int r5 = r5 + 1
            r4.modCount = r5
            return r1
    }

    @Override // java.util.AbstractList, java.util.List
    public final E set(int r3, E r4) {
            r2 = this;
            r2.a()
            r2.d(r3)
            E[] r0 = r2.f53703b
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
            int r0 = r0.f53704c
            return r0
    }
}
