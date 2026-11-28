package Fj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u<T> implements Fj.i<T>, Fj.c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fj.i<T> f4505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4507c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements java.util.Iterator<T>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.Iterator<T> f4508a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4509b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Fj.u<T> f4510c;

        public a(Fj.u<T> r1) {
                r0 = this;
                r0.<init>()
                r0.f4510c = r1
                Fj.i<T> r1 = r1.f4505a
                java.util.Iterator r1 = r1.iterator()
                r0.f4508a = r1
                return
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
                r5 = this;
            L0:
                int r0 = r5.f4509b
                Fj.u<T> r1 = r5.f4510c
                int r2 = r1.f4506b
                r3 = 1
                java.util.Iterator<T> r4 = r5.f4508a
                if (r0 >= r2) goto L1a
                boolean r0 = r4.hasNext()
                if (r0 == 0) goto L1a
                r4.next()
                int r0 = r5.f4509b
                int r0 = r0 + r3
                r5.f4509b = r0
                goto L0
            L1a:
                int r5 = r5.f4509b
                int r0 = r1.f4507c
                if (r5 >= r0) goto L27
                boolean r5 = r4.hasNext()
                if (r5 == 0) goto L27
                return r3
            L27:
                r5 = 0
                return r5
        }

        @Override // java.util.Iterator
        public final T next() {
                r4 = this;
            L0:
                int r0 = r4.f4509b
                Fj.u<T> r1 = r4.f4510c
                int r2 = r1.f4506b
                java.util.Iterator<T> r3 = r4.f4508a
                if (r0 >= r2) goto L1a
                boolean r0 = r3.hasNext()
                if (r0 == 0) goto L1a
                r3.next()
                int r0 = r4.f4509b
                int r0 = r0 + 1
                r4.f4509b = r0
                goto L0
            L1a:
                int r0 = r4.f4509b
                int r1 = r1.f4507c
                if (r0 >= r1) goto L29
                int r0 = r0 + 1
                r4.f4509b = r0
                java.lang.Object r4 = r3.next()
                return r4
            L29:
                java.util.NoSuchElementException r4 = new java.util.NoSuchElementException
                r4.<init>()
                throw r4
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

    public u(Fj.i<? extends T> r1, int r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f4505a = r1
            r0.f4506b = r2
            r0.f4507c = r3
            if (r2 < 0) goto L32
            if (r3 < 0) goto L22
            if (r3 < r2) goto L10
            return
        L10:
            java.lang.String r0 = "endIndex should be not less than startIndex, but was "
            java.lang.String r1 = " < "
            java.lang.String r0 = J3.r.d(r3, r2, r0, r1)
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L22:
            java.lang.String r0 = "endIndex should be non-negative, but is "
            java.lang.String r0 = F9.c.a(r3, r0)
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L32:
            java.lang.String r0 = "startIndex should be non-negative, but is "
            java.lang.String r0 = F9.c.a(r2, r0)
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
    }

    @Override // Fj.c
    public final Fj.i<T> a(int r4) {
            r3 = this;
            int r0 = r3.f4507c
            int r1 = r3.f4506b
            int r2 = r0 - r1
            if (r4 < r2) goto Lb
            Fj.d r3 = Fj.d.f4468a
            return r3
        Lb:
            Fj.u r2 = new Fj.u
            int r1 = r1 + r4
            Fj.i<T> r3 = r3.f4505a
            r2.<init>(r3, r1, r0)
            return r2
    }

    @Override // Fj.c
    public final Fj.i<T> b(int r3) {
            r2 = this;
            int r0 = r2.f4507c
            int r1 = r2.f4506b
            int r0 = r0 - r1
            if (r3 < r0) goto L8
            return r2
        L8:
            Fj.u r0 = new Fj.u
            int r3 = r3 + r1
            Fj.i<T> r2 = r2.f4505a
            r0.<init>(r2, r1, r3)
            return r0
    }

    @Override // Fj.i
    public final java.util.Iterator<T> iterator() {
            r1 = this;
            Fj.u$a r0 = new Fj.u$a
            r0.<init>(r1)
            return r0
    }
}
