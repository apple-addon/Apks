package E0;

import java.util.Iterator;
import p042bi.AbstractC3142f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l<K, V> extends AbstractC3142f<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f<K, V> f3032a;

    public l(f<K, V> fVar) {
        this.f3032a = fVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(V v9) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f3032a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f3032a.containsValue(obj);
    }

    @Override // p042bi.AbstractC3142f
    public final int d() {
        return this.f3032a.c();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<V> iterator() {
        u[] uVarArr = new u[8];
        for (int i10 = 0; i10 < 8; i10++) {
            uVarArr[i10] = new z(0);
        }
        return new m(this.f3032a, uVarArr);
    }
}
