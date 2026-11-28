package Zg;

/* JADX INFO: renamed from: Zg.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2816h implements Ig.d<Zg.D> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Zg.C2816h f28511a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Ig.c f28512b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Ig.c f28513c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Ig.c f28514d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Ig.c f28515e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Ig.c f28516f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Ig.c f28517g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Ig.c f28518h = null;

    static {
            Zg.h r0 = new Zg.h
            r0.<init>()
            Zg.C2816h.f28511a = r0
            java.lang.String r0 = "sessionId"
            Ig.c r0 = Ig.c.a(r0)
            Zg.C2816h.f28512b = r0
            java.lang.String r0 = "firstSessionId"
            Ig.c r0 = Ig.c.a(r0)
            Zg.C2816h.f28513c = r0
            java.lang.String r0 = "sessionIndex"
            Ig.c r0 = Ig.c.a(r0)
            Zg.C2816h.f28514d = r0
            java.lang.String r0 = "eventTimestampUs"
            Ig.c r0 = Ig.c.a(r0)
            Zg.C2816h.f28515e = r0
            java.lang.String r0 = "dataCollectionStatus"
            Ig.c r0 = Ig.c.a(r0)
            Zg.C2816h.f28516f = r0
            java.lang.String r0 = "firebaseInstallationId"
            Ig.c r0 = Ig.c.a(r0)
            Zg.C2816h.f28517g = r0
            java.lang.String r0 = "firebaseAuthenticationToken"
            Ig.c r0 = Ig.c.a(r0)
            Zg.C2816h.f28518h = r0
            return
    }

    @Override // Ig.a
    public final void encode(java.lang.Object r3, Ig.e r4) throws java.io.IOException {
            r2 = this;
            Zg.D r3 = (Zg.D) r3
            Ig.e r4 = (Ig.e) r4
            java.lang.String r2 = r3.f28453a
            Ig.c r0 = Zg.C2816h.f28512b
            r4.d(r0, r2)
            Ig.c r2 = Zg.C2816h.f28513c
            java.lang.String r0 = r3.f28454b
            r4.d(r2, r0)
            Ig.c r2 = Zg.C2816h.f28514d
            int r0 = r3.f28455c
            r4.c(r2, r0)
            Ig.c r2 = Zg.C2816h.f28515e
            long r0 = r3.f28456d
            r4.b(r2, r0)
            Zg.j r2 = r3.f28457e
            Ig.c r0 = Zg.C2816h.f28516f
            r4.d(r0, r2)
            java.lang.String r2 = r3.f28458f
            Ig.c r0 = Zg.C2816h.f28517g
            r4.d(r0, r2)
            Ig.c r2 = Zg.C2816h.f28518h
            java.lang.String r3 = r3.f28459g
            r4.d(r2, r3)
            return
    }
}
