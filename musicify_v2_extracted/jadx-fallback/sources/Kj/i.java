package Kj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i<K, V> extends p042bi.AbstractC3145i<K> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Kj.e<K, V> f11294a;

    public i(Kj.e<K, V> r2) {
            r1 = this;
            java.lang.String r0 = "builder"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f11294a = r2
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(K r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
            r0 = this;
            Kj.e<K, V> r0 = r0.f11294a
            r0.clear()
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(java.lang.Object r1) {
            r0 = this;
            Kj.e<K, V> r0 = r0.f11294a
            boolean r0 = r0.containsKey(r1)
            return r0
    }

    @Override // p042bi.AbstractC3145i
    public final int d() {
            r0 = this;
            Kj.e<K, V> r0 = r0.f11294a
            int r0 = r0.c()
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final java.util.Iterator<K> iterator() {
            r6 = this;
            Kj.j r0 = new Kj.j
            java.lang.String r1 = "builder"
            Kj.e<K, V> r6 = r6.f11294a
            kotlin.jvm.internal.l.g(r6, r1)
            r1 = 8
            E0.u[] r2 = new E0.u[r1]
            r3 = 0
        Le:
            if (r3 >= r1) goto L1b
            Kj.u r4 = new Kj.u
            r5 = 1
            r4.<init>(r5)
            r2[r3] = r4
            int r3 = r3 + 1
            goto Le
        L1b:
            r0.<init>(r6, r2)
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(java.lang.Object r2) {
            r1 = this;
            Kj.e<K, V> r1 = r1.f11294a
            boolean r0 = r1.containsKey(r2)
            if (r0 == 0) goto Ld
            r1.remove(r2)
            r1 = 1
            return r1
        Ld:
            r1 = 0
            return r1
    }
}
