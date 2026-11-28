package com.apple.applemediaservices.onboardingkit;

import kotlin.Metadata;
import kotlin.Unit;
import p151H0.C1852h;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ComposableSingletons$PrivacyModalBottomSheetKt {
    public static final ComposableSingletons$PrivacyModalBottomSheetKt INSTANCE = new ComposableSingletons$PrivacyModalBottomSheetKt();

    /* JADX INFO: renamed from: lambda$-875541306, reason: not valid java name */
    private static InterfaceC21237p<InterfaceC25604n, Integer, Unit> f89542lambda$875541306 = new C1852h(-875541306, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.applemediaservices.onboardingkit.ComposableSingletons$PrivacyModalBottomSheetKt$lambda$-875541306$1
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

    /* JADX INFO: renamed from: getLambda$-875541306$onboardingkit_ui_tvRelease, reason: not valid java name */
    public final InterfaceC21237p<InterfaceC25604n, Integer, Unit> m32475getLambda$875541306$onboardingkit_ui_tvRelease() {
        return f89542lambda$875541306;
    }
}
