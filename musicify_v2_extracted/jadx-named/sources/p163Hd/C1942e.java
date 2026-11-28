package p163Hd;

import java.io.IOException;
import p187Ig.C2398c;
import p187Ig.InterfaceC2399d;
import p187Ig.InterfaceC2400e;
import p226Kd.C3288c;
import p249Lg.C3533a;
import p249Lg.InterfaceC3536d;

/* JADX INFO: renamed from: Hd.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1942e implements InterfaceC2399d<C3288c> {

    /* JADX INFO: renamed from: a */
    public static final C1942e f6288a = new C1942e();

    /* JADX INFO: renamed from: b */
    public static final C2398c f6289b;

    /* JADX INFO: renamed from: c */
    public static final C2398c f6290c;

    static {
        C3533a c3533aM5461b = C3533a.m5461b();
        c3533aM5461b.f11870a = 1;
        f6289b = new C2398c("eventsDroppedCount", C1939b.m3237b(C1938a.m3235f(InterfaceC3536d.class, c3533aM5461b.m5462a())));
        C3533a c3533aM5461b2 = C3533a.m5461b();
        c3533aM5461b2.f11870a = 3;
        f6290c = new C2398c("reason", C1939b.m3237b(C1938a.m3235f(InterfaceC3536d.class, c3533aM5461b2.m5462a())));
    }

    @Override // p187Ig.InterfaceC2396a
    public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
        C3288c c3288c = (C3288c) obj;
        InterfaceC2400e interfaceC2400e2 = interfaceC2400e;
        interfaceC2400e2.mo3773b(f6289b, c3288c.f11096a);
        interfaceC2400e2.mo3775d(f6290c, c3288c.f11097b);
    }
}
