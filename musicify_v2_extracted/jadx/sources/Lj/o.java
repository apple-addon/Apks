package Lj;

import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o<K, V> implements Iterator<K>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p<K, V> f11843a;

    public o(c<K, V> map) {
        kotlin.jvm.internal.l.g(map, "map");
        this.f11843a = new p<>(map.f11813a, map.f11815c);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f11843a.hasNext();
    }

    @Override // java.util.Iterator
    public final K next() {
        p<K, V> pVar = this.f11843a;
        K k10 = (K) pVar.f11844a;
        pVar.next();
        return k10;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
