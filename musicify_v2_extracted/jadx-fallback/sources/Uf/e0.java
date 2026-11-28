package Uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class e0<K, V1, V2> extends Uf.AbstractC2484j<K, V2> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Uf.Z<K, V1> f22775e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Uf.X f22776f;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Uf.Y.b<K, java.util.Collection<V1>, java.util.Collection<V2>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Uf.e0 f22777a;

        public a(Uf.e0 r1) {
                r0 = this;
                r0.<init>()
                r0.f22777a = r1
                return
        }

        @Override // Uf.Y.b
        public final java.lang.Object a(java.lang.Object r2, java.lang.Object r3) {
                r1 = this;
                java.util.Collection r3 = (java.util.Collection) r3
                Uf.e0 r1 = r1.f22777a
                Uf.d0 r1 = (Uf.d0) r1
                r1.getClass()
                java.util.List r3 = (java.util.List) r3
                Uf.X r1 = r1.f22776f
                Uf.T r0 = new Uf.T
                r0.<init>(r1, r2)
                java.util.AbstractList r1 = Uf.S.a(r0, r3)
                return r1
        }
    }

    public e0(Uf.Z r1, Uf.X r2) {
            r0 = this;
            r0.<init>()
            r1.getClass()
            r0.f22775e = r1
            r0.f22776f = r2
            return
    }

    @Override // Uf.Z
    public final void clear() {
            r0 = this;
            Uf.Z<K, V1> r0 = r0.f22775e
            r0.clear()
            return
    }

    @Override // Uf.AbstractC2484j
    public final java.util.Map<K, java.util.Collection<V2>> e() {
            r2 = this;
            Uf.Z<K, V1> r0 = r2.f22775e
            java.util.Map r0 = r0.b()
            Uf.e0$a r1 = new Uf.e0$a
            r1.<init>(r2)
            Uf.Y$e r2 = new Uf.Y$e
            r2.<init>(r0, r1)
            return r2
    }

    @Override // Uf.AbstractC2484j
    public final java.util.Collection<java.util.Map.Entry<K, V2>> f() {
            r1 = this;
            Uf.j$a r0 = new Uf.j$a
            r0.<init>(r1)
            return r0
    }

    @Override // Uf.AbstractC2484j
    public final java.util.Set<K> g() {
            r0 = this;
            Uf.Z<K, V1> r0 = r0.f22775e
            java.util.Set r0 = r0.keySet()
            return r0
    }

    @Override // Uf.Z
    public java.util.Collection<V2> get(K r1) {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // Uf.AbstractC2484j
    public final java.util.Iterator<java.util.Map.Entry<K, V2>> h() {
            r2 = this;
            Uf.Z<K, V1> r0 = r2.f22775e
            java.util.Collection r0 = r0.a()
            java.util.Iterator r0 = r0.iterator()
            Uf.X r2 = r2.f22776f
            Uf.V r1 = new Uf.V
            r1.<init>(r2)
            Uf.O r2 = new Uf.O
            r2.<init>(r0, r1)
            return r2
    }

    @Override // Uf.AbstractC2484j, Uf.Z
    public final boolean remove(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            java.util.Collection r0 = r0.get(r1)
            boolean r0 = r0.remove(r2)
            return r0
    }

    @Override // Uf.Z
    public final int size() {
            r0 = this;
            Uf.Z<K, V1> r0 = r0.f22775e
            int r0 = r0.size()
            return r0
    }
}
