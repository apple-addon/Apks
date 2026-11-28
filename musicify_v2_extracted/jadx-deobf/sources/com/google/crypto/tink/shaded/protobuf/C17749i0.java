package com.google.crypto.tink.shaded.protobuf;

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

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.i0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C17749i0<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ int f56932h = 0;

    /* JADX INFO: renamed from: a */
    public final int f56933a;

    /* JADX INFO: renamed from: b */
    public List<C17749i0<K, V>.d> f56934b = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: c */
    public Map<K, V> f56935c;

    /* JADX INFO: renamed from: d */
    public boolean f56936d;

    /* JADX INFO: renamed from: e */
    public volatile C17749i0<K, V>.f f56937e;

    /* JADX INFO: renamed from: f */
    public Map<K, V> f56938f;

    /* JADX INFO: renamed from: g */
    public volatile C17749i0<K, V>.b f56939g;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.i0$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a */
        public int f56940a;

        /* JADX INFO: renamed from: b */
        public Iterator<Map.Entry<K, V>> f56941b;

        public a() {
            this.f56940a = C17749i0.this.f56934b.size();
        }

        /* JADX INFO: renamed from: a */
        public final Iterator<Map.Entry<K, V>> m22848a() {
            if (this.f56941b == null) {
                this.f56941b = C17749i0.this.f56938f.entrySet().iterator();
            }
            return this.f56941b;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            int i10 = this.f56940a;
            return (i10 > 0 && i10 <= C17749i0.this.f56934b.size()) || m22848a().hasNext();
        }

        @Override // java.util.Iterator
        public final Object next() {
            if (m22848a().hasNext()) {
                return m22848a().next();
            }
            List<C17749i0<K, V>.d> list = C17749i0.this.f56934b;
            int i10 = this.f56940a - 1;
            this.f56940a = i10;
            return list.get(i10);
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.i0$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b extends C17749i0<K, V>.f {
        public b() {
            super();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C17749i0.f, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<K, V>> iterator() {
            return new a();
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.i0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a */
        public static final a f56944a = new a();

        /* JADX INFO: renamed from: b */
        public static final b f56945b = new b();

        /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.i0$c$a */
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

        /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.i0$c$b */
        /* JADX INFO: compiled from: MusicApp */
        public class b implements Iterable<Object> {
            @Override // java.lang.Iterable
            public final Iterator<Object> iterator() {
                return c.f56944a;
            }
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.i0$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d implements Map.Entry<K, V>, Comparable<C17749i0<K, V>.d> {

        /* JADX INFO: renamed from: a */
        public final K f56946a;

        /* JADX INFO: renamed from: b */
        public V f56947b;

        public d() {
            throw null;
        }

        public d(K k10, V v9) {
            this.f56946a = k10;
            this.f56947b = v9;
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            return this.f56946a.compareTo(((d) obj).f56946a);
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            boolean zEquals;
            boolean zEquals2;
            if (obj != this) {
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    Object key = entry.getKey();
                    K k10 = this.f56946a;
                    if (k10 == null) {
                        zEquals = key == null;
                    } else {
                        zEquals = k10.equals(key);
                    }
                    if (zEquals) {
                        V v9 = this.f56947b;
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
            return this.f56946a;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            return this.f56947b;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            K k10 = this.f56946a;
            int iHashCode = k10 == null ? 0 : k10.hashCode();
            V v9 = this.f56947b;
            return iHashCode ^ (v9 != null ? v9.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v9) {
            int i10 = C17749i0.f56932h;
            C17749i0.this.m22842b();
            V v10 = this.f56947b;
            this.f56947b = v9;
            return v10;
        }

        public final String toString() {
            return this.f56946a + "=" + this.f56947b;
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.i0$e */
    /* JADX INFO: compiled from: MusicApp */
    public class e implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a */
        public int f56949a = -1;

        /* JADX INFO: renamed from: b */
        public boolean f56950b;

        /* JADX INFO: renamed from: c */
        public Iterator<Map.Entry<K, V>> f56951c;

        public e() {
        }

        /* JADX INFO: renamed from: a */
        public final Iterator<Map.Entry<K, V>> m22849a() {
            if (this.f56951c == null) {
                this.f56951c = C17749i0.this.f56935c.entrySet().iterator();
            }
            return this.f56951c;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            int i10 = this.f56949a + 1;
            C17749i0 c17749i0 = C17749i0.this;
            return i10 < c17749i0.f56934b.size() || (!c17749i0.f56935c.isEmpty() && m22849a().hasNext());
        }

        @Override // java.util.Iterator
        public final Object next() {
            this.f56950b = true;
            int i10 = this.f56949a + 1;
            this.f56949a = i10;
            C17749i0 c17749i0 = C17749i0.this;
            return i10 < c17749i0.f56934b.size() ? c17749i0.f56934b.get(this.f56949a) : m22849a().next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            if (!this.f56950b) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f56950b = false;
            int i10 = C17749i0.f56932h;
            C17749i0 c17749i0 = C17749i0.this;
            c17749i0.m22842b();
            if (this.f56949a >= c17749i0.f56934b.size()) {
                m22849a().remove();
                return;
            }
            int i11 = this.f56949a;
            this.f56949a = i11 - 1;
            c17749i0.m22847j(i11);
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.i0$f */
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
            C17749i0.this.put((Comparable) entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            C17749i0.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = C17749i0.this.get(entry.getKey());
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
            C17749i0.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return C17749i0.this.size();
        }
    }

    public C17749i0(int i10) {
        this.f56933a = i10;
        Map<K, V> map = Collections.EMPTY_MAP;
        this.f56935c = map;
        this.f56938f = map;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    /* JADX WARN: Code duplicated, block: B:17:0x003e  */
    /* JADX WARN: Code duplicated, block: B:21:0x003c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0038 A[SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public final int m22841a(K k10) {
        int i10;
        int i11;
        int i12;
        int iCompareTo;
        int size = this.f56934b.size();
        int i13 = size - 1;
        if (i13 < 0) {
            i10 = 0;
            while (i10 <= i13) {
                i12 = (i10 + i13) / 2;
                iCompareTo = k10.compareTo(this.f56934b.get(i12).f56946a);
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
            int iCompareTo2 = k10.compareTo(this.f56934b.get(i13).f56946a);
            if (iCompareTo2 > 0) {
                i11 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i13;
                }
                i10 = 0;
                while (i10 <= i13) {
                    i12 = (i10 + i13) / 2;
                    iCompareTo = k10.compareTo(this.f56934b.get(i12).f56946a);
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
    public final void m22842b() {
        if (this.f56936d) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: c */
    public final Map.Entry<K, V> m22843c(int i10) {
        return this.f56934b.get(i10);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        m22842b();
        if (!this.f56934b.isEmpty()) {
            this.f56934b.clear();
        }
        if (this.f56935c.isEmpty()) {
            return;
        }
        this.f56935c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m22841a(comparable) >= 0 || this.f56935c.containsKey(comparable);
    }

    /* JADX INFO: renamed from: d */
    public final Iterable<Map.Entry<K, V>> m22844d() {
        return this.f56935c.isEmpty() ? c.f56945b : this.f56935c.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        if (this.f56937e == null) {
            this.f56937e = new f();
        }
        return this.f56937e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17749i0)) {
            return super.equals(obj);
        }
        C17749i0 c17749i0 = (C17749i0) obj;
        int size = size();
        if (size == c17749i0.size()) {
            int size2 = this.f56934b.size();
            if (size2 != c17749i0.f56934b.size()) {
                return ((AbstractSet) entrySet()).equals(c17749i0.entrySet());
            }
            for (int i10 = 0; i10 < size2; i10++) {
                if (m22843c(i10).equals(c17749i0.m22843c(i10))) {
                }
            }
            if (size2 != size) {
                return this.f56935c.equals(c17749i0.f56935c);
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final SortedMap<K, V> m22845f() {
        m22842b();
        if (this.f56935c.isEmpty() && !(this.f56935c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f56935c = treeMap;
            this.f56938f = treeMap.descendingMap();
        }
        return (SortedMap) this.f56935c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iM22841a = m22841a(comparable);
        return iM22841a >= 0 ? this.f56934b.get(iM22841a).f56947b : this.f56935c.get(comparable);
    }

    /* JADX INFO: renamed from: h */
    public void mo22807h() {
        if (this.f56936d) {
            return;
        }
        this.f56935c = this.f56935c.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f56935c);
        this.f56938f = this.f56938f.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f56938f);
        this.f56936d = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int size = this.f56934b.size();
        int iHashCode = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iHashCode += this.f56934b.get(i10).hashCode();
        }
        return this.f56935c.size() > 0 ? this.f56935c.hashCode() + iHashCode : iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final V put(K k10, V v9) {
        m22842b();
        int iM22841a = m22841a(k10);
        if (iM22841a >= 0) {
            return this.f56934b.get(iM22841a).setValue(v9);
        }
        m22842b();
        boolean zIsEmpty = this.f56934b.isEmpty();
        int i10 = this.f56933a;
        if (zIsEmpty && !(this.f56934b instanceof ArrayList)) {
            this.f56934b = new ArrayList(i10);
        }
        int i11 = -(iM22841a + 1);
        if (i11 >= i10) {
            return m22845f().put(k10, v9);
        }
        if (this.f56934b.size() == i10) {
            C17749i0<K, V>.d dVarRemove = this.f56934b.remove(i10 - 1);
            m22845f().put(dVarRemove.f56946a, dVarRemove.f56947b);
        }
        this.f56934b.add(i11, new d(k10, v9));
        return null;
    }

    /* JADX INFO: renamed from: j */
    public final V m22847j(int i10) {
        m22842b();
        V v9 = this.f56934b.remove(i10).f56947b;
        if (!this.f56935c.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = m22845f().entrySet().iterator();
            List<C17749i0<K, V>.d> list = this.f56934b;
            Map.Entry<K, V> next = it.next();
            list.add(new d(next.getKey(), next.getValue()));
            it.remove();
        }
        return v9;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        m22842b();
        Comparable comparable = (Comparable) obj;
        int iM22841a = m22841a(comparable);
        if (iM22841a >= 0) {
            return m22847j(iM22841a);
        }
        if (this.f56935c.isEmpty()) {
            return null;
        }
        return this.f56935c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f56935c.size() + this.f56934b.size();
    }
}
