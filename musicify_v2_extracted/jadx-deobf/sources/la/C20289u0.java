package la;

import com.apple.android.music.R;
import kotlin.Unit;
import p089E1.C0953M;
import p212K.C2942A0;
import p292Nj.C4060K;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p438V0.C7010r;
import p518Z0.AbstractC8041c;
import p568bc.C9922g;
import p757m1.InterfaceC20527k;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21237p;
import p888u1.C23398c;
import p920w0.C23995S5;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: la.u0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20289u0 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long f65823a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f65824b;

    public C20289u0(long j10, String str) {
        this.f65823a = j10;
        this.f65824b = str;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C4276e.b bVar = InterfaceC4274c.a.f14530k;
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, bVar, interfaceC25604n2, 48);
            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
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
            C25528H1.m31692c(c5574a1M8172a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
            C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
            AbstractC8041c abstractC8041cM29691a = C23398c.m29691a(R.drawable.concerts_badge_ticket, interfaceC25604n2, 6);
            InterfaceC20527k.a.e eVar = InterfaceC20527k.a.f66631b;
            long j10 = this.f65823a;
            C2942A0.m4779a(abstractC8041cM29691a, null, null, null, eVar, 0.0f, new C7010r(j10, 5), interfaceC25604n2, 24632, 44);
            C0953M.m1662c(C5589f1.m8208s(aVar, C20155F1.f65173d), interfaceC25604n2);
            C23995S5.m30325b(this.f65824b, null, j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36246J.m24823d(interfaceC25604n2), interfaceC25604n2, 0, 0, 131066);
            interfaceC25604n2.mo31831u();
        }
        return Unit.f64582a;
    }
}
