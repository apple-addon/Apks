package p108F;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;
import kotlin.jvm.internal.C19981l;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: F.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1230y<K, V> implements Map<K, V>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public final AbstractC1194V<K, V> f3697a;

    /* JADX INFO: renamed from: b */
    public C1205d<K, V> f3698b;

    /* JADX INFO: renamed from: c */
    public C1220o<K, V> f3699c;

    /* JADX INFO: renamed from: d */
    public C1212g0<K, V> f3700d;

    public C1230y(AbstractC1194V<K, V> parent) {
        C19981l.m26525g(parent, "parent");
        this.f3697a = parent;
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final V compute(K k10, BiFunction<? super K, ? super V, ? extends V> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final V computeIfAbsent(K k10, Function<? super K, ? extends V> function) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final V computeIfPresent(K k10, BiFunction<? super K, ? super V, ? extends V> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return this.f3697a.m2070b(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return this.f3697a.m2071c(obj);
    }

    @Override // java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        C1205d<K, V> c1205d = this.f3698b;
        if (c1205d != null) {
            return c1205d;
        }
        C1205d<K, V> c1205d2 = new C1205d<>(this.f3697a);
        this.f3698b = c1205d2;
        return c1205d2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1230y.class != obj.getClass()) {
            return false;
        }
        return C19981l.m26521c(this.f3697a, ((C1230y) obj).f3697a);
    }

    @Override // java.util.Map
    public final V get(Object obj) {
        return this.f3697a.m2072d(obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return this.f3697a.hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f3697a.m2073e();
    }

    @Override // java.util.Map
    public final Set<K> keySet() {
        C1220o<K, V> c1220o = this.f3699c;
        if (c1220o != null) {
            return c1220o;
        }
        C1220o<K, V> c1220o2 = new C1220o<>(this.f3697a);
        this.f3699c = c1220o2;
        return c1220o2;
    }

    @Override // java.util.Map
    public final V merge(K k10, V v9, BiFunction<? super V, ? super V, ? extends V> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final V put(K k10, V v9) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final V putIfAbsent(K k10, V v9) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final V remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final V replace(K k10, V v9) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void replaceAll(BiFunction<? super K, ? super V, ? extends V> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final int size() {
        return this.f3697a.f3561e;
    }

    public final String toString() {
        return this.f3697a.toString();
    }

    @Override // java.util.Map
    public final Collection<V> values() {
        C1212g0<K, V> c1212g0 = this.f3700d;
        if (c1212g0 != null) {
            return c1212g0;
        }
        C1212g0<K, V> c1212g1 = new C1212g0<>(this.f3697a);
        this.f3700d = c1212g1;
        return c1212g1;
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean replace(K k10, V v9, V v10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
