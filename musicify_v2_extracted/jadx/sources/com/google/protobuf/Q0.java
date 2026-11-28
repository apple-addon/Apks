package com.google.protobuf;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Q0 extends AbstractList<String> implements Q, RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final P f55803a;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements ListIterator<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ListIterator<String> f55804a;

        @Override // java.util.ListIterator
        public final void add(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            return this.f55804a.hasNext();
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.f55804a.hasPrevious();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final Object next() {
            return this.f55804a.next();
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.f55804a.nextIndex();
        }

        @Override // java.util.ListIterator
        public final String previous() {
            return this.f55804a.previous();
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return this.f55804a.previousIndex();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator
        public final void set(String str) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements Iterator<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Iterator<String> f55805a;

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f55805a.hasNext();
        }

        @Override // java.util.Iterator
        public final String next() {
            return this.f55805a.next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public Q0(P p8) {
        this.f55803a = p8;
    }

    @Override // com.google.protobuf.Q
    public final Object C(int i10) {
        return this.f55803a.f55802b.get(i10);
    }

    @Override // com.google.protobuf.Q
    public final void G(AbstractC4890h abstractC4890h) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        return (String) this.f55803a.get(i10);
    }

    @Override // com.google.protobuf.Q
    public final List<?> h() {
        return Collections.unmodifiableList(this.f55803a.f55802b);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<String> iterator() {
        b bVar = new b();
        bVar.f55805a = this.f55803a.iterator();
        return bVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<String> listIterator(int i10) {
        a aVar = new a();
        aVar.f55804a = this.f55803a.listIterator(i10);
        return aVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f55803a.size();
    }

    @Override // com.google.protobuf.Q
    public final AbstractC4890h t(int i10) {
        return this.f55803a.t(i10);
    }

    @Override // com.google.protobuf.Q
    public final Q o() {
        return this;
    }
}
