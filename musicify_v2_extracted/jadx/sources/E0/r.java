package E0;

import java.util.Iterator;
import p042bi.AbstractC3137a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r<K, V> extends AbstractC3137a<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d<K, V> f3035a;

    public r(d<K, V> dVar) {
        this.f3035a = dVar;
    }

    @Override // p042bi.AbstractC3137a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f3035a.containsValue(obj);
    }

    @Override // p042bi.AbstractC3137a
    public final int d() {
        return this.f3035a.d();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator<V> iterator() {
        t<K, V> tVar = this.f3035a.f3013a;
        u[] uVarArr = new u[8];
        for (int i10 = 0; i10 < 8; i10++) {
            uVarArr[i10] = new z(0);
        }
        return new s(tVar, uVarArr);
    }
}
