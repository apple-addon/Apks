package p108F;

import java.lang.reflect.Array;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: F.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C1199a<K, V> extends C1202b0<K, V> implements Map<K, V> {

    /* JADX INFO: renamed from: d */
    public C1199a<K, V>.a f3581d;

    /* JADX INFO: renamed from: e */
    public C1199a<K, V>.c f3582e;

    /* JADX INFO: renamed from: f */
    public C1199a<K, V>.e f3583f;

    /* JADX INFO: renamed from: F.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends AbstractSet<Map.Entry<K, V>> {
        public a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<K, V>> iterator() {
            return new d();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return C1199a.this.f3600c;
        }
    }

    /* JADX INFO: renamed from: F.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b extends AbstractC1207e<K> {
        public b() {
            super(C1199a.this.f3600c);
        }

        @Override // p108F.AbstractC1207e
        /* JADX INFO: renamed from: a */
        public final K mo2087a(int i10) {
            return C1199a.this.m2095h(i10);
        }

        @Override // p108F.AbstractC1207e
        /* JADX INFO: renamed from: b */
        public final void mo2088b(int i10) {
            C1199a.this.mo2097j(i10);
        }
    }

    /* JADX INFO: renamed from: F.a$d */
    /* JADX INFO: compiled from: MusicApp */
    public final class d implements Iterator<Map.Entry<K, V>>, Map.Entry<K, V> {

        /* JADX INFO: renamed from: a */
        public int f3587a;

        /* JADX INFO: renamed from: b */
        public int f3588b = -1;

        /* JADX INFO: renamed from: c */
        public boolean f3589c;

        public d() {
            this.f3587a = C1199a.this.f3600c - 1;
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (!this.f3589c) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            int i10 = this.f3588b;
            C1199a c1199a = C1199a.this;
            return C19981l.m26521c(key, c1199a.m2095h(i10)) && C19981l.m26521c(entry.getValue(), c1199a.m2099l(this.f3588b));
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            if (this.f3589c) {
                return C1199a.this.m2095h(this.f3588b);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            if (this.f3589c) {
                return C1199a.this.m2099l(this.f3588b);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f3588b < this.f3587a;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            if (!this.f3589c) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            int i10 = this.f3588b;
            C1199a c1199a = C1199a.this;
            K kM2095h = c1199a.m2095h(i10);
            V vM2099l = c1199a.m2099l(this.f3588b);
            return (kM2095h == null ? 0 : kM2095h.hashCode()) ^ (vM2099l != null ? vM2099l.hashCode() : 0);
        }

        @Override // java.util.Iterator
        public final Object next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.f3588b++;
            this.f3589c = true;
            return this;
        }

        @Override // java.util.Iterator
        public final void remove() {
            if (!this.f3589c) {
                throw new IllegalStateException();
            }
            C1199a.this.mo2097j(this.f3588b);
            this.f3588b--;
            this.f3587a--;
            this.f3589c = false;
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v9) {
            if (this.f3589c) {
                return C1199a.this.mo2098k(this.f3588b, v9);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        public final String toString() {
            return getKey() + "=" + getValue();
        }
    }

    /* JADX INFO: renamed from: F.a$f */
    /* JADX INFO: compiled from: MusicApp */
    public final class f extends AbstractC1207e<V> {
        public f() {
            super(C1199a.this.f3600c);
        }

        @Override // p108F.AbstractC1207e
        /* JADX INFO: renamed from: a */
        public final V mo2087a(int i10) {
            return C1199a.this.m2099l(i10);
        }

        @Override // p108F.AbstractC1207e
        /* JADX INFO: renamed from: b */
        public final void mo2088b(int i10) {
            C1199a.this.mo2097j(i10);
        }
    }

    public C1199a(C1199a c1199a) {
        super(0);
        if (c1199a != null) {
            mo2096i(c1199a);
        }
    }

    @Override // java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        C1199a<K, V>.a aVar = this.f3581d;
        if (aVar != null) {
            return aVar;
        }
        C1199a<K, V>.a aVar2 = new a();
        this.f3581d = aVar2;
        return aVar2;
    }

    @Override // java.util.Map
    public final Set<K> keySet() {
        C1199a<K, V>.c cVar = this.f3582e;
        if (cVar != null) {
            return cVar;
        }
        C1199a<K, V>.c cVar2 = new c();
        this.f3582e = cVar2;
        return cVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: m */
    public final boolean m2084m(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: o */
    public final boolean m2085o(Collection<?> collection) {
        int i10 = this.f3600c;
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        return i10 != this.f3600c;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m2086p(Collection<?> collection) {
        int i10 = this.f3600c;
        for (int i11 = i10 - 1; i11 >= 0; i11--) {
            if (!collection.contains(m2095h(i11))) {
                mo2097j(i11);
            }
        }
        return i10 != this.f3600c;
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends K, ? extends V> map) {
        m2091b(map.size() + this.f3600c);
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection<V> values() {
        C1199a<K, V>.e eVar = this.f3583f;
        if (eVar != null) {
            return eVar;
        }
        C1199a<K, V>.e eVar2 = new e();
        this.f3583f = eVar2;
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
            C1199a.this.clear();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean contains(Object obj) {
            return C1199a.this.containsKey(obj);
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean containsAll(Collection<?> collection) {
            return C1199a.this.m2084m(collection);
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
            C1199a c1199a = C1199a.this;
            try {
                return c1199a.f3600c == set.size() && c1199a.m2084m(set);
            } catch (ClassCastException | NullPointerException unused) {
                return false;
            }
        }

        @Override // java.util.Set, java.util.Collection
        public final int hashCode() {
            C1199a c1199a = C1199a.this;
            int iHashCode = 0;
            for (int i10 = c1199a.f3600c - 1; i10 >= 0; i10--) {
                K kM2095h = c1199a.m2095h(i10);
                iHashCode += kM2095h == null ? 0 : kM2095h.hashCode();
            }
            return iHashCode;
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean isEmpty() {
            return C1199a.this.isEmpty();
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public final Iterator<K> iterator() {
            return new b();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean remove(Object obj) {
            C1199a c1199a = C1199a.this;
            int iM2093d = c1199a.m2093d(obj);
            if (iM2093d < 0) {
                return false;
            }
            c1199a.mo2097j(iM2093d);
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean removeAll(Collection<?> collection) {
            return C1199a.this.m2085o(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean retainAll(Collection<?> collection) {
            return C1199a.this.m2086p(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public final int size() {
            return C1199a.this.f3600c;
        }

        @Override // java.util.Set, java.util.Collection
        public final Object[] toArray() {
            C1199a c1199a = C1199a.this;
            int i10 = c1199a.f3600c;
            Object[] objArr = new Object[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                objArr[i11] = c1199a.m2095h(i11);
            }
            return objArr;
        }

        @Override // java.util.Set, java.util.Collection
        public final <T> T[] toArray(T[] tArr) {
            C1199a c1199a = C1199a.this;
            int i10 = c1199a.f3600c;
            if (tArr.length < i10) {
                tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), i10));
            }
            for (int i11 = 0; i11 < i10; i11++) {
                tArr[i11] = c1199a.m2095h(i11);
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
            C1199a.this.clear();
        }

        @Override // java.util.Collection
        public final boolean contains(Object obj) {
            return C1199a.this.m2090a(obj) >= 0;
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
            return C1199a.this.isEmpty();
        }

        @Override // java.util.Collection, java.lang.Iterable
        public final Iterator<V> iterator() {
            return new f();
        }

        @Override // java.util.Collection
        public final boolean remove(Object obj) {
            C1199a c1199a = C1199a.this;
            int iM2090a = c1199a.m2090a(obj);
            if (iM2090a < 0) {
                return false;
            }
            c1199a.mo2097j(iM2090a);
            return true;
        }

        @Override // java.util.Collection
        public final boolean removeAll(Collection<?> collection) {
            C1199a c1199a = C1199a.this;
            int i10 = c1199a.f3600c;
            int i11 = 0;
            boolean z10 = false;
            while (i11 < i10) {
                if (collection.contains(c1199a.m2099l(i11))) {
                    c1199a.mo2097j(i11);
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
            C1199a c1199a = C1199a.this;
            int i10 = c1199a.f3600c;
            int i11 = 0;
            boolean z10 = false;
            while (i11 < i10) {
                if (!collection.contains(c1199a.m2099l(i11))) {
                    c1199a.mo2097j(i11);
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
            return C1199a.this.f3600c;
        }

        @Override // java.util.Collection
        public final Object[] toArray() {
            C1199a c1199a = C1199a.this;
            int i10 = c1199a.f3600c;
            Object[] objArr = new Object[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                objArr[i11] = c1199a.m2099l(i11);
            }
            return objArr;
        }

        @Override // java.util.Collection
        public final <T> T[] toArray(T[] tArr) {
            C1199a c1199a = C1199a.this;
            int i10 = c1199a.f3600c;
            if (tArr.length < i10) {
                tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), i10));
            }
            for (int i11 = 0; i11 < i10; i11++) {
                tArr[i11] = c1199a.m2099l(i11);
            }
            if (tArr.length > i10) {
                tArr[i10] = null;
            }
            return tArr;
        }
    }

    public C1199a() {
    }
}
