package com.apple.android.music.p586ui.modal;

import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import p088E0.C0938x;
import p089E1.C0953M;
import p151H0.C1852h;
import p151H0.C1853i;
import p212K.C3058w;
import p253M0.C3586s;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5641x;
import p377S.C5647z;
import p438V0.C7017y;
import p539a0.C8364g;
import p558b0.C9638T0;
import p568bc.C9921f;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p920w0.C23995S5;
import p920w0.C24034Y2;
import p920w0.C24121j3;
import p920w0.C24206u5;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import p985z1.C25665X;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.o1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15456o1 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f52367a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f52368b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0<String> f52369c;

    public C15456o1(String str, String str2, InterfaceC25623t0 interfaceC25623t0) {
        this.f52367a = str;
        this.f52368b = str2;
        this.f52369c = interfaceC25623t0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        int i10;
        InterfaceC4280i.a aVar;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(aVar2, 1.0f);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, interfaceC25604n2, 0);
            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8194e, interfaceC25604n2);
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
            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
            C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
            interfaceC25604n2.mo31810P(1434991024);
            String str = this.f52367a;
            if (str == null) {
                i10 = R.dimen.smaller_margin_8;
                aVar = aVar2;
            } else {
                i10 = R.dimen.smaller_margin_8;
                C23995S5.m30325b(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n2, 0, 0, 262142);
                interfaceC25604n2 = interfaceC25604n2;
                aVar = aVar2;
                C0953M.m1662c(C5589f1.m8195f(aVar, C0953M.m1665f(interfaceC25604n2, i10)), interfaceC25604n2);
            }
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(1434998650);
            String str2 = this.f52368b;
            C1852h c1852hM3073c = str2 != null ? C1853i.m3073c(-719407423, true, new C15453n1(str2), interfaceC25604n2) : null;
            interfaceC25604n2.mo31804J();
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(C5589f1.m8194e(aVar, 1.0f), 0.0f, C0953M.m1665f(interfaceC25604n2, R.dimen.default_padding), 0.0f, C0953M.m1665f(interfaceC25604n2, i10), 5);
            long j10 = C0938x.m1639m(interfaceC25604n2).f36208r;
            C25519E1 c25519e1 = C5068n.f17227f;
            InterfaceC4280i interfaceC4280iM4886b = C3058w.m4886b(interfaceC4280iM8152j, j10, ((C9921f) interfaceC25604n2.mo31835y(c25519e1)).f36234j);
            C25665X c25665xM24823d = C0938x.m1640n(interfaceC25604n2).f36266t.m24823d(interfaceC25604n2);
            InterfaceC25623t0<String> interfaceC25623t0 = this.f52369c;
            String value = interfaceC25623t0.getValue();
            C9638T0 c9638t0 = new C9638T0(0, 1, 0, C13449BR.elapsedTimeFormatted);
            C24034Y2 c24034y2 = C24034Y2.f80582a;
            long j11 = C0938x.m1639m(interfaceC25604n2).f36216z;
            long j12 = C0938x.m1639m(interfaceC25604n2).f36216z;
            long j13 = C0938x.m1639m(interfaceC25604n2).f36196f;
            long j14 = C0938x.m1639m(interfaceC25604n2).f36208r;
            long j15 = C7017y.f23611h;
            InterfaceC25604n interfaceC25604n3 = interfaceC25604n2;
            C24206u5 c24206u5M30354c = C24034Y2.m30354c(j11, j12, j13, j14, j15, j15, C0938x.m1639m(interfaceC25604n2).f36161A, C0938x.m1639m(interfaceC25604n2).f36161A, interfaceC25604n3, 1744824268);
            C8364g c8364g = ((C9921f) interfaceC25604n3.mo31835y(c25519e1)).f36234j;
            interfaceC25604n3.mo31810P(1435024318);
            boolean zMo31809O = interfaceC25604n3.mo31809O(interfaceC25623t0);
            Object objMo31795A = interfaceC25604n3.mo31795A();
            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C3586s(interfaceC25623t0, 9);
                interfaceC25604n3.mo31830t(objMo31795A);
            }
            interfaceC25604n3.mo31804J();
            C24121j3.m30385b(value, (InterfaceC21233l) objMo31795A, interfaceC4280iM4886b, false, c25665xM24823d, c1852hM3073c, null, c9638t0, null, 0, 0, c8364g, c24206u5M30354c, interfaceC25604n3, 0, 0, 2064216);
            interfaceC25604n3.mo31831u();
        }
        return Unit.f64582a;
    }
}
