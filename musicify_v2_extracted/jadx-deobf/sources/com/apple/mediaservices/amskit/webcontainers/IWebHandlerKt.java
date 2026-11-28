package com.apple.mediaservices.amskit.webcontainers;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler;", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/bindings/IWebHandler;", "nativeWrapper", "(Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler;LNj/G;)Lcom/apple/mediaservices/amskit/bindings/IWebHandler;", "AMSKit_fullRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class IWebHandlerKt {
    public static final com.apple.mediaservices.amskit.bindings.IWebHandler nativeWrapper(IWebHandler iWebHandler, InterfaceC4052G scope) {
        C19981l.m26525g(iWebHandler, "<this>");
        C19981l.m26525g(scope, "scope");
        return new WebHandlerWrapper(scope, iWebHandler);
    }
}
