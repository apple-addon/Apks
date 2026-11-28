package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Core/URL Handling/HTTPResponse.hpp"})
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0087 J\t\u0010\u0006\u001a\u00020\u0007H\u0087 J\t\u0010\b\u001a\u00020\tH\u0087 J\t\u0010\n\u001a\u00020\u000bH\u0087 J\t\u0010\f\u001a\u00020\rH\u0087 ¨\u0006\u000e"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "getURL", "Lcom/apple/mediaservices/amskit/bindings/AMSURL;", "getBody", "Lcom/apple/mediaservices/amskit/bindings/DataBufferView;", "getHeaders", "Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;", "getMethod", "", "getUseOnlyCacheData", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HTTPRequest extends org.bytedeco.javacpp.Pointer {
    public HTTPRequest() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.ByVal
    public final native com.apple.mediaservices.amskit.bindings.DataBufferView getBody();

    @org.bytedeco.javacpp.annotation.ByVal
    public final native com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap getHeaders();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Cast({"int"})
    public final native int getMethod();

    @org.bytedeco.javacpp.annotation.ByVal
    public final native com.apple.mediaservices.amskit.bindings.AMSURL getURL();

    @org.bytedeco.javacpp.annotation.ByVal
    public final native boolean getUseOnlyCacheData();
}
