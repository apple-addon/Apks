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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class i0<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f55458h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f55459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List<i0<K, V>.d> f55460b = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<K, V> f55461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f55462d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile i0<K, V>.f f55463e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<K, V> f55464f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile i0<K, V>.b f55465g;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f55466a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Iterator<Map.Entry<K, V>> f55467b;

        public a() {
            this.f55466a = i0.this.f55460b.size();
        }

        public final Iterator<Map.Entry<K, V>> a() {
            if (this.f55467b == null) {
                this.f55467b = i0.this.f55464f.entrySet().iterator();
            }
            return this.f55467b;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            int i10 = this.f55466a;
            return (i10 > 0 && i10 <= i0.this.f55460b.size()) || a().hasNext();
        }

        @Override // java.util.Iterator
        public final Object next() {
            if (a().hasNext()) {
                return a().next();
            }
            List<i0<K, V>.d> list = i0.this.f55460b;
            int i10 = this.f55466a - 1;
            this.f55466a = i10;
            return list.get(i10);
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends i0<K, V>.f {
        public b() {
            super();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i0.f, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<K, V>> iterator() {
            return new a();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f55470a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f55471b = new b();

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

        /* JADX INFO: compiled from: MusicApp */
        public class b implements Iterable<Object> {
            @Override // java.lang.Iterable
            public final Iterator<Object> iterator() {
                return c.f55470a;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d implements Map.Entry<K, V>, Comparable<i0<K, V>.d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f55472a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public V f55473b;

        public d() {
            throw null;
        }

        public d(K k10, V v9) {
            this.f55472a = k10;
            this.f55473b = v9;
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            return this.f55472a.compareTo(((d) obj).f55472a);
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            boolean zEquals;
            boolean zEquals2;
            if (obj != this) {
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    Object key = entry.getKey();
                    K k10 = this.f55472a;
                    if (k10 == null) {
                        zEquals = key == null;
                    } else {
                        zEquals = k10.equals(key);
                    }
                    if (zEquals) {
                        V v9 = this.f55473b;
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
            return this.f55472a;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            return this.f55473b;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            K k10 = this.f55472a;
            int iHashCode = k10 == null ? 0 : k10.hashCode();
            V v9 = this.f55473b;
            return iHashCode ^ (v9 != null ? v9.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v9) {
            int i10 = i0.f55458h;
            i0.this.b();
            V v10 = this.f55473b;
            this.f55473b = v9;
            return v10;
        }

        public final String toString() {
            return this.f55472a + "=" + this.f55473b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class e implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f55475a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f55476b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Iterator<Map.Entry<K, V>> f55477c;

        public e() {
        }

        public final Iterator<Map.Entry<K, V>> a() {
            if (this.f55477c == null) {
                this.f55477c = i0.this.f55461c.entrySet().iterator();
            }
            return this.f55477c;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            int i10 = this.f55475a + 1;
            i0 i0Var = i0.this;
            return i10 < i0Var.f55460b.size() || (!i0Var.f55461c.isEmpty() && a().hasNext());
        }

        @Override // java.util.Iterator
        public final Object next() {
            this.f55476b = true;
            int i10 = this.f55475a + 1;
            this.f55475a = i10;
            i0 i0Var = i0.this;
            return i10 < i0Var.f55460b.size() ? i0Var.f55460b.get(this.f55475a) : a().next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            if (!this.f55476b) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f55476b = false;
            int i10 = i0.f55458h;
            i0 i0Var = i0.this;
            i0Var.b();
            if (this.f55475a >= i0Var.f55460b.size()) {
                a().remove();
                return;
            }
            int i11 = this.f55475a;
            this.f55475a = i11 - 1;
            i0Var.j(i11);
        }
    }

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
            return new e();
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

    public i0(int i10) {
        this.f55459a = i10;
        Map<K, V> map = Collections.EMPTY_MAP;
        this.f55461c = map;
        this.f55464f = map;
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
        int size = this.f55460b.size();
        int i13 = size - 1;
        if (i13 < 0) {
            i10 = 0;
            while (i10 <= i13) {
                i12 = (i10 + i13) / 2;
                iCompareTo = k10.compareTo(this.f55460b.get(i12).f55472a);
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
            int iCompareTo2 = k10.compareTo(this.f55460b.get(i13).f55472a);
            if (iCompareTo2 > 0) {
                i11 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i13;
                }
                i10 = 0;
                while (i10 <= i13) {
                    i12 = (i10 + i13) / 2;
                    iCompareTo = k10.compareTo(this.f55460b.get(i12).f55472a);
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
        if (this.f55462d) {
            throw new UnsupportedOperationException();
        }
    }

    public final Map.Entry<K, V> c(int i10) {
        return this.f55460b.get(i10);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        b();
        if (!this.f55460b.isEmpty()) {
            this.f55460b.clear();
        }
        if (this.f55461c.isEmpty()) {
            return;
        }
        this.f55461c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return a(comparable) >= 0 || this.f55461c.containsKey(comparable);
    }

    public final Iterable<Map.Entry<K, V>> d() {
        return this.f55461c.isEmpty() ? c.f55471b : this.f55461c.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        if (this.f55463e == null) {
            this.f55463e = new f();
        }
        return this.f55463e;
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
            int size2 = this.f55460b.size();
            if (size2 != i0Var.f55460b.size()) {
                return ((AbstractSet) entrySet()).equals(i0Var.entrySet());
            }
            for (int i10 = 0; i10 < size2; i10++) {
                if (c(i10).equals(i0Var.c(i10))) {
                }
            }
            if (size2 != size) {
                return this.f55461c.equals(i0Var.f55461c);
            }
            return true;
        }
        return false;
    }

    public final SortedMap<K, V> f() {
        b();
        if (this.f55461c.isEmpty() && !(this.f55461c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f55461c = treeMap;
            this.f55464f = treeMap.descendingMap();
        }
        return (SortedMap) this.f55461c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        return iA >= 0 ? this.f55460b.get(iA).f55473b : this.f55461c.get(comparable);
    }

    public void h() {
        if (this.f55462d) {
            return;
        }
        this.f55461c = this.f55461c.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f55461c);
        this.f55464f = this.f55464f.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f55464f);
        this.f55462d = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int size = this.f55460b.size();
        int iHashCode = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iHashCode += this.f55460b.get(i10).hashCode();
        }
        return this.f55461c.size() > 0 ? this.f55461c.hashCode() + iHashCode : iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final V put(K k10, V v9) {
        b();
        int iA = a(k10);
        if (iA >= 0) {
            return this.f55460b.get(iA).setValue(v9);
        }
        b();
        boolean zIsEmpty = this.f55460b.isEmpty();
        int i10 = this.f55459a;
        if (zIsEmpty && !(this.f55460b instanceof ArrayList)) {
            this.f55460b = new ArrayList(i10);
        }
        int i11 = -(iA + 1);
        if (i11 >= i10) {
            return f().put(k10, v9);
        }
        if (this.f55460b.size() == i10) {
            i0<K, V>.d dVarRemove = this.f55460b.remove(i10 - 1);
            f().put(dVarRemove.f55472a, dVarRemove.f55473b);
        }
        this.f55460b.add(i11, new d(k10, v9));
        return null;
    }

    public final V j(int i10) {
        b();
        V v9 = this.f55460b.remove(i10).f55473b;
        if (!this.f55461c.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = f().entrySet().iterator();
            List<i0<K, V>.d> list = this.f55460b;
            Map.Entry<K, V> next = it.next();
            list.add(new d(next.getKey(), next.getValue()));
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
        if (this.f55461c.isEmpty()) {
            return null;
        }
        return this.f55461c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f55461c.size() + this.f55460b.size();
    }
}
