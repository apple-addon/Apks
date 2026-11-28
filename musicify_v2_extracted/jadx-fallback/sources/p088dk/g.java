package p088dk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements java.util.Iterator<java.lang.String>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f56972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ fk.C4980x f56973b;

    public g(fk.C4980x r1) {
            r0 = this;
            r0.<init>()
            r0.f56973b = r1
            int r1 = r1.f58299c
            r0.f56972a = r1
            return
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r0 = this;
            int r0 = r0.f56972a
            if (r0 <= 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    @Override // java.util.Iterator
    public final java.lang.String next() {
            r3 = this;
            fk.x r0 = r3.f56973b
            int r1 = r3.f56972a
            int r2 = r1 + (-1)
            r3.f56972a = r2
            int r3 = r0.f58299c
            int r3 = r3 - r1
            java.lang.String[] r0 = r0.f58301e
            r3 = r0[r3]
            return r3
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
