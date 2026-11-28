package p163Hd;

import java.io.IOException;
import p187Ig.C2398c;
import p187Ig.InterfaceC2399d;
import p187Ig.InterfaceC2400e;
import p226Kd.C3290e;
import p249Lg.C3533a;
import p249Lg.InterfaceC3536d;

/* JADX INFO: renamed from: Hd.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1945h implements InterfaceC2399d<C3290e> {

    /* JADX INFO: renamed from: a */
    public static final C1945h f6296a = new C1945h();

    /* JADX INFO: renamed from: b */
    public static final C2398c f6297b;

    /* JADX INFO: renamed from: c */
    public static final C2398c f6298c;

    static {
        C3533a c3533aM5461b = C3533a.m5461b();
        c3533aM5461b.f11870a = 1;
        f6297b = new C2398c("currentCacheSizeBytes", C1939b.m3237b(C1938a.m3235f(InterfaceC3536d.class, c3533aM5461b.m5462a())));
        C3533a c3533aM5461b2 = C3533a.m5461b();
        c3533aM5461b2.f11870a = 2;
        f6298c = new C2398c("maxCacheSizeBytes", C1939b.m3237b(C1938a.m3235f(InterfaceC3536d.class, c3533aM5461b2.m5462a())));
    }

    @Override // p187Ig.InterfaceC2396a
    public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
        C3290e c3290e = (C3290e) obj;
        InterfaceC2400e interfaceC2400e2 = interfaceC2400e;
        interfaceC2400e2.mo3773b(f6297b, c3290e.f11101a);
        interfaceC2400e2.mo3773b(f6298c, c3290e.f11102b);
    }
}
