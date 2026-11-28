package p035Bd;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: Bd.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0355d<T> implements Iterator<T>, Iterable<T> {

    /* JADX INFO: renamed from: a */
    public final T[] f1224a;

    /* JADX INFO: renamed from: b */
    public int f1225b = 0;

    public C0355d(T[] tArr) {
        this.f1224a = tArr;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f1225b < this.f1224a.length;
    }

    @Override // java.util.Iterator
    public final T next() {
        int i10 = this.f1225b;
        T[] tArr = this.f1224a;
        if (i10 >= tArr.length) {
            throw new NoSuchElementException();
        }
        this.f1225b = i10 + 1;
        return tArr[i10];
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.lang.Iterable
    public final Iterator<T> iterator() {
        return this;
    }
}
