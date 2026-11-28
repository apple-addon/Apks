package p251Lj;

import bi.AbstractC10067f;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: Lj.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3554j<K, V> extends AbstractC10067f<V> {

    /* JADX INFO: renamed from: a */
    public final C3548d<K, V> f11977a;

    public C3554j(C3548d<K, V> builder) {
        C19981l.m26525g(builder, "builder");
        this.f11977a = builder;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(V v9) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f11977a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f11977a.containsValue(obj);
    }

    @Override // bi.AbstractC10067f
    /* JADX INFO: renamed from: d */
    public final int mo1607d() {
        return this.f11977a.mo1602c();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<V> iterator() {
        return new C3555k(this.f11977a);
    }
}
