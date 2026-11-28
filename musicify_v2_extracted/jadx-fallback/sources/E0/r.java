package E0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r<K, V> extends p042bi.AbstractC3137a<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E0.d<K, V> f3035a;

    public r(E0.d<K, V> r1) {
            r0 = this;
            r0.<init>()
            r0.f3035a = r1
            return
    }

    @Override // p042bi.AbstractC3137a, java.util.Collection, java.util.List
    public final boolean contains(java.lang.Object r1) {
            r0 = this;
            E0.d<K, V> r0 = r0.f3035a
            boolean r0 = r0.containsValue(r1)
            return r0
    }

    @Override // p042bi.AbstractC3137a
    public final int d() {
            r0 = this;
            E0.d<K, V> r0 = r0.f3035a
            int r0 = r0.d()
            return r0
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final java.util.Iterator<V> iterator() {
            r6 = this;
            E0.s r0 = new E0.s
            E0.d<K, V> r6 = r6.f3035a
            E0.t<K, V> r6 = r6.f3013a
            r1 = 8
            E0.u[] r2 = new E0.u[r1]
            r3 = 0
        Lb:
            if (r3 >= r1) goto L18
            E0.z r4 = new E0.z
            r5 = 0
            r4.<init>(r5)
            r2[r3] = r4
            int r3 = r3 + 1
            goto Lb
        L18:
            r0.<init>(r6, r2)
            return r0
    }
}
