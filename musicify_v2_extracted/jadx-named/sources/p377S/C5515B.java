package p377S;

import p294O0.C4276e;
import p294O0.InterfaceC4280i;
import p397T.C6218a;

/* JADX INFO: renamed from: S.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5515B implements InterfaceC5512A {

    /* JADX INFO: renamed from: a */
    public static final C5515B f18790a = new C5515B();

    @Override // p377S.InterfaceC5512A
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i mo8121a(float f10, boolean z10) {
        if (f10 <= 0.0d) {
            C6218a.m8500a("invalid weight; must be greater than zero");
        }
        if (f10 > Float.MAX_VALUE) {
            f10 = Float.MAX_VALUE;
        }
        return new C5642x0(f10, z10);
    }

    @Override // p377S.InterfaceC5512A
    /* JADX INFO: renamed from: b */
    public final InterfaceC4280i mo8122b(InterfaceC4280i interfaceC4280i, C4276e.a aVar) {
        return interfaceC4280i.mo6436d1(new C5585e0(aVar));
    }
}
