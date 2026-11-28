package p434Uf;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.AbstractSequentialList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import p413Tf.InterfaceC6463e;

/* JADX INFO: renamed from: Uf.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6778S {

    /* JADX INFO: renamed from: Uf.S$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a<F, T> extends AbstractList<T> implements RandomAccess, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a */
        public final List<F> f23008a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC6463e<? super F, ? extends T> f23009b;

        /* JADX INFO: renamed from: Uf.S$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C26042a extends AbstractC6835y0<F, T> {
            public C26042a(ListIterator listIterator) {
                super(listIterator);
            }

            @Override // p434Uf.AbstractC6833x0
            /* JADX INFO: renamed from: a */
            public final T mo9158a(F f10) {
                return a.this.f23009b.apply(f10);
            }
        }

        public a(InterfaceC6463e interfaceC6463e, List list) {
            list.getClass();
            this.f23008a = list;
            this.f23009b = interfaceC6463e;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final void clear() {
            this.f23008a.clear();
        }

        @Override // java.util.AbstractList, java.util.List
        public final T get(int i10) {
            return this.f23009b.apply(this.f23008a.get(i10));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean isEmpty() {
            return this.f23008a.isEmpty();
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public final Iterator<T> iterator() {
            return listIterator();
        }

        @Override // java.util.AbstractList, java.util.List
        public final ListIterator<T> listIterator(int i10) {
            return new C26042a(this.f23008a.listIterator(i10));
        }

        @Override // java.util.AbstractList, java.util.List
        public final T remove(int i10) {
            return this.f23009b.apply(this.f23008a.remove(i10));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
            return this.f23008a.size();
        }
    }

    /* JADX INFO: renamed from: Uf.S$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b<F, T> extends AbstractSequentialList<T> implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a */
        public final List<F> f23011a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC6463e<? super F, ? extends T> f23012b;

        /* JADX INFO: renamed from: Uf.S$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a extends AbstractC6835y0<F, T> {
            public a(ListIterator listIterator) {
                super(listIterator);
            }

            @Override // p434Uf.AbstractC6833x0
            /* JADX INFO: renamed from: a */
            public final T mo9158a(F f10) {
                return b.this.f23012b.apply(f10);
            }
        }

        public b(InterfaceC6463e interfaceC6463e, List list) {
            list.getClass();
            this.f23011a = list;
            this.f23012b = interfaceC6463e;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final void clear() {
            this.f23011a.clear();
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public final ListIterator<T> listIterator(int i10) {
            return new a(this.f23011a.listIterator(i10));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
            return this.f23011a.size();
        }
    }

    /* JADX INFO: renamed from: a */
    public static AbstractList m9160a(InterfaceC6463e interfaceC6463e, List list) {
        return list instanceof RandomAccess ? new a(interfaceC6463e, list) : new b(interfaceC6463e, list);
    }
}
