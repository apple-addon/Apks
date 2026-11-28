package D0;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i<T> extends a<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final T[] f2479c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m<T> f2480d;

    /* JADX WARN: Multi-variable type inference failed */
    public i(int i10, int i11, int i12, Object[] objArr, Object[] objArr2) {
        super(i10, i11);
        this.f2479c = objArr2;
        int i13 = (i11 - 1) & (-32);
        this.f2480d = new m<>(objArr, i10 > i13 ? i13 : i10, i13, i12);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        m<T> mVar = this.f2480d;
        if (mVar.hasNext()) {
            this.f2459a++;
            return mVar.next();
        }
        int i10 = this.f2459a;
        this.f2459a = i10 + 1;
        return this.f2479c[i10 - mVar.f2460b];
    }

    @Override // java.util.ListIterator
    public final T previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f2459a;
        m<T> mVar = this.f2480d;
        int i11 = mVar.f2460b;
        if (i10 <= i11) {
            this.f2459a = i10 - 1;
            return mVar.previous();
        }
        int i12 = i10 - 1;
        this.f2459a = i12;
        return this.f2479c[i12 - i11];
    }
}
