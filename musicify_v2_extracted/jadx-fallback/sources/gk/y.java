package gk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p044bk.h(with = gk.A.class)
public final class y extends gk.l implements java.util.Map<java.lang.String, gk.l>, p328pi.a {
    public static final gk.y.a Companion = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.Map<java.lang.String, gk.l> f58943a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public a() {
                r0 = this;
                r0.<init>()
                return
        }

        public final p044bk.c<gk.y> serializer() {
                r0 = this;
                gk.A r0 = gk.A.f58892a
                return r0
        }
    }

    static {
            gk.y$a r0 = new gk.y$a
            r0.<init>()
            gk.y.Companion = r0
            return
    }

    public y(java.util.Map<java.lang.String, ? extends gk.l> r2) {
            r1 = this;
            java.lang.String r0 = "content"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f58943a = r2
            return
    }

    @Override // java.util.Map
    public final void clear() {
            r1 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r1.<init>(r0)
            throw r1
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ gk.l compute(java.lang.String r1, java.util.function.BiFunction<? super java.lang.String, ? super gk.l, ? extends gk.l> r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ gk.l computeIfAbsent(java.lang.String r1, java.util.function.Function<? super java.lang.String, ? extends gk.l> r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ gk.l computeIfPresent(java.lang.String r1, java.util.function.BiFunction<? super java.lang.String, ? super gk.l, ? extends gk.l> r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Map
    public final boolean containsKey(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof java.lang.String
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L6:
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Map<java.lang.String, gk.l> r1 = r1.f58943a
            boolean r1 = r1.containsKey(r2)
            return r1
    }

    @Override // java.util.Map
    public final boolean containsValue(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof gk.l
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L6:
            gk.l r2 = (gk.l) r2
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Map<java.lang.String, gk.l> r1 = r1.f58943a
            boolean r1 = r1.containsValue(r2)
            return r1
    }

    public final gk.l d(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Map<java.lang.String, gk.l> r1 = r1.f58943a
            java.lang.Object r1 = r1.get(r2)
            gk.l r1 = (gk.l) r1
            return r1
    }

    @Override // java.util.Map
    public final java.util.Set<java.util.Map.Entry<java.lang.String, gk.l>> entrySet() {
            r0 = this;
            java.util.Map<java.lang.String, gk.l> r0 = r0.f58943a
            java.util.Set r0 = r0.entrySet()
            return r0
    }

    @Override // java.util.Map
    public final boolean equals(java.lang.Object r1) {
            r0 = this;
            java.util.Map<java.lang.String, gk.l> r0 = r0.f58943a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            return r0
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ gk.l get(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof java.lang.String
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L6:
            java.lang.String r2 = (java.lang.String) r2
            gk.l r1 = r1.d(r2)
            return r1
    }

    @Override // java.util.Map
    public final int hashCode() {
            r0 = this;
            java.util.Map<java.lang.String, gk.l> r0 = r0.f58943a
            int r0 = r0.hashCode()
            return r0
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
            r0 = this;
            java.util.Map<java.lang.String, gk.l> r0 = r0.f58943a
            boolean r0 = r0.isEmpty()
            return r0
    }

    @Override // java.util.Map
    public final java.util.Set<java.lang.String> keySet() {
            r0 = this;
            java.util.Map<java.lang.String, gk.l> r0 = r0.f58943a
            java.util.Set r0 = r0.keySet()
            return r0
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ gk.l merge(java.lang.String r1, gk.l r2, java.util.function.BiFunction<? super gk.l, ? super gk.l, ? extends gk.l> r3) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ gk.l put(java.lang.String r1, gk.l r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Map
    public final void putAll(java.util.Map<? extends java.lang.String, ? extends gk.l> r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ gk.l putIfAbsent(java.lang.String r1, gk.l r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Map
    public final gk.l remove(java.lang.Object r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Map
    public final boolean remove(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ gk.l replace(java.lang.String r1, gk.l r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ boolean replace(java.lang.String r1, gk.l r2, gk.l r3) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Map
    public final void replaceAll(java.util.function.BiFunction<? super java.lang.String, ? super gk.l, ? extends gk.l> r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Map
    public final int size() {
            r0 = this;
            java.util.Map<java.lang.String, gk.l> r0 = r0.f58943a
            int r0 = r0.size()
            return r0
    }

    public final java.lang.String toString() {
            r6 = this;
            java.util.Map<java.lang.String, gk.l> r6 = r6.f58943a
            java.util.Set r6 = r6.entrySet()
            r0 = r6
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            Q7.b r4 = new Q7.b
            r6 = 7
            r4.<init>(r6)
            java.lang.String r2 = "{"
            java.lang.String r3 = "}"
            java.lang.String r1 = ","
            r5 = 24
            java.lang.String r6 = p042bi.v.j0(r0, r1, r2, r3, r4, r5)
            return r6
    }

    @Override // java.util.Map
    public final java.util.Collection<gk.l> values() {
            r0 = this;
            java.util.Map<java.lang.String, gk.l> r0 = r0.f58943a
            java.util.Collection r0 = r0.values()
            return r0
    }
}
