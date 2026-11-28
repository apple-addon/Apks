package Lj;

import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h<K, V> implements Iterator<K>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i<K, V> f11831a;

    public h(d<K, V> map) {
        kotlin.jvm.internal.l.g(map, "map");
        this.f11831a = new i<>(map.f11821b, map);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f11831a.hasNext();
    }

    @Override // java.util.Iterator
    public final K next() {
        i<K, V> iVar = this.f11831a;
        iVar.next();
        return (K) iVar.f11834c;
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f11831a.remove();
    }
}
