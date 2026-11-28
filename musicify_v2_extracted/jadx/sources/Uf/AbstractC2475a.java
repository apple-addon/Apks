package Uf;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: Uf.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC2475a<E> extends z0<Object> implements ListIterator<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f22735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22736b;

    public AbstractC2475a(int i10, int i11) {
        F3.m.v(i11, i10);
        this.f22735a = i10;
        this.f22736b = i11;
    }

    public abstract E a(int i10);

    @Override // java.util.ListIterator
    @Deprecated
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f22736b < this.f22735a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f22736b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final E next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f22736b;
        this.f22736b = i10 + 1;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f22736b;
    }

    @Override // java.util.ListIterator
    public final E previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f22736b - 1;
        this.f22736b = i10;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f22736b - 1;
    }

    @Override // java.util.ListIterator
    @Deprecated
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
