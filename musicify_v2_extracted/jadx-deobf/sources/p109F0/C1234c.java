package p109F0;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: F0.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1234c<E> implements Iterator<E>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public Object f3708a;

    /* JADX INFO: renamed from: b */
    public final Map<E, C1232a> f3709b;

    /* JADX INFO: renamed from: c */
    public int f3710c;

    public C1234c(Object obj, Map<E, C1232a> map) {
        this.f3708a = obj;
        this.f3709b = map;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f3710c < this.f3709b.size();
    }

    @Override // java.util.Iterator
    public final E next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        E e10 = (E) this.f3708a;
        this.f3710c++;
        C1232a c1232a = this.f3709b.get(e10);
        if (c1232a != null) {
            this.f3708a = c1232a.f3703b;
            return e10;
        }
        throw new ConcurrentModificationException("Hash code of an element (" + e10 + ") has changed after it was added to the persistent set.");
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
