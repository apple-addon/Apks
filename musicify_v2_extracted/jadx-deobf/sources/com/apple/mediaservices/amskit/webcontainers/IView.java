package com.apple.mediaservices.amskit.webcontainers;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.EnumSet;
import kotlin.Metadata;
import kotlin.jvm.internal.C19965G;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0000H&¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0003H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0000H&¢\u0006\u0004\b\u000e\u0010\u0005J\u0019\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u000f\u001a\u00020\bH&¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001f\u001a\u00020\u00108&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u001b\"\u0004\b\u001d\u0010\u001eR\u001c\u0010%\u001a\u00020 8&@&X¦\u000e¢\u0006\f\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8&X¦\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0014\u0010-\u001a\u00020*8&X¦\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\"\u00104\u001a\b\u0012\u0004\u0012\u00020/0.8&@&X¦\u000e¢\u0006\f\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001c\u0010:\u001a\u0002058&@&X¦\u000e¢\u0006\f\u001a\u0004\b6\u00107\"\u0004\b8\u00109ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006;À\u0006\u0001"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/IView;", "", "subview", "", "addSubview", "(Lcom/apple/mediaservices/amskit/webcontainers/IView;)V", "removeFromSuperview", "()V", "", "animated", "present", "(Lcom/apple/mediaservices/amskit/webcontainers/IView;Z)V", "dismiss", "(Z)V", "bringSubviewToFront", "fromRoot", "", "getViewHierarchyString", "(Z)Ljava/lang/String;", "", "alpha", "LHj/a;", "animationDuration", "setAlpha-HG0u8IE", "(DJ)V", "setAlpha", "debugDescription", "()Ljava/lang/String;", "getAccessibilityIdentifier", "setAccessibilityIdentifier", "(Ljava/lang/String;)V", "accessibilityIdentifier", "Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;", "getBackgroundColor", "()Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;", "setBackgroundColor", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;)V", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;", "getFrame", "()Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;", "frame", "Lcom/apple/mediaservices/amskit/webcontainers/IWindow;", "getWindow", "()Lcom/apple/mediaservices/amskit/webcontainers/IWindow;", "window", "Ljava/util/EnumSet;", "Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;", "getEdgesPropagatingSafeAreaInsetsToSubviews", "()Ljava/util/EnumSet;", "setEdgesPropagatingSafeAreaInsetsToSubviews", "(Ljava/util/EnumSet;)V", "edgesPropagatingSafeAreaInsetsToSubviews", "Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;", "getUserInterfaceStyle", "()Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;", "setUserInterfaceStyle", "(Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;)V", "userInterfaceStyle", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface IView {
    static /* synthetic */ String getViewHierarchyString$default(IView iView, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getViewHierarchyString");
        }
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return iView.getViewHierarchyString(z10);
    }

    void addSubview(IView subview);

    void bringSubviewToFront(IView subview);

    default String debugDescription() {
        return C19965G.f64588a.mo26494b(getClass()).mo26515i() + '@' + Integer.toHexString(System.identityHashCode(this));
    }

    void dismiss(boolean animated);

    String getAccessibilityIdentifier();

    IViewColor getBackgroundColor();

    EnumSet<ViewRectEdges> getEdgesPropagatingSafeAreaInsetsToSubviews();

    ViewRect getFrame();

    UserInterfaceStyle getUserInterfaceStyle();

    String getViewHierarchyString(boolean fromRoot);

    IWindow getWindow();

    void present(IView subview, boolean animated);

    void removeFromSuperview();

    void setAccessibilityIdentifier(String str);

    /* JADX INFO: renamed from: setAlpha-HG0u8IE, reason: not valid java name */
    void mo32670setAlphaHG0u8IE(double alpha, long animationDuration);

    void setBackgroundColor(IViewColor iViewColor);

    void setEdgesPropagatingSafeAreaInsetsToSubviews(EnumSet<ViewRectEdges> enumSet);

    void setUserInterfaceStyle(UserInterfaceStyle userInterfaceStyle);
}
