package E0;

import java.util.Iterator;
import java.util.Map;
import p042bi.AbstractC3146j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n<K, V> extends AbstractC3146j<Map.Entry<? extends K, ? extends V>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d<K, V> f3033a;

    public n(d<K, V> dVar) {
        this.f3033a = dVar;
    }

    @Override // p042bi.AbstractC3137a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        Map.Entry entry;
        if ((obj instanceof Map.Entry) && (entry = (Map.Entry) obj) != null) {
            Object key = entry.getKey();
            d<K, V> dVar = this.f3033a;
            V v9 = dVar.get(key);
            if (v9 != null) {
                return v9.equals(entry.getValue());
            }
            if (entry.getValue() == null && dVar.containsKey(entry.getKey())) {
                return true;
            }
        }
        return false;
    }

    @Override // p042bi.AbstractC3137a
    public final int d() {
        return this.f3033a.d();
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<Map.Entry<K, V>> iterator() {
        t<K, V> tVar = this.f3033a.f3013a;
        u[] uVarArr = new u[8];
        for (int i10 = 0; i10 < 8; i10++) {
            uVarArr[i10] = new v(0);
        }
        return new o(tVar, uVarArr);
    }
}
