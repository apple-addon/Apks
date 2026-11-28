package p206Je;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: Je.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2904o extends AbstractC2913x implements ListIterator {

    /* JADX INFO: renamed from: a */
    public final int f9470a;

    /* JADX INFO: renamed from: b */
    public int f9471b;

    /* JADX INFO: renamed from: c */
    public final AbstractC2907r f9472c;

    public C2904o(AbstractC2907r abstractC2907r, int i10) {
        int size = abstractC2907r.size();
        if (i10 < 0 || i10 > size) {
            throw new IndexOutOfBoundsException(C2899j.m4734c(i10, size, "index"));
        }
        this.f9470a = size;
        this.f9471b = i10;
        this.f9472c = abstractC2907r;
    }

    /* JADX INFO: renamed from: a */
    public final Object m4741a(int i10) {
        return this.f9472c.get(i10);
    }

    @Override // java.util.ListIterator
    @Deprecated
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f9471b < this.f9470a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f9471b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f9471b;
        this.f9471b = i10 + 1;
        return m4741a(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f9471b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f9471b - 1;
        this.f9471b = i10;
        return m4741a(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f9471b - 1;
    }

    @Override // java.util.ListIterator
    @Deprecated
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
