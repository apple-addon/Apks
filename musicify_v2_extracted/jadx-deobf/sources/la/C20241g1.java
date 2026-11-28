package la;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1853i;
import p228Kf.C3300f;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5605l;
import p377S.InterfaceC5579c0;
import p424U5.C6655p;
import p430Ub.C6747r;
import p568bc.C9921f;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p921w1.C24281v;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: la.g1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20241g1 implements InterfaceC21238q<InterfaceC5579c0, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C20198U0 f65608a;

    public C20241g1(C20198U0 c20198u0) {
        this.f65608a = c20198u0;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC5579c0 interfaceC5579c0, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC5579c0 FlowRow = interfaceC5579c0;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(FlowRow, "$this$FlowRow");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            for (String str : this.f65608a.f65390g) {
                InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                InterfaceC4280i interfaceC4280iM5179f = C3300f.m5179f(aVar, ((C9921f) interfaceC25604n2.mo31835y(C5068n.f17227f)).f36235k);
                InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
                int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM5179f, interfaceC25604n2);
                InterfaceC21000g.f68439I.getClass();
                C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                if (interfaceC25604n2.mo31821k() == null) {
                    C4060K.m6155g();
                    throw null;
                }
                interfaceC25604n2.mo31801G();
                if (interfaceC25604n2.mo31817g()) {
                    interfaceC25604n2.mo31802H(aVar2);
                } else {
                    interfaceC25604n2.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                interfaceC25604n2.mo31810P(-186467233);
                boolean zMo31809O = interfaceC25604n2.mo31809O(str);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C6655p(str, 1);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                InterfaceC4280i interfaceC4280iM30493b = C24281v.m30493b(aVar, false, (InterfaceC21233l) objMo31795A);
                C20280r0 c20280r0 = new C20280r0(C20158G1.f65179a);
                float f10 = C20155F1.f65170a;
                C6747r.m9056a(interfaceC4280iM30493b, c20280r0, null, C1853i.m3073c(-1737696337, true, new C20237f1(str), interfaceC25604n2), interfaceC25604n2, 1600896, 32);
                interfaceC25604n2.mo31831u();
            }
        }
        return Unit.f64582a;
    }
}
