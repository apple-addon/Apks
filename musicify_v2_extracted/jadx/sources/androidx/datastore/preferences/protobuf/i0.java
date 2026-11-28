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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class i0<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f30691g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List<i0<K, V>.c> f30692a = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map<K, V> f30693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f30694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile i0<K, V>.e f30695d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<K, V> f30696e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile i0<K, V>.b f30697f;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f30698a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Iterator<Map.Entry<K, V>> f30699b;

        public a() {
            this.f30698a = i0.this.f30692a.size();
        }

        public final Iterator<Map.Entry<K, V>> a() {
            if (this.f30699b == null) {
                this.f30699b = i0.this.f30696e.entrySet().iterator();
            }
            return this.f30699b;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            int i10 = this.f30698a;
            return (i10 > 0 && i10 <= i0.this.f30692a.size()) || a().hasNext();
        }

        @Override // java.util.Iterator
        public final Object next() {
            if (a().hasNext()) {
                return a().next();
            }
            List<i0<K, V>.c> list = i0.this.f30692a;
            int i10 = this.f30698a - 1;
            this.f30698a = i10;
            return list.get(i10);
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends i0<K, V>.e {
        public b() {
            super();
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<K, V>> iterator() {
            return new a();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements Map.Entry<K, V>, Comparable<i0<K, V>.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f30702a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public V f30703b;

        public c() {
            throw null;
        }

        public c(K k10, V v9) {
            this.f30702a = k10;
            this.f30703b = v9;
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            return this.f30702a.compareTo(((c) obj).f30702a);
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            boolean zEquals;
            boolean zEquals2;
            if (obj != this) {
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    Object key = entry.getKey();
                    K k10 = this.f30702a;
                    if (k10 == null) {
                        zEquals = key == null;
                    } else {
                        zEquals = k10.equals(key);
                    }
                    if (zEquals) {
                        V v9 = this.f30703b;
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
            return this.f30702a;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            return this.f30703b;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            K k10 = this.f30702a;
            int iHashCode = k10 == null ? 0 : k10.hashCode();
            V v9 = this.f30703b;
            return iHashCode ^ (v9 != null ? v9.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v9) {
            int i10 = i0.f30691g;
            i0.this.b();
            V v10 = this.f30703b;
            this.f30703b = v9;
            return v10;
        }

        public final String toString() {
            return this.f30702a + "=" + this.f30703b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f30705a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f30706b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Iterator<Map.Entry<K, V>> f30707c;

        public d() {
        }

        public final Iterator<Map.Entry<K, V>> a() {
            if (this.f30707c == null) {
                this.f30707c = i0.this.f30693b.entrySet().iterator();
            }
            return this.f30707c;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            int i10 = this.f30705a + 1;
            i0 i0Var = i0.this;
            return i10 < i0Var.f30692a.size() || (!i0Var.f30693b.isEmpty() && a().hasNext());
        }

        @Override // java.util.Iterator
        public final Object next() {
            this.f30706b = true;
            int i10 = this.f30705a + 1;
            this.f30705a = i10;
            i0 i0Var = i0.this;
            return i10 < i0Var.f30692a.size() ? i0Var.f30692a.get(this.f30705a) : a().next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            if (!this.f30706b) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f30706b = false;
            int i10 = i0.f30691g;
            i0 i0Var = i0.this;
            i0Var.b();
            if (this.f30705a >= i0Var.f30692a.size()) {
                a().remove();
                return;
            }
            int i11 = this.f30705a;
            this.f30705a = i11 - 1;
            i0Var.j(i11);
        }
    }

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
            i0.this.put((Comparable) entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            i0.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = i0.this.get(entry.getKey());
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
            i0.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return i0.this.size();
        }
    }

    public i0() {
        Map<K, V> map = Collections.EMPTY_MAP;
        this.f30693b = map;
        this.f30696e = map;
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
        int size = this.f30692a.size();
        int i13 = size - 1;
        if (i13 < 0) {
            i10 = 0;
            while (i10 <= i13) {
                i12 = (i10 + i13) / 2;
                iCompareTo = k10.compareTo(this.f30692a.get(i12).f30702a);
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
            int iCompareTo2 = k10.compareTo(this.f30692a.get(i13).f30702a);
            if (iCompareTo2 > 0) {
                i11 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i13;
                }
                i10 = 0;
                while (i10 <= i13) {
                    i12 = (i10 + i13) / 2;
                    iCompareTo = k10.compareTo(this.f30692a.get(i12).f30702a);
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
        if (this.f30694c) {
            throw new UnsupportedOperationException();
        }
    }

    public final Map.Entry<K, V> c(int i10) {
        return this.f30692a.get(i10);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        b();
        if (!this.f30692a.isEmpty()) {
            this.f30692a.clear();
        }
        if (this.f30693b.isEmpty()) {
            return;
        }
        this.f30693b.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return a(comparable) >= 0 || this.f30693b.containsKey(comparable);
    }

    public final Set d() {
        return this.f30693b.isEmpty() ? Collections.EMPTY_SET : this.f30693b.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        if (this.f30695d == null) {
            this.f30695d = new e();
        }
        return this.f30695d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return super.equals(obj);
        }
        i0 i0Var = (i0) obj;
        int size = size();
        if (size == i0Var.size()) {
            int size2 = this.f30692a.size();
            if (size2 != i0Var.f30692a.size()) {
                return ((AbstractSet) entrySet()).equals(i0Var.entrySet());
            }
            for (int i10 = 0; i10 < size2; i10++) {
                if (c(i10).equals(i0Var.c(i10))) {
                }
            }
            if (size2 != size) {
                return this.f30693b.equals(i0Var.f30693b);
            }
            return true;
        }
        return false;
    }

    public final SortedMap<K, V> f() {
        b();
        if (this.f30693b.isEmpty() && !(this.f30693b instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f30693b = treeMap;
            this.f30696e = treeMap.descendingMap();
        }
        return (SortedMap) this.f30693b;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        return iA >= 0 ? this.f30692a.get(iA).f30703b : this.f30693b.get(comparable);
    }

    public void h() {
        if (this.f30694c) {
            return;
        }
        this.f30693b = this.f30693b.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f30693b);
        this.f30696e = this.f30696e.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f30696e);
        this.f30694c = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int size = this.f30692a.size();
        int iHashCode = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iHashCode += this.f30692a.get(i10).hashCode();
        }
        return this.f30693b.size() > 0 ? this.f30693b.hashCode() + iHashCode : iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final V put(K k10, V v9) {
        b();
        int iA = a(k10);
        if (iA >= 0) {
            return this.f30692a.get(iA).setValue(v9);
        }
        b();
        if (this.f30692a.isEmpty() && !(this.f30692a instanceof ArrayList)) {
            this.f30692a = new ArrayList(16);
        }
        int i10 = -(iA + 1);
        if (i10 >= 16) {
            return f().put(k10, v9);
        }
        if (this.f30692a.size() == 16) {
            i0<K, V>.c cVarRemove = this.f30692a.remove(15);
            f().put(cVarRemove.f30702a, cVarRemove.f30703b);
        }
        this.f30692a.add(i10, new c(k10, v9));
        return null;
    }

    public final V j(int i10) {
        b();
        V v9 = this.f30692a.remove(i10).f30703b;
        if (!this.f30693b.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = f().entrySet().iterator();
            List<i0<K, V>.c> list = this.f30692a;
            Map.Entry<K, V> next = it.next();
            list.add(new c(next.getKey(), next.getValue()));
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
            return j(iA);
        }
        if (this.f30693b.isEmpty()) {
            return null;
        }
        return this.f30693b.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f30693b.size() + this.f30692a.size();
    }
}
