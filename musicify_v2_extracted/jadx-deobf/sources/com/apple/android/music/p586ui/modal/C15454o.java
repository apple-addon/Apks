package com.apple.android.music.p586ui.modal;

import ac.C8476c;
import kotlin.Unit;
import p089E1.C0953M;
import p151H0.C1852h;
import p212K.C3058w;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5515B;
import p377S.C5550O0;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5641x;
import p377S.C5647z;
import p568bc.C9916a;
import p568bc.C9921f;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21237p;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15454o implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1852h f52361a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21237p<InterfaceC25604n, Integer, Unit> f52362b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1852h f52363c;

    public C15454o(C1852h c1852h, InterfaceC21237p interfaceC21237p, C1852h c1852h2) {
        this.f52361a = c1852h;
        this.f52362b = interfaceC21237p;
        this.f52363c = c1852h2;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8148f = C5550O0.m8148f(C3058w.m4886b(aVar, ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36207q, ((C9921f) interfaceC25604n2.mo31835y(C5068n.f17227f)).f36225a), C8476c.f29385a);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, interfaceC25604n2, 0);
            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8148f, interfaceC25604n2);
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
            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
            C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
            C5515B c5515b = C5515B.f18790a;
            interfaceC25604n2.mo31810P(593851646);
            C1852h c1852h = this.f52361a;
            if (c1852h != null) {
                c1852h.invoke(interfaceC25604n2, 0);
                C0953M.m1662c(C5589f1.m8195f(C5589f1.m8194e(aVar, 1.0f), C8476c.f29386b), interfaceC25604n2);
            }
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(593860379);
            InterfaceC21237p<InterfaceC25604n, Integer, Unit> interfaceC21237p = this.f52362b;
            if (interfaceC21237p != null) {
                interfaceC21237p.invoke(interfaceC25604n2, 0);
                C0953M.m1662c(C5589f1.m8195f(C5589f1.m8194e(aVar, 1.0f), C8476c.f29387c), interfaceC25604n2);
            }
            interfaceC25604n2.mo31804J();
            this.f52363c.invoke(c5515b, interfaceC25604n2, 6);
            interfaceC25604n2.mo31831u();
        }
        return Unit.f64582a;
    }
}
