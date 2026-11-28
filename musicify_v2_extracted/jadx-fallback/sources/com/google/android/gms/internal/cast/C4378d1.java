package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.d1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4378d1 extends com.google.android.gms.internal.cast.AbstractC4513u1 implements java.util.ListIterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f53110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f53111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.AbstractC4394f1 f53112c;

    public C4378d1(com.google.android.gms.internal.cast.AbstractC4394f1 r2, int r3) {
            r1 = this;
            int r0 = r2.size()
            r1.<init>()
            com.google.android.gms.internal.cast.W0.c(r3, r0)
            r1.f53110a = r0
            r1.f53111b = r3
            r1.f53112c = r2
            return
    }

    public final java.lang.Object a(int r1) {
            r0 = this;
            com.google.android.gms.internal.cast.f1 r0 = r0.f53112c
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
            int r0 = r1.f53111b
            int r1 = r1.f53110a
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
            int r0 = r0.f53111b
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
            int r0 = r2.f53111b
            int r1 = r0 + 1
            r2.f53111b = r1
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
            int r0 = r0.f53111b
            return r0
    }

    @Override // java.util.ListIterator
    public final java.lang.Object previous() {
            r1 = this;
            boolean r0 = r1.hasPrevious()
            if (r0 == 0) goto L11
            int r0 = r1.f53111b
            int r0 = r0 + (-1)
            r1.f53111b = r0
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
            int r0 = r0.f53111b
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
