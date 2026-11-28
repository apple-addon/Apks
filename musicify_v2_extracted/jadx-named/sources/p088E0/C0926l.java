package p088E0;

import bi.AbstractC10067f;
import java.util.Iterator;

/* JADX INFO: renamed from: E0.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0926l<K, V> extends AbstractC10067f<V> {

    /* JADX INFO: renamed from: a */
    public final C0920f<K, V> f3035a;

    public C0926l(C0920f<K, V> c0920f) {
        this.f3035a = c0920f;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(V v9) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f3035a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f3035a.containsValue(obj);
    }

    @Override // bi.AbstractC10067f
    /* JADX INFO: renamed from: d */
    public final int mo1607d() {
        return this.f3035a.mo1602c();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<V> iterator() {
        AbstractC0935u[] abstractC0935uArr = new AbstractC0935u[8];
        for (int i10 = 0; i10 < 8; i10++) {
            abstractC0935uArr[i10] = new C0940z(0);
        }
        return new C0927m(this.f3035a, abstractC0935uArr);
    }
}
