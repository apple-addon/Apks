package androidx.paging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p020ai.InterfaceC2824d
public abstract class T<T> extends java.util.AbstractList<T> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f32604k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.paging.b0<?, T> f32605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Nj.G f32606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Nj.C f32607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.paging.V<T> f32608d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.paging.T.d f32609e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.lang.Runnable f32610f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f32611g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.util.ArrayList f32612h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.util.ArrayList f32613j;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<T> {
        public a() {
                r0 = this;
                r0.<init>()
                return
        }

        public abstract void a(T r1);

        public abstract void b(T r1);

        public abstract void c();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {
        public b() {
                r0 = this;
                r0.<init>()
                return
        }

        public abstract void a(int r1, int r2);

        public abstract void b(int r1, int r2);

        public abstract void c(int r1, int r2);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
        public static androidx.paging.C2934g a(Nj.C r9, Nj.C r10, Nj.G r11, androidx.paging.T.a r12, androidx.paging.T.d r13, androidx.paging.b0.b.C0388b r14, androidx.paging.b0 r15, java.lang.Object r16) {
                java.lang.String r0 = "pagingSource"
                kotlin.jvm.internal.l.g(r15, r0)
                java.lang.String r0 = "coroutineScope"
                kotlin.jvm.internal.l.g(r11, r0)
                java.lang.String r0 = "notifyDispatcher"
                kotlin.jvm.internal.l.g(r9, r0)
                java.lang.String r0 = "fetchDispatcher"
                kotlin.jvm.internal.l.g(r10, r0)
                java.lang.String r0 = "config"
                kotlin.jvm.internal.l.g(r13, r0)
                if (r14 != 0) goto L36
                androidx.paging.b0$a$c r0 = new androidx.paging.b0$a$c
                int r4 = r13.f32617d
                boolean r6 = r13.f32616c
                r8 = r16
                r0.<init>(r4, r8, r6)
                androidx.paging.U r4 = new androidx.paging.U
                r6 = 0
                r4.<init>(r15, r0, r6)
                ei.f r0 = p108ei.f.f57341a
                java.lang.Object r0 = Nj.C1699g.d(r0, r4)
                androidx.paging.b0$b$b r0 = (androidx.paging.b0.b.C0388b) r0
                r6 = r0
                goto L39
            L36:
                r8 = r16
                r6 = r14
            L39:
                androidx.paging.g r0 = new androidx.paging.g
                r1 = r9
                r2 = r10
                r3 = r11
                r4 = r12
                r5 = r13
                r7 = r15
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f32614a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f32615b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f32616c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f32617d;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f32618a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f32619b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f32620c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public boolean f32621d;

            public a() {
                    r1 = this;
                    r1.<init>()
                    r0 = -1
                    r1.f32618a = r0
                    r1.f32619b = r0
                    r1.f32620c = r0
                    r0 = 1
                    r1.f32621d = r0
                    return
            }

            public final androidx.paging.T.d a() {
                    r4 = this;
                    int r0 = r4.f32619b
                    if (r0 >= 0) goto L8
                    int r0 = r4.f32618a
                    r4.f32619b = r0
                L8:
                    int r0 = r4.f32620c
                    if (r0 >= 0) goto L12
                    int r0 = r4.f32618a
                    int r0 = r0 * 3
                    r4.f32620c = r0
                L12:
                    boolean r0 = r4.f32621d
                    if (r0 != 0) goto L23
                    int r1 = r4.f32619b
                    if (r1 == 0) goto L1b
                    goto L23
                L1b:
                    java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
                    java.lang.String r0 = "Placeholders and prefetch are the only ways to trigger loading of more data in the PagedList, so either placeholders must be enabled, or prefetch distance must be > 0."
                    r4.<init>(r0)
                    throw r4
                L23:
                    androidx.paging.T$d r1 = new androidx.paging.T$d
                    int r2 = r4.f32618a
                    int r3 = r4.f32619b
                    int r4 = r4.f32620c
                    r1.<init>(r2, r3, r4, r0)
                    return r1
            }

            public final void b(int r2) {
                    r1 = this;
                    r0 = 1
                    if (r2 < r0) goto L6
                    r1.f32618a = r2
                    return
                L6:
                    java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                    java.lang.String r2 = "Page size must be a positive number"
                    r1.<init>(r2)
                    throw r1
            }
        }

        public d(int r1, int r2, int r3, boolean r4) {
                r0 = this;
                r0.<init>()
                r0.f32614a = r1
                r0.f32615b = r2
                r0.f32616c = r4
                r0.f32617d = r3
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public androidx.paging.AbstractC2950x f32622a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public androidx.paging.AbstractC2950x f32623b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public androidx.paging.AbstractC2950x f32624c;

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f32625a = null;

            static {
                    T4.D[] r0 = T4.D.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    T4.D r1 = T4.D.REFRESH     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    T4.D r1 = T4.D.PREPEND     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    T4.D r1 = T4.D.APPEND     // Catch: java.lang.NoSuchFieldError -> L22
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                    r2 = 3
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                L22:
                    androidx.paging.T.e.a.f32625a = r0
                    return
            }
        }

        public e() {
                r1 = this;
                r1.<init>()
                androidx.paging.x$c r0 = androidx.paging.AbstractC2950x.c.f32877c
                r1.f32622a = r0
                r1.f32623b = r0
                r1.f32624c = r0
                return
        }

        public abstract void a(T4.D r1, androidx.paging.AbstractC2950x r2);

        public final void b(T4.D r3, androidx.paging.AbstractC2950x r4) {
                r2 = this;
                java.lang.String r0 = "type"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "state"
                kotlin.jvm.internal.l.g(r4, r0)
                int[] r0 = androidx.paging.T.e.a.f32625a
                int r1 = r3.ordinal()
                r0 = r0[r1]
                r1 = 1
                if (r0 == r1) goto L34
                r1 = 2
                if (r0 == r1) goto L28
                r1 = 3
                if (r0 == r1) goto L1c
                goto L3f
            L1c:
                androidx.paging.x r0 = r2.f32624c
                boolean r0 = kotlin.jvm.internal.l.c(r0, r4)
                if (r0 == 0) goto L25
                goto L3c
            L25:
                r2.f32624c = r4
                goto L3f
            L28:
                androidx.paging.x r0 = r2.f32623b
                boolean r0 = kotlin.jvm.internal.l.c(r0, r4)
                if (r0 == 0) goto L31
                goto L3c
            L31:
                r2.f32623b = r4
                goto L3f
            L34:
                androidx.paging.x r0 = r2.f32622a
                boolean r0 = kotlin.jvm.internal.l.c(r0, r4)
                if (r0 == 0) goto L3d
            L3c:
                return
            L3d:
                r2.f32622a = r4
            L3f:
                r2.a(r3, r4)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.l<java.lang.ref.WeakReference<androidx.paging.T.b>, java.lang.Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final androidx.paging.T.f f32626a = null;

        static {
                androidx.paging.T$f r0 = new androidx.paging.T$f
                r1 = 1
                r0.<init>(r1)
                androidx.paging.T.f.f32626a = r0
                return
        }

        @Override // p308oi.l
        public final java.lang.Boolean invoke(java.lang.ref.WeakReference<androidx.paging.T.b> r1) {
                r0 = this;
                java.lang.ref.WeakReference r1 = (java.lang.ref.WeakReference) r1
                java.lang.String r0 = "it"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.Object r0 = r1.get()
                if (r0 != 0) goto Lf
                r0 = 1
                goto L10
            Lf:
                r0 = 0
            L10:
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.l<java.lang.ref.WeakReference<androidx.paging.T.b>, java.lang.Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.paging.T.b f32627a;

        public g(androidx.paging.T.b r1) {
                r0 = this;
                r0.f32627a = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final java.lang.Boolean invoke(java.lang.ref.WeakReference<androidx.paging.T.b> r2) {
                r1 = this;
                java.lang.ref.WeakReference r2 = (java.lang.ref.WeakReference) r2
                java.lang.String r0 = "it"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.Object r0 = r2.get()
                if (r0 == 0) goto L18
                java.lang.Object r2 = r2.get()
                androidx.paging.T$b r1 = r1.f32627a
                if (r2 != r1) goto L16
                goto L18
            L16:
                r1 = 0
                goto L19
            L18:
                r1 = 1
            L19:
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                return r1
        }
    }

    public T(androidx.paging.b0<?, T> r2, Nj.G r3, Nj.C r4, androidx.paging.V<T> r5, androidx.paging.T.d r6) {
            r1 = this;
            java.lang.String r0 = "pagingSource"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "coroutineScope"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "notifyDispatcher"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "config"
            kotlin.jvm.internal.l.g(r6, r0)
            r1.<init>()
            r1.f32605a = r2
            r1.f32606b = r3
            r1.f32607c = r4
            r1.f32608d = r5
            r1.f32609e = r6
            int r2 = r6.f32615b
            int r2 = r2 * 2
            int r3 = r6.f32614a
            int r2 = r2 + r3
            r1.f32611g = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f32612h = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f32613j = r2
            return
    }

    public final void A(int r2, int r3) {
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
            r0.b(r2, r3)
            goto Lf
        L27:
            return
    }

    public final void B(androidx.paging.T.b r2) {
            r1 = this;
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.ArrayList r1 = r1.f32612h
            androidx.paging.T$g r0 = new androidx.paging.T$g
            r0.<init>(r2)
            p042bi.s.K(r1, r0)
            return
    }

    public void D(T4.D r1, androidx.paging.AbstractC2950x.b r2) {
            r0 = this;
            java.lang.String r0 = "loadType"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "loadState"
            kotlin.jvm.internal.l.g(r2, r0)
            return
    }

    public final void d(androidx.paging.T.b r2) {
            r1 = this;
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.ArrayList r1 = r1.f32612h
            androidx.paging.T$f r0 = androidx.paging.T.f.f32626a
            p042bi.s.K(r1, r0)
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r2)
            r1.add(r0)
            return
    }

    public abstract void e(androidx.paging.C2929b r1);

    public final androidx.paging.AbstractC2935h<?, T> f() {
            r3 = this;
            androidx.paging.b0 r3 = r3.n()
            boolean r0 = r3 instanceof androidx.paging.C2947u
            if (r0 == 0) goto L12
            androidx.paging.u r3 = (androidx.paging.C2947u) r3
            androidx.paging.h<Key, Value> r3 = r3.f32864c
            java.lang.String r0 = "null cannot be cast to non-null type androidx.paging.DataSource<*, T of androidx.paging.PagedList>"
            kotlin.jvm.internal.l.e(r3, r0)
            return r3
        L12:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Attempt to access dataSource on a PagedList that was instantiated with a "
            r1.<init>(r2)
            java.lang.Class r3 = r3.getClass()
            java.lang.String r3 = r3.getSimpleName()
            r1.append(r3)
            java.lang.String r3 = " instead of a DataSource"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
    }

    public abstract java.lang.Object g();

    @Override // java.util.AbstractList, java.util.List
    public final T get(int r1) {
            r0 = this;
            androidx.paging.V<T> r0 = r0.f32608d
            java.lang.Object r0 = r0.get(r1)
            return r0
    }

    public androidx.paging.b0<?, T> n() {
            r0 = this;
            androidx.paging.b0<?, T> r0 = r0.f32605a
            return r0
    }

    public abstract boolean q();

    public boolean r() {
            r0 = this;
            boolean r0 = r0.q()
            return r0
    }

    public final void s(int r5) {
            r4 = this;
            androidx.paging.V<T> r0 = r4.f32608d
            if (r5 < 0) goto L1d
            int r1 = r0.getSize()
            if (r5 >= r1) goto L1d
            int r1 = r0.f32632b
            int r1 = r5 - r1
            int r2 = r0.f32636f
            int r2 = r2 + (-1)
            r3 = 0
            int r1 = p425ui.j.h(r1, r3, r2)
            r0.f32637g = r1
            r4.u(r5)
            return
        L1d:
            java.lang.IndexOutOfBoundsException r4 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = "Index: "
            java.lang.String r2 = ", Size: "
            java.lang.StringBuilder r5 = J3.C1334e.c(r5, r1, r2)
            int r0 = r0.getSize()
            r5.append(r0)
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
            r0 = this;
            androidx.paging.V<T> r0 = r0.f32608d
            int r0 = r0.getSize()
            return r0
    }

    public abstract void u(int r1);

    public final void y(int r2, int r3) {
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
            r0.a(r2, r3)
            goto Lf
        L27:
            return
    }
}
