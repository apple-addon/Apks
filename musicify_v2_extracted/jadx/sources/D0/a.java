package D0;

import java.util.ListIterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class a<E> implements ListIterator<E>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2460b;

    public a(int i10, int i11) {
        this.f2459a = i10;
        this.f2460b = i11;
    }

    @Override // java.util.ListIterator
    public void add(E e10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f2459a < this.f2460b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f2459a > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f2459a;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f2459a - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public void set(E e10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
