package com.apple.mediaservices.amsuikit.pageview.controls;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5550O0;
import p377S.C5584e;
import p377S.C5641x;
import p377S.C5647z;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.controls.ComposableSingletons$PhoneNumberFieldKt$lambda$-1016958544$1, reason: invalid class name */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ComposableSingletons$PhoneNumberFieldKt$lambda$1016958544$1 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
    public static final ComposableSingletons$PhoneNumberFieldKt$lambda$1016958544$1 INSTANCE = new ComposableSingletons$PhoneNumberFieldKt$lambda$1016958544$1();

    private static final String invoke$lambda$1(InterfaceC25623t0<String> interfaceC25623t0) {
        return interfaceC25623t0.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$4$lambda$3(InterfaceC25623t0 interfaceC25623t0, String cleanedNumber) {
        C19981l.m26525g(cleanedNumber, "cleanedNumber");
        interfaceC25623t0.setValue(cleanedNumber);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$6$lambda$5(String it) {
        C19981l.m26525g(it, "it");
        return Unit.f64582a;
    }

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
        interfaceC25604n.mo31810P(1849434622);
        Object objMo31795A = interfaceC25604n.mo31795A();
        InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
        if (objMo31795A == c26305a) {
            objMo31795A = C0558f.m1093h("12323454");
            interfaceC25604n.mo31830t(objMo31795A);
        }
        final InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
        interfaceC25604n.mo31804J();
        InterfaceC4280i interfaceC4280iM8148f = C5550O0.m8148f(InterfaceC4280i.a.f14547a, 16);
        C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, interfaceC25604n, 0);
        int iHashCode = Long.hashCode(interfaceC25604n.mo31823m());
        InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n.mo31827q();
        InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8148f, interfaceC25604n);
        InterfaceC21000g.f68439I.getClass();
        C20956E.a aVar = InterfaceC21000g.a.f68441b;
        if (interfaceC25604n.mo31821k() == null) {
            C4060K.m6155g();
            throw null;
        }
        interfaceC25604n.mo31801G();
        if (interfaceC25604n.mo31817g()) {
            interfaceC25604n.mo31802H(aVar);
        } else {
            interfaceC25604n.mo31828r();
        }
        C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n);
        C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n);
        C25528H1.m31690a(interfaceC25604n, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
        C25528H1.m31691b(interfaceC25604n, InterfaceC21000g.a.f68447h);
        C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n);
        String strInvoke$lambda$1 = invoke$lambda$1(interfaceC25623t0);
        interfaceC25604n.mo31810P(5004770);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (objMo31795A2 == c26305a) {
            objMo31795A2 = new InterfaceC21233l() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.a
                @Override // p803oi.InterfaceC21233l
                public final Object invoke(Object obj) {
                    return ComposableSingletons$PhoneNumberFieldKt$lambda$1016958544$1.invoke$lambda$7$lambda$4$lambda$3(interfaceC25623t0, (String) obj);
                }
            };
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        interfaceC25604n.mo31804J();
        PhoneNumberFieldKt.PhoneNumberField(strInvoke$lambda$1, null, false, null, false, null, (InterfaceC21233l) objMo31795A2, interfaceC25604n, 1572864, 62);
        interfaceC25604n.mo31810P(1849434622);
        Object objMo31795A3 = interfaceC25604n.mo31795A();
        if (objMo31795A3 == c26305a) {
            objMo31795A3 = new C16012b();
            interfaceC25604n.mo31830t(objMo31795A3);
        }
        interfaceC25604n.mo31804J();
        PhoneNumberFieldKt.PhoneNumberField("", null, false, "phone number", false, null, (InterfaceC21233l) objMo31795A3, interfaceC25604n, 1575942, 54);
        interfaceC25604n.mo31831u();
    }
}
