package p251Lj;

import bi.AbstractC10070i;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: Lj.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3551g<K, V> extends AbstractC10070i<K> {

    /* JADX INFO: renamed from: a */
    public final C3548d<K, V> f11969a;

    public C3551g(C3548d<K, V> builder) {
        C19981l.m26525g(builder, "builder");
        this.f11969a = builder;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(K k10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f11969a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f11969a.f11962d.containsKey(obj);
    }

    @Override // bi.AbstractC10070i
    /* JADX INFO: renamed from: d */
    public final int mo1568d() {
        return this.f11969a.mo1602c();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<K> iterator() {
        return new C3552h(this.f11969a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        C3548d<K, V> c3548d = this.f11969a;
        if (!c3548d.f11962d.containsKey(obj)) {
            return false;
        }
        c3548d.remove(obj);
        return true;
    }
}
