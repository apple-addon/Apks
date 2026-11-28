package p042bi;

/* JADX INFO: renamed from: bi.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC3141e<K, V> implements java.util.Map<K, V>, p328pi.a {
    public abstract java.util.Set<java.util.Map.Entry<K, V>> b();

    public abstract java.util.Set<K> c();

    @Override // java.util.Map
    public final void clear() {
            r1 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r1.<init>(r0)
            throw r1
    }

    @Override // java.util.Map
    public boolean containsValue(java.lang.Object r2) {
            r1 = this;
            java.util.Set r1 = r1.b()
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto Lb
            goto L27
        Lb:
            java.util.Iterator r1 = r1.iterator()
        Lf:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L27
            java.lang.Object r0 = r1.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r0 = r0.getValue()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 == 0) goto Lf
            r1 = 1
            return r1
        L27:
            r1 = 0
            return r1
    }

    public abstract int d();

    @Override // java.util.Map
    public final /* bridge */ java.util.Set<java.util.Map.Entry<K, V>> entrySet() {
            r0 = this;
            java.util.Set r0 = r0.b()
            return r0
    }

    @Override // java.util.Map
    public boolean equals(java.lang.Object r6) {
            r5 = this;
            r0 = 1
            if (r6 != r5) goto L4
            return r0
        L4:
            boolean r1 = r6 instanceof java.util.Map
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            int r1 = r5.d()
            java.util.Map r6 = (java.util.Map) r6
            int r3 = r6.size()
            if (r1 == r3) goto L17
            return r2
        L17:
            java.util.Set r6 = r6.entrySet()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            boolean r1 = r6 instanceof java.util.Collection
            if (r1 == 0) goto L2b
            r1 = r6
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L2b
            return r0
        L2b:
            java.util.Iterator r6 = r6.iterator()
        L2f:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L5a
            java.lang.Object r1 = r6.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            if (r1 != 0) goto L3e
            goto L59
        L3e:
            java.lang.Object r3 = r1.getKey()
            java.lang.Object r1 = r1.getValue()
            java.lang.Object r4 = r5.get(r3)
            boolean r1 = kotlin.jvm.internal.l.c(r1, r4)
            if (r1 != 0) goto L51
            goto L59
        L51:
            if (r4 != 0) goto L2f
            boolean r1 = r5.containsKey(r3)
            if (r1 != 0) goto L2f
        L59:
            return r2
        L5a:
            return r0
    }

    public abstract java.util.Collection<V> f();

    @Override // java.util.Map
    public int hashCode() {
            r0 = this;
            java.util.Set r0 = r0.b()
            int r0 = r0.hashCode()
            return r0
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
            r0 = this;
            int r0 = r0.d()
            if (r0 != 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // java.util.Map
    public final /* bridge */ java.util.Set<K> keySet() {
            r0 = this;
            java.util.Set r0 = r0.c()
            return r0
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
    public final V remove(java.lang.Object r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
            r0 = this;
            int r0 = r0.d()
            return r0
    }

    public final java.lang.String toString() {
            r6 = this;
            java.util.Set r0 = r6.b()
            bi.d r4 = new bi.d
            r1 = 0
            r4.<init>(r6, r1)
            java.lang.String r2 = "{"
            java.lang.String r3 = "}"
            java.lang.String r1 = ", "
            r5 = 24
            java.lang.String r6 = p042bi.v.j0(r0, r1, r2, r3, r4, r5)
            return r6
    }

    @Override // java.util.Map
    public final /* bridge */ java.util.Collection<V> values() {
            r0 = this;
            java.util.Collection r0 = r0.f()
            return r0
    }
}
