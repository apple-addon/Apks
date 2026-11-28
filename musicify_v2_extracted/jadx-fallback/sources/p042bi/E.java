package p042bi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class E implements java.util.Iterator<java.lang.Long>, p328pi.a {
    public E() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract long a();

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ java.lang.Long next() {
            r2 = this;
            long r0 = r2.a()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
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
