package p251Lj;

import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: Lj.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3555k<K, V> implements Iterator<V>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public final C3553i<K, V> f11978a;

    public C3555k(C3548d<K, V> map) {
        C19981l.m26525g(map, "map");
        this.f11978a = new C3553i<>(map.f11960b, map);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f11978a.hasNext();
    }

    @Override // java.util.Iterator
    public final V next() {
        return this.f11978a.next().f11947a;
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f11978a.remove();
    }
}
