package com.apple.mediaservices.amskit.webcontainers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\u001fH\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\r2\u0006\u0010%\u001a\u00020\u001fH\u0016¢\u0006\u0004\b&\u0010$J\u000f\u0010'\u001a\u00020\u001fH\u0016¢\u0006\u0004\b'\u0010!J\u0017\u0010*\u001a\u00020\r2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\rH\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u00020\t2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\tH\u0016¢\u0006\u0004\b5\u0010\u000bJ\u000f\u00107\u001a\u000206H\u0016¢\u0006\u0004\b7\u00108J\u001f\u0010<\u001a\u00020;2\u0006\u00109\u001a\u00020(2\u0006\u0010:\u001a\u000201H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020;2\u0006\u0010:\u001a\u000201H\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u00020\r2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b@\u0010+J\u001f\u0010B\u001a\u00020\r2\u0006\u00109\u001a\u00020(2\u0006\u0010A\u001a\u00020\u001fH\u0016¢\u0006\u0004\bB\u0010CJ\u0019\u0010F\u001a\u00020\r2\b\u0010E\u001a\u0004\u0018\u00010DH\u0016¢\u0006\u0004\bF\u0010GR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010H\u001a\u0004\bI\u0010JR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010K\u001a\u0004\bL\u0010M¨\u0006N"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/NavigationViewAdaptor;", "Lcom/apple/mediaservices/amskit/bindings/AndroidNavigationView;", "Lcom/apple/mediaservices/amskit/bindings/IViewBase;", "Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;", "view", "LNj/G;", "scope", "<init>", "(Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;LNj/G;)V", "", "getAccessibilityIdentifier", "()Ljava/lang/String;", "identifier", "", "setAccessibilityIdentifier", "(Ljava/lang/String;)V", "", "alpha", "Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;", "animationDuration", "setAlpha", "(DLcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;)V", "Lcom/apple/mediaservices/amskit/bindings/IViewColor;", "getBackgroundColor", "()Lcom/apple/mediaservices/amskit/bindings/IViewColor;", "color", "setBackgroundColor", "(Lcom/apple/mediaservices/amskit/bindings/IViewColor;)V", "Lcom/apple/mediaservices/amskit/bindings/ViewRect;", "getFrame", "()Lcom/apple/mediaservices/amskit/bindings/ViewRect;", "", "getEdgesPropagatingSafeAreaInsetsToSubviews", "()B", "edges", "setEdgesPropagatingSafeAreaInsetsToSubviews", "(B)V", "style", "setUserInterfaceStyle", "getUserInterfaceStyle", "Lcom/apple/mediaservices/amskit/bindings/IView;", "subview", "addSubview", "(Lcom/apple/mediaservices/amskit/bindings/IView;)V", "removeFromSuperview", "()V", "Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Wrapper;", "getJVMView", "()Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Wrapper;", "", "fromRoot", "getViewHierarchyString", "(Z)Ljava/lang/String;", "debugDescription", "Lcom/apple/mediaservices/amskit/bindings/IWindow;", "getWindow", "()Lcom/apple/mediaservices/amskit/bindings/IWindow;", "v", "animated", "Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;", "present", "(Lcom/apple/mediaservices/amskit/bindings/IView;Z)Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;", "dismiss", "(Z)Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;", "bringSubviewToFront", "animation", "swapTo", "(Lcom/apple/mediaservices/amskit/bindings/IView;B)V", "Lcom/apple/mediaservices/amskit/bindings/INavigationBar;", "bar", "setNavigationBar", "(Lcom/apple/mediaservices/amskit/bindings/INavigationBar;)V", "Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;", "getView", "()Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;", "LNj/G;", "getScope", "()LNj/G;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class NavigationViewAdaptor extends com.apple.mediaservices.amskit.bindings.AndroidNavigationView implements com.apple.mediaservices.amskit.bindings.IViewBase {
    private final Nj.G scope;
    private final com.apple.mediaservices.amskit.webcontainers.INavigationView view;

    public NavigationViewAdaptor(com.apple.mediaservices.amskit.webcontainers.INavigationView r2, Nj.G r3) {
            r1 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.view = r2
            r1.scope = r3
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void addSubview(com.apple.mediaservices.amskit.bindings.IView r2) {
            r1 = this;
            java.lang.String r0 = "subview"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.addSubviewImpl(r2)
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void bringSubviewToFront(com.apple.mediaservices.amskit.bindings.IView r2) {
            r1 = this;
            java.lang.String r0 = "subview"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.bringSubviewToFrontImpl(r2)
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public java.lang.String debugDescription() {
            r0 = this;
            java.lang.String r0 = r0.debugDescriptionImpl()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public com.apple.mediaservices.amskit.bindings.UnitGuaranteedTask dismiss(boolean r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.UnitGuaranteedTask r0 = r0.dismissImpl(r1)
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public java.lang.String getAccessibilityIdentifier() {
            r0 = this;
            java.lang.String r0 = r0.getAccessibilityIdentifierImpl()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public com.apple.mediaservices.amskit.bindings.IViewColor getBackgroundColor() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.IViewColor r0 = r0.getBackgroundColorImpl()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public byte getEdgesPropagatingSafeAreaInsetsToSubviews() {
            r0 = this;
            byte r0 = r0.getEdgesPropagatingSafeAreaInsetsToSubviewsImpl()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public com.apple.mediaservices.amskit.bindings.ViewRect getFrame() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.ViewRect r0 = r0.getFrameImpl()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.AndroidNavigationView
    public com.apple.mediaservices.amskit.bindings.AndroidViewUtils.Wrapper getJVMView() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.AndroidViewUtils$Wrapper r0 = r0.getJVMViewImpl()
            return r0
    }

    public final Nj.G getScope() {
            r0 = this;
            Nj.G r0 = r0.scope
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public byte getUserInterfaceStyle() {
            r0 = this;
            byte r0 = r0.getUserInterfaceStyleImpl()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IViewBase
    public com.apple.mediaservices.amskit.webcontainers.INavigationView getView() {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.INavigationView r0 = r0.view
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IViewBase
    public /* bridge */ /* synthetic */ com.apple.mediaservices.amskit.webcontainers.IView getView() {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.INavigationView r0 = r0.getView()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public java.lang.String getViewHierarchyString(boolean r1) {
            r0 = this;
            java.lang.String r0 = r0.getViewHierarchyStringImpl(r1)
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public com.apple.mediaservices.amskit.bindings.IWindow getWindow() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.IWindow r0 = r0.getWindowImpl()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public com.apple.mediaservices.amskit.bindings.UnitGuaranteedTask present(com.apple.mediaservices.amskit.bindings.IView r2, boolean r3) {
            r1 = this;
            java.lang.String r0 = "v"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.bindings.UnitGuaranteedTask r1 = r1.presentImpl(r2, r3)
            return r1
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void removeFromSuperview() {
            r0 = this;
            r0.removeFromSuperviewImpl()
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void setAccessibilityIdentifier(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "identifier"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.setAccessibilityIdentifierImpl(r2)
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void setAlpha(double r2, com.apple.mediaservices.amskit.bindings.Chrono.Milliseconds r4) {
            r1 = this;
            java.lang.String r0 = "animationDuration"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.setAlphaImpl(r2, r4)
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void setBackgroundColor(com.apple.mediaservices.amskit.bindings.IViewColor r2) {
            r1 = this;
            java.lang.String r0 = "color"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.setBackgroundColorImpl(r2)
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void setEdgesPropagatingSafeAreaInsetsToSubviews(byte r1) {
            r0 = this;
            r0.setEdgesPropagatingSafeAreaInsetsToSubviewsImpl(r1)
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.INavigationView
    public void setNavigationBar(com.apple.mediaservices.amskit.bindings.INavigationBar r1) {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.INavigationView r0 = r0.getView()
            if (r1 == 0) goto Lb
            com.apple.mediaservices.amskit.webcontainers.INavigationBar r1 = com.apple.mediaservices.amskit.webcontainers.INavigationBarKt.unwrap(r1)
            goto Lc
        Lb:
            r1 = 0
        Lc:
            r0.setNavigationBar(r1)
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void setUserInterfaceStyle(byte r1) {
            r0 = this;
            r0.setUserInterfaceStyleImpl(r1)
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.INavigationView
    public void swapTo(com.apple.mediaservices.amskit.bindings.IView r2, byte r3) {
            r1 = this;
            java.lang.String r0 = "v"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.webcontainers.INavigationView r1 = r1.getView()
            com.apple.mediaservices.amskit.webcontainers.IView r2 = com.apple.mediaservices.amskit.webcontainers.IViewKt.unwrap(r2)
            com.apple.mediaservices.amskit.webcontainers.ViewAnimation$Companion r0 = com.apple.mediaservices.amskit.webcontainers.ViewAnimation.Companion
            com.apple.mediaservices.amskit.webcontainers.ViewAnimation r3 = r0.fromByte(r3)
            r1.swapTo(r2, r3)
            return
    }
}
