package com.apple.android.music.p586ui.modal;

import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p214K1.C3076h;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5584e;
import p377S.C5585e0;
import p377S.C5589f1;
import p377S.C5641x;
import p377S.C5647z;
import p377S.InterfaceC5512A;
import p568bc.C9916a;
import p568bc.C9922g;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21238q;
import p920w0.C23941L;
import p920w0.C23995S5;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.r0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15463r0 implements InterfaceC21238q<InterfaceC5512A, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f52387a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f52388b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21222a<Unit> f52389c;

    public C15463r0(String str, String str2, InterfaceC21222a<Unit> interfaceC21222a) {
        this.f52387a = str;
        this.f52388b = str2;
        this.f52389c = interfaceC21222a;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC5512A interfaceC5512A, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2;
        InterfaceC5512A Card = interfaceC5512A;
        InterfaceC25604n interfaceC25604n3 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(Card, "$this$Card");
        if ((iIntValue & 17) == 16 && interfaceC25604n3.mo31820j()) {
            interfaceC25604n3.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(C5550O0.m8148f(aVar, C15467t0.f52401b), 1.0f);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, interfaceC25604n3, 0);
            int iHashCode = Long.hashCode(interfaceC25604n3.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n3.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8194e, interfaceC25604n3);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            if (interfaceC25604n3.mo31821k() == null) {
                C4060K.m6155g();
                throw null;
            }
            interfaceC25604n3.mo31801G();
            if (interfaceC25604n3.mo31817g()) {
                interfaceC25604n3.mo31802H(aVar2);
            } else {
                interfaceC25604n3.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n3);
            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n3);
            C25528H1.m31690a(interfaceC25604n3, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(interfaceC25604n3, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n3);
            interfaceC25604n3.mo31810P(800844483);
            String str = this.f52387a;
            if (str != null) {
                C23995S5.m30325b(str, null, ((C9916a) interfaceC25604n3.mo31835y(C5068n.f17225d)).f36216z, 0L, null, null, null, 0L, null, new C3076h(5), 0L, 0, false, 0, 0, null, ((C9922g) interfaceC25604n3.mo31835y(C5068n.f17226e)).f36258l.m24823d(interfaceC25604n3), interfaceC25604n3, 0, 0, 130042);
                interfaceC25604n3 = interfaceC25604n3;
            }
            interfaceC25604n3.mo31804J();
            interfaceC25604n3.mo31810P(800855685);
            String str2 = this.f52388b;
            if (str2 != null) {
                interfaceC25604n2 = interfaceC25604n3;
                C23995S5.m30325b(str2, C5550O0.m8150h(aVar, 0.0f, C15467t0.f52400a, 1), ((C9916a) interfaceC25604n3.mo31835y(C5068n.f17225d)).f36216z, 0L, null, null, null, 0L, null, new C3076h(5), 0L, 0, false, 0, 0, null, ((C9922g) interfaceC25604n3.mo31835y(C5068n.f17226e)).f36258l.m24823d(interfaceC25604n3), interfaceC25604n2, 48, 0, 130040);
            } else {
                interfaceC25604n2 = interfaceC25604n3;
            }
            interfaceC25604n2.mo31804J();
            C23941L.m30294c(this.f52389c, new C5585e0(InterfaceC4274c.a.f14534o), false, null, null, null, C15391P.f52127a, interfaceC25604n2, C16311C.ENCODING_PCM_32BIT, 508);
            interfaceC25604n2.mo31831u();
        }
        return Unit.f64582a;
    }
}
