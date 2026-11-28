package com.apple.mediaservices.amskit.webcontainers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0000H&¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0003H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0000H&¢\u0006\u0004\b\u000e\u0010\u0005J\u0019\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u000f\u001a\u00020\bH&¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001f\u001a\u00020\u00108&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u001b\"\u0004\b\u001d\u0010\u001eR\u001c\u0010%\u001a\u00020 8&@&X¦\u000e¢\u0006\f\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8&X¦\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0014\u0010-\u001a\u00020*8&X¦\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\"\u00104\u001a\b\u0012\u0004\u0012\u00020/0.8&@&X¦\u000e¢\u0006\f\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001c\u0010:\u001a\u0002058&@&X¦\u000e¢\u0006\f\u001a\u0004\b6\u00107\"\u0004\b8\u00109ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006;À\u0006\u0001"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/IView;", "", "subview", "", "addSubview", "(Lcom/apple/mediaservices/amskit/webcontainers/IView;)V", "removeFromSuperview", "()V", "", "animated", "present", "(Lcom/apple/mediaservices/amskit/webcontainers/IView;Z)V", "dismiss", "(Z)V", "bringSubviewToFront", "fromRoot", "", "getViewHierarchyString", "(Z)Ljava/lang/String;", "", "alpha", "LHj/a;", "animationDuration", "setAlpha-HG0u8IE", "(DJ)V", "setAlpha", "debugDescription", "()Ljava/lang/String;", "getAccessibilityIdentifier", "setAccessibilityIdentifier", "(Ljava/lang/String;)V", "accessibilityIdentifier", "Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;", "getBackgroundColor", "()Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;", "setBackgroundColor", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;)V", "backgroundColor", "Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;", "getFrame", "()Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;", "frame", "Lcom/apple/mediaservices/amskit/webcontainers/IWindow;", "getWindow", "()Lcom/apple/mediaservices/amskit/webcontainers/IWindow;", "window", "Ljava/util/EnumSet;", "Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;", "getEdgesPropagatingSafeAreaInsetsToSubviews", "()Ljava/util/EnumSet;", "setEdgesPropagatingSafeAreaInsetsToSubviews", "(Ljava/util/EnumSet;)V", "edgesPropagatingSafeAreaInsetsToSubviews", "Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;", "getUserInterfaceStyle", "()Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;", "setUserInterfaceStyle", "(Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;)V", "userInterfaceStyle", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface IView {
    static /* synthetic */ java.lang.String getViewHierarchyString$default(com.apple.mediaservices.amskit.webcontainers.IView r0, boolean r1, int r2, java.lang.Object r3) {
            if (r3 != 0) goto Lc
            r2 = r2 & 1
            if (r2 == 0) goto L7
            r1 = 0
        L7:
            java.lang.String r0 = r0.getViewHierarchyString(r1)
            return r0
        Lc:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: getViewHierarchyString"
            r0.<init>(r1)
            throw r0
    }

    void addSubview(com.apple.mediaservices.amskit.webcontainers.IView r1);

    void bringSubviewToFront(com.apple.mediaservices.amskit.webcontainers.IView r1);

    default java.lang.String debugDescription() {
            r3 = this;
            int r0 = java.lang.System.identityHashCode(r3)
            java.lang.String r0 = java.lang.Integer.toHexString(r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.Class r3 = r3.getClass()
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            vi.d r3 = r2.b(r3)
            java.lang.String r3 = r3.i()
            r1.append(r3)
            r3 = 64
            r1.append(r3)
            r1.append(r0)
            java.lang.String r3 = r1.toString()
            return r3
    }

    void dismiss(boolean r1);

    java.lang.String getAccessibilityIdentifier();

    com.apple.mediaservices.amskit.webcontainers.IViewColor getBackgroundColor();

    java.util.EnumSet<com.apple.mediaservices.amskit.webcontainers.ViewRectEdges> getEdgesPropagatingSafeAreaInsetsToSubviews();

    com.apple.mediaservices.amskit.webcontainers.ViewRect getFrame();

    com.apple.mediaservices.amskit.webcontainers.UserInterfaceStyle getUserInterfaceStyle();

    java.lang.String getViewHierarchyString(boolean r1);

    com.apple.mediaservices.amskit.webcontainers.IWindow getWindow();

    void present(com.apple.mediaservices.amskit.webcontainers.IView r1, boolean r2);

    void removeFromSuperview();

    void setAccessibilityIdentifier(java.lang.String r1);

    /* JADX INFO: renamed from: setAlpha-HG0u8IE, reason: not valid java name */
    void mo365setAlphaHG0u8IE(double r1, long r3);

    void setBackgroundColor(com.apple.mediaservices.amskit.webcontainers.IViewColor r1);

    void setEdgesPropagatingSafeAreaInsetsToSubviews(java.util.EnumSet<com.apple.mediaservices.amskit.webcontainers.ViewRectEdges> r1);

    void setUserInterfaceStyle(com.apple.mediaservices.amskit.webcontainers.UserInterfaceStyle r1);
}
