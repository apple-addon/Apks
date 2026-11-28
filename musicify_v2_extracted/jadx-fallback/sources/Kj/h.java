package Kj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h<K, V> implements java.util.Iterator<java.util.Map.Entry<K, V>>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Kj.f<K, V, java.util.Map.Entry<K, V>> f11293a;

    public h(Kj.e<K, V> r5) {
            r4 = this;
            java.lang.String r0 = "builder"
            kotlin.jvm.internal.l.g(r5, r0)
            r4.<init>()
            r0 = 8
            E0.u[] r1 = new E0.u[r0]
            r2 = 0
        Ld:
            if (r2 >= r0) goto L19
            Kj.v r3 = new Kj.v
            r3.<init>(r4)
            r1[r2] = r3
            int r2 = r2 + 1
            goto Ld
        L19:
            Kj.f r0 = new Kj.f
            r0.<init>(r5, r1)
            r4.f11293a = r0
            return
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r0 = this;
            Kj.f<K, V, java.util.Map$Entry<K, V>> r0 = r0.f11293a
            boolean r0 = r0.f3017c
            return r0
    }

    @Override // java.util.Iterator
    public final java.lang.Object next() {
            r0 = this;
            Kj.f<K, V, java.util.Map$Entry<K, V>> r0 = r0.f11293a
            java.lang.Object r0 = r0.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            return r0
    }

    @Override // java.util.Iterator
    public final void remove() {
            r0 = this;
            Kj.f<K, V, java.util.Map$Entry<K, V>> r0 = r0.f11293a
            r0.remove()
            return
    }
}
