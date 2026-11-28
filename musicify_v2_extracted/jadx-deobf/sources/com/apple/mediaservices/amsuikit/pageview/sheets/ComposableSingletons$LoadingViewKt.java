package com.apple.mediaservices.amsuikit.pageview.sheets;

import kotlin.Metadata;
import kotlin.Unit;
import p151H0.C1852h;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ComposableSingletons$LoadingViewKt {
    public static final ComposableSingletons$LoadingViewKt INSTANCE = new ComposableSingletons$LoadingViewKt();

    /* JADX INFO: renamed from: lambda$-448083407, reason: not valid java name */
    private static InterfaceC21237p<InterfaceC25604n, Integer, Unit> f89562lambda$448083407 = new C1852h(-448083407, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.ComposableSingletons$LoadingViewKt$lambda$-448083407$1
        @Override // p803oi.InterfaceC21237p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            invoke(interfaceC25604n, num.intValue());
            return Unit.f64582a;
        }

        public final void invoke(InterfaceC25604n interfaceC25604n, int i10) {
            if ((i10 & 3) == 2 && interfaceC25604n.mo31820j()) {
                interfaceC25604n.mo31803I();
            } else {
                LoadingViewKt.LoadingView(null, interfaceC25604n, 0, 1);
            }
        }
    }, false);

    /* JADX INFO: renamed from: getLambda$-448083407$AMSUIKit_release, reason: not valid java name */
    public final InterfaceC21237p<InterfaceC25604n, Integer, Unit> m32682getLambda$448083407$AMSUIKit_release() {
        return f89562lambda$448083407;
    }
}
