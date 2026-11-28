package p088E0;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: E0.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0922h<K, V> extends AbstractC0915a<Map.Entry<K, V>, K, V> {

    /* JADX INFO: renamed from: a */
    public final C0920f<K, V> f3032a;

    public C0922h(C0920f<K, V> c0920f) {
        this.f3032a = c0920f;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f3032a.clear();
    }

    @Override // bi.AbstractC10070i
    /* JADX INFO: renamed from: d */
    public final int mo1568d() {
        return this.f3032a.mo1602c();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<Map.Entry<K, V>> iterator() {
        return new C0923i(this.f3032a);
    }
}
