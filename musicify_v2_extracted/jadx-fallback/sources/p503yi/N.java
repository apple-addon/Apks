package p503yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N<D, E, V> extends p503yi.Z<D, E, V> implements p445vi.h {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final java.lang.Object f85668M;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<D, E, V> extends yi.a0.c<V> implements p308oi.q {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final p503yi.N<D, E, V> f85669k;

        public a(p503yi.N<D, E, V> r2) {
                r1 = this;
                java.lang.String r0 = "property"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f85669k = r2
                return
        }

        @Override // vi.l.a
        public final p445vi.l g() {
                r0 = this;
                yi.N<D, E, V> r0 = r0.f85669k
                return r0
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3) {
                r0 = this;
                yi.N<D, E, V> r0 = r0.f85669k
                java.lang.Object r0 = r0.f85668M
                java.lang.Object r0 = r0.getValue()
                yi.N$a r0 = (yi.N.a) r0
                java.lang.Object[] r1 = new java.lang.Object[]{r1, r2, r3}
                r0.call(r1)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }

        @Override // yi.a0.a
        public final p503yi.a0 w() {
                r0 = this;
                yi.N<D, E, V> r0 = r0.f85669k
                return r0
        }
    }

    public N(p503yi.E r2, Hi.T r3) {
            r1 = this;
            java.lang.String r0 = "container"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>(r2, r3)
            ai.m r2 = p020ai.m.PUBLICATION
            yi.M r3 = new yi.M
            r3.<init>(r1)
            ai.k r2 = p020ai.l.a(r2, r3)
            r1.f85668M = r2
            return
    }

    @Override // p445vi.h
    public final vi.h.a e() {
            r0 = this;
            java.lang.Object r0 = r0.f85668M
            java.lang.Object r0 = r0.getValue()
            yi.N$a r0 = (yi.N.a) r0
            return r0
    }
}
