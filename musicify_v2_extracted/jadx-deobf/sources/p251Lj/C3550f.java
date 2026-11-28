package p251Lj;

import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: Lj.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3550f<K, V> implements Iterator<Map.Entry<K, V>>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public final C3553i<K, V> f11968a;

    public C3550f(C3548d<K, V> map) {
        C19981l.m26525g(map, "map");
        this.f11968a = new C3553i<>(map.f11960b, map);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f11968a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        C3553i<K, V> c3553i = this.f11968a;
        return new C3546b(c3553i.f11972b.f11962d, c3553i.f11973c, c3553i.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f11968a.remove();
    }
}
