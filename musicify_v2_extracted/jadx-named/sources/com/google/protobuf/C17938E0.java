package com.google.protobuf;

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

/* JADX INFO: renamed from: com.google.protobuf.E0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C17938E0<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ int f57126h = 0;

    /* JADX INFO: renamed from: a */
    public final int f57127a;

    /* JADX INFO: renamed from: b */
    public List<C17938E0<K, V>.d> f57128b = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: c */
    public Map<K, V> f57129c;

    /* JADX INFO: renamed from: d */
    public boolean f57130d;

    /* JADX INFO: renamed from: e */
    public volatile C17938E0<K, V>.f f57131e;

    /* JADX INFO: renamed from: f */
    public Map<K, V> f57132f;

    /* JADX INFO: renamed from: g */
    public volatile C17938E0<K, V>.b f57133g;

    /* JADX INFO: renamed from: com.google.protobuf.E0$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a */
        public int f57134a;

        /* JADX INFO: renamed from: b */
        public Iterator<Map.Entry<K, V>> f57135b;

        public a() {
            this.f57134a = C17938E0.this.f57128b.size();
        }

        /* JADX INFO: renamed from: a */
        public final Iterator<Map.Entry<K, V>> m23214a() {
            if (this.f57135b == null) {
                this.f57135b = C17938E0.this.f57132f.entrySet().iterator();
            }
            return this.f57135b;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            int i10 = this.f57134a;
            return (i10 > 0 && i10 <= C17938E0.this.f57128b.size()) || m23214a().hasNext();
        }

        @Override // java.util.Iterator
        public final Object next() {
            if (m23214a().hasNext()) {
                return m23214a().next();
            }
            List<C17938E0<K, V>.d> list = C17938E0.this.f57128b;
            int i10 = this.f57134a - 1;
            this.f57134a = i10;
            return list.get(i10);
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.E0$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b extends C17938E0<K, V>.f {
        public b() {
            super();
        }

        @Override // com.google.protobuf.C17938E0.f, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<K, V>> iterator() {
            return new a();
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.E0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a */
        public static final a f57138a = new a();

        /* JADX INFO: renamed from: b */
        public static final b f57139b = new b();

        /* JADX INFO: renamed from: com.google.protobuf.E0$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Iterator<Object> {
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

        /* JADX INFO: renamed from: com.google.protobuf.E0$c$b */
        /* JADX INFO: compiled from: MusicApp */
        public class b implements Iterable<Object> {
            @Override // java.lang.Iterable
            public final Iterator<Object> iterator() {
                return c.f57138a;
            }
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.E0$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d implements Map.Entry<K, V>, Comparable<C17938E0<K, V>.d> {

        /* JADX INFO: renamed from: a */
        public final K f57140a;

        /* JADX INFO: renamed from: b */
        public V f57141b;

        public d() {
            throw null;
        }

        public d(K k10, V v9) {
            this.f57140a = k10;
            this.f57141b = v9;
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            return this.f57140a.compareTo(((d) obj).f57140a);
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            boolean zEquals;
            boolean zEquals2;
            if (obj != this) {
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    Object key = entry.getKey();
                    K k10 = this.f57140a;
                    if (k10 == null) {
                        zEquals = key == null;
                    } else {
                        zEquals = k10.equals(key);
                    }
                    if (zEquals) {
                        V v9 = this.f57141b;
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
            return this.f57140a;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            return this.f57141b;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            K k10 = this.f57140a;
            int iHashCode = k10 == null ? 0 : k10.hashCode();
            V v9 = this.f57141b;
            return iHashCode ^ (v9 != null ? v9.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v9) {
            int i10 = C17938E0.f57126h;
            C17938E0.this.m23208b();
            V v10 = this.f57141b;
            this.f57141b = v9;
            return v10;
        }

        public final String toString() {
            return this.f57140a + "=" + this.f57141b;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.E0$e */
    /* JADX INFO: compiled from: MusicApp */
    public class e implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a */
        public int f57143a = -1;

        /* JADX INFO: renamed from: b */
        public boolean f57144b;

        /* JADX INFO: renamed from: c */
        public Iterator<Map.Entry<K, V>> f57145c;

        public e() {
        }

        /* JADX INFO: renamed from: a */
        public final Iterator<Map.Entry<K, V>> m23215a() {
            if (this.f57145c == null) {
                this.f57145c = C17938E0.this.f57129c.entrySet().iterator();
            }
            return this.f57145c;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            int i10 = this.f57143a + 1;
            C17938E0 c17938e0 = C17938E0.this;
            return i10 < c17938e0.f57128b.size() || (!c17938e0.f57129c.isEmpty() && m23215a().hasNext());
        }

        @Override // java.util.Iterator
        public final Object next() {
            this.f57144b = true;
            int i10 = this.f57143a + 1;
            this.f57143a = i10;
            C17938E0 c17938e0 = C17938E0.this;
            return i10 < c17938e0.f57128b.size() ? c17938e0.f57128b.get(this.f57143a) : m23215a().next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            if (!this.f57144b) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f57144b = false;
            int i10 = C17938E0.f57126h;
            C17938E0 c17938e0 = C17938E0.this;
            c17938e0.m23208b();
            if (this.f57143a >= c17938e0.f57128b.size()) {
                m23215a().remove();
                return;
            }
            int i11 = this.f57143a;
            this.f57143a = i11 - 1;
            c17938e0.m23213j(i11);
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.E0$f */
    /* JADX INFO: compiled from: MusicApp */
    public class f extends AbstractSet<Map.Entry<K, V>> {
        public f() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean add(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (contains(entry)) {
                return false;
            }
            C17938E0.this.put((Comparable) entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            C17938E0.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = C17938E0.this.get(entry.getKey());
            Object value = entry.getValue();
            if (obj2 != value) {
                return obj2 != null && obj2.equals(value);
            }
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new e();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            C17938E0.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return C17938E0.this.size();
        }
    }

    public C17938E0(int i10) {
        this.f57127a = i10;
        Map<K, V> map = Collections.EMPTY_MAP;
        this.f57129c = map;
        this.f57132f = map;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    /* JADX WARN: Code duplicated, block: B:17:0x003e  */
    /* JADX WARN: Code duplicated, block: B:21:0x003c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0038 A[SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public final int m23207a(K k10) {
        int i10;
        int i11;
        int i12;
        int iCompareTo;
        int size = this.f57128b.size();
        int i13 = size - 1;
        if (i13 < 0) {
            i10 = 0;
            while (i10 <= i13) {
                i12 = (i10 + i13) / 2;
                iCompareTo = k10.compareTo(this.f57128b.get(i12).f57140a);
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
            int iCompareTo2 = k10.compareTo(this.f57128b.get(i13).f57140a);
            if (iCompareTo2 > 0) {
                i11 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i13;
                }
                i10 = 0;
                while (i10 <= i13) {
                    i12 = (i10 + i13) / 2;
                    iCompareTo = k10.compareTo(this.f57128b.get(i12).f57140a);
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
    public final void m23208b() {
        if (this.f57130d) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: c */
    public final Map.Entry<K, V> m23209c(int i10) {
        return this.f57128b.get(i10);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        m23208b();
        if (!this.f57128b.isEmpty()) {
            this.f57128b.clear();
        }
        if (this.f57129c.isEmpty()) {
            return;
        }
        this.f57129c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m23207a(comparable) >= 0 || this.f57129c.containsKey(comparable);
    }

    /* JADX INFO: renamed from: d */
    public final Iterable<Map.Entry<K, V>> m23210d() {
        return this.f57129c.isEmpty() ? c.f57139b : this.f57129c.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        if (this.f57131e == null) {
            this.f57131e = new f();
        }
        return this.f57131e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17938E0)) {
            return super.equals(obj);
        }
        C17938E0 c17938e0 = (C17938E0) obj;
        int size = size();
        if (size == c17938e0.size()) {
            int size2 = this.f57128b.size();
            if (size2 != c17938e0.f57128b.size()) {
                return ((AbstractSet) entrySet()).equals(c17938e0.entrySet());
            }
            for (int i10 = 0; i10 < size2; i10++) {
                if (m23209c(i10).equals(c17938e0.m23209c(i10))) {
                }
            }
            if (size2 != size) {
                return this.f57129c.equals(c17938e0.f57129c);
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final SortedMap<K, V> m23211f() {
        m23208b();
        if (this.f57129c.isEmpty() && !(this.f57129c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f57129c = treeMap;
            this.f57132f = treeMap.descendingMap();
        }
        return (SortedMap) this.f57129c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iM23207a = m23207a(comparable);
        return iM23207a >= 0 ? this.f57128b.get(iM23207a).f57141b : this.f57129c.get(comparable);
    }

    /* JADX INFO: renamed from: h */
    public void mo23200h() {
        if (this.f57130d) {
            return;
        }
        this.f57129c = this.f57129c.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f57129c);
        this.f57132f = this.f57132f.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f57132f);
        this.f57130d = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int size = this.f57128b.size();
        int iHashCode = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iHashCode += this.f57128b.get(i10).hashCode();
        }
        return this.f57129c.size() > 0 ? this.f57129c.hashCode() + iHashCode : iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final V put(K k10, V v9) {
        m23208b();
        int iM23207a = m23207a(k10);
        if (iM23207a >= 0) {
            return this.f57128b.get(iM23207a).setValue(v9);
        }
        m23208b();
        boolean zIsEmpty = this.f57128b.isEmpty();
        int i10 = this.f57127a;
        if (zIsEmpty && !(this.f57128b instanceof ArrayList)) {
            this.f57128b = new ArrayList(i10);
        }
        int i11 = -(iM23207a + 1);
        if (i11 >= i10) {
            return m23211f().put(k10, v9);
        }
        if (this.f57128b.size() == i10) {
            C17938E0<K, V>.d dVarRemove = this.f57128b.remove(i10 - 1);
            m23211f().put(dVarRemove.f57140a, dVarRemove.f57141b);
        }
        this.f57128b.add(i11, new d(k10, v9));
        return null;
    }

    /* JADX INFO: renamed from: j */
    public final V m23213j(int i10) {
        m23208b();
        V v9 = this.f57128b.remove(i10).f57141b;
        if (!this.f57129c.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = m23211f().entrySet().iterator();
            List<C17938E0<K, V>.d> list = this.f57128b;
            Map.Entry<K, V> next = it.next();
            list.add(new d(next.getKey(), next.getValue()));
            it.remove();
        }
        return v9;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        m23208b();
        Comparable comparable = (Comparable) obj;
        int iM23207a = m23207a(comparable);
        if (iM23207a >= 0) {
            return m23213j(iM23207a);
        }
        if (this.f57129c.isEmpty()) {
            return null;
        }
        return this.f57129c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f57129c.size() + this.f57128b.size();
    }
}
