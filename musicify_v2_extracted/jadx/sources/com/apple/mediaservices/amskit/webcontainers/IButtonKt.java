package com.apple.mediaservices.amskit.webcontainers;

import com.apple.mediaservices.amskit.bindings.AndroidButton;
import com.apple.mediaservices.amskit.bindings.AndroidViewUtils;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0002*\u00020\u0004H\u0000¨\u0006\u0005"}, d2 = {"nativeWrapper", "Lcom/apple/mediaservices/amskit/bindings/AndroidButton;", "Lcom/apple/mediaservices/amskit/webcontainers/IButton;", "unwrap", "Lcom/apple/mediaservices/amskit/bindings/IButton;", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class IButtonKt {
    public static final AndroidButton nativeWrapper(IButton iButton) {
        kotlin.jvm.internal.l.g(iButton, "<this>");
        return new IButtonWrapper(iButton);
    }

    public static final IButton unwrap(com.apple.mediaservices.amskit.bindings.IButton iButton) {
        kotlin.jvm.internal.l.g(iButton, "<this>");
        IView internalView = AndroidViewUtils.INSTANCE.getInternalView(iButton);
        kotlin.jvm.internal.l.e(internalView, "null cannot be cast to non-null type com.apple.mediaservices.amskit.webcontainers.IButton");
        return (IButton) internalView;
    }
}
