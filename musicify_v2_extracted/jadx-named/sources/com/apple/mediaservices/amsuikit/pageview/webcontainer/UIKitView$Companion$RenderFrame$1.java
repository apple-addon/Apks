package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p169Hj.C2035a;
import p170I.C2110g;
import p170I.C2128m;
import p212K.C3058w;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4296j;
import p295O1.InterfaceC4289c;
import p363R6.C5033b;
import p377S.C5522D0;
import p377S.C5605l;
import p438V0.C6981a0;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p921w1.C24281v;
import p921w1.InterfaceC24253L;
import p984z0.C25528H1;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class UIKitView$Companion$RenderFrame$1 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
    final /* synthetic */ InterfaceC21237p<InterfaceC25604n, Integer, Unit> $block;
    final /* synthetic */ InterfaceC4280i $modifier;
    final /* synthetic */ UIKitView $view;

    /* JADX WARN: Multi-variable type inference failed */
    public UIKitView$Companion$RenderFrame$1(UIKitView uIKitView, InterfaceC4280i interfaceC4280i, InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> interfaceC21237p) {
        this.$view = uIKitView;
        this.$modifier = interfaceC4280i;
        this.$block = interfaceC21237p;
    }

    private static final float invoke$lambda$1(InterfaceC25516D1<Float> interfaceC25516D1) {
        return interfaceC25516D1.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C4296j invoke$lambda$3$lambda$2(Frame frame, InterfaceC4289c offset) {
        C19981l.m26525g(offset, "$this$offset");
        int iMo6324x0 = offset.mo6324x0(frame.m32707getXD9Ej5fM());
        return new C4296j((((long) offset.mo6324x0(frame.m32708getYD9Ej5fM())) & 4294967295L) | (((long) iMo6324x0) << 32));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4(long j10, InterfaceC24253L semantics) {
        C19981l.m26525g(semantics, "$this$semantics");
        UIKitViewKt.m32723setAmsViewBackgroundColor4WTKRHQ(semantics, j10);
        return Unit.f64582a;
    }

    @Override // p803oi.InterfaceC21237p
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        invoke(interfaceC25604n, num.intValue());
        return Unit.f64582a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void invoke(InterfaceC25604n interfaceC25604n, int i10) {
        if ((i10 & 3) == 2 && interfaceC25604n.mo31820j()) {
            interfaceC25604n.mo31803I();
            return;
        }
        interfaceC25604n.mo31810P(271171870);
        UIKitView.AlphaAnimation alphaAnimation = (UIKitView.AlphaAnimation) this.$view._alphaAnimation.getValue();
        InterfaceC25516D1 interfaceC25516D1M3487b = C2110g.m3487b((float) alphaAnimation.getAlpha(), C2128m.m3509f((int) C2035a.m3373n(alphaAnimation.m32722getTimeUwyO8pc()), 0, null, 6), null, interfaceC25604n, 0, 28);
        interfaceC25604n.mo31804J();
        final Frame frame = (Frame) this.$view._frame.getValue();
        final long jMo32709toAndroidColorWaAFU9c = ((UIKitColor) this.$view._backgroundColor.getValue()).mo32709toAndroidColorWaAFU9c(interfaceC25604n, 0);
        InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
        interfaceC25604n.mo31810P(5004770);
        boolean zMo31809O = interfaceC25604n.mo31809O(frame);
        Object objMo31795A = interfaceC25604n.mo31795A();
        Object obj = InterfaceC25604n.a.f87992a;
        if (zMo31809O || objMo31795A == obj) {
            objMo31795A = new InterfaceC21233l() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.N
                @Override // p803oi.InterfaceC21233l
                public final Object invoke(Object obj2) {
                    return UIKitView$Companion$RenderFrame$1.invoke$lambda$3$lambda$2(frame, (InterfaceC4289c) obj2);
                }
            };
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31804J();
        InterfaceC4280i interfaceC4280iM4886b = C3058w.m4886b(C5033b.m7328d(C5522D0.m8127a(aVar, (InterfaceC21233l) objMo31795A), invoke$lambda$1(interfaceC25516D1M3487b)), jMo32709toAndroidColorWaAFU9c, C6981a0.f23513a);
        interfaceC25604n.mo31810P(5004770);
        boolean zMo31816f = interfaceC25604n.mo31816f(jMo32709toAndroidColorWaAFU9c);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (zMo31816f || objMo31795A2 == obj) {
            objMo31795A2 = new InterfaceC21233l() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.O
                @Override // p803oi.InterfaceC21233l
                public final Object invoke(Object obj2) {
                    return UIKitView$Companion$RenderFrame$1.invoke$lambda$5$lambda$4(jMo32709toAndroidColorWaAFU9c, (InterfaceC24253L) obj2);
                }
            };
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        interfaceC25604n.mo31804J();
        InterfaceC4280i interfaceC4280iMo6436d1 = C24281v.m30493b(interfaceC4280iM4886b, false, (InterfaceC21233l) objMo31795A2).mo6436d1(this.$modifier);
        InterfaceC21237p<InterfaceC25604n, Integer, Unit> interfaceC21237p = this.$block;
        InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, true);
        int iHashCode = Long.hashCode(interfaceC25604n.mo31823m());
        InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n.mo31827q();
        InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iMo6436d1, interfaceC25604n);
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
        C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, interfaceC25604n);
        C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n);
        C25528H1.m31690a(interfaceC25604n, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
        C25528H1.m31691b(interfaceC25604n, InterfaceC21000g.a.f68447h);
        C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n);
        interfaceC21237p.invoke(interfaceC25604n, 0);
        interfaceC25604n.mo31831u();
    }
}
