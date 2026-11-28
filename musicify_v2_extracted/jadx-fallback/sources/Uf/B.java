package Uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class B<K, V> extends Uf.G<K, V> {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<K, V> extends Uf.G.a<K, V> {
        @Override // Uf.G.a
        @java.lang.Deprecated
        public final Uf.G b() {
                r1 = this;
                java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
                java.lang.String r0 = "Not supported for bimaps"
                r1.<init>(r0)
                throw r1
        }

        @Override // Uf.G.a
        public final /* bridge */ /* synthetic */ Uf.G c() {
                r0 = this;
                Uf.k0 r0 = r0.g()
                return r0
        }

        @Override // Uf.G.a
        public final Uf.G.a d(java.lang.Object r1, java.lang.Object r2) {
                r0 = this;
                super.d(r1, r2)
                return r0
        }

        @Override // Uf.G.a
        public final Uf.G.a e(java.lang.Iterable r1) {
                r0 = this;
                super.e(r1)
                return r0
        }

        @Override // Uf.G.a
        public final Uf.G.a f(java.util.Map r1) {
                r0 = this;
                super.f(r1)
                return r0
        }

        public final Uf.k0 g() {
                r2 = this;
                int r0 = r2.f22680b
                if (r0 != 0) goto L7
                Uf.k0<java.lang.Object, java.lang.Object> r2 = Uf.k0.f22814j
                return r2
            L7:
                Uf.k0 r0 = new Uf.k0
                java.lang.Object[] r1 = r2.f22679a
                int r2 = r2.f22680b
                r0.<init>(r2, r1)
                return r0
        }

        public final void h(p509z3.N r1, java.lang.String r2) {
                r0 = this;
                super.d(r1, r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b<K, V> extends Uf.G.b<K, V> {
        private static final long serialVersionUID = 0;

        @Override // Uf.G.b
        public final Uf.G.a a(int r1) {
                r0 = this;
                Uf.B$a r0 = new Uf.B$a
                r0.<init>(r1)
                return r0
        }
    }

    @Override // Uf.G
    public final Uf.C f() {
            r1 = this;
            java.lang.AssertionError r1 = new java.lang.AssertionError
            java.lang.String r0 = "should never be called"
            r1.<init>(r0)
            throw r1
    }

    @Override // Uf.G
    public final Uf.C i() {
            r0 = this;
            Uf.k0 r0 = r0.j()
            Uf.L r0 = r0.h()
            return r0
    }

    public abstract Uf.k0 j();

    @Override // Uf.G, java.util.Map
    public final java.util.Collection values() {
            r0 = this;
            Uf.k0 r0 = r0.j()
            Uf.L r0 = r0.h()
            return r0
    }

    @Override // Uf.G
    public java.lang.Object writeReplace() {
            r1 = this;
            Uf.B$b r0 = new Uf.B$b
            r0.<init>(r1)
            return r0
    }
}
