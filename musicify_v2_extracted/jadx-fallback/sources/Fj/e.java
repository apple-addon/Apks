package Fj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e<T> implements Fj.i<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fj.i<T> f4469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f4470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p308oi.l<T, java.lang.Boolean> f4471c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements java.util.Iterator<T>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.Iterator<T> f4472a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4473b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public T f4474c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Fj.e<T> f4475d;

        public a(Fj.e<T> r1) {
                r0 = this;
                r0.<init>()
                r0.f4475d = r1
                Fj.i<T> r1 = r1.f4469a
                java.util.Iterator r1 = r1.iterator()
                r0.f4472a = r1
                r1 = -1
                r0.f4473b = r1
                return
        }

        public final void a() {
                r3 = this;
            L0:
                java.util.Iterator<T> r0 = r3.f4472a
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L24
                java.lang.Object r0 = r0.next()
                Fj.e<T> r1 = r3.f4475d
                oi.l<T, java.lang.Boolean> r2 = r1.f4471c
                java.lang.Object r2 = r2.invoke(r0)
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                boolean r2 = r2.booleanValue()
                boolean r1 = r1.f4470b
                if (r2 != r1) goto L0
                r3.f4474c = r0
                r0 = 1
                r3.f4473b = r0
                return
            L24:
                r0 = 0
                r3.f4473b = r0
                return
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
                r2 = this;
                int r0 = r2.f4473b
                r1 = -1
                if (r0 != r1) goto L8
                r2.a()
            L8:
                int r2 = r2.f4473b
                r0 = 1
                if (r2 != r0) goto Le
                return r0
            Le:
                r2 = 0
                return r2
        }

        @Override // java.util.Iterator
        public final T next() {
                r3 = this;
                int r0 = r3.f4473b
                r1 = -1
                if (r0 != r1) goto L8
                r3.a()
            L8:
                int r0 = r3.f4473b
                if (r0 == 0) goto L14
                T r0 = r3.f4474c
                r2 = 0
                r3.f4474c = r2
                r3.f4473b = r1
                return r0
            L14:
                java.util.NoSuchElementException r3 = new java.util.NoSuchElementException
                r3.<init>()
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

    public e(Fj.i<? extends T> r2, boolean r3, p308oi.l<? super T, java.lang.Boolean> r4) {
            r1 = this;
            java.lang.String r0 = "sequence"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "predicate"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.f4469a = r2
            r1.f4470b = r3
            r1.f4471c = r4
            return
    }

    @Override // Fj.i
    public final java.util.Iterator<T> iterator() {
            r1 = this;
            Fj.e$a r0 = new Fj.e$a
            r0.<init>(r1)
            return r0
    }
}
