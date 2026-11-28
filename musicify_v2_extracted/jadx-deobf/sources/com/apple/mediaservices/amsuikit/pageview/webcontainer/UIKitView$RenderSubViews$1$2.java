package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import com.apple.mediaservices.amsuikit.modalbottomsheet.ModalDialogForBottomSheetKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import p151H0.C1853i;
import p170I.C2096b0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class UIKitView$RenderSubViews$1$2 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
    final /* synthetic */ C2096b0<Boolean> $state;
    final /* synthetic */ UIKitView $view;
    final /* synthetic */ UIKitView this$0;

    public UIKitView$RenderSubViews$1$2(C2096b0<Boolean> c2096b0, UIKitView uIKitView, UIKitView uIKitView2) {
        this.$state = c2096b0;
        this.this$0 = uIKitView;
        this.$view = uIKitView2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(UIKitView uIKitView) {
        C19965G.f64588a.mo26494b(uIKitView.getClass()).mo26515i();
        uIKitView.dismiss(true);
        return Unit.f64582a;
    }

    @Override // p803oi.InterfaceC21237p
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        invoke(interfaceC25604n, num.intValue());
        return Unit.f64582a;
    }

    public final void invoke(InterfaceC25604n interfaceC25604n, int i10) {
        if ((i10 & 3) == 2 && interfaceC25604n.mo31820j()) {
            interfaceC25604n.mo31803I();
            return;
        }
        C2096b0<Boolean> c2096b0 = this.$state;
        interfaceC25604n.mo31810P(5004770);
        boolean zMo31797C = interfaceC25604n.mo31797C(this.this$0);
        final UIKitView uIKitView = this.this$0;
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
            objMo31795A = new InterfaceC21222a() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.P
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    return UIKitView$RenderSubViews$1$2.invoke$lambda$1$lambda$0(uIKitView);
                }
            };
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31804J();
        final UIKitView uIKitView2 = this.$view;
        ModalDialogForBottomSheetKt.BottomSheet(c2096b0, (InterfaceC21222a) objMo31795A, null, C1853i.m3073c(-844877583, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$RenderSubViews$1$2.2
            @Override // p803oi.InterfaceC21237p
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n2, Integer num) {
                invoke(interfaceC25604n2, num.intValue());
                return Unit.f64582a;
            }

            public final void invoke(InterfaceC25604n interfaceC25604n2, int i11) {
                if ((i11 & 3) == 2 && interfaceC25604n2.mo31820j()) {
                    interfaceC25604n2.mo31803I();
                } else {
                    uIKitView2.Render(interfaceC25604n2, 0);
                }
            }
        }, interfaceC25604n), interfaceC25604n, 3072, 4);
    }
}
