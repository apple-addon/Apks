package com.apple.android.music.p586ui.modal;

import android.view.View;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p377S.C5515B;
import p377S.C5550O0;
import p377S.C5584e;
import p377S.C5640w1;
import p377S.C5641x;
import p377S.C5643x1;
import p377S.C5647z;
import p377S.InterfaceC5512A;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21238q;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.J0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15380J0 implements InterfaceC21238q<InterfaceC5512A, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1852h f52077a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ float f52078b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21222a<Unit> f52079c;

    public C15380J0(C1852h c1852h, float f10, InterfaceC21222a interfaceC21222a) {
        this.f52077a = c1852h;
        this.f52078b = f10;
        this.f52079c = interfaceC21222a;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC5512A interfaceC5512A, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC5512A BottomSheetScaffold = interfaceC5512A;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(BottomSheetScaffold, "$this$BottomSheetScaffold");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            WeakHashMap<View, C5640w1> weakHashMap = C5640w1.f19107x;
            InterfaceC4280i interfaceC4280iM8147e = C5550O0.m8147e(aVar, C5643x1.m8246b(C5640w1.a.m8242c(interfaceC25604n2).f19112e, interfaceC25604n2));
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, interfaceC25604n2, 0);
            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8147e, interfaceC25604n2);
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
            this.f52077a.mo3070k(C5515B.f18790a, new C4292f(this.f52078b), this.f52079c, interfaceC25604n2, 6);
            interfaceC25604n2.mo31831u();
        }
        return Unit.f64582a;
    }
}
