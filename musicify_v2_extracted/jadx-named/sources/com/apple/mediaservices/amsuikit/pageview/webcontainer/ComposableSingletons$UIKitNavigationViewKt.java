package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ComposableSingletons$UIKitNavigationViewKt {
    public static final ComposableSingletons$UIKitNavigationViewKt INSTANCE = new ComposableSingletons$UIKitNavigationViewKt();
    private static InterfaceC21238q<UIKitNavigationView.ViewState, InterfaceC25604n, Integer, Unit> lambda$61065285 = new C1852h(61065285, new InterfaceC21238q<UIKitNavigationView.ViewState, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.ComposableSingletons$UIKitNavigationViewKt$lambda$61065285$1
        @Override // p803oi.InterfaceC21238q
        public /* bridge */ /* synthetic */ Unit invoke(UIKitNavigationView.ViewState viewState, InterfaceC25604n interfaceC25604n, Integer num) {
            invoke(viewState, interfaceC25604n, num.intValue());
            return Unit.f64582a;
        }

        public final void invoke(UIKitNavigationView.ViewState destruct$, InterfaceC25604n interfaceC25604n, int i10) {
            C19981l.m26525g(destruct$, "$destruct$");
            destruct$.getView().Render(interfaceC25604n, 0);
        }
    }, false);

    public final InterfaceC21238q<UIKitNavigationView.ViewState, InterfaceC25604n, Integer, Unit> getLambda$61065285$AMSUIKit_release() {
        return lambda$61065285;
    }
}
