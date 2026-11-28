package p232Kj;

import bi.AbstractC10071j;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import p088E0.AbstractC0935u;

/* JADX INFO: renamed from: Kj.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3396o<K, V> extends AbstractC10071j<K> {

    /* JADX INFO: renamed from: a */
    public final C3385d<K, V> f11423a;

    public C3396o(C3385d<K, V> map) {
        C19981l.m26525g(map, "map");
        this.f11423a = map;
    }

    @Override // bi.AbstractC10062a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f11423a.containsKey(obj);
    }

    @Override // bi.AbstractC10062a
    /* JADX INFO: renamed from: d */
    public final int mo822d() {
        return this.f11423a.mo1593d();
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<K> iterator() {
        C3400s<K, V> node = this.f11423a.f11398a;
        C19981l.m26525g(node, "node");
        AbstractC0935u[] abstractC0935uArr = new AbstractC0935u[8];
        for (int i10 = 0; i10 < 8; i10++) {
            abstractC0935uArr[i10] = new C3402u(1);
        }
        return new C3397p(node, abstractC0935uArr);
    }
}
