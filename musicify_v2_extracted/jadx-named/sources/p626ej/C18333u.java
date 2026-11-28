package p626ej;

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
import p118F9.C1365k;

/* JADX INFO: renamed from: ej.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C18333u<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f58941f = 0;

    /* JADX INFO: renamed from: a */
    public final int f58942a;

    /* JADX INFO: renamed from: b */
    public List<C18333u<K, V>.b> f58943b = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: c */
    public Map<K, V> f58944c = Collections.EMPTY_MAP;

    /* JADX INFO: renamed from: d */
    public boolean f58945d;

    /* JADX INFO: renamed from: e */
    public volatile C18333u<K, V>.d f58946e;

    /* JADX INFO: renamed from: ej.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final C26215a f58947a = new C26215a();

        /* JADX INFO: renamed from: b */
        public static final b f58948b = new b();

        /* JADX INFO: renamed from: ej.u$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C26215a implements Iterator<Object> {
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

        /* JADX INFO: renamed from: ej.u$a$b */
        /* JADX INFO: compiled from: MusicApp */
        public static class b implements Iterable<Object> {
            @Override // java.lang.Iterable
            public final Iterator<Object> iterator() {
                return a.f58947a;
            }
        }
    }

    /* JADX INFO: renamed from: ej.u$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements Comparable<C18333u<K, V>.b>, Map.Entry<K, V> {

        /* JADX INFO: renamed from: a */
        public final K f58949a;

        /* JADX INFO: renamed from: b */
        public V f58950b;

        public b() {
            throw null;
        }

        public b(K k10, V v9) {
            this.f58949a = k10;
            this.f58950b = v9;
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            return this.f58949a.compareTo(((b) obj).f58949a);
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            boolean zEquals;
            boolean zEquals2;
            if (obj != this) {
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    Object key = entry.getKey();
                    K k10 = this.f58949a;
                    if (k10 == null) {
                        zEquals = key == null;
                    } else {
                        zEquals = k10.equals(key);
                    }
                    if (zEquals) {
                        V v9 = this.f58950b;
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
            return this.f58949a;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            return this.f58950b;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            K k10 = this.f58949a;
            int iHashCode = k10 == null ? 0 : k10.hashCode();
            V v9 = this.f58950b;
            return iHashCode ^ (v9 != null ? v9.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v9) {
            int i10 = C18333u.f58941f;
            C18333u.this.m24441b();
            V v10 = this.f58950b;
            this.f58950b = v9;
            return v10;
        }

        public final String toString() {
            String strValueOf = String.valueOf(this.f58949a);
            String strValueOf2 = String.valueOf(this.f58950b);
            return C1365k.m2299c(new StringBuilder(strValueOf2.length() + strValueOf.length() + 1), strValueOf, "=", strValueOf2);
        }
    }

    /* JADX INFO: renamed from: ej.u$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a */
        public int f58952a = -1;

        /* JADX INFO: renamed from: b */
        public boolean f58953b;

        /* JADX INFO: renamed from: c */
        public Iterator<Map.Entry<K, V>> f58954c;

        public c() {
        }

        /* JADX INFO: renamed from: a */
        public final Iterator<Map.Entry<K, V>> m24446a() {
            if (this.f58954c == null) {
                this.f58954c = C18333u.this.f58944c.entrySet().iterator();
            }
            return this.f58954c;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f58952a + 1 < C18333u.this.f58943b.size() || m24446a().hasNext();
        }

        @Override // java.util.Iterator
        public final Object next() {
            this.f58953b = true;
            int i10 = this.f58952a + 1;
            this.f58952a = i10;
            C18333u c18333u = C18333u.this;
            return i10 < c18333u.f58943b.size() ? c18333u.f58943b.get(this.f58952a) : m24446a().next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            if (!this.f58953b) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f58953b = false;
            int i10 = C18333u.f58941f;
            C18333u c18333u = C18333u.this;
            c18333u.m24441b();
            if (this.f58952a >= c18333u.f58943b.size()) {
                m24446a().remove();
                return;
            }
            int i11 = this.f58952a;
            this.f58952a = i11 - 1;
            c18333u.m24445h(i11);
        }
    }

    /* JADX INFO: renamed from: ej.u$d */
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
            C18333u.this.m24444f((Comparable) entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            C18333u.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = C18333u.this.get(entry.getKey());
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
            C18333u.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return C18333u.this.size();
        }
    }

    public C18333u(int i10) {
        this.f58942a = i10;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    /* JADX WARN: Code duplicated, block: B:17:0x003e  */
    /* JADX WARN: Code duplicated, block: B:21:0x003c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0038 A[SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public final int m24440a(K k10) {
        int i10;
        int i11;
        int i12;
        int iCompareTo;
        int size = this.f58943b.size();
        int i13 = size - 1;
        if (i13 < 0) {
            i10 = 0;
            while (i10 <= i13) {
                i12 = (i10 + i13) / 2;
                iCompareTo = k10.compareTo(this.f58943b.get(i12).f58949a);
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
            int iCompareTo2 = k10.compareTo(this.f58943b.get(i13).f58949a);
            if (iCompareTo2 > 0) {
                i11 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i13;
                }
                i10 = 0;
                while (i10 <= i13) {
                    i12 = (i10 + i13) / 2;
                    iCompareTo = k10.compareTo(this.f58943b.get(i12).f58949a);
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
    public final void m24441b() {
        if (this.f58945d) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: c */
    public final Iterable<Map.Entry<K, V>> m24442c() {
        return this.f58944c.isEmpty() ? a.f58948b : this.f58944c.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        m24441b();
        if (!this.f58943b.isEmpty()) {
            this.f58943b.clear();
        }
        if (this.f58944c.isEmpty()) {
            return;
        }
        this.f58944c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m24440a(comparable) >= 0 || this.f58944c.containsKey(comparable);
    }

    /* JADX INFO: renamed from: d */
    public final SortedMap<K, V> m24443d() {
        m24441b();
        if (this.f58944c.isEmpty() && !(this.f58944c instanceof TreeMap)) {
            this.f58944c = new TreeMap();
        }
        return (SortedMap) this.f58944c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        if (this.f58946e == null) {
            this.f58946e = new d();
        }
        return this.f58946e;
    }

    /* JADX INFO: renamed from: f */
    public final V m24444f(K k10, V v9) {
        m24441b();
        int iM24440a = m24440a(k10);
        if (iM24440a >= 0) {
            return this.f58943b.get(iM24440a).setValue(v9);
        }
        m24441b();
        boolean zIsEmpty = this.f58943b.isEmpty();
        int i10 = this.f58942a;
        if (zIsEmpty && !(this.f58943b instanceof ArrayList)) {
            this.f58943b = new ArrayList(i10);
        }
        int i11 = -(iM24440a + 1);
        if (i11 >= i10) {
            return m24443d().put(k10, v9);
        }
        if (this.f58943b.size() == i10) {
            C18333u<K, V>.b bVarRemove = this.f58943b.remove(i10 - 1);
            m24443d().put(bVarRemove.f58949a, bVarRemove.f58950b);
        }
        this.f58943b.add(i11, new b(k10, v9));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iM24440a = m24440a(comparable);
        return iM24440a >= 0 ? this.f58943b.get(iM24440a).f58950b : this.f58944c.get(comparable);
    }

    /* JADX INFO: renamed from: h */
    public final V m24445h(int i10) {
        m24441b();
        V v9 = this.f58943b.remove(i10).f58950b;
        if (!this.f58944c.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = m24443d().entrySet().iterator();
            List<C18333u<K, V>.b> list = this.f58943b;
            Map.Entry<K, V> next = it.next();
            list.add(new b(next.getKey(), next.getValue()));
            it.remove();
        }
        return v9;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        m24441b();
        Comparable comparable = (Comparable) obj;
        int iM24440a = m24440a(comparable);
        if (iM24440a >= 0) {
            return m24445h(iM24440a);
        }
        if (this.f58944c.isEmpty()) {
            return null;
        }
        return this.f58944c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f58944c.size() + this.f58943b.size();
    }
}
