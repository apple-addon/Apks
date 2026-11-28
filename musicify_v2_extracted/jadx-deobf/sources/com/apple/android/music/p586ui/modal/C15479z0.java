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
import p920w0.C24218w3;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.z0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15479z0 implements InterfaceC21238q<InterfaceC5512A, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f52431a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21222a<Unit> f52432b;

    public C15479z0(String str, InterfaceC21222a<Unit> interfaceC21222a) {
        this.f52431a = str;
        this.f52432b = interfaceC21222a;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC5512A interfaceC5512A, InterfaceC25604n interfaceC25604n, Integer num) {
        float f10;
        InterfaceC25604n interfaceC25604n2;
        InterfaceC5512A Card = interfaceC5512A;
        InterfaceC25604n interfaceC25604n3 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(Card, "$this$Card");
        if ((iIntValue & 17) == 16 && interfaceC25604n3.mo31820j()) {
            interfaceC25604n3.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(C5550O0.m8148f(aVar, C15420c1.f52250b), 1.0f);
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
            interfaceC25604n3.mo31810P(1398672919);
            String str = this.f52431a;
            if (str != null) {
                interfaceC25604n2 = interfaceC25604n3;
                f10 = 1.0f;
                C23995S5.m30325b(str, null, ((C9916a) interfaceC25604n3.mo31835y(C5068n.f17225d)).f36216z, 0L, null, null, null, 0L, null, new C3076h(5), 0L, 0, false, 0, 0, null, ((C9922g) interfaceC25604n3.mo31835y(C5068n.f17226e)).f36258l.m24823d(interfaceC25604n3), interfaceC25604n2, 0, 0, 130042);
            } else {
                f10 = 1.0f;
                interfaceC25604n2 = interfaceC25604n3;
            }
            interfaceC25604n2.mo31804J();
            C24218w3.m30445d(C5589f1.m8194e(C5550O0.m8150h(aVar, 0.0f, C15420c1.f52249a, 1), f10), 0L, 0L, 0, 0, interfaceC25604n2, 24582, 14);
            C23941L.m30294c(this.f52432b, new C5585e0(InterfaceC4274c.a.f14534o), false, null, null, null, C15396S.f52142a, interfaceC25604n2, C16311C.ENCODING_PCM_32BIT, 508);
            interfaceC25604n2.mo31831u();
        }
        return Unit.f64582a;
    }
}
