package p232Kj;

import bi.AbstractC10071j;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p088E0.AbstractC0935u;

/* JADX INFO: renamed from: Kj.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3394m<K, V> extends AbstractC10071j<Map.Entry<? extends K, ? extends V>> {

    /* JADX INFO: renamed from: a */
    public final C3385d<K, V> f11422a;

    public C3394m(C3385d<K, V> map) {
        C19981l.m26525g(map, "map");
        this.f11422a = map;
    }

    @Override // bi.AbstractC10062a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry element = (Map.Entry) obj;
        C19981l.m26525g(element, "element");
        C3385d<K, V> map = this.f11422a;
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
        return this.f11422a.mo1593d();
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<Map.Entry<K, V>> iterator() {
        C3400s<K, V> node = this.f11422a.f11398a;
        C19981l.m26525g(node, "node");
        AbstractC0935u[] abstractC0935uArr = new AbstractC0935u[8];
        for (int i10 = 0; i10 < 8; i10++) {
            abstractC0935uArr[i10] = new C3401t(1);
        }
        return new C3395n(node, abstractC0935uArr);
    }
}
