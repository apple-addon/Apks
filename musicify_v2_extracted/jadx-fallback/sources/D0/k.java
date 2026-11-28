package D0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k<E> extends D0.a<E> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final E f2485c;

    public k(E r2, int r3) {
            r1 = this;
            r0 = 1
            r1.<init>(r3, r0)
            r1.f2485c = r2
            return
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final E next() {
            r1 = this;
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Lf
            int r0 = r1.f2459a
            int r0 = r0 + 1
            r1.f2459a = r0
            E r1 = r1.f2485c
            return r1
        Lf:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            r1.<init>()
            throw r1
    }

    @Override // java.util.ListIterator
    public final E previous() {
            r1 = this;
            boolean r0 = r1.hasPrevious()
            if (r0 == 0) goto Lf
            int r0 = r1.f2459a
            int r0 = r0 + (-1)
            r1.f2459a = r0
            E r1 = r1.f2485c
            return r1
        Lf:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            r1.<init>()
            throw r1
    }
}
