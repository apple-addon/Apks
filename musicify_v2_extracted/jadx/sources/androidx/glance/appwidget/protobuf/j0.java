package androidx.glance.appwidget.protobuf;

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
public class j0<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f31312g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List<j0<K, V>.c> f31313a = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map<K, V> f31314b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f31315c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile j0<K, V>.e f31316d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<K, V> f31317e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile j0<K, V>.b f31318f;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f31319a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Iterator<Map.Entry<K, V>> f31320b;

        public a() {
            this.f31319a = j0.this.f31313a.size();
        }

        public final Iterator<Map.Entry<K, V>> a() {
            if (this.f31320b == null) {
                this.f31320b = j0.this.f31317e.entrySet().iterator();
            }
            return this.f31320b;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            int i10 = this.f31319a;
            return (i10 > 0 && i10 <= j0.this.f31313a.size()) || a().hasNext();
        }

        @Override // java.util.Iterator
        public final Object next() {
            if (a().hasNext()) {
                return a().next();
            }
            List<j0<K, V>.c> list = j0.this.f31313a;
            int i10 = this.f31319a - 1;
            this.f31319a = i10;
            return list.get(i10);
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends j0<K, V>.e {
        public b() {
            super();
        }

        @Override // androidx.glance.appwidget.protobuf.j0.e, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<K, V>> iterator() {
            return new a();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements Map.Entry<K, V>, Comparable<j0<K, V>.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f31323a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public V f31324b;

        public c() {
            throw null;
        }

        public c(K k10, V v9) {
            this.f31323a = k10;
            this.f31324b = v9;
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            return this.f31323a.compareTo(((c) obj).f31323a);
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            boolean zEquals;
            boolean zEquals2;
            if (obj != this) {
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    Object key = entry.getKey();
                    K k10 = this.f31323a;
                    if (k10 == null) {
                        zEquals = key == null;
                    } else {
                        zEquals = k10.equals(key);
                    }
                    if (zEquals) {
                        V v9 = this.f31324b;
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
            return this.f31323a;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            return this.f31324b;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            K k10 = this.f31323a;
            int iHashCode = k10 == null ? 0 : k10.hashCode();
            V v9 = this.f31324b;
            return iHashCode ^ (v9 != null ? v9.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v9) {
            int i10 = j0.f31312g;
            j0.this.b();
            V v10 = this.f31324b;
            this.f31324b = v9;
            return v10;
        }

        public final String toString() {
            return this.f31323a + "=" + this.f31324b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f31326a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f31327b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Iterator<Map.Entry<K, V>> f31328c;

        public d() {
        }

        public final Iterator<Map.Entry<K, V>> a() {
            if (this.f31328c == null) {
                this.f31328c = j0.this.f31314b.entrySet().iterator();
            }
            return this.f31328c;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            int i10 = this.f31326a + 1;
            j0 j0Var = j0.this;
            return i10 < j0Var.f31313a.size() || (!j0Var.f31314b.isEmpty() && a().hasNext());
        }

        @Override // java.util.Iterator
        public final Object next() {
            this.f31327b = true;
            int i10 = this.f31326a + 1;
            this.f31326a = i10;
            j0 j0Var = j0.this;
            return i10 < j0Var.f31313a.size() ? j0Var.f31313a.get(this.f31326a) : a().next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            if (!this.f31327b) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f31327b = false;
            int i10 = j0.f31312g;
            j0 j0Var = j0.this;
            j0Var.b();
            if (this.f31326a >= j0Var.f31313a.size()) {
                a().remove();
                return;
            }
            int i11 = this.f31326a;
            this.f31326a = i11 - 1;
            j0Var.j(i11);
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
            j0.this.put((Comparable) entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            j0.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = j0.this.get(entry.getKey());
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
            j0.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return j0.this.size();
        }
    }

    public j0() {
        Map<K, V> map = Collections.EMPTY_MAP;
        this.f31314b = map;
        this.f31317e = map;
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
        int size = this.f31313a.size();
        int i13 = size - 1;
        if (i13 < 0) {
            i10 = 0;
            while (i10 <= i13) {
                i12 = (i10 + i13) / 2;
                iCompareTo = k10.compareTo(this.f31313a.get(i12).f31323a);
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
            int iCompareTo2 = k10.compareTo(this.f31313a.get(i13).f31323a);
            if (iCompareTo2 > 0) {
                i11 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i13;
                }
                i10 = 0;
                while (i10 <= i13) {
                    i12 = (i10 + i13) / 2;
                    iCompareTo = k10.compareTo(this.f31313a.get(i12).f31323a);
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
        if (this.f31315c) {
            throw new UnsupportedOperationException();
        }
    }

    public final Map.Entry<K, V> c(int i10) {
        return this.f31313a.get(i10);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        b();
        if (!this.f31313a.isEmpty()) {
            this.f31313a.clear();
        }
        if (this.f31314b.isEmpty()) {
            return;
        }
        this.f31314b.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return a(comparable) >= 0 || this.f31314b.containsKey(comparable);
    }

    public final Set d() {
        return this.f31314b.isEmpty() ? Collections.EMPTY_SET : this.f31314b.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        if (this.f31316d == null) {
            this.f31316d = new e();
        }
        return this.f31316d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return super.equals(obj);
        }
        j0 j0Var = (j0) obj;
        int size = size();
        if (size == j0Var.size()) {
            int size2 = this.f31313a.size();
            if (size2 != j0Var.f31313a.size()) {
                return ((AbstractSet) entrySet()).equals(j0Var.entrySet());
            }
            for (int i10 = 0; i10 < size2; i10++) {
                if (c(i10).equals(j0Var.c(i10))) {
                }
            }
            if (size2 != size) {
                return this.f31314b.equals(j0Var.f31314b);
            }
            return true;
        }
        return false;
    }

    public final SortedMap<K, V> f() {
        b();
        if (this.f31314b.isEmpty() && !(this.f31314b instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f31314b = treeMap;
            this.f31317e = treeMap.descendingMap();
        }
        return (SortedMap) this.f31314b;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        return iA >= 0 ? this.f31313a.get(iA).f31324b : this.f31314b.get(comparable);
    }

    public void h() {
        if (this.f31315c) {
            return;
        }
        this.f31314b = this.f31314b.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f31314b);
        this.f31317e = this.f31317e.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f31317e);
        this.f31315c = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int size = this.f31313a.size();
        int iHashCode = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iHashCode += this.f31313a.get(i10).hashCode();
        }
        return this.f31314b.size() > 0 ? this.f31314b.hashCode() + iHashCode : iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final V put(K k10, V v9) {
        b();
        int iA = a(k10);
        if (iA >= 0) {
            return this.f31313a.get(iA).setValue(v9);
        }
        b();
        if (this.f31313a.isEmpty() && !(this.f31313a instanceof ArrayList)) {
            this.f31313a = new ArrayList(16);
        }
        int i10 = -(iA + 1);
        if (i10 >= 16) {
            return f().put(k10, v9);
        }
        if (this.f31313a.size() == 16) {
            j0<K, V>.c cVarRemove = this.f31313a.remove(15);
            f().put(cVarRemove.f31323a, cVarRemove.f31324b);
        }
        this.f31313a.add(i10, new c(k10, v9));
        return null;
    }

    public final V j(int i10) {
        b();
        V v9 = this.f31313a.remove(i10).f31324b;
        if (!this.f31314b.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = f().entrySet().iterator();
            List<j0<K, V>.c> list = this.f31313a;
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
        if (this.f31314b.isEmpty()) {
            return null;
        }
        return this.f31314b.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f31314b.size() + this.f31313a.size();
    }
}
