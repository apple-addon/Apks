package p503yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class Y<T, V> extends p503yi.a0<V> implements p445vi.n<T, V> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final java.lang.Object f85697H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final java.lang.Object f85698L;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T, V> extends yi.a0.b<V> implements vi.n.a<T, V> {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final p503yi.Y<T, V> f85699k;

        public a(p503yi.Y<T, ? extends V> r2) {
                r1 = this;
                java.lang.String r0 = "property"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f85699k = r2
                return
        }

        @Override // vi.l.a
        public final p445vi.l g() {
                r0 = this;
                yi.Y<T, V> r0 = r0.f85699k
                return r0
        }

        @Override // p308oi.l
        public final V invoke(T r1) {
                r0 = this;
                yi.Y<T, V> r0 = r0.f85699k
                java.lang.Object r0 = r0.get(r1)
                return r0
        }

        @Override // yi.a0.a
        public final p503yi.a0 w() {
                r0 = this;
                yi.Y<T, V> r0 = r0.f85699k
                return r0
        }
    }

    public Y(p503yi.E r2, Hi.T r3) {
            r1 = this;
            java.lang.String r0 = "container"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>(r2, r3)
            ai.m r2 = p020ai.m.PUBLICATION
            Di.i r3 = new Di.i
            r0 = 1
            r3.<init>(r1, r0)
            ai.k r3 = p020ai.l.a(r2, r3)
            r1.f85697H = r3
            Di.j r3 = new Di.j
            r0 = 2
            r3.<init>(r1, r0)
            ai.k r2 = p020ai.l.a(r2, r3)
            r1.f85698L = r2
            return
    }

    public Y(p503yi.E r2, java.lang.String r3, java.lang.String r4, java.lang.Object r5) {
            r1 = this;
            java.lang.String r0 = "container"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "signature"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>(r2, r3, r4, r5)
            ai.m r2 = p020ai.m.PUBLICATION
            Di.i r3 = new Di.i
            r4 = 1
            r3.<init>(r1, r4)
            ai.k r3 = p020ai.l.a(r2, r3)
            r1.f85697H = r3
            Di.j r3 = new Di.j
            r4 = 2
            r3.<init>(r1, r4)
            ai.k r2 = p020ai.l.a(r2, r3)
            r1.f85698L = r2
            return
    }

    @Override // p445vi.n
    public final V get(T r1) {
            r0 = this;
            java.lang.Object r0 = r0.f85697H
            java.lang.Object r0 = r0.getValue()
            yi.Y$a r0 = (yi.Y.a) r0
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.Object r0 = r0.call(r1)
            return r0
    }

    @Override // p445vi.n
    public final java.lang.Object getDelegate(T r2) {
            r1 = this;
            java.lang.Object r0 = r1.f85698L
            java.lang.Object r0 = r0.getValue()
            java.lang.reflect.Member r0 = (java.lang.reflect.Member) r0
            java.lang.Object r1 = r1.w(r0, r2)
            return r1
    }

    @Override // p445vi.l
    public final vi.l.b getGetter() {
            r0 = this;
            java.lang.Object r0 = r0.f85697H
            java.lang.Object r0 = r0.getValue()
            yi.Y$a r0 = (yi.Y.a) r0
            return r0
    }

    @Override // p445vi.l
    public final vi.n.a getGetter() {
            r0 = this;
            java.lang.Object r0 = r0.f85697H
            java.lang.Object r0 = r0.getValue()
            yi.Y$a r0 = (yi.Y.a) r0
            return r0
    }

    @Override // p308oi.l
    public final V invoke(T r1) {
            r0 = this;
            java.lang.Object r0 = r0.get(r1)
            return r0
    }

    @Override // p503yi.a0
    public final yi.a0.b y() {
            r0 = this;
            java.lang.Object r0 = r0.f85697H
            java.lang.Object r0 = r0.getValue()
            yi.Y$a r0 = (yi.Y.a) r0
            return r0
    }
}
