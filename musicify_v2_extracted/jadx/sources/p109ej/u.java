package p109ej;

import F9.k;
import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class u<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f57420f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f57421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List<u<K, V>.b> f57422b = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<K, V> f57423c = Collections.EMPTY_MAP;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f57424d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile u<K, V>.d f57425e;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0678a f57426a = new C0678a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f57427b = new b();

        /* JADX INFO: renamed from: ej.u$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C0678a implements Iterator<Object> {
            @Override // java.util.Iterator
            public final boolean hasNext() {
                return false;
            }

            @Override // java.util.Iterator
            public final Object next() {
                throw new NoSuchElementException();
            }

            @Override // java.util.Iterator
            public final void remove() {
                throw new UnsupportedOperationException();
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static class b implements Iterable<Object> {
            @Override // java.lang.Iterable
            public final Iterator<Object> iterator() {
                return a.f57426a;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements Comparable<u<K, V>.b>, Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f57428a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public V f57429b;

        public b() {
            throw null;
        }

        public b(K k10, V v9) {
            this.f57428a = k10;
            this.f57429b = v9;
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            return this.f57428a.compareTo(((b) obj).f57428a);
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            boolean zEquals;
            boolean zEquals2;
            if (obj != this) {
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    Object key = entry.getKey();
                    K k10 = this.f57428a;
                    if (k10 == null) {
                        zEquals = key == null;
                    } else {
                        zEquals = k10.equals(key);
                    }
                    if (zEquals) {
                        V v9 = this.f57429b;
                        Object value = entry.getValue();
                        if (v9 == null) {
                            zEquals2 = value == null;
                        } else {
                            zEquals2 = v9.equals(value);
                        }
                        if (zEquals2) {
                        }
                    }
                }
                return false;
            }
            return true;
        }

        @Override // java.util.Map.Entry
        public final Object getKey() {
            return this.f57428a;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            return this.f57429b;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            K k10 = this.f57428a;
            int iHashCode = k10 == null ? 0 : k10.hashCode();
            V v9 = this.f57429b;
            return iHashCode ^ (v9 != null ? v9.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v9) {
            int i10 = u.f57420f;
            u.this.b();
            V v10 = this.f57429b;
            this.f57429b = v9;
            return v10;
        }

        public final String toString() {
            String strValueOf = String.valueOf(this.f57428a);
            String strValueOf2 = String.valueOf(this.f57429b);
            return k.c(new StringBuilder(strValueOf2.length() + strValueOf.length() + 1), strValueOf, "=", strValueOf2);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f57431a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f57432b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Iterator<Map.Entry<K, V>> f57433c;

        public c() {
        }

        public final Iterator<Map.Entry<K, V>> a() {
            if (this.f57433c == null) {
                this.f57433c = u.this.f57423c.entrySet().iterator();
            }
            return this.f57433c;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f57431a + 1 < u.this.f57422b.size() || a().hasNext();
        }

        @Override // java.util.Iterator
        public final Object next() {
            this.f57432b = true;
            int i10 = this.f57431a + 1;
            this.f57431a = i10;
            u uVar = u.this;
            return i10 < uVar.f57422b.size() ? uVar.f57422b.get(this.f57431a) : a().next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            if (!this.f57432b) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f57432b = false;
            int i10 = u.f57420f;
            u uVar = u.this;
            uVar.b();
            if (this.f57431a >= uVar.f57422b.size()) {
                a().remove();
                return;
            }
            int i11 = this.f57431a;
            this.f57431a = i11 - 1;
            uVar.h(i11);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d extends AbstractSet<Map.Entry<K, V>> {
        public d() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean add(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (contains(entry)) {
                return false;
            }
            u.this.f((Comparable) entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            u.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = u.this.get(entry.getKey());
            Object value = entry.getValue();
            if (obj2 != value) {
                return obj2 != null && obj2.equals(value);
            }
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<K, V>> iterator() {
            return new c();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            u.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return u.this.size();
        }
    }

    public u(int i10) {
        this.f57421a = i10;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    /* JADX WARN: Code duplicated, block: B:17:0x003e  */
    /* JADX WARN: Code duplicated, block: B:21:0x003c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0038 A[SYNTHETIC] */
    public final int a(K k10) {
        int i10;
        int i11;
        int i12;
        int iCompareTo;
        int size = this.f57422b.size();
        int i13 = size - 1;
        if (i13 < 0) {
            i10 = 0;
            while (i10 <= i13) {
                i12 = (i10 + i13) / 2;
                iCompareTo = k10.compareTo(this.f57422b.get(i12).f57428a);
                if (iCompareTo < 0) {
                    i13 = i12 - 1;
                } else {
                    if (iCompareTo > 0) {
                        return i12;
                    }
                    i10 = i12 + 1;
                }
            }
            i11 = i10 + 1;
        } else {
            int iCompareTo2 = k10.compareTo(this.f57422b.get(i13).f57428a);
            if (iCompareTo2 > 0) {
                i11 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i13;
                }
                i10 = 0;
                while (i10 <= i13) {
                    i12 = (i10 + i13) / 2;
                    iCompareTo = k10.compareTo(this.f57422b.get(i12).f57428a);
                    if (iCompareTo < 0) {
                        i13 = i12 - 1;
                    } else {
                        if (iCompareTo > 0) {
                            return i12;
                        }
                        i10 = i12 + 1;
                    }
                }
                i11 = i10 + 1;
            }
        }
        return -i11;
    }

    public final void b() {
        if (this.f57424d) {
            throw new UnsupportedOperationException();
        }
    }

    public final Iterable<Map.Entry<K, V>> c() {
        return this.f57423c.isEmpty() ? a.f57427b : this.f57423c.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        b();
        if (!this.f57422b.isEmpty()) {
            this.f57422b.clear();
        }
        if (this.f57423c.isEmpty()) {
            return;
        }
        this.f57423c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return a(comparable) >= 0 || this.f57423c.containsKey(comparable);
    }

    public final SortedMap<K, V> d() {
        b();
        if (this.f57423c.isEmpty() && !(this.f57423c instanceof TreeMap)) {
            this.f57423c = new TreeMap();
        }
        return (SortedMap) this.f57423c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        if (this.f57425e == null) {
            this.f57425e = new d();
        }
        return this.f57425e;
    }

    public final V f(K k10, V v9) {
        b();
        int iA = a(k10);
        if (iA >= 0) {
            return this.f57422b.get(iA).setValue(v9);
        }
        b();
        boolean zIsEmpty = this.f57422b.isEmpty();
        int i10 = this.f57421a;
        if (zIsEmpty && !(this.f57422b instanceof ArrayList)) {
            this.f57422b = new ArrayList(i10);
        }
        int i11 = -(iA + 1);
        if (i11 >= i10) {
            return d().put(k10, v9);
        }
        if (this.f57422b.size() == i10) {
            u<K, V>.b bVarRemove = this.f57422b.remove(i10 - 1);
            d().put(bVarRemove.f57428a, bVarRemove.f57429b);
        }
        this.f57422b.add(i11, new b(k10, v9));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        return iA >= 0 ? this.f57422b.get(iA).f57429b : this.f57423c.get(comparable);
    }

    public final V h(int i10) {
        b();
        V v9 = this.f57422b.remove(i10).f57429b;
        if (!this.f57423c.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = d().entrySet().iterator();
            List<u<K, V>.b> list = this.f57422b;
            Map.Entry<K, V> next = it.next();
            list.add(new b(next.getKey(), next.getValue()));
            it.remove();
        }
        return v9;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        b();
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        if (iA >= 0) {
            return h(iA);
        }
        if (this.f57423c.isEmpty()) {
            return null;
        }
        return this.f57423c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f57423c.size() + this.f57422b.size();
    }
}
