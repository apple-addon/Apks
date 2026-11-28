package Lj;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e<K, V> extends Kj.a<Map.Entry<K, V>, K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d<K, V> f11828a;

    public e(d<K, V> builder) {
        kotlin.jvm.internal.l.g(builder, "builder");
        this.f11828a = builder;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        Map.Entry element = (Map.Entry) obj;
        kotlin.jvm.internal.l.g(element, "element");
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f11828a.clear();
    }

    @Override // p042bi.AbstractC3145i
    public final int d() {
        return this.f11828a.c();
    }

    @Override // Kj.a
    public final boolean e(Map.Entry<? extends K, ? extends V> element) {
        kotlin.jvm.internal.l.g(element, "element");
        d<K, V> map = this.f11828a;
        kotlin.jvm.internal.l.g(map, "map");
        V v9 = map.get(element.getKey());
        if (v9 != null) {
            return v9.equals(element.getValue());
        }
        return element.getValue() == null && map.containsKey(element.getKey());
    }

    @Override // Kj.a
    public final boolean f(Map.Entry<? extends K, ? extends V> element) {
        kotlin.jvm.internal.l.g(element, "element");
        return this.f11828a.remove(element.getKey(), element.getValue());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<Map.Entry<K, V>> iterator() {
        return new f(this.f11828a);
    }
}
