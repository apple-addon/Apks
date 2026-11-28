package p503yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J<V> extends p503yi.X<V> implements p445vi.i<V> {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final java.lang.Object f85662M;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<R> extends yi.a0.c<R> implements vi.i.a<R> {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final p503yi.J<R> f85663k;

        public a(p503yi.J<R> r2) {
                r1 = this;
                java.lang.String r0 = "property"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f85663k = r2
                return
        }

        @Override // vi.l.a
        public final p445vi.l g() {
                r0 = this;
                yi.J<R> r0 = r0.f85663k
                return r0
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(java.lang.Object r1) {
                r0 = this;
                yi.J<R> r0 = r0.f85663k
                java.lang.Object r0 = r0.f85662M
                java.lang.Object r0 = r0.getValue()
                yi.J$a r0 = (yi.J.a) r0
                java.lang.Object[] r1 = new java.lang.Object[]{r1}
                r0.call(r1)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }

        @Override // yi.a0.a
        public final p503yi.a0 w() {
                r0 = this;
                yi.J<R> r0 = r0.f85663k
                return r0
        }
    }

    public J(p503yi.E r2, Hi.T r3) {
            r1 = this;
            java.lang.String r0 = "container"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>(r2, r3)
            ai.m r2 = p020ai.m.PUBLICATION
            yi.I r3 = new yi.I
            r3.<init>(r1)
            ai.k r2 = p020ai.l.a(r2, r3)
            r1.f85662M = r2
            return
    }

    public J(p503yi.E r2, java.lang.String r3, java.lang.String r4, java.lang.Object r5) {
            r1 = this;
            java.lang.String r0 = "container"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "signature"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>(r2, r3, r4, r5)
            ai.m r2 = p020ai.m.PUBLICATION
            yi.I r3 = new yi.I
            r3.<init>(r1)
            ai.k r2 = p020ai.l.a(r2, r3)
            r1.f85662M = r2
            return
    }

    @Override // p445vi.h
    public final vi.h.a e() {
            r0 = this;
            java.lang.Object r0 = r0.f85662M
            java.lang.Object r0 = r0.getValue()
            yi.J$a r0 = (yi.J.a) r0
            return r0
    }

    @Override // p445vi.i, p445vi.h
    public final vi.i.a e() {
            r0 = this;
            java.lang.Object r0 = r0.f85662M
            java.lang.Object r0 = r0.getValue()
            yi.J$a r0 = (yi.J.a) r0
            return r0
    }
}
