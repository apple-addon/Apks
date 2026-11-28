package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E implements java.util.Iterator<java.lang.String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.util.Iterator<java.lang.String> f17233a;

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r0 = this;
            java.util.Iterator<java.lang.String> r0 = r0.f17233a
            boolean r0 = r0.hasNext()
            return r0
    }

    @Override // java.util.Iterator
    public final /* synthetic */ java.lang.String next() {
            r0 = this;
            java.util.Iterator<java.lang.String> r0 = r0.f17233a
            java.lang.Object r0 = r0.next()
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    @Override // java.util.Iterator
    public final void remove() {
            r1 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Remove not supported"
            r1.<init>(r0)
            throw r1
    }
}
