package K;

import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i1 {
    public static O0.i a(O0.i iVar, p1 p1Var, int i10) {
        return c(iVar, p1Var, (i10 & 2) != 0, false);
    }

    public static final p1 b(InterfaceC6988n interfaceC6988n) {
        Object[] objArr = new Object[0];
        L0.u uVar = p1.f9758j;
        boolean zE = interfaceC6988n.e(0);
        Object objA = interfaceC6988n.A();
        if (zE || objA == InterfaceC6988n.a.f86081a) {
            objA = new h1(0);
            interfaceC6988n.t(objA);
        }
        return (p1) L0.d.b(objArr, uVar, (p308oi.a) objA, interfaceC6988n, 0);
    }

    public static O0.i c(O0.i iVar, p1 p1Var, boolean z10, boolean z11) {
        O.D0 d10 = z11 ? O.D0.Vertical : O.D0.Horizontal;
        Q.l lVar = p1Var.f9762d;
        float f10 = X.f9558a;
        O.D0 d11 = O.D0.Vertical;
        O0.i.a aVar = O0.i.a.f14365a;
        return iVar.d1(d10 == d11 ? Kf.f.f(aVar, x1.f9836a) : Kf.f.f(aVar, C1555q0.f9772a)).d1(new q1(null, null, d10, p1Var, lVar, null, z10, true)).d1(new t1(p1Var, z11));
    }
}
