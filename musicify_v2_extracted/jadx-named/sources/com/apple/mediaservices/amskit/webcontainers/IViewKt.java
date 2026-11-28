package com.apple.mediaservices.amskit.webcontainers;

import com.apple.mediaservices.amskit.bindings.AndroidView;
import com.apple.mediaservices.amskit.bindings.AndroidViewUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0002*\u00020\u0004H\u0000¨\u0006\u0005"}, m26487d2 = {"viewNativeWrapper", "Lcom/apple/mediaservices/amskit/bindings/AndroidView;", "Lcom/apple/mediaservices/amskit/webcontainers/IView;", "unwrap", "Lcom/apple/mediaservices/amskit/bindings/IView;", "AMSKit_fullRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class IViewKt {
    public static final IView unwrap(com.apple.mediaservices.amskit.bindings.IView iView) {
        C19981l.m26525g(iView, "<this>");
        return AndroidViewUtils.INSTANCE.getInternalView(iView);
    }

    public static final AndroidView viewNativeWrapper(IView iView) {
        C19981l.m26525g(iView, "<this>");
        return new ViewAdaptor(iView);
    }
}
