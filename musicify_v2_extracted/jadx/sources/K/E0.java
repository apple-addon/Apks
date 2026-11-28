package K;

import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p506z0.T f9438a = new p506z0.T(new C0(0));

    public static final O0.i a(O0.i iVar, final Q.k kVar, final B0 b10) {
        if (b10 == null) {
            return iVar;
        }
        return b10 instanceof I0 ? iVar.d1(new G0(kVar, (I0) b10)) : O0.h.a(iVar, p312p1.G0.f67799a, new p308oi.q() { // from class: K.D0
            @Override // p308oi.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj2;
                ((Integer) obj3).getClass();
                interfaceC6988n.P(-353972293);
                b10.getClass();
                interfaceC6988n.P(1257603829);
                interfaceC6988n.J();
                T0 t9 = T0.f9550a;
                boolean zO = interfaceC6988n.O(t9);
                Object objA = interfaceC6988n.A();
                if (zO || objA == InterfaceC6988n.a.f86081a) {
                    objA = new F0(t9);
                    interfaceC6988n.t(objA);
                }
                F0 f10 = (F0) objA;
                interfaceC6988n.J();
                return f10;
            }
        });
    }
}
