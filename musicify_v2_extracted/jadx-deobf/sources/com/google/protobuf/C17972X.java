package com.google.protobuf;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.google.protobuf.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17972X<K, V> {

    /* JADX INFO: renamed from: a */
    public volatile boolean f57307a;

    /* JADX INFO: renamed from: b */
    public volatile c f57308b;

    /* JADX INFO: renamed from: c */
    public b<K, V> f57309c;

    /* JADX INFO: renamed from: d */
    public ArrayList f57310d;

    /* JADX INFO: renamed from: e */
    public final a f57311e;

    /* JADX INFO: renamed from: com.google.protobuf.X$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a<K, V> {

        /* JADX INFO: renamed from: a */
        public final C17970V<K, V> f57312a;

        public a(C17970V<K, V> c17970v) {
            this.f57312a = c17970v;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.X$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b<K, V> implements Map<K, V> {

        /* JADX INFO: renamed from: a */
        public final C17972X f57313a;

        /* JADX INFO: renamed from: b */
        public final LinkedHashMap f57314b;

        /* JADX INFO: renamed from: com.google.protobuf.X$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static class a<E> implements Collection<E> {

            /* JADX INFO: renamed from: a */
            public final C17972X f57315a;

            /* JADX INFO: renamed from: b */
            public final Collection<E> f57316b;

            public a(C17972X c17972x, Collection collection) {
                this.f57315a = c17972x;
                this.f57316b = collection;
            }

            @Override // java.util.Collection
            public final boolean add(E e10) {
                throw new UnsupportedOperationException();
            }

            @Override // java.util.Collection
            public final boolean addAll(Collection<? extends E> collection) {
                throw new UnsupportedOperationException();
            }

            @Override // java.util.Collection
            public final void clear() {
                this.f57315a.m23411c();
                this.f57316b.clear();
            }

            @Override // java.util.Collection
            public final boolean contains(Object obj) {
                return this.f57316b.contains(obj);
            }

            @Override // java.util.Collection
            public final boolean containsAll(Collection<?> collection) {
                return this.f57316b.containsAll(collection);
            }

            @Override // java.util.Collection
            public final boolean equals(Object obj) {
                return this.f57316b.equals(obj);
            }

            @Override // java.util.Collection
            public final int hashCode() {
                return this.f57316b.hashCode();
            }

            @Override // java.util.Collection
            public final boolean isEmpty() {
                return this.f57316b.isEmpty();
            }

            @Override // java.util.Collection, java.lang.Iterable
            public final Iterator<E> iterator() {
                return new C26202b(this.f57315a, this.f57316b.iterator());
            }

            @Override // java.util.Collection
            public final boolean remove(Object obj) {
                this.f57315a.m23411c();
                return this.f57316b.remove(obj);
            }

            @Override // java.util.Collection
            public final boolean removeAll(Collection<?> collection) {
                this.f57315a.m23411c();
                return this.f57316b.removeAll(collection);
            }

            @Override // java.util.Collection
            public final boolean retainAll(Collection<?> collection) {
                this.f57315a.m23411c();
                return this.f57316b.retainAll(collection);
            }

            @Override // java.util.Collection
            public final int size() {
                return this.f57316b.size();
            }

            @Override // java.util.Collection
            public final Object[] toArray() {
                return this.f57316b.toArray();
            }

            public final String toString() {
                return this.f57316b.toString();
            }

            @Override // java.util.Collection
            public final <T> T[] toArray(T[] tArr) {
                return (T[]) this.f57316b.toArray(tArr);
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.X$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C26202b<E> implements Iterator<E> {

            /* JADX INFO: renamed from: a */
            public final C17972X f57317a;

            /* JADX INFO: renamed from: b */
            public final Iterator<E> f57318b;

            public C26202b(C17972X c17972x, Iterator it) {
                this.f57317a = c17972x;
                this.f57318b = it;
            }

            public final boolean equals(Object obj) {
                return this.f57318b.equals(obj);
            }

            @Override // java.util.Iterator
            public final boolean hasNext() {
                return this.f57318b.hasNext();
            }

            public final int hashCode() {
                return this.f57318b.hashCode();
            }

            @Override // java.util.Iterator
            public final E next() {
                return this.f57318b.next();
            }

            @Override // java.util.Iterator
            public final void remove() {
                this.f57317a.m23411c();
                this.f57318b.remove();
            }

            public final String toString() {
                return this.f57318b.toString();
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.X$b$c */
        /* JADX INFO: compiled from: MusicApp */
        public static class c<E> implements Set<E> {

            /* JADX INFO: renamed from: a */
            public final C17972X f57319a;

            /* JADX INFO: renamed from: b */
            public final Set<E> f57320b;

            public c(C17972X c17972x, Set set) {
                this.f57319a = c17972x;
                this.f57320b = set;
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean add(E e10) {
                this.f57319a.m23411c();
                return this.f57320b.add(e10);
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean addAll(Collection<? extends E> collection) {
                this.f57319a.m23411c();
                return this.f57320b.addAll(collection);
            }

            @Override // java.util.Set, java.util.Collection
            public final void clear() {
                this.f57319a.m23411c();
                this.f57320b.clear();
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean contains(Object obj) {
                return this.f57320b.contains(obj);
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean containsAll(Collection<?> collection) {
                return this.f57320b.containsAll(collection);
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean equals(Object obj) {
                return this.f57320b.equals(obj);
            }

            @Override // java.util.Set, java.util.Collection
            public final int hashCode() {
                return this.f57320b.hashCode();
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean isEmpty() {
                return this.f57320b.isEmpty();
            }

            @Override // java.util.Set, java.util.Collection, java.lang.Iterable
            public final Iterator<E> iterator() {
                return new C26202b(this.f57319a, this.f57320b.iterator());
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean remove(Object obj) {
                this.f57319a.m23411c();
                return this.f57320b.remove(obj);
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean removeAll(Collection<?> collection) {
                this.f57319a.m23411c();
                return this.f57320b.removeAll(collection);
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean retainAll(Collection<?> collection) {
                this.f57319a.m23411c();
                return this.f57320b.retainAll(collection);
            }

            @Override // java.util.Set, java.util.Collection
            public final int size() {
                return this.f57320b.size();
            }

            @Override // java.util.Set, java.util.Collection
            public final Object[] toArray() {
                return this.f57320b.toArray();
            }

            public final String toString() {
                return this.f57320b.toString();
            }

            @Override // java.util.Set, java.util.Collection
            public final <T> T[] toArray(T[] tArr) {
                return (T[]) this.f57320b.toArray(tArr);
            }
        }

        public b(C17972X c17972x, LinkedHashMap linkedHashMap) {
            this.f57313a = c17972x;
            this.f57314b = linkedHashMap;
        }

        @Override // java.util.Map
        public final void clear() {
            this.f57313a.m23411c();
            this.f57314b.clear();
        }

        @Override // java.util.Map
        public final boolean containsKey(Object obj) {
            return this.f57314b.containsKey(obj);
        }

        @Override // java.util.Map
        public final boolean containsValue(Object obj) {
            return this.f57314b.containsValue(obj);
        }

        @Override // java.util.Map
        public final Set<Map.Entry<K, V>> entrySet() {
            return new c(this.f57313a, this.f57314b.entrySet());
        }

        @Override // java.util.Map
        public final boolean equals(Object obj) {
            return this.f57314b.equals(obj);
        }

        @Override // java.util.Map
        public final V get(Object obj) {
            return (V) this.f57314b.get(obj);
        }

        @Override // java.util.Map
        public final int hashCode() {
            return this.f57314b.hashCode();
        }

        @Override // java.util.Map
        public final boolean isEmpty() {
            return this.f57314b.isEmpty();
        }

        @Override // java.util.Map
        public final Set<K> keySet() {
            return new c(this.f57313a, this.f57314b.keySet());
        }

        @Override // java.util.Map
        public final V put(K k10, V v9) {
            this.f57313a.m23411c();
            Charset charset = C17949K.f57250a;
            k10.getClass();
            v9.getClass();
            return (V) this.f57314b.put(k10, v9);
        }

        @Override // java.util.Map
        public final void putAll(Map<? extends K, ? extends V> map) {
            this.f57313a.m23411c();
            for (K k10 : map.keySet()) {
                Charset charset = C17949K.f57250a;
                k10.getClass();
                map.get(k10).getClass();
            }
            this.f57314b.putAll(map);
        }

        @Override // java.util.Map
        public final V remove(Object obj) {
            this.f57313a.m23411c();
            return (V) this.f57314b.remove(obj);
        }

        @Override // java.util.Map
        public final int size() {
            return this.f57314b.size();
        }

        public final String toString() {
            return this.f57314b.toString();
        }

        @Override // java.util.Map
        public final Collection<V> values() {
            return new a(this.f57313a, this.f57314b.values());
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.google.protobuf.X$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
        private static final /* synthetic */ c[] $VALUES;
        public static final c BOTH;
        public static final c LIST;
        public static final c MAP;

        static {
            c cVar = new c("MAP", 0);
            MAP = cVar;
            c cVar2 = new c("LIST", 1);
            LIST = cVar2;
            c cVar3 = new c("BOTH", 2);
            BOTH = cVar3;
            $VALUES = new c[]{cVar, cVar2, cVar3};
        }

        public c() {
            throw null;
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) $VALUES.clone();
        }
    }

    public C17972X() {
        throw null;
    }

    public C17972X(a aVar, c cVar, LinkedHashMap linkedHashMap) {
        this.f57311e = aVar;
        this.f57307a = true;
        this.f57308b = cVar;
        this.f57309c = new b<>(this, linkedHashMap);
        this.f57310d = null;
    }

    /* JADX INFO: renamed from: a */
    public final b m23409a(ArrayList arrayList) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            InterfaceC17982d0 interfaceC17982d0 = (InterfaceC17982d0) it.next();
            this.f57311e.getClass();
            ((C17970V) interfaceC17982d0).getClass();
            linkedHashMap.put(null, null);
        }
        return new b(this, linkedHashMap);
    }

    /* JADX INFO: renamed from: b */
    public final ArrayList m23410b(b bVar) {
        ArrayList arrayList = new ArrayList();
        Iterator<E> it = ((b.C26202b) ((b.c) bVar.entrySet()).iterator()).f57318b;
        if (!it.hasNext()) {
            return arrayList;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getKey();
        entry.getValue();
        this.f57311e.f57312a.getClass();
        throw null;
    }

    /* JADX INFO: renamed from: c */
    public final void m23411c() {
        if (!this.f57307a) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: d */
    public final List<InterfaceC17982d0> m23412d() {
        c cVar = this.f57308b;
        c cVar2 = c.MAP;
        if (cVar == cVar2) {
            synchronized (this) {
                try {
                    if (this.f57308b == cVar2) {
                        this.f57310d = m23410b(this.f57309c);
                        this.f57308b = c.BOTH;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return Collections.unmodifiableList(this.f57310d);
    }

    /* JADX INFO: renamed from: e */
    public final Map<K, V> m23413e() {
        c cVar = this.f57308b;
        c cVar2 = c.LIST;
        if (cVar == cVar2) {
            synchronized (this) {
                try {
                    if (this.f57308b == cVar2) {
                        this.f57309c = m23409a(this.f57310d);
                        this.f57308b = c.BOTH;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return Collections.unmodifiableMap(this.f57309c);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C17972X) {
            return C17973Y.m23419h(m23413e(), ((C17972X) obj).m23413e());
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final List<InterfaceC17982d0> m23414f() {
        c cVar = this.f57308b;
        c cVar2 = c.LIST;
        if (cVar != cVar2) {
            if (this.f57308b == c.MAP) {
                this.f57310d = m23410b(this.f57309c);
            }
            this.f57309c = null;
            this.f57308b = cVar2;
        }
        return this.f57310d;
    }

    /* JADX INFO: renamed from: g */
    public final b m23415g() {
        c cVar = this.f57308b;
        c cVar2 = c.MAP;
        if (cVar != cVar2) {
            if (this.f57308b == c.LIST) {
                this.f57309c = m23409a(this.f57310d);
            }
            this.f57310d = null;
            this.f57308b = cVar2;
        }
        return this.f57309c;
    }

    public final int hashCode() {
        return C17973Y.m23416a(m23413e());
    }
}
