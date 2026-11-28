package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.k1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4434k1 extends com.google.android.gms.internal.cast.AbstractC4513u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f53180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f53181b;

    public C4434k1(java.lang.Object r1) {
            r0 = this;
            r0.<init>()
            r0.f53180a = r1
            return
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r0 = this;
            boolean r0 = r0.f53181b
            if (r0 != 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    @Override // java.util.Iterator
    public final java.lang.Object next() {
            r1 = this;
            boolean r0 = r1.f53181b
            if (r0 != 0) goto La
            r0 = 1
            r1.f53181b = r0
            java.lang.Object r1 = r1.f53180a
            return r1
        La:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            r1.<init>()
            throw r1
    }
}
