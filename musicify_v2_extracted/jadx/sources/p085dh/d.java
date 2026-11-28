package p085dh;

import java.util.ListIterator;
import kotlin.jvm.internal.l;
import p328pi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d<E> implements ListIterator<E>, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ListIterator<E> f56887a;

    /* JADX WARN: Multi-variable type inference failed */
    public d(ListIterator<? extends E> delegate) {
        l.g(delegate, "delegate");
        this.f56887a = delegate;
    }

    @Override // java.util.ListIterator
    public final void add(E e10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f56887a.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f56887a.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final E next() {
        return this.f56887a.next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f56887a.nextIndex();
    }

    @Override // java.util.ListIterator
    public final E previous() {
        return this.f56887a.previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f56887a.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final void set(E e10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
