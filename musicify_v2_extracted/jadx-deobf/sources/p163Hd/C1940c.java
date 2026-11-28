package p163Hd;

import java.io.IOException;
import p187Ig.C2398c;
import p187Ig.InterfaceC2399d;
import p187Ig.InterfaceC2400e;
import p226Kd.C3286a;
import p249Lg.C3533a;
import p249Lg.InterfaceC3536d;

/* JADX INFO: renamed from: Hd.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1940c implements InterfaceC2399d<C3286a> {

    /* JADX INFO: renamed from: a */
    public static final C1940c f6281a = new C1940c();

    /* JADX INFO: renamed from: b */
    public static final C2398c f6282b;

    /* JADX INFO: renamed from: c */
    public static final C2398c f6283c;

    /* JADX INFO: renamed from: d */
    public static final C2398c f6284d;

    /* JADX INFO: renamed from: e */
    public static final C2398c f6285e;

    static {
        C3533a c3533aM5461b = C3533a.m5461b();
        c3533aM5461b.f11870a = 1;
        f6282b = new C2398c("window", C1939b.m3237b(C1938a.m3235f(InterfaceC3536d.class, c3533aM5461b.m5462a())));
        C3533a c3533aM5461b2 = C3533a.m5461b();
        c3533aM5461b2.f11870a = 2;
        f6283c = new C2398c("logSourceMetrics", C1939b.m3237b(C1938a.m3235f(InterfaceC3536d.class, c3533aM5461b2.m5462a())));
        C3533a c3533aM5461b3 = C3533a.m5461b();
        c3533aM5461b3.f11870a = 3;
        f6284d = new C2398c("globalMetrics", C1939b.m3237b(C1938a.m3235f(InterfaceC3536d.class, c3533aM5461b3.m5462a())));
        C3533a c3533aM5461b4 = C3533a.m5461b();
        c3533aM5461b4.f11870a = 4;
        f6285e = new C2398c("appNamespace", C1939b.m3237b(C1938a.m3235f(InterfaceC3536d.class, c3533aM5461b4.m5462a())));
    }

    @Override // p187Ig.InterfaceC2396a
    public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
        C3286a c3286a = (C3286a) obj;
        InterfaceC2400e interfaceC2400e2 = interfaceC2400e;
        interfaceC2400e2.mo3775d(f6282b, c3286a.f11087a);
        interfaceC2400e2.mo3775d(f6283c, c3286a.f11088b);
        interfaceC2400e2.mo3775d(f6284d, c3286a.f11089c);
        interfaceC2400e2.mo3775d(f6285e, c3286a.f11090d);
    }
}
