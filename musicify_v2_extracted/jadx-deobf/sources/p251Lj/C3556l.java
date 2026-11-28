package p251Lj;

import bi.AbstractC10071j;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: Lj.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3556l<K, V> extends AbstractC10071j<Map.Entry<? extends K, ? extends V>> {

    /* JADX INFO: renamed from: a */
    public final C3547c<K, V> f11979a;

    public C3556l(C3547c<K, V> map) {
        C19981l.m26525g(map, "map");
        this.f11979a = map;
    }

    @Override // bi.AbstractC10062a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry element = (Map.Entry) obj;
        C19981l.m26525g(element, "element");
        C3547c<K, V> map = this.f11979a;
        C19981l.m26525g(map, "map");
        V v9 = map.get(element.getKey());
        if (v9 != null) {
            return v9.equals(element.getValue());
        }
        return element.getValue() == null && map.containsKey(element.getKey());
    }

    @Override // bi.AbstractC10062a
    /* JADX INFO: renamed from: d */
    public final int mo822d() {
        return this.f11979a.mo1593d();
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<Map.Entry<K, V>> iterator() {
        return new C3557m(this.f11979a);
    }
}
