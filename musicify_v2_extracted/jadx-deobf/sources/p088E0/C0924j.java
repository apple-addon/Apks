package p088E0;

import bi.AbstractC10070i;
import java.util.Iterator;

/* JADX INFO: renamed from: E0.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0924j<K, V> extends AbstractC10070i<K> {

    /* JADX INFO: renamed from: a */
    public final C0920f<K, V> f3034a;

    public C0924j(C0920f<K, V> c0920f) {
        this.f3034a = c0920f;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(K k10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f3034a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f3034a.containsKey(obj);
    }

    @Override // bi.AbstractC10070i
    /* JADX INFO: renamed from: d */
    public final int mo1568d() {
        return this.f3034a.mo1602c();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<K> iterator() {
        AbstractC0935u[] abstractC0935uArr = new AbstractC0935u[8];
        for (int i10 = 0; i10 < 8; i10++) {
            abstractC0935uArr[i10] = new C0937w(0);
        }
        return new C0925k(this.f3034a, abstractC0935uArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        C0920f<K, V> c0920f = this.f3034a;
        if (!c0920f.containsKey(obj)) {
            return false;
        }
        c0920f.remove(obj);
        return true;
    }
}
