package Uf;

import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class x0<F, T> implements Iterator<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Iterator<? extends F> f22902a;

    public x0(Iterator<? extends F> it) {
        it.getClass();
        this.f22902a = it;
    }

    public abstract T a(F f10);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f22902a.hasNext();
    }

    @Override // java.util.Iterator
    public final T next() {
        return a(this.f22902a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f22902a.remove();
    }
}
