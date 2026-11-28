package Lj;

import java.util.Iterator;
import p042bi.AbstractC3145i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g<K, V> extends AbstractC3145i<K> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d<K, V> f11830a;

    public g(d<K, V> builder) {
        kotlin.jvm.internal.l.g(builder, "builder");
        this.f11830a = builder;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(K k10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f11830a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f11830a.f11823d.containsKey(obj);
    }

    @Override // p042bi.AbstractC3145i
    public final int d() {
        return this.f11830a.c();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<K> iterator() {
        return new h(this.f11830a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        d<K, V> dVar = this.f11830a;
        if (!dVar.f11823d.containsKey(obj)) {
            return false;
        }
        dVar.remove(obj);
        return true;
    }
}
