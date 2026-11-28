package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import com.apple.mediaservices.amskit.webcontainers.IWindow;
import com.apple.mediaservices.amskit.webcontainers.IWindowScene;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWindow;", "Lcom/apple/mediaservices/amskit/webcontainers/IWindow;", "<init>", "()V", "windowScene", "Lcom/apple/mediaservices/amskit/webcontainers/IWindowScene;", "getWindowScene", "()Lcom/apple/mediaservices/amskit/webcontainers/IWindowScene;", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class UIKitWindow implements IWindow {
    public static final int $stable = 8;
    private final IWindowScene windowScene = new UIKitWindowScene();

    @Override // com.apple.mediaservices.amskit.webcontainers.IWindow
    public IWindowScene getWindowScene() {
        return this.windowScene;
    }
}
