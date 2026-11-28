package Lj;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f<K, V> implements Iterator<Map.Entry<K, V>>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i<K, V> f11829a;

    public f(d<K, V> map) {
        kotlin.jvm.internal.l.g(map, "map");
        this.f11829a = new i<>(map.f11821b, map);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f11829a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        i<K, V> iVar = this.f11829a;
        return new b(iVar.f11833b.f11823d, iVar.f11834c, iVar.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f11829a.remove();
    }
}
