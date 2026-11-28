package Rf;

import java.util.Iterator;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements ListIterator, Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f18275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f18276c;

    public j(l lVar, int i10) {
        int size = lVar.size();
        if (i10 < 0 || i10 > size) {
            throw new IndexOutOfBoundsException(C2021g.c(i10, size, "index"));
        }
        this.f18274a = size;
        this.f18275b = i10;
        this.f18276c = lVar;
    }

    public final Object a(int i10) {
        return this.f18276c.get(i10);
    }

    @Override // java.util.ListIterator
    @Deprecated
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f18275b < this.f18274a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f18275b > 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f18275b;
        this.f18275b = i10 + 1;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f18275b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f18275b - 1;
        this.f18275b = i10;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f18275b - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    @Deprecated
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    @Deprecated
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
