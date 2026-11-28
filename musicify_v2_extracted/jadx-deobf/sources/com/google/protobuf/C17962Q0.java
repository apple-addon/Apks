package com.google.protobuf;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.protobuf.Q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17962Q0 extends AbstractList<String> implements InterfaceC17961Q, RandomAccess {

    /* JADX INFO: renamed from: a */
    public final C17959P f57281a;

    /* JADX INFO: renamed from: com.google.protobuf.Q0$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements ListIterator<String> {

        /* JADX INFO: renamed from: a */
        public ListIterator<String> f57282a;

        @Override // java.util.ListIterator
        public final void add(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            return this.f57282a.hasNext();
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.f57282a.hasPrevious();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final Object next() {
            return this.f57282a.next();
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.f57282a.nextIndex();
        }

        @Override // java.util.ListIterator
        public final String previous() {
            return this.f57282a.previous();
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return this.f57282a.previousIndex();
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

    /* JADX INFO: renamed from: com.google.protobuf.Q0$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements Iterator<String> {

        /* JADX INFO: renamed from: a */
        public Iterator<String> f57283a;

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f57283a.hasNext();
        }

        @Override // java.util.Iterator
        public final String next() {
            return this.f57283a.next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public C17962Q0(C17959P c17959p) {
        this.f57281a = c17959p;
    }

    @Override // com.google.protobuf.InterfaceC17961Q
    /* JADX INFO: renamed from: C */
    public final Object mo23335C(int i10) {
        return this.f57281a.f57280b.get(i10);
    }

    @Override // com.google.protobuf.InterfaceC17961Q
    /* JADX INFO: renamed from: G */
    public final void mo23336G(AbstractC17989h abstractC17989h) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        return (String) this.f57281a.get(i10);
    }

    @Override // com.google.protobuf.InterfaceC17961Q
    /* JADX INFO: renamed from: h */
    public final List<?> mo23337h() {
        return Collections.unmodifiableList(this.f57281a.f57280b);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<String> iterator() {
        b bVar = new b();
        bVar.f57283a = this.f57281a.iterator();
        return bVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<String> listIterator(int i10) {
        a aVar = new a();
        aVar.f57282a = this.f57281a.listIterator(i10);
        return aVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f57281a.size();
    }

    @Override // com.google.protobuf.InterfaceC17961Q
    /* JADX INFO: renamed from: t */
    public final AbstractC17989h mo23339t(int i10) {
        return this.f57281a.mo23339t(i10);
    }

    @Override // com.google.protobuf.InterfaceC17961Q
    /* JADX INFO: renamed from: o */
    public final InterfaceC17961Q mo23338o() {
        return this;
    }
}
