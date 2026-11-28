package Kj;

import java.util.Iterator;
import p042bi.AbstractC3137a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q<K, V> extends AbstractC3137a<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d<K, V> f11298a;

    public q(d<K, V> map) {
        kotlin.jvm.internal.l.g(map, "map");
        this.f11298a = map;
    }

    @Override // p042bi.AbstractC3137a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f11298a.containsValue(obj);
    }

    @Override // p042bi.AbstractC3137a
    public final int d() {
        return this.f11298a.d();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator<V> iterator() {
        s<K, V> node = this.f11298a.f11272a;
        kotlin.jvm.internal.l.g(node, "node");
        E0.u[] uVarArr = new E0.u[8];
        for (int i10 = 0; i10 < 8; i10++) {
            uVarArr[i10] = new w(1);
        }
        return new r(node, uVarArr);
    }
}
