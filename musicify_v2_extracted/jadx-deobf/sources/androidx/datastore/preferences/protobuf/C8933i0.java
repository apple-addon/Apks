package androidx.datastore.preferences.protobuf;

import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C8933i0<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ int f31147g = 0;

    /* JADX INFO: renamed from: a */
    public List<C8933i0<K, V>.c> f31148a = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: b */
    public Map<K, V> f31149b;

    /* JADX INFO: renamed from: c */
    public boolean f31150c;

    /* JADX INFO: renamed from: d */
    public volatile C8933i0<K, V>.e f31151d;

    /* JADX INFO: renamed from: e */
    public Map<K, V> f31152e;

    /* JADX INFO: renamed from: f */
    public volatile C8933i0<K, V>.b f31153f;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i0$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a */
        public int f31154a;

        /* JADX INFO: renamed from: b */
        public Iterator<Map.Entry<K, V>> f31155b;

        public a() {
            this.f31154a = C8933i0.this.f31148a.size();
        }

        /* JADX INFO: renamed from: a */
        public final Iterator<Map.Entry<K, V>> m11907a() {
            if (this.f31155b == null) {
                this.f31155b = C8933i0.this.f31152e.entrySet().iterator();
            }
            return this.f31155b;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            int i10 = this.f31154a;
            return (i10 > 0 && i10 <= C8933i0.this.f31148a.size()) || m11907a().hasNext();
        }

        @Override // java.util.Iterator
        public final Object next() {
            if (m11907a().hasNext()) {
                return m11907a().next();
            }
            List<C8933i0<K, V>.c> list = C8933i0.this.f31148a;
            int i10 = this.f31154a - 1;
            this.f31154a = i10;
            return list.get(i10);
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i0$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b extends C8933i0<K, V>.e {
        public b() {
            super();
        }

        @Override // androidx.datastore.preferences.protobuf.C8933i0.e, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<K, V>> iterator() {
            return new a();
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i0$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c implements Map.Entry<K, V>, Comparable<C8933i0<K, V>.c> {

        /* JADX INFO: renamed from: a */
        public final K f31158a;

        /* JADX INFO: renamed from: b */
        public V f31159b;

        public c() {
            throw null;
        }

        public c(K k10, V v9) {
            this.f31158a = k10;
            this.f31159b = v9;
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            return this.f31158a.compareTo(((c) obj).f31158a);
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            boolean zEquals;
            boolean zEquals2;
            if (obj != this) {
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    Object key = entry.getKey();
                    K k10 = this.f31158a;
                    if (k10 == null) {
                        zEquals = key == null;
                    } else {
                        zEquals = k10.equals(key);
                    }
                    if (zEquals) {
                        V v9 = this.f31159b;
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
            return this.f31158a;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            return this.f31159b;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            K k10 = this.f31158a;
            int iHashCode = k10 == null ? 0 : k10.hashCode();
            V v9 = this.f31159b;
            return iHashCode ^ (v9 != null ? v9.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v9) {
            int i10 = C8933i0.f31147g;
            C8933i0.this.m11901b();
            V v10 = this.f31159b;
            this.f31159b = v9;
            return v10;
        }

        public final String toString() {
            return this.f31158a + "=" + this.f31159b;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i0$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a */
        public int f31161a = -1;

        /* JADX INFO: renamed from: b */
        public boolean f31162b;

        /* JADX INFO: renamed from: c */
        public Iterator<Map.Entry<K, V>> f31163c;

        public d() {
        }

        /* JADX INFO: renamed from: a */
        public final Iterator<Map.Entry<K, V>> m11908a() {
            if (this.f31163c == null) {
                this.f31163c = C8933i0.this.f31149b.entrySet().iterator();
            }
            return this.f31163c;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            int i10 = this.f31161a + 1;
            C8933i0 c8933i0 = C8933i0.this;
            return i10 < c8933i0.f31148a.size() || (!c8933i0.f31149b.isEmpty() && m11908a().hasNext());
        }

        @Override // java.util.Iterator
        public final Object next() {
            this.f31162b = true;
            int i10 = this.f31161a + 1;
            this.f31161a = i10;
            C8933i0 c8933i0 = C8933i0.this;
            return i10 < c8933i0.f31148a.size() ? c8933i0.f31148a.get(this.f31161a) : m11908a().next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            if (!this.f31162b) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f31162b = false;
            int i10 = C8933i0.f31147g;
            C8933i0 c8933i0 = C8933i0.this;
            c8933i0.m11901b();
            if (this.f31161a >= c8933i0.f31148a.size()) {
                m11908a().remove();
                return;
            }
            int i11 = this.f31161a;
            this.f31161a = i11 - 1;
            c8933i0.m11906j(i11);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i0$e */
    /* JADX INFO: compiled from: MusicApp */
    public class e extends AbstractSet<Map.Entry<K, V>> {
        public e() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean add(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (contains(entry)) {
                return false;
            }
            C8933i0.this.put((Comparable) entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            C8933i0.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = C8933i0.this.get(entry.getKey());
            Object value = entry.getValue();
            if (obj2 != value) {
                return obj2 != null && obj2.equals(value);
            }
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new d();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            C8933i0.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return C8933i0.this.size();
        }
    }

    public C8933i0() {
        Map<K, V> map = Collections.EMPTY_MAP;
        this.f31149b = map;
        this.f31152e = map;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    /* JADX WARN: Code duplicated, block: B:17:0x003e  */
    /* JADX WARN: Code duplicated, block: B:21:0x003c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0038 A[SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public final int m11900a(K k10) {
        int i10;
        int i11;
        int i12;
        int iCompareTo;
        int size = this.f31148a.size();
        int i13 = size - 1;
        if (i13 < 0) {
            i10 = 0;
            while (i10 <= i13) {
                i12 = (i10 + i13) / 2;
                iCompareTo = k10.compareTo(this.f31148a.get(i12).f31158a);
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
            int iCompareTo2 = k10.compareTo(this.f31148a.get(i13).f31158a);
            if (iCompareTo2 > 0) {
                i11 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i13;
                }
                i10 = 0;
                while (i10 <= i13) {
                    i12 = (i10 + i13) / 2;
                    iCompareTo = k10.compareTo(this.f31148a.get(i12).f31158a);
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

    /* JADX INFO: renamed from: b */
    public final void m11901b() {
        if (this.f31150c) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: c */
    public final Map.Entry<K, V> m11902c(int i10) {
        return this.f31148a.get(i10);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        m11901b();
        if (!this.f31148a.isEmpty()) {
            this.f31148a.clear();
        }
        if (this.f31149b.isEmpty()) {
            return;
        }
        this.f31149b.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m11900a(comparable) >= 0 || this.f31149b.containsKey(comparable);
    }

    /* JADX INFO: renamed from: d */
    public final Set m11903d() {
        return this.f31149b.isEmpty() ? Collections.EMPTY_SET : this.f31149b.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        if (this.f31151d == null) {
            this.f31151d = new e();
        }
        return this.f31151d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8933i0)) {
            return super.equals(obj);
        }
        C8933i0 c8933i0 = (C8933i0) obj;
        int size = size();
        if (size == c8933i0.size()) {
            int size2 = this.f31148a.size();
            if (size2 != c8933i0.f31148a.size()) {
                return ((AbstractSet) entrySet()).equals(c8933i0.entrySet());
            }
            for (int i10 = 0; i10 < size2; i10++) {
                if (m11902c(i10).equals(c8933i0.m11902c(i10))) {
                }
            }
            if (size2 != size) {
                return this.f31149b.equals(c8933i0.f31149b);
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final SortedMap<K, V> m11904f() {
        m11901b();
        if (this.f31149b.isEmpty() && !(this.f31149b instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f31149b = treeMap;
            this.f31152e = treeMap.descendingMap();
        }
        return (SortedMap) this.f31149b;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iM11900a = m11900a(comparable);
        return iM11900a >= 0 ? this.f31148a.get(iM11900a).f31159b : this.f31149b.get(comparable);
    }

    /* JADX INFO: renamed from: h */
    public void mo11855h() {
        if (this.f31150c) {
            return;
        }
        this.f31149b = this.f31149b.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f31149b);
        this.f31152e = this.f31152e.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f31152e);
        this.f31150c = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int size = this.f31148a.size();
        int iHashCode = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iHashCode += this.f31148a.get(i10).hashCode();
        }
        return this.f31149b.size() > 0 ? this.f31149b.hashCode() + iHashCode : iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final V put(K k10, V v9) {
        m11901b();
        int iM11900a = m11900a(k10);
        if (iM11900a >= 0) {
            return this.f31148a.get(iM11900a).setValue(v9);
        }
        m11901b();
        if (this.f31148a.isEmpty() && !(this.f31148a instanceof ArrayList)) {
            this.f31148a = new ArrayList(16);
        }
        int i10 = -(iM11900a + 1);
        if (i10 >= 16) {
            return m11904f().put(k10, v9);
        }
        if (this.f31148a.size() == 16) {
            C8933i0<K, V>.c cVarRemove = this.f31148a.remove(15);
            m11904f().put(cVarRemove.f31158a, cVarRemove.f31159b);
        }
        this.f31148a.add(i10, new c(k10, v9));
        return null;
    }

    /* JADX INFO: renamed from: j */
    public final V m11906j(int i10) {
        m11901b();
        V v9 = this.f31148a.remove(i10).f31159b;
        if (!this.f31149b.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = m11904f().entrySet().iterator();
            List<C8933i0<K, V>.c> list = this.f31148a;
            Map.Entry<K, V> next = it.next();
            list.add(new c(next.getKey(), next.getValue()));
            it.remove();
        }
        return v9;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        m11901b();
        Comparable comparable = (Comparable) obj;
        int iM11900a = m11900a(comparable);
        if (iM11900a >= 0) {
            return m11906j(iM11900a);
        }
        if (this.f31149b.isEmpty()) {
            return null;
        }
        return this.f31149b.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f31149b.size() + this.f31148a.size();
    }
}
