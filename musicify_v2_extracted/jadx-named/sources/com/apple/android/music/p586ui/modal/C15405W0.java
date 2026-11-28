package com.apple.android.music.p586ui.modal;

import kotlin.Unit;
import p212K.C2949E;
import p212K.C3058w;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p343Q7.C4743b;
import p368Rb.C5068n;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p539a0.C8365h;
import p568bc.C9916a;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p921w1.C24281v;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.W0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15405W0 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4280i f52182a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f52183b;

    public C15405W0(InterfaceC4280i interfaceC4280i, int i10) {
        this.f52182a = interfaceC4280i;
        this.f52183b = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC4280i interfaceC4280iM4782a;
        int i10 = 6;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            interfaceC25604n2.mo31810P(-1721538361);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C4743b(i10);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            InterfaceC4280i interfaceC4280iM30493b = C24281v.m30493b(this.f52182a, false, (InterfaceC21233l) objMo31795A);
            C5584e.k kVar = C5584e.f18972a;
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.m8186g(C15407X0.f52200c), InterfaceC4274c.a.f14529j, interfaceC25604n2, 6);
            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM30493b, interfaceC25604n2);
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
            C25528H1.m31692c(c5574a1M8172a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
            C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
            interfaceC25604n2.mo31810P(-1186088207);
            for (int i11 = 0; i11 < 4; i11++) {
                int i12 = this.f52183b;
                InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
                if (i11 < i12) {
                    interfaceC25604n2.mo31810P(-1924484106);
                    interfaceC4280iM4782a = C3058w.m4886b(aVar2, ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36216z, C8365h.f29043a);
                    interfaceC25604n2.mo31804J();
                } else {
                    interfaceC25604n2.mo31810P(-1924284156);
                    interfaceC4280iM4782a = C2949E.m4782a(C15407X0.f52201d, ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36167G, aVar2, C8365h.f29043a);
                    interfaceC25604n2.mo31804J();
                }
                C5605l.m8222a(C5589f1.m8203n(aVar2, C15407X0.f52199b).mo6436d1(interfaceC4280iM4782a), interfaceC25604n2, 0);
            }
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31831u();
        }
        return Unit.f64582a;
    }
}
