package Je;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: Je.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1512o extends AbstractC1520x implements ListIterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9359b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r f9360c;

    public C1512o(r rVar, int i10) {
        int size = rVar.size();
        if (i10 < 0 || i10 > size) {
            throw new IndexOutOfBoundsException(C1507j.c(i10, size, "index"));
        }
        this.f9358a = size;
        this.f9359b = i10;
        this.f9360c = rVar;
    }

    public final Object a(int i10) {
        return this.f9360c.get(i10);
    }

    @Override // java.util.ListIterator
    @Deprecated
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f9359b < this.f9358a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f9359b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f9359b;
        this.f9359b = i10 + 1;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f9359b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f9359b - 1;
        this.f9359b = i10;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f9359b - 1;
    }

    @Override // java.util.ListIterator
    @Deprecated
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
