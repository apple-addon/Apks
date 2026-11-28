package com.apple.mediaservices.amskit.webcontainers;

import com.apple.mediaservices.amskit.bindings.AndroidViewUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0002*\u00020\u0001H\u0000¨\u0006\u0004"}, m26487d2 = {"nativeWrapper", "Lcom/apple/mediaservices/amskit/bindings/IViewColor;", "Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;", "unwrap", "AMSKit_fullRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class IViewColorKt {
    public static final com.apple.mediaservices.amskit.bindings.IViewColor nativeWrapper(IViewColor iViewColor) {
        C19981l.m26525g(iViewColor, "<this>");
        return new IViewColorWrapper(iViewColor);
    }

    public static final IViewColor unwrap(com.apple.mediaservices.amskit.bindings.IViewColor iViewColor) {
        C19981l.m26525g(iViewColor, "<this>");
        return AndroidViewUtils.INSTANCE.getInternalView(iViewColor);
    }
}
