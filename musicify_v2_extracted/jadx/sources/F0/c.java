package F0;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c<E> implements Iterator<E>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f3698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<E, a> f3699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3700c;

    public c(Object obj, Map<E, a> map) {
        this.f3698a = obj;
        this.f3699b = map;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f3700c < this.f3699b.size();
    }

    @Override // java.util.Iterator
    public final E next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        E e10 = (E) this.f3698a;
        this.f3700c++;
        a aVar = this.f3699b.get(e10);
        if (aVar != null) {
            this.f3698a = aVar.f3693b;
            return e10;
        }
        throw new ConcurrentModificationException("Hash code of an element (" + e10 + ") has changed after it was added to the persistent set.");
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
