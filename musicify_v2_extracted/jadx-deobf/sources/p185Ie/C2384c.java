package p185Ie;

import java.util.Iterator;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: Ie.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2384c implements ListIterator, Iterator {

    /* JADX INFO: renamed from: a */
    public final int f7698a;

    /* JADX INFO: renamed from: b */
    public int f7699b;

    /* JADX INFO: renamed from: c */
    public final AbstractC2387f f7700c;

    public C2384c(AbstractC2387f abstractC2387f, int i10) {
        int size = abstractC2387f.size();
        if (i10 < 0 || i10 > size) {
            throw new IndexOutOfBoundsException(C2393l.m3767c(i10, size, "index"));
        }
        this.f7698a = size;
        this.f7699b = i10;
        this.f7700c = abstractC2387f;
    }

    /* JADX INFO: renamed from: a */
    public final Object m3756a(int i10) {
        return this.f7700c.get(i10);
    }

    @Override // java.util.ListIterator
    @Deprecated
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f7699b < this.f7698a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f7699b > 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f7699b;
        this.f7699b = i10 + 1;
        return m3756a(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f7699b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f7699b - 1;
        this.f7699b = i10;
        return m3756a(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f7699b - 1;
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
