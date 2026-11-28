package com.apple.android.music.p586ui.modal;

import bi.C10076o;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p039Bh.C0404b;
import p089E1.C0953M;
import p170I.C2141q0;
import p292Nj.C4060K;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5641x;
import p377S.C5647z;
import p418U.InterfaceC6518d;
import p438V0.C7017y;
import p517Z.C8029c;
import p568bc.C9916a;
import p568bc.C9927l;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21238q;
import p920w0.C24225x3;
import p920w0.C24239z3;
import p921w1.C24271l;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15371F implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C15381K f52041a;

    public C15371F(C15381K c15381k) {
        this.f52041a = c15381k;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
        boolean z10 = true;
        InterfaceC6518d item = interfaceC6518d;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C15381K c15381k = this.f52041a;
            C15410Z c15410z = c15381k.f52083d;
            C15419c0 c15419c0 = c15410z != null ? c15410z.f52209c : null;
            interfaceC25604n2.mo31810P(-399862873);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            if (c15419c0 != null) {
                C0953M.m1662c(C5589f1.m8195f(aVar, ((C9927l) interfaceC25604n2.mo31835y(C5068n.f17224c)).f36375g), interfaceC25604n2);
                C15416b0.m19256a(c15419c0, interfaceC25604n2, 0);
                C0953M.m1662c(C5589f1.m8195f(aVar, 6), interfaceC25604n2);
                Unit unit = Unit.f64582a;
            }
            interfaceC25604n2.mo31804J();
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(C0404b.m726g(aVar), C15375H.f52063k, 0.0f, 2);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, interfaceC25604n2, 0);
            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8150h, interfaceC25604n2);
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
            interfaceC25604n2.mo31810P(1679401024);
            int i10 = 0;
            for (Object obj : c15381k.f52080a) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    C10076o.m14396z();
                    throw null;
                }
                C15410Z c15410z2 = (C15410Z) obj;
                C15419c0 c15419c1 = c15410z2.f52209c;
                InterfaceC4280i interfaceC4280iM8195f = C5589f1.m8195f(C5589f1.m8194e(aVar, 1.0f), C15375H.f52065m);
                int i12 = c15381k.f52082c;
                int i13 = c15410z2.f52211e;
                boolean z11 = i13 == i12 ? z10 : false;
                C24271l c24271l = new C24271l(3);
                interfaceC25604n2.mo31810P(-542727076);
                boolean zMo31797C = interfaceC25604n2.mo31797C(c15410z2);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C2141q0(c15410z2, 7);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                InterfaceC4280i interfaceC4280iM10559b = C8029c.m10559b(interfaceC4280iM8195f, z11, false, c24271l, (InterfaceC21222a) objMo31795A, 10);
                C4276e.b bVar = InterfaceC4274c.a.f14530k;
                C5584e.k kVar = C5584e.f18972a;
                C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.m8186g(C15375H.f52064l), bVar, interfaceC25604n2, 54);
                int iHashCode2 = Long.hashCode(interfaceC25604n2.mo31823m());
                InterfaceC25533J0 interfaceC25533J0Mo31827q2 = interfaceC25604n2.mo31827q();
                InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM10559b, interfaceC25604n2);
                InterfaceC21000g.f68439I.getClass();
                C20956E.a aVar3 = InterfaceC21000g.a.f68441b;
                if (interfaceC25604n2.mo31821k() == null) {
                    C4060K.m6155g();
                    throw null;
                }
                interfaceC25604n2.mo31801G();
                if (interfaceC25604n2.mo31817g()) {
                    interfaceC25604n2.mo31802H(aVar3);
                } else {
                    interfaceC25604n2.mo31828r();
                }
                C25528H1.m31692c(c5574a1M8172a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                C25528H1.m31692c(interfaceC25533J0Mo31827q2, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode2), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c2, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                interfaceC25604n2.mo31810P(-1977128061);
                C15419c0 c15419c2 = c15410z2.f52209c;
                if (c15419c2 != null) {
                    boolean z12 = i13 == i12 ? z10 : false;
                    C15406X c15406x = c15410z2.f52208b;
                    long j10 = c15406x != null ? c15406x.f52188e : C7017y.f23609f;
                    C25519E1 c25519e1 = C5068n.f17225d;
                    C24239z3.m30455a(z12, null, false, new C24225x3(j10, ((C9916a) interfaceC25604n2.mo31835y(c25519e1)).f36189b, ((C9916a) interfaceC25604n2.mo31835y(c25519e1)).f36189b, ((C9916a) interfaceC25604n2.mo31835y(c25519e1)).f36189b), interfaceC25604n2, 48, 44);
                    C15416b0.m19257b(c15419c2, interfaceC25604n2, 0);
                }
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31831u();
                c15381k = c15381k;
                i10 = i11;
                z10 = true;
            }
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31831u();
        }
        return Unit.f64582a;
    }
}
