package F;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;

/* JADX INFO: renamed from: F.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1116y<K, V> implements Map<K, V>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final V<K, V> f3687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C1096d<K, V> f3688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C1107o<K, V> f3689c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public g0<K, V> f3690d;

    public C1116y(V<K, V> parent) {
        kotlin.jvm.internal.l.g(parent, "parent");
        this.f3687a = parent;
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
        return this.f3687a.b(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return this.f3687a.c(obj);
    }

    @Override // java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        C1096d<K, V> c1096d = this.f3688b;
        if (c1096d != null) {
            return c1096d;
        }
        C1096d<K, V> c1096d2 = new C1096d<>(this.f3687a);
        this.f3688b = c1096d2;
        return c1096d2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1116y.class != obj.getClass()) {
            return false;
        }
        return kotlin.jvm.internal.l.c(this.f3687a, ((C1116y) obj).f3687a);
    }

    @Override // java.util.Map
    public final V get(Object obj) {
        return this.f3687a.d(obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return this.f3687a.hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f3687a.e();
    }

    @Override // java.util.Map
    public final Set<K> keySet() {
        C1107o<K, V> c1107o = this.f3689c;
        if (c1107o != null) {
            return c1107o;
        }
        C1107o<K, V> c1107o2 = new C1107o<>(this.f3687a);
        this.f3689c = c1107o2;
        return c1107o2;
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
        return this.f3687a.f3551e;
    }

    public final String toString() {
        return this.f3687a.toString();
    }

    @Override // java.util.Map
    public final Collection<V> values() {
        g0<K, V> g0Var = this.f3690d;
        if (g0Var != null) {
            return g0Var;
        }
        g0<K, V> g0Var2 = new g0<>(this.f3687a);
        this.f3690d = g0Var2;
        return g0Var2;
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
