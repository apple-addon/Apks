package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import kotlin.Metadata;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$UIKitNavigationViewKt {
    public static final ComposableSingletons$UIKitNavigationViewKt INSTANCE = new ComposableSingletons$UIKitNavigationViewKt();
    private static p308oi.q<UIKitNavigationView.ViewState, InterfaceC6988n, Integer, Unit> lambda$61065285 = new H0.h(61065285, new p308oi.q<UIKitNavigationView.ViewState, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.ComposableSingletons$UIKitNavigationViewKt$lambda$61065285$1
        @Override // p308oi.q
        public /* bridge */ /* synthetic */ Unit invoke(UIKitNavigationView.ViewState viewState, InterfaceC6988n interfaceC6988n, Integer num) {
            invoke(viewState, interfaceC6988n, num.intValue());
            return Unit.f62964a;
        }

        public final void invoke(UIKitNavigationView.ViewState destruct$, InterfaceC6988n interfaceC6988n, int i10) {
            kotlin.jvm.internal.l.g(destruct$, "$destruct$");
            destruct$.getView().Render(interfaceC6988n, 0);
        }
    }, false);

    public final p308oi.q<UIKitNavigationView.ViewState, InterfaceC6988n, Integer, Unit> getLambda$61065285$AMSUIKit_release() {
        return lambda$61065285;
    }
}
