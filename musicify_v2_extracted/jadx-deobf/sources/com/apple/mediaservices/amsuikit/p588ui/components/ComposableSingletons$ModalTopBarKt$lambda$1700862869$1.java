package com.apple.mediaservices.amsuikit.p588ui.components;

import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitTheme;
import kotlin.Metadata;
import kotlin.Unit;
import p212K.C3058w;
import p228Kf.C3300f;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5584e;
import p377S.C5641x;
import p377S.C5647z;
import p438V0.C6981a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.ComposableSingletons$ModalTopBarKt$lambda$-1700862869$1, reason: invalid class name */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ComposableSingletons$ModalTopBarKt$lambda$1700862869$1 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
    public static final ComposableSingletons$ModalTopBarKt$lambda$1700862869$1 INSTANCE = new ComposableSingletons$ModalTopBarKt$lambda$1700862869$1();

    @Override // p803oi.InterfaceC21237p
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        invoke(interfaceC25604n, num.intValue());
        return Unit.f64582a;
    }

    public final void invoke(InterfaceC25604n interfaceC25604n, int i10) {
        if ((i10 & 3) == 2 && interfaceC25604n.mo31820j()) {
            interfaceC25604n.mo31803I();
            return;
        }
        InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
        AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
        InterfaceC4280i interfaceC4280iM4886b = C3058w.m4886b(C3300f.m5179f(aVar, aMSUIKitTheme.getModalBottomSheetTheme(interfaceC25604n, 6).getDialogShape()), aMSUIKitTheme.getColorScheme(interfaceC25604n, 6).m32764getWhite0d7_KjU(), C6981a0.f23513a);
        C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, interfaceC25604n, 0);
        int iHashCode = Long.hashCode(interfaceC25604n.mo31823m());
        InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n.mo31827q();
        InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM4886b, interfaceC25604n);
        InterfaceC21000g.f68439I.getClass();
        C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
        if (interfaceC25604n.mo31821k() == null) {
            C4060K.m6155g();
            throw null;
        }
        interfaceC25604n.mo31801G();
        if (interfaceC25604n.mo31817g()) {
            interfaceC25604n.mo31802H(aVar2);
        } else {
            interfaceC25604n.mo31828r();
        }
        C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n);
        C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n);
        C25528H1.m31690a(interfaceC25604n, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
        C25528H1.m31691b(interfaceC25604n, InterfaceC21000g.a.f68447h);
        C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n);
        interfaceC25604n.mo31810P(1849434622);
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (objMo31795A == InterfaceC25604n.a.f87992a) {
            objMo31795A = new C16256u();
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31804J();
        ModalTopBarKt.m32731ModalTopBar3JVO9M(0L, (InterfaceC21222a) objMo31795A, interfaceC25604n, 48, 1);
        interfaceC25604n.mo31831u();
    }
}
