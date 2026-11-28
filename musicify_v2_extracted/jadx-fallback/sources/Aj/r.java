package Aj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r<T> extends Aj.AbstractC0945c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p426uj.U f530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f531b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements java.util.Iterator<T>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f532a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Aj.r<T> f533b;

        public a(Aj.r<T> r1) {
                r0 = this;
                r0.<init>()
                r0.f533b = r1
                r1 = 1
                r0.f532a = r1
                return
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
                r0 = this;
                boolean r0 = r0.f532a
                return r0
        }

        @Override // java.util.Iterator
        public final T next() {
                r1 = this;
                boolean r0 = r1.f532a
                if (r0 == 0) goto Lc
                r0 = 0
                r1.f532a = r0
                Aj.r<T> r1 = r1.f533b
                uj.U r1 = r1.f530a
                return r1
            Lc:
                java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
                r1.<init>()
                throw r1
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

    public r(int r1, p426uj.U r2) {
            r0 = this;
            r0.<init>()
            r0.f530a = r2
            r0.f531b = r1
            return
    }

    @Override // Aj.AbstractC0945c
    public final int d() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // Aj.AbstractC0945c
    public final void e(int r1, p426uj.U r2) {
            r0 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
    }

    @Override // Aj.AbstractC0945c
    public final T get(int r2) {
            r1 = this;
            int r0 = r1.f531b
            if (r2 != r0) goto L7
            uj.U r1 = r1.f530a
            return r1
        L7:
            r1 = 0
            return r1
    }

    @Override // Aj.AbstractC0945c, java.lang.Iterable
    public final java.util.Iterator<T> iterator() {
            r1 = this;
            Aj.r$a r0 = new Aj.r$a
            r0.<init>(r1)
            return r0
    }
}
