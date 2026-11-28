package p607dh;

import java.util.ListIterator;
import kotlin.jvm.internal.C19981l;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: dh.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18158d<E> implements ListIterator<E>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ListIterator<E> f58396a;

    /* JADX WARN: Multi-variable type inference failed */
    public C18158d(ListIterator<? extends E> delegate) {
        C19981l.m26525g(delegate, "delegate");
        this.f58396a = delegate;
    }

    @Override // java.util.ListIterator
    public final void add(E e10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f58396a.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f58396a.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final E next() {
        return this.f58396a.next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f58396a.nextIndex();
    }

    @Override // java.util.ListIterator
    public final E previous() {
        return this.f58396a.previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f58396a.previousIndex();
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
