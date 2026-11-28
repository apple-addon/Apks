package com.apple.mediaservices.amskit.webcontainers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u0002\u001a\f\u0010\u0000\u001a\u00020\u0004*\u00020\u0005H\u0000\u001a\f\u0010\u0006\u001a\u00020\u0007*\u00020\u0004H\u0000¨\u0006\b"}, d2 = {"unwrap", "", "Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItem;", "Lcom/apple/mediaservices/amskit/bindings/IBarButtonItemVector;", "Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;", "Lcom/apple/mediaservices/amskit/bindings/INavigationBar;", "nativeWrapper", "Lcom/apple/mediaservices/amskit/bindings/AndroidNavigationBar;", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class INavigationBarKt {
    public static final /* synthetic */ java.util.List access$unwrap(com.apple.mediaservices.amskit.bindings.IBarButtonItemVector r0) {
            java.util.List r0 = unwrap(r0)
            return r0
    }

    public static final com.apple.mediaservices.amskit.bindings.AndroidNavigationBar nativeWrapper(com.apple.mediaservices.amskit.webcontainers.INavigationBar r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.mediaservices.amskit.webcontainers.INavigationBarWrapper r0 = new com.apple.mediaservices.amskit.webcontainers.INavigationBarWrapper
            r0.<init>(r1)
            return r0
    }

    public static final com.apple.mediaservices.amskit.webcontainers.INavigationBar unwrap(com.apple.mediaservices.amskit.bindings.INavigationBar r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.mediaservices.amskit.bindings.AndroidViewUtils$Companion r0 = com.apple.mediaservices.amskit.bindings.AndroidViewUtils.Companion
            com.apple.mediaservices.amskit.webcontainers.INavigationBar r1 = r0.getInternalView(r1)
            return r1
    }

    private static final java.util.List<com.apple.mediaservices.amskit.webcontainers.IBarButtonItem> unwrap(com.apple.mediaservices.amskit.bindings.IBarButtonItemVector r4) {
            long r0 = r4.size()
            ui.i r0 = p425ui.j.o(r0)
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = p042bi.p.A(r0, r2)
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
        L17:
            r2 = r0
            ui.h r2 = (p425ui.h) r2
            boolean r2 = r2.f76989c
            if (r2 == 0) goto L36
            r2 = r0
            bi.E r2 = (p042bi.E) r2
            long r2 = r2.a()
            com.apple.mediaservices.amskit.bindings.IBarButtonItem r2 = r4.get(r2)
            java.lang.String r3 = "get(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            com.apple.mediaservices.amskit.webcontainers.IBarButtonItem r2 = com.apple.mediaservices.amskit.webcontainers.IBarButtonItemKt.unwrap(r2)
            r1.add(r2)
            goto L17
        L36:
            return r1
    }
}
