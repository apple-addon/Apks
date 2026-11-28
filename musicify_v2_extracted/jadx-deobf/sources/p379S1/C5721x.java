package p379S1;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4280i;
import p363R6.C5033b;
import p757m1.C20542r0;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p921w1.C24281v;
import p984z0.C25528H1;
import p984z0.C25551T;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: S1.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5721x extends AbstractC19983n implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5688L f19335a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0 f19336b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5721x(C5688L c5688l, InterfaceC25623t0 interfaceC25623t0) {
        super(2);
        this.f19335a = c5688l;
        this.f19336b = interfaceC25623t0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            Object objMo31795A = interfaceC25604n2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = C5719v.f19333a;
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            InterfaceC4280i interfaceC4280iM30493b = C24281v.m30493b(aVar, false, (InterfaceC21233l) objMo31795A);
            C5688L c5688l = this.f19335a;
            boolean zMo31797C = interfaceC25604n2.mo31797C(c5688l);
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            if (zMo31797C || objMo31795A2 == c26305a) {
                objMo31795A2 = new C5720w(c5688l);
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            InterfaceC4280i interfaceC4280iM7328d = C5033b.m7328d(C20542r0.m27077a(interfaceC4280iM30493b, (InterfaceC21233l) objMo31795A2), c5688l.getCanCalculatePosition() ? 1.0f : 0.0f);
            C25551T c25551t = C5708k.f19299a;
            InterfaceC21237p interfaceC21237p = (InterfaceC21237p) this.f19336b.getValue();
            Object objMo31795A3 = interfaceC25604n2.mo31795A();
            if (objMo31795A3 == c26305a) {
                objMo31795A3 = C5723z.f19339a;
                interfaceC25604n2.mo31830t(objMo31795A3);
            }
            InterfaceC20508a0 interfaceC20508a0 = (InterfaceC20508a0) objMo31795A3;
            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM7328d, interfaceC25604n2);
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
            C25528H1.m31692c(interfaceC20508a0, InterfaceC21000g.a.f68445f, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
            C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
            interfaceC21237p.invoke(interfaceC25604n2, 0);
            interfaceC25604n2.mo31831u();
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
