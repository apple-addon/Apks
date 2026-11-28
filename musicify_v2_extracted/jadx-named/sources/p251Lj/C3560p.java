package p251Lj;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: Lj.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3560p<K, V> implements Iterator<C3545a<V>>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public Object f11983a;

    /* JADX INFO: renamed from: b */
    public final Map<K, C3545a<V>> f11984b;

    /* JADX INFO: renamed from: c */
    public int f11985c;

    public C3560p(Object obj, Map<K, C3545a<V>> map) {
        this.f11983a = obj;
        this.f11984b = map;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C3545a<V> next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        C3545a<V> c3545a = this.f11984b.get(this.f11983a);
        if (c3545a != null) {
            C3545a<V> c3545a2 = c3545a;
            this.f11985c++;
            this.f11983a = c3545a2.f11949c;
            return c3545a2;
        }
        throw new ConcurrentModificationException("Hash code of a key (" + this.f11983a + ") has changed after it was added to the persistent map.");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f11985c < this.f11984b.size();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
