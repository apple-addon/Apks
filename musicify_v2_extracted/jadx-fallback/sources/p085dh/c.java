package p085dh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c<E> implements java.util.Iterator<E>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.Iterator<E> f56886a;

    public c(java.util.Iterator<? extends E> r2) {
            r1 = this;
            java.lang.String r0 = "delegate"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f56886a = r2
            return
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r0 = this;
            java.util.Iterator<E> r0 = r0.f56886a
            boolean r0 = r0.hasNext()
            return r0
    }

    @Override // java.util.Iterator
    public final E next() {
            r0 = this;
            java.util.Iterator<E> r0 = r0.f56886a
            java.lang.Object r0 = r0.next()
            return r0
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
