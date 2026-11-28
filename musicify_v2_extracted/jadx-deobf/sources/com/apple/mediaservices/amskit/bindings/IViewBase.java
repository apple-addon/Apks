package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.device.AMSStableIdentifier;
import com.apple.mediaservices.amskit.webcontainers.IViewColorKt;
import com.apple.mediaservices.amskit.webcontainers.IViewKt;
import com.apple.mediaservices.amskit.webcontainers.IWindowKt;
import com.apple.mediaservices.amskit.webcontainers.UserInterfaceStyle;
import com.apple.mediaservices.amskit.webcontainers.ViewRectEdges;
import com.apple.mediaservices.amskit.webcontainers.ViewUnitsKt;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.EnumSet;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1710a;
import p169Hj.C2035a;
import p169Hj.EnumC2037c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0007H\u0016J\u0018\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0015H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001bH\u0016J\u0010\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u001bH\u0016J\b\u0010 \u001a\u00020\u001bH\u0016J\u0010\u0010!\u001a\u00020\r2\u0006\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020\rH\u0016J\u0010\u0010%\u001a\u00020\r2\u0006\u0010\"\u001a\u00020#H\u0016J\b\u0010&\u001a\u00020'H\u0016J\b\u0010(\u001a\u00020)H\u0016J\u0018\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020#2\u0006\u0010-\u001a\u00020\u000bH\u0016J\u0010\u0010.\u001a\u00020+2\u0006\u0010-\u001a\u00020\u000bH\u0016R\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006/À\u0006\u0001"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/IViewBase;", "", "view", "Lcom/apple/mediaservices/amskit/webcontainers/IView;", "getView", "()Lcom/apple/mediaservices/amskit/webcontainers/IView;", "getAccessibilityIdentifierImpl", "", "debugDescriptionImpl", "getViewHierarchyStringImpl", "fromRoot", "", "setAccessibilityIdentifierImpl", "", AMSStableIdentifier.COLUMN_IDENTIFIER, "setAlphaImpl", "alpha", "", "animationDuration", "Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;", "getBackgroundColorImpl", "Lcom/apple/mediaservices/amskit/bindings/IViewColor;", "setBackgroundColorImpl", TtmlNode.ATTR_TTS_COLOR, "getFrameImpl", "Lcom/apple/mediaservices/amskit/bindings/ViewRect;", "getEdgesPropagatingSafeAreaInsetsToSubviewsImpl", "", "setEdgesPropagatingSafeAreaInsetsToSubviewsImpl", "edges", "setUserInterfaceStyleImpl", TtmlNode.TAG_STYLE, "getUserInterfaceStyleImpl", "addSubviewImpl", "subview", "Lcom/apple/mediaservices/amskit/bindings/IView;", "removeFromSuperviewImpl", "bringSubviewToFrontImpl", "getJVMViewImpl", "Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Wrapper;", "getWindowImpl", "Lcom/apple/mediaservices/amskit/bindings/IWindow;", "presentImpl", "Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;", "v", "animated", "dismissImpl", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface IViewBase {
    default void addSubviewImpl(IView subview) {
        C19981l.m26525g(subview, "subview");
        getView().addSubview(IViewKt.unwrap(subview));
    }

    default void bringSubviewToFrontImpl(IView subview) {
        C19981l.m26525g(subview, "subview");
        getView().bringSubviewToFront(IViewKt.unwrap(subview));
    }

    default String debugDescriptionImpl() {
        return getView().toString();
    }

    default UnitGuaranteedTask dismissImpl(boolean animated) {
        getView().dismiss(animated);
        UnitGuaranteedTask.Completable completableMake = UnitGuaranteedTask.Completable.make();
        completableMake.complete();
        UnitGuaranteedTask unitGuaranteedTaskTakeTask = completableMake.takeTask();
        C19981l.m26524f(unitGuaranteedTaskTakeTask, "takeTask(...)");
        return unitGuaranteedTaskTakeTask;
    }

    default String getAccessibilityIdentifierImpl() {
        return getView().getAccessibilityIdentifier();
    }

    default IViewColor getBackgroundColorImpl() {
        return IViewColorKt.nativeWrapper(getView().getBackgroundColor());
    }

    default byte getEdgesPropagatingSafeAreaInsetsToSubviewsImpl() {
        Iterator<ViewRectEdges> it = getView().getEdgesPropagatingSafeAreaInsetsToSubviews().iterator();
        C19981l.m26524f(it, "iterator(...)");
        int value = 0;
        while (it.hasNext()) {
            value += it.next().getValue();
        }
        return (byte) value;
    }

    default ViewRect getFrameImpl() {
        return ViewUnitsKt.nativeWrapper(getView().getFrame());
    }

    default AndroidViewUtils.Wrapper getJVMViewImpl() {
        return new AndroidViewUtils.Wrapper(getView());
    }

    default byte getUserInterfaceStyleImpl() {
        return getView().getUserInterfaceStyle().getValue();
    }

    default com.apple.mediaservices.amskit.webcontainers.IView getView() {
        throw new IllegalStateException("not implemented");
    }

    default String getViewHierarchyStringImpl(boolean fromRoot) {
        return getView().getViewHierarchyString(fromRoot);
    }

    default IWindow getWindowImpl() {
        return IWindowKt.nativeWrapper(getView().getWindow());
    }

    default UnitGuaranteedTask presentImpl(IView v9, boolean animated) {
        C19981l.m26525g(v9, "v");
        getView().present(IViewKt.unwrap(v9), animated);
        UnitGuaranteedTask.Completable completableMake = UnitGuaranteedTask.Completable.make();
        completableMake.complete();
        UnitGuaranteedTask unitGuaranteedTaskTakeTask = completableMake.takeTask();
        C19981l.m26524f(unitGuaranteedTaskTakeTask, "takeTask(...)");
        return unitGuaranteedTaskTakeTask;
    }

    default void removeFromSuperviewImpl() {
        getView().removeFromSuperview();
    }

    default void setAccessibilityIdentifierImpl(String identifier) {
        C19981l.m26525g(identifier, "identifier");
        getView().setAccessibilityIdentifier(identifier);
    }

    default void setAlphaImpl(double alpha, Chrono.Milliseconds animationDuration) {
        C19981l.m26525g(animationDuration, "animationDuration");
        com.apple.mediaservices.amskit.webcontainers.IView view = getView();
        int i10 = C2035a.f6615d;
        view.mo32670setAlphaHG0u8IE(alpha, C1710a.m2908v(animationDuration.count(), EnumC2037c.MILLISECONDS));
    }

    default void setBackgroundColorImpl(IViewColor color) {
        C19981l.m26525g(color, "color");
        getView().setBackgroundColor(IViewColorKt.unwrap(color));
    }

    default void setEdgesPropagatingSafeAreaInsetsToSubviewsImpl(byte edges) {
        EnumSet<ViewRectEdges> enumSetNoneOf = EnumSet.noneOf(ViewRectEdges.class);
        for (ViewRectEdges viewRectEdges : ViewRectEdges.getEntries()) {
            if (((byte) (viewRectEdges.getValue() & edges)) != 0) {
                enumSetNoneOf.add(viewRectEdges);
            }
        }
        com.apple.mediaservices.amskit.webcontainers.IView view = getView();
        C19981l.m26522d(enumSetNoneOf);
        view.setEdgesPropagatingSafeAreaInsetsToSubviews(enumSetNoneOf);
    }

    default void setUserInterfaceStyleImpl(byte style) {
        getView().setUserInterfaceStyle(UserInterfaceStyle.INSTANCE.fromByte(style));
    }
}
