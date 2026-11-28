package p088E0;

import bi.AbstractC10071j;
import java.util.Iterator;

/* JADX INFO: renamed from: E0.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0930p<K, V> extends AbstractC10071j<K> {

    /* JADX INFO: renamed from: a */
    public final C0918d<K, V> f3037a;

    public C0930p(C0918d<K, V> c0918d) {
        this.f3037a = c0918d;
    }

    @Override // bi.AbstractC10062a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f3037a.containsKey(obj);
    }

    @Override // bi.AbstractC10062a
    /* JADX INFO: renamed from: d */
    public final int mo822d() {
        return this.f3037a.mo1593d();
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<K> iterator() {
        C0934t<K, V> c0934t = this.f3037a.f3016a;
        AbstractC0935u[] abstractC0935uArr = new AbstractC0935u[8];
        for (int i10 = 0; i10 < 8; i10++) {
            abstractC0935uArr[i10] = new C0937w(0);
        }
        return new C0931q(c0934t, abstractC0935uArr);
    }
}
