package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o0 extends AbstractList<String> implements E, RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D f55505a;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements ListIterator<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ListIterator<String> f55506a;

        @Override // java.util.ListIterator
        public final void add(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            return this.f55506a.hasNext();
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.f55506a.hasPrevious();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final Object next() {
            return this.f55506a.next();
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.f55506a.nextIndex();
        }

        @Override // java.util.ListIterator
        public final String previous() {
            return this.f55506a.previous();
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return this.f55506a.previousIndex();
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
        public Iterator<String> f55507a;

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f55507a.hasNext();
        }

        @Override // java.util.Iterator
        public final String next() {
            return this.f55507a.next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public o0(D d10) {
        this.f55505a = d10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.E
    public final Object C(int i10) {
        return this.f55505a.f55380b.get(i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.E
    public final void D0(AbstractC4857h abstractC4857h) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        return (String) this.f55505a.get(i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.E
    public final List<?> h() {
        return Collections.unmodifiableList(this.f55505a.f55380b);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<String> iterator() {
        b bVar = new b();
        bVar.f55507a = this.f55505a.iterator();
        return bVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<String> listIterator(int i10) {
        a aVar = new a();
        aVar.f55506a = this.f55505a.listIterator(i10);
        return aVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f55505a.size();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.E
    public final E o() {
        return this;
    }
}
