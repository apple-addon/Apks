package Lj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i<K, V> implements java.util.Iterator<Lj.a<V>>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object f11832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lj.d<K, V> f11833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.Object f11834c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f11835d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11836e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11837f;

    public i(java.lang.Object r2, Lj.d<K, V> r3) {
            r1 = this;
            java.lang.String r0 = "builder"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f11832a = r2
            r1.f11833b = r3
            Mj.b r2 = Mj.b.f12592a
            r1.f11834c = r2
            Kj.e<K, Lj.a<V>> r2 = r3.f11823d
            int r2 = r2.f11282e
            r1.f11836e = r2
            return
    }

    public final Lj.a<V> a() {
            r4 = this;
            Lj.d<K, V> r0 = r4.f11833b
            Kj.e<K, Lj.a<V>> r1 = r0.f11823d
            int r1 = r1.f11282e
            int r2 = r4.f11836e
            if (r1 != r2) goto L4c
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L46
            java.lang.Object r1 = r4.f11832a
            r4.f11834c = r1
            r2 = 1
            r4.f11835d = r2
            int r3 = r4.f11837f
            int r3 = r3 + r2
            r4.f11837f = r3
            Kj.e<K, Lj.a<V>> r0 = r0.f11823d
            java.lang.Object r0 = r0.get(r1)
            if (r0 == 0) goto L2b
            Lj.a r0 = (Lj.a) r0
            java.lang.Object r1 = r0.f11810c
            r4.f11832a = r1
            return r0
        L2b:
            java.util.ConcurrentModificationException r0 = new java.util.ConcurrentModificationException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Hash code of a key ("
            r1.<init>(r2)
            java.lang.Object r4 = r4.f11832a
            r1.append(r4)
            java.lang.String r4 = ") has changed after it was added to the persistent map."
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            r0.<init>(r4)
            throw r0
        L46:
            java.util.NoSuchElementException r4 = new java.util.NoSuchElementException
            r4.<init>()
            throw r4
        L4c:
            java.util.ConcurrentModificationException r4 = new java.util.ConcurrentModificationException
            r4.<init>()
            throw r4
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r1 = this;
            int r0 = r1.f11837f
            Lj.d<K, V> r1 = r1.f11833b
            int r1 = r1.c()
            if (r0 >= r1) goto Lc
            r1 = 1
            return r1
        Lc:
            r1 = 0
            return r1
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ java.lang.Object next() {
            r0 = this;
            Lj.a r0 = r0.a()
            return r0
    }

    @Override // java.util.Iterator
    public final void remove() {
            r3 = this;
            boolean r0 = r3.f11835d
            if (r0 == 0) goto L22
            java.lang.Object r0 = r3.f11834c
            Lj.d<K, V> r1 = r3.f11833b
            java.util.Map r2 = kotlin.jvm.internal.J.b(r1)
            r2.remove(r0)
            r0 = 0
            r3.f11834c = r0
            r0 = 0
            r3.f11835d = r0
            Kj.e<K, Lj.a<V>> r0 = r1.f11823d
            int r0 = r0.f11282e
            r3.f11836e = r0
            int r0 = r3.f11837f
            int r0 = r0 + (-1)
            r3.f11837f = r0
            return
        L22:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            r3.<init>()
            throw r3
    }
}
