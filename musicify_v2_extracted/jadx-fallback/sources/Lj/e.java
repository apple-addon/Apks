package Lj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e<K, V> extends Kj.a<java.util.Map.Entry<K, V>, K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lj.d<K, V> f11828a;

    public e(Lj.d<K, V> r2) {
            r1 = this;
            java.lang.String r0 = "builder"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f11828a = r2
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(java.lang.Object r1) {
            r0 = this;
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.String r0 = "element"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
            r0 = this;
            Lj.d<K, V> r0 = r0.f11828a
            r0.clear()
            return
    }

    @Override // p042bi.AbstractC3145i
    public final int d() {
            r0 = this;
            Lj.d<K, V> r0 = r0.f11828a
            int r0 = r0.c()
            return r0
    }

    @Override // Kj.a
    public final boolean e(java.util.Map.Entry<? extends K, ? extends V> r2) {
            r1 = this;
            java.lang.String r0 = "element"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "map"
            Lj.d<K, V> r1 = r1.f11828a
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.Object r0 = r2.getKey()
            java.lang.Object r0 = r1.get(r0)
            if (r0 == 0) goto L1f
            java.lang.Object r1 = r2.getValue()
            boolean r1 = r0.equals(r1)
            goto L32
        L1f:
            java.lang.Object r0 = r2.getValue()
            if (r0 != 0) goto L31
            java.lang.Object r2 = r2.getKey()
            boolean r1 = r1.containsKey(r2)
            if (r1 == 0) goto L31
            r1 = 1
            goto L32
        L31:
            r1 = 0
        L32:
            return r1
    }

    @Override // Kj.a
    public final boolean f(java.util.Map.Entry<? extends K, ? extends V> r2) {
            r1 = this;
            java.lang.String r0 = "element"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object r0 = r2.getKey()
            java.lang.Object r2 = r2.getValue()
            Lj.d<K, V> r1 = r1.f11828a
            boolean r1 = r1.remove(r0, r2)
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final java.util.Iterator<java.util.Map.Entry<K, V>> iterator() {
            r1 = this;
            Lj.f r0 = new Lj.f
            Lj.d<K, V> r1 = r1.f11828a
            r0.<init>(r1)
            return r0
    }
}
