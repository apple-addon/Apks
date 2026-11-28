package p232Kj;

import bi.AbstractC10067f;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import p088E0.AbstractC0935u;

/* JADX INFO: renamed from: Kj.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3392k<K, V> extends AbstractC10067f<V> {

    /* JADX INFO: renamed from: a */
    public final C3386e<K, V> f11421a;

    public C3392k(C3386e<K, V> builder) {
        C19981l.m26525g(builder, "builder");
        this.f11421a = builder;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(V v9) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f11421a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f11421a.containsValue(obj);
    }

    @Override // bi.AbstractC10067f
    /* JADX INFO: renamed from: d */
    public final int mo1607d() {
        return this.f11421a.mo1602c();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<V> iterator() {
        C3386e<K, V> builder = this.f11421a;
        C19981l.m26525g(builder, "builder");
        AbstractC0935u[] abstractC0935uArr = new AbstractC0935u[8];
        for (int i10 = 0; i10 < 8; i10++) {
            abstractC0935uArr[i10] = new C3404w(1);
        }
        return new C3393l(builder, abstractC0935uArr);
    }
}
