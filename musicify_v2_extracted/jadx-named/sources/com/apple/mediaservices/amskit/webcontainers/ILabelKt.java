package com.apple.mediaservices.amskit.webcontainers;

import com.apple.mediaservices.amskit.bindings.AndroidLabel;
import com.apple.mediaservices.amskit.bindings.AndroidViewUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0002*\u00020\u0004H\u0000¨\u0006\u0005"}, m26487d2 = {"nativeWrapper", "Lcom/apple/mediaservices/amskit/bindings/AndroidLabel;", "Lcom/apple/mediaservices/amskit/webcontainers/ILabel;", "unwrap", "Lcom/apple/mediaservices/amskit/bindings/ILabel;", "AMSKit_fullRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ILabelKt {
    public static final AndroidLabel nativeWrapper(ILabel iLabel) {
        C19981l.m26525g(iLabel, "<this>");
        return new ILabelWrapper(iLabel);
    }

    public static final ILabel unwrap(com.apple.mediaservices.amskit.bindings.ILabel iLabel) {
        C19981l.m26525g(iLabel, "<this>");
        IView internalView = AndroidViewUtils.INSTANCE.getInternalView(iLabel);
        C19981l.m26523e(internalView, "null cannot be cast to non-null type com.apple.mediaservices.amskit.webcontainers.ILabel");
        return (ILabel) internalView;
    }
}
