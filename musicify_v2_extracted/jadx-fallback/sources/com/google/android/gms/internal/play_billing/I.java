package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class I extends com.google.android.gms.internal.play_billing.S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f53961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f53962b;

    public I(java.lang.Object r1) {
            r0 = this;
            r0.<init>()
            r0.f53961a = r1
            return
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r0 = this;
            boolean r0 = r0.f53962b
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
            boolean r0 = r1.f53962b
            if (r0 != 0) goto La
            r0 = 1
            r1.f53962b = r0
            java.lang.Object r1 = r1.f53961a
            return r1
        La:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            r1.<init>()
            throw r1
    }
}
