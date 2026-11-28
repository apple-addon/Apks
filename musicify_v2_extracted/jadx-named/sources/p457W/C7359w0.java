package p457W;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p118F9.C1360f;
import p151H0.C1852h;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5580c1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.InterfaceC5555R0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21237p;
import p822q0.C21773W0;
import p822q0.C21809k;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: W.w0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C7359w0 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24955a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1852h f24956b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f24957c;

    public /* synthetic */ C7359w0(C1852h c1852h, Object obj, int i10) {
        this.f24955a = i10;
        this.f24956b = c1852h;
        this.f24957c = obj;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f24955a;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i10) {
            case 0:
                if (interfaceC25604n.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    this.f24956b.invoke((C7357v0) this.f24957c, interfaceC25604n, 0);
                } else {
                    interfaceC25604n.mo31803I();
                }
                return Unit.f64582a;
            case 1:
                if (interfaceC25604n.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    InterfaceC4280i interfaceC4280iM8147e = C5550O0.m8147e(C5589f1.m8190a(InterfaceC4280i.a.f14547a, C21809k.f70912a, C21809k.f70913b), (InterfaceC5555R0) this.f24957c);
                    C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18976e, InterfaceC4274c.a.f14530k, interfaceC25604n, 54);
                    int iM31805K = interfaceC25604n.m31805K();
                    InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n.mo31827q();
                    InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8147e, interfaceC25604n);
                    InterfaceC21000g.f68439I.getClass();
                    C20956E.a aVar = InterfaceC21000g.a.f68441b;
                    if (interfaceC25604n.mo31821k() == null) {
                        C4060K.m6155g();
                        throw null;
                    }
                    interfaceC25604n.mo31801G();
                    if (interfaceC25604n.mo31817g()) {
                        interfaceC25604n.mo31802H(aVar);
                    } else {
                        interfaceC25604n.mo31828r();
                    }
                    C25528H1.m31692c(c5574a1M8172a, InterfaceC21000g.a.f68445f, interfaceC25604n);
                    C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n);
                    InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
                    if (interfaceC25604n.mo31817g() || !C19981l.m26521c(interfaceC25604n.mo31795A(), Integer.valueOf(iM31805K))) {
                        C1360f.m2288d(iM31805K, interfaceC25604n, iM31805K, bVar);
                    }
                    C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n);
                    this.f24956b.invoke(C5580c1.f18968a, interfaceC25604n, 6);
                    interfaceC25604n.mo31831u();
                } else {
                    interfaceC25604n.mo31803I();
                }
                return Unit.f64582a;
            default:
                if (interfaceC25604n.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    C1852h c1852h = (C1852h) this.f24957c;
                    C1852h c1852h2 = this.f24956b;
                    if (c1852h2 == null) {
                        interfaceC25604n.mo31810P(1845819398);
                        C21773W0.m28477d(c1852h, interfaceC25604n, 0);
                        interfaceC25604n.mo31804J();
                    } else {
                        interfaceC25604n.mo31810P(1845823628);
                        C21773W0.m28474a(c1852h, c1852h2, interfaceC25604n, 0);
                        interfaceC25604n.mo31804J();
                    }
                } else {
                    interfaceC25604n.mo31803I();
                }
                return Unit.f64582a;
        }
    }

    public /* synthetic */ C7359w0(InterfaceC5555R0 interfaceC5555R0, C1852h c1852h) {
        this.f24955a = 1;
        this.f24957c = interfaceC5555R0;
        this.f24956b = c1852h;
    }
}
