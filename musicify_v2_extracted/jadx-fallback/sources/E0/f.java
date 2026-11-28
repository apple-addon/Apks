package E0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class f<K, V> extends p042bi.AbstractC3144h<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public E0.d<K, V> f3019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Bh.b f3020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public E0.t<K, V> f3021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public V f3022d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3023e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3024f;

    public f() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // p042bi.AbstractC3144h
    public final java.util.Set<java.util.Map.Entry<K, V>> a() {
            r1 = this;
            E0.h r0 = new E0.h
            r0.<init>(r1)
            return r0
    }

    @Override // p042bi.AbstractC3144h
    public final java.util.Set<K> b() {
            r1 = this;
            E0.j r0 = new E0.j
            r0.<init>(r1)
            return r0
    }

    @Override // p042bi.AbstractC3144h
    public final int c() {
            r0 = this;
            int r0 = r0.f3024f
            return r0
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
            r1 = this;
            E0.t r0 = E0.t.f3036e
            r1.f3021c = r0
            r0 = 0
            r1.h(r0)
            return
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(java.lang.Object r3) {
            r2 = this;
            E0.t<K, V> r2 = r2.f3021c
            r0 = 0
            if (r3 == 0) goto La
            int r1 = r3.hashCode()
            goto Lb
        La:
            r1 = r0
        Lb:
            boolean r2 = r2.d(r1, r0, r3)
            return r2
    }

    @Override // p042bi.AbstractC3144h
    public final java.util.Collection<V> d() {
            r1 = this;
            E0.l r0 = new E0.l
            r0.<init>(r1)
            return r0
    }

    public E0.d<K, V> f() {
            r3 = this;
            E0.t<K, V> r0 = r3.f3021c
            E0.d<K, V> r1 = r3.f3019a
            E0.t<K, V> r2 = r1.f3013a
            if (r0 != r2) goto L9
            goto L1c
        L9:
            Bh.b r0 = new Bh.b
            r1 = 1
            r0.<init>(r1)
            r3.f3020b = r0
            E0.d r1 = new E0.d
            E0.t<K, V> r0 = r3.f3021c
            int r2 = r3.c()
            r1.<init>(r0, r2)
        L1c:
            r3.f3019a = r1
            return r1
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(java.lang.Object r3) {
            r2 = this;
            E0.t<K, V> r2 = r2.f3021c
            r0 = 0
            if (r3 == 0) goto La
            int r1 = r3.hashCode()
            goto Lb
        La:
            r1 = r0
        Lb:
            java.lang.Object r2 = r2.g(r1, r0, r3)
            return r2
    }

    public final void h(int r1) {
            r0 = this;
            r0.f3024f = r1
            int r1 = r0.f3023e
            int r1 = r1 + 1
            r0.f3023e = r1
            return
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V put(K r8, V r9) {
            r7 = this;
            r0 = 0
            r7.f3022d = r0
            E0.t<K, V> r1 = r7.f3021c
            if (r8 == 0) goto Ld
            int r0 = r8.hashCode()
        Lb:
            r2 = r0
            goto Lf
        Ld:
            r0 = 0
            goto Lb
        Lf:
            r5 = 0
            r6 = r7
            r3 = r8
            r4 = r9
            E0.t r7 = r1.l(r2, r3, r4, r5, r6)
            r6.f3021c = r7
            V r7 = r6.f3022d
            return r7
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(java.util.Map<? extends K, ? extends V> r7) {
            r6 = this;
            boolean r0 = r7 instanceof E0.d
            r1 = 0
            if (r0 == 0) goto L9
            r0 = r7
            E0.d r0 = (E0.d) r0
            goto La
        L9:
            r0 = r1
        La:
            if (r0 != 0) goto L1c
            boolean r0 = r7 instanceof E0.f
            if (r0 == 0) goto L14
            r0 = r7
            E0.f r0 = (E0.f) r0
            goto L15
        L14:
            r0 = r1
        L15:
            if (r0 == 0) goto L1d
            E0.d r1 = r0.f()
            goto L1d
        L1c:
            r1 = r0
        L1d:
            if (r1 == 0) goto L42
            G0.a r7 = new G0.a
            r0 = 0
            r7.<init>(r0)
            int r2 = r6.f3024f
            E0.t<K, V> r3 = r6.f3021c
            E0.t<K, V> r4 = r1.f3013a
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>"
            kotlin.jvm.internal.l.e(r4, r5)
            E0.t r0 = r3.m(r4, r0, r7, r6)
            r6.f3021c = r0
            int r0 = r1.f3014b
            int r0 = r0 + r2
            int r7 = r7.f4530a
            int r0 = r0 - r7
            if (r2 == r0) goto L41
            r6.h(r0)
        L41:
            return
        L42:
            super.putAll(r7)
            return
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(java.lang.Object r4) {
            r3 = this;
            r0 = 0
            r3.f3022d = r0
            E0.t<K, V> r0 = r3.f3021c
            r1 = 0
            if (r4 == 0) goto Ld
            int r2 = r4.hashCode()
            goto Le
        Ld:
            r2 = r1
        Le:
            E0.t r4 = r0.n(r2, r4, r1, r3)
            if (r4 != 0) goto L16
            E0.t r4 = E0.t.f3036e
        L16:
            r3.f3021c = r4
            V r3 = r3.f3022d
            return r3
    }

    @Override // java.util.Map
    public final boolean remove(java.lang.Object r9, java.lang.Object r10) {
            r8 = this;
            int r0 = r8.c()
            E0.t<K, V> r1 = r8.f3021c
            r7 = 0
            if (r9 == 0) goto Le
            int r2 = r9.hashCode()
            goto Lf
        Le:
            r2 = r7
        Lf:
            r5 = 0
            r6 = r8
            r3 = r9
            r4 = r10
            E0.t r8 = r1.o(r2, r3, r4, r5, r6)
            if (r8 != 0) goto L1b
            E0.t r8 = E0.t.f3036e
        L1b:
            r6.f3021c = r8
            int r8 = r6.c()
            if (r0 == r8) goto L25
            r8 = 1
            return r8
        L25:
            return r7
    }
}
