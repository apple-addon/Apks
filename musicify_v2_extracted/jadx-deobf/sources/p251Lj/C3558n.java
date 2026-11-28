package p251Lj;

import bi.AbstractC10071j;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: Lj.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3558n<K, V> extends AbstractC10071j<K> {

    /* JADX INFO: renamed from: a */
    public final C3547c<K, V> f11981a;

    public C3558n(C3547c<K, V> map) {
        C19981l.m26525g(map, "map");
        this.f11981a = map;
    }

    @Override // bi.AbstractC10062a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f11981a.f11954c.containsKey(obj);
    }

    @Override // bi.AbstractC10062a
    /* JADX INFO: renamed from: d */
    public final int mo822d() {
        return this.f11981a.mo1593d();
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<K> iterator() {
        return new C3559o(this.f11981a);
    }
}
