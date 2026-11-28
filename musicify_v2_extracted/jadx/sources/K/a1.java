package K;

import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p506z0.J f9577a = new p506z0.J(new Z0(0));

    public static final X0 a(InterfaceC6988n interfaceC6988n) {
        interfaceC6988n.P(282942128);
        Y0 y10 = (Y0) interfaceC6988n.y(f9577a);
        if (y10 == null) {
            interfaceC6988n.J();
            return null;
        }
        boolean zO = interfaceC6988n.O(y10);
        Object objA = interfaceC6988n.A();
        if (zO || objA == InterfaceC6988n.a.f86081a) {
            objA = y10.a();
            interfaceC6988n.t(objA);
        }
        X0 x10 = (X0) objA;
        interfaceC6988n.J();
        return x10;
    }
}
