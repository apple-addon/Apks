package p920w0;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p118F9.C1360f;
import p151H0.C1852h;
import p170I.C2046C0;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5605l;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21237p;
import p808p1.C21390G0;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.Z5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24044Z5 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2046C0<Boolean> f80649a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1852h f80650b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C24092f6 f80651c;

    public C24044Z5(C2046C0 c2046c0, C1852h c1852h, C24092f6 c24092f6) {
        this.f80649a = c2046c0;
        this.f80650b = c1852h;
        this.f80651c = c24092f6;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
            InterfaceC4280i interfaceC4280iM6433a = C4279h.m6433a(InterfaceC4280i.a.f14547a, C21390G0.f69483a, new C24060b6(this.f80649a));
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iM31805K = interfaceC25604n2.m31805K();
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM6433a, interfaceC25604n2);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            if (interfaceC25604n2.mo31821k() == null) {
                C4060K.m6155g();
                throw null;
            }
            interfaceC25604n2.mo31801G();
            if (interfaceC25604n2.mo31817g()) {
                interfaceC25604n2.mo31802H(aVar);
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
            this.f80650b.invoke(this.f80651c, interfaceC25604n2, 6);
            interfaceC25604n2.mo31831u();
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
