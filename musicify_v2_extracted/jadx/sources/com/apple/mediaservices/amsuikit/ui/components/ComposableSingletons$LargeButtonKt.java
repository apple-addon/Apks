package com.apple.mediaservices.amsuikit.ui.components;

import kotlin.Metadata;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$LargeButtonKt {
    public static final ComposableSingletons$LargeButtonKt INSTANCE = new ComposableSingletons$LargeButtonKt();
    private static p308oi.p<InterfaceC6988n, Integer, Unit> lambda$1880649243 = new H0.h(1880649243, new p308oi.p<InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.ComposableSingletons$LargeButtonKt$lambda$1880649243$1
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
    private static p308oi.q<ButtonStyle, InterfaceC6988n, Integer, Unit> lambda$2028162889 = new H0.h(2028162889, ComposableSingletons$LargeButtonKt$lambda$2028162889$1.INSTANCE, false);
    private static p308oi.q<ButtonStyle, InterfaceC6988n, Integer, Unit> lambda$1060591589 = new H0.h(1060591589, ComposableSingletons$LargeButtonKt$lambda$1060591589$1.INSTANCE, false);

    public final p308oi.q<ButtonStyle, InterfaceC6988n, Integer, Unit> getLambda$1060591589$AMSUIKit_release() {
        return lambda$1060591589;
    }

    public final p308oi.p<InterfaceC6988n, Integer, Unit> getLambda$1880649243$AMSUIKit_release() {
        return lambda$1880649243;
    }

    public final p308oi.q<ButtonStyle, InterfaceC6988n, Integer, Unit> getLambda$2028162889$AMSUIKit_release() {
        return lambda$2028162889;
    }
}
