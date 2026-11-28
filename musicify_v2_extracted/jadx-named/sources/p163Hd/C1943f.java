package p163Hd;

import java.io.IOException;
import p187Ig.C2398c;
import p187Ig.InterfaceC2399d;
import p187Ig.InterfaceC2400e;
import p226Kd.C3289d;
import p249Lg.C3533a;
import p249Lg.InterfaceC3536d;

/* JADX INFO: renamed from: Hd.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1943f implements InterfaceC2399d<C3289d> {

    /* JADX INFO: renamed from: a */
    public static final C1943f f6291a = new C1943f();

    /* JADX INFO: renamed from: b */
    public static final C2398c f6292b;

    /* JADX INFO: renamed from: c */
    public static final C2398c f6293c;

    static {
        C3533a c3533aM5461b = C3533a.m5461b();
        c3533aM5461b.f11870a = 1;
        f6292b = new C2398c("logSource", C1939b.m3237b(C1938a.m3235f(InterfaceC3536d.class, c3533aM5461b.m5462a())));
        C3533a c3533aM5461b2 = C3533a.m5461b();
        c3533aM5461b2.f11870a = 2;
        f6293c = new C2398c("logEventDropped", C1939b.m3237b(C1938a.m3235f(InterfaceC3536d.class, c3533aM5461b2.m5462a())));
    }

    @Override // p187Ig.InterfaceC2396a
    public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
        C3289d c3289d = (C3289d) obj;
        InterfaceC2400e interfaceC2400e2 = interfaceC2400e;
        interfaceC2400e2.mo3775d(f6292b, c3289d.f11099a);
        interfaceC2400e2.mo3775d(f6293c, c3289d.f11100b);
    }
}
