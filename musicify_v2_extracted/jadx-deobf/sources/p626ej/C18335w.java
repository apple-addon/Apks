package p626ej;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: renamed from: ej.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18335w extends AbstractList<String> implements RandomAccess, InterfaceC18326n {

    /* JADX INFO: renamed from: a */
    public final C18325m f58957a;

    /* JADX INFO: renamed from: ej.w$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements ListIterator<String> {

        /* JADX INFO: renamed from: a */
        public ListIterator<String> f58958a;

        @Override // java.util.ListIterator
        public final void add(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            return this.f58958a.hasNext();
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.f58958a.hasPrevious();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final Object next() {
            return this.f58958a.next();
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.f58958a.nextIndex();
        }

        @Override // java.util.ListIterator
        public final String previous() {
            return this.f58958a.previous();
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return this.f58958a.previousIndex();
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

    /* JADX INFO: renamed from: ej.w$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements Iterator<String> {

        /* JADX INFO: renamed from: a */
        public Iterator<String> f58959a;

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f58959a.hasNext();
        }

        @Override // java.util.Iterator
        public final String next() {
            return this.f58959a.next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public C18335w(C18325m c18325m) {
        this.f58957a = c18325m;
    }

    @Override // p626ej.InterfaceC18326n
    /* JADX INFO: renamed from: A0 */
    public final void mo24432A0(C18327o c18327o) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        return (String) this.f58957a.get(i10);
    }

    @Override // p626ej.InterfaceC18326n
    /* JADX INFO: renamed from: h */
    public final List<?> mo24433h() {
        return Collections.unmodifiableList(this.f58957a.f58922a);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<String> iterator() {
        b bVar = new b();
        bVar.f58959a = this.f58957a.iterator();
        return bVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<String> listIterator(int i10) {
        a aVar = new a();
        aVar.f58958a = this.f58957a.listIterator(i10);
        return aVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f58957a.size();
    }

    @Override // p626ej.InterfaceC18326n
    /* JADX INFO: renamed from: t */
    public final AbstractC18315c mo24435t(int i10) {
        return this.f58957a.mo24435t(i10);
    }

    @Override // p626ej.InterfaceC18326n
    /* JADX INFO: renamed from: o */
    public final C18335w mo24434o() {
        return this;
    }
}
