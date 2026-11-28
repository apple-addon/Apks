package com.apple.mediaservices.amskit.webcontainers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0012\u0010\u0004\u001a\u00020\u0005*\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0000\u001a\f\u0010\b\u001a\u00020\t*\u00020\nH\u0000\u001a\f\u0010\b\u001a\u00020\u000b*\u00020\fH\u0000\u001a\f\u0010\b\u001a\u00020\r*\u00020\u000eH\u0000\u001a\f\u0010\u000f\u001a\u00020\n*\u00020\tH\u0000\u001a\f\u0010\u000f\u001a\u00020\f*\u00020\u000bH\u0000\u001a\f\u0010\u000f\u001a\u00020\u000e*\u00020\rH\u0000*\n\u0010\u0000\"\u00020\u00012\u00020\u0001*\n\u0010\u0002\"\u00020\u00032\u00020\u0003¨\u0006\u0010"}, d2 = {"ViewIndex", "", "ViewOffset", "", "toByte", "", "Ljava/util/EnumSet;", "Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;", "nativeWrapper", "Lcom/apple/mediaservices/amskit/bindings/ViewRect;", "Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;", "Lcom/apple/mediaservices/amskit/bindings/ViewSize;", "Lcom/apple/mediaservices/amskit/webcontainers/ViewSize;", "Lcom/apple/mediaservices/amskit/bindings/ViewPoint;", "Lcom/apple/mediaservices/amskit/webcontainers/ViewPoint;", "unwrap", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ViewUnitsKt {
    public static final com.apple.mediaservices.amskit.bindings.ViewPoint nativeWrapper(com.apple.mediaservices.amskit.webcontainers.ViewPoint r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amskit.bindings.ViewPoint r0 = new com.apple.mediaservices.amskit.bindings.ViewPoint
            r0.<init>()
            double r1 = r3.getX()
            r0.x(r1)
            double r1 = r3.getY()
            r0.y(r1)
            return r0
    }

    public static final com.apple.mediaservices.amskit.bindings.ViewRect nativeWrapper(com.apple.mediaservices.amskit.webcontainers.ViewRect r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.bindings.ViewRect r0 = new com.apple.mediaservices.amskit.bindings.ViewRect
            r0.<init>()
            com.apple.mediaservices.amskit.webcontainers.ViewSize r1 = r2.getSize()
            com.apple.mediaservices.amskit.bindings.ViewSize r1 = nativeWrapper(r1)
            r0.size(r1)
            com.apple.mediaservices.amskit.webcontainers.ViewPoint r2 = r2.getOrigin()
            com.apple.mediaservices.amskit.bindings.ViewPoint r2 = nativeWrapper(r2)
            r0.origin(r2)
            return r0
    }

    public static final com.apple.mediaservices.amskit.bindings.ViewSize nativeWrapper(com.apple.mediaservices.amskit.webcontainers.ViewSize r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amskit.bindings.ViewSize r0 = new com.apple.mediaservices.amskit.bindings.ViewSize
            r0.<init>()
            double r1 = r3.getWidth()
            r0.width(r1)
            double r1 = r3.getHeight()
            r0.height(r1)
            return r0
    }

    public static final byte toByte(java.util.EnumSet<com.apple.mediaservices.amskit.webcontainers.ViewRectEdges> r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewRectEdges r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewRectEdges.none
            byte r0 = r0.value
            java.util.Iterator r2 = r2.iterator()
        Ld:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L20
            java.lang.Object r1 = r2.next()
            com.apple.mediaservices.amskit.webcontainers.ViewRectEdges r1 = (com.apple.mediaservices.amskit.webcontainers.ViewRectEdges) r1
            byte r1 = r1.getValue$AMSKit_fullRelease()
            r0 = r0 | r1
            byte r0 = (byte) r0
            goto Ld
        L20:
            return r0
    }

    public static final com.apple.mediaservices.amskit.webcontainers.ViewPoint unwrap(com.apple.mediaservices.amskit.bindings.ViewPoint r5) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.mediaservices.amskit.webcontainers.ViewPoint r0 = new com.apple.mediaservices.amskit.webcontainers.ViewPoint
            double r1 = r5.x()
            double r3 = r5.y()
            r0.<init>(r1, r3)
            return r0
    }

    public static final com.apple.mediaservices.amskit.webcontainers.ViewRect unwrap(com.apple.mediaservices.amskit.bindings.ViewRect r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amskit.webcontainers.ViewRect r0 = new com.apple.mediaservices.amskit.webcontainers.ViewRect
            com.apple.mediaservices.amskit.bindings.ViewPoint r1 = r3.origin()
            java.lang.String r2 = "origin(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            com.apple.mediaservices.amskit.webcontainers.ViewPoint r1 = unwrap(r1)
            com.apple.mediaservices.amskit.bindings.ViewSize r3 = r3.size()
            java.lang.String r2 = "size(...)"
            kotlin.jvm.internal.l.f(r3, r2)
            com.apple.mediaservices.amskit.webcontainers.ViewSize r3 = unwrap(r3)
            r0.<init>(r1, r3)
            return r0
    }

    public static final com.apple.mediaservices.amskit.webcontainers.ViewSize unwrap(com.apple.mediaservices.amskit.bindings.ViewSize r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            double r0 = r4.height()
            double r2 = r4.width()
            com.apple.mediaservices.amskit.webcontainers.ViewSize r4 = new com.apple.mediaservices.amskit.webcontainers.ViewSize
            r4.<init>(r2, r0)
            return r4
    }
}
