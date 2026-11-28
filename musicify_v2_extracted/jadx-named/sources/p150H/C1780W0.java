package p150H;

import p170I.C2110g;
import p170I.InterfaceC2049E;
import p170I.InterfaceC2077S0;
import p438V0.C7017y;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: H.W0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1780W0 {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC25516D1 m3012a(long j10, InterfaceC2049E interfaceC2049E, InterfaceC25604n interfaceC25604n) {
        boolean zMo31809O = interfaceC25604n.mo31809O(C7017y.m9473f(j10));
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
            objMo31795A = (InterfaceC2077S0) C1788a0.f5779a.invoke(C7017y.m9473f(j10));
            interfaceC25604n.mo31830t(objMo31795A);
        }
        return C2110g.m3488c(new C7017y(j10), (InterfaceC2077S0) objMo31795A, interfaceC2049E, null, "ColorAnimation", interfaceC25604n, 0, 8);
    }
}
