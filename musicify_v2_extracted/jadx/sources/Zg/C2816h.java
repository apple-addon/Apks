package Zg;

import java.io.IOException;

/* JADX INFO: renamed from: Zg.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2816h implements Ig.d<D> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2816h f28511a = new C2816h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Ig.c f28512b = Ig.c.a("sessionId");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Ig.c f28513c = Ig.c.a("firstSessionId");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Ig.c f28514d = Ig.c.a("sessionIndex");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Ig.c f28515e = Ig.c.a("eventTimestampUs");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Ig.c f28516f = Ig.c.a("dataCollectionStatus");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Ig.c f28517g = Ig.c.a("firebaseInstallationId");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Ig.c f28518h = Ig.c.a("firebaseAuthenticationToken");

    @Override // Ig.a
    public final void encode(Object obj, Ig.e eVar) throws IOException {
        D d10 = (D) obj;
        Ig.e eVar2 = eVar;
        eVar2.d(f28512b, d10.f28453a);
        eVar2.d(f28513c, d10.f28454b);
        eVar2.c(f28514d, d10.f28455c);
        eVar2.b(f28515e, d10.f28456d);
        eVar2.d(f28516f, d10.f28457e);
        eVar2.d(f28517g, d10.f28458f);
        eVar2.d(f28518h, d10.f28459g);
    }
}
