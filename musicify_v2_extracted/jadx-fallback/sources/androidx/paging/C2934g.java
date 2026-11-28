package androidx.paging;

/* JADX INFO: renamed from: androidx.paging.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C2934g<K, V> extends androidx.paging.T<V> {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final /* synthetic */ int f32728Y = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f32729H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int f32730L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f32731M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f32732Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f32733T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f32734U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f32735V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final boolean f32736W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final androidx.paging.r<K, V> f32737X;
    public final androidx.paging.b0<K, V> l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final androidx.paging.T.a<V> f32738x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final K f32739y;

    /* JADX INFO: renamed from: androidx.paging.g$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.paging.ContiguousPagedList$tryDispatchBoundaryCallbacks$1", f = "ContiguousPagedList.jvm.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.paging.C2934g<K, V> f32740a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f32741b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f32742c;

        public a(androidx.paging.C2934g<K, V> r1, boolean r2, boolean r3, kotlin.coroutines.Continuation<? super androidx.paging.C2934g.a> r4) {
                r0 = this;
                r0.f32740a = r1
                r0.f32741b = r2
                r0.f32742c = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                androidx.paging.g$a r3 = new androidx.paging.g$a
                boolean r0 = r2.f32741b
                boolean r1 = r2.f32742c
                androidx.paging.g<K, V> r2 = r2.f32740a
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                androidx.paging.g$a r0 = (androidx.paging.C2934g.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                int r2 = androidx.paging.C2934g.f32728Y
                boolean r2 = r1.f32741b
                boolean r0 = r1.f32742c
                androidx.paging.g<K, V> r1 = r1.f32740a
                r1.E(r2, r0)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    public C2934g(Nj.C r11, Nj.C r12, Nj.G r13, androidx.paging.T.a r14, androidx.paging.T.d r15, androidx.paging.b0.b.C0388b r16, androidx.paging.b0 r17, java.lang.Object r18) {
            r10 = this;
            r8 = r16
            r1 = r17
            java.lang.String r0 = "pagingSource"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "coroutineScope"
            kotlin.jvm.internal.l.g(r13, r0)
            java.lang.String r0 = "notifyDispatcher"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "backgroundDispatcher"
            kotlin.jvm.internal.l.g(r12, r0)
            java.lang.String r0 = "config"
            kotlin.jvm.internal.l.g(r15, r0)
            java.lang.String r0 = "initialPage"
            kotlin.jvm.internal.l.g(r8, r0)
            androidx.paging.V r4 = new androidx.paging.V
            r4.<init>()
            r0 = r10
            r3 = r11
            r2 = r13
            r5 = r15
            r0.<init>(r1, r2, r3, r4, r5)
            r10.l = r1
            r10.f32738x = r14
            r14 = r18
            r10.f32739y = r14
            r14 = 2147483647(0x7fffffff, float:NaN)
            r10.f32733T = r14
            r14 = -2147483648(0xffffffff80000000, float:-0.0)
            r10.f32734U = r14
            r9 = 0
            r10.f32736W = r9
            androidx.paging.r r0 = new androidx.paging.r
            androidx.paging.V<T> r7 = r10.f32608d
            java.lang.String r2 = "null cannot be cast to non-null type androidx.paging.LegacyPageFetcher.KeyProvider<K of androidx.paging.ContiguousPagedList>"
            kotlin.jvm.internal.l.e(r7, r2)
            r6 = r10
            r4 = r11
            r5 = r12
            r2 = r15
            r3 = r1
            r1 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r10.f32737X = r0
            boolean r11 = r15.f32616c
            int r12 = r8.f32700d
            if (r11 == 0) goto L79
            androidx.paging.V<T> r0 = r10.f32608d
            if (r12 == r14) goto L62
            r1 = r12
            goto L63
        L62:
            r1 = r9
        L63:
            int r11 = r8.f32701e
            if (r11 == r14) goto L69
            r3 = r11
            goto L6a
        L69:
            r3 = r9
        L6a:
            if (r12 == r14) goto L6f
            if (r11 == r14) goto L6f
            r9 = 1
        L6f:
            r6 = r9
            r4 = 0
            r5 = r10
            r2 = r8
            r0.q(r1, r2, r3, r4, r5, r6)
            r2 = r16
            goto L89
        L79:
            androidx.paging.V<T> r0 = r10.f32608d
            if (r12 == r14) goto L7f
            r4 = r12
            goto L80
        L7f:
            r4 = r9
        L80:
            r1 = 0
            r3 = 0
            r6 = 0
            r5 = r10
            r2 = r16
            r0.q(r1, r2, r3, r4, r5, r6)
        L89:
            T4.D r11 = T4.D.REFRESH
            java.util.List<Value> r12 = r2.f32697a
            r10.H(r11, r12)
            return
    }

    @Override // androidx.paging.T
    public final void D(T4.D r2, androidx.paging.AbstractC2950x.b r3) {
            r1 = this;
            java.lang.String r0 = "loadType"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "loadState"
            kotlin.jvm.internal.l.g(r3, r0)
            androidx.paging.r<K, V> r1 = r1.f32737X
            androidx.paging.s r1 = r1.f32852i
            r1.b(r2, r3)
            return
    }

    public final void E(boolean r2, boolean r3) {
            r1 = this;
            androidx.paging.V<T> r0 = r1.f32608d
            androidx.paging.T$a<V> r1 = r1.f32738x
            if (r2 == 0) goto L1a
            kotlin.jvm.internal.l.d(r1)
            java.util.ArrayList r2 = r0.f32631a
            java.lang.Object r2 = p042bi.v.b0(r2)
            androidx.paging.b0$b$b r2 = (androidx.paging.b0.b.C0388b) r2
            java.util.List<Value> r2 = r2.f32697a
            java.lang.Object r2 = p042bi.v.b0(r2)
            r1.b(r2)
        L1a:
            if (r3 == 0) goto L30
            kotlin.jvm.internal.l.d(r1)
            java.util.ArrayList r2 = r0.f32631a
            java.lang.Object r2 = p042bi.v.l0(r2)
            androidx.paging.b0$b$b r2 = (androidx.paging.b0.b.C0388b) r2
            java.util.List<Value> r2 = r2.f32697a
            java.lang.Object r2 = p042bi.v.l0(r2)
            r1.a(r2)
        L30:
            return
    }

    public final void F(int r2, int r3) {
            r1 = this;
            if (r3 != 0) goto L3
            goto L27
        L3:
            java.util.ArrayList r1 = r1.f32612h
            java.util.List r1 = p042bi.v.x0(r1)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        Lf:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L27
            java.lang.Object r0 = r1.next()
            java.lang.ref.WeakReference r0 = (java.lang.ref.WeakReference) r0
            java.lang.Object r0 = r0.get()
            androidx.paging.T$b r0 = (androidx.paging.T.b) r0
            if (r0 == 0) goto Lf
            r0.c(r2, r3)
            goto Lf
        L27:
            return
    }

    public final void H(T4.D r11, java.util.List<? extends V> r12) {
            r10 = this;
            androidx.paging.T$a<V> r0 = r10.f32738x
            if (r0 == 0) goto L5a
            androidx.paging.V<T> r0 = r10.f32608d
            int r1 = r0.getSize()
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L10
            r5 = r2
            goto L11
        L10:
            r5 = r3
        L11:
            if (r5 != 0) goto L1f
            T4.D r1 = T4.D.PREPEND
            if (r11 != r1) goto L1f
            boolean r1 = r12.isEmpty()
            if (r1 == 0) goto L1f
            r7 = r2
            goto L20
        L1f:
            r7 = r3
        L20:
            if (r5 != 0) goto L2e
            T4.D r1 = T4.D.APPEND
            if (r11 != r1) goto L2e
            boolean r11 = r12.isEmpty()
            if (r11 == 0) goto L2e
            r8 = r2
            goto L2f
        L2e:
            r8 = r3
        L2f:
            int r11 = r10.f32733T
            r12 = 2147483647(0x7fffffff, float:NaN)
            if (r11 != r12) goto L3c
            int r11 = r0.getSize()
            r10.f32733T = r11
        L3c:
            int r11 = r10.f32734U
            r12 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r11 != r12) goto L44
            r10.f32734U = r3
        L44:
            if (r5 != 0) goto L4a
            if (r7 != 0) goto L4a
            if (r8 == 0) goto L5a
        L4a:
            androidx.paging.f r4 = new androidx.paging.f
            r9 = 0
            r6 = r10
            r4.<init>(r5, r6, r7, r8, r9)
            Nj.G r10 = r6.f32606b
            r11 = 2
            Nj.C r12 = r6.f32607c
            r0 = 0
            Nj.C1699g.c(r10, r12, r0, r4, r11)
        L5a:
            return
    }

    public final void I(boolean r7) {
            r6 = this;
            boolean r0 = r6.f32731M
            androidx.paging.T$d r1 = r6.f32609e
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L10
            int r0 = r6.f32733T
            int r4 = r1.f32615b
            if (r0 > r4) goto L10
            r0 = r2
            goto L11
        L10:
            r0 = r3
        L11:
            boolean r4 = r6.f32732Q
            if (r4 == 0) goto L24
            int r4 = r6.f32734U
            androidx.paging.V<T> r5 = r6.f32608d
            int r5 = r5.getSize()
            int r5 = r5 - r2
            int r1 = r1.f32615b
            int r5 = r5 - r1
            if (r4 < r5) goto L24
            goto L25
        L24:
            r2 = r3
        L25:
            if (r0 != 0) goto L2a
            if (r2 != 0) goto L2a
            return
        L2a:
            if (r0 == 0) goto L2e
            r6.f32731M = r3
        L2e:
            if (r2 == 0) goto L32
            r6.f32732Q = r3
        L32:
            if (r7 == 0) goto L43
            androidx.paging.g$a r7 = new androidx.paging.g$a
            r1 = 0
            r7.<init>(r6, r0, r2, r1)
            Nj.G r0 = r6.f32606b
            Nj.C r6 = r6.f32607c
            r2 = 2
            Nj.C1699g.c(r0, r6, r1, r7, r2)
            return
        L43:
            r6.E(r0, r2)
            return
    }

    @Override // androidx.paging.T
    public final void e(androidx.paging.C2929b r3) {
            r2 = this;
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.l.g(r3, r0)
            androidx.paging.r<K, V> r2 = r2.f32737X
            androidx.paging.s r2 = r2.f32852i
            r2.getClass()
            T4.D r0 = T4.D.REFRESH
            androidx.paging.x r1 = r2.f32622a
            r3.invoke(r0, r1)
            T4.D r0 = T4.D.PREPEND
            androidx.paging.x r1 = r2.f32623b
            r3.invoke(r0, r1)
            T4.D r0 = T4.D.APPEND
            androidx.paging.x r2 = r2.f32624c
            r3.invoke(r0, r2)
            return
    }

    @Override // androidx.paging.T
    public final K g() {
            r11 = this;
            androidx.paging.V<T> r0 = r11.f32608d
            r0.getClass()
            androidx.paging.T$d r1 = r11.f32609e
            java.lang.String r2 = "config"
            kotlin.jvm.internal.l.g(r1, r2)
            java.util.ArrayList r2 = r0.f32631a
            boolean r3 = r2.isEmpty()
            if (r3 == 0) goto L16
            r0 = 0
            goto L3a
        L16:
            androidx.paging.d0 r3 = new androidx.paging.d0
            java.util.List r2 = p042bi.v.M0(r2)
            int r4 = r0.f32632b
            int r5 = r0.f32637g
            int r4 = r4 + r5
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            T4.b0 r5 = new T4.b0
            int r9 = r1.f32617d
            r10 = 32
            int r7 = r1.f32614a
            int r8 = r1.f32615b
            boolean r6 = r1.f32616c
            r5.<init>(r6, r7, r8, r9, r10)
            int r0 = r0.f32632b
            r3.<init>(r2, r4, r5, r0)
            r0 = r3
        L3a:
            if (r0 == 0) goto L45
            androidx.paging.b0<K, V> r1 = r11.l
            java.lang.Object r0 = r1.b(r0)
            if (r0 == 0) goto L45
            return r0
        L45:
            K r11 = r11.f32739y
            return r11
    }

    @Override // androidx.paging.T
    public final androidx.paging.b0<K, V> n() {
            r0 = this;
            androidx.paging.b0<K, V> r0 = r0.l
            return r0
    }

    @Override // androidx.paging.T
    public final boolean q() {
            r0 = this;
            androidx.paging.r<K, V> r0 = r0.f32737X
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.f32851h
            boolean r0 = r0.get()
            return r0
    }

    @Override // androidx.paging.T
    public final void u(int r6) {
            r5 = this;
            androidx.paging.T$d r0 = r5.f32609e
            int r0 = r0.f32615b
            androidx.paging.V<T> r1 = r5.f32608d
            int r2 = r1.f32632b
            int r3 = r6 - r2
            int r3 = r0 - r3
            int r1 = r1.f32636f
            int r2 = r2 + r1
            int r0 = r0 + r6
            r1 = 1
            int r0 = r0 + r1
            int r0 = r0 - r2
            int r2 = r5.f32729H
            int r2 = java.lang.Math.max(r3, r2)
            r5.f32729H = r2
            androidx.paging.r<K, V> r3 = r5.f32737X
            if (r2 <= 0) goto L2e
            androidx.paging.s r2 = r3.f32852i
            androidx.paging.x r2 = r2.f32623b
            boolean r4 = r2 instanceof androidx.paging.AbstractC2950x.c
            if (r4 == 0) goto L2e
            boolean r2 = r2.f32874a
            if (r2 != 0) goto L2e
            r3.c()
        L2e:
            int r2 = r5.f32730L
            int r0 = java.lang.Math.max(r0, r2)
            r5.f32730L = r0
            if (r0 <= 0) goto L47
            androidx.paging.s r0 = r3.f32852i
            androidx.paging.x r0 = r0.f32624c
            boolean r2 = r0 instanceof androidx.paging.AbstractC2950x.c
            if (r2 == 0) goto L47
            boolean r0 = r0.f32874a
            if (r0 != 0) goto L47
            r3.b()
        L47:
            int r0 = r5.f32733T
            int r0 = java.lang.Math.min(r0, r6)
            r5.f32733T = r0
            int r0 = r5.f32734U
            int r6 = java.lang.Math.max(r0, r6)
            r5.f32734U = r6
            r5.I(r1)
            return
    }
}
