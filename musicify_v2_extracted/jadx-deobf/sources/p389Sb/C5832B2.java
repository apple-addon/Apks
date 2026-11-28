package p389Sb;

import com.apple.android.music.R;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;
import p064Ck.C0662J;
import p089E1.C0953M;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5605l;
import p568bc.C9916a;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p920w0.C24225x3;
import p920w0.C24239z3;
import p921w1.C24281v;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.B2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5832B2 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f19607a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f19608b;

    public C5832B2(boolean z10, boolean z11) {
        this.f19607a = z10;
        this.f19608b = z11;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(aVar, C0953M.m1665f(interfaceC25604n2, R.dimen.padding_8), 0.0f, 0.0f, 0.0f, 14);
            interfaceC25604n2.mo31810P(1033903856);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C0662J(3);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            InterfaceC4280i interfaceC4280iM30493b = C24281v.m30493b(interfaceC4280iM8152j, false, (InterfaceC21233l) objMo31795A);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM30493b, interfaceC25604n2);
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
            InterfaceC4280i interfaceC4280iM19296b = ExtensionsKt.m19296b(aVar, "preference_radio_button", interfaceC25604n2);
            interfaceC25604n2.mo31810P(-255950082);
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            if (objMo31795A2 == c26305a) {
                objMo31795A2 = new C5825A2(0);
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            interfaceC25604n2.mo31804J();
            InterfaceC4280i interfaceC4280iM30493b2 = C24281v.m30493b(interfaceC4280iM19296b, false, (InterfaceC21233l) objMo31795A2);
            C25519E1 c25519e1 = C5068n.f17225d;
            C24239z3.m30455a(this.f19607a, interfaceC4280iM30493b2, this.f19608b, new C24225x3(((C9916a) interfaceC25604n2.mo31835y(c25519e1)).f36170J, ((C9916a) interfaceC25604n2.mo31835y(c25519e1)).f36213w, ((C9916a) interfaceC25604n2.mo31835y(c25519e1)).f36213w, ((C9916a) interfaceC25604n2.mo31835y(c25519e1)).f36213w), interfaceC25604n2, 48, 32);
            interfaceC25604n2.mo31831u();
        }
        return Unit.f64582a;
    }
}
