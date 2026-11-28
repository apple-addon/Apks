package Fj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b<T> implements Fj.i<T>, Fj.c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fj.i<T> f4464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4465b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements java.util.Iterator<T>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.Iterator<T> f4466a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4467b;

        public a(Fj.b<T> r2) {
                r1 = this;
                r1.<init>()
                Fj.i<T> r0 = r2.f4464a
                java.util.Iterator r0 = r0.iterator()
                r1.f4466a = r0
                int r2 = r2.f4465b
                r1.f4467b = r2
                return
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
                r2 = this;
            L0:
                int r0 = r2.f4467b
                java.util.Iterator<T> r1 = r2.f4466a
                if (r0 <= 0) goto L16
                boolean r0 = r1.hasNext()
                if (r0 == 0) goto L16
                r1.next()
                int r0 = r2.f4467b
                int r0 = r0 + (-1)
                r2.f4467b = r0
                goto L0
            L16:
                boolean r2 = r1.hasNext()
                return r2
        }

        @Override // java.util.Iterator
        public final T next() {
                r2 = this;
            L0:
                int r0 = r2.f4467b
                java.util.Iterator<T> r1 = r2.f4466a
                if (r0 <= 0) goto L16
                boolean r0 = r1.hasNext()
                if (r0 == 0) goto L16
                r1.next()
                int r0 = r2.f4467b
                int r0 = r0 + (-1)
                r2.f4467b = r0
                goto L0
            L16:
                java.lang.Object r2 = r1.next()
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

    public b(Fj.i<? extends T> r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f4464a = r1
            r0.f4465b = r2
            if (r2 < 0) goto La
            return
        La:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "count must be non-negative, but was "
            r0.<init>(r1)
            r0.append(r2)
            r1 = 46
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
    }

    @Override // Fj.c
    public final Fj.i<T> a(int r2) {
            r1 = this;
            int r0 = r1.f4465b
            int r0 = r0 + r2
            if (r0 >= 0) goto Lb
            Fj.b r0 = new Fj.b
            r0.<init>(r1, r2)
            return r0
        Lb:
            Fj.b r2 = new Fj.b
            Fj.i<T> r1 = r1.f4464a
            r2.<init>(r1, r0)
            return r2
    }

    @Override // Fj.c
    public final Fj.i<T> b(int r3) {
            r2 = this;
            int r0 = r2.f4465b
            int r1 = r0 + r3
            if (r1 >= 0) goto Lc
            Fj.v r0 = new Fj.v
            r0.<init>(r2, r3)
            return r0
        Lc:
            Fj.u r3 = new Fj.u
            Fj.i<T> r2 = r2.f4464a
            r3.<init>(r2, r0, r1)
            return r3
    }

    @Override // Fj.i
    public final java.util.Iterator<T> iterator() {
            r1 = this;
            Fj.b$a r0 = new Fj.b$a
            r0.<init>(r1)
            return r0
    }
}
