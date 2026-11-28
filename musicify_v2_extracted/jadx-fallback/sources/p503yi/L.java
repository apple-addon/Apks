package p503yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class L<T, V> extends p503yi.Y<T, V> implements p445vi.j<T, V> {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final java.lang.Object f85665M;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T, V> extends yi.a0.c<V> implements vi.j.a<T, V> {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final p503yi.L<T, V> f85666k;

        public a(p503yi.L<T, V> r2) {
                r1 = this;
                java.lang.String r0 = "property"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f85666k = r2
                return
        }

        @Override // vi.l.a
        public final p445vi.l g() {
                r0 = this;
                yi.L<T, V> r0 = r0.f85666k
                return r0
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(java.lang.Object r1, java.lang.Object r2) {
                r0 = this;
                yi.L<T, V> r0 = r0.f85666k
                java.lang.Object r0 = r0.f85665M
                java.lang.Object r0 = r0.getValue()
                yi.L$a r0 = (yi.L.a) r0
                java.lang.Object[] r1 = new java.lang.Object[]{r1, r2}
                r0.call(r1)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }

        @Override // yi.a0.a
        public final p503yi.a0 w() {
                r0 = this;
                yi.L<T, V> r0 = r0.f85666k
                return r0
        }
    }

    public L(p503yi.E r2, Hi.T r3) {
            r1 = this;
            java.lang.String r0 = "container"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>(r2, r3)
            ai.m r2 = p020ai.m.PUBLICATION
            yi.K r3 = new yi.K
            r3.<init>(r1)
            ai.k r2 = p020ai.l.a(r2, r3)
            r1.f85665M = r2
            return
    }

    public L(p503yi.E r2, java.lang.String r3, java.lang.String r4, java.lang.Object r5) {
            r1 = this;
            java.lang.String r0 = "container"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "signature"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>(r2, r3, r4, r5)
            ai.m r2 = p020ai.m.PUBLICATION
            yi.K r3 = new yi.K
            r3.<init>(r1)
            ai.k r2 = p020ai.l.a(r2, r3)
            r1.f85665M = r2
            return
    }

    @Override // p445vi.h
    public final vi.h.a e() {
            r0 = this;
            java.lang.Object r0 = r0.f85665M
            java.lang.Object r0 = r0.getValue()
            yi.L$a r0 = (yi.L.a) r0
            return r0
    }

    @Override // p445vi.j, p445vi.h
    public final vi.j.a e() {
            r0 = this;
            java.lang.Object r0 = r0.f85665M
            java.lang.Object r0 = r0.getValue()
            yi.L$a r0 = (yi.L.a) r0
            return r0
    }
}
