package com.apple.mediaservices.amsuikit.pageview.webcontainer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class UIKitView$RenderSubViews$1$2 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {
    final /* synthetic */ I.C1230b0<java.lang.Boolean> $state;
    final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView $view;
    final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView this$0;


    public UIKitView$RenderSubViews$1$2(I.C1230b0<java.lang.Boolean> r1, com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r2, com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r3) {
            r0 = this;
            r0.$state = r1
            r0.this$0 = r2
            r0.$view = r3
            r0.<init>()
            return
    }

    public static /* synthetic */ kotlin.Unit a(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r0) {
            kotlin.Unit r0 = invoke$lambda$1$lambda$0(r0)
            return r0
    }

    private static final kotlin.Unit invoke$lambda$1$lambda$0(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r2) {
            java.lang.Class r0 = r2.getClass()
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            vi.d r0 = r1.b(r0)
            r0.i()
            r0 = 1
            r2.dismiss(r0)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    @Override // p308oi.p
    public /* bridge */ /* synthetic */ kotlin.Unit invoke(p506z0.InterfaceC6988n r1, java.lang.Integer r2) {
            r0 = this;
            z0.n r1 = (p506z0.InterfaceC6988n) r1
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r0.invoke(r1, r2)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public final void invoke(p506z0.InterfaceC6988n r8, int r9) {
            r7 = this;
            r9 = r9 & 3
            r0 = 2
            if (r9 != r0) goto L10
            boolean r9 = r8.j()
            if (r9 != 0) goto Lc
            goto L10
        Lc:
            r8.I()
            return
        L10:
            I.b0<java.lang.Boolean> r0 = r7.$state
            r9 = 5004770(0x4c5de2, float:7.013177E-39)
            r8.P(r9)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r9 = r7.this$0
            boolean r9 = r8.C(r9)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r1 = r7.this$0
            java.lang.Object r2 = r8.A()
            if (r9 != 0) goto L2a
            z0.n$a$a r9 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r9) goto L32
        L2a:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.P r2 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.P
            r2.<init>(r1)
            r8.t(r2)
        L32:
            r1 = r2
            oi.a r1 = (p308oi.a) r1
            r8.J()
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$RenderSubViews$1$2$2 r9 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$RenderSubViews$1$2$2
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r7 = r7.$view
            r9.<init>(r7)
            r7 = -844877583(0xffffffffcda430f1, float:-3.4433386E8)
            r2 = 1
            H0.h r3 = H0.i.c(r7, r2, r9, r8)
            r6 = 4
            r2 = 0
            r5 = 3072(0xc00, float:4.305E-42)
            r4 = r8
            com.apple.mediaservices.amsuikit.modalbottomsheet.ModalDialogForBottomSheetKt.BottomSheet(r0, r1, r2, r3, r4, r5, r6)
            return
    }
}
