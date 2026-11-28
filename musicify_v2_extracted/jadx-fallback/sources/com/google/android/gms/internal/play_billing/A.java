package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A extends com.google.android.gms.internal.play_billing.S implements java.util.ListIterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f53936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f53937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.gms.internal.play_billing.D f53938c;

    public A(com.google.android.gms.internal.play_billing.D r2, int r3) {
            r1 = this;
            int r0 = r2.size()
            r1.<init>()
            com.google.android.gms.internal.play_billing.r.b(r3, r0)
            r1.f53936a = r0
            r1.f53937b = r3
            r1.f53938c = r2
            return
    }

    public final java.lang.Object a(int r1) {
            r0 = this;
            com.google.android.gms.internal.play_billing.D r0 = r0.f53938c
            java.lang.Object r0 = r0.get(r1)
            return r0
    }

    @Override // java.util.ListIterator
    @java.lang.Deprecated
    public final void add(java.lang.Object r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
            r1 = this;
            int r0 = r1.f53937b
            int r1 = r1.f53936a
            if (r0 >= r1) goto L8
            r1 = 1
            return r1
        L8:
            r1 = 0
            return r1
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
            r0 = this;
            int r0 = r0.f53937b
            if (r0 <= 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final java.lang.Object next() {
            r2 = this;
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L11
            int r0 = r2.f53937b
            int r1 = r0 + 1
            r2.f53937b = r1
            java.lang.Object r2 = r2.a(r0)
            return r2
        L11:
            java.util.NoSuchElementException r2 = new java.util.NoSuchElementException
            r2.<init>()
            throw r2
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
            r0 = this;
            int r0 = r0.f53937b
            return r0
    }

    @Override // java.util.ListIterator
    public final java.lang.Object previous() {
            r1 = this;
            boolean r0 = r1.hasPrevious()
            if (r0 == 0) goto L11
            int r0 = r1.f53937b
            int r0 = r0 + (-1)
            r1.f53937b = r0
            java.lang.Object r1 = r1.a(r0)
            return r1
        L11:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            r1.<init>()
            throw r1
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
            r0 = this;
            int r0 = r0.f53937b
            int r0 = r0 + (-1)
            return r0
    }

    @Override // java.util.ListIterator
    @java.lang.Deprecated
    public final void set(java.lang.Object r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }
}
