package Bd;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d<T> implements Iterator<T>, Iterable<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T[] f1242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1243b = 0;

    public d(T[] tArr) {
        this.f1242a = tArr;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f1243b < this.f1242a.length;
    }

    @Override // java.util.Iterator
    public final T next() {
        int i10 = this.f1243b;
        T[] tArr = this.f1242a;
        if (i10 >= tArr.length) {
            throw new NoSuchElementException();
        }
        this.f1243b = i10 + 1;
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
