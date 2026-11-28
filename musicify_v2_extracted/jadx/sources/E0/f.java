package E0;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import p042bi.AbstractC3144h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class f<K, V> extends AbstractC3144h<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d<K, V> f3019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Bh.b f3020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public t<K, V> f3021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public V f3022d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3023e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3024f;

    public f() {
        throw null;
    }

    @Override // p042bi.AbstractC3144h
    public final Set<Map.Entry<K, V>> a() {
        return new h(this);
    }

    @Override // p042bi.AbstractC3144h
    public final Set<K> b() {
        return new j(this);
    }

    @Override // p042bi.AbstractC3144h
    public final int c() {
        return this.f3024f;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.f3021c = t.f3036e;
        h(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return this.f3021c.d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // p042bi.AbstractC3144h
    public final Collection<V> d() {
        return new l(this);
    }

    public d<K, V> f() {
        t<K, V> tVar = this.f3021c;
        d<K, V> dVar = this.f3019a;
        if (tVar != dVar.f3013a) {
            this.f3020b = new Bh.b(1);
            dVar = new d<>(this.f3021c, c());
        }
        this.f3019a = dVar;
        return dVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        return (V) this.f3021c.g(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    public final void h(int i10) {
        this.f3024f = i10;
        this.f3023e++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V put(K k10, V v9) {
        this.f3022d = null;
        this.f3021c = this.f3021c.l(k10 != null ? k10.hashCode() : 0, k10, v9, 0, this);
        return this.f3022d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map<? extends K, ? extends V> map) {
        d<K, V> dVarF = null;
        d<K, V> dVar = map instanceof d ? (d) map : null;
        if (dVar == null) {
            f fVar = map instanceof f ? (f) map : null;
            if (fVar != null) {
                dVarF = fVar.f();
            }
        } else {
            dVarF = dVar;
        }
        if (dVarF == null) {
            super.putAll(map);
            return;
        }
        G0.a aVar = new G0.a(0);
        int i10 = this.f3024f;
        t<K, V> tVar = this.f3021c;
        t<K, V> tVar2 = dVarF.f3013a;
        kotlin.jvm.internal.l.e(tVar2, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        this.f3021c = tVar.m(tVar2, 0, aVar, this);
        int i11 = (dVarF.f3014b + i10) - aVar.f4530a;
        if (i10 != i11) {
            h(i11);
        }
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int iC = c();
        t<K, V> tVarO = this.f3021c.o(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (tVarO == null) {
            tVarO = t.f3036e;
        }
        this.f3021c = tVarO;
        return iC != c();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        this.f3022d = null;
        t<K, V> tVarN = this.f3021c.n(obj != null ? obj.hashCode() : 0, obj, 0, this);
        if (tVarN == null) {
            tVarN = t.f3036e;
        }
        this.f3021c = tVarN;
        return this.f3022d;
    }
}
