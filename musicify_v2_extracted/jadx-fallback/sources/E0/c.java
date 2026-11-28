package E0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c<K, V> extends E0.b<K, V> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final E0.i<K, V> f3010c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public V f3011d;

    public c(E0.i<K, V> r1, K r2, V r3) {
            r0 = this;
            r0.<init>(r2, r3)
            r0.f3010c = r1
            r0.f3011d = r3
            return
    }

    @Override // E0.b, java.util.Map.Entry
    public final V getValue() {
            r0 = this;
            V r0 = r0.f3011d
            return r0
    }

    @Override // E0.b, java.util.Map.Entry
    public final V setValue(V r6) {
            r5 = this;
            V r0 = r5.f3011d
            r5.f3011d = r6
            E0.i<K, V> r1 = r5.f3010c
            E0.g<K, V, java.util.Map$Entry<K, V>> r1 = r1.f3030a
            E0.f<K, V> r2 = r1.f3025e
            K r5 = r5.f3008a
            boolean r3 = r2.containsKey(r5)
            if (r3 != 0) goto L13
            return r0
        L13:
            boolean r3 = r1.f3017c
            if (r3 == 0) goto L3f
            if (r3 == 0) goto L39
            java.lang.Object[] r3 = r1.f3018d
            E0.u[] r3 = (E0.u[]) r3
            int r4 = r1.f3016b
            r3 = r3[r4]
            java.lang.Object[] r4 = r3.f3044b
            int r3 = r3.f3046d
            r3 = r4[r3]
            r2.put(r5, r6)
            r5 = 0
            if (r3 == 0) goto L32
            int r6 = r3.hashCode()
            goto L33
        L32:
            r6 = r5
        L33:
            E0.t<K, V> r4 = r2.f3021c
            r1.f(r6, r4, r3, r5)
            goto L42
        L39:
            java.util.NoSuchElementException r5 = new java.util.NoSuchElementException
            r5.<init>()
            throw r5
        L3f:
            r2.put(r5, r6)
        L42:
            int r5 = r2.f3023e
            r1.f3028h = r5
            return r0
    }
}
