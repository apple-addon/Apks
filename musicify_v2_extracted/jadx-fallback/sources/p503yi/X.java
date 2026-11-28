package p503yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class X<V> extends p503yi.a0<V> implements p445vi.m<V> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final java.lang.Object f85694H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final java.lang.Object f85695L;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<R> extends yi.a0.b<R> implements vi.m.a<R> {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final p503yi.X<R> f85696k;

        public a(p503yi.X<? extends R> r2) {
                r1 = this;
                java.lang.String r0 = "property"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f85696k = r2
                return
        }

        @Override // vi.l.a
        public final p445vi.l g() {
                r0 = this;
                yi.X<R> r0 = r0.f85696k
                return r0
        }

        @Override // p308oi.a
        public final R invoke() {
                r0 = this;
                yi.X<R> r0 = r0.f85696k
                java.lang.Object r0 = r0.get()
                return r0
        }

        @Override // yi.a0.a
        public final p503yi.a0 w() {
                r0 = this;
                yi.X<R> r0 = r0.f85696k
                return r0
        }
    }

    public X(p503yi.E r2, Hi.T r3) {
            r1 = this;
            java.lang.String r0 = "container"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>(r2, r3)
            ai.m r2 = p020ai.m.PUBLICATION
            nj.i r3 = new nj.i
            r0 = 1
            r3.<init>(r0, r1)
            ai.k r3 = p020ai.l.a(r2, r3)
            r1.f85694H = r3
            yi.W r3 = new yi.W
            r0 = 0
            r3.<init>(r1, r0)
            ai.k r2 = p020ai.l.a(r2, r3)
            r1.f85695L = r2
            return
    }

    public X(p503yi.E r2, java.lang.String r3, java.lang.String r4, java.lang.Object r5) {
            r1 = this;
            java.lang.String r0 = "container"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "signature"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>(r2, r3, r4, r5)
            ai.m r2 = p020ai.m.PUBLICATION
            nj.i r3 = new nj.i
            r4 = 1
            r3.<init>(r4, r1)
            ai.k r3 = p020ai.l.a(r2, r3)
            r1.f85694H = r3
            yi.W r3 = new yi.W
            r4 = 0
            r3.<init>(r1, r4)
            ai.k r2 = p020ai.l.a(r2, r3)
            r1.f85695L = r2
            return
    }

    @Override // p445vi.m
    public final V get() {
            r1 = this;
            java.lang.Object r1 = r1.f85694H
            java.lang.Object r1 = r1.getValue()
            yi.X$a r1 = (yi.X.a) r1
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.Object r1 = r1.call(r0)
            return r1
    }

    @Override // p445vi.l
    public final vi.l.b getGetter() {
            r0 = this;
            java.lang.Object r0 = r0.f85694H
            java.lang.Object r0 = r0.getValue()
            yi.X$a r0 = (yi.X.a) r0
            return r0
    }

    @Override // p445vi.l
    public final vi.m.a getGetter() {
            r0 = this;
            java.lang.Object r0 = r0.f85694H
            java.lang.Object r0 = r0.getValue()
            yi.X$a r0 = (yi.X.a) r0
            return r0
    }

    @Override // p308oi.a
    public final V invoke() {
            r0 = this;
            java.lang.Object r0 = r0.get()
            return r0
    }

    @Override // p503yi.a0
    public final yi.a0.b y() {
            r0 = this;
            java.lang.Object r0 = r0.f85694H
            java.lang.Object r0 = r0.getValue()
            yi.X$a r0 = (yi.X.a) r0
            return r0
    }
}
