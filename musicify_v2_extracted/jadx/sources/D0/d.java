package D0;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d<T> extends a<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final T[] f2463c;

    public d(T[] tArr, int i10, int i11) {
        super(i10, i11);
        this.f2463c = tArr;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f2459a;
        this.f2459a = i10 + 1;
        return this.f2463c[i10];
    }

    @Override // java.util.ListIterator
    public final T previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f2459a - 1;
        this.f2459a = i10;
        return this.f2463c[i10];
    }
}
