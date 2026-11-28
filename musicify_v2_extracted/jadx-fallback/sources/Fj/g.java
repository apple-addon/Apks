package Fj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g<T> implements Fj.i<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.a<T> f4483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.l<T, T> f4484b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements java.util.Iterator<T>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public T f4485a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4486b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Fj.g<T> f4487c;

        public a(Fj.g<T> r1) {
                r0 = this;
                r0.<init>()
                r0.f4487c = r1
                r1 = -2
                r0.f4486b = r1
                return
        }

        public final void a() {
                r3 = this;
                int r0 = r3.f4486b
                r1 = -2
                Fj.g<T> r2 = r3.f4487c
                if (r0 != r1) goto Le
                oi.a<T> r0 = r2.f4483a
                java.lang.Object r0 = r0.invoke()
                goto L19
            Le:
                oi.l<T, T> r0 = r2.f4484b
                T r1 = r3.f4485a
                kotlin.jvm.internal.l.d(r1)
                java.lang.Object r0 = r0.invoke(r1)
            L19:
                r3.f4485a = r0
                if (r0 != 0) goto L1f
                r0 = 0
                goto L20
            L1f:
                r0 = 1
            L20:
                r3.f4486b = r0
                return
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
                r1 = this;
                int r0 = r1.f4486b
                if (r0 >= 0) goto L7
                r1.a()
            L7:
                int r1 = r1.f4486b
                r0 = 1
                if (r1 != r0) goto Ld
                return r0
            Ld:
                r1 = 0
                return r1
        }

        @Override // java.util.Iterator
        public final T next() {
                r2 = this;
                int r0 = r2.f4486b
                if (r0 >= 0) goto L7
                r2.a()
            L7:
                int r0 = r2.f4486b
                if (r0 == 0) goto L16
                T r0 = r2.f4485a
                java.lang.String r1 = "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence"
                kotlin.jvm.internal.l.e(r0, r1)
                r1 = -1
                r2.f4486b = r1
                return r0
            L16:
                java.util.NoSuchElementException r2 = new java.util.NoSuchElementException
                r2.<init>()
                throw r2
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

    public g(p308oi.a<? extends T> r2, p308oi.l<? super T, ? extends T> r3) {
            r1 = this;
            java.lang.String r0 = "getInitialValue"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "getNextValue"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f4483a = r2
            r1.f4484b = r3
            return
    }

    @Override // Fj.i
    public final java.util.Iterator<T> iterator() {
            r1 = this;
            Fj.g$a r0 = new Fj.g$a
            r0.<init>(r1)
            return r0
    }
}
