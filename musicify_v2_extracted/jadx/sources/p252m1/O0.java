package p252m1;

import F.I;
import F.J;
import F.T;
import java.util.Collection;
import java.util.Iterator;
import java.util.function.Predicate;
import kotlin.jvm.internal.C5262f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface O0 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Collection<Object>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final I<Object> f64862a;

        public a(int i10) {
            int i11 = T.f3539a;
            this.f64862a = new I<>(6);
        }

        @Override // java.util.Collection
        public final boolean add(Object obj) {
            return this.f64862a.b(obj);
        }

        @Override // java.util.Collection
        public final boolean addAll(Collection<? extends Object> collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Collection
        public final void clear() {
            this.f64862a.c();
        }

        @Override // java.util.Collection
        public final boolean contains(Object obj) {
            return this.f64862a.a(obj);
        }

        @Override // java.util.Collection
        public final boolean containsAll(Collection<?> collection) {
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                if (!this.f64862a.a(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Collection
        public final boolean isEmpty() {
            return this.f64862a.f3537g == 0;
        }

        @Override // java.util.Collection, java.lang.Iterable
        public final Iterator<Object> iterator() {
            I<Object> i10 = this.f64862a;
            i10.getClass();
            return new J.a(new J(i10));
        }

        @Override // java.util.Collection
        public final boolean remove(Object obj) {
            return this.f64862a.g(obj);
        }

        @Override // java.util.Collection
        public final boolean removeAll(Collection<?> collection) {
            return this.f64862a.g(collection);
        }

        @Override // java.util.Collection
        public final boolean removeIf(Predicate<? super Object> predicate) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Collection
        public final boolean retainAll(Collection<?> collection) {
            return this.f64862a.i(collection);
        }

        @Override // java.util.Collection
        public final int size() {
            return this.f64862a.f3537g;
        }

        @Override // java.util.Collection
        public final Object[] toArray() {
            return C5262f.a(this);
        }

        @Override // java.util.Collection
        public final <T> T[] toArray(T[] tArr) {
            return (T[]) C5262f.b(this, tArr);
        }
    }

    void a(a aVar);

    boolean b(Object obj, Object obj2);
}
