package p212K;

import p294O0.C4279h;
import p294O0.InterfaceC4280i;
import p335Q.InterfaceC4709k;
import p803oi.InterfaceC21238q;
import p808p1.C21390G0;
import p984z0.C25551T;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: K.E0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2950E0 {

    /* JADX INFO: renamed from: a */
    public static final C25551T f9550a = new C25551T(new C2946C0(0));

    /* JADX INFO: renamed from: a */
    public static final InterfaceC4280i m4784a(InterfaceC4280i interfaceC4280i, final InterfaceC4709k interfaceC4709k, final InterfaceC2944B0 interfaceC2944B0) {
        if (interfaceC2944B0 == null) {
            return interfaceC4280i;
        }
        return interfaceC2944B0 instanceof InterfaceC2958I0 ? interfaceC4280i.mo6436d1(new C2954G0(interfaceC4709k, (InterfaceC2958I0) interfaceC2944B0)) : C4279h.m6433a(interfaceC4280i, C21390G0.f69483a, new InterfaceC21238q() { // from class: K.D0
            @Override // p803oi.InterfaceC21238q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj2;
                ((Integer) obj3).getClass();
                interfaceC25604n.mo31810P(-353972293);
                interfaceC2944B0.getClass();
                interfaceC25604n.mo31810P(1257603829);
                interfaceC25604n.mo31804J();
                C2979T0 c2979t0 = C2979T0.f9662a;
                boolean zMo31809O = interfaceC25604n.mo31809O(c2979t0);
                Object objMo31795A = interfaceC25604n.mo31795A();
                if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C2952F0(c2979t0);
                    interfaceC25604n.mo31830t(objMo31795A);
                }
                C2952F0 c2952f0 = (C2952F0) objMo31795A;
                interfaceC25604n.mo31804J();
                return c2952f0;
            }
        });
    }
}
