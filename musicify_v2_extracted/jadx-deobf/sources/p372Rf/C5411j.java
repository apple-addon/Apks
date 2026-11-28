package p372Rf;

import java.util.Iterator;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: Rf.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5411j implements ListIterator, Iterator {

    /* JADX INFO: renamed from: a */
    public final int f18511a;

    /* JADX INFO: renamed from: b */
    public int f18512b;

    /* JADX INFO: renamed from: c */
    public final AbstractC5413l f18513c;

    public C5411j(AbstractC5413l abstractC5413l, int i10) {
        int size = abstractC5413l.size();
        if (i10 < 0 || i10 > size) {
            throw new IndexOutOfBoundsException(C5408g.m8033c(i10, size, "index"));
        }
        this.f18511a = size;
        this.f18512b = i10;
        this.f18513c = abstractC5413l;
    }

    /* JADX INFO: renamed from: a */
    public final Object m8040a(int i10) {
        return this.f18513c.get(i10);
    }

    @Override // java.util.ListIterator
    @Deprecated
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f18512b < this.f18511a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f18512b > 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f18512b;
        this.f18512b = i10 + 1;
        return m8040a(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f18512b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f18512b - 1;
        this.f18512b = i10;
        return m8040a(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f18512b - 1;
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
