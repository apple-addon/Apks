package androidx.paging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class b0<Key, Value> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T4.A<p308oi.a<kotlin.Unit>> f32690a;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<Key> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f32691a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f32692b;

        /* JADX INFO: renamed from: androidx.paging.b0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0387a<Key> extends androidx.paging.b0.a<Key> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final Key f32693c;

            public C0387a(int r2, java.lang.Object r3, boolean r4) {
                    r1 = this;
                    java.lang.String r0 = "key"
                    kotlin.jvm.internal.l.g(r3, r0)
                    r1.<init>(r2, r4)
                    r1.f32693c = r3
                    return
            }

            @Override // androidx.paging.b0.a
            public final Key a() {
                    r0 = this;
                    Key r0 = r0.f32693c
                    return r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b<Key> extends androidx.paging.b0.a<Key> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final Key f32694c;

            public b(int r2, java.lang.Object r3, boolean r4) {
                    r1 = this;
                    java.lang.String r0 = "key"
                    kotlin.jvm.internal.l.g(r3, r0)
                    r1.<init>(r2, r4)
                    r1.f32694c = r3
                    return
            }

            @Override // androidx.paging.b0.a
            public final Key a() {
                    r0 = this;
                    Key r0 = r0.f32694c
                    return r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class c<Key> extends androidx.paging.b0.a<Key> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final Key f32695c;

            public c(int r1, java.lang.Object r2, boolean r3) {
                    r0 = this;
                    r0.<init>(r1, r3)
                    r0.f32695c = r2
                    return
            }

            @Override // androidx.paging.b0.a
            public final Key a() {
                    r0 = this;
                    Key r0 = r0.f32695c
                    return r0
            }
        }

        public a(int r1, boolean r2) {
                r0 = this;
                r0.<init>()
                r0.f32691a = r1
                r0.f32692b = r2
                return
        }

        public abstract Key a();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b<Key, Value> {

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<Key, Value> extends androidx.paging.b0.b<Key, Value> {
            public final boolean equals(java.lang.Object r2) {
                    r1 = this;
                    r0 = 1
                    if (r1 != r2) goto L4
                    return r0
                L4:
                    boolean r1 = r2 instanceof androidx.paging.b0.b.a
                    if (r1 != 0) goto La
                    r1 = 0
                    return r1
                La:
                    androidx.paging.b0$b$a r2 = (androidx.paging.b0.b.a) r2
                    r2.getClass()
                    return r0
            }

            public final int hashCode() {
                    r0 = this;
                    r0 = 0
                    throw r0
            }

            public final java.lang.String toString() {
                    r0 = this;
                    java.lang.String r0 = "LoadResult.Error(\n                    |   throwable: null\n                    |) "
                    java.lang.String r0 = Gj.s.m(r0)
                    return r0
            }
        }

        /* JADX INFO: renamed from: androidx.paging.b0$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0388b<Key, Value> extends androidx.paging.b0.b<Key, Value> implements java.lang.Iterable<Value>, p328pi.a {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public static final androidx.paging.b0.b.C0388b f32696f = null;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final java.util.List<Value> f32697a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final Key f32698b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final Key f32699c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final int f32700d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final int f32701e;

            static {
                    androidx.paging.b0$b$b r0 = new androidx.paging.b0$b$b
                    bi.x r1 = p042bi.x.f36258a
                    r2 = 0
                    r3 = 0
                    r4 = 0
                    r5 = 0
                    r0.<init>(r1, r2, r3, r4, r5)
                    androidx.paging.b0.b.C0388b.f32696f = r0
                    return
            }

            public C0388b() {
                    r0 = this;
                    r0 = 0
                    throw r0
            }

            public C0388b(java.util.List<? extends Value> r2, Key r3, Key r4, int r5, int r6) {
                    r1 = this;
                    java.lang.String r0 = "data"
                    kotlin.jvm.internal.l.g(r2, r0)
                    r1.<init>()
                    r1.f32697a = r2
                    r1.f32698b = r3
                    r1.f32699c = r4
                    r1.f32700d = r5
                    r1.f32701e = r6
                    r1 = -2147483648(0xffffffff80000000, float:-0.0)
                    if (r5 == r1) goto L21
                    if (r5 < 0) goto L19
                    goto L21
                L19:
                    java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                    java.lang.String r2 = "itemsBefore cannot be negative"
                    r1.<init>(r2)
                    throw r1
                L21:
                    if (r6 == r1) goto L2e
                    if (r6 < 0) goto L26
                    goto L2e
                L26:
                    java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                    java.lang.String r2 = "itemsAfter cannot be negative"
                    r1.<init>(r2)
                    throw r1
                L2e:
                    return
            }

            public final boolean equals(java.lang.Object r5) {
                    r4 = this;
                    r0 = 1
                    if (r4 != r5) goto L4
                    return r0
                L4:
                    boolean r1 = r5 instanceof androidx.paging.b0.b.C0388b
                    r2 = 0
                    if (r1 != 0) goto La
                    return r2
                La:
                    androidx.paging.b0$b$b r5 = (androidx.paging.b0.b.C0388b) r5
                    java.util.List<Value> r1 = r5.f32697a
                    java.util.List<Value> r3 = r4.f32697a
                    boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                    if (r1 != 0) goto L17
                    return r2
                L17:
                    Key r1 = r4.f32698b
                    Key r3 = r5.f32698b
                    boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                    if (r1 != 0) goto L22
                    return r2
                L22:
                    Key r1 = r4.f32699c
                    Key r3 = r5.f32699c
                    boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                    if (r1 != 0) goto L2d
                    return r2
                L2d:
                    int r1 = r4.f32700d
                    int r3 = r5.f32700d
                    if (r1 == r3) goto L34
                    return r2
                L34:
                    int r4 = r4.f32701e
                    int r5 = r5.f32701e
                    if (r4 == r5) goto L3b
                    return r2
                L3b:
                    return r0
            }

            public final int hashCode() {
                    r4 = this;
                    java.util.List<Value> r0 = r4.f32697a
                    int r0 = r0.hashCode()
                    r1 = 31
                    int r0 = r0 * r1
                    r2 = 0
                    Key r3 = r4.f32698b
                    if (r3 != 0) goto L10
                    r3 = r2
                    goto L14
                L10:
                    int r3 = r3.hashCode()
                L14:
                    int r0 = r0 + r3
                    int r0 = r0 * r1
                    Key r3 = r4.f32699c
                    if (r3 != 0) goto L1b
                    goto L1f
                L1b:
                    int r2 = r3.hashCode()
                L1f:
                    int r0 = r0 + r2
                    int r0 = r0 * r1
                    int r2 = r4.f32700d
                    int r0 = I.W.a(r2, r0, r1)
                    int r4 = r4.f32701e
                    int r4 = java.lang.Integer.hashCode(r4)
                    int r4 = r4 + r0
                    return r4
            }

            @Override // java.lang.Iterable
            public final java.util.Iterator<Value> iterator() {
                    r0 = this;
                    java.util.List<Value> r0 = r0.f32697a
                    java.util.ListIterator r0 = r0.listIterator()
                    return r0
            }

            public final java.lang.String toString() {
                    r3 = this;
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    java.lang.String r1 = "LoadResult.Page(\n                    |   data size: "
                    r0.<init>(r1)
                    java.util.List<Value> r1 = r3.f32697a
                    int r2 = r1.size()
                    r0.append(r2)
                    java.lang.String r2 = "\n                    |   first Item: "
                    r0.append(r2)
                    java.lang.Object r2 = p042bi.v.d0(r1)
                    r0.append(r2)
                    java.lang.String r2 = "\n                    |   last Item: "
                    r0.append(r2)
                    java.lang.Object r1 = p042bi.v.m0(r1)
                    r0.append(r1)
                    java.lang.String r1 = "\n                    |   nextKey: "
                    r0.append(r1)
                    Key r1 = r3.f32699c
                    r0.append(r1)
                    java.lang.String r1 = "\n                    |   prevKey: "
                    r0.append(r1)
                    Key r1 = r3.f32698b
                    r0.append(r1)
                    java.lang.String r1 = "\n                    |   itemsBefore: "
                    r0.append(r1)
                    int r1 = r3.f32700d
                    r0.append(r1)
                    java.lang.String r1 = "\n                    |   itemsAfter: "
                    r0.append(r1)
                    int r3 = r3.f32701e
                    r0.append(r3)
                    java.lang.String r3 = "\n                    |) "
                    r0.append(r3)
                    java.lang.String r3 = r0.toString()
                    java.lang.String r3 = Gj.s.m(r3)
                    return r3
            }
        }

        public b() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.l<p308oi.a<? extends kotlin.Unit>, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final androidx.paging.b0.c f32702a = null;

        static {
                androidx.paging.b0$c r0 = new androidx.paging.b0$c
                r1 = 1
                r0.<init>(r1)
                androidx.paging.b0.c.f32702a = r0
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(p308oi.a<? extends kotlin.Unit> r1) {
                r0 = this;
                oi.a r1 = (p308oi.a) r1
                java.lang.String r0 = "it"
                kotlin.jvm.internal.l.g(r1, r0)
                r1.invoke()
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public b0() {
            r3 = this;
            r3.<init>()
            T4.A r0 = new T4.A
            androidx.paging.b0$c r1 = androidx.paging.b0.c.f32702a
            r2 = 0
            r0.<init>(r1, r2)
            r3.f32690a = r0
            return
    }

    public abstract Key b(androidx.paging.d0<Key, Value> r1);

    public final void c() {
            r2 = this;
            T4.A<oi.a<kotlin.Unit>> r0 = r2.f32690a
            boolean r0 = r0.a()
            if (r0 == 0) goto L2d
            java.lang.String r0 = android.os.Build.ID
            if (r0 == 0) goto L17
            java.lang.String r0 = "Paging"
            r1 = 3
            boolean r0 = android.util.Log.isLoggable(r0, r1)
            if (r0 == 0) goto L17
            r0 = 1
            goto L18
        L17:
            r0 = 0
        L18:
            if (r0 == 0) goto L2d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Invalidated PagingSource "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            java.lang.String r0 = "message"
            kotlin.jvm.internal.l.g(r2, r0)
        L2d:
            return
    }

    public abstract java.lang.Object d(androidx.paging.b0.a r1, p150gi.c r2);
}
