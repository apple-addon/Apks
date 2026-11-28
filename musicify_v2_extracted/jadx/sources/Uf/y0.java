package Uf;

import java.util.ListIterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class y0<F, T> extends x0<F, T> implements ListIterator<T> {
    @Override // java.util.ListIterator
    public final void add(T t9) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return ((ListIterator) this.f22902a).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return ((ListIterator) this.f22902a).nextIndex();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.ListIterator
    public final T previous() {
        return (T) a(((ListIterator) this.f22902a).previous());
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return ((ListIterator) this.f22902a).previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(T t9) {
        throw new UnsupportedOperationException();
    }
}
