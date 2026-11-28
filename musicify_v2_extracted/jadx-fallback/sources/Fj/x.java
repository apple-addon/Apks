package Fj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class x<T, R> implements Fj.i<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fj.i<T> f4521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.l<T, R> f4522b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements java.util.Iterator<R>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.Iterator<T> f4523a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Fj.x<T, R> f4524b;

        public a(Fj.x<T, R> r1) {
                r0 = this;
                r0.<init>()
                r0.f4524b = r1
                Fj.i<T> r1 = r1.f4521a
                java.util.Iterator r1 = r1.iterator()
                r0.f4523a = r1
                return
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
                r0 = this;
                java.util.Iterator<T> r0 = r0.f4523a
                boolean r0 = r0.hasNext()
                return r0
        }

        @Override // java.util.Iterator
        public final R next() {
                r1 = this;
                Fj.x<T, R> r0 = r1.f4524b
                oi.l<T, R> r0 = r0.f4522b
                java.util.Iterator<T> r1 = r1.f4523a
                java.lang.Object r1 = r1.next()
                java.lang.Object r1 = r0.invoke(r1)
                return r1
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

    public x(Fj.i<? extends T> r2, p308oi.l<? super T, ? extends R> r3) {
            r1 = this;
            java.lang.String r0 = "sequence"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "transformer"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f4521a = r2
            r1.f4522b = r3
            return
    }

    @Override // Fj.i
    public final java.util.Iterator<R> iterator() {
            r1 = this;
            Fj.x$a r0 = new Fj.x$a
            r0.<init>(r1)
            return r0
    }
}
