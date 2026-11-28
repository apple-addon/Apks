package p757m1;

import java.util.Collection;
import java.util.Iterator;
import java.util.function.Predicate;
import kotlin.jvm.internal.C19975f;
import p108F.C1182I;
import p108F.C1183J;
import p108F.C1192T;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: m1.O0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC20487O0 {

    /* JADX INFO: renamed from: m1.O0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Collection<Object>, InterfaceC21665a {

        /* JADX INFO: renamed from: a */
        public final C1182I<Object> f66512a;

        public a(int i10) {
            int i11 = C1192T.f3549a;
            this.f66512a = new C1182I<>(6);
        }

        @Override // java.util.Collection
        public final boolean add(Object obj) {
            return this.f66512a.m2032b(obj);
        }

        @Override // java.util.Collection
        public final boolean addAll(Collection<? extends Object> collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Collection
        public final void clear() {
            this.f66512a.m2033c();
        }

        @Override // java.util.Collection
        public final boolean contains(Object obj) {
            return this.f66512a.m2068a(obj);
        }

        @Override // java.util.Collection
        public final boolean containsAll(Collection<?> collection) {
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                if (!this.f66512a.m2068a(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Collection
        public final boolean isEmpty() {
            return this.f66512a.f3547g == 0;
        }

        @Override // java.util.Collection, java.lang.Iterable
        public final Iterator<Object> iterator() {
            C1182I<Object> c1182i = this.f66512a;
            c1182i.getClass();
            return new C1183J.a(new C1183J(c1182i));
        }

        @Override // java.util.Collection
        public final boolean remove(Object obj) {
            return this.f66512a.m2037g(obj);
        }

        @Override // java.util.Collection
        public final boolean removeAll(Collection<?> collection) {
            return this.f66512a.m2037g(collection);
        }

        @Override // java.util.Collection
        public final boolean removeIf(Predicate<? super Object> predicate) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Collection
        public final boolean retainAll(Collection<?> collection) {
            return this.f66512a.m2039i(collection);
        }

        @Override // java.util.Collection
        public final int size() {
            return this.f66512a.f3547g;
        }

        @Override // java.util.Collection
        public final Object[] toArray() {
            return C19975f.m26517a(this);
        }

        @Override // java.util.Collection
        public final <T> T[] toArray(T[] tArr) {
            return (T[]) C19975f.m26518b(this, tArr);
        }
    }

    /* JADX INFO: renamed from: a */
    void mo9766a(a aVar);

    /* JADX INFO: renamed from: b */
    boolean mo9767b(Object obj, Object obj2);
}
