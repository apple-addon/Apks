package Kj;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import p042bi.AbstractC3141e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d<K, V> extends AbstractC3141e<K, V> implements Jj.a<K, V> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f11271c = new d(s.f11299e, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s<K, V> f11272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11273b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.p<V, ?, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f11274a = new a(2);

        @Override // p308oi.p
        public final Boolean invoke(Object obj, Object obj2) {
            Lj.a b10 = (Lj.a) obj2;
            kotlin.jvm.internal.l.g(b10, "b");
            return Boolean.valueOf(kotlin.jvm.internal.l.c(obj, b10.f11808a));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.p<V, ?, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f11275a = new b(2);

        @Override // p308oi.p
        public final Boolean invoke(Object obj, Object obj2) {
            Lj.a b10 = (Lj.a) obj2;
            kotlin.jvm.internal.l.g(b10, "b");
            return Boolean.valueOf(kotlin.jvm.internal.l.c(obj, b10.f11808a));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.p<V, ?, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f11276a = new c(2);

        @Override // p308oi.p
        public final Boolean invoke(Object obj, Object obj2) {
            return Boolean.valueOf(kotlin.jvm.internal.l.c(obj, obj2));
        }
    }

    /* JADX INFO: renamed from: Kj.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0099d extends kotlin.jvm.internal.n implements p308oi.p<V, ?, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0099d f11277a = new C0099d(2);

        @Override // p308oi.p
        public final Boolean invoke(Object obj, Object obj2) {
            return Boolean.valueOf(kotlin.jvm.internal.l.c(obj, obj2));
        }
    }

    public d(s<K, V> node, int i10) {
        kotlin.jvm.internal.l.g(node, "node");
        this.f11272a = node;
        this.f11273b = i10;
    }

    @Override // p042bi.AbstractC3141e
    public final Set<Map.Entry<K, V>> b() {
        return new m(this);
    }

    @Override // p042bi.AbstractC3141e
    public final Set c() {
        return new o(this);
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return this.f11272a.d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // p042bi.AbstractC3141e
    public final int d() {
        return this.f11273b;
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
        boolean z10 = map instanceof Lj.c;
        s<K, V> sVar = this.f11272a;
        if (z10) {
            return sVar.g(((Lj.c) obj).f11815c.f11272a, a.f11274a);
        }
        if (map instanceof Lj.d) {
            return sVar.g(((Lj.d) obj).f11823d.f11280c, b.f11275a);
        }
        if (map instanceof d) {
            return sVar.g(((d) obj).f11272a, c.f11276a);
        }
        return map instanceof e ? sVar.g(((e) obj).f11280c, C0099d.f11277a) : super.equals(obj);
    }

    @Override // p042bi.AbstractC3141e
    public final Collection f() {
        return new q(this);
    }

    @Override // java.util.Map
    public final V get(Object obj) {
        return (V) this.f11272a.h(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // Jj.a
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final d<K, V> S(K k10, V v9) {
        s.a aVarV = this.f11272a.v(k10 != null ? k10.hashCode() : 0, 0, k10, v9);
        if (aVarV == null) {
            return this;
        }
        return new d<>(aVarV.f11304a, this.f11273b + aVarV.f11305b);
    }

    @Override // Jj.a
    public final Jj.a.InterfaceC0080a r() {
        return new e(this);
    }
}
