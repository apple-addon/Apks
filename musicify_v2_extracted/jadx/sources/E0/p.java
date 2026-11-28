package E0;

import java.util.Iterator;
import p042bi.AbstractC3146j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p<K, V> extends AbstractC3146j<K> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d<K, V> f3034a;

    public p(d<K, V> dVar) {
        this.f3034a = dVar;
    }

    @Override // p042bi.AbstractC3137a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f3034a.containsKey(obj);
    }

    @Override // p042bi.AbstractC3137a
    public final int d() {
        return this.f3034a.d();
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<K> iterator() {
        t<K, V> tVar = this.f3034a.f3013a;
        u[] uVarArr = new u[8];
        for (int i10 = 0; i10 < 8; i10++) {
            uVarArr[i10] = new w(0);
        }
        return new q(tVar, uVarArr);
    }
}
