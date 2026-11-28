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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class X<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f55829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile c f55830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b<K, V> f55831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f55832d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f55833e;

    /* JADX INFO: compiled from: MusicApp */
    public static class a<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final V<K, V> f55834a;

        public a(V<K, V> v9) {
            this.f55834a = v9;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b<K, V> implements Map<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final X f55835a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final LinkedHashMap f55836b;

        /* JADX INFO: compiled from: MusicApp */
        public static class a<E> implements Collection<E> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final X f55837a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final Collection<E> f55838b;

            public a(X x10, Collection collection) {
                this.f55837a = x10;
                this.f55838b = collection;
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
                this.f55837a.c();
                this.f55838b.clear();
            }

            @Override // java.util.Collection
            public final boolean contains(Object obj) {
                return this.f55838b.contains(obj);
            }

            @Override // java.util.Collection
            public final boolean containsAll(Collection<?> collection) {
                return this.f55838b.containsAll(collection);
            }

            @Override // java.util.Collection
            public final boolean equals(Object obj) {
                return this.f55838b.equals(obj);
            }

            @Override // java.util.Collection
            public final int hashCode() {
                return this.f55838b.hashCode();
            }

            @Override // java.util.Collection
            public final boolean isEmpty() {
                return this.f55838b.isEmpty();
            }

            @Override // java.util.Collection, java.lang.Iterable
            public final Iterator<E> iterator() {
                return new C0644b(this.f55837a, this.f55838b.iterator());
            }

            @Override // java.util.Collection
            public final boolean remove(Object obj) {
                this.f55837a.c();
                return this.f55838b.remove(obj);
            }

            @Override // java.util.Collection
            public final boolean removeAll(Collection<?> collection) {
                this.f55837a.c();
                return this.f55838b.removeAll(collection);
            }

            @Override // java.util.Collection
            public final boolean retainAll(Collection<?> collection) {
                this.f55837a.c();
                return this.f55838b.retainAll(collection);
            }

            @Override // java.util.Collection
            public final int size() {
                return this.f55838b.size();
            }

            @Override // java.util.Collection
            public final Object[] toArray() {
                return this.f55838b.toArray();
            }

            public final String toString() {
                return this.f55838b.toString();
            }

            @Override // java.util.Collection
            public final <T> T[] toArray(T[] tArr) {
                return (T[]) this.f55838b.toArray(tArr);
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.X$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C0644b<E> implements Iterator<E> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final X f55839a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final Iterator<E> f55840b;

            public C0644b(X x10, Iterator it) {
                this.f55839a = x10;
                this.f55840b = it;
            }

            public final boolean equals(Object obj) {
                return this.f55840b.equals(obj);
            }

            @Override // java.util.Iterator
            public final boolean hasNext() {
                return this.f55840b.hasNext();
            }

            public final int hashCode() {
                return this.f55840b.hashCode();
            }

            @Override // java.util.Iterator
            public final E next() {
                return this.f55840b.next();
            }

            @Override // java.util.Iterator
            public final void remove() {
                this.f55839a.c();
                this.f55840b.remove();
            }

            public final String toString() {
                return this.f55840b.toString();
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static class c<E> implements Set<E> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final X f55841a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final Set<E> f55842b;

            public c(X x10, Set set) {
                this.f55841a = x10;
                this.f55842b = set;
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean add(E e10) {
                this.f55841a.c();
                return this.f55842b.add(e10);
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean addAll(Collection<? extends E> collection) {
                this.f55841a.c();
                return this.f55842b.addAll(collection);
            }

            @Override // java.util.Set, java.util.Collection
            public final void clear() {
                this.f55841a.c();
                this.f55842b.clear();
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean contains(Object obj) {
                return this.f55842b.contains(obj);
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean containsAll(Collection<?> collection) {
                return this.f55842b.containsAll(collection);
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean equals(Object obj) {
                return this.f55842b.equals(obj);
            }

            @Override // java.util.Set, java.util.Collection
            public final int hashCode() {
                return this.f55842b.hashCode();
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean isEmpty() {
                return this.f55842b.isEmpty();
            }

            @Override // java.util.Set, java.util.Collection, java.lang.Iterable
            public final Iterator<E> iterator() {
                return new C0644b(this.f55841a, this.f55842b.iterator());
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean remove(Object obj) {
                this.f55841a.c();
                return this.f55842b.remove(obj);
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean removeAll(Collection<?> collection) {
                this.f55841a.c();
                return this.f55842b.removeAll(collection);
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean retainAll(Collection<?> collection) {
                this.f55841a.c();
                return this.f55842b.retainAll(collection);
            }

            @Override // java.util.Set, java.util.Collection
            public final int size() {
                return this.f55842b.size();
            }

            @Override // java.util.Set, java.util.Collection
            public final Object[] toArray() {
                return this.f55842b.toArray();
            }

            public final String toString() {
                return this.f55842b.toString();
            }

            @Override // java.util.Set, java.util.Collection
            public final <T> T[] toArray(T[] tArr) {
                return (T[]) this.f55842b.toArray(tArr);
            }
        }

        public b(X x10, LinkedHashMap linkedHashMap) {
            this.f55835a = x10;
            this.f55836b = linkedHashMap;
        }

        @Override // java.util.Map
        public final void clear() {
            this.f55835a.c();
            this.f55836b.clear();
        }

        @Override // java.util.Map
        public final boolean containsKey(Object obj) {
            return this.f55836b.containsKey(obj);
        }

        @Override // java.util.Map
        public final boolean containsValue(Object obj) {
            return this.f55836b.containsValue(obj);
        }

        @Override // java.util.Map
        public final Set<Map.Entry<K, V>> entrySet() {
            return new c(this.f55835a, this.f55836b.entrySet());
        }

        @Override // java.util.Map
        public final boolean equals(Object obj) {
            return this.f55836b.equals(obj);
        }

        @Override // java.util.Map
        public final V get(Object obj) {
            return (V) this.f55836b.get(obj);
        }

        @Override // java.util.Map
        public final int hashCode() {
            return this.f55836b.hashCode();
        }

        @Override // java.util.Map
        public final boolean isEmpty() {
            return this.f55836b.isEmpty();
        }

        @Override // java.util.Map
        public final Set<K> keySet() {
            return new c(this.f55835a, this.f55836b.keySet());
        }

        @Override // java.util.Map
        public final V put(K k10, V v9) {
            this.f55835a.c();
            Charset charset = K.f55772a;
            k10.getClass();
            v9.getClass();
            return (V) this.f55836b.put(k10, v9);
        }

        @Override // java.util.Map
        public final void putAll(Map<? extends K, ? extends V> map) {
            this.f55835a.c();
            for (K k10 : map.keySet()) {
                Charset charset = K.f55772a;
                k10.getClass();
                map.get(k10).getClass();
            }
            this.f55836b.putAll(map);
        }

        @Override // java.util.Map
        public final V remove(Object obj) {
            this.f55835a.c();
            return (V) this.f55836b.remove(obj);
        }

        @Override // java.util.Map
        public final int size() {
            return this.f55836b.size();
        }

        public final String toString() {
            return this.f55836b.toString();
        }

        @Override // java.util.Map
        public final Collection<V> values() {
            return new a(this.f55835a, this.f55836b.values());
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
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

    public X() {
        throw null;
    }

    public X(a aVar, c cVar, LinkedHashMap linkedHashMap) {
        this.f55833e = aVar;
        this.f55829a = true;
        this.f55830b = cVar;
        this.f55831c = new b<>(this, linkedHashMap);
        this.f55832d = null;
    }

    public final b a(ArrayList arrayList) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            InterfaceC4883d0 interfaceC4883d0 = (InterfaceC4883d0) it.next();
            this.f55833e.getClass();
            ((V) interfaceC4883d0).getClass();
            linkedHashMap.put(null, null);
        }
        return new b(this, linkedHashMap);
    }

    public final ArrayList b(b bVar) {
        ArrayList arrayList = new ArrayList();
        Iterator<E> it = ((b.C0644b) ((b.c) bVar.entrySet()).iterator()).f55840b;
        if (!it.hasNext()) {
            return arrayList;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getKey();
        entry.getValue();
        this.f55833e.f55834a.getClass();
        throw null;
    }

    public final void c() {
        if (!this.f55829a) {
            throw new UnsupportedOperationException();
        }
    }

    public final List<InterfaceC4883d0> d() {
        c cVar = this.f55830b;
        c cVar2 = c.MAP;
        if (cVar == cVar2) {
            synchronized (this) {
                try {
                    if (this.f55830b == cVar2) {
                        this.f55832d = b(this.f55831c);
                        this.f55830b = c.BOTH;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return Collections.unmodifiableList(this.f55832d);
    }

    public final Map<K, V> e() {
        c cVar = this.f55830b;
        c cVar2 = c.LIST;
        if (cVar == cVar2) {
            synchronized (this) {
                try {
                    if (this.f55830b == cVar2) {
                        this.f55831c = a(this.f55832d);
                        this.f55830b = c.BOTH;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return Collections.unmodifiableMap(this.f55831c);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof X) {
            return Y.h(e(), ((X) obj).e());
        }
        return false;
    }

    public final List<InterfaceC4883d0> f() {
        c cVar = this.f55830b;
        c cVar2 = c.LIST;
        if (cVar != cVar2) {
            if (this.f55830b == c.MAP) {
                this.f55832d = b(this.f55831c);
            }
            this.f55831c = null;
            this.f55830b = cVar2;
        }
        return this.f55832d;
    }

    public final b g() {
        c cVar = this.f55830b;
        c cVar2 = c.MAP;
        if (cVar != cVar2) {
            if (this.f55830b == c.LIST) {
                this.f55831c = a(this.f55832d);
            }
            this.f55832d = null;
            this.f55830b = cVar2;
        }
        return this.f55831c;
    }

    public final int hashCode() {
        return Y.a(e());
    }
}
