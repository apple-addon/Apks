package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import I.C1230b0;
import com.apple.mediaservices.amsuikit.modalbottomsheet.ModalDialogForBottomSheetKt;
import kotlin.Metadata;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class UIKitView$RenderSubViews$1$2 implements p308oi.p<InterfaceC6988n, Integer, Unit> {
    final /* synthetic */ C1230b0<Boolean> $state;
    final /* synthetic */ UIKitView $view;
    final /* synthetic */ UIKitView this$0;

    public UIKitView$RenderSubViews$1$2(C1230b0<Boolean> c1230b0, UIKitView uIKitView, UIKitView uIKitView2) {
        this.$state = c1230b0;
        this.this$0 = uIKitView;
        this.$view = uIKitView2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(UIKitView uIKitView) {
        kotlin.jvm.internal.G.f62970a.b(uIKitView.getClass()).i();
        uIKitView.dismiss(true);
        return Unit.f62964a;
    }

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
        C1230b0<Boolean> c1230b0 = this.$state;
        interfaceC6988n.P(5004770);
        boolean zC = interfaceC6988n.C(this.this$0);
        final UIKitView uIKitView = this.this$0;
        Object objA = interfaceC6988n.A();
        if (zC || objA == InterfaceC6988n.a.f86081a) {
            objA = new p308oi.a() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.P
                @Override // p308oi.a
                public final Object invoke() {
                    return UIKitView$RenderSubViews$1$2.invoke$lambda$1$lambda$0(uIKitView);
                }
            };
            interfaceC6988n.t(objA);
        }
        interfaceC6988n.J();
        final UIKitView uIKitView2 = this.$view;
        ModalDialogForBottomSheetKt.BottomSheet(c1230b0, (p308oi.a) objA, null, H0.i.c(-844877583, true, new p308oi.p<InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$RenderSubViews$1$2.2
            @Override // p308oi.p
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n2, Integer num) {
                invoke(interfaceC6988n2, num.intValue());
                return Unit.f62964a;
            }

            public final void invoke(InterfaceC6988n interfaceC6988n2, int i11) {
                if ((i11 & 3) == 2 && interfaceC6988n2.j()) {
                    interfaceC6988n2.I();
                } else {
                    uIKitView2.Render(interfaceC6988n2, 0);
                }
            }
        }, interfaceC6988n), interfaceC6988n, 3072, 4);
    }
}
