package com.apple.mediaservices.amskit.bindings;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, m26487d2 = {"wrap", "Lcom/apple/mediaservices/amskit/network/HTTPRequest;", "Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;", "AMSKit_fullRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class HTTPRequestKt {
    public static final com.apple.mediaservices.amskit.network.HTTPRequest wrap(HTTPRequest hTTPRequest) {
        C19981l.m26525g(hTTPRequest, "<this>");
        return new com.apple.mediaservices.amskit.network.HTTPRequest(hTTPRequest);
    }
}
