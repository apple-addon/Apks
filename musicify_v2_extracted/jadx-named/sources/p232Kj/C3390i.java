package p232Kj;

import bi.AbstractC10070i;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import p088E0.AbstractC0935u;

/* JADX INFO: renamed from: Kj.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3390i<K, V> extends AbstractC10070i<K> {

    /* JADX INFO: renamed from: a */
    public final C3386e<K, V> f11420a;

    public C3390i(C3386e<K, V> builder) {
        C19981l.m26525g(builder, "builder");
        this.f11420a = builder;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(K k10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f11420a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f11420a.containsKey(obj);
    }

    @Override // bi.AbstractC10070i
    /* JADX INFO: renamed from: d */
    public final int mo1568d() {
        return this.f11420a.mo1602c();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<K> iterator() {
        C3386e<K, V> builder = this.f11420a;
        C19981l.m26525g(builder, "builder");
        AbstractC0935u[] abstractC0935uArr = new AbstractC0935u[8];
        for (int i10 = 0; i10 < 8; i10++) {
            abstractC0935uArr[i10] = new C3402u(1);
        }
        return new C3391j(builder, abstractC0935uArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        C3386e<K, V> c3386e = this.f11420a;
        if (!c3386e.containsKey(obj)) {
            return false;
        }
        c3386e.remove(obj);
        return true;
    }
}
