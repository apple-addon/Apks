package Lj;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m<K, V> implements Iterator<Map.Entry<? extends K, ? extends V>>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p<K, V> f11841a;

    public m(c<K, V> map) {
        kotlin.jvm.internal.l.g(map, "map");
        this.f11841a = new p<>(map.f11813a, map.f11815c);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f11841a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        p<K, V> pVar = this.f11841a;
        return new Kj.b(pVar.f11844a, pVar.next().f11808a);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
