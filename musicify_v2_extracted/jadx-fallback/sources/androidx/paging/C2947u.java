package androidx.paging;

/* JADX INFO: renamed from: androidx.paging.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2947u<Key, Value> extends androidx.paging.b0<Key, Value> implements T4.InterfaceC2365o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p108ei.e f32863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.paging.AbstractC2935h<Key, Value> f32864c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32865d;

    /* JADX INFO: renamed from: androidx.paging.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a implements androidx.paging.AbstractC2935h.c, kotlin.jvm.internal.InterfaceC5264h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.paging.C2947u<Key, Value> f32866a;

        public a(androidx.paging.C2947u<Key, Value> r1) {
                r0 = this;
                r0.<init>()
                r0.f32866a = r1
                return
        }

        @Override // androidx.paging.AbstractC2935h.c
        public final void a() {
                r0 = this;
                androidx.paging.u<Key, Value> r0 = r0.f32866a
                r0.c()
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                boolean r0 = r3 instanceof androidx.paging.AbstractC2935h.c
                r1 = 0
                if (r0 == 0) goto L18
                boolean r0 = r3 instanceof kotlin.jvm.internal.InterfaceC5264h
                if (r0 == 0) goto L18
                ai.f r2 = r2.getFunctionDelegate()
                kotlin.jvm.internal.h r3 = (kotlin.jvm.internal.InterfaceC5264h) r3
                ai.f r3 = r3.getFunctionDelegate()
                boolean r2 = r2.equals(r3)
                return r2
            L18:
                return r1
        }

        @Override // kotlin.jvm.internal.InterfaceC5264h
        public final p020ai.InterfaceC2826f<?> getFunctionDelegate() {
                r7 = this;
                kotlin.jvm.internal.k r0 = new kotlin.jvm.internal.k
                java.lang.String r5 = "invalidate()V"
                r6 = 0
                r1 = 0
                androidx.paging.u<Key, Value> r2 = r7.f32866a
                java.lang.Class<androidx.paging.u> r3 = androidx.paging.C2947u.class
                java.lang.String r4 = "invalidate"
                r0.<init>(r1, r2, r3, r4, r5, r6)
                return r0
        }

        public final int hashCode() {
                r0 = this;
                ai.f r0 = r0.getFunctionDelegate()
                int r0 = r0.hashCode()
                return r0
        }
    }

    /* JADX INFO: renamed from: androidx.paging.u$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.paging.C2947u<Key, Value> f32867a;

        public b(androidx.paging.C2947u<Key, Value> r1) {
                r0 = this;
                r0.f32867a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r2 = this;
                androidx.paging.u<Key, Value> r2 = r2.f32867a
                androidx.paging.h<Key, Value> r0 = r2.f32864c
                androidx.paging.v r1 = new androidx.paging.v
                r1.<init>(r2)
                r0.f(r1)
                androidx.paging.h<Key, Value> r2 = r2.f32864c
                r2.c()
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    /* JADX INFO: renamed from: androidx.paging.u$c */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32868a = null;

        static {
                androidx.paging.h$d[] r0 = androidx.paging.AbstractC2935h.d.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.paging.h$d r1 = androidx.paging.AbstractC2935h.d.POSITIONAL     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.paging.h$d r1 = androidx.paging.AbstractC2935h.d.PAGE_KEYED     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.paging.h$d r1 = androidx.paging.AbstractC2935h.d.ITEM_KEYED     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                androidx.paging.C2947u.c.f32868a = r0
                return
        }
    }

    public C2947u(p108ei.e r2, androidx.paging.AbstractC2935h<Key, Value> r3) {
            r1 = this;
            java.lang.String r0 = "fetchContext"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "dataSource"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f32863b = r2
            r1.f32864c = r3
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1.f32865d = r2
            androidx.paging.u$a r2 = new androidx.paging.u$a
            r2.<init>(r1)
            r3.a(r2)
            androidx.paging.u$b r2 = new androidx.paging.u$b
            r2.<init>(r1)
            T4.A<oi.a<kotlin.Unit>> r1 = r1.f32690a
            r1.b(r2)
            return
    }

    @Override // T4.InterfaceC2365o
    public final void a(int r3) {
            r2 = this;
            int r0 = r2.f32865d
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 == r1) goto L22
            if (r3 != r0) goto L9
            goto L22
        L9:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r0 = "Page size is already set to "
            r3.<init>(r0)
            int r2 = r2.f32865d
            r0 = 46
            java.lang.String r2 = J3.C1366x.d(r3, r2, r0)
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
        L22:
            r2.f32865d = r3
            return
    }

    @Override // androidx.paging.b0
    public final Key b(androidx.paging.d0<Key, Value> r8) {
            r7 = this;
            androidx.paging.h<Key, Value> r7 = r7.f32864c
            androidx.paging.h$d r0 = r7.f32746a
            int[] r1 = androidx.paging.C2947u.c.f32868a
            int r0 = r0.ordinal()
            r0 = r1[r0]
            java.util.List<androidx.paging.b0$b$b<Key, Value>> r1 = r8.f32706a
            r2 = 1
            r3 = 0
            r4 = 0
            java.lang.Integer r5 = r8.f32707b
            int r8 = r8.f32709d
            if (r0 == r2) goto Lf9
            r2 = 2
            if (r0 == r2) goto L19b
            r2 = 3
            if (r0 != r2) goto Lf3
            if (r5 == 0) goto L19b
            int r0 = r5.intValue()
            r2 = r1
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            boolean r5 = r2 instanceof java.util.Collection
            if (r5 == 0) goto L35
            r5 = r2
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L35
            goto Leb
        L35:
            java.util.Iterator r5 = r2.iterator()
        L39:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto Leb
            java.lang.Object r6 = r5.next()
            androidx.paging.b0$b$b r6 = (androidx.paging.b0.b.C0388b) r6
            java.util.List<Value> r6 = r6.f32697a
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto L39
            int r0 = r0 - r8
        L4e:
            int r8 = p042bi.o.s(r1)
            if (r3 >= r8) goto L72
            java.lang.Object r8 = r1.get(r3)
            androidx.paging.b0$b$b r8 = (androidx.paging.b0.b.C0388b) r8
            java.util.List<Value> r8 = r8.f32697a
            int r8 = p042bi.o.s(r8)
            if (r0 <= r8) goto L72
            java.lang.Object r8 = r1.get(r3)
            androidx.paging.b0$b$b r8 = (androidx.paging.b0.b.C0388b) r8
            java.util.List<Value> r8 = r8.f32697a
            int r8 = r8.size()
            int r0 = r0 - r8
            int r3 = r3 + 1
            goto L4e
        L72:
            java.util.Iterator r8 = r2.iterator()
        L76:
            boolean r2 = r8.hasNext()
            if (r2 == 0) goto Le3
            java.lang.Object r2 = r8.next()
            androidx.paging.b0$b$b r2 = (androidx.paging.b0.b.C0388b) r2
            java.util.List<Value> r5 = r2.f32697a
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r5 = r5.isEmpty()
            if (r5 != 0) goto L76
            int r8 = r1.size()
            java.util.ListIterator r8 = r1.listIterator(r8)
        L94:
            boolean r5 = r8.hasPrevious()
            if (r5 == 0) goto Ldb
            java.lang.Object r5 = r8.previous()
            androidx.paging.b0$b$b r5 = (androidx.paging.b0.b.C0388b) r5
            java.util.List<Value> r6 = r5.f32697a
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto L94
            if (r0 >= 0) goto Lb3
            java.util.List<Value> r8 = r2.f32697a
            java.lang.Object r8 = p042bi.v.b0(r8)
            goto Lec
        Lb3:
            int r8 = p042bi.o.s(r1)
            if (r3 != r8) goto Lce
            java.lang.Object r8 = p042bi.v.l0(r1)
            androidx.paging.b0$b$b r8 = (androidx.paging.b0.b.C0388b) r8
            java.util.List<Value> r8 = r8.f32697a
            int r8 = p042bi.o.s(r8)
            if (r0 <= r8) goto Lce
            java.util.List<Value> r8 = r5.f32697a
            java.lang.Object r8 = p042bi.v.l0(r8)
            goto Lec
        Lce:
            java.lang.Object r8 = r1.get(r3)
            androidx.paging.b0$b$b r8 = (androidx.paging.b0.b.C0388b) r8
            java.util.List<Value> r8 = r8.f32697a
            java.lang.Object r8 = r8.get(r0)
            goto Lec
        Ldb:
            java.util.NoSuchElementException r7 = new java.util.NoSuchElementException
            java.lang.String r8 = "List contains no element matching the predicate."
            r7.<init>(r8)
            throw r7
        Le3:
            java.util.NoSuchElementException r7 = new java.util.NoSuchElementException
            java.lang.String r8 = "Collection contains no element matching the predicate."
            r7.<init>(r8)
            throw r7
        Leb:
            r8 = r4
        Lec:
            if (r8 == 0) goto L19b
            java.lang.Object r7 = r7.b(r8)
            return r7
        Lf3:
            ai.n r7 = new ai.n
            r7.<init>()
            throw r7
        Lf9:
            if (r5 == 0) goto L19b
            int r7 = r5.intValue()
            int r7 = r7 - r8
            r0 = r7
            r8 = r3
        L102:
            int r2 = p042bi.o.s(r1)
            if (r8 >= r2) goto L126
            java.lang.Object r2 = r1.get(r8)
            androidx.paging.b0$b$b r2 = (androidx.paging.b0.b.C0388b) r2
            java.util.List<Value> r2 = r2.f32697a
            int r2 = p042bi.o.s(r2)
            if (r0 <= r2) goto L126
            java.lang.Object r2 = r1.get(r8)
            androidx.paging.b0$b$b r2 = (androidx.paging.b0.b.C0388b) r2
            java.util.List<Value> r2 = r2.f32697a
            int r2 = r2.size()
            int r0 = r0 - r2
            int r8 = r8 + 1
            goto L102
        L126:
            r8 = r1
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            boolean r2 = r8 instanceof java.util.Collection
            if (r2 == 0) goto L137
            r2 = r8
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L137
            goto L185
        L137:
            java.util.Iterator r8 = r8.iterator()
        L13b:
            boolean r2 = r8.hasNext()
            if (r2 == 0) goto L185
            java.lang.Object r2 = r8.next()
            androidx.paging.b0$b$b r2 = (androidx.paging.b0.b.C0388b) r2
            java.util.List<Value> r2 = r2.f32697a
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L13b
            r8 = r3
        L150:
            int r2 = p042bi.o.s(r1)
            if (r8 >= r2) goto L174
            java.lang.Object r2 = r1.get(r8)
            androidx.paging.b0$b$b r2 = (androidx.paging.b0.b.C0388b) r2
            java.util.List<Value> r2 = r2.f32697a
            int r2 = p042bi.o.s(r2)
            if (r7 <= r2) goto L174
            java.lang.Object r2 = r1.get(r8)
            androidx.paging.b0$b$b r2 = (androidx.paging.b0.b.C0388b) r2
            java.util.List<Value> r2 = r2.f32697a
            int r2 = r2.size()
            int r7 = r7 - r2
            int r8 = r8 + 1
            goto L150
        L174:
            if (r7 >= 0) goto L17e
            java.lang.Object r7 = p042bi.v.b0(r1)
            r4 = r7
            androidx.paging.b0$b$b r4 = (androidx.paging.b0.b.C0388b) r4
            goto L185
        L17e:
            java.lang.Object r7 = r1.get(r8)
            r4 = r7
            androidx.paging.b0$b$b r4 = (androidx.paging.b0.b.C0388b) r4
        L185:
            if (r4 == 0) goto L18b
            Key r7 = r4.f32698b
            if (r7 != 0) goto L18f
        L18b:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r3)
        L18f:
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            int r7 = r7 + r0
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            return r7
        L19b:
            return r4
    }

    @Override // androidx.paging.b0
    public final java.lang.Object d(androidx.paging.b0.a r9, p150gi.c r10) {
            r8 = this;
            boolean r0 = r9 instanceof androidx.paging.b0.a.c
            if (r0 == 0) goto L8
            T4.D r1 = T4.D.REFRESH
        L6:
            r3 = r1
            goto L16
        L8:
            boolean r1 = r9 instanceof androidx.paging.b0.a.C0387a
            if (r1 == 0) goto Lf
            T4.D r1 = T4.D.APPEND
            goto L6
        Lf:
            boolean r1 = r9 instanceof androidx.paging.b0.a.b
            if (r1 == 0) goto L4e
            T4.D r1 = T4.D.PREPEND
            goto L6
        L16:
            int r1 = r8.f32865d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 != r2) goto L32
            java.lang.String r1 = "WARNING: pageSize on the LegacyPagingSource is not set.\nWhen using legacy DataSource / DataSourceFactory with Paging3, page size\nshould've been set by the paging library but it is not set yet.\n\nIf you are seeing this message in tests where you are testing DataSource\nin isolation (without a Pager), it is expected and page size will be estimated\nbased on parameters.\n\nIf you are seeing this message despite using a Pager, please file a bug:\nhttps://issuetracker.google.com/issues/new?component=413106"
            java.io.PrintStream r2 = java.lang.System.out
            r2.println(r1)
            if (r0 == 0) goto L2e
            int r0 = r9.f32691a
            int r1 = r0 % 3
            if (r1 != 0) goto L2e
            int r0 = r0 / 3
            goto L30
        L2e:
            int r0 = r9.f32691a
        L30:
            r8.f32865d = r0
        L32:
            androidx.paging.h$e r2 = new androidx.paging.h$e
            java.lang.Object r4 = r9.a()
            int r7 = r8.f32865d
            int r5 = r9.f32691a
            boolean r6 = r9.f32692b
            r2.<init>(r3, r4, r5, r6, r7)
            androidx.paging.w r0 = new androidx.paging.w
            r1 = 0
            r0.<init>(r8, r2, r9, r1)
            ei.e r8 = r8.f32863b
            java.lang.Object r8 = Nj.C1699g.f(r8, r0, r10)
            return r8
        L4e:
            ai.n r8 = new ai.n
            r8.<init>()
            throw r8
    }
}
