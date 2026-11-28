package com.apple.mediaservices.amskit.webcontainers;

import com.apple.android.music.metrics.EnumC13331b;
import com.apple.mediaservices.amskit.bindings.AndroidViewUtils;
import com.apple.mediaservices.amskit.bindings.AndroidWebCameraReaderInfoView;
import com.apple.mediaservices.amskit.bindings.Chrono;
import com.apple.mediaservices.amskit.bindings.IViewBase;
import com.apple.mediaservices.amskit.bindings.UnitGuaranteedTask;
import com.apple.mediaservices.amskit.device.AMSStableIdentifier;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nH\u0016J\u0018\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0014H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001aH\u0016J\u0010\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001aH\u0016J\b\u0010\u001f\u001a\u00020\u001aH\u0016J\u0010\u0010 \u001a\u00020\f2\u0006\u0010!\u001a\u00020\"H\u0016J\b\u0010#\u001a\u00020\fH\u0016J\u0010\u0010$\u001a\u00020\f2\u0006\u0010!\u001a\u00020\"H\u0016J\b\u0010%\u001a\u00020&H\u0016J\u0010\u0010'\u001a\u00020\n2\u0006\u0010(\u001a\u00020)H\u0016J\b\u0010*\u001a\u00020\nH\u0016J\b\u0010+\u001a\u00020,H\u0016J\u0018\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\"2\u0006\u00100\u001a\u00020)H\u0016J\u0010\u00101\u001a\u00020.2\u0006\u00100\u001a\u00020)H\u0016J\b\u00102\u001a\u000203H\u0016J\u0010\u00104\u001a\u00020\f2\u0006\u00105\u001a\u000203H\u0016J\b\u00106\u001a\u000207H\u0016J\u0010\u00108\u001a\u00020\f2\u0006\u00109\u001a\u000207H\u0016J\b\u0010:\u001a\u000207H\u0016J\u0010\u0010;\u001a\u00020\f2\u0006\u00109\u001a\u000207H\u0016R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006<"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/IWebCameraReaderInfoViewWrapper;", "Lcom/apple/mediaservices/amskit/bindings/AndroidWebCameraReaderInfoView;", "Lcom/apple/mediaservices/amskit/bindings/IViewBase;", "view", "Lcom/apple/mediaservices/amskit/webcontainers/IWebCameraReaderInfoView;", "<init>", "(Lcom/apple/mediaservices/amskit/webcontainers/IWebCameraReaderInfoView;)V", "getView", "()Lcom/apple/mediaservices/amskit/webcontainers/IWebCameraReaderInfoView;", "getAccessibilityIdentifier", "", "setAccessibilityIdentifier", "", AMSStableIdentifier.COLUMN_IDENTIFIER, "setAlpha", "alpha", "", "animationDuration", "Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;", "getBackgroundColor", "Lcom/apple/mediaservices/amskit/bindings/IViewColor;", "setBackgroundColor", TtmlNode.ATTR_TTS_COLOR, "getFrame", "Lcom/apple/mediaservices/amskit/bindings/ViewRect;", "getEdgesPropagatingSafeAreaInsetsToSubviews", "", "setEdgesPropagatingSafeAreaInsetsToSubviews", "edges", "setUserInterfaceStyle", TtmlNode.TAG_STYLE, "getUserInterfaceStyle", "addSubview", "subview", "Lcom/apple/mediaservices/amskit/bindings/IView;", "removeFromSuperview", "bringSubviewToFront", "getJVMView", "Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Wrapper;", "getViewHierarchyString", "fromRoot", "", "debugDescription", "getWindow", "Lcom/apple/mediaservices/amskit/bindings/IWindow;", "present", "Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;", "v", "animated", "dismiss", "getBottomLink", "Lcom/apple/mediaservices/amskit/bindings/IButton;", "setBottomLink", EnumC13331b.ACTION_CONTEXT_BUTTON, "getPrimaryLabel", "Lcom/apple/mediaservices/amskit/bindings/ILabel;", "setPrimaryLabel", Constants.ScionAnalytics.PARAM_LABEL, "getSecondaryLabel", "setSecondaryLabel", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
final class IWebCameraReaderInfoViewWrapper extends AndroidWebCameraReaderInfoView implements IViewBase {
    private final IWebCameraReaderInfoView view;

    public IWebCameraReaderInfoViewWrapper(IWebCameraReaderInfoView view) {
        C19981l.m26525g(view, "view");
        this.view = view;
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void addSubview(com.apple.mediaservices.amskit.bindings.IView subview) {
        C19981l.m26525g(subview, "subview");
        addSubviewImpl(subview);
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void bringSubviewToFront(com.apple.mediaservices.amskit.bindings.IView subview) {
        C19981l.m26525g(subview, "subview");
        bringSubviewToFrontImpl(subview);
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public String debugDescription() {
        return debugDescriptionImpl();
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public UnitGuaranteedTask dismiss(boolean animated) {
        return dismissImpl(animated);
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public String getAccessibilityIdentifier() {
        return getAccessibilityIdentifierImpl();
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public com.apple.mediaservices.amskit.bindings.IViewColor getBackgroundColor() {
        return getBackgroundColorImpl();
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebCameraReaderInfoView
    public com.apple.mediaservices.amskit.bindings.IButton getBottomLink() {
        return IButtonKt.nativeWrapper(getView().getBottomLink());
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public byte getEdgesPropagatingSafeAreaInsetsToSubviews() {
        return getEdgesPropagatingSafeAreaInsetsToSubviewsImpl();
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public com.apple.mediaservices.amskit.bindings.ViewRect getFrame() {
        return getFrameImpl();
    }

    @Override // com.apple.mediaservices.amskit.bindings.AndroidWebCameraReaderInfoView
    public AndroidViewUtils.Wrapper getJVMView() {
        return getJVMViewImpl();
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebCameraReaderInfoView
    public com.apple.mediaservices.amskit.bindings.ILabel getPrimaryLabel() {
        return ILabelKt.nativeWrapper(getView().getPrimaryLabel());
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebCameraReaderInfoView
    public com.apple.mediaservices.amskit.bindings.ILabel getSecondaryLabel() {
        return ILabelKt.nativeWrapper(getView().getSecondaryLabel());
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public byte getUserInterfaceStyle() {
        return getUserInterfaceStyleImpl();
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public String getViewHierarchyString(boolean fromRoot) {
        return getViewHierarchyStringImpl(fromRoot);
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public com.apple.mediaservices.amskit.bindings.IWindow getWindow() {
        return getWindowImpl();
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public UnitGuaranteedTask present(com.apple.mediaservices.amskit.bindings.IView v9, boolean animated) {
        C19981l.m26525g(v9, "v");
        return presentImpl(v9, animated);
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void removeFromSuperview() {
        removeFromSuperviewImpl();
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void setAccessibilityIdentifier(String identifier) {
        C19981l.m26525g(identifier, "identifier");
        setAccessibilityIdentifierImpl(identifier);
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void setAlpha(double alpha, Chrono.Milliseconds animationDuration) {
        C19981l.m26525g(animationDuration, "animationDuration");
        setAlphaImpl(alpha, animationDuration);
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void setBackgroundColor(com.apple.mediaservices.amskit.bindings.IViewColor color) {
        C19981l.m26525g(color, "color");
        setBackgroundColorImpl(color);
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebCameraReaderInfoView
    public void setBottomLink(com.apple.mediaservices.amskit.bindings.IButton button) {
        C19981l.m26525g(button, "button");
        getView().setBottomLink(IButtonKt.unwrap(button));
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void setEdgesPropagatingSafeAreaInsetsToSubviews(byte edges) {
        setEdgesPropagatingSafeAreaInsetsToSubviewsImpl(edges);
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebCameraReaderInfoView
    public void setPrimaryLabel(com.apple.mediaservices.amskit.bindings.ILabel label) {
        C19981l.m26525g(label, "label");
        getView().setPrimaryLabel(ILabelKt.unwrap(label));
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebCameraReaderInfoView
    public void setSecondaryLabel(com.apple.mediaservices.amskit.bindings.ILabel label) {
        C19981l.m26525g(label, "label");
        getView().setSecondaryLabel(ILabelKt.unwrap(label));
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void setUserInterfaceStyle(byte style) {
        setUserInterfaceStyleImpl(style);
    }

    @Override // com.apple.mediaservices.amskit.bindings.IViewBase
    public IWebCameraReaderInfoView getView() {
        return this.view;
    }
}
