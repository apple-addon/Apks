package Lj;

import java.util.Iterator;
import p042bi.AbstractC3137a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q<K, V> extends AbstractC3137a<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c<K, V> f11847a;

    public q(c<K, V> map) {
        kotlin.jvm.internal.l.g(map, "map");
        this.f11847a = map;
    }

    @Override // p042bi.AbstractC3137a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f11847a.containsValue(obj);
    }

    @Override // p042bi.AbstractC3137a
    public final int d() {
        return this.f11847a.d();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator<V> iterator() {
        return new r(this.f11847a);
    }
}
