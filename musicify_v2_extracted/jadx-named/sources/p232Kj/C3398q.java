package p232Kj;

import bi.AbstractC10062a;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import p088E0.AbstractC0935u;

/* JADX INFO: renamed from: Kj.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3398q<K, V> extends AbstractC10062a<V> {

    /* JADX INFO: renamed from: a */
    public final C3385d<K, V> f11424a;

    public C3398q(C3385d<K, V> map) {
        C19981l.m26525g(map, "map");
        this.f11424a = map;
    }

    @Override // bi.AbstractC10062a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f11424a.containsValue(obj);
    }

    @Override // bi.AbstractC10062a
    /* JADX INFO: renamed from: d */
    public final int mo822d() {
        return this.f11424a.mo1593d();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator<V> iterator() {
        C3400s<K, V> node = this.f11424a.f11398a;
        C19981l.m26525g(node, "node");
        AbstractC0935u[] abstractC0935uArr = new AbstractC0935u[8];
        for (int i10 = 0; i10 < 8; i10++) {
            abstractC0935uArr[i10] = new C3404w(1);
        }
        return new C3399r(node, abstractC0935uArr);
    }
}
