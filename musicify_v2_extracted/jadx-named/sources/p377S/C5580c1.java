package p377S;

import p294O0.InterfaceC4280i;
import p397T.C6218a;
import p757m1.C20509b;

/* JADX INFO: renamed from: S.c1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5580c1 implements InterfaceC5577b1 {

    /* JADX INFO: renamed from: a */
    public static final C5580c1 f18968a = new C5580c1();

    @Override // p377S.InterfaceC5577b1
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i mo8177a(InterfaceC4280i interfaceC4280i, float f10, boolean z10) {
        if (f10 <= 0.0d) {
            C6218a.m8500a("invalid weight; must be greater than zero");
        }
        if (f10 > Float.MAX_VALUE) {
            f10 = Float.MAX_VALUE;
        }
        return interfaceC4280i.mo6436d1(new C5642x0(f10, z10));
    }

    @Override // p377S.InterfaceC5577b1
    /* JADX INFO: renamed from: b */
    public final InterfaceC4280i mo8178b(InterfaceC4280i interfaceC4280i) {
        return interfaceC4280i.mo6436d1(new C5523D1(C20509b.f66602a));
    }
}
