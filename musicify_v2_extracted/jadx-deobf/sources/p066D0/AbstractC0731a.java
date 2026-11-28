package p066D0;

import java.util.ListIterator;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: D0.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0731a<E> implements ListIterator<E>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public int f2458a;

    /* JADX INFO: renamed from: b */
    public int f2459b;

    public AbstractC0731a(int i10, int i11) {
        this.f2458a = i10;
        this.f2459b = i11;
    }

    @Override // java.util.ListIterator
    public void add(E e10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f2458a < this.f2459b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f2458a > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f2458a;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f2458a - 1;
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
