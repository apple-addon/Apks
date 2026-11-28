package Kj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c<K, V> extends Kj.b<K, V> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Kj.h<K, V> f11269c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public V f11270d;

    public c(Kj.h<K, V> r2, K r3, V r4) {
            r1 = this;
            java.lang.String r0 = "parentIterator"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r3, r4)
            r1.f11269c = r2
            r1.f11270d = r4
            return
    }

    @Override // Kj.b, java.util.Map.Entry
    public final V getValue() {
            r0 = this;
            V r0 = r0.f11270d
            return r0
    }

    @Override // Kj.b, java.util.Map.Entry
    public final V setValue(V r6) {
            r5 = this;
            V r0 = r5.f11270d
            r5.f11270d = r6
            Kj.h<K, V> r1 = r5.f11269c
            Kj.f<K, V, java.util.Map$Entry<K, V>> r1 = r1.f11293a
            Kj.e<K, V> r2 = r1.f11288e
            K r5 = r5.f11267a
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
            Kj.s<K, V> r4 = r2.f11280c
            r1.f(r6, r4, r3, r5)
            goto L42
        L39:
            java.util.NoSuchElementException r5 = new java.util.NoSuchElementException
            r5.<init>()
            throw r5
        L3f:
            r2.put(r5, r6)
        L42:
            int r5 = r2.f11282e
            r1.f11291h = r5
            return r0
    }
}
