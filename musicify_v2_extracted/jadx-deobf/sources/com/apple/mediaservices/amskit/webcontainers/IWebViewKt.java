package com.apple.mediaservices.amskit.webcontainers;

import com.apple.mediaservices.amskit.bindings.AndroidViewUtils;
import com.apple.mediaservices.amskit.bindings.AndroidWebView;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0007\u001a\u00020\u0006*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/IWebView;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebView;", "unwrap", "(Lcom/apple/mediaservices/amskit/bindings/IWebView;)Lcom/apple/mediaservices/amskit/webcontainers/IWebView;", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/bindings/AndroidWebView;", "nativeWrapper", "(Lcom/apple/mediaservices/amskit/webcontainers/IWebView;LNj/G;)Lcom/apple/mediaservices/amskit/bindings/AndroidWebView;", "AMSKit_fullRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class IWebViewKt {
    public static final AndroidWebView nativeWrapper(IWebView iWebView, InterfaceC4052G scope) {
        C19981l.m26525g(iWebView, "<this>");
        C19981l.m26525g(scope, "scope");
        return new WebViewNativeWrapper(iWebView, scope);
    }

    public static final IWebView unwrap(com.apple.mediaservices.amskit.bindings.IWebView iWebView) {
        C19981l.m26525g(iWebView, "<this>");
        return AndroidViewUtils.INSTANCE.getInternalView(iWebView);
    }
}
