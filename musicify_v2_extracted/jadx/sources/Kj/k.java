package Kj;

import java.util.Iterator;
import p042bi.AbstractC3142f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k<K, V> extends AbstractC3142f<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e<K, V> f11295a;

    public k(e<K, V> builder) {
        kotlin.jvm.internal.l.g(builder, "builder");
        this.f11295a = builder;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(V v9) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f11295a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f11295a.containsValue(obj);
    }

    @Override // p042bi.AbstractC3142f
    public final int d() {
        return this.f11295a.c();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<V> iterator() {
        e<K, V> builder = this.f11295a;
        kotlin.jvm.internal.l.g(builder, "builder");
        E0.u[] uVarArr = new E0.u[8];
        for (int i10 = 0; i10 < 8; i10++) {
            uVarArr[i10] = new w(1);
        }
        return new l(builder, uVarArr);
    }
}
