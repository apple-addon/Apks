package Kj;

import java.util.Iterator;
import p042bi.AbstractC3146j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o<K, V> extends AbstractC3146j<K> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d<K, V> f11297a;

    public o(d<K, V> map) {
        kotlin.jvm.internal.l.g(map, "map");
        this.f11297a = map;
    }

    @Override // p042bi.AbstractC3137a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f11297a.containsKey(obj);
    }

    @Override // p042bi.AbstractC3137a
    public final int d() {
        return this.f11297a.d();
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<K> iterator() {
        s<K, V> node = this.f11297a.f11272a;
        kotlin.jvm.internal.l.g(node, "node");
        E0.u[] uVarArr = new E0.u[8];
        for (int i10 = 0; i10 < 8; i10++) {
            uVarArr[i10] = new u(1);
        }
        return new p(node, uVarArr);
    }
}
