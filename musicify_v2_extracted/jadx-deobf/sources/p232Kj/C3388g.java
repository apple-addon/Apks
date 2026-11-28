package p232Kj;

import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: Kj.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3388g<K, V> extends AbstractC3382a<Map.Entry<K, V>, K, V> {

    /* JADX INFO: renamed from: a */
    public final C3386e<K, V> f11418a;

    public C3388g(C3386e<K, V> builder) {
        C19981l.m26525g(builder, "builder");
        this.f11418a = builder;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        Map.Entry element = (Map.Entry) obj;
        C19981l.m26525g(element, "element");
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f11418a.clear();
    }

    @Override // bi.AbstractC10070i
    /* JADX INFO: renamed from: d */
    public final int mo1568d() {
        return this.f11418a.mo1602c();
    }

    @Override // p232Kj.AbstractC3382a
    /* JADX INFO: renamed from: e */
    public final boolean mo5267e(Map.Entry<? extends K, ? extends V> element) {
        C19981l.m26525g(element, "element");
        C3386e<K, V> map = this.f11418a;
        C19981l.m26525g(map, "map");
        V v9 = map.get(element.getKey());
        if (v9 != null) {
            return v9.equals(element.getValue());
        }
        return element.getValue() == null && map.containsKey(element.getKey());
    }

    @Override // p232Kj.AbstractC3382a
    /* JADX INFO: renamed from: f */
    public final boolean mo5268f(Map.Entry<? extends K, ? extends V> element) {
        C19981l.m26525g(element, "element");
        return this.f11418a.remove(element.getKey(), element.getValue());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<Map.Entry<K, V>> iterator() {
        return new C3389h(this.f11418a);
    }
}
