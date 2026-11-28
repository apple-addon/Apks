package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0007H\u0016J\u0018\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0015H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001bH\u0016J\u0010\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u001bH\u0016J\b\u0010 \u001a\u00020\u001bH\u0016J\u0010\u0010!\u001a\u00020\r2\u0006\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020\rH\u0016J\u0010\u0010%\u001a\u00020\r2\u0006\u0010\"\u001a\u00020#H\u0016J\b\u0010&\u001a\u00020'H\u0016J\b\u0010(\u001a\u00020)H\u0016J\u0018\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020#2\u0006\u0010-\u001a\u00020\u000bH\u0016J\u0010\u0010.\u001a\u00020+2\u0006\u0010-\u001a\u00020\u000bH\u0016R\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006/À\u0006\u0001"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/IViewBase;", "", "view", "Lcom/apple/mediaservices/amskit/webcontainers/IView;", "getView", "()Lcom/apple/mediaservices/amskit/webcontainers/IView;", "getAccessibilityIdentifierImpl", "", "debugDescriptionImpl", "getViewHierarchyStringImpl", "fromRoot", "", "setAccessibilityIdentifierImpl", "", "identifier", "setAlphaImpl", "alpha", "", "animationDuration", "Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;", "getBackgroundColorImpl", "Lcom/apple/mediaservices/amskit/bindings/IViewColor;", "setBackgroundColorImpl", "color", "getFrameImpl", "Lcom/apple/mediaservices/amskit/bindings/ViewRect;", "getEdgesPropagatingSafeAreaInsetsToSubviewsImpl", "", "setEdgesPropagatingSafeAreaInsetsToSubviewsImpl", "edges", "setUserInterfaceStyleImpl", "style", "getUserInterfaceStyleImpl", "addSubviewImpl", "subview", "Lcom/apple/mediaservices/amskit/bindings/IView;", "removeFromSuperviewImpl", "bringSubviewToFrontImpl", "getJVMViewImpl", "Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Wrapper;", "getWindowImpl", "Lcom/apple/mediaservices/amskit/bindings/IWindow;", "presentImpl", "Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;", "v", "animated", "dismissImpl", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface IViewBase {
    default void addSubviewImpl(com.apple.mediaservices.amskit.bindings.IView r2) {
            r1 = this;
            java.lang.String r0 = "subview"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.webcontainers.IView r1 = r1.getView()
            com.apple.mediaservices.amskit.webcontainers.IView r2 = com.apple.mediaservices.amskit.webcontainers.IViewKt.unwrap(r2)
            r1.addSubview(r2)
            return
    }

    default void bringSubviewToFrontImpl(com.apple.mediaservices.amskit.bindings.IView r2) {
            r1 = this;
            java.lang.String r0 = "subview"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.webcontainers.IView r1 = r1.getView()
            com.apple.mediaservices.amskit.webcontainers.IView r2 = com.apple.mediaservices.amskit.webcontainers.IViewKt.unwrap(r2)
            r1.bringSubviewToFront(r2)
            return
    }

    default java.lang.String debugDescriptionImpl() {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.IView r0 = r0.getView()
            java.lang.String r0 = r0.toString()
            return r0
    }

    default com.apple.mediaservices.amskit.bindings.UnitGuaranteedTask dismissImpl(boolean r1) {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.IView r0 = r0.getView()
            r0.dismiss(r1)
            com.apple.mediaservices.amskit.bindings.UnitGuaranteedTask$Completable r0 = com.apple.mediaservices.amskit.bindings.UnitGuaranteedTask.Completable.make()
            r0.complete()
            com.apple.mediaservices.amskit.bindings.UnitGuaranteedTask r0 = r0.takeTask()
            java.lang.String r1 = "takeTask(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            return r0
    }

    default java.lang.String getAccessibilityIdentifierImpl() {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.IView r0 = r0.getView()
            java.lang.String r0 = r0.getAccessibilityIdentifier()
            return r0
    }

    default com.apple.mediaservices.amskit.bindings.IViewColor getBackgroundColorImpl() {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.IView r0 = r0.getView()
            com.apple.mediaservices.amskit.webcontainers.IViewColor r0 = r0.getBackgroundColor()
            com.apple.mediaservices.amskit.bindings.IViewColor r0 = com.apple.mediaservices.amskit.webcontainers.IViewColorKt.nativeWrapper(r0)
            return r0
    }

    default byte getEdgesPropagatingSafeAreaInsetsToSubviewsImpl() {
            r2 = this;
            com.apple.mediaservices.amskit.webcontainers.IView r2 = r2.getView()
            java.util.EnumSet r2 = r2.getEdgesPropagatingSafeAreaInsetsToSubviews()
            java.util.Iterator r2 = r2.iterator()
            java.lang.String r0 = "iterator(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            r0 = 0
        L12:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L24
            java.lang.Object r1 = r2.next()
            com.apple.mediaservices.amskit.webcontainers.ViewRectEdges r1 = (com.apple.mediaservices.amskit.webcontainers.ViewRectEdges) r1
            byte r1 = r1.getValue$AMSKit_fullRelease()
            int r0 = r0 + r1
            goto L12
        L24:
            byte r2 = (byte) r0
            return r2
    }

    default com.apple.mediaservices.amskit.bindings.ViewRect getFrameImpl() {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.IView r0 = r0.getView()
            com.apple.mediaservices.amskit.webcontainers.ViewRect r0 = r0.getFrame()
            com.apple.mediaservices.amskit.bindings.ViewRect r0 = com.apple.mediaservices.amskit.webcontainers.ViewUnitsKt.nativeWrapper(r0)
            return r0
    }

    default com.apple.mediaservices.amskit.bindings.AndroidViewUtils.Wrapper getJVMViewImpl() {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.AndroidViewUtils$Wrapper r0 = new com.apple.mediaservices.amskit.bindings.AndroidViewUtils$Wrapper
            com.apple.mediaservices.amskit.webcontainers.IView r1 = r1.getView()
            r0.<init>(r1)
            return r0
    }

    default byte getUserInterfaceStyleImpl() {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.IView r0 = r0.getView()
            com.apple.mediaservices.amskit.webcontainers.UserInterfaceStyle r0 = r0.getUserInterfaceStyle()
            byte r0 = r0.getValue()
            return r0
    }

    default com.apple.mediaservices.amskit.webcontainers.IView getView() {
            r1 = this;
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "not implemented"
            r1.<init>(r0)
            throw r1
    }

    default java.lang.String getViewHierarchyStringImpl(boolean r1) {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.IView r0 = r0.getView()
            java.lang.String r0 = r0.getViewHierarchyString(r1)
            return r0
    }

    default com.apple.mediaservices.amskit.bindings.IWindow getWindowImpl() {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.IView r0 = r0.getView()
            com.apple.mediaservices.amskit.webcontainers.IWindow r0 = r0.getWindow()
            com.apple.mediaservices.amskit.bindings.AndroidWindow r0 = com.apple.mediaservices.amskit.webcontainers.IWindowKt.nativeWrapper(r0)
            return r0
    }

    default com.apple.mediaservices.amskit.bindings.UnitGuaranteedTask presentImpl(com.apple.mediaservices.amskit.bindings.IView r2, boolean r3) {
            r1 = this;
            java.lang.String r0 = "v"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.webcontainers.IView r1 = r1.getView()
            com.apple.mediaservices.amskit.webcontainers.IView r2 = com.apple.mediaservices.amskit.webcontainers.IViewKt.unwrap(r2)
            r1.present(r2, r3)
            com.apple.mediaservices.amskit.bindings.UnitGuaranteedTask$Completable r1 = com.apple.mediaservices.amskit.bindings.UnitGuaranteedTask.Completable.make()
            r1.complete()
            com.apple.mediaservices.amskit.bindings.UnitGuaranteedTask r1 = r1.takeTask()
            java.lang.String r2 = "takeTask(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            return r1
    }

    default void removeFromSuperviewImpl() {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.IView r0 = r0.getView()
            r0.removeFromSuperview()
            return
    }

    default void setAccessibilityIdentifierImpl(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "identifier"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.webcontainers.IView r1 = r1.getView()
            r1.setAccessibilityIdentifier(r2)
            return
    }

    default void setAlphaImpl(double r3, com.apple.mediaservices.amskit.bindings.Chrono.Milliseconds r5) {
            r2 = this;
            java.lang.String r0 = "animationDuration"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.mediaservices.amskit.webcontainers.IView r2 = r2.getView()
            int r0 = Hj.a.f6551d
            long r0 = r5.count()
            Hj.c r5 = Hj.c.MILLISECONDS
            long r0 = Gj.C1149a.v(r0, r5)
            r2.mo365setAlphaHG0u8IE(r3, r0)
            return
    }

    default void setBackgroundColorImpl(com.apple.mediaservices.amskit.bindings.IViewColor r2) {
            r1 = this;
            java.lang.String r0 = "color"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.webcontainers.IView r1 = r1.getView()
            com.apple.mediaservices.amskit.webcontainers.IViewColor r2 = com.apple.mediaservices.amskit.webcontainers.IViewColorKt.unwrap(r2)
            r1.setBackgroundColor(r2)
            return
    }

    default void setEdgesPropagatingSafeAreaInsetsToSubviewsImpl(byte r5) {
            r4 = this;
            java.lang.Class<com.apple.mediaservices.amskit.webcontainers.ViewRectEdges> r0 = com.apple.mediaservices.amskit.webcontainers.ViewRectEdges.class
            java.util.EnumSet r0 = java.util.EnumSet.noneOf(r0)
            hi.a r1 = com.apple.mediaservices.amskit.webcontainers.ViewRectEdges.getEntries()
            java.util.Iterator r1 = r1.iterator()
        Le:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L26
            java.lang.Object r2 = r1.next()
            com.apple.mediaservices.amskit.webcontainers.ViewRectEdges r2 = (com.apple.mediaservices.amskit.webcontainers.ViewRectEdges) r2
            byte r3 = r2.getValue$AMSKit_fullRelease()
            r3 = r3 & r5
            byte r3 = (byte) r3
            if (r3 == 0) goto Le
            r0.add(r2)
            goto Le
        L26:
            com.apple.mediaservices.amskit.webcontainers.IView r4 = r4.getView()
            kotlin.jvm.internal.l.d(r0)
            r4.setEdgesPropagatingSafeAreaInsetsToSubviews(r0)
            return
    }

    default void setUserInterfaceStyleImpl(byte r2) {
            r1 = this;
            com.apple.mediaservices.amskit.webcontainers.IView r1 = r1.getView()
            com.apple.mediaservices.amskit.webcontainers.UserInterfaceStyle$Companion r0 = com.apple.mediaservices.amskit.webcontainers.UserInterfaceStyle.Companion
            com.apple.mediaservices.amskit.webcontainers.UserInterfaceStyle r2 = r0.fromByte(r2)
            r1.setUserInterfaceStyle(r2)
            return
    }
}
