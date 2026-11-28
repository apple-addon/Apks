package p042bi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C<T> implements java.util.Iterator<p042bi.A<? extends T>>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.Iterator<T> f36212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36213b;

    public C(java.util.Iterator<? extends T> r2) {
            r1 = this;
            java.lang.String r0 = "iterator"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f36212a = r2
            return
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r0 = this;
            java.util.Iterator<T> r0 = r0.f36212a
            boolean r0 = r0.hasNext()
            return r0
    }

    @Override // java.util.Iterator
    public final java.lang.Object next() {
            r3 = this;
            bi.A r0 = new bi.A
            int r1 = r3.f36213b
            int r2 = r1 + 1
            r3.f36213b = r2
            if (r1 < 0) goto L14
            java.util.Iterator<T> r3 = r3.f36212a
            java.lang.Object r3 = r3.next()
            r0.<init>(r1, r3)
            return r0
        L14:
            p042bi.o.z()
            r3 = 0
            throw r3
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
