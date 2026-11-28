package p088E0;

import bi.AbstractC10071j;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: E0.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0928n<K, V> extends AbstractC10071j<Map.Entry<? extends K, ? extends V>> {

    /* JADX INFO: renamed from: a */
    public final C0918d<K, V> f3036a;

    public C0928n(C0918d<K, V> c0918d) {
        this.f3036a = c0918d;
    }

    @Override // bi.AbstractC10062a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        Map.Entry entry;
        if ((obj instanceof Map.Entry) && (entry = (Map.Entry) obj) != null) {
            Object key = entry.getKey();
            C0918d<K, V> c0918d = this.f3036a;
            V v9 = c0918d.get(key);
            if (v9 != null) {
                return v9.equals(entry.getValue());
            }
            if (entry.getValue() == null && c0918d.containsKey(entry.getKey())) {
                return true;
            }
        }
        return false;
    }

    @Override // bi.AbstractC10062a
    /* JADX INFO: renamed from: d */
    public final int mo822d() {
        return this.f3036a.mo1593d();
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<Map.Entry<K, V>> iterator() {
        C0934t<K, V> c0934t = this.f3036a.f3016a;
        AbstractC0935u[] abstractC0935uArr = new AbstractC0935u[8];
        for (int i10 = 0; i10 < 8; i10++) {
            abstractC0935uArr[i10] = new C0936v(0);
        }
        return new C0929o(c0934t, abstractC0935uArr);
    }
}
