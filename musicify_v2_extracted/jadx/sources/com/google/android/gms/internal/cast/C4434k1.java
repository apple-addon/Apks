package com.google.android.gms.internal.cast;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.k1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4434k1 extends AbstractC4513u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f53180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f53181b;

    public C4434k1(Object obj) {
        this.f53180a = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f53181b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f53181b) {
            throw new NoSuchElementException();
        }
        this.f53181b = true;
        return this.f53180a;
    }
}
