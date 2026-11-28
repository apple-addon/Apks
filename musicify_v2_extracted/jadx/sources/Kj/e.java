package Kj;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p042bi.AbstractC3144h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e<K, V> extends AbstractC3144h<K, V> implements Jj.a.InterfaceC0080a<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Kj.d<K, V> f11278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public H1.n f11279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public s<K, V> f11280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public V f11281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11282e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11283f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.p<V, ?, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f11284a = new a(2);

        @Override // p308oi.p
        public final Boolean invoke(Object obj, Object obj2) {
            return Boolean.valueOf(kotlin.jvm.internal.l.c(obj, obj2));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.p<V, ?, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f11285a = new b(2);

        @Override // p308oi.p
        public final Boolean invoke(Object obj, Object obj2) {
            return Boolean.valueOf(kotlin.jvm.internal.l.c(obj, obj2));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.p<V, ?, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f11286a = new c(2);

        @Override // p308oi.p
        public final Boolean invoke(Object obj, Object obj2) {
            Lj.a b10 = (Lj.a) obj2;
            kotlin.jvm.internal.l.g(b10, "b");
            return Boolean.valueOf(kotlin.jvm.internal.l.c(obj, b10.f11808a));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.p<V, ?, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f11287a = new d(2);

        @Override // p308oi.p
        public final Boolean invoke(Object obj, Object obj2) {
            Lj.a b10 = (Lj.a) obj2;
            kotlin.jvm.internal.l.g(b10, "b");
            return Boolean.valueOf(kotlin.jvm.internal.l.c(obj, b10.f11808a));
        }
    }

    public e(Kj.d<K, V> map) {
        kotlin.jvm.internal.l.g(map, "map");
        this.f11278a = map;
        this.f11279b = new H1.n(2);
        this.f11280c = map.f11272a;
        this.f11283f = map.d();
    }

    @Override // p042bi.AbstractC3144h
    public final Set<Map.Entry<K, V>> a() {
        return new g(this);
    }

    @Override // p042bi.AbstractC3144h
    public final Set<K> b() {
        return new i(this);
    }

    @Override // p042bi.AbstractC3144h
    public final int c() {
        return this.f11283f;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        s<K, V> sVar = s.f11299e;
        kotlin.jvm.internal.l.e(sVar, "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        h(sVar);
        i(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return this.f11280c.d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // p042bi.AbstractC3144h
    public final Collection<V> d() {
        return new k(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (this.f11283f != map.size()) {
            return false;
        }
        if (map instanceof Kj.d) {
            return this.f11280c.g(((Kj.d) obj).f11272a, a.f11284a);
        }
        if (map instanceof e) {
            return this.f11280c.g(((e) obj).f11280c, b.f11285a);
        }
        if (map instanceof Lj.c) {
            s<K, V> sVar = this.f11280c;
            Kj.d<K, Lj.a<V>> dVar = ((Lj.c) obj).f11815c;
            return sVar.g(dVar.f11272a, c.f11286a);
        }
        if (map instanceof Lj.d) {
            return this.f11280c.g(((Lj.d) obj).f11823d.f11280c, d.f11287a);
        }
        if (c() != map.size()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (map.isEmpty()) {
            return true;
        }
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            if (!Mj.c.a(this, it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // Jj.a.InterfaceC0080a
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final Kj.d<K, V> build() {
        Kj.d<K, V> dVar = this.f11278a;
        if (dVar != null) {
            return dVar;
        }
        Kj.d<K, V> dVar2 = new Kj.d<>(this.f11280c, c());
        this.f11278a = dVar2;
        this.f11279b = new H1.n(2);
        return dVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        return (V) this.f11280c.h(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    public final void h(s<K, V> value) {
        kotlin.jvm.internal.l.g(value, "value");
        if (value != this.f11280c) {
            this.f11280c = value;
            this.f11278a = null;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return entrySet().hashCode();
    }

    public final void i(int i10) {
        this.f11283f = i10;
        this.f11282e++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V put(K k10, V v9) {
        this.f11281d = null;
        h(this.f11280c.m(k10 != null ? k10.hashCode() : 0, k10, v9, 0, this));
        return this.f11281d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map<? extends K, ? extends V> from) {
        kotlin.jvm.internal.l.g(from, "from");
        if (from.isEmpty()) {
            return;
        }
        Kj.d<K, V> dVarBuild = null;
        Kj.d<K, V> dVar = from instanceof Kj.d ? (Kj.d) from : null;
        if (dVar == null) {
            e eVar = from instanceof e ? (e) from : null;
            if (eVar != null) {
                dVarBuild = eVar.build();
            }
        } else {
            dVarBuild = dVar;
        }
        if (dVarBuild == null) {
            super.putAll(from);
            return;
        }
        Mj.a aVar = new Mj.a(0);
        int i10 = this.f11283f;
        s<K, V> sVar = this.f11280c;
        s<K, V> sVar2 = dVarBuild.f11272a;
        kotlin.jvm.internal.l.e(sVar2, "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        h(sVar.n(sVar2, 0, aVar, this));
        int i11 = (dVarBuild.f11273b + i10) - aVar.f12591a;
        if (i10 != i11) {
            i(i11);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        s<K, V> sVar = s.f11299e;
        this.f11281d = null;
        s<K, V> sVarO = this.f11280c.o(obj != null ? obj.hashCode() : 0, obj, 0, this);
        if (sVarO == null) {
            kotlin.jvm.internal.l.e(sVar, "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        } else {
            sVar = sVarO;
        }
        h(sVar);
        return this.f11281d;
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        s<K, V> sVar = s.f11299e;
        int iC = c();
        s<K, V> sVarP = this.f11280c.p(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (sVarP == null) {
            kotlin.jvm.internal.l.e(sVar, "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        } else {
            sVar = sVarP;
        }
        h(sVar);
        return iC != c();
    }
}
