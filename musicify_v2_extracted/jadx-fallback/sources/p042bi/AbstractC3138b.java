package p042bi;

/* JADX INFO: renamed from: bi.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC3138b<T> implements java.util.Iterator<T>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public T f36236b;

    public abstract void a();

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r3 = this;
            int r0 = r3.f36235a
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L15
            if (r0 == r2) goto L14
            r3 = 2
            if (r0 != r3) goto Lc
            return r1
        Lc:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "hasNext called when the iterator is in the FAILED state."
            r3.<init>(r0)
            throw r3
        L14:
            return r2
        L15:
            r0 = 3
            r3.f36235a = r0
            r3.a()
            int r3 = r3.f36235a
            if (r3 != r2) goto L20
            return r2
        L20:
            return r1
    }

    @Override // java.util.Iterator
    public final T next() {
            r4 = this;
            int r0 = r4.f36235a
            r1 = 1
            r2 = 0
            if (r0 != r1) goto Lb
            r4.f36235a = r2
            T r4 = r4.f36236b
            return r4
        Lb:
            r3 = 2
            if (r0 == r3) goto L1d
            r0 = 3
            r4.f36235a = r0
            r4.a()
            int r0 = r4.f36235a
            if (r0 != r1) goto L1d
            r4.f36235a = r2
            T r4 = r4.f36236b
            return r4
        L1d:
            java.util.NoSuchElementException r4 = new java.util.NoSuchElementException
            r4.<init>()
            throw r4
    }

    @Override // java.util.Iterator
    public final void remove() {
            r1 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r1.<init>(r0)
            throw r1
    }
}
