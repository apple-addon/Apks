package p434Uf;

import java.util.ListIterator;
import java.util.NoSuchElementException;
import p112F3.C1255m;

/* JADX INFO: renamed from: Uf.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6786a<E> extends AbstractC6837z0<Object> implements ListIterator<Object> {

    /* JADX INFO: renamed from: a */
    public final int f23027a;

    /* JADX INFO: renamed from: b */
    public int f23028b;

    public AbstractC6786a(int i10, int i11) {
        C1255m.m2208v(i11, i10);
        this.f23027a = i10;
        this.f23028b = i11;
    }

    /* JADX INFO: renamed from: a */
    public abstract E mo9129a(int i10);

    @Override // java.util.ListIterator
    @Deprecated
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f23028b < this.f23027a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f23028b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final E next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f23028b;
        this.f23028b = i10 + 1;
        return mo9129a(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f23028b;
    }

    @Override // java.util.ListIterator
    public final E previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f23028b - 1;
        this.f23028b = i10;
        return mo9129a(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f23028b - 1;
    }

    @Override // java.util.ListIterator
    @Deprecated
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
