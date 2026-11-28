package com.apple.mediaservices.amsuikit.pageview.webcontainer;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.ComposableSingletons$UIKitBarButtonItemKt$lambda$-81179766$1, reason: invalid class name */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$UIKitBarButtonItemKt$lambda$81179766$1 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {
    public static final com.apple.mediaservices.amsuikit.pageview.webcontainer.ComposableSingletons$UIKitBarButtonItemKt$lambda$81179766$1 INSTANCE = null;

    static {
            com.apple.mediaservices.amsuikit.pageview.webcontainer.ComposableSingletons$UIKitBarButtonItemKt$lambda$-81179766$1 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.ComposableSingletons$UIKitBarButtonItemKt$lambda$-81179766$1
            r0.<init>()
            com.apple.mediaservices.amsuikit.pageview.webcontainer.ComposableSingletons$UIKitBarButtonItemKt$lambda$81179766$1.INSTANCE = r0
            return
    }

    public ComposableSingletons$UIKitBarButtonItemKt$lambda$81179766$1() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ kotlin.Unit a() {
            kotlin.Unit r0 = invoke$lambda$1$lambda$0()
            return r0
    }

    private static final kotlin.Unit invoke$lambda$1$lambda$0() {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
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

    public final void invoke(p506z0.InterfaceC6988n r10, int r11) {
            r9 = this;
            r9 = r11 & 3
            r11 = 2
            if (r9 != r11) goto L10
            boolean r9 = r10.j()
            if (r9 != 0) goto Lc
            goto L10
        Lc:
            r10.I()
            return
        L10:
            com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style r4 = com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style.Default
            com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage$SFDrawable r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage$SFDrawable
            com.apple.mediaservices.amsuikit.utils.SFSymbolDrawables r9 = com.apple.mediaservices.amsuikit.utils.SFSymbolDrawables.INSTANCE
            int r9 = r9.getXmark()
            r0.<init>(r9)
            r9 = 1849434622(0x6e3c21fe, float:1.4556069E28)
            r10.P(r9)
            java.lang.Object r9 = r10.A()
            z0.n$a$a r11 = p506z0.InterfaceC6988n.a.f86081a
            if (r9 != r11) goto L33
            com.apple.mediaservices.amsuikit.pageview.webcontainer.d r9 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.d
            r9.<init>()
            r10.t(r9)
        L33:
            r6 = r9
            oi.a r6 = (p308oi.a) r6
            r10.J()
            r3 = 1
            java.lang.String r5 = ""
            java.lang.String r1 = "Close"
            r2 = 0
            r8 = 1797552(0x1b6db0, float:2.518907E-39)
            r7 = r10
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitBarButtonItemKt.access$BarButtonItemContent(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }
}
