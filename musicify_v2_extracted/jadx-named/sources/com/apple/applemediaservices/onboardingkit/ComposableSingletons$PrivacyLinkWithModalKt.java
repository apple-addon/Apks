package com.apple.applemediaservices.onboardingkit;

import bi.C10083v;
import kotlin.Metadata;
import kotlin.Unit;
import p151H0.C1852h;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ComposableSingletons$PrivacyLinkWithModalKt {
    public static final ComposableSingletons$PrivacyLinkWithModalKt INSTANCE = new ComposableSingletons$PrivacyLinkWithModalKt();
    private static InterfaceC21237p<InterfaceC25604n, Integer, Unit> lambda$983024410 = new C1852h(983024410, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.applemediaservices.onboardingkit.ComposableSingletons$PrivacyLinkWithModalKt$lambda$983024410$1
        @Override // p803oi.InterfaceC21237p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            invoke(interfaceC25604n, num.intValue());
            return Unit.f64582a;
        }

        public final void invoke(InterfaceC25604n interfaceC25604n, int i10) {
            if ((i10 & 3) == 2 && interfaceC25604n.mo31820j()) {
                interfaceC25604n.mo31803I();
            } else {
                PrivacyLinkWithModalKt.PrivacyLinkWithDialog(null, (PrivacyBundle) C10083v.m14446b0(PrivacyBundle.INSTANCE.getAll()), null, interfaceC25604n, 0, 5);
            }
        }
    }, false);

    public final InterfaceC21237p<InterfaceC25604n, Integer, Unit> getLambda$983024410$onboardingkit_ui_tvRelease() {
        return lambda$983024410;
    }
}
