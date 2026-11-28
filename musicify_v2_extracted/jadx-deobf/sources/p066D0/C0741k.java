package p066D0;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: D0.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0741k<E> extends AbstractC0731a<E> {

    /* JADX INFO: renamed from: c */
    public final E f2484c;

    public C0741k(E e10, int i10) {
        super(i10, 1);
        this.f2484c = e10;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final E next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f2458a++;
        return this.f2484c;
    }

    @Override // java.util.ListIterator
    public final E previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        this.f2458a--;
        return this.f2484c;
    }
}
