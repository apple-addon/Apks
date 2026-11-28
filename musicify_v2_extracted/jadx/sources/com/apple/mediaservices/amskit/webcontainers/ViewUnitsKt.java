package com.apple.mediaservices.amskit.webcontainers;

import com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore;
import java.util.EnumSet;
import java.util.Iterator;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0012\u0010\u0004\u001a\u00020\u0005*\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0000\u001a\f\u0010\b\u001a\u00020\t*\u00020\nH\u0000\u001a\f\u0010\b\u001a\u00020\u000b*\u00020\fH\u0000\u001a\f\u0010\b\u001a\u00020\r*\u00020\u000eH\u0000\u001a\f\u0010\u000f\u001a\u00020\n*\u00020\tH\u0000\u001a\f\u0010\u000f\u001a\u00020\f*\u00020\u000bH\u0000\u001a\f\u0010\u000f\u001a\u00020\u000e*\u00020\rH\u0000*\n\u0010\u0000\"\u00020\u00012\u00020\u0001*\n\u0010\u0002\"\u00020\u00032\u00020\u0003¨\u0006\u0010"}, d2 = {"ViewIndex", "", "ViewOffset", "", "toByte", "", "Ljava/util/EnumSet;", "Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;", "nativeWrapper", "Lcom/apple/mediaservices/amskit/bindings/ViewRect;", "Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;", "Lcom/apple/mediaservices/amskit/bindings/ViewSize;", "Lcom/apple/mediaservices/amskit/webcontainers/ViewSize;", "Lcom/apple/mediaservices/amskit/bindings/ViewPoint;", "Lcom/apple/mediaservices/amskit/webcontainers/ViewPoint;", "unwrap", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ViewUnitsKt {
    public static final com.apple.mediaservices.amskit.bindings.ViewRect nativeWrapper(ViewRect viewRect) {
        kotlin.jvm.internal.l.g(viewRect, "<this>");
        com.apple.mediaservices.amskit.bindings.ViewRect viewRect2 = new com.apple.mediaservices.amskit.bindings.ViewRect();
        viewRect2.size(nativeWrapper(viewRect.getSize()));
        viewRect2.origin(nativeWrapper(viewRect.getOrigin()));
        return viewRect2;
    }

    public static final byte toByte(EnumSet<ViewRectEdges> enumSet) {
        kotlin.jvm.internal.l.g(enumSet, "<this>");
        byte value = AppleMediaServicesCore.ViewRectEdges.none.value;
        Iterator<T> it = enumSet.iterator();
        while (it.hasNext()) {
            value = (byte) (value | ((ViewRectEdges) it.next()).getValue());
        }
        return value;
    }

    public static final ViewRect unwrap(com.apple.mediaservices.amskit.bindings.ViewRect viewRect) {
        kotlin.jvm.internal.l.g(viewRect, "<this>");
        com.apple.mediaservices.amskit.bindings.ViewPoint viewPointOrigin = viewRect.origin();
        kotlin.jvm.internal.l.f(viewPointOrigin, "origin(...)");
        ViewPoint viewPointUnwrap = unwrap(viewPointOrigin);
        com.apple.mediaservices.amskit.bindings.ViewSize size = viewRect.size();
        kotlin.jvm.internal.l.f(size, "size(...)");
        return new ViewRect(viewPointUnwrap, unwrap(size));
    }

    public static final ViewSize unwrap(com.apple.mediaservices.amskit.bindings.ViewSize viewSize) {
        kotlin.jvm.internal.l.g(viewSize, "<this>");
        return new ViewSize(viewSize.width(), viewSize.height());
    }

    public static final ViewPoint unwrap(com.apple.mediaservices.amskit.bindings.ViewPoint viewPoint) {
        kotlin.jvm.internal.l.g(viewPoint, "<this>");
        return new ViewPoint(viewPoint.x(), viewPoint.y());
    }

    public static final com.apple.mediaservices.amskit.bindings.ViewSize nativeWrapper(ViewSize viewSize) {
        kotlin.jvm.internal.l.g(viewSize, "<this>");
        com.apple.mediaservices.amskit.bindings.ViewSize viewSize2 = new com.apple.mediaservices.amskit.bindings.ViewSize();
        viewSize2.width(viewSize.getWidth());
        viewSize2.height(viewSize.getHeight());
        return viewSize2;
    }

    public static final com.apple.mediaservices.amskit.bindings.ViewPoint nativeWrapper(ViewPoint viewPoint) {
        kotlin.jvm.internal.l.g(viewPoint, "<this>");
        com.apple.mediaservices.amskit.bindings.ViewPoint viewPoint2 = new com.apple.mediaservices.amskit.bindings.ViewPoint();
        viewPoint2.x(viewPoint.getX());
        viewPoint2.y(viewPoint.getY());
        return viewPoint2;
    }
}
