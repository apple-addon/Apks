package p252m1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p252m1.O0 f64853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p252m1.P f64854b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m1.M0.e f64855c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m1.M0.c f64856d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m1.M0.d f64857e;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        boolean a();

        m1.M0.b apply();

        boolean b(W.C0 r1);

        void cancel();
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        default long a(int r1) {
                r0 = this;
                r0 = 0
                return r0
        }

        default int b() {
                r0 = this;
                r0 = 0
                return r0
        }

        default void c(R4.n r1) {
                r0 = this;
                return
        }

        default void d(int r1, long r2) {
                r0 = this;
                return
        }

        void dispose();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.p<p291o1.E, p506z0.AbstractC7007x, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p252m1.M0 f64858a;

        public c(p252m1.M0 r1) {
                r0 = this;
                r0.f64858a = r1
                r1 = 2
                r0.<init>(r1)
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p291o1.E r1, p506z0.AbstractC7007x r2) {
                r0 = this;
                o1.E r1 = (p291o1.E) r1
                z0.x r2 = (p506z0.AbstractC7007x) r2
                m1.M0 r0 = r0.f64858a
                m1.P r0 = r0.a()
                r0.f64867b = r2
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.p<p291o1.E, p308oi.p<? super p252m1.N0, ? super O1.a, ? extends p252m1.InterfaceC5436b0>, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p252m1.M0 f64859a;

        public d(p252m1.M0 r1) {
                r0 = this;
                r0.f64859a = r1
                r1 = 2
                r0.<init>(r1)
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p291o1.E r3, p308oi.p<? super p252m1.N0, ? super O1.a, ? extends p252m1.InterfaceC5436b0> r4) {
                r2 = this;
                o1.E r3 = (p291o1.E) r3
                oi.p r4 = (p308oi.p) r4
                m1.M0 r2 = r2.f64859a
                m1.P r2 = r2.a()
                m1.S r0 = new m1.S
                java.lang.String r1 = r2.f64865M
                r0.<init>(r2, r4, r1)
                r3.d(r0)
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.p<p291o1.E, p252m1.M0, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p252m1.M0 f64860a;

        public e(p252m1.M0 r1) {
                r0 = this;
                r0.f64860a = r1
                r1 = 2
                r0.<init>(r1)
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p291o1.E r2, p252m1.M0 r3) {
                r1 = this;
                o1.E r2 = (p291o1.E) r2
                m1.M0 r3 = (p252m1.M0) r3
                m1.P r3 = r2.f66498k0
                m1.M0 r1 = r1.f64860a
                if (r3 != 0) goto L13
                m1.P r3 = new m1.P
                m1.O0 r0 = r1.f64853a
                r3.<init>(r2, r0)
                r2.f66498k0 = r3
            L13:
                r1.f64854b = r3
                m1.P r2 = r1.a()
                r2.i()
                m1.P r2 = r1.a()
                m1.O0 r3 = r2.f64868c
                m1.O0 r1 = r1.f64853a
                if (r3 == r1) goto L32
                r2.f64868c = r1
                r1 = 0
                r2.j(r1)
                r3 = 7
                o1.E r2 = r2.f64866a
                p291o1.E.g0(r2, r1, r3)
            L32:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    public M0() {
            r1 = this;
            m1.k0 r0 = p252m1.C5454k0.f64986a
            r1.<init>(r0)
            return
    }

    public M0(p252m1.O0 r1) {
            r0 = this;
            r0.<init>()
            r0.f64853a = r1
            m1.M0$e r1 = new m1.M0$e
            r1.<init>(r0)
            r0.f64855c = r1
            m1.M0$c r1 = new m1.M0$c
            r1.<init>(r0)
            r0.f64856d = r1
            m1.M0$d r1 = new m1.M0$d
            r1.<init>(r0)
            r0.f64857e = r1
            return
    }

    public final p252m1.P a() {
            r1 = this;
            m1.P r1 = r1.f64854b
            if (r1 == 0) goto L5
            return r1
        L5:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "SubcomposeLayoutState is not attached to SubcomposeLayout"
            r1.<init>(r0)
            throw r1
    }
}
