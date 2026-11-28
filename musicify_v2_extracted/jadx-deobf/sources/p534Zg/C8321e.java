package p534Zg;

import java.io.IOException;
import p187Ig.C2398c;
import p187Ig.InterfaceC2399d;
import p187Ig.InterfaceC2400e;

/* JADX INFO: renamed from: Zg.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8321e implements InterfaceC2399d<C8326j> {

    /* JADX INFO: renamed from: a */
    public static final C8321e f28905a = new C8321e();

    /* JADX INFO: renamed from: b */
    public static final C2398c f28906b = C2398c.m3771a("performance");

    /* JADX INFO: renamed from: c */
    public static final C2398c f28907c = C2398c.m3771a("crashlytics");

    /* JADX INFO: renamed from: d */
    public static final C2398c f28908d = C2398c.m3771a("sessionSamplingRate");

    @Override // p187Ig.InterfaceC2396a
    public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
        C8326j c8326j = (C8326j) obj;
        InterfaceC2400e interfaceC2400e2 = interfaceC2400e;
        interfaceC2400e2.mo3775d(f28906b, c8326j.f28926a);
        interfaceC2400e2.mo3775d(f28907c, c8326j.f28927b);
        interfaceC2400e2.mo3772a(f28908d, c8326j.f28928c);
    }
}
