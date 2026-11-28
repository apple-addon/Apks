package p251Lj;

import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p232Kj.C3383b;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: Lj.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3557m<K, V> implements Iterator<Map.Entry<? extends K, ? extends V>>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public final C3560p<K, V> f11980a;

    public C3557m(C3547c<K, V> map) {
        C19981l.m26525g(map, "map");
        this.f11980a = new C3560p<>(map.f11952a, map.f11954c);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f11980a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        C3560p<K, V> c3560p = this.f11980a;
        return new C3383b(c3560p.f11983a, c3560p.next().f11947a);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
