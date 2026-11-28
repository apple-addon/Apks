package Lj;

import java.util.Iterator;
import p042bi.AbstractC3146j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n<K, V> extends AbstractC3146j<K> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c<K, V> f11842a;

    public n(c<K, V> map) {
        kotlin.jvm.internal.l.g(map, "map");
        this.f11842a = map;
    }

    @Override // p042bi.AbstractC3137a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f11842a.f11815c.containsKey(obj);
    }

    @Override // p042bi.AbstractC3137a
    public final int d() {
        return this.f11842a.d();
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<K> iterator() {
        return new o(this.f11842a);
    }
}
