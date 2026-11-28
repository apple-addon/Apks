package Lj;

import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k<K, V> implements Iterator<V>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i<K, V> f11839a;

    public k(d<K, V> map) {
        kotlin.jvm.internal.l.g(map, "map");
        this.f11839a = new i<>(map.f11821b, map);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f11839a.hasNext();
    }

    @Override // java.util.Iterator
    public final V next() {
        return this.f11839a.next().f11808a;
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f11839a.remove();
    }
}
