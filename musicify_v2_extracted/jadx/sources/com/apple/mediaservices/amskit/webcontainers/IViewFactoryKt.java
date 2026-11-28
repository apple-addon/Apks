package com.apple.mediaservices.amskit.webcontainers;

import Nj.G;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bindings.AndroidViewFactory;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/bindings/AndroidViewFactory;", "nativeWrapper", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;)Lcom/apple/mediaservices/amskit/bindings/AndroidViewFactory;", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class IViewFactoryKt {
    public static final AndroidViewFactory nativeWrapper(IViewFactory iViewFactory, AMSKit amsKit, G scope) {
        kotlin.jvm.internal.l.g(iViewFactory, "<this>");
        kotlin.jvm.internal.l.g(amsKit, "amsKit");
        kotlin.jvm.internal.l.g(scope, "scope");
        return new ViewFactoryWrapper(amsKit, scope, iViewFactory);
    }
}
