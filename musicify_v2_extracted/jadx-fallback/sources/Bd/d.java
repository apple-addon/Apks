package Bd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d<T> implements java.util.Iterator<T>, java.lang.Iterable<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T[] f1242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1243b;

    public d(T[] r1) {
            r0 = this;
            r0.<init>()
            r0.f1242a = r1
            r1 = 0
            r0.f1243b = r1
            return
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r1 = this;
            int r0 = r1.f1243b
            T[] r1 = r1.f1242a
            int r1 = r1.length
            if (r0 >= r1) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // java.lang.Iterable
    public final java.util.Iterator<T> iterator() {
            r0 = this;
            return r0
    }

    @Override // java.util.Iterator
    public final T next() {
            r3 = this;
            int r0 = r3.f1243b
            T[] r1 = r3.f1242a
            int r2 = r1.length
            if (r0 >= r2) goto Le
            int r2 = r0 + 1
            r3.f1243b = r2
            r3 = r1[r0]
            return r3
        Le:
            java.util.NoSuchElementException r3 = new java.util.NoSuchElementException
            r3.<init>()
            throw r3
    }

    @Override // java.util.Iterator
    public final void remove() {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }
}
