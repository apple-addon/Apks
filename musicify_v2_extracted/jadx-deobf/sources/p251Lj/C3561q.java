package p251Lj;

import bi.AbstractC10062a;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: Lj.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3561q<K, V> extends AbstractC10062a<V> {

    /* JADX INFO: renamed from: a */
    public final C3547c<K, V> f11986a;

    public C3561q(C3547c<K, V> map) {
        C19981l.m26525g(map, "map");
        this.f11986a = map;
    }

    @Override // bi.AbstractC10062a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f11986a.containsValue(obj);
    }

    @Override // bi.AbstractC10062a
    /* JADX INFO: renamed from: d */
    public final int mo822d() {
        return this.f11986a.mo1593d();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator<V> iterator() {
        return new C3562r(this.f11986a);
    }
}
