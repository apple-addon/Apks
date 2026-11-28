package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class D extends com.google.android.gms.internal.play_billing.AbstractC4839z implements java.util.List, java.util.RandomAccess {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.android.gms.internal.play_billing.A f53943b = null;

    static {
            com.google.android.gms.internal.play_billing.A r0 = new com.google.android.gms.internal.play_billing.A
            com.google.android.gms.internal.play_billing.J r1 = com.google.android.gms.internal.play_billing.J.f53966e
            r2 = 0
            r0.<init>(r1, r2)
            com.google.android.gms.internal.play_billing.D.f53943b = r0
            return
    }

    public static com.google.android.gms.internal.play_billing.J u(int r1, java.lang.Object[] r2) {
            if (r1 != 0) goto L5
            com.google.android.gms.internal.play_billing.J r1 = com.google.android.gms.internal.play_billing.J.f53966e
            return r1
        L5:
            com.google.android.gms.internal.play_billing.J r0 = new com.google.android.gms.internal.play_billing.J
            r0.<init>(r1, r2)
            return r0
    }

    public static com.google.android.gms.internal.play_billing.D y(java.util.List r3) {
            boolean r0 = r3 instanceof com.google.android.gms.internal.play_billing.AbstractC4839z
            if (r0 == 0) goto L1c
            com.google.android.gms.internal.play_billing.z r3 = (com.google.android.gms.internal.play_billing.AbstractC4839z) r3
            com.google.android.gms.internal.play_billing.D r3 = r3.g()
            boolean r0 = r3.q()
            if (r0 == 0) goto L1b
            java.lang.Object[] r0 = com.google.android.gms.internal.play_billing.AbstractC4839z.f54182a
            java.lang.Object[] r3 = r3.toArray(r0)
            int r0 = r3.length
            com.google.android.gms.internal.play_billing.J r3 = u(r0, r3)
        L1b:
            return r3
        L1c:
            java.lang.Object[] r3 = r3.toArray()
            int r0 = r3.length
            r1 = 0
        L22:
            if (r1 >= r0) goto L37
            r2 = r3[r1]
            if (r2 == 0) goto L2b
            int r1 = r1 + 1
            goto L22
        L2b:
            java.lang.NullPointerException r3 = new java.lang.NullPointerException
            java.lang.String r0 = "at index "
            java.lang.String r0 = F9.c.a(r1, r0)
            r3.<init>(r0)
            throw r3
        L37:
            com.google.android.gms.internal.play_billing.J r3 = u(r0, r3)
            return r3
    }

    public final com.google.android.gms.internal.play_billing.A A(int r2) {
            r1 = this;
            int r0 = r1.size()
            com.google.android.gms.internal.play_billing.r.b(r2, r0)
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L10
            com.google.android.gms.internal.play_billing.A r1 = com.google.android.gms.internal.play_billing.D.f53943b
            return r1
        L10:
            com.google.android.gms.internal.play_billing.A r0 = new com.google.android.gms.internal.play_billing.A
            r0.<init>(r1, r2)
            return r0
    }

    @Override // java.util.List
    @java.lang.Deprecated
    public final void add(int r1, java.lang.Object r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.List
    @java.lang.Deprecated
    public final boolean addAll(int r1, java.util.Collection r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(java.lang.Object r1) {
            r0 = this;
            int r0 = r0.indexOf(r1)
            if (r0 < 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4839z
    public int d(java.lang.Object[] r4) {
            r3 = this;
            int r0 = r3.size()
            r1 = 0
        L5:
            if (r1 >= r0) goto L10
            java.lang.Object r2 = r3.get(r1)
            r4[r1] = r2
            int r1 = r1 + 1
            goto L5
        L10:
            return r0
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(java.lang.Object r6) {
            r5 = this;
            if (r6 != r5) goto L3
            goto L59
        L3:
            boolean r0 = r6 instanceof java.util.List
            r1 = 0
            if (r0 != 0) goto L9
            goto L5b
        L9:
            java.util.List r6 = (java.util.List) r6
            int r0 = r5.size()
            int r2 = r6.size()
            if (r0 == r2) goto L16
            goto L5b
        L16:
            boolean r2 = r6 instanceof java.util.RandomAccess
            if (r2 == 0) goto L2f
            r2 = r1
        L1b:
            if (r2 >= r0) goto L59
            java.lang.Object r3 = r5.get(r2)
            java.lang.Object r4 = r6.get(r2)
            boolean r3 = java.util.Objects.equals(r3, r4)
            if (r3 != 0) goto L2c
            goto L5b
        L2c:
            int r2 = r2 + 1
            goto L1b
        L2f:
            com.google.android.gms.internal.play_billing.A r5 = r5.A(r1)
            java.util.Iterator r6 = r6.iterator()
        L37:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L53
            boolean r0 = r6.hasNext()
            if (r0 != 0) goto L44
            goto L5b
        L44:
            java.lang.Object r0 = r5.next()
            java.lang.Object r2 = r6.next()
            boolean r0 = java.util.Objects.equals(r0, r2)
            if (r0 != 0) goto L37
            goto L5b
        L53:
            boolean r5 = r6.hasNext()
            if (r5 != 0) goto L5b
        L59:
            r5 = 1
            return r5
        L5b:
            return r1
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4839z
    @java.lang.Deprecated
    public final com.google.android.gms.internal.play_billing.D g() {
            r0 = this;
            return r0
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
            r4 = this;
            int r0 = r4.size()
            r1 = 0
            r2 = 1
        L6:
            if (r1 >= r0) goto L16
            int r2 = r2 * 31
            java.lang.Object r3 = r4.get(r1)
            int r3 = r3.hashCode()
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L6
        L16:
            return r2
    }

    @Override // java.util.List
    public final int indexOf(java.lang.Object r5) {
            r4 = this;
            r0 = -1
            if (r5 != 0) goto L4
            return r0
        L4:
            int r1 = r4.size()
            r2 = 0
        L9:
            if (r2 >= r1) goto L19
            java.lang.Object r3 = r4.get(r2)
            boolean r3 = r5.equals(r3)
            if (r3 == 0) goto L16
            return r2
        L16:
            int r2 = r2 + 1
            goto L9
        L19:
            return r0
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4839z, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final /* synthetic */ java.util.Iterator iterator() {
            r1 = this;
            r0 = 0
            com.google.android.gms.internal.play_billing.A r1 = r1.A(r0)
            return r1
    }

    @Override // java.util.List
    public final int lastIndexOf(java.lang.Object r4) {
            r3 = this;
            r0 = -1
            if (r4 != 0) goto L4
            return r0
        L4:
            int r1 = r3.size()
            int r1 = r1 + r0
        L9:
            if (r1 < 0) goto L19
            java.lang.Object r2 = r3.get(r1)
            boolean r2 = r4.equals(r2)
            if (r2 == 0) goto L16
            return r1
        L16:
            int r1 = r1 + (-1)
            goto L9
        L19:
            return r0
    }

    @Override // java.util.List
    public final /* synthetic */ java.util.ListIterator listIterator() {
            r1 = this;
            r0 = 0
            com.google.android.gms.internal.play_billing.A r1 = r1.A(r0)
            return r1
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ java.util.ListIterator listIterator(int r1) {
            r0 = this;
            com.google.android.gms.internal.play_billing.A r0 = r0.A(r1)
            return r0
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4839z
    public final com.google.android.gms.internal.play_billing.S n() {
            r1 = this;
            r0 = 0
            com.google.android.gms.internal.play_billing.A r1 = r1.A(r0)
            return r1
    }

    @Override // java.util.List
    @java.lang.Deprecated
    public final java.lang.Object remove(int r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    public com.google.android.gms.internal.play_billing.D s(int r2, int r3) {
            r1 = this;
            int r0 = r1.size()
            com.google.android.gms.internal.play_billing.r.c(r2, r3, r0)
            int r3 = r3 - r2
            int r0 = r1.size()
            if (r3 != r0) goto Lf
            return r1
        Lf:
            if (r3 != 0) goto L14
            com.google.android.gms.internal.play_billing.J r1 = com.google.android.gms.internal.play_billing.J.f53966e
            return r1
        L14:
            com.google.android.gms.internal.play_billing.B r0 = new com.google.android.gms.internal.play_billing.B
            r0.<init>(r1, r2, r3)
            return r0
    }

    @Override // java.util.List
    @java.lang.Deprecated
    public final java.lang.Object set(int r1, java.lang.Object r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    public /* bridge */ /* synthetic */ java.util.List subList(int r1, int r2) {
            r0 = this;
            com.google.android.gms.internal.play_billing.D r0 = r0.s(r1, r2)
            return r0
    }
}
