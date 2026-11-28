package com.apple.mediaservices.amsuikit.pageview.sheets;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p377S.InterfaceC5577b1;
import p803oi.InterfaceC21238q;
import p920w0.C23995S5;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ComposableSingletons$ServiceProductViewKt {
    public static final ComposableSingletons$ServiceProductViewKt INSTANCE = new ComposableSingletons$ServiceProductViewKt();
    private static InterfaceC21238q<InterfaceC5577b1, InterfaceC25604n, Integer, Unit> lambda$2085340354 = new C1852h(2085340354, new InterfaceC21238q<InterfaceC5577b1, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.ComposableSingletons$ServiceProductViewKt$lambda$2085340354$1
        @Override // p803oi.InterfaceC21238q
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5577b1 interfaceC5577b1, InterfaceC25604n interfaceC25604n, Integer num) {
            invoke(interfaceC5577b1, interfaceC25604n, num.intValue());
            return Unit.f64582a;
        }

        public final void invoke(InterfaceC5577b1 Button, InterfaceC25604n interfaceC25604n, int i10) {
            C19981l.m26525g(Button, "$this$Button");
            if ((i10 & 17) == 16 && interfaceC25604n.mo31820j()) {
                interfaceC25604n.mo31803I();
            } else {
                C23995S5.m30325b("Go", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n, 6, 0, 262142);
            }
        }
    }, false);

    public final InterfaceC21238q<InterfaceC5577b1, InterfaceC25604n, Integer, Unit> getLambda$2085340354$AMSUIKit_release() {
        return lambda$2085340354;
    }
}
