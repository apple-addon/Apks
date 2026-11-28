package com.apple.mediaservices.amskit.webcontainers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nH\u0016J\u0018\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0014H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001aH\u0016J\u0010\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001aH\u0016J\b\u0010\u001f\u001a\u00020\u001aH\u0016J\u0010\u0010 \u001a\u00020\f2\u0006\u0010!\u001a\u00020\"H\u0016J\b\u0010#\u001a\u00020\fH\u0016J\u0010\u0010$\u001a\u00020\f2\u0006\u0010!\u001a\u00020\"H\u0016J\b\u0010%\u001a\u00020&H\u0016J\u0010\u0010'\u001a\u00020\n2\u0006\u0010(\u001a\u00020)H\u0016J\b\u0010*\u001a\u00020\nH\u0016J\b\u0010+\u001a\u00020,H\u0016J\u0010\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020)H\u0016J\u0018\u00100\u001a\u00020.2\u0006\u0010\u0003\u001a\u00020\"2\u0006\u0010/\u001a\u00020)H\u0016J\u0010\u00101\u001a\u00020\f2\u0006\u00102\u001a\u000203H\u0016J\b\u00104\u001a\u00020)H\u0016J\u0018\u00105\u001a\u00020\f2\u0006\u00106\u001a\u00020)2\u0006\u0010/\u001a\u00020)H\u0016J\b\u00107\u001a\u00020)H\u0016J\u0010\u00108\u001a\u00020\f2\u0006\u00109\u001a\u00020)H\u0016J\b\u0010:\u001a\u00020\u001aH\u0016J\u0010\u0010;\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001aH\u0016J\b\u0010<\u001a\u00020\nH\u0016J\u0010\u0010=\u001a\u00020\f2\u0006\u0010>\u001a\u00020\nH\u0016J\b\u0010?\u001a\u00020)H\u0016J\u0010\u0010@\u001a\u00020\f2\u0006\u0010A\u001a\u00020)H\u0016J\u0010\u0010B\u001a\u00020\f2\u0006\u0010C\u001a\u00020DH\u0016J\u0010\u0010E\u001a\u00020\f2\u0006\u0010C\u001a\u00020DH\u0016J\u0010\u0010F\u001a\u00020\f2\u0006\u0010G\u001a\u00020\u001aH\u0016R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006H"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/INavigationBarWrapper;", "Lcom/apple/mediaservices/amskit/bindings/AndroidNavigationBar;", "Lcom/apple/mediaservices/amskit/bindings/IViewBase;", "view", "Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;", "<init>", "(Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;)V", "getView", "()Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;", "getAccessibilityIdentifier", "", "setAccessibilityIdentifier", "", "identifier", "setAlpha", "alpha", "", "animationDuration", "Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;", "getBackgroundColor", "Lcom/apple/mediaservices/amskit/bindings/IViewColor;", "setBackgroundColor", "color", "getFrame", "Lcom/apple/mediaservices/amskit/bindings/ViewRect;", "getEdgesPropagatingSafeAreaInsetsToSubviews", "", "setEdgesPropagatingSafeAreaInsetsToSubviews", "edges", "setUserInterfaceStyle", "style", "getUserInterfaceStyle", "addSubview", "subview", "Lcom/apple/mediaservices/amskit/bindings/IView;", "removeFromSuperview", "bringSubviewToFront", "getJVMView", "Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Wrapper;", "getViewHierarchyString", "fromRoot", "", "debugDescription", "getWindow", "Lcom/apple/mediaservices/amskit/bindings/IWindow;", "dismiss", "Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;", "animated", "present", "setBackAction", "action", "Lcom/apple/mediaservices/amskit/bindings/ViewAction;", "getIsHidden", "setIsHidden", "hidden", "getPrefersLargeTitles", "setPrefersLargeTitles", "large", "getStyle", "setStyle", "getTitle", "setTitle", "title", "getIsVisualEffectViewHidden", "setIsVisualEffectViewHidden", "value", "updateLeftBarButtonItems", "items", "Lcom/apple/mediaservices/amskit/bindings/IBarButtonItemVector;", "updateRightBarButtonItems", "swapTo", "animation", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class INavigationBarWrapper extends com.apple.mediaservices.amskit.bindings.AndroidNavigationBar implements com.apple.mediaservices.amskit.bindings.IViewBase {
    private final com.apple.mediaservices.amskit.webcontainers.INavigationBar view;

    public INavigationBarWrapper(com.apple.mediaservices.amskit.webcontainers.INavigationBar r2) {
            r1 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.view = r2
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

    @Override // com.apple.mediaservices.amskit.bindings.INavigationBar
    public boolean getIsHidden() {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.INavigationBar r0 = r0.getView()
            boolean r0 = r0.isHidden()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.INavigationBar
    public boolean getIsVisualEffectViewHidden() {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.INavigationBar r0 = r0.getView()
            boolean r0 = r0.isVisualEffectViewHidden()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.AndroidNavigationBar
    public com.apple.mediaservices.amskit.bindings.AndroidViewUtils.Wrapper getJVMView() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.AndroidViewUtils$Wrapper r0 = r0.getJVMViewImpl()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.INavigationBar
    public boolean getPrefersLargeTitles() {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.INavigationBar r0 = r0.getView()
            boolean r0 = r0.getPrefersLargeTitles()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.INavigationBar
    public byte getStyle() {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.INavigationBar r0 = r0.getView()
            com.apple.mediaservices.amskit.webcontainers.INavigationBar$Style r0 = r0.getStyle()
            byte r0 = r0.getInternal$AMSKit_fullRelease()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.INavigationBar
    public java.lang.String getTitle() {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.INavigationBar r0 = r0.getView()
            java.lang.String r0 = r0.getTitle()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public byte getUserInterfaceStyle() {
            r0 = this;
            byte r0 = r0.getUserInterfaceStyleImpl()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IViewBase
    public com.apple.mediaservices.amskit.webcontainers.INavigationBar getView() {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.INavigationBar r0 = r0.view
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IViewBase
    public /* bridge */ /* synthetic */ com.apple.mediaservices.amskit.webcontainers.IView getView() {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.INavigationBar r0 = r0.getView()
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
            java.lang.String r0 = "view"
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

    @Override // com.apple.mediaservices.amskit.bindings.INavigationBar
    public void setBackAction(com.apple.mediaservices.amskit.bindings.ViewAction r2) {
            r1 = this;
            java.lang.String r0 = "action"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.webcontainers.INavigationBar r1 = r1.getView()
            vi.g r2 = com.apple.mediaservices.amskit.webcontainers.ViewActionKt.wrap(r2)
            oi.a r2 = (p308oi.a) r2
            r1.setBackAction(r2)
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

    @Override // com.apple.mediaservices.amskit.bindings.INavigationBar
    public void setIsHidden(boolean r1, boolean r2) {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.INavigationBar r0 = r0.getView()
            r0.setHidden(r1)
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.INavigationBar
    public void setIsVisualEffectViewHidden(boolean r1) {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.INavigationBar r0 = r0.getView()
            r0.setVisualEffectViewHidden(r1)
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.INavigationBar
    public void setPrefersLargeTitles(boolean r1) {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.INavigationBar r0 = r0.getView()
            r0.setPrefersLargeTitles(r1)
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.INavigationBar
    public void setStyle(byte r2) {
            r1 = this;
            com.apple.mediaservices.amskit.webcontainers.INavigationBar r1 = r1.getView()
            com.apple.mediaservices.amskit.webcontainers.INavigationBar$Style$Companion r0 = com.apple.mediaservices.amskit.webcontainers.INavigationBar.Style.Companion
            com.apple.mediaservices.amskit.webcontainers.INavigationBar$Style r2 = r0.fromByte$AMSKit_fullRelease(r2)
            r1.setStyle(r2)
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.INavigationBar
    public void setTitle(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "title"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.webcontainers.INavigationBar r1 = r1.getView()
            r1.setTitle(r2)
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void setUserInterfaceStyle(byte r1) {
            r0 = this;
            r0.setUserInterfaceStyleImpl(r1)
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.INavigationBar
    public void swapTo(byte r2) {
            r1 = this;
            com.apple.mediaservices.amskit.webcontainers.INavigationBar r1 = r1.getView()
            com.apple.mediaservices.amskit.webcontainers.ViewAnimation$Companion r0 = com.apple.mediaservices.amskit.webcontainers.ViewAnimation.Companion
            com.apple.mediaservices.amskit.webcontainers.ViewAnimation r2 = r0.fromByte(r2)
            r1.swapTo(r2)
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.INavigationBar
    public void updateLeftBarButtonItems(com.apple.mediaservices.amskit.bindings.IBarButtonItemVector r2) {
            r1 = this;
            java.lang.String r0 = "items"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.webcontainers.INavigationBar r1 = r1.getView()
            java.util.List r2 = com.apple.mediaservices.amskit.webcontainers.INavigationBarKt.access$unwrap(r2)
            r1.updateLeftBarButtonItems(r2)
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.INavigationBar
    public void updateRightBarButtonItems(com.apple.mediaservices.amskit.bindings.IBarButtonItemVector r2) {
            r1 = this;
            java.lang.String r0 = "items"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.webcontainers.INavigationBar r1 = r1.getView()
            java.util.List r2 = com.apple.mediaservices.amskit.webcontainers.INavigationBarKt.access$unwrap(r2)
            r1.updateRightBarButtonItems(r2)
            return
    }
}
