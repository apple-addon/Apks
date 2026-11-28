package androidx.paging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p0<A, B> extends androidx.paging.e0<B> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.paging.e0<A> f32838c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final J4.Y f32839d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends androidx.paging.e0.a<A> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.paging.e0.a<B> f32840a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.paging.p0<A, B> f32841b;

        public a(androidx.paging.e0.a<B> r1, androidx.paging.p0<A, B> r2) {
                r0 = this;
                r0.f32840a = r1
                r0.f32841b = r2
                r0.<init>()
                return
        }

        @Override // androidx.paging.e0.a
        public final void a(int r4, java.util.List r5) {
                r3 = this;
                androidx.paging.p0<A, B> r0 = r3.f32841b
                J4.Y r0 = r0.f32839d
                java.lang.String r1 = "function"
                kotlin.jvm.internal.l.g(r0, r1)
                java.lang.Object r1 = r0.apply(r5)
                java.util.List r1 = (java.util.List) r1
                int r2 = r1.size()
                int r5 = r5.size()
                if (r2 != r5) goto L1f
                androidx.paging.e0$a<B> r3 = r3.f32840a
                r3.a(r4, r1)
                return
            L1f:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                java.lang.String r5 = "Invalid Function "
                r4.<init>(r5)
                r4.append(r0)
                java.lang.String r5 = " changed return size. This is not supported."
                r4.append(r5)
                java.lang.String r4 = r4.toString()
                r3.<init>(r4)
                throw r3
        }

        @Override // androidx.paging.e0.a
        public final void b(int r4, java.util.List r5) {
                r3 = this;
                java.lang.String r0 = "data"
                kotlin.jvm.internal.l.g(r5, r0)
                androidx.paging.p0<A, B> r0 = r3.f32841b
                J4.Y r0 = r0.f32839d
                java.lang.String r1 = "function"
                kotlin.jvm.internal.l.g(r0, r1)
                java.lang.Object r1 = r0.apply(r5)
                java.util.List r1 = (java.util.List) r1
                int r2 = r1.size()
                int r5 = r5.size()
                if (r2 != r5) goto L24
                androidx.paging.e0$a<B> r3 = r3.f32840a
                r3.b(r4, r1)
                return
            L24:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                java.lang.String r5 = "Invalid Function "
                r4.<init>(r5)
                r4.append(r0)
                java.lang.String r5 = " changed return size. This is not supported."
                r4.append(r5)
                java.lang.String r4 = r4.toString()
                r3.<init>(r4)
                throw r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends androidx.paging.e0.c<A> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.paging.e0.c<B> f32842a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.paging.p0<A, B> f32843b;

        public b(androidx.paging.e0.c<B> r1, androidx.paging.p0<A, B> r2) {
                r0 = this;
                r0.f32842a = r1
                r0.f32843b = r2
                r0.<init>()
                return
        }

        @Override // androidx.paging.e0.c
        public final void a(java.util.List<? extends A> r4) {
                r3 = this;
                java.lang.String r0 = "data"
                kotlin.jvm.internal.l.g(r4, r0)
                androidx.paging.p0<A, B> r0 = r3.f32843b
                J4.Y r0 = r0.f32839d
                java.lang.String r1 = "function"
                kotlin.jvm.internal.l.g(r0, r1)
                java.lang.Object r1 = r0.apply(r4)
                java.util.List r1 = (java.util.List) r1
                int r2 = r1.size()
                int r4 = r4.size()
                if (r2 != r4) goto L24
                androidx.paging.e0$c<B> r3 = r3.f32842a
                r3.a(r1)
                return
            L24:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                java.lang.String r1 = "Invalid Function "
                r4.<init>(r1)
                r4.append(r0)
                java.lang.String r0 = " changed return size. This is not supported."
                r4.append(r0)
                java.lang.String r4 = r4.toString()
                r3.<init>(r4)
                throw r3
        }
    }

    public p0(androidx.paging.e0 r2, J4.Y r3) {
            r1 = this;
            java.lang.String r0 = "source"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f32838c = r2
            r1.f32839d = r3
            return
    }

    @Override // androidx.paging.AbstractC2935h
    public final void a(androidx.paging.C2947u.a r1) {
            r0 = this;
            androidx.paging.e0<A> r0 = r0.f32838c
            r0.a(r1)
            return
    }

    @Override // androidx.paging.AbstractC2935h
    public final void c() {
            r0 = this;
            androidx.paging.e0<A> r0 = r0.f32838c
            r0.c()
            return
    }

    @Override // androidx.paging.AbstractC2935h
    public final boolean d() {
            r0 = this;
            androidx.paging.e0<A> r0 = r0.f32838c
            boolean r0 = r0.d()
            return r0
    }

    @Override // androidx.paging.AbstractC2935h
    public final void f(androidx.paging.C2948v r1) {
            r0 = this;
            androidx.paging.e0<A> r0 = r0.f32838c
            r0.f(r1)
            return
    }

    @Override // androidx.paging.e0
    public final void g(androidx.paging.e0.b r2, androidx.paging.e0.a<B> r3) {
            r1 = this;
            androidx.paging.p0$a r0 = new androidx.paging.p0$a
            r0.<init>(r3, r1)
            androidx.paging.e0<A> r1 = r1.f32838c
            r1.g(r2, r0)
            return
    }

    @Override // androidx.paging.e0
    public final void h(androidx.paging.e0.d r2, androidx.paging.e0.c<B> r3) {
            r1 = this;
            androidx.paging.p0$b r0 = new androidx.paging.p0$b
            r0.<init>(r3, r1)
            androidx.paging.e0<A> r1 = r1.f32838c
            r1.h(r2, r0)
            return
    }
}
