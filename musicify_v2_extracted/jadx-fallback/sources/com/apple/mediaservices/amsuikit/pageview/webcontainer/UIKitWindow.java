package com.apple.mediaservices.amsuikit.pageview.webcontainer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWindow;", "Lcom/apple/mediaservices/amskit/webcontainers/IWindow;", "<init>", "()V", "windowScene", "Lcom/apple/mediaservices/amskit/webcontainers/IWindowScene;", "getWindowScene", "()Lcom/apple/mediaservices/amskit/webcontainers/IWindowScene;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UIKitWindow implements com.apple.mediaservices.amskit.webcontainers.IWindow {
    public static final int $stable = 8;
    private final com.apple.mediaservices.amskit.webcontainers.IWindowScene windowScene;

    public UIKitWindow() {
            r1 = this;
            r1.<init>()
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWindowScene r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWindowScene
            r0.<init>()
            r1.windowScene = r0
            return
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWindow
    public com.apple.mediaservices.amskit.webcontainers.IWindowScene getWindowScene() {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.IWindowScene r0 = r0.windowScene
            return r0
    }
}
