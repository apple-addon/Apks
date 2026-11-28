package p163Hd;

import java.io.IOException;
import p187Ig.C2398c;
import p187Ig.InterfaceC2399d;
import p187Ig.InterfaceC2400e;
import p226Kd.C3291f;
import p249Lg.C3533a;
import p249Lg.InterfaceC3536d;

/* JADX INFO: renamed from: Hd.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1946i implements InterfaceC2399d<C3291f> {

    /* JADX INFO: renamed from: a */
    public static final C1946i f6299a = new C1946i();

    /* JADX INFO: renamed from: b */
    public static final C2398c f6300b;

    /* JADX INFO: renamed from: c */
    public static final C2398c f6301c;

    static {
        C3533a c3533aM5461b = C3533a.m5461b();
        c3533aM5461b.f11870a = 1;
        f6300b = new C2398c("startMs", C1939b.m3237b(C1938a.m3235f(InterfaceC3536d.class, c3533aM5461b.m5462a())));
        C3533a c3533aM5461b2 = C3533a.m5461b();
        c3533aM5461b2.f11870a = 2;
        f6301c = new C2398c("endMs", C1939b.m3237b(C1938a.m3235f(InterfaceC3536d.class, c3533aM5461b2.m5462a())));
    }

    @Override // p187Ig.InterfaceC2396a
    public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
        C3291f c3291f = (C3291f) obj;
        InterfaceC2400e interfaceC2400e2 = interfaceC2400e;
        interfaceC2400e2.mo3773b(f6300b, c3291f.f11103a);
        interfaceC2400e2.mo3773b(f6301c, c3291f.f11104b);
    }
}
