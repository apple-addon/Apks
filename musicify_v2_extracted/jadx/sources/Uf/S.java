package Uf;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.AbstractSequentialList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class S {

    /* JADX INFO: compiled from: MusicApp */
    public static class a<F, T> extends AbstractList<T> implements RandomAccess, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<F> f22716a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Tf.e<? super F, ? extends T> f22717b;

        /* JADX INFO: renamed from: Uf.S$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0236a extends y0<F, T> {
            public C0236a(ListIterator listIterator) {
                super(listIterator);
            }

            @Override // Uf.x0
            public final T a(F f10) {
                return a.this.f22717b.apply(f10);
            }
        }

        public a(Tf.e eVar, List list) {
            list.getClass();
            this.f22716a = list;
            this.f22717b = eVar;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final void clear() {
            this.f22716a.clear();
        }

        @Override // java.util.AbstractList, java.util.List
        public final T get(int i10) {
            return this.f22717b.apply(this.f22716a.get(i10));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean isEmpty() {
            return this.f22716a.isEmpty();
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public final Iterator<T> iterator() {
            return listIterator();
        }

        @Override // java.util.AbstractList, java.util.List
        public final ListIterator<T> listIterator(int i10) {
            return new C0236a(this.f22716a.listIterator(i10));
        }

        @Override // java.util.AbstractList, java.util.List
        public final T remove(int i10) {
            return this.f22717b.apply(this.f22716a.remove(i10));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
            return this.f22716a.size();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b<F, T> extends AbstractSequentialList<T> implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<F> f22719a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Tf.e<? super F, ? extends T> f22720b;

        /* JADX INFO: compiled from: MusicApp */
        public class a extends y0<F, T> {
            public a(ListIterator listIterator) {
                super(listIterator);
            }

            @Override // Uf.x0
            public final T a(F f10) {
                return b.this.f22720b.apply(f10);
            }
        }

        public b(Tf.e eVar, List list) {
            list.getClass();
            this.f22719a = list;
            this.f22720b = eVar;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final void clear() {
            this.f22719a.clear();
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public final ListIterator<T> listIterator(int i10) {
            return new a(this.f22719a.listIterator(i10));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
            return this.f22719a.size();
        }
    }

    public static AbstractList a(Tf.e eVar, List list) {
        return list instanceof RandomAccess ? new a(eVar, list) : new b(eVar, list);
    }
}
