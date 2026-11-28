package p251Lj;

import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: Lj.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3559o<K, V> implements Iterator<K>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public final C3560p<K, V> f11982a;

    public C3559o(C3547c<K, V> map) {
        C19981l.m26525g(map, "map");
        this.f11982a = new C3560p<>(map.f11952a, map.f11954c);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f11982a.hasNext();
    }

    @Override // java.util.Iterator
    public final K next() {
        C3560p<K, V> c3560p = this.f11982a;
        K k10 = (K) c3560p.f11983a;
        c3560p.next();
        return k10;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
