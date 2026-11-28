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

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.j0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C9097j0<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ int f31777g = 0;

    /* JADX INFO: renamed from: a */
    public List<C9097j0<K, V>.c> f31778a = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: b */
    public Map<K, V> f31779b;

    /* JADX INFO: renamed from: c */
    public boolean f31780c;

    /* JADX INFO: renamed from: d */
    public volatile C9097j0<K, V>.e f31781d;

    /* JADX INFO: renamed from: e */
    public Map<K, V> f31782e;

    /* JADX INFO: renamed from: f */
    public volatile C9097j0<K, V>.b f31783f;

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.j0$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a */
        public int f31784a;

        /* JADX INFO: renamed from: b */
        public Iterator<Map.Entry<K, V>> f31785b;

        public a() {
            this.f31784a = C9097j0.this.f31778a.size();
        }

        /* JADX INFO: renamed from: a */
        public final Iterator<Map.Entry<K, V>> m12588a() {
            if (this.f31785b == null) {
                this.f31785b = C9097j0.this.f31782e.entrySet().iterator();
            }
            return this.f31785b;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            int i10 = this.f31784a;
            return (i10 > 0 && i10 <= C9097j0.this.f31778a.size()) || m12588a().hasNext();
        }

        @Override // java.util.Iterator
        public final Object next() {
            if (m12588a().hasNext()) {
                return m12588a().next();
            }
            List<C9097j0<K, V>.c> list = C9097j0.this.f31778a;
            int i10 = this.f31784a - 1;
            this.f31784a = i10;
            return list.get(i10);
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.j0$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b extends C9097j0<K, V>.e {
        public b() {
            super();
        }

        @Override // androidx.glance.appwidget.protobuf.C9097j0.e, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<K, V>> iterator() {
            return new a();
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.j0$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c implements Map.Entry<K, V>, Comparable<C9097j0<K, V>.c> {

        /* JADX INFO: renamed from: a */
        public final K f31788a;

        /* JADX INFO: renamed from: b */
        public V f31789b;

        public c() {
            throw null;
        }

        public c(K k10, V v9) {
            this.f31788a = k10;
            this.f31789b = v9;
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            return this.f31788a.compareTo(((c) obj).f31788a);
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            boolean zEquals;
            boolean zEquals2;
            if (obj != this) {
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    Object key = entry.getKey();
                    K k10 = this.f31788a;
                    if (k10 == null) {
                        zEquals = key == null;
                    } else {
                        zEquals = k10.equals(key);
                    }
                    if (zEquals) {
                        V v9 = this.f31789b;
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
            return this.f31788a;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            return this.f31789b;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            K k10 = this.f31788a;
            int iHashCode = k10 == null ? 0 : k10.hashCode();
            V v9 = this.f31789b;
            return iHashCode ^ (v9 != null ? v9.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v9) {
            int i10 = C9097j0.f31777g;
            C9097j0.this.m12582b();
            V v10 = this.f31789b;
            this.f31789b = v9;
            return v10;
        }

        public final String toString() {
            return this.f31788a + "=" + this.f31789b;
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.j0$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a */
        public int f31791a = -1;

        /* JADX INFO: renamed from: b */
        public boolean f31792b;

        /* JADX INFO: renamed from: c */
        public Iterator<Map.Entry<K, V>> f31793c;

        public d() {
        }

        /* JADX INFO: renamed from: a */
        public final Iterator<Map.Entry<K, V>> m12589a() {
            if (this.f31793c == null) {
                this.f31793c = C9097j0.this.f31779b.entrySet().iterator();
            }
            return this.f31793c;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            int i10 = this.f31791a + 1;
            C9097j0 c9097j0 = C9097j0.this;
            return i10 < c9097j0.f31778a.size() || (!c9097j0.f31779b.isEmpty() && m12589a().hasNext());
        }

        @Override // java.util.Iterator
        public final Object next() {
            this.f31792b = true;
            int i10 = this.f31791a + 1;
            this.f31791a = i10;
            C9097j0 c9097j0 = C9097j0.this;
            return i10 < c9097j0.f31778a.size() ? c9097j0.f31778a.get(this.f31791a) : m12589a().next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            if (!this.f31792b) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f31792b = false;
            int i10 = C9097j0.f31777g;
            C9097j0 c9097j0 = C9097j0.this;
            c9097j0.m12582b();
            if (this.f31791a >= c9097j0.f31778a.size()) {
                m12589a().remove();
                return;
            }
            int i11 = this.f31791a;
            this.f31791a = i11 - 1;
            c9097j0.m12587j(i11);
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.j0$e */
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
            C9097j0.this.put((Comparable) entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            C9097j0.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = C9097j0.this.get(entry.getKey());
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
            C9097j0.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return C9097j0.this.size();
        }
    }

    public C9097j0() {
        Map<K, V> map = Collections.EMPTY_MAP;
        this.f31779b = map;
        this.f31782e = map;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    /* JADX WARN: Code duplicated, block: B:17:0x003e  */
    /* JADX WARN: Code duplicated, block: B:21:0x003c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0038 A[SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public final int m12581a(K k10) {
        int i10;
        int i11;
        int i12;
        int iCompareTo;
        int size = this.f31778a.size();
        int i13 = size - 1;
        if (i13 < 0) {
            i10 = 0;
            while (i10 <= i13) {
                i12 = (i10 + i13) / 2;
                iCompareTo = k10.compareTo(this.f31778a.get(i12).f31788a);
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
            int iCompareTo2 = k10.compareTo(this.f31778a.get(i13).f31788a);
            if (iCompareTo2 > 0) {
                i11 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i13;
                }
                i10 = 0;
                while (i10 <= i13) {
                    i12 = (i10 + i13) / 2;
                    iCompareTo = k10.compareTo(this.f31778a.get(i12).f31788a);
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
    public final void m12582b() {
        if (this.f31780c) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: c */
    public final Map.Entry<K, V> m12583c(int i10) {
        return this.f31778a.get(i10);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        m12582b();
        if (!this.f31778a.isEmpty()) {
            this.f31778a.clear();
        }
        if (this.f31779b.isEmpty()) {
            return;
        }
        this.f31779b.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m12581a(comparable) >= 0 || this.f31779b.containsKey(comparable);
    }

    /* JADX INFO: renamed from: d */
    public final Set m12584d() {
        return this.f31779b.isEmpty() ? Collections.EMPTY_SET : this.f31779b.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        if (this.f31781d == null) {
            this.f31781d = new e();
        }
        return this.f31781d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9097j0)) {
            return super.equals(obj);
        }
        C9097j0 c9097j0 = (C9097j0) obj;
        int size = size();
        if (size == c9097j0.size()) {
            int size2 = this.f31778a.size();
            if (size2 != c9097j0.f31778a.size()) {
                return ((AbstractSet) entrySet()).equals(c9097j0.entrySet());
            }
            for (int i10 = 0; i10 < size2; i10++) {
                if (m12583c(i10).equals(c9097j0.m12583c(i10))) {
                }
            }
            if (size2 != size) {
                return this.f31779b.equals(c9097j0.f31779b);
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final SortedMap<K, V> m12585f() {
        m12582b();
        if (this.f31779b.isEmpty() && !(this.f31779b instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f31779b = treeMap;
            this.f31782e = treeMap.descendingMap();
        }
        return (SortedMap) this.f31779b;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iM12581a = m12581a(comparable);
        return iM12581a >= 0 ? this.f31778a.get(iM12581a).f31789b : this.f31779b.get(comparable);
    }

    /* JADX INFO: renamed from: h */
    public void mo12534h() {
        if (this.f31780c) {
            return;
        }
        this.f31779b = this.f31779b.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f31779b);
        this.f31782e = this.f31782e.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f31782e);
        this.f31780c = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int size = this.f31778a.size();
        int iHashCode = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iHashCode += this.f31778a.get(i10).hashCode();
        }
        return this.f31779b.size() > 0 ? this.f31779b.hashCode() + iHashCode : iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final V put(K k10, V v9) {
        m12582b();
        int iM12581a = m12581a(k10);
        if (iM12581a >= 0) {
            return this.f31778a.get(iM12581a).setValue(v9);
        }
        m12582b();
        if (this.f31778a.isEmpty() && !(this.f31778a instanceof ArrayList)) {
            this.f31778a = new ArrayList(16);
        }
        int i10 = -(iM12581a + 1);
        if (i10 >= 16) {
            return m12585f().put(k10, v9);
        }
        if (this.f31778a.size() == 16) {
            C9097j0<K, V>.c cVarRemove = this.f31778a.remove(15);
            m12585f().put(cVarRemove.f31788a, cVarRemove.f31789b);
        }
        this.f31778a.add(i10, new c(k10, v9));
        return null;
    }

    /* JADX INFO: renamed from: j */
    public final V m12587j(int i10) {
        m12582b();
        V v9 = this.f31778a.remove(i10).f31789b;
        if (!this.f31779b.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = m12585f().entrySet().iterator();
            List<C9097j0<K, V>.c> list = this.f31778a;
            Map.Entry<K, V> next = it.next();
            list.add(new c(next.getKey(), next.getValue()));
            it.remove();
        }
        return v9;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        m12582b();
        Comparable comparable = (Comparable) obj;
        int iM12581a = m12581a(comparable);
        if (iM12581a >= 0) {
            return m12587j(iM12581a);
        }
        if (this.f31779b.isEmpty()) {
            return null;
        }
        return this.f31779b.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f31779b.size() + this.f31778a.size();
    }
}
