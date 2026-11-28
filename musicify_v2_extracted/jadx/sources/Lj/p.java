package Lj;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p<K, V> implements Iterator<a<V>>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f11844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<K, a<V>> f11845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11846c;

    public p(Object obj, Map<K, a<V>> map) {
        this.f11844a = obj;
        this.f11845b = map;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final a<V> next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        a<V> aVar = this.f11845b.get(this.f11844a);
        if (aVar != null) {
            a<V> aVar2 = aVar;
            this.f11846c++;
            this.f11844a = aVar2.f11810c;
            return aVar2;
        }
        throw new ConcurrentModificationException("Hash code of a key (" + this.f11844a + ") has changed after it was added to the persistent map.");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f11846c < this.f11845b.size();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
