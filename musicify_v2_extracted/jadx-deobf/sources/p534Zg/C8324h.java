package p534Zg;

import java.io.IOException;
import p187Ig.C2398c;
import p187Ig.InterfaceC2399d;
import p187Ig.InterfaceC2400e;

/* JADX INFO: renamed from: Zg.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8324h implements InterfaceC2399d<C8308D> {

    /* JADX INFO: renamed from: a */
    public static final C8324h f28918a = new C8324h();

    /* JADX INFO: renamed from: b */
    public static final C2398c f28919b = C2398c.m3771a("sessionId");

    /* JADX INFO: renamed from: c */
    public static final C2398c f28920c = C2398c.m3771a("firstSessionId");

    /* JADX INFO: renamed from: d */
    public static final C2398c f28921d = C2398c.m3771a("sessionIndex");

    /* JADX INFO: renamed from: e */
    public static final C2398c f28922e = C2398c.m3771a("eventTimestampUs");

    /* JADX INFO: renamed from: f */
    public static final C2398c f28923f = C2398c.m3771a("dataCollectionStatus");

    /* JADX INFO: renamed from: g */
    public static final C2398c f28924g = C2398c.m3771a("firebaseInstallationId");

    /* JADX INFO: renamed from: h */
    public static final C2398c f28925h = C2398c.m3771a("firebaseAuthenticationToken");

    @Override // p187Ig.InterfaceC2396a
    public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
        C8308D c8308d = (C8308D) obj;
        InterfaceC2400e interfaceC2400e2 = interfaceC2400e;
        interfaceC2400e2.mo3775d(f28919b, c8308d.f28860a);
        interfaceC2400e2.mo3775d(f28920c, c8308d.f28861b);
        interfaceC2400e2.mo3774c(f28921d, c8308d.f28862c);
        interfaceC2400e2.mo3773b(f28922e, c8308d.f28863d);
        interfaceC2400e2.mo3775d(f28923f, c8308d.f28864e);
        interfaceC2400e2.mo3775d(f28924g, c8308d.f28865f);
        interfaceC2400e2.mo3775d(f28925h, c8308d.f28866g);
    }
}
