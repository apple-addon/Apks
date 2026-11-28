package S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f implements O1.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public S0.b f18920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p248lh.f f18921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p291o1.H f18922c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public S0.d.a f18923d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<X0.c, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<X0.e, kotlin.Unit> f18924a;

        public a(p308oi.l<? super X0.e, kotlin.Unit> r1) {
                r0 = this;
                r0.f18924a = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(X0.c r1) {
                r0 = this;
                X0.c r1 = (X0.c) r1
                oi.l<X0.e, kotlin.Unit> r0 = r0.f18924a
                r0.invoke(r1)
                r1.Z1()
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public f() {
            r1 = this;
            r1.<init>()
            S0.p r0 = S0.p.f18936a
            r1.f18920a = r0
            return
    }

    public final p248lh.f b(p308oi.l<? super X0.e, kotlin.Unit> r2) {
            r1 = this;
            S0.f$a r0 = new S0.f$a
            r0.<init>(r2)
            lh.f r1 = r1.d(r0)
            return r1
    }

    public final p248lh.f d(p308oi.l<? super X0.c, kotlin.Unit> r2) {
            r1 = this;
            lh.f r0 = new lh.f
            r0.<init>()
            r0.f64508a = r2
            r1.f18921b = r0
            return r0
    }

    @Override // O1.c
    public final float getDensity() {
            r0 = this;
            S0.b r0 = r0.f18920a
            O1.c r0 = r0.getDensity()
            float r0 = r0.getDensity()
            return r0
    }

    @Override // O1.c
    public final float y1() {
            r0 = this;
            S0.b r0 = r0.f18920a
            O1.c r0 = r0.getDensity()
            float r0 = r0.y1()
            return r0
    }
}
