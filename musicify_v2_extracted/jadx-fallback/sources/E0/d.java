package E0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class d<K, V> extends p042bi.AbstractC3141e<K, V> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final E0.d f3012c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E0.t<K, V> f3013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3014b;

    static {
            E0.d r0 = new E0.d
            E0.t r1 = E0.t.f3036e
            r2 = 0
            r0.<init>(r1, r2)
            E0.d.f3012c = r0
            return
    }

    public d(E0.t<K, V> r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f3013a = r1
            r0.f3014b = r2
            return
    }

    @Override // p042bi.AbstractC3141e
    public final java.util.Set<java.util.Map.Entry<K, V>> b() {
            r1 = this;
            E0.n r0 = new E0.n
            r0.<init>(r1)
            return r0
    }

    @Override // p042bi.AbstractC3141e
    public final java.util.Set c() {
            r1 = this;
            E0.p r0 = new E0.p
            r0.<init>(r1)
            return r0
    }

    @Override // java.util.Map
    public boolean containsKey(java.lang.Object r3) {
            r2 = this;
            r0 = 0
            if (r3 == 0) goto L8
            int r1 = r3.hashCode()
            goto L9
        L8:
            r1 = r0
        L9:
            E0.t<K, V> r2 = r2.f3013a
            boolean r2 = r2.d(r1, r0, r3)
            return r2
    }

    @Override // p042bi.AbstractC3141e
    public final int d() {
            r0 = this;
            int r0 = r0.f3014b
            return r0
    }

    @Override // p042bi.AbstractC3141e
    public final java.util.Collection f() {
            r1 = this;
            E0.r r0 = new E0.r
            r0.<init>(r1)
            return r0
    }

    @Override // java.util.Map
    public V get(java.lang.Object r3) {
            r2 = this;
            r0 = 0
            if (r3 == 0) goto L8
            int r1 = r3.hashCode()
            goto L9
        L8:
            r1 = r0
        L9:
            E0.t<K, V> r2 = r2.f3013a
            java.lang.Object r2 = r2.g(r1, r0, r3)
            return r2
    }

    public final E0.d h(java.lang.Object r4, F0.a r5) {
            r3 = this;
            r0 = 0
            if (r4 == 0) goto L8
            int r1 = r4.hashCode()
            goto L9
        L8:
            r1 = r0
        L9:
            E0.t<K, V> r2 = r3.f3013a
            E0.t$a r4 = r2.u(r1, r0, r4, r5)
            if (r4 != 0) goto L12
            return r3
        L12:
            E0.d r5 = new E0.d
            E0.t<K, V> r0 = r4.f3041a
            int r4 = r4.f3042b
            int r3 = r3.f3014b
            int r3 = r3 + r4
            r5.<init>(r0, r3)
            return r5
    }
}
