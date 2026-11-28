package com.apple.mediaservices.amsuikit.p588ui.components;

import bi.C10075n;
import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitTheme;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19962D;
import p048C4.C0558f;
import p128Fj.C1467p;
import p128Fj.C1471t;
import p212K.C3058w;
import p275N1.C3802a;
import p275N1.C3803b;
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
import p920w0.C23941L;
import p920w0.C23995S5;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import p985z1.C25665X;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.ComposableSingletons$AutoSizeTextKt$lambda$-983237316$1, reason: invalid class name */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ComposableSingletons$AutoSizeTextKt$lambda$983237316$1 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
    public static final ComposableSingletons$AutoSizeTextKt$lambda$983237316$1 INSTANCE = new ComposableSingletons$AutoSizeTextKt$lambda$983237316$1();

    private static final int invoke$lambda$1(InterfaceC25623t0<Integer> interfaceC25623t0) {
        return interfaceC25623t0.getValue().intValue();
    }

    private static final void invoke$lambda$2(InterfaceC25623t0<Integer> interfaceC25623t0, int i10) {
        interfaceC25623t0.setValue(Integer.valueOf(i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$4$lambda$3(int i10, InterfaceC25623t0 interfaceC25623t0) {
        invoke$lambda$2(interfaceC25623t0, (invoke$lambda$1(interfaceC25623t0) + 1) % i10);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$6$lambda$5(int i10, InterfaceC25623t0 interfaceC25623t0) {
        invoke$lambda$2(interfaceC25623t0, ((invoke$lambda$1(interfaceC25623t0) + i10) - 1) % i10);
        return Unit.f64582a;
    }

    @Override // p803oi.InterfaceC21237p
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        invoke(interfaceC25604n, num.intValue());
        return Unit.f64582a;
    }

    public final void invoke(InterfaceC25604n interfaceC25604n, int i10) {
        final InterfaceC25623t0 interfaceC25623t0;
        if ((i10 & 3) == 2 && interfaceC25604n.mo31820j()) {
            interfaceC25604n.mo31803I();
            return;
        }
        interfaceC25604n.mo31810P(1849434622);
        Object objMo31795A = interfaceC25604n.mo31795A();
        InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
        if (objMo31795A == c26305a) {
            objMo31795A = C0558f.m1093h(8);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        InterfaceC25623t0 interfaceC25623t1 = (InterfaceC25623t0) objMo31795A;
        interfaceC25604n.mo31804J();
        InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
        AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
        InterfaceC4280i interfaceC4280iM4886b = C3058w.m4886b(aVar, aMSUIKitTheme.getColorScheme(interfaceC25604n, 6).getAppleColorScheme().m32809getSystemBackgroundSecondary0d7_KjU(), C6981a0.f23513a);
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
        AutoSizeTextKt.m32724AutoSizeTextXh_q3k0(C1471t.m2514F(C10075n.m14352L(new String[]{C1471t.m2514F(C1471t.m2520L(C1467p.m2507w(new C3802a(new C19962D(), C3803b.f12815a.size())), invoke$lambda$1(interfaceC25623t1)), " ", null, 62)}), null, null, 63), C25665X.m31994a(aMSUIKitTheme.getTypography(interfaceC25604n, 6).getTitle1Emph(), 0L, 0L, null, null, 0L, null, 3, 0L, null, null, 0, 16744447), 0.77f, 2, null, null, 0L, interfaceC25604n, 3456, 112);
        C23995S5.m30325b("size = " + invoke$lambda$1(interfaceC25623t1), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n, 0, 0, 262142);
        interfaceC25604n.mo31810P(-1633490746);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (objMo31795A2 == c26305a) {
            interfaceC25623t0 = interfaceC25623t1;
            objMo31795A2 = new InterfaceC21222a() { // from class: com.apple.mediaservices.amsuikit.ui.components.q
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    return ComposableSingletons$AutoSizeTextKt$lambda$983237316$1.invoke$lambda$7$lambda$4$lambda$3(15, interfaceC25623t0);
                }
            };
            interfaceC25604n.mo31830t(objMo31795A2);
        } else {
            interfaceC25623t0 = interfaceC25623t1;
        }
        interfaceC25604n.mo31804J();
        ComposableSingletons$AutoSizeTextKt composableSingletons$AutoSizeTextKt = ComposableSingletons$AutoSizeTextKt.INSTANCE;
        C23941L.m30292a((InterfaceC21222a) objMo31795A2, null, false, null, null, null, null, null, null, composableSingletons$AutoSizeTextKt.m32726getLambda$1499632618$AMSUIKit_release(), interfaceC25604n, 805306374, 510);
        interfaceC25604n.mo31810P(-1633490746);
        Object objMo31795A3 = interfaceC25604n.mo31795A();
        if (objMo31795A3 == c26305a) {
            objMo31795A3 = new InterfaceC21222a() { // from class: com.apple.mediaservices.amsuikit.ui.components.r
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    return ComposableSingletons$AutoSizeTextKt$lambda$983237316$1.invoke$lambda$7$lambda$6$lambda$5(15, interfaceC25623t0);
                }
            };
            interfaceC25604n.mo31830t(objMo31795A3);
        }
        interfaceC25604n.mo31804J();
        C23941L.m30292a((InterfaceC21222a) objMo31795A3, null, false, null, null, null, null, null, null, composableSingletons$AutoSizeTextKt.m32727getLambda$641038721$AMSUIKit_release(), interfaceC25604n, 805306374, 510);
        interfaceC25604n.mo31831u();
    }
}
