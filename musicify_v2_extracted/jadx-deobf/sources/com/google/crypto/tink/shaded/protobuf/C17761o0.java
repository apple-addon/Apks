package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.o0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17761o0 extends AbstractList<String> implements InterfaceC17711E, RandomAccess {

    /* JADX INFO: renamed from: a */
    public final C17710D f56979a;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.o0$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements ListIterator<String> {

        /* JADX INFO: renamed from: a */
        public ListIterator<String> f56980a;

        @Override // java.util.ListIterator
        public final void add(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            return this.f56980a.hasNext();
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.f56980a.hasPrevious();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final Object next() {
            return this.f56980a.next();
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.f56980a.nextIndex();
        }

        @Override // java.util.ListIterator
        public final String previous() {
            return this.f56980a.previous();
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return this.f56980a.previousIndex();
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

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.o0$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements Iterator<String> {

        /* JADX INFO: renamed from: a */
        public Iterator<String> f56981a;

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f56981a.hasNext();
        }

        @Override // java.util.Iterator
        public final String next() {
            return this.f56981a.next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public C17761o0(C17710D c17710d) {
        this.f56979a = c17710d;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17711E
    /* JADX INFO: renamed from: C */
    public final Object mo22601C(int i10) {
        return this.f56979a.f56853b.get(i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17711E
    /* JADX INFO: renamed from: D0 */
    public final void mo22602D0(AbstractC17746h abstractC17746h) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        return (String) this.f56979a.get(i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17711E
    /* JADX INFO: renamed from: h */
    public final List<?> mo22603h() {
        return Collections.unmodifiableList(this.f56979a.f56853b);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<String> iterator() {
        b bVar = new b();
        bVar.f56981a = this.f56979a.iterator();
        return bVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<String> listIterator(int i10) {
        a aVar = new a();
        aVar.f56980a = this.f56979a.listIterator(i10);
        return aVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f56979a.size();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17711E
    /* JADX INFO: renamed from: o */
    public final InterfaceC17711E mo22605o() {
        return this;
    }
}
