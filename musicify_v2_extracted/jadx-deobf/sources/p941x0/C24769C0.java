package p941x0;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p118F9.C1360f;
import p170I.C2046C0;
import p292Nj.C4060K;
import p293O.C4214g1;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5605l;
import p438V0.C6966L;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: x0.C0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24769C0 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2046C0.d f84321a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f84322b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C25665X f84323c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC21237p<InterfaceC25604n, Integer, Unit> f84324d;

    public C24769C0(C2046C0.d dVar, long j10, C25665X c25665x, InterfaceC21237p interfaceC21237p) {
        this.f84321a = dVar;
        this.f84322b = j10;
        this.f84323c = c25665x;
        this.f84324d = interfaceC21237p;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            C2046C0.d dVar = this.f84321a;
            boolean zMo31809O = interfaceC25604n2.mo31809O(dVar);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C4214g1(dVar, 9);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            InterfaceC4280i interfaceC4280iM9336a = C6966L.m9336a(aVar, (InterfaceC21233l) objMo31795A);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iM31805K = interfaceC25604n2.m31805K();
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM9336a, interfaceC25604n2);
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
            C24777G0.m30851b(this.f84322b, this.f84323c, this.f84324d, interfaceC25604n2, 0);
            interfaceC25604n2.mo31831u();
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
