package p503yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class Z<D, E, V> extends p503yi.a0<V> implements p445vi.o<D, E, V> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final java.lang.Object f85700H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final java.lang.Object f85701L;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<D, E, V> extends yi.a0.b<V> implements vi.o.a<D, E, V> {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final p503yi.Z<D, E, V> f85702k;

        public a(p503yi.Z<D, E, ? extends V> r2) {
                r1 = this;
                java.lang.String r0 = "property"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f85702k = r2
                return
        }

        @Override // vi.l.a
        public final p445vi.l g() {
                r0 = this;
                yi.Z<D, E, V> r0 = r0.f85702k
                return r0
        }

        @Override // p308oi.p
        public final V invoke(D r1, E r2) {
                r0 = this;
                yi.Z<D, E, V> r0 = r0.f85702k
                java.lang.Object r0 = r0.f85700H
                java.lang.Object r0 = r0.getValue()
                yi.Z$a r0 = (yi.Z.a) r0
                java.lang.Object[] r1 = new java.lang.Object[]{r1, r2}
                java.lang.Object r0 = r0.call(r1)
                return r0
        }

        @Override // yi.a0.a
        public final p503yi.a0 w() {
                r0 = this;
                yi.Z<D, E, V> r0 = r0.f85702k
                return r0
        }
    }

    public Z(p503yi.E r2, Hi.T r3) {
            r1 = this;
            java.lang.String r0 = "container"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>(r2, r3)
            ai.m r2 = p020ai.m.PUBLICATION
            nj.p r3 = new nj.p
            r0 = 1
            r3.<init>(r1, r0)
            ai.k r3 = p020ai.l.a(r2, r3)
            r1.f85700H = r3
            Di.m r3 = new Di.m
            r0 = 2
            r3.<init>(r1, r0)
            ai.k r2 = p020ai.l.a(r2, r3)
            r1.f85701L = r2
            return
    }

    public Z(p503yi.E r2, java.lang.String r3, java.lang.String r4) {
            r1 = this;
            java.lang.String r0 = "container"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "signature"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.Object r0 = kotlin.jvm.internal.AbstractC5259c.NO_RECEIVER
            r1.<init>(r2, r3, r4, r0)
            ai.m r2 = p020ai.m.PUBLICATION
            nj.p r3 = new nj.p
            r4 = 1
            r3.<init>(r1, r4)
            ai.k r3 = p020ai.l.a(r2, r3)
            r1.f85700H = r3
            Di.m r3 = new Di.m
            r4 = 2
            r3.<init>(r1, r4)
            ai.k r2 = p020ai.l.a(r2, r3)
            r1.f85701L = r2
            return
    }

    @Override // p445vi.l
    public final vi.l.b getGetter() {
            r0 = this;
            java.lang.Object r0 = r0.f85700H
            java.lang.Object r0 = r0.getValue()
            yi.Z$a r0 = (yi.Z.a) r0
            return r0
    }

    @Override // p445vi.l
    public final vi.o.a getGetter() {
            r0 = this;
            java.lang.Object r0 = r0.f85700H
            java.lang.Object r0 = r0.getValue()
            yi.Z$a r0 = (yi.Z.a) r0
            return r0
    }

    @Override // p308oi.p
    public final V invoke(D r1, E r2) {
            r0 = this;
            java.lang.Object r0 = r0.f85700H
            java.lang.Object r0 = r0.getValue()
            yi.Z$a r0 = (yi.Z.a) r0
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2}
            java.lang.Object r0 = r0.call(r1)
            return r0
    }

    @Override // p503yi.a0
    public final yi.a0.b y() {
            r0 = this;
            java.lang.Object r0 = r0.f85700H
            java.lang.Object r0 = r0.getValue()
            yi.Z$a r0 = (yi.Z.a) r0
            return r0
    }
}
