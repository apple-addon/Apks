package bi;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: bi.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10057I<T> extends AbstractC10068g<T> {

    /* JADX INFO: renamed from: a */
    public final ArrayList f36775a;

    /* JADX INFO: renamed from: bi.I$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements ListIterator<T>, InterfaceC21665a {

        /* JADX INFO: renamed from: a */
        public final ListIterator<T> f36776a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C10057I<T> f36777b;

        public a(C10057I<T> c10057i, int i10) {
            this.f36777b = c10057i;
            this.f36776a = c10057i.f36775a.listIterator(C10080s.m14399C(i10, c10057i));
        }

        @Override // java.util.ListIterator
        public final void add(T t9) {
            ListIterator<T> listIterator = this.f36776a;
            listIterator.add(t9);
            listIterator.previous();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            return this.f36776a.hasPrevious();
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.f36776a.hasNext();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final T next() {
            return this.f36776a.previous();
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return C10076o.m14389s(this.f36777b) - this.f36776a.previousIndex();
        }

        @Override // java.util.ListIterator
        public final T previous() {
            return this.f36776a.next();
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return C10076o.m14389s(this.f36777b) - this.f36776a.nextIndex();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
            this.f36776a.remove();
        }

        @Override // java.util.ListIterator
        public final void set(T t9) {
            this.f36776a.set(t9);
        }
    }

    public C10057I(ArrayList arrayList) {
        this.f36775a = arrayList;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, T t9) {
        this.f36775a.add(C10080s.m14399C(i10, this), t9);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.f36775a.clear();
    }

    @Override // bi.AbstractC10068g
    /* JADX INFO: renamed from: d */
    public final int mo1339d() {
        return this.f36775a.size();
    }

    @Override // bi.AbstractC10068g
    /* JADX INFO: renamed from: e */
    public final T mo1340e(int i10) {
        return (T) this.f36775a.remove(C10080s.m14398B(i10, this));
    }

    @Override // java.util.AbstractList, java.util.List
    public final T get(int i10) {
        return (T) this.f36775a.get(C10080s.m14398B(i10, this));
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
        return (T) this.f36775a.set(C10080s.m14398B(i10, this), t9);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<T> listIterator(int i10) {
        return new a(this, i10);
    }
}
