package Fj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v<T> implements Fj.i<T>, Fj.c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fj.i<T> f4511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4512b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements java.util.Iterator<T>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4513a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.Iterator<T> f4514b;

        public a(Fj.v<T> r2) {
                r1 = this;
                r1.<init>()
                int r0 = r2.f4512b
                r1.f4513a = r0
                Fj.i<T> r2 = r2.f4511a
                java.util.Iterator r2 = r2.iterator()
                r1.f4514b = r2
                return
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
                r1 = this;
                int r0 = r1.f4513a
                if (r0 <= 0) goto Le
                java.util.Iterator<T> r1 = r1.f4514b
                boolean r1 = r1.hasNext()
                if (r1 == 0) goto Le
                r1 = 1
                return r1
            Le:
                r1 = 0
                return r1
        }

        @Override // java.util.Iterator
        public final T next() {
                r1 = this;
                int r0 = r1.f4513a
                if (r0 == 0) goto Lf
                int r0 = r0 + (-1)
                r1.f4513a = r0
                java.util.Iterator<T> r1 = r1.f4514b
                java.lang.Object r1 = r1.next()
                return r1
            Lf:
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

    public v(Fj.i<? extends T> r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f4511a = r1
            r0.f4512b = r2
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
    public final Fj.i<T> a(int r3) {
            r2 = this;
            int r0 = r2.f4512b
            if (r3 < r0) goto L7
            Fj.d r2 = Fj.d.f4468a
            return r2
        L7:
            Fj.u r1 = new Fj.u
            Fj.i<T> r2 = r2.f4511a
            r1.<init>(r2, r3, r0)
            return r1
    }

    @Override // Fj.c
    public final Fj.i<T> b(int r2) {
            r1 = this;
            int r0 = r1.f4512b
            if (r2 < r0) goto L5
            return r1
        L5:
            Fj.v r0 = new Fj.v
            Fj.i<T> r1 = r1.f4511a
            r0.<init>(r1, r2)
            return r0
    }

    @Override // Fj.i
    public final java.util.Iterator<T> iterator() {
            r1 = this;
            Fj.v$a r0 = new Fj.v$a
            r0.<init>(r1)
            return r0
    }
}
