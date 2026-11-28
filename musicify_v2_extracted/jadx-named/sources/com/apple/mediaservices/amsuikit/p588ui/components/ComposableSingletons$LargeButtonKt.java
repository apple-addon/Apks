package com.apple.mediaservices.amsuikit.p588ui.components;

import kotlin.Metadata;
import kotlin.Unit;
import p151H0.C1852h;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ComposableSingletons$LargeButtonKt {
    public static final ComposableSingletons$LargeButtonKt INSTANCE = new ComposableSingletons$LargeButtonKt();
    private static InterfaceC21237p<InterfaceC25604n, Integer, Unit> lambda$1880649243 = new C1852h(1880649243, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.ComposableSingletons$LargeButtonKt$lambda$1880649243$1
        @Override // p803oi.InterfaceC21237p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            invoke(interfaceC25604n, num.intValue());
            return Unit.f64582a;
        }

        public final void invoke(InterfaceC25604n interfaceC25604n, int i10) {
            if ((i10 & 3) == 2 && interfaceC25604n.mo31820j()) {
                interfaceC25604n.mo31803I();
            }
        }
    }, false);
    private static InterfaceC21238q<ButtonStyle, InterfaceC25604n, Integer, Unit> lambda$2028162889 = new C1852h(2028162889, ComposableSingletons$LargeButtonKt$lambda$2028162889$1.INSTANCE, false);
    private static InterfaceC21238q<ButtonStyle, InterfaceC25604n, Integer, Unit> lambda$1060591589 = new C1852h(1060591589, ComposableSingletons$LargeButtonKt$lambda$1060591589$1.INSTANCE, false);

    public final InterfaceC21238q<ButtonStyle, InterfaceC25604n, Integer, Unit> getLambda$1060591589$AMSUIKit_release() {
        return lambda$1060591589;
    }

    public final InterfaceC21237p<InterfaceC25604n, Integer, Unit> getLambda$1880649243$AMSUIKit_release() {
        return lambda$1880649243;
    }

    public final InterfaceC21238q<ButtonStyle, InterfaceC25604n, Integer, Unit> getLambda$2028162889$AMSUIKit_release() {
        return lambda$2028162889;
    }
}
