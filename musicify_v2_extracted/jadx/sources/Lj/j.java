package Lj;

import java.util.Iterator;
import p042bi.AbstractC3142f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j<K, V> extends AbstractC3142f<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d<K, V> f11838a;

    public j(d<K, V> builder) {
        kotlin.jvm.internal.l.g(builder, "builder");
        this.f11838a = builder;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(V v9) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f11838a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f11838a.containsValue(obj);
    }

    @Override // p042bi.AbstractC3142f
    public final int d() {
        return this.f11838a.c();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<V> iterator() {
        return new k(this.f11838a);
    }
}
