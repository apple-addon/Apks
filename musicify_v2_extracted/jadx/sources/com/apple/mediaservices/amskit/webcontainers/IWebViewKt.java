package com.apple.mediaservices.amskit.webcontainers;

import Nj.G;
import com.apple.mediaservices.amskit.bindings.AndroidViewUtils;
import com.apple.mediaservices.amskit.bindings.AndroidWebView;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0007\u001a\u00020\u0006*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/IWebView;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebView;", "unwrap", "(Lcom/apple/mediaservices/amskit/bindings/IWebView;)Lcom/apple/mediaservices/amskit/webcontainers/IWebView;", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/bindings/AndroidWebView;", "nativeWrapper", "(Lcom/apple/mediaservices/amskit/webcontainers/IWebView;LNj/G;)Lcom/apple/mediaservices/amskit/bindings/AndroidWebView;", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class IWebViewKt {
    public static final AndroidWebView nativeWrapper(IWebView iWebView, G scope) {
        kotlin.jvm.internal.l.g(iWebView, "<this>");
        kotlin.jvm.internal.l.g(scope, "scope");
        return new WebViewNativeWrapper(iWebView, scope);
    }

    public static final IWebView unwrap(com.apple.mediaservices.amskit.bindings.IWebView iWebView) {
        kotlin.jvm.internal.l.g(iWebView, "<this>");
        return AndroidViewUtils.INSTANCE.getInternalView(iWebView);
    }
}
