package Lj;

import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r<K, V> implements Iterator<V>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p<K, V> f11848a;

    public r(c<K, V> map) {
        kotlin.jvm.internal.l.g(map, "map");
        this.f11848a = new p<>(map.f11813a, map.f11815c);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f11848a.hasNext();
    }

    @Override // java.util.Iterator
    public final V next() {
        return this.f11848a.next().f11808a;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
