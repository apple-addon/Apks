package com.apple.android.music.p586ui.modal;

import com.apple.android.music.playback.C13449BR;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p128Fj.C1464m;
import p212K.C2980U;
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
import p418U.InterfaceC6518d;
import p568bc.C9927l;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21239r;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15369E implements InterfaceC21239r<InterfaceC6518d, Integer, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List<C15410Z> f52039a;

    public C15369E(List<C15410Z> list) {
        this.f52039a = list;
    }

    @Override // p803oi.InterfaceC21239r
    public final Unit invoke(InterfaceC6518d interfaceC6518d, Integer num, InterfaceC25604n interfaceC25604n, Integer num2) {
        InterfaceC6518d items = interfaceC6518d;
        int iIntValue = num.intValue();
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue2 = num2.intValue();
        C19981l.m26525g(items, "$this$items");
        if ((iIntValue2 & 48) == 0) {
            iIntValue2 |= interfaceC25604n2.mo31815e(iIntValue) ? 32 : 16;
        }
        if ((iIntValue2 & C13449BR.footerAction) == 144 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C15410Z c15410z = this.f52039a.get(iIntValue);
            InterfaceC4280i interfaceC4280iM8195f = C5589f1.m8195f(C5589f1.m8194e(InterfaceC4280i.a.f14547a, 1.0f), C15375H.f52054b);
            interfaceC25604n2.mo31810P(2032463681);
            boolean zMo31797C = interfaceC25604n2.mo31797C(c15410z);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C1464m(c15410z, 11);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(C2980U.m4801c(interfaceC4280iM8195f, false, null, null, (InterfaceC21222a) objMo31795A, 15), ((C9927l) interfaceC25604n2.mo31835y(C5068n.f17224c)).f36370b, 0.0f, 2);
            C4276e.b bVar = InterfaceC4274c.a.f14530k;
            C5584e.k kVar = C5584e.f18972a;
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.m8186g(C15375H.f52058f), bVar, interfaceC25604n2, 54);
            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8150h, interfaceC25604n2);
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
            interfaceC25604n2.mo31810P(1749611824);
            C15406X c15406x = c15410z.f52208b;
            if (c15406x != null) {
                ContextMenuImageKt.m19246a(c15406x, interfaceC25604n2, 0);
            }
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(1749615886);
            C15419c0 c15419c0 = c15410z.f52209c;
            if (c15419c0 != null) {
                C15416b0.m19256a(c15419c0, interfaceC25604n2, 0);
            }
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31831u();
        }
        return Unit.f64582a;
    }
}
