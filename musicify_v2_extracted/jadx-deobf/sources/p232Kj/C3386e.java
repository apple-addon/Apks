package p232Kj;

import bi.AbstractC10069h;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p152H1.C1878n;
import p211Jj.InterfaceC2940a;
import p251Lj.C3545a;
import p251Lj.C3547c;
import p251Lj.C3548d;
import p272Mj.C3768a;
import p272Mj.C3770c;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Kj.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3386e<K, V> extends AbstractC10069h<K, V> implements InterfaceC2940a.a<K, V> {

    /* JADX INFO: renamed from: a */
    public C3385d<K, V> f11404a;

    /* JADX INFO: renamed from: b */
    public C1878n f11405b;

    /* JADX INFO: renamed from: c */
    public C3400s<K, V> f11406c;

    /* JADX INFO: renamed from: d */
    public V f11407d;

    /* JADX INFO: renamed from: e */
    public int f11408e;

    /* JADX INFO: renamed from: f */
    public int f11409f;

    /* JADX INFO: renamed from: Kj.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21237p<V, ?, Boolean> {

        /* JADX INFO: renamed from: a */
        public static final a f11410a = new a(2);

        @Override // p803oi.InterfaceC21237p
        public final Boolean invoke(Object obj, Object obj2) {
            return Boolean.valueOf(C19981l.m26521c(obj, obj2));
        }
    }

    /* JADX INFO: renamed from: Kj.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19983n implements InterfaceC21237p<V, ?, Boolean> {

        /* JADX INFO: renamed from: a */
        public static final b f11411a = new b(2);

        @Override // p803oi.InterfaceC21237p
        public final Boolean invoke(Object obj, Object obj2) {
            return Boolean.valueOf(C19981l.m26521c(obj, obj2));
        }
    }

    /* JADX INFO: renamed from: Kj.e$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC19983n implements InterfaceC21237p<V, ?, Boolean> {

        /* JADX INFO: renamed from: a */
        public static final c f11412a = new c(2);

        @Override // p803oi.InterfaceC21237p
        public final Boolean invoke(Object obj, Object obj2) {
            C3545a b10 = (C3545a) obj2;
            C19981l.m26525g(b10, "b");
            return Boolean.valueOf(C19981l.m26521c(obj, b10.f11947a));
        }
    }

    /* JADX INFO: renamed from: Kj.e$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC19983n implements InterfaceC21237p<V, ?, Boolean> {

        /* JADX INFO: renamed from: a */
        public static final d f11413a = new d(2);

        @Override // p803oi.InterfaceC21237p
        public final Boolean invoke(Object obj, Object obj2) {
            C3545a b10 = (C3545a) obj2;
            C19981l.m26525g(b10, "b");
            return Boolean.valueOf(C19981l.m26521c(obj, b10.f11947a));
        }
    }

    public C3386e(C3385d<K, V> map) {
        C19981l.m26525g(map, "map");
        this.f11404a = map;
        this.f11405b = new C1878n(2);
        this.f11406c = map.f11398a;
        this.f11409f = map.mo1593d();
    }

    @Override // bi.AbstractC10069h
    /* JADX INFO: renamed from: a */
    public final Set<Map.Entry<K, V>> mo1600a() {
        return new C3388g(this);
    }

    @Override // bi.AbstractC10069h
    /* JADX INFO: renamed from: b */
    public final Set<K> mo1601b() {
        return new C3390i(this);
    }

    @Override // bi.AbstractC10069h
    /* JADX INFO: renamed from: c */
    public final int mo1602c() {
        return this.f11409f;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        C3400s<K, V> c3400s = C3400s.f11425e;
        C19981l.m26523e(c3400s, "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        m5271h(c3400s);
        m5272i(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return this.f11406c.m5278d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // bi.AbstractC10069h
    /* JADX INFO: renamed from: d */
    public final Collection<V> mo1603d() {
        return new C3392k(this);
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
        if (this.f11409f != map.size()) {
            return false;
        }
        if (map instanceof C3385d) {
            return this.f11406c.m5281g(((C3385d) obj).f11398a, a.f11410a);
        }
        if (map instanceof C3386e) {
            return this.f11406c.m5281g(((C3386e) obj).f11406c, b.f11411a);
        }
        if (map instanceof C3547c) {
            C3400s<K, V> c3400s = this.f11406c;
            C3385d<K, C3545a<V>> c3385d = ((C3547c) obj).f11954c;
            return c3400s.m5281g(c3385d.f11398a, c.f11412a);
        }
        if (map instanceof C3548d) {
            return this.f11406c.m5281g(((C3548d) obj).f11962d.f11406c, d.f11413a);
        }
        if (mo1602c() != map.size()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (map.isEmpty()) {
            return true;
        }
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            if (!C3770c.m5763a(this, it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // p211Jj.InterfaceC2940a.a
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final C3385d<K, V> build() {
        C3385d<K, V> c3385d = this.f11404a;
        if (c3385d != null) {
            return c3385d;
        }
        C3385d<K, V> c3385d2 = new C3385d<>(this.f11406c, mo1602c());
        this.f11404a = c3385d2;
        this.f11405b = new C1878n(2);
        return c3385d2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        return (V) this.f11406c.m5282h(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    /* JADX INFO: renamed from: h */
    public final void m5271h(C3400s<K, V> value) {
        C19981l.m26525g(value, "value");
        if (value != this.f11406c) {
            this.f11406c = value;
            this.f11404a = null;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return entrySet().hashCode();
    }

    /* JADX INFO: renamed from: i */
    public final void m5272i(int i10) {
        this.f11409f = i10;
        this.f11408e++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V put(K k10, V v9) {
        this.f11407d = null;
        m5271h(this.f11406c.m5286m(k10 != null ? k10.hashCode() : 0, k10, v9, 0, this));
        return this.f11407d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map<? extends K, ? extends V> from) {
        C19981l.m26525g(from, "from");
        if (from.isEmpty()) {
            return;
        }
        C3385d<K, V> c3385dBuild = null;
        C3385d<K, V> c3385d = from instanceof C3385d ? (C3385d) from : null;
        if (c3385d == null) {
            C3386e c3386e = from instanceof C3386e ? (C3386e) from : null;
            if (c3386e != null) {
                c3385dBuild = c3386e.build();
            }
        } else {
            c3385dBuild = c3385d;
        }
        if (c3385dBuild == null) {
            super.putAll(from);
            return;
        }
        C3768a c3768a = new C3768a(0);
        int i10 = this.f11409f;
        C3400s<K, V> c3400s = this.f11406c;
        C3400s<K, V> c3400s2 = c3385dBuild.f11398a;
        C19981l.m26523e(c3400s2, "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        m5271h(c3400s.m5287n(c3400s2, 0, c3768a, this));
        int i11 = (c3385dBuild.f11399b + i10) - c3768a.f12744a;
        if (i10 != i11) {
            m5272i(i11);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        C3400s<K, V> c3400s = C3400s.f11425e;
        this.f11407d = null;
        C3400s<K, V> c3400sM5288o = this.f11406c.m5288o(obj != null ? obj.hashCode() : 0, obj, 0, this);
        if (c3400sM5288o == null) {
            C19981l.m26523e(c3400s, "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        } else {
            c3400s = c3400sM5288o;
        }
        m5271h(c3400s);
        return this.f11407d;
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        C3400s<K, V> c3400s = C3400s.f11425e;
        int iMo1602c = mo1602c();
        C3400s<K, V> c3400sM5289p = this.f11406c.m5289p(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (c3400sM5289p == null) {
            C19981l.m26523e(c3400s, "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        } else {
            c3400s = c3400sM5289p;
        }
        m5271h(c3400s);
        return iMo1602c != mo1602c();
    }
}
