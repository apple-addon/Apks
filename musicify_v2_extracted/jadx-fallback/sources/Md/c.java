package Md;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements Md.e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final java.util.logging.Logger f12445f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Nd.q f12446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.Executor f12447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Id.e f12448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Od.d f12449d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Pd.b f12450e;

    static {
            java.lang.Class<Hd.y> r0 = Hd.y.class
            java.lang.String r0 = r0.getName()
            java.util.logging.Logger r0 = java.util.logging.Logger.getLogger(r0)
            Md.c.f12445f = r0
            return
    }

    @javax.inject.Inject
    public c(java.util.concurrent.Executor r1, Id.e r2, Nd.q r3, Od.d r4, Pd.b r5) {
            r0 = this;
            r0.<init>()
            r0.f12447b = r1
            r0.f12448c = r2
            r0.f12446a = r3
            r0.f12449d = r4
            r0.f12450e = r5
            return
    }

    @Override // Md.e
    public final void a(Hd.l r2, Hd.j r3, Ed.j r4) {
            r1 = this;
            Md.a r0 = new Md.a
            r0.<init>(r1, r2, r4, r3)
            java.util.concurrent.Executor r1 = r1.f12447b
            r1.execute(r0)
            return
    }
}
