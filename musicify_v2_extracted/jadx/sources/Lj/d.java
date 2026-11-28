package Lj;

import Kj.s;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p042bi.AbstractC3144h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d<K, V> extends AbstractC3144h<K, V> implements Jj.a.InterfaceC0080a<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Lj.c<K, V> f11820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f11821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f11822c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Kj.e<K, Lj.a<V>> f11823d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.p<Lj.a<V>, ?, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f11824a = new a(2);

        @Override // p308oi.p
        public final Boolean invoke(Object obj, Object obj2) {
            Lj.a a10 = (Lj.a) obj;
            Lj.a b10 = (Lj.a) obj2;
            kotlin.jvm.internal.l.g(a10, "a");
            kotlin.jvm.internal.l.g(b10, "b");
            return Boolean.valueOf(kotlin.jvm.internal.l.c(a10.f11808a, b10.f11808a));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.p<Lj.a<V>, ?, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f11825a = new b(2);

        @Override // p308oi.p
        public final Boolean invoke(Object obj, Object obj2) {
            Lj.a a10 = (Lj.a) obj;
            Lj.a b10 = (Lj.a) obj2;
            kotlin.jvm.internal.l.g(a10, "a");
            kotlin.jvm.internal.l.g(b10, "b");
            return Boolean.valueOf(kotlin.jvm.internal.l.c(a10.f11808a, b10.f11808a));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.p<Lj.a<V>, ?, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f11826a = new c(2);

        @Override // p308oi.p
        public final Boolean invoke(Object obj, Object obj2) {
            Lj.a a10 = (Lj.a) obj;
            kotlin.jvm.internal.l.g(a10, "a");
            return Boolean.valueOf(kotlin.jvm.internal.l.c(a10.f11808a, obj2));
        }
    }

    /* JADX INFO: renamed from: Lj.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0108d extends kotlin.jvm.internal.n implements p308oi.p<Lj.a<V>, ?, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0108d f11827a = new C0108d(2);

        @Override // p308oi.p
        public final Boolean invoke(Object obj, Object obj2) {
            Lj.a a10 = (Lj.a) obj;
            kotlin.jvm.internal.l.g(a10, "a");
            return Boolean.valueOf(kotlin.jvm.internal.l.c(a10.f11808a, obj2));
        }
    }

    public d(Lj.c<K, V> map) {
        kotlin.jvm.internal.l.g(map, "map");
        this.f11820a = map;
        this.f11821b = map.f11813a;
        this.f11822c = map.f11814b;
        Kj.d<K, Lj.a<V>> dVar = map.f11815c;
        dVar.getClass();
        this.f11823d = new Kj.e<>(dVar);
    }

    @Override // p042bi.AbstractC3144h
    public final Set<Map.Entry<K, V>> a() {
        return new e(this);
    }

    @Override // p042bi.AbstractC3144h
    public final Set<K> b() {
        return new g(this);
    }

    @Override // Jj.a.InterfaceC0080a
    public final Jj.a<K, V> build() {
        Lj.c<K, V> cVar = this.f11820a;
        Kj.e<K, Lj.a<V>> eVar = this.f11823d;
        if (cVar != null) {
            Kj.d<K, Lj.a<V>> dVar = eVar.f11278a;
            return cVar;
        }
        Kj.d<K, Lj.a<V>> dVar2 = eVar.f11278a;
        Lj.c<K, V> cVar2 = new Lj.c<>(this.f11821b, this.f11822c, eVar.build());
        this.f11820a = cVar2;
        return cVar2;
    }

    @Override // p042bi.AbstractC3144h
    public final int c() {
        return this.f11823d.size();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        Kj.e<K, Lj.a<V>> eVar = this.f11823d;
        if (!eVar.isEmpty()) {
            this.f11820a = null;
        }
        eVar.clear();
        Mj.b bVar = Mj.b.f12592a;
        this.f11821b = bVar;
        this.f11822c = bVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return this.f11823d.containsKey(obj);
    }

    @Override // p042bi.AbstractC3144h
    public final Collection<V> d() {
        return new j(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Kj.e<K, Lj.a<V>> eVar = this.f11823d;
        Map map = (Map) obj;
        if (eVar.size() != map.size()) {
            return false;
        }
        if (map instanceof Lj.c) {
            s<K, Lj.a<V>> sVar = eVar.f11280c;
            Kj.d<K, Lj.a<V>> dVar = ((Lj.c) obj).f11815c;
            return sVar.g(dVar.f11272a, a.f11824a);
        }
        if (map instanceof d) {
            return eVar.f11280c.g(((d) obj).f11823d.f11280c, b.f11825a);
        }
        if (map instanceof Kj.d) {
            return eVar.f11280c.g(((Kj.d) obj).f11272a, c.f11826a);
        }
        if (map instanceof Kj.e) {
            return eVar.f11280c.g(((Kj.e) obj).f11280c, C0108d.f11827a);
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

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        Lj.a<V> aVar = this.f11823d.get(obj);
        if (aVar != null) {
            return aVar.f11808a;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return entrySet().hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V put(K k10, V v9) {
        Kj.e<K, Lj.a<V>> eVar = this.f11823d;
        Lj.a<V> aVar = eVar.get(k10);
        if (aVar != null) {
            V v10 = aVar.f11808a;
            if (v10 == v9) {
                return v9;
            }
            this.f11820a = null;
            eVar.put(k10, new Lj.a<>(v9, aVar.f11809b, aVar.f11810c));
            return v10;
        }
        this.f11820a = null;
        if (isEmpty()) {
            this.f11821b = k10;
            this.f11822c = k10;
            eVar.put(k10, new Lj.a<>(v9));
            return null;
        }
        Object obj = this.f11822c;
        Lj.a<V> aVar2 = eVar.get(obj);
        kotlin.jvm.internal.l.d(aVar2);
        Lj.a<V> aVar3 = aVar2;
        eVar.put((K) obj, new Lj.a<>(aVar3.f11808a, aVar3.f11809b, k10));
        eVar.put(k10, new Lj.a<>(v9, obj));
        this.f11822c = k10;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        Kj.e<K, Lj.a<V>> eVar = this.f11823d;
        Lj.a<V> aVarRemove = eVar.remove(obj);
        if (aVarRemove == null) {
            return null;
        }
        this.f11820a = null;
        Mj.b bVar = Mj.b.f12592a;
        Object obj2 = aVarRemove.f11810c;
        Object obj3 = aVarRemove.f11809b;
        if (obj3 != bVar) {
            Lj.a<V> aVar = eVar.get(obj3);
            kotlin.jvm.internal.l.d(aVar);
            Lj.a<V> aVar2 = aVar;
            eVar.put((K) obj3, new Lj.a<>(aVar2.f11808a, aVar2.f11809b, obj2));
        } else {
            this.f11821b = obj2;
        }
        if (obj2 != bVar) {
            Lj.a<V> aVar3 = eVar.get(obj2);
            kotlin.jvm.internal.l.d(aVar3);
            Lj.a<V> aVar4 = aVar3;
            eVar.put((K) obj2, new Lj.a<>(aVar4.f11808a, obj3, aVar4.f11810c));
        } else {
            this.f11822c = obj3;
        }
        return aVarRemove.f11808a;
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        Lj.a<V> aVar = this.f11823d.get(obj);
        if (aVar == null || !kotlin.jvm.internal.l.c(aVar.f11808a, obj2)) {
            return false;
        }
        remove(obj);
        return true;
    }
}
