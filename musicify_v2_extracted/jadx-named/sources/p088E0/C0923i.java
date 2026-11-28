package p088E0;

import java.util.Iterator;
import java.util.Map;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: E0.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0923i<K, V> implements Iterator<Map.Entry<K, V>>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public final C0921g<K, V, Map.Entry<K, V>> f3033a;

    public C0923i(C0920f<K, V> c0920f) {
        AbstractC0935u[] abstractC0935uArr = new AbstractC0935u[8];
        for (int i10 = 0; i10 < 8; i10++) {
            abstractC0935uArr[i10] = new C0939y(this);
        }
        this.f3033a = new C0921g<>(c0920f, abstractC0935uArr);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f3033a.f3020c;
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.f3033a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f3033a.remove();
    }
}
