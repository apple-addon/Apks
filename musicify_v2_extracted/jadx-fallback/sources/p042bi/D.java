package p042bi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class D implements java.util.Iterator<java.lang.Integer>, p328pi.a {
    public D() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract int a();

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ java.lang.Integer next() {
            r0 = this;
            int r0 = r0.a()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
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
