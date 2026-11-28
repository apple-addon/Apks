package Fj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a<T> implements Fj.i<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReference<Fj.i<T>> f4463a;

    public a(Fj.i<? extends T> r2) {
            r1 = this;
            r1.<init>()
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>(r2)
            r1.f4463a = r0
            return
    }

    @Override // Fj.i
    public final java.util.Iterator<T> iterator() {
            r1 = this;
            java.util.concurrent.atomic.AtomicReference<Fj.i<T>> r1 = r1.f4463a
            r0 = 0
            java.lang.Object r1 = r1.getAndSet(r0)
            Fj.i r1 = (Fj.i) r1
            if (r1 == 0) goto L10
            java.util.Iterator r1 = r1.iterator()
            return r1
        L10:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "This sequence can be consumed only once."
            r1.<init>(r0)
            throw r1
    }
}
