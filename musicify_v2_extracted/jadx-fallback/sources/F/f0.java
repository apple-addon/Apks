package F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f0 implements java.util.Iterator<java.lang.Object>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ F.c0<java.lang.Object> f3622b;

    public f0(F.c0<java.lang.Object> r1) {
            r0 = this;
            r0.<init>()
            r0.f3622b = r1
            return
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r1 = this;
            int r0 = r1.f3621a
            F.c0<java.lang.Object> r1 = r1.f3622b
            int r1 = r1.h()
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
            int r0 = r2.f3621a
            int r1 = r0 + 1
            r2.f3621a = r1
            F.c0<java.lang.Object> r2 = r2.f3622b
            java.lang.Object r2 = r2.i(r0)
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
