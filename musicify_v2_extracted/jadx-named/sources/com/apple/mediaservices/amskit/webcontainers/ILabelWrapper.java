package com.apple.mediaservices.amskit.webcontainers;

import com.apple.mediaservices.amskit.bindings.AndroidLabel;
import com.apple.mediaservices.amskit.bindings.AndroidViewUtils;
import com.apple.mediaservices.amskit.bindings.Chrono;
import com.apple.mediaservices.amskit.bindings.IViewBase;
import com.apple.mediaservices.amskit.bindings.UnitGuaranteedTask;
import com.apple.mediaservices.amskit.device.AMSStableIdentifier;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.MimeTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u000fH\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\u0010\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u0018H\u0016J\b\u0010\u001f\u001a\u00020\u0018H\u0016J\b\u0010 \u001a\u00020\u000fH\u0016J\b\u0010!\u001a\u00020\"H\u0016J\u0010\u0010#\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u0013H\u0016J\b\u0010%\u001a\u00020&H\u0016J\u0018\u0010'\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010)\u001a\u00020\nH\u0016J\u0010\u0010*\u001a\u00020\n2\u0006\u0010+\u001a\u00020\u000fH\u0016J\u0018\u0010,\u001a\u00020\n2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200H\u0016J\u0010\u00101\u001a\u00020\n2\u0006\u00102\u001a\u00020\u0016H\u0016J\u0010\u00103\u001a\u00020\n2\u0006\u00104\u001a\u00020\u0018H\u0016J\u0010\u00105\u001a\u00020\n2\u0006\u00106\u001a\u00020\u000fH\u0016J\u0010\u00107\u001a\u00020\n2\u0006\u00108\u001a\u00020\"H\u0016R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u00069"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/ILabelWrapper;", "Lcom/apple/mediaservices/amskit/bindings/AndroidLabel;", "Lcom/apple/mediaservices/amskit/bindings/IViewBase;", "view", "Lcom/apple/mediaservices/amskit/webcontainers/ILabel;", "<init>", "(Lcom/apple/mediaservices/amskit/webcontainers/ILabel;)V", "getView", "()Lcom/apple/mediaservices/amskit/webcontainers/ILabel;", "addSubview", "", "subview", "Lcom/apple/mediaservices/amskit/bindings/IView;", "bringSubviewToFront", "debugDescription", "", "dismiss", "Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;", "animated", "", "getAccessibilityIdentifier", "getBackgroundColor", "Lcom/apple/mediaservices/amskit/bindings/IViewColor;", "getEdgesPropagatingSafeAreaInsetsToSubviews", "", "getFrame", "Lcom/apple/mediaservices/amskit/bindings/ViewRect;", "getJVMView", "Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Wrapper;", "setUserInterfaceStyle", TtmlNode.TAG_STYLE, "getUserInterfaceStyle", "getText", "getTextAlignment", "", "getViewHierarchyString", "fromRoot", "getWindow", "Lcom/apple/mediaservices/amskit/bindings/IWindow;", "present", "v", "removeFromSuperview", "setAccessibilityIdentifier", AMSStableIdentifier.COLUMN_IDENTIFIER, "setAlpha", "alpha", "", "animationDuration", "Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;", "setBackgroundColor", TtmlNode.ATTR_TTS_COLOR, "setEdgesPropagatingSafeAreaInsetsToSubviews", "edges", "setText", MimeTypes.BASE_TYPE_TEXT, "setTextAlignment", "alignment", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
final class ILabelWrapper extends AndroidLabel implements IViewBase {
    private final ILabel view;

    public ILabelWrapper(ILabel view) {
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

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public byte getEdgesPropagatingSafeAreaInsetsToSubviews() {
        return getEdgesPropagatingSafeAreaInsetsToSubviewsImpl();
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public com.apple.mediaservices.amskit.bindings.ViewRect getFrame() {
        return getFrameImpl();
    }

    @Override // com.apple.mediaservices.amskit.bindings.AndroidLabel
    public AndroidViewUtils.Wrapper getJVMView() {
        return getJVMViewImpl();
    }

    @Override // com.apple.mediaservices.amskit.bindings.ILabel
    public String getText() {
        return getView().getText();
    }

    @Override // com.apple.mediaservices.amskit.bindings.ILabel
    public int getTextAlignment() {
        return getView().getTextAlignment().getValue();
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public byte getUserInterfaceStyle() {
        return getUserInterfaceStyleImpl();
    }

    @Override // com.apple.mediaservices.amskit.bindings.IViewBase
    public ILabel getView() {
        return this.view;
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

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void setEdgesPropagatingSafeAreaInsetsToSubviews(byte edges) {
        setEdgesPropagatingSafeAreaInsetsToSubviewsImpl(edges);
    }

    @Override // com.apple.mediaservices.amskit.bindings.ILabel
    public void setText(String text) {
        C19981l.m26525g(text, "text");
        getView().setText(text);
    }

    @Override // com.apple.mediaservices.amskit.bindings.ILabel
    public void setTextAlignment(int alignment) {
        getView().setTextAlignment(ILabel.TextAlignment.INSTANCE.fromInt$AMSKit_fullRelease(alignment));
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void setUserInterfaceStyle(byte style) {
        setUserInterfaceStyleImpl(style);
    }
}
