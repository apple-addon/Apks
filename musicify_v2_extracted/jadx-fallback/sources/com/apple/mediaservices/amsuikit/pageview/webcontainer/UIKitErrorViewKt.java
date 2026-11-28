package com.apple.mediaservices.amsuikit.pageview.webcontainer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"", "UIKitErrorViewPreview", "(Lz0/n;I)V", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UIKitErrorViewKt {


    private static final void UIKitErrorViewPreview(p506z0.InterfaceC6988n r12, int r13) {
            r0 = -24663795(0xfffffffffe87a90d, float:-9.016177E37)
            z0.q r9 = r12.i(r0)
            if (r13 != 0) goto L15
            boolean r12 = r9.j()
            if (r12 != 0) goto L10
            goto L15
        L10:
            r9.I()
            goto L9d
        L15:
            java.lang.Object r12 = r9.A()
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            if (r12 != r0) goto L27
            z0.S r12 = p506z0.V.f85954a
            ei.e r12 = r9.p()
            z0.e1 r12 = I.B0.f(r12, r9)
        L27:
            r3 = r12
            Nj.G r3 = (Nj.G) r3
            z0.E1 r12 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r12 = r9.y(r12)
            r2 = r12
            android.content.Context r2 = (android.content.Context) r2
            r12 = 1849434622(0x6e3c21fe, float:1.4556069E28)
            r9.P(r12)
            java.lang.Object r12 = r9.A()
            if (r12 != r0) goto L7c
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactory r1 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactory
            r12 = 0
            Qj.y0 r4 = Qj.z0.a(r12)
            java.lang.ref.WeakReference r12 = new java.lang.ref.WeakReference
            r12.<init>(r2)
            Qj.y0 r5 = Qj.z0.a(r12)
            com.apple.mediaservices.amskit.bag.BagStub r6 = new com.apple.mediaservices.amskit.bag.BagStub
            r6.<init>()
            r1.<init>(r2, r3, r4, r5, r6)
            com.apple.mediaservices.amskit.webcontainers.IViewEvents$None r12 = com.apple.mediaservices.amskit.webcontainers.IViewEvents.None
            com.apple.mediaservices.amskit.webcontainers.ViewRect$Companion r0 = com.apple.mediaservices.amskit.webcontainers.ViewRect.Companion
            com.apple.mediaservices.amskit.webcontainers.ViewRect r0 = r0.empty()
            java.lang.String r2 = "title"
            com.apple.mediaservices.amskit.webcontainers.IErrorView r12 = r1.makeErrorView(r12, r0, r2)
            java.lang.String r0 = "message"
            r12.setMessage(r0)
            java.lang.String r0 = "Retry"
            r12.setButtonTitle(r0)
            N5.S r0 = new N5.S
            r1 = 10
            r0.<init>(r12, r1)
            r12.setButtonAction(r0)
            r9.t(r12)
        L7c:
            com.apple.mediaservices.amskit.webcontainers.IErrorView r12 = (com.apple.mediaservices.amskit.webcontainers.IErrorView) r12
            r0 = 0
            r9.Y(r0)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitErrorViewKt$UIKitErrorViewPreview$1 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitErrorViewKt$UIKitErrorViewPreview$1
            r0.<init>(r12)
            r12 = 516956361(0x1ed020c9, float:2.2036416E-20)
            r1 = 1
            H0.h r8 = H0.i.c(r12, r1, r0, r9)
            r6 = 0
            r7 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r10 = 12582912(0xc00000, float:1.7632415E-38)
            r11 = 127(0x7f, float:1.78E-43)
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitThemeKt.AMSUIKitTheme(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
        L9d:
            z0.S0 r12 = r9.a0()
            if (r12 == 0) goto Laa
            com.apple.mediaservices.amsuikit.pageview.webcontainer.s r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.s
            r0.<init>(r13)
            r12.f85921d = r0
        Laa:
            return
    }

    private static final kotlin.Unit UIKitErrorViewPreview$lambda$2$lambda$1$lambda$0(com.apple.mediaservices.amskit.webcontainers.IErrorView r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r2.getMessage()
            r0.append(r1)
            java.lang.String r1 = " - button pressed"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r2.setMessage(r0)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    private static final kotlin.Unit UIKitErrorViewPreview$lambda$3(int r0, p506z0.InterfaceC6988n r1, int r2) {
            r0 = r0 | 1
            int r0 = com.apple.android.music.library3.librarypin.o.m(r0)
            UIKitErrorViewPreview(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static /* synthetic */ kotlin.Unit a(com.apple.mediaservices.amskit.webcontainers.IErrorView r0) {
            kotlin.Unit r0 = UIKitErrorViewPreview$lambda$2$lambda$1$lambda$0(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit b(int r0, p506z0.InterfaceC6988n r1, int r2) {
            kotlin.Unit r0 = UIKitErrorViewPreview$lambda$3(r0, r1, r2)
            return r0
    }
}
