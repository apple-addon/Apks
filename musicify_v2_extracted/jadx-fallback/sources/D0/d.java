package D0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d<T> extends D0.a<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final T[] f2463c;

    public d(T[] r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r2, r3)
            r0.f2463c = r1
            return
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final T next() {
            r2 = this;
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L11
            int r0 = r2.f2459a
            int r1 = r0 + 1
            r2.f2459a = r1
            T[] r2 = r2.f2463c
            r2 = r2[r0]
            return r2
        L11:
            java.util.NoSuchElementException r2 = new java.util.NoSuchElementException
            r2.<init>()
            throw r2
    }

    @Override // java.util.ListIterator
    public final T previous() {
            r1 = this;
            boolean r0 = r1.hasPrevious()
            if (r0 == 0) goto L11
            int r0 = r1.f2459a
            int r0 = r0 + (-1)
            r1.f2459a = r0
            T[] r1 = r1.f2463c
            r1 = r1[r0]
            return r1
        L11:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            r1.<init>()
            throw r1
    }
}
