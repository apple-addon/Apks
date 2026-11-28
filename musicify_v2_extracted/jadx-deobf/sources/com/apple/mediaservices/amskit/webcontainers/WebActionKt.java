package com.apple.mediaservices.amskit.webcontainers;

import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bindings.webcontainers.AndroidWebAction;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a3\u0010\n\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;", "jsObject", "Lcom/apple/mediaservices/amskit/bindings/WebClientContext;", "context", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;", "nativeWrapper", "(Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;Lcom/apple/mediaservices/amskit/bindings/WebClientContext;LNj/G;Lcom/apple/mediaservices/amskit/AMSKit;)Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;", "AMSKit_fullRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class WebActionKt {
    public static final AndroidWebAction nativeWrapper(IWebAction iWebAction, AMSAnyMapImpl jsObject, com.apple.mediaservices.amskit.bindings.WebClientContext context, InterfaceC4052G scope, AMSKit amsKit) {
        C19981l.m26525g(iWebAction, "<this>");
        C19981l.m26525g(jsObject, "jsObject");
        C19981l.m26525g(context, "context");
        C19981l.m26525g(scope, "scope");
        C19981l.m26525g(amsKit, "amsKit");
        return new AndroidWebActionImpl(jsObject, context, scope, amsKit, iWebAction);
    }
}
