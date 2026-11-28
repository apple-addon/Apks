package p920w0;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p118F9.C1360f;
import p150H.InterfaceC1775U;
import p151H0.C1852h;
import p151H0.C1853i;
import p292Nj.C4060K;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5605l;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: w0.g0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24094g0 implements InterfaceC21238q<InterfaceC1775U, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1852h f80950a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f80951b;

    public C24094g0(long j10, C1852h c1852h) {
        this.f80950a = c1852h;
        this.f80951b = j10;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC1775U interfaceC1775U, InterfaceC25604n interfaceC25604n, Integer num) {
        C1852h c1852hM3073c;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        num.intValue();
        float f10 = C24134l0.f81145a;
        C1852h c1852h = this.f80950a;
        if (c1852h != null) {
            interfaceC25604n2.mo31810P(1575390813);
            c1852hM3073c = C1853i.m3073c(-237350650, true, new C24126k0(this.f80951b, c1852h), interfaceC25604n2);
            interfaceC25604n2.mo31804J();
        } else {
            interfaceC25604n2.mo31810P(1575618259);
            interfaceC25604n2.mo31804J();
            c1852hM3073c = null;
        }
        Object objMo31795A = interfaceC25604n2.mo31795A();
        if (objMo31795A == InterfaceC25604n.a.f87992a) {
            objMo31795A = C0558f.m1093h(c1852hM3073c);
            interfaceC25604n2.mo31830t(objMo31795A);
        }
        InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
        if (c1852hM3073c != null) {
            interfaceC25623t0.setValue(c1852hM3073c);
        }
        C4276e c4276e = InterfaceC4274c.a.f14524e;
        InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
        InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(c4276e, false);
        int iM31805K = interfaceC25604n2.m31805K();
        InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
        InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar, interfaceC25604n2);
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
        InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
        if (interfaceC25604n2.mo31817g() || !C19981l.m26521c(interfaceC25604n2.mo31795A(), Integer.valueOf(iM31805K))) {
            C1360f.m2288d(iM31805K, interfaceC25604n2, iM31805K, bVar);
        }
        C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
        InterfaceC21237p interfaceC21237p = (InterfaceC21237p) interfaceC25623t0.getValue();
        if (interfaceC21237p == null) {
            interfaceC25604n2.mo31810P(-1538103400);
        } else {
            interfaceC25604n2.mo31810P(-326710903);
            interfaceC21237p.invoke(interfaceC25604n2, 0);
        }
        interfaceC25604n2.mo31804J();
        interfaceC25604n2.mo31831u();
        return Unit.f64582a;
    }
}
