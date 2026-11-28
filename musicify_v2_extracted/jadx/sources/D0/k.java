package D0;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k<E> extends a<E> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final E f2485c;

    public k(E e10, int i10) {
        super(i10, 1);
        this.f2485c = e10;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final E next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f2459a++;
        return this.f2485c;
    }

    @Override // java.util.ListIterator
    public final E previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        this.f2459a--;
        return this.f2485c;
    }
}
