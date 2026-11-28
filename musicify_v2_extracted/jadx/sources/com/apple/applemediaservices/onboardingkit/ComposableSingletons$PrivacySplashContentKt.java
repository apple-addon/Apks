package com.apple.applemediaservices.onboardingkit;

import kotlin.Metadata;
import kotlin.Unit;
import p042bi.v;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$PrivacySplashContentKt {
    public static final ComposableSingletons$PrivacySplashContentKt INSTANCE = new ComposableSingletons$PrivacySplashContentKt();

    /* JADX INFO: renamed from: lambda$-486180428, reason: not valid java name */
    private static p308oi.p<InterfaceC6988n, Integer, Unit> f4lambda$486180428 = new H0.h(-486180428, new p308oi.p<InterfaceC6988n, Integer, Unit>() { // from class: com.apple.applemediaservices.onboardingkit.ComposableSingletons$PrivacySplashContentKt$lambda$-486180428$1
        @Override // p308oi.p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            invoke(interfaceC6988n, num.intValue());
            return Unit.f62964a;
        }

        public final void invoke(InterfaceC6988n interfaceC6988n, int i10) {
            if ((i10 & 3) == 2 && interfaceC6988n.j()) {
                interfaceC6988n.I();
            } else {
                PrivacySplashContentKt.PrivacySplashContent(null, (PrivacyBundle) v.b0(PrivacyBundle.INSTANCE.getAll()), interfaceC6988n, 0, 1);
            }
        }
    }, false);

    /* JADX INFO: renamed from: getLambda$-486180428$onboardingkit_ui_tvRelease, reason: not valid java name */
    public final p308oi.p<InterfaceC6988n, Integer, Unit> m171getLambda$486180428$onboardingkit_ui_tvRelease() {
        return f4lambda$486180428;
    }
}
