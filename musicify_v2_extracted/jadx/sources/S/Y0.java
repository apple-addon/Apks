package S;

import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2047a1 f18704a = new C2047a1(C2057e.f18731a, O0.c.a.f14348j);

    public static final C2047a1 a(C2057e.InterfaceC0196e interfaceC0196e, O0.e.b bVar, InterfaceC6988n interfaceC6988n, int i10) {
        if (kotlin.jvm.internal.l.c(interfaceC0196e, C2057e.f18731a) && kotlin.jvm.internal.l.c(bVar, O0.c.a.f14348j)) {
            interfaceC6988n.P(-1073830487);
            interfaceC6988n.J();
            return f18704a;
        }
        interfaceC6988n.P(-1073779616);
        boolean z10 = ((((i10 & 14) ^ 6) > 4 && interfaceC6988n.O(interfaceC0196e)) || (i10 & 6) == 4) | ((((i10 & 112) ^ 48) > 32 && interfaceC6988n.O(bVar)) || (i10 & 48) == 32);
        Object objA = interfaceC6988n.A();
        if (z10 || objA == InterfaceC6988n.a.f86081a) {
            objA = new C2047a1(interfaceC0196e, bVar);
            interfaceC6988n.t(objA);
        }
        C2047a1 c2047a1 = (C2047a1) objA;
        interfaceC6988n.J();
        return c2047a1;
    }
}
