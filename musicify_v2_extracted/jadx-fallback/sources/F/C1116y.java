package F;

/* JADX INFO: renamed from: F.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1116y<K, V> implements java.util.Map<K, V>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F.V<K, V> f3687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public F.C1096d<K, V> f3688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public F.C1107o<K, V> f3689c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public F.g0<K, V> f3690d;

    public C1116y(F.V<K, V> r2) {
            r1 = this;
            java.lang.String r0 = "parent"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f3687a = r2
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
    public final V compute(K r1, java.util.function.BiFunction<? super K, ? super V, ? extends V> r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Map
    public final V computeIfAbsent(K r1, java.util.function.Function<? super K, ? extends V> r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Map
    public final V computeIfPresent(K r1, java.util.function.BiFunction<? super K, ? super V, ? extends V> r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Map
    public final boolean containsKey(java.lang.Object r1) {
            r0 = this;
            F.V<K, V> r0 = r0.f3687a
            boolean r0 = r0.b(r1)
            return r0
    }

    @Override // java.util.Map
    public final boolean containsValue(java.lang.Object r1) {
            r0 = this;
            F.V<K, V> r0 = r0.f3687a
            boolean r0 = r0.c(r1)
            return r0
    }

    @Override // java.util.Map
    public final java.util.Set<java.util.Map.Entry<K, V>> entrySet() {
            r2 = this;
            F.d<K, V> r0 = r2.f3688b
            if (r0 == 0) goto L5
            return r0
        L5:
            F.d r0 = new F.d
            F.V<K, V> r1 = r2.f3687a
            r0.<init>(r1)
            r2.f3688b = r0
            return r0
    }

    @Override // java.util.Map
    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L4
            r2 = 1
            return r2
        L4:
            if (r3 == 0) goto L1a
            java.lang.Class r0 = r3.getClass()
            java.lang.Class<F.y> r1 = F.C1116y.class
            if (r1 == r0) goto Lf
            goto L1a
        Lf:
            F.y r3 = (F.C1116y) r3
            F.V<K, V> r2 = r2.f3687a
            F.V<K, V> r3 = r3.f3687a
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            return r2
        L1a:
            r2 = 0
            return r2
    }

    @Override // java.util.Map
    public final V get(java.lang.Object r1) {
            r0 = this;
            F.V<K, V> r0 = r0.f3687a
            java.lang.Object r0 = r0.d(r1)
            return r0
    }

    @Override // java.util.Map
    public final int hashCode() {
            r0 = this;
            F.V<K, V> r0 = r0.f3687a
            int r0 = r0.hashCode()
            return r0
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
            r0 = this;
            F.V<K, V> r0 = r0.f3687a
            boolean r0 = r0.e()
            return r0
    }

    @Override // java.util.Map
    public final java.util.Set<K> keySet() {
            r2 = this;
            F.o<K, V> r0 = r2.f3689c
            if (r0 == 0) goto L5
            return r0
        L5:
            F.o r0 = new F.o
            F.V<K, V> r1 = r2.f3687a
            r0.<init>(r1)
            r2.f3689c = r0
            return r0
    }

    @Override // java.util.Map
    public final V merge(K r1, V r2, java.util.function.BiFunction<? super V, ? super V, ? extends V> r3) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Map
    public final V put(K r1, V r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Map
    public final void putAll(java.util.Map<? extends K, ? extends V> r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Map
    public final V putIfAbsent(K r1, V r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Map
    public final V remove(java.lang.Object r1) {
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
    public final V replace(K r1, V r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Map
    public final boolean replace(K r1, V r2, V r3) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Map
    public final void replaceAll(java.util.function.BiFunction<? super K, ? super V, ? extends V> r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Map
    public final int size() {
            r0 = this;
            F.V<K, V> r0 = r0.f3687a
            int r0 = r0.f3551e
            return r0
    }

    public final java.lang.String toString() {
            r0 = this;
            F.V<K, V> r0 = r0.f3687a
            java.lang.String r0 = r0.toString()
            return r0
    }

    @Override // java.util.Map
    public final java.util.Collection<V> values() {
            r2 = this;
            F.g0<K, V> r0 = r2.f3690d
            if (r0 == 0) goto L5
            return r0
        L5:
            F.g0 r0 = new F.g0
            F.V<K, V> r1 = r2.f3687a
            r0.<init>(r1)
            r2.f3690d = r0
            return r0
    }
}
