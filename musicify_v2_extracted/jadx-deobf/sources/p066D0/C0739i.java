package p066D0;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: D0.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0739i<T> extends AbstractC0731a<T> {

    /* JADX INFO: renamed from: c */
    public final T[] f2478c;

    /* JADX INFO: renamed from: d */
    public final C0743m<T> f2479d;

    /* JADX WARN: Multi-variable type inference failed */
    public C0739i(int i10, int i11, int i12, Object[] objArr, Object[] objArr2) {
        super(i10, i11);
        this.f2478c = objArr2;
        int i13 = (i11 - 1) & (-32);
        this.f2479d = new C0743m<>(objArr, i10 > i13 ? i13 : i10, i13, i12);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        C0743m<T> c0743m = this.f2479d;
        if (c0743m.hasNext()) {
            this.f2458a++;
            return c0743m.next();
        }
        int i10 = this.f2458a;
        this.f2458a = i10 + 1;
        return this.f2478c[i10 - c0743m.f2459b];
    }

    @Override // java.util.ListIterator
    public final T previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f2458a;
        C0743m<T> c0743m = this.f2479d;
        int i11 = c0743m.f2459b;
        if (i10 <= i11) {
            this.f2458a = i10 - 1;
            return c0743m.previous();
        }
        int i12 = i10 - 1;
        this.f2458a = i12;
        return this.f2478c[i12 - i11];
    }
}
