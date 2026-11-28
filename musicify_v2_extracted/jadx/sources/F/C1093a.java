package F;

import java.lang.reflect.Array;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: renamed from: F.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C1093a<K, V> extends b0<K, V> implements Map<K, V> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C1093a<K, V>.C0045a f3571d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C1093a<K, V>.c f3572e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C1093a<K, V>.e f3573f;

    /* JADX INFO: renamed from: F.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public final class C0045a extends AbstractSet<Map.Entry<K, V>> {
        public C0045a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<K, V>> iterator() {
            return new d();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return C1093a.this.f3590c;
        }
    }

    /* JADX INFO: renamed from: F.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b extends AbstractC1097e<K> {
        public b() {
            super(C1093a.this.f3590c);
        }

        @Override // F.AbstractC1097e
        public final K a(int i10) {
            return C1093a.this.h(i10);
        }

        @Override // F.AbstractC1097e
        public final void b(int i10) {
            C1093a.this.j(i10);
        }
    }

    /* JADX INFO: renamed from: F.a$d */
    /* JADX INFO: compiled from: MusicApp */
    public final class d implements Iterator<Map.Entry<K, V>>, Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3577a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3578b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f3579c;

        public d() {
            this.f3577a = C1093a.this.f3590c - 1;
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (!this.f3579c) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            int i10 = this.f3578b;
            C1093a c1093a = C1093a.this;
            return kotlin.jvm.internal.l.c(key, c1093a.h(i10)) && kotlin.jvm.internal.l.c(entry.getValue(), c1093a.l(this.f3578b));
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            if (this.f3579c) {
                return C1093a.this.h(this.f3578b);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            if (this.f3579c) {
                return C1093a.this.l(this.f3578b);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f3578b < this.f3577a;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            if (!this.f3579c) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            int i10 = this.f3578b;
            C1093a c1093a = C1093a.this;
            K kH = c1093a.h(i10);
            V vL = c1093a.l(this.f3578b);
            return (kH == null ? 0 : kH.hashCode()) ^ (vL != null ? vL.hashCode() : 0);
        }

        @Override // java.util.Iterator
        public final Object next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.f3578b++;
            this.f3579c = true;
            return this;
        }

        @Override // java.util.Iterator
        public final void remove() {
            if (!this.f3579c) {
                throw new IllegalStateException();
            }
            C1093a.this.j(this.f3578b);
            this.f3578b--;
            this.f3577a--;
            this.f3579c = false;
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v9) {
            if (this.f3579c) {
                return C1093a.this.k(this.f3578b, v9);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        public final String toString() {
            return getKey() + "=" + getValue();
        }
    }

    /* JADX INFO: renamed from: F.a$f */
    /* JADX INFO: compiled from: MusicApp */
    public final class f extends AbstractC1097e<V> {
        public f() {
            super(C1093a.this.f3590c);
        }

        @Override // F.AbstractC1097e
        public final V a(int i10) {
            return C1093a.this.l(i10);
        }

        @Override // F.AbstractC1097e
        public final void b(int i10) {
            C1093a.this.j(i10);
        }
    }

    public C1093a(C1093a c1093a) {
        super(0);
        if (c1093a != null) {
            i(c1093a);
        }
    }

    @Override // java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        C1093a<K, V>.C0045a c0045a = this.f3571d;
        if (c0045a != null) {
            return c0045a;
        }
        C1093a<K, V>.C0045a c0045a2 = new C0045a();
        this.f3571d = c0045a2;
        return c0045a2;
    }

    @Override // java.util.Map
    public final Set<K> keySet() {
        C1093a<K, V>.c cVar = this.f3572e;
        if (cVar != null) {
            return cVar;
        }
        C1093a<K, V>.c cVar2 = new c();
        this.f3572e = cVar2;
        return cVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean m(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean o(Collection<?> collection) {
        int i10 = this.f3590c;
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        return i10 != this.f3590c;
    }

    public final boolean p(Collection<?> collection) {
        int i10 = this.f3590c;
        for (int i11 = i10 - 1; i11 >= 0; i11--) {
            if (!collection.contains(h(i11))) {
                j(i11);
            }
        }
        return i10 != this.f3590c;
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends K, ? extends V> map) {
        b(map.size() + this.f3590c);
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection<V> values() {
        C1093a<K, V>.e eVar = this.f3573f;
        if (eVar != null) {
            return eVar;
        }
        C1093a<K, V>.e eVar2 = new e();
        this.f3573f = eVar2;
        return eVar2;
    }

    /* JADX INFO: renamed from: F.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public final class c implements Set<K> {
        public c() {
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean add(K k10) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean addAll(Collection<? extends K> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public final void clear() {
            C1093a.this.clear();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean contains(Object obj) {
            return C1093a.this.containsKey(obj);
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean containsAll(Collection<?> collection) {
            return C1093a.this.m(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Set)) {
                return false;
            }
            Set set = (Set) obj;
            C1093a c1093a = C1093a.this;
            try {
                return c1093a.f3590c == set.size() && c1093a.m(set);
            } catch (ClassCastException | NullPointerException unused) {
                return false;
            }
        }

        @Override // java.util.Set, java.util.Collection
        public final int hashCode() {
            C1093a c1093a = C1093a.this;
            int iHashCode = 0;
            for (int i10 = c1093a.f3590c - 1; i10 >= 0; i10--) {
                K kH = c1093a.h(i10);
                iHashCode += kH == null ? 0 : kH.hashCode();
            }
            return iHashCode;
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean isEmpty() {
            return C1093a.this.isEmpty();
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public final Iterator<K> iterator() {
            return new b();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean remove(Object obj) {
            C1093a c1093a = C1093a.this;
            int iD = c1093a.d(obj);
            if (iD < 0) {
                return false;
            }
            c1093a.j(iD);
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean removeAll(Collection<?> collection) {
            return C1093a.this.o(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean retainAll(Collection<?> collection) {
            return C1093a.this.p(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public final int size() {
            return C1093a.this.f3590c;
        }

        @Override // java.util.Set, java.util.Collection
        public final Object[] toArray() {
            C1093a c1093a = C1093a.this;
            int i10 = c1093a.f3590c;
            Object[] objArr = new Object[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                objArr[i11] = c1093a.h(i11);
            }
            return objArr;
        }

        @Override // java.util.Set, java.util.Collection
        public final <T> T[] toArray(T[] tArr) {
            C1093a c1093a = C1093a.this;
            int i10 = c1093a.f3590c;
            if (tArr.length < i10) {
                tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), i10));
            }
            for (int i11 = 0; i11 < i10; i11++) {
                tArr[i11] = c1093a.h(i11);
            }
            if (tArr.length > i10) {
                tArr[i10] = null;
            }
            return tArr;
        }
    }

    /* JADX INFO: renamed from: F.a$e */
    /* JADX INFO: compiled from: MusicApp */
    public final class e implements Collection<V> {
        public e() {
        }

        @Override // java.util.Collection
        public final boolean add(V v9) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public final boolean addAll(Collection<? extends V> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public final void clear() {
            C1093a.this.clear();
        }

        @Override // java.util.Collection
        public final boolean contains(Object obj) {
            return C1093a.this.a(obj) >= 0;
        }

        @Override // java.util.Collection
        public final boolean containsAll(Collection<?> collection) {
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Collection
        public final boolean isEmpty() {
            return C1093a.this.isEmpty();
        }

        @Override // java.util.Collection, java.lang.Iterable
        public final Iterator<V> iterator() {
            return new f();
        }

        @Override // java.util.Collection
        public final boolean remove(Object obj) {
            C1093a c1093a = C1093a.this;
            int iA = c1093a.a(obj);
            if (iA < 0) {
                return false;
            }
            c1093a.j(iA);
            return true;
        }

        @Override // java.util.Collection
        public final boolean removeAll(Collection<?> collection) {
            C1093a c1093a = C1093a.this;
            int i10 = c1093a.f3590c;
            int i11 = 0;
            boolean z10 = false;
            while (i11 < i10) {
                if (collection.contains(c1093a.l(i11))) {
                    c1093a.j(i11);
                    i11--;
                    i10--;
                    z10 = true;
                }
                i11++;
            }
            return z10;
        }

        @Override // java.util.Collection
        public final boolean retainAll(Collection<?> collection) {
            C1093a c1093a = C1093a.this;
            int i10 = c1093a.f3590c;
            int i11 = 0;
            boolean z10 = false;
            while (i11 < i10) {
                if (!collection.contains(c1093a.l(i11))) {
                    c1093a.j(i11);
                    i11--;
                    i10--;
                    z10 = true;
                }
                i11++;
            }
            return z10;
        }

        @Override // java.util.Collection
        public final int size() {
            return C1093a.this.f3590c;
        }

        @Override // java.util.Collection
        public final Object[] toArray() {
            C1093a c1093a = C1093a.this;
            int i10 = c1093a.f3590c;
            Object[] objArr = new Object[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                objArr[i11] = c1093a.l(i11);
            }
            return objArr;
        }

        @Override // java.util.Collection
        public final <T> T[] toArray(T[] tArr) {
            C1093a c1093a = C1093a.this;
            int i10 = c1093a.f3590c;
            if (tArr.length < i10) {
                tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), i10));
            }
            for (int i11 = 0; i11 < i10; i11++) {
                tArr[i11] = c1093a.l(i11);
            }
            if (tArr.length > i10) {
                tArr[i10] = null;
            }
            return tArr;
        }
    }

    public C1093a() {
    }
}
