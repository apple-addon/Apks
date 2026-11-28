package p163Hd;

import java.io.IOException;
import p187Ig.C2398c;
import p187Ig.InterfaceC2399d;
import p187Ig.InterfaceC2400e;
import p226Kd.C3287b;
import p249Lg.C3533a;
import p249Lg.InterfaceC3536d;

/* JADX INFO: renamed from: Hd.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1941d implements InterfaceC2399d<C3287b> {

    /* JADX INFO: renamed from: a */
    public static final C1941d f6286a = new C1941d();

    /* JADX INFO: renamed from: b */
    public static final C2398c f6287b;

    static {
        C3533a c3533aM5461b = C3533a.m5461b();
        c3533aM5461b.f11870a = 1;
        f6287b = new C2398c("storageMetrics", C1939b.m3237b(C1938a.m3235f(InterfaceC3536d.class, c3533aM5461b.m5462a())));
    }

    @Override // p187Ig.InterfaceC2396a
    public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
        interfaceC2400e.mo3775d(f6287b, ((C3287b) obj).f11095a);
    }
}
