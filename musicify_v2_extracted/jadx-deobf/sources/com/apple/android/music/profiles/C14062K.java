package com.apple.android.music.profiles;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5584e;
import p377S.C5641x;
import p377S.C5647z;
import p418U.InterfaceC6518d;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21238q;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p985z1.C25672c;

/* JADX INFO: renamed from: com.apple.android.music.profiles.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C14062K implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC14074W.d f48937a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C25672c f48938b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C14042D f48939c;

    public C14062K(AbstractC14074W.d dVar, C25672c c25672c, C14042D c14042d) {
        this.f48937a = dVar;
        this.f48938b = c25672c;
        this.f48939c = c14042d;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC6518d item = interfaceC6518d;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, interfaceC25604n2, 0);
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
            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
            C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
            interfaceC25604n2.mo31810P(1494372540);
            AbstractC14074W.d dVar = this.f48937a;
            C14085d0 c14085d0 = dVar.f48970c;
            if (c14085d0.f49005f) {
                C14087e0.m17630b(c14085d0, interfaceC25604n2, 0);
            }
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(1494381681);
            boolean zMo31797C = interfaceC25604n2.mo31797C(dVar);
            C14042D c14042d = this.f48939c;
            boolean zMo31809O = zMo31797C | interfaceC25604n2.mo31809O(c14042d);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C14061J(dVar, 0, c14042d);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            C14087e0.m17629a(null, dVar.f48970c, this.f48938b, (InterfaceC21222a) objMo31795A, interfaceC25604n2, 0);
            interfaceC25604n2.mo31831u();
        }
        return Unit.f64582a;
    }
}
