package p534Zg;

import java.io.IOException;
import p187Ig.C2398c;
import p187Ig.InterfaceC2399d;
import p187Ig.InterfaceC2400e;

/* JADX INFO: renamed from: Zg.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8322f implements InterfaceC2399d<C8333q> {

    /* JADX INFO: renamed from: a */
    public static final C8322f f28909a = new C8322f();

    /* JADX INFO: renamed from: b */
    public static final C2398c f28910b = C2398c.m3771a("processName");

    /* JADX INFO: renamed from: c */
    public static final C2398c f28911c = C2398c.m3771a("pid");

    /* JADX INFO: renamed from: d */
    public static final C2398c f28912d = C2398c.m3771a("importance");

    /* JADX INFO: renamed from: e */
    public static final C2398c f28913e = C2398c.m3771a("defaultProcess");

    @Override // p187Ig.InterfaceC2396a
    public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
        C8333q c8333q = (C8333q) obj;
        InterfaceC2400e interfaceC2400e2 = interfaceC2400e;
        interfaceC2400e2.mo3775d(f28910b, c8333q.f28943a);
        interfaceC2400e2.mo3774c(f28911c, c8333q.f28944b);
        interfaceC2400e2.mo3774c(f28912d, c8333q.f28945c);
        interfaceC2400e2.mo3776e(f28913e, c8333q.f28946d);
    }
}
