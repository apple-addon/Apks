package com.apple.mediaservices.amsuikit.pageview.sheets;

import S.InterfaceC2050b1;
import kotlin.Metadata;
import kotlin.Unit;
import p446w0.S5;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$ServiceProductViewKt {
    public static final ComposableSingletons$ServiceProductViewKt INSTANCE = new ComposableSingletons$ServiceProductViewKt();
    private static p308oi.q<InterfaceC2050b1, InterfaceC6988n, Integer, Unit> lambda$2085340354 = new H0.h(2085340354, new p308oi.q<InterfaceC2050b1, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.ComposableSingletons$ServiceProductViewKt$lambda$2085340354$1
        @Override // p308oi.q
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2050b1 interfaceC2050b1, InterfaceC6988n interfaceC6988n, Integer num) {
            invoke(interfaceC2050b1, interfaceC6988n, num.intValue());
            return Unit.f62964a;
        }

        public final void invoke(InterfaceC2050b1 Button, InterfaceC6988n interfaceC6988n, int i10) {
            kotlin.jvm.internal.l.g(Button, "$this$Button");
            if ((i10 & 17) == 16 && interfaceC6988n.j()) {
                interfaceC6988n.I();
            } else {
                S5.b("Go", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n, 6, 0, 262142);
            }
        }
    }, false);

    public final p308oi.q<InterfaceC2050b1, InterfaceC6988n, Integer, Unit> getLambda$2085340354$AMSUIKit_release() {
        return lambda$2085340354;
    }
}
