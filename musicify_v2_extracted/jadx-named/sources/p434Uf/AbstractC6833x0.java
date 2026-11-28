package p434Uf;

import java.util.Iterator;

/* JADX INFO: renamed from: Uf.x0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6833x0<F, T> implements Iterator<T> {

    /* JADX INFO: renamed from: a */
    public final Iterator<? extends F> f23194a;

    public AbstractC6833x0(Iterator<? extends F> it) {
        it.getClass();
        this.f23194a = it;
    }

    /* JADX INFO: renamed from: a */
    public abstract T mo9158a(F f10);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f23194a.hasNext();
    }

    @Override // java.util.Iterator
    public final T next() {
        return mo9158a(this.f23194a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f23194a.remove();
    }
}
