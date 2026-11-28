package Dj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e<T> extends p042bi.AbstractC3145i<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f2984c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object f2985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2986b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements java.util.Iterator<T>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final kotlin.jvm.internal.C5258b f2987a;

        public a(T[] r2) {
                r1 = this;
                java.lang.String r0 = "array"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                kotlin.jvm.internal.b r2 = D1.c.s(r2)
                r1.f2987a = r2
                return
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
                r0 = this;
                kotlin.jvm.internal.b r0 = r0.f2987a
                boolean r0 = r0.hasNext()
                return r0
        }

        @Override // java.util.Iterator
        public final T next() {
                r0 = this;
                kotlin.jvm.internal.b r0 = r0.f2987a
                java.lang.Object r0 = r0.next()
                return r0
        }

        @Override // java.util.Iterator
        public final void remove() {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                r0.<init>()
                throw r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements java.util.Iterator<T>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T f2988a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f2989b;

        public b(T r1) {
                r0 = this;
                r0.<init>()
                r0.f2988a = r1
                r1 = 1
                r0.f2989b = r1
                return
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
                r0 = this;
                boolean r0 = r0.f2989b
                return r0
        }

        @Override // java.util.Iterator
        public final T next() {
                r1 = this;
                boolean r0 = r1.f2989b
                if (r0 == 0) goto La
                r0 = 0
                r1.f2989b = r0
                T r1 = r1.f2988a
                return r1
            La:
                java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
                r1.<init>()
                throw r1
        }

        @Override // java.util.Iterator
        public final void remove() {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                r0.<init>()
                throw r0
        }
    }

    public e() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(T r5) {
            r4 = this;
            int r0 = r4.d()
            r1 = 1
            if (r0 != 0) goto La
            r4.f2985a = r5
            goto L75
        La:
            int r0 = r4.d()
            r2 = 0
            if (r0 != r1) goto L23
            java.lang.Object r0 = r4.f2985a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r5)
            if (r0 == 0) goto L1a
            return r2
        L1a:
            java.lang.Object r0 = r4.f2985a
            java.lang.Object[] r5 = new java.lang.Object[]{r0, r5}
            r4.f2985a = r5
            goto L75
        L23:
            int r0 = r4.d()
            r3 = 5
            if (r0 >= r3) goto L63
            java.lang.Object r0 = r4.f2985a
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>"
            kotlin.jvm.internal.l.e(r0, r3)
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            boolean r3 = p042bi.n.N(r0, r5)
            if (r3 == 0) goto L3a
            return r2
        L3a:
            int r2 = r4.d()
            r3 = 4
            if (r2 != r3) goto L4e
            int r2 = r0.length
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r2)
            java.util.LinkedHashSet r0 = p042bi.L.q(r0)
            r0.add(r5)
            goto L60
        L4e:
            int r2 = r4.d()
            int r2 = r2 + r1
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r2)
            java.lang.String r2 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r0, r2)
            int r2 = r0.length
            int r2 = r2 - r1
            r0[r2] = r5
        L60:
            r4.f2985a = r0
            goto L75
        L63:
            java.lang.Object r0 = r4.f2985a
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>"
            kotlin.jvm.internal.l.e(r0, r3)
            java.util.Set r0 = kotlin.jvm.internal.J.c(r0)
            boolean r5 = r0.add(r5)
            if (r5 != 0) goto L75
            return r2
        L75:
            int r5 = r4.d()
            int r5 = r5 + r1
            r4.f2986b = r5
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
            r1 = this;
            r0 = 0
            r1.f2985a = r0
            r0 = 0
            r1.f2986b = r0
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(java.lang.Object r3) {
            r2 = this;
            int r0 = r2.d()
            if (r0 != 0) goto L8
            r2 = 0
            return r2
        L8:
            int r0 = r2.d()
            r1 = 1
            if (r0 != r1) goto L16
            java.lang.Object r2 = r2.f2985a
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            return r2
        L16:
            int r0 = r2.d()
            r1 = 5
            if (r0 >= r1) goto L2b
            java.lang.Object r2 = r2.f2985a
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>"
            kotlin.jvm.internal.l.e(r2, r0)
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            boolean r2 = p042bi.n.N(r2, r3)
            return r2
        L2b:
            java.lang.Object r2 = r2.f2985a
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.collections.Set<T of org.jetbrains.kotlin.utils.SmartSet>"
            kotlin.jvm.internal.l.e(r2, r0)
            java.util.Set r2 = (java.util.Set) r2
            boolean r2 = r2.contains(r3)
            return r2
    }

    @Override // p042bi.AbstractC3145i
    public final int d() {
            r0 = this;
            int r0 = r0.f2986b
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final java.util.Iterator<T> iterator() {
            r2 = this;
            int r0 = r2.f2986b
            if (r0 != 0) goto Lb
            java.util.Set r2 = java.util.Collections.EMPTY_SET
            java.util.Iterator r2 = r2.iterator()
            return r2
        Lb:
            r1 = 1
            if (r0 != r1) goto L16
            Dj.e$b r0 = new Dj.e$b
            java.lang.Object r2 = r2.f2985a
            r0.<init>(r2)
            return r0
        L16:
            r1 = 5
            if (r0 >= r1) goto L28
            Dj.e$a r0 = new Dj.e$a
            java.lang.Object r2 = r2.f2985a
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>"
            kotlin.jvm.internal.l.e(r2, r1)
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            r0.<init>(r2)
            return r0
        L28:
            java.lang.Object r2 = r2.f2985a
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>"
            kotlin.jvm.internal.l.e(r2, r0)
            java.util.Set r2 = kotlin.jvm.internal.J.c(r2)
            java.util.Iterator r2 = r2.iterator()
            return r2
    }
}
