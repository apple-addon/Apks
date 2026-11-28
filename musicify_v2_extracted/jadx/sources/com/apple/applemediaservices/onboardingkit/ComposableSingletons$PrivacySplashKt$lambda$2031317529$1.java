package com.apple.applemediaservices.onboardingkit;

import com.apple.android.music.playback.BR;
import kotlin.Metadata;
import kotlin.Unit;
import p042bi.v;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$PrivacySplashKt$lambda$2031317529$1 implements p308oi.p<InterfaceC6988n, Integer, Unit> {
    public static final ComposableSingletons$PrivacySplashKt$lambda$2031317529$1 INSTANCE = new ComposableSingletons$PrivacySplashKt$lambda$2031317529$1();

    @Override // p308oi.p
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        invoke(interfaceC6988n, num.intValue());
        return Unit.f62964a;
    }

    public final void invoke(InterfaceC6988n interfaceC6988n, int i10) {
        if ((i10 & 3) == 2 && interfaceC6988n.j()) {
            interfaceC6988n.I();
            return;
        }
        PrivacyBundle privacyBundle = (PrivacyBundle) v.b0(PrivacyBundle.INSTANCE.getAll());
        interfaceC6988n.P(1849434622);
        Object objA = interfaceC6988n.A();
        if (objA == InterfaceC6988n.a.f86081a) {
            objA = new a();
            interfaceC6988n.t(objA);
        }
        interfaceC6988n.J();
        PrivacySplashKt.PrivacySplashDialog(privacyBundle, null, (p308oi.a) objA, interfaceC6988n, BR.showDescription, 2);
    }
}
