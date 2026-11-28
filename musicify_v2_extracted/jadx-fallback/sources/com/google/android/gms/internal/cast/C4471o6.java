package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.o6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4471o6 implements java.util.Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f53232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.cast.AbstractC4502s6 f53233c;

    public C4471o6(com.google.android.gms.internal.cast.AbstractC4502s6 r2) {
            r1 = this;
            r1.<init>()
            r1.f53233c = r2
            r0 = 0
            r1.f53231a = r0
            int r2 = r2.f()
            r1.f53232b = r2
            return
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r1 = this;
            int r0 = r1.f53231a
            int r1 = r1.f53232b
            if (r0 >= r1) goto L8
            r1 = 1
            return r1
        L8:
            r1 = 0
            return r1
    }

    @Override // java.util.Iterator
    public final java.lang.Object next() {
            r2 = this;
            int r0 = r2.f53231a
            int r1 = r2.f53232b
            if (r0 >= r1) goto L15
            int r1 = r0 + 1
            r2.f53231a = r1
            com.google.android.gms.internal.cast.s6 r2 = r2.f53233c
            byte r2 = r2.e(r0)
            java.lang.Byte r2 = java.lang.Byte.valueOf(r2)
            return r2
        L15:
            java.util.NoSuchElementException r2 = new java.util.NoSuchElementException
            r2.<init>()
            throw r2
    }

    @Override // java.util.Iterator
    public final void remove() {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }
}
