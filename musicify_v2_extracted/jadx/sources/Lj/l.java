package Lj;

import java.util.Iterator;
import java.util.Map;
import p042bi.AbstractC3146j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l<K, V> extends AbstractC3146j<Map.Entry<? extends K, ? extends V>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c<K, V> f11840a;

    public l(c<K, V> map) {
        kotlin.jvm.internal.l.g(map, "map");
        this.f11840a = map;
    }

    @Override // p042bi.AbstractC3137a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry element = (Map.Entry) obj;
        kotlin.jvm.internal.l.g(element, "element");
        c<K, V> map = this.f11840a;
        kotlin.jvm.internal.l.g(map, "map");
        V v9 = map.get(element.getKey());
        if (v9 != null) {
            return v9.equals(element.getValue());
        }
        return element.getValue() == null && map.containsKey(element.getKey());
    }

    @Override // p042bi.AbstractC3137a
    public final int d() {
        return this.f11840a.d();
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<Map.Entry<K, V>> iterator() {
        return new m(this.f11840a);
    }
}
