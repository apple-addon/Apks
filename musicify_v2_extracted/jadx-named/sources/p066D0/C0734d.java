package p066D0;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: D0.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0734d<T> extends AbstractC0731a<T> {

    /* JADX INFO: renamed from: c */
    public final T[] f2462c;

    public C0734d(T[] tArr, int i10, int i11) {
        super(i10, i11);
        this.f2462c = tArr;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f2458a;
        this.f2458a = i10 + 1;
        return this.f2462c[i10];
    }

    @Override // java.util.ListIterator
    public final T previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f2458a - 1;
        this.f2458a = i10;
        return this.f2462c[i10];
    }
}
