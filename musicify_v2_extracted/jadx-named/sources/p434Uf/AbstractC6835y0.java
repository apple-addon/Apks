package p434Uf;

import java.util.ListIterator;

/* JADX INFO: renamed from: Uf.y0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6835y0<F, T> extends AbstractC6833x0<F, T> implements ListIterator<T> {
    @Override // java.util.ListIterator
    public final void add(T t9) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return ((ListIterator) this.f23194a).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return ((ListIterator) this.f23194a).nextIndex();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.ListIterator
    public final T previous() {
        return (T) mo9158a(((ListIterator) this.f23194a).previous());
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return ((ListIterator) this.f23194a).previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(T t9) {
        throw new UnsupportedOperationException();
    }
}
