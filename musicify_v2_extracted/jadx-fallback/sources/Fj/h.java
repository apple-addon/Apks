package Fj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h<T> implements Fj.i<p042bi.A<? extends T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fj.i<T> f4488a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements java.util.Iterator<p042bi.A<? extends T>>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.Iterator<T> f4489a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4490b;

        public a(Fj.h<T> r1) {
                r0 = this;
                r0.<init>()
                Fj.i<T> r1 = r1.f4488a
                java.util.Iterator r1 = r1.iterator()
                r0.f4489a = r1
                return
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
                r0 = this;
                java.util.Iterator<T> r0 = r0.f4489a
                boolean r0 = r0.hasNext()
                return r0
        }

        @Override // java.util.Iterator
        public final java.lang.Object next() {
                r3 = this;
                bi.A r0 = new bi.A
                int r1 = r3.f4490b
                int r2 = r1 + 1
                r3.f4490b = r2
                if (r1 < 0) goto L14
                java.util.Iterator<T> r3 = r3.f4489a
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

    public h(Fj.i<? extends T> r1) {
            r0 = this;
            r0.<init>()
            r0.f4488a = r1
            return
    }

    @Override // Fj.i
    public final java.util.Iterator<p042bi.A<T>> iterator() {
            r1 = this;
            Fj.h$a r0 = new Fj.h$a
            r0.<init>(r1)
            return r0
    }
}
