package p251Lj;

import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: Lj.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3562r<K, V> implements Iterator<V>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public final C3560p<K, V> f11987a;

    public C3562r(C3547c<K, V> map) {
        C19981l.m26525g(map, "map");
        this.f11987a = new C3560p<>(map.f11952a, map.f11954c);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f11987a.hasNext();
    }

    @Override // java.util.Iterator
    public final V next() {
        return this.f11987a.next().f11947a;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
