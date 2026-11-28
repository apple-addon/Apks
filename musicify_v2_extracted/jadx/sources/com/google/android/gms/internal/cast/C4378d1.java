package com.google.android.gms.internal.cast;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.d1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4378d1 extends AbstractC4513u1 implements ListIterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f53110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f53111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractC4394f1 f53112c;

    public C4378d1(AbstractC4394f1 abstractC4394f1, int i10) {
        int size = abstractC4394f1.size();
        W0.c(i10, size);
        this.f53110a = size;
        this.f53111b = i10;
        this.f53112c = abstractC4394f1;
    }

    public final Object a(int i10) {
        return this.f53112c.get(i10);
    }

    @Override // java.util.ListIterator
    @Deprecated
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f53111b < this.f53110a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f53111b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f53111b;
        this.f53111b = i10 + 1;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f53111b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f53111b - 1;
        this.f53111b = i10;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f53111b - 1;
    }

    @Override // java.util.ListIterator
    @Deprecated
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
