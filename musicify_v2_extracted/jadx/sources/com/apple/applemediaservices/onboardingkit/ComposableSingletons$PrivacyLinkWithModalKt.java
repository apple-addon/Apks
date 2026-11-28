package com.apple.applemediaservices.onboardingkit;

import kotlin.Metadata;
import kotlin.Unit;
import p042bi.v;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$PrivacyLinkWithModalKt {
    public static final ComposableSingletons$PrivacyLinkWithModalKt INSTANCE = new ComposableSingletons$PrivacyLinkWithModalKt();
    private static p308oi.p<InterfaceC6988n, Integer, Unit> lambda$983024410 = new H0.h(983024410, new p308oi.p<InterfaceC6988n, Integer, Unit>() { // from class: com.apple.applemediaservices.onboardingkit.ComposableSingletons$PrivacyLinkWithModalKt$lambda$983024410$1
        @Override // p308oi.p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            invoke(interfaceC6988n, num.intValue());
            return Unit.f62964a;
        }

        public final void invoke(InterfaceC6988n interfaceC6988n, int i10) {
            if ((i10 & 3) == 2 && interfaceC6988n.j()) {
                interfaceC6988n.I();
            } else {
                PrivacyLinkWithModalKt.PrivacyLinkWithDialog(null, (PrivacyBundle) v.b0(PrivacyBundle.INSTANCE.getAll()), null, interfaceC6988n, 0, 5);
            }
        }
    }, false);

    public final p308oi.p<InterfaceC6988n, Integer, Unit> getLambda$983024410$onboardingkit_ui_tvRelease() {
        return lambda$983024410;
    }
}
