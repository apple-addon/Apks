package com.apple.android.music.library3;

import com.apple.android.music.R;
import com.apple.android.music.library2.C12851a;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p089E1.C0953M;
import p114F5.C1288j;
import p116F7.C1320c;
import p118F9.C1365k;
import p128Fj.C1468q;
import p170I.C2042A0;
import p212K.C2942A0;
import p212K.C2980U;
import p214K1.C3076h;
import p228Kf.C3300f;
import p279N5.C3869Y;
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
import p377S.C5585e0;
import p377S.C5589f1;
import p377S.C5641x;
import p377S.C5642x0;
import p377S.C5647z;
import p377S.InterfaceC5512A;
import p389Sb.C6166w1;
import p397T.C6218a;
import p438V0.C7010r;
import p518Z0.AbstractC8041c;
import p568bc.C9916a;
import p568bc.C9921f;
import p568bc.C9922g;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p888u1.C23396a;
import p888u1.C23398c;
import p920w0.C23995S5;
import p920w0.C24218w3;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.library3.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12959X implements InterfaceC21238q<InterfaceC5512A, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1320c f45763a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C12851a f45764b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C2042A0 f45765c;

    public C12959X(C1320c c1320c, C2042A0 c2042a0, C12851a c12851a) {
        this.f45763a = c1320c;
        this.f45764b = c12851a;
        this.f45765c = c2042a0;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC5512A interfaceC5512A, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n.a.C26305a c26305a;
        InterfaceC5512A Card = interfaceC5512A;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(Card, "$this$Card");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(aVar, C0953M.m1665f(interfaceC25604n2, R.dimen.smaller_margin_8), 0.0f, 2);
            C5584e.l lVar = C5584e.f18974c;
            C4276e.a aVar2 = InterfaceC4274c.a.f14532m;
            C5647z c5647zM8244a = C5641x.m8244a(lVar, aVar2, interfaceC25604n2, 0);
            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8150h, interfaceC25604n2);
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
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c5647zM8244a, cVar, interfaceC25604n2);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0Mo31827q, eVar, interfaceC25604n2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(interfaceC25604n2, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(interfaceC25604n2, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, interfaceC25604n2);
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(C5589f1.m8211v(aVar, null, 3), 1.0f);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14529j, interfaceC25604n2, 0);
            int iHashCode2 = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q2 = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8194e, interfaceC25604n2);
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
            C25528H1.m31692c(c5574a1M8172a, cVar, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q2, eVar, interfaceC25604n2);
            C1365k.m2301e(iHashCode2, interfaceC25604n2, bVar, interfaceC25604n2, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, interfaceC25604n2);
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            C0953M.m1662c(new C5642x0(1.0f, true), interfaceC25604n2);
            AbstractC8041c abstractC8041cM29691a = C23398c.m29691a(R.drawable.ic_social_card_close, interfaceC25604n2, 6);
            C7010r c7010r = new C7010r(C23396a.m29690a(interfaceC25604n2, R.color.secondary_label_color), 5);
            InterfaceC4280i interfaceC4280iM8212w = C5589f1.m8212w(C5550O0.m8148f(aVar, C0953M.m1665f(interfaceC25604n2, R.dimen.smaller_margin_8)), null, 3);
            interfaceC25604n2.mo31810P(-264761859);
            C1320c c1320c = this.f45763a;
            boolean zMo31809O = interfaceC25604n2.mo31809O(c1320c);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a2 = InterfaceC25604n.a.f87992a;
            if (zMo31809O || objMo31795A == c26305a2) {
                objMo31795A = new C1288j(c1320c, 4);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            C2942A0.m4779a(abstractC8041cM29691a, "", C2980U.m4801c(interfaceC4280iM8212w, false, null, null, (InterfaceC21222a) objMo31795A, 15), null, null, 0.0f, c7010r, interfaceC25604n2, 56, 56);
            interfaceC25604n2.mo31831u();
            InterfaceC4280i interfaceC4280iM8194e2 = C5589f1.m8194e(C5589f1.m8211v(aVar, null, 3), 1.0f);
            C5647z c5647zM8244a2 = C5641x.m8244a(lVar, aVar2, interfaceC25604n2, 0);
            int iHashCode3 = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q3 = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iM8194e2, interfaceC25604n2);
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
            C25528H1.m31692c(c5647zM8244a2, cVar, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q3, eVar, interfaceC25604n2);
            C1365k.m2301e(iHashCode3, interfaceC25604n2, bVar, interfaceC25604n2, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c3, dVar, interfaceC25604n2);
            C12851a c12851a = this.f45764b;
            String str = c12851a.f45463a;
            C4276e.a aVar4 = InterfaceC4274c.a.f14533n;
            C5585e0 c5585e0 = new C5585e0(aVar4);
            C25519E1 c25519e1 = C5068n.f17226e;
            C23995S5.m30325b(str, c5585e0, ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36216z, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, ((C9922g) interfaceC25604n2.mo31835y(c25519e1)).f36263q.m24823d(interfaceC25604n2), interfaceC25604n2, 0, 0, 130040);
            InterfaceC25604n interfaceC25604n3 = interfaceC25604n2;
            interfaceC25604n3.mo31810P(-264734702);
            Float f10 = c12851a.f45464b;
            if (f10 == null) {
                c26305a = c26305a2;
            } else if (f10.floatValue() > 0.0f) {
                interfaceC25604n3.mo31810P(383218197);
                InterfaceC4280i interfaceC4280iM5179f = C3300f.m5179f(C5589f1.m8194e(C5550O0.m8148f(aVar, C0953M.m1665f(interfaceC25604n3, R.dimen.smaller_margin_8)), 1.0f), ((C9921f) interfaceC25604n3.mo31835y(C5068n.f17227f)).f36230f);
                long jM29690a = C23396a.m29690a(interfaceC25604n3, R.color.label_color);
                long jM29690a2 = C23396a.m29690a(interfaceC25604n3, R.color.primary_fill_color);
                float f11 = 0;
                interfaceC25604n3.mo31810P(-264714610);
                boolean zMo31809O2 = interfaceC25604n3.mo31809O(f10);
                Object objMo31795A2 = interfaceC25604n3.mo31795A();
                c26305a = c26305a2;
                if (zMo31809O2 || objMo31795A2 == c26305a) {
                    objMo31795A2 = new C6166w1(f10, 4);
                    interfaceC25604n3.mo31830t(objMo31795A2);
                }
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A2;
                Object objM3c = C0001b.m3c(interfaceC25604n3, -264710280);
                if (objM3c == c26305a) {
                    objM3c = new C1468q(2);
                    interfaceC25604n3.mo31830t(objM3c);
                }
                interfaceC25604n3.mo31804J();
                C24218w3.m30444c(interfaceC21222a, interfaceC4280iM5179f, jM29690a, jM29690a2, 0, f11, (InterfaceC21233l) objM3c, interfaceC25604n3, 1769472);
                interfaceC25604n3 = interfaceC25604n3;
                interfaceC25604n3.mo31804J();
            } else {
                c26305a = c26305a2;
                interfaceC25604n3.mo31810P(384032784);
                C24218w3.m30445d(C3300f.m5179f(C5589f1.m8194e(C5550O0.m8148f(aVar, C0953M.m1665f(interfaceC25604n3, R.dimen.smaller_margin_8)), 1.0f), ((C9921f) interfaceC25604n3.mo31835y(C5068n.f17227f)).f36230f), C23396a.m29690a(interfaceC25604n3, R.color.label_color), C23396a.m29690a(interfaceC25604n3, R.color.primary_fill_color), 0, 0, interfaceC25604n3, 24576, 8);
                interfaceC25604n3.mo31804J();
            }
            interfaceC25604n3.mo31804J();
            interfaceC25604n3.mo31810P(-264683222);
            String str2 = c12851a.f45465c;
            if (str2 != null) {
                InterfaceC4280i interfaceC4280iM8150h2 = C5550O0.m8150h(C5589f1.m8194e(C5589f1.m8211v(aVar, null, 3), 1.0f), 0.0f, C0953M.m1665f(interfaceC25604n3, R.dimen.default_padding), 1);
                C5647z c5647zM8244a3 = C5641x.m8244a(lVar, aVar4, interfaceC25604n3, 48);
                int iHashCode4 = Long.hashCode(interfaceC25604n3.mo31823m());
                InterfaceC25533J0 interfaceC25533J0Mo31827q4 = interfaceC25604n3.mo31827q();
                InterfaceC4280i interfaceC4280iM6435c4 = C4279h.m6435c(interfaceC4280iM8150h2, interfaceC25604n3);
                if (interfaceC25604n3.mo31821k() == null) {
                    C4060K.m6155g();
                    throw null;
                }
                interfaceC25604n3.mo31801G();
                if (interfaceC25604n3.mo31817g()) {
                    interfaceC25604n3.mo31802H(aVar3);
                } else {
                    interfaceC25604n3.mo31828r();
                }
                C25528H1.m31692c(c5647zM8244a3, cVar, interfaceC25604n3);
                C25528H1.m31692c(interfaceC25533J0Mo31827q4, eVar, interfaceC25604n3);
                C1365k.m2301e(iHashCode4, interfaceC25604n3, bVar, interfaceC25604n3, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c4, dVar, interfaceC25604n3);
                InterfaceC4280i interfaceC4280iM8212w2 = C5589f1.m8212w(aVar, null, 3);
                interfaceC25604n3.mo31810P(-1920909135);
                C2042A0 c2042a0 = this.f45765c;
                boolean zMo31809O3 = interfaceC25604n3.mo31809O(c2042a0);
                Object objMo31795A3 = interfaceC25604n3.mo31795A();
                if (zMo31809O3 || objMo31795A3 == c26305a) {
                    objMo31795A3 = new C3869Y(c2042a0, 2);
                    interfaceC25604n3.mo31830t(objMo31795A3);
                }
                interfaceC25604n3.mo31804J();
                InterfaceC25604n interfaceC25604n4 = interfaceC25604n3;
                C23995S5.m30325b(str2, C2980U.m4801c(interfaceC4280iM8212w2, false, null, null, (InterfaceC21222a) objMo31795A3, 15), C23396a.m29690a(interfaceC25604n3, R.color.color_primary), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) interfaceC25604n3.mo31835y(c25519e1)).f36260n.m24823d(interfaceC25604n3), interfaceC25604n4, 0, 0, 131064);
                interfaceC25604n3 = interfaceC25604n4;
                interfaceC25604n3.mo31831u();
            }
            interfaceC25604n3.mo31804J();
            interfaceC25604n3.mo31831u();
            interfaceC25604n3.mo31831u();
        }
        return Unit.f64582a;
    }
}
