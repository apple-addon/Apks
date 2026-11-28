package com.google.android.gms.internal.play_billing;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A extends S implements ListIterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f53936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f53937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final D f53938c;

    public A(D d10, int i10) {
        int size = d10.size();
        r.b(i10, size);
        this.f53936a = size;
        this.f53937b = i10;
        this.f53938c = d10;
    }

    public final Object a(int i10) {
        return this.f53938c.get(i10);
    }

    @Override // java.util.ListIterator
    @Deprecated
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f53937b < this.f53936a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f53937b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f53937b;
        this.f53937b = i10 + 1;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f53937b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f53937b - 1;
        this.f53937b = i10;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f53937b - 1;
    }

    @Override // java.util.ListIterator
    @Deprecated
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
