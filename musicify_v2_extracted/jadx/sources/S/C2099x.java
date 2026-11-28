package S;

import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: S.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2099x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2103z f18888a = new C2103z(C2057e.f18733c, O0.c.a.f14350m);

    public static final C2103z a(C2057e.m mVar, O0.e.a aVar, InterfaceC6988n interfaceC6988n, int i10) {
        if (kotlin.jvm.internal.l.c(mVar, C2057e.f18733c) && kotlin.jvm.internal.l.c(aVar, O0.c.a.f14350m)) {
            interfaceC6988n.P(-1446604504);
            interfaceC6988n.J();
            return f18888a;
        }
        interfaceC6988n.P(-1446550657);
        boolean z10 = ((((i10 & 14) ^ 6) > 4 && interfaceC6988n.O(mVar)) || (i10 & 6) == 4) | ((((i10 & 112) ^ 48) > 32 && interfaceC6988n.O(aVar)) || (i10 & 48) == 32);
        Object objA = interfaceC6988n.A();
        if (z10 || objA == InterfaceC6988n.a.f86081a) {
            objA = new C2103z(mVar, aVar);
            interfaceC6988n.t(objA);
        }
        C2103z c2103z = (C2103z) objA;
        interfaceC6988n.J();
        return c2103z;
    }
}
