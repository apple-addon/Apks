package Lj;

import D7.u;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import p042bi.AbstractC3141e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c<K, V> extends AbstractC3141e<K, V> implements Jj.a<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f11813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f11814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Kj.d<K, Lj.a<V>> f11815c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.p<Lj.a<V>, ?, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f11816a = new a(2);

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
        public static final b f11817a = new b(2);

        @Override // p308oi.p
        public final Boolean invoke(Object obj, Object obj2) {
            Lj.a a10 = (Lj.a) obj;
            Lj.a b10 = (Lj.a) obj2;
            kotlin.jvm.internal.l.g(a10, "a");
            kotlin.jvm.internal.l.g(b10, "b");
            return Boolean.valueOf(kotlin.jvm.internal.l.c(a10.f11808a, b10.f11808a));
        }
    }

    /* JADX INFO: renamed from: Lj.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0107c extends kotlin.jvm.internal.n implements p308oi.p<Lj.a<V>, ?, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0107c f11818a = new C0107c(2);

        @Override // p308oi.p
        public final Boolean invoke(Object obj, Object obj2) {
            Lj.a a10 = (Lj.a) obj;
            kotlin.jvm.internal.l.g(a10, "a");
            return Boolean.valueOf(kotlin.jvm.internal.l.c(a10.f11808a, obj2));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.p<Lj.a<V>, ?, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f11819a = new d(2);

        @Override // p308oi.p
        public final Boolean invoke(Object obj, Object obj2) {
            Lj.a a10 = (Lj.a) obj;
            kotlin.jvm.internal.l.g(a10, "a");
            return Boolean.valueOf(kotlin.jvm.internal.l.c(a10.f11808a, obj2));
        }
    }

    static {
        kotlin.jvm.internal.l.e(Kj.d.f11271c, "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap<K of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf, V of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf>");
    }

    public c(Object obj, Object obj2, Kj.d<K, Lj.a<V>> dVar) {
        this.f11813a = obj;
        this.f11814b = obj2;
        this.f11815c = dVar;
    }

    @Override // Jj.a
    public final Jj.a S(String str, u.a aVar) {
        boolean zIsEmpty = isEmpty();
        Kj.d<K, Lj.a<V>> dVar = this.f11815c;
        if (zIsEmpty) {
            return new c(str, str, dVar.S((K) str, new Lj.a<>(aVar)));
        }
        Lj.a<V> aVar2 = dVar.get(str);
        Object obj = this.f11814b;
        Object obj2 = this.f11813a;
        if (aVar2 != null) {
            return aVar2.f11808a == aVar ? this : new c(obj2, obj, dVar.S((K) str, new Lj.a<>(aVar, aVar2.f11809b, aVar2.f11810c)));
        }
        Lj.a<V> aVar3 = dVar.get(obj);
        kotlin.jvm.internal.l.d(aVar3);
        Lj.a<V> aVar4 = aVar3;
        return new c(obj2, str, dVar.S((K) obj, new Lj.a<>(aVar4.f11808a, aVar4.f11809b, str)).S(str, new Lj.a<>(aVar, obj)));
    }

    @Override // p042bi.AbstractC3141e
    public final Set<Map.Entry<K, V>> b() {
        return new l(this);
    }

    @Override // p042bi.AbstractC3141e
    public final Set c() {
        return new n(this);
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return this.f11815c.containsKey(obj);
    }

    @Override // p042bi.AbstractC3141e
    public final int d() {
        return this.f11815c.size();
    }

    @Override // p042bi.AbstractC3141e, java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (d() != map.size()) {
            return false;
        }
        boolean z10 = map instanceof c;
        Kj.d<K, Lj.a<V>> dVar = this.f11815c;
        if (z10) {
            return dVar.f11272a.g(((c) obj).f11815c.f11272a, a.f11816a);
        }
        if (map instanceof Lj.d) {
            return dVar.f11272a.g(((Lj.d) obj).f11823d.f11280c, b.f11817a);
        }
        if (map instanceof Kj.d) {
            return dVar.f11272a.g(((Kj.d) obj).f11272a, C0107c.f11818a);
        }
        return map instanceof Kj.e ? dVar.f11272a.g(((Kj.e) obj).f11280c, d.f11819a) : super.equals(obj);
    }

    @Override // p042bi.AbstractC3141e
    public final Collection f() {
        return new q(this);
    }

    @Override // java.util.Map
    public final V get(Object obj) {
        Lj.a<V> aVar = this.f11815c.get(obj);
        if (aVar != null) {
            return aVar.f11808a;
        }
        return null;
    }

    @Override // Jj.a
    public final Jj.a.InterfaceC0080a<K, V> r() {
        return new Lj.d(this);
    }
}
