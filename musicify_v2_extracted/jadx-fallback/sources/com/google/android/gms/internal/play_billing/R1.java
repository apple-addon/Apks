package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class R1 extends com.google.android.gms.internal.play_billing.L0 implements java.util.RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.lang.Object[] f54023d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.google.android.gms.internal.play_billing.R1 f54024e = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Object[] f54025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f54026c;

    static {
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            com.google.android.gms.internal.play_billing.R1.f54023d = r1
            com.google.android.gms.internal.play_billing.R1 r2 = new com.google.android.gms.internal.play_billing.R1
            r2.<init>(r1, r0, r0)
            com.google.android.gms.internal.play_billing.R1.f54024e = r2
            return
    }

    public R1() {
            r3 = this;
            java.lang.Object[] r0 = com.google.android.gms.internal.play_billing.R1.f54023d
            r1 = 0
            r2 = 1
            r3.<init>(r0, r1, r2)
            return
    }

    public R1(java.lang.Object[] r1, int r2, boolean r3) {
            r0 = this;
            r0.<init>(r3)
            r0.f54025b = r1
            r0.f54026c = r2
            return
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int r7, java.lang.Object r8) {
            r6 = this;
            r6.a()
            if (r7 < 0) goto L3f
            int r0 = r6.f54026c
            if (r7 > r0) goto L3f
            int r1 = r7 + 1
            java.lang.Object[] r2 = r6.f54025b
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
            java.lang.Object[] r2 = r6.f54025b
            r3 = 0
            java.lang.System.arraycopy(r2, r3, r0, r3, r7)
            java.lang.Object[] r2 = r6.f54025b
            int r3 = r6.f54026c
            int r3 = r3 - r7
            java.lang.System.arraycopy(r2, r7, r0, r1, r3)
            r6.f54025b = r0
        L30:
            java.lang.Object[] r0 = r6.f54025b
            r0[r7] = r8
            int r7 = r6.f54026c
            int r7 = r7 + r4
            r6.f54026c = r7
            int r7 = r6.modCount
            int r7 = r7 + r4
            r6.modCount = r7
            return
        L3f:
            java.lang.IndexOutOfBoundsException r8 = new java.lang.IndexOutOfBoundsException
            int r6 = r6.f54026c
            java.lang.String r0 = "Index:"
            java.lang.String r1 = ", Size:"
            java.lang.String r6 = J3.r.d(r7, r6, r0, r1)
            r8.<init>(r6)
            throw r8
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(java.lang.Object r6) {
            r5 = this;
            r5.a()
            int r0 = r5.f54026c
            java.lang.Object[] r1 = r5.f54025b
            int r1 = r1.length
            r2 = 1
            if (r0 != r1) goto L1b
            r0 = 3
            r3 = 2
            r4 = 10
            int r0 = J3.C1346k.a(r1, r0, r3, r2, r4)
            java.lang.Object[] r1 = r5.f54025b
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r1, r0)
            r5.f54025b = r0
        L1b:
            java.lang.Object[] r0 = r5.f54025b
            int r1 = r5.f54026c
            int r3 = r1 + 1
            r5.f54026c = r3
            r0[r1] = r6
            int r6 = r5.modCount
            int r6 = r6 + r2
            r5.modCount = r6
            return r2
    }

    public final void d(int r4) {
            r3 = this;
            if (r4 < 0) goto L7
            int r0 = r3.f54026c
            if (r4 >= r0) goto L7
            return
        L7:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            int r3 = r3.f54026c
            java.lang.String r1 = "Index:"
            java.lang.String r2 = ", Size:"
            java.lang.String r3 = J3.r.d(r4, r3, r1, r2)
            r0.<init>(r3)
            throw r0
    }

    @Override // com.google.android.gms.internal.play_billing.L0, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r7 != r6) goto L4
            return r0
        L4:
            boolean r1 = r7 instanceof java.util.List
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            boolean r1 = r7 instanceof java.util.RandomAccess
            if (r1 != 0) goto L13
            boolean r6 = super.equals(r7)
            return r6
        L13:
            r1 = r7
            java.util.List r1 = (java.util.List) r1
            int r3 = r6.f54026c
            int r4 = r1.size()
            if (r3 == r4) goto L1f
            return r2
        L1f:
            boolean r4 = r7 instanceof com.google.android.gms.internal.play_billing.R1
            if (r4 == 0) goto L3b
            com.google.android.gms.internal.play_billing.R1 r7 = (com.google.android.gms.internal.play_billing.R1) r7
            r1 = r2
        L26:
            if (r1 >= r3) goto L3a
            java.lang.Object[] r4 = r6.f54025b
            r4 = r4[r1]
            java.lang.Object[] r5 = r7.f54025b
            r5 = r5[r1]
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L37
            return r2
        L37:
            int r1 = r1 + 1
            goto L26
        L3a:
            return r0
        L3b:
            r7 = r2
        L3c:
            if (r7 >= r3) goto L50
            java.lang.Object[] r4 = r6.f54025b
            r4 = r4[r7]
            java.lang.Object r5 = r1.get(r7)
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L4d
            return r2
        L4d:
            int r7 = r7 + 1
            goto L3c
        L50:
            return r0
    }

    @Override // java.util.AbstractList, java.util.List
    public final java.lang.Object get(int r1) {
            r0 = this;
            r0.d(r1)
            java.lang.Object[] r0 = r0.f54025b
            r0 = r0[r1]
            return r0
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
            r4 = this;
            int r0 = r4.f54026c
            r1 = 0
            r2 = 1
        L4:
            if (r1 >= r0) goto L14
            int r2 = r2 * 31
            java.lang.Object[] r3 = r4.f54025b
            r3 = r3[r1]
            int r3 = r3.hashCode()
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L4
        L14:
            return r2
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC4821u1
    public final /* bridge */ /* synthetic */ com.google.android.gms.internal.play_billing.InterfaceC4821u1 p(int r3) {
            r2 = this;
            int r0 = r2.f54026c
            if (r3 < r0) goto L18
            if (r3 != 0) goto L9
            java.lang.Object[] r3 = com.google.android.gms.internal.play_billing.R1.f54023d
            goto Lf
        L9:
            java.lang.Object[] r0 = r2.f54025b
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r0, r3)
        Lf:
            com.google.android.gms.internal.play_billing.R1 r0 = new com.google.android.gms.internal.play_billing.R1
            int r2 = r2.f54026c
            r1 = 1
            r0.<init>(r3, r2, r1)
            return r0
        L18:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            r2.<init>()
            throw r2
    }

    @Override // com.google.android.gms.internal.play_billing.L0, java.util.AbstractList, java.util.List
    public final java.lang.Object remove(int r5) {
            r4 = this;
            r4.a()
            r4.d(r5)
            java.lang.Object[] r0 = r4.f54025b
            r1 = r0[r5]
            int r2 = r4.f54026c
            int r3 = r2 + (-1)
            if (r5 >= r3) goto L18
            int r3 = r5 + 1
            int r2 = r2 - r5
            int r2 = r2 + (-1)
            java.lang.System.arraycopy(r0, r3, r0, r5, r2)
        L18:
            int r5 = r4.f54026c
            int r5 = r5 + (-1)
            r4.f54026c = r5
            int r5 = r4.modCount
            int r5 = r5 + 1
            r4.modCount = r5
            return r1
    }

    @Override // java.util.AbstractList, java.util.List
    public final java.lang.Object set(int r3, java.lang.Object r4) {
            r2 = this;
            r2.a()
            r2.d(r3)
            java.lang.Object[] r0 = r2.f54025b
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
            int r0 = r0.f54026c
            return r0
    }
}
