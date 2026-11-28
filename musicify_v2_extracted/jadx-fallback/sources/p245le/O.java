package p245le;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class O extends Te.d implements ke.g.a, ke.g.b {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Se.b f64366m = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final android.content.Context f64367f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Ge.f f64368g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Se.b f64369h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.util.Set f64370i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p283ne.C5529d f64371j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Se.f f64372k;
    public p245le.B l;

    static {
            Se.b r0 = Se.e.f20624a
            p245le.O.f64366m = r0
            return
    }

    public O(android.content.Context r2, Ge.f r3, p283ne.C5529d r4) {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "com.google.android.gms.signin.internal.ISignInCallbacks"
            r1.attachInterface(r1, r0)
            r1.f64367f = r2
            r1.f64368g = r3
            r1.f64371j = r4
            java.util.Set r2 = r4.f65968b
            r1.f64370i = r2
            Se.b r2 = p245le.O.f64366m
            r1.f64369h = r2
            return
    }

    @Override // p245le.InterfaceC5399d
    public final void A(int r3) {
            r2 = this;
            le.B r2 = r2.l
            le.e r0 = r2.f64342f
            java.util.concurrent.ConcurrentHashMap r0 = r0.f64414k
            le.a r2 = r2.f64338b
            java.lang.Object r2 = r0.get(r2)
            le.y r2 = (p245le.C5419y) r2
            if (r2 == 0) goto L23
            boolean r0 = r2.f64466n
            if (r0 == 0) goto L20
            je.b r3 = new je.b
            r0 = 0
            r1 = 17
            r3.<init>(r1, r0, r0)
            r2.l(r3)
            return
        L20:
            r2.A(r3)
        L23:
            return
    }

    @Override // p245le.InterfaceC5399d
    public final void j1() {
            r1 = this;
            Se.f r0 = r1.f64372k
            r0.p(r1)
            return
    }

    @Override // p245le.InterfaceC5406k
    public final void s(p206je.C5155b r1) {
            r0 = this;
            le.B r0 = r0.l
            r0.b(r1)
            return
    }
}
