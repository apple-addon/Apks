package p448w2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements java.util.Iterator<java.lang.Object>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f80199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.util.SparseArray<java.lang.Object> f80200b;

    public e(android.util.SparseArray<java.lang.Object> r1) {
            r0 = this;
            r0.<init>()
            r0.f80200b = r1
            return
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r1 = this;
            int r0 = r1.f80199a
            android.util.SparseArray<java.lang.Object> r1 = r1.f80200b
            int r1 = r1.size()
            if (r0 >= r1) goto Lc
            r1 = 1
            return r1
        Lc:
            r1 = 0
            return r1
    }

    @Override // java.util.Iterator
    public final java.lang.Object next() {
            r2 = this;
            int r0 = r2.f80199a
            int r1 = r0 + 1
            r2.f80199a = r1
            android.util.SparseArray<java.lang.Object> r2 = r2.f80200b
            java.lang.Object r2 = r2.valueAt(r0)
            return r2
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
