package p251Lj;

import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: Lj.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3552h<K, V> implements Iterator<K>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public final C3553i<K, V> f11970a;

    public C3552h(C3548d<K, V> map) {
        C19981l.m26525g(map, "map");
        this.f11970a = new C3553i<>(map.f11960b, map);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f11970a.hasNext();
    }

    @Override // java.util.Iterator
    public final K next() {
        C3553i<K, V> c3553i = this.f11970a;
        c3553i.next();
        return (K) c3553i.f11973c;
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f11970a.remove();
    }
}
