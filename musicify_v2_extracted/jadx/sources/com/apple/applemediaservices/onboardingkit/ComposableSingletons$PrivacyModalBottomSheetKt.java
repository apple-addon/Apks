package com.apple.applemediaservices.onboardingkit;

import kotlin.Metadata;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$PrivacyModalBottomSheetKt {
    public static final ComposableSingletons$PrivacyModalBottomSheetKt INSTANCE = new ComposableSingletons$PrivacyModalBottomSheetKt();

    /* JADX INFO: renamed from: lambda$-875541306, reason: not valid java name */
    private static p308oi.p<InterfaceC6988n, Integer, Unit> f3lambda$875541306 = new H0.h(-875541306, new p308oi.p<InterfaceC6988n, Integer, Unit>() { // from class: com.apple.applemediaservices.onboardingkit.ComposableSingletons$PrivacyModalBottomSheetKt$lambda$-875541306$1
        @Override // p308oi.p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            invoke(interfaceC6988n, num.intValue());
            return Unit.f62964a;
        }

        public final void invoke(InterfaceC6988n interfaceC6988n, int i10) {
            if ((i10 & 3) == 2 && interfaceC6988n.j()) {
                interfaceC6988n.I();
            }
        }
    }, false);

    /* JADX INFO: renamed from: getLambda$-875541306$onboardingkit_ui_tvRelease, reason: not valid java name */
    public final p308oi.p<InterfaceC6988n, Integer, Unit> m170getLambda$875541306$onboardingkit_ui_tvRelease() {
        return f3lambda$875541306;
    }
}
