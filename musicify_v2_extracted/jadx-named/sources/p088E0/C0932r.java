package p088E0;

import bi.AbstractC10062a;
import java.util.Iterator;

/* JADX INFO: renamed from: E0.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0932r<K, V> extends AbstractC10062a<V> {

    /* JADX INFO: renamed from: a */
    public final C0918d<K, V> f3038a;

    public C0932r(C0918d<K, V> c0918d) {
        this.f3038a = c0918d;
    }

    @Override // bi.AbstractC10062a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f3038a.containsValue(obj);
    }

    @Override // bi.AbstractC10062a
    /* JADX INFO: renamed from: d */
    public final int mo822d() {
        return this.f3038a.mo1593d();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator<V> iterator() {
        C0934t<K, V> c0934t = this.f3038a.f3016a;
        AbstractC0935u[] abstractC0935uArr = new AbstractC0935u[8];
        for (int i10 = 0; i10 < 8; i10++) {
            abstractC0935uArr[i10] = new C0940z(0);
        }
        return new C0933s(c0934t, abstractC0935uArr);
    }
}
