package p042bi;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class I<T> extends AbstractC3143g<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f36214a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements ListIterator<T>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ListIterator<T> f36215a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ I<T> f36216b;

        public a(I<T> i10, int i11) {
            this.f36216b = i10;
            this.f36215a = i10.f36214a.listIterator(s.C(i11, i10));
        }

        @Override // java.util.ListIterator
        public final void add(T t9) {
            ListIterator<T> listIterator = this.f36215a;
            listIterator.add(t9);
            listIterator.previous();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            return this.f36215a.hasPrevious();
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.f36215a.hasNext();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final T next() {
            return this.f36215a.previous();
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return o.s(this.f36216b) - this.f36215a.previousIndex();
        }

        @Override // java.util.ListIterator
        public final T previous() {
            return this.f36215a.next();
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return o.s(this.f36216b) - this.f36215a.nextIndex();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
            this.f36215a.remove();
        }

        @Override // java.util.ListIterator
        public final void set(T t9) {
            this.f36215a.set(t9);
        }
    }

    public I(ArrayList arrayList) {
        this.f36214a = arrayList;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, T t9) {
        this.f36214a.add(s.C(i10, this), t9);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.f36214a.clear();
    }

    @Override // p042bi.AbstractC3143g
    public final int d() {
        return this.f36214a.size();
    }

    @Override // p042bi.AbstractC3143g
    public final T e(int i10) {
        return (T) this.f36214a.remove(s.B(i10, this));
    }

    @Override // java.util.AbstractList, java.util.List
    public final T get(int i10) {
        return (T) this.f36214a.get(s.B(i10, this));
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<T> iterator() {
        return new a(this, 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<T> listIterator() {
        return new a(this, 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final T set(int i10, T t9) {
        return (T) this.f36214a.set(s.B(i10, this), t9);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<T> listIterator(int i10) {
        return new a(this, i10);
    }
}
