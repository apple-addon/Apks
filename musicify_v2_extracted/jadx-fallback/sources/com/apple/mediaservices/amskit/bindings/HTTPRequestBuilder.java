package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Core/URL Handling/HTTPResponse.hpp"})
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@kotlin.Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bJ\u0013\u0010\t\u001a\u00020\n2\b\b\u0001\u0010\u0002\u001a\u00020\u0003H\u0082 J\u0013\u0010\t\u001a\u00020\n2\b\b\u0001\u0010\u0002\u001a\u00020\u0007H\u0082 J\t\u0010\u000b\u001a\u00020\u0007H\u0087 J\u0013\u0010\f\u001a\u00020\n2\b\b\u0001\u0010\r\u001a\u00020\u000eH\u0087 J\u001d\u0010\u000f\u001a\u00020\n2\b\b\u0001\u0010\u0010\u001a\u00020\u00112\b\b\u0001\u0010\u0012\u001a\u00020\u0013H\u0087 J\u0013\u0010\u000f\u001a\u00020\n2\b\b\u0001\u0010\u0010\u001a\u00020\u0014H\u0087 J\u001f\u0010\u0015\u001a\u00020\n2\b\b\u0001\u0010\u0016\u001a\u00020\u00172\n\b\u0001\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0087 J\u0013\u0010\u0019\u001a\u00020\n2\b\b\u0001\u0010\r\u001a\u00020\u000eH\u0087 J\u0013\u0010\u001a\u001a\u00020\n2\b\b\u0001\u0010\u001b\u001a\u00020\u001cH\u0087 J\u0013\u0010\u001d\u001a\u00020\n2\b\b\u0001\u0010\u0002\u001a\u00020\u0003H\u0087 J\u0013\u0010\u001e\u001a\u00020\n2\b\b\u0001\u0010\u001f\u001a\u00020 H\u0087 J\u0011\u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020#H\u0087 ¨\u0006$"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/HTTPRequestBuilder;", "Lorg/bytedeco/javacpp/Pointer;", "url", "Lcom/apple/mediaservices/amskit/bindings/AMSURL;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/AMSURL;)V", "request", "Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;", "(Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;)V", "allocate", "", "buildSPtr", "withAdditionalHeaders", "headers", "Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;", "withBody", "body", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;", "encoding", "", "Lcom/apple/mediaservices/amskit/bindings/DataBuffer;", "withHeader", "name", "", "value", "withHeaders", "withMethod", "method", "", "withURL", "withURLAdditionalEncodedCharacters", "characters", "Lcom/apple/mediaservices/amskit/bindings/CharSet;", "withUseOnlyCacheData", "useOnlyCacheData", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HTTPRequestBuilder extends org.bytedeco.javacpp.Pointer {
    public HTTPRequestBuilder(com.apple.mediaservices.amskit.bindings.AMSURL r2) {
            r1 = this;
            java.lang.String r0 = "url"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.allocate(r2)
            return
    }

    public HTTPRequestBuilder(com.apple.mediaservices.amskit.bindings.HTTPRequest r2) {
            r1 = this;
            java.lang.String r0 = "request"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.allocate(r2)
            return
    }

    private final native void allocate(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.AMSURL r1);

    private final native void allocate(@org.bytedeco.javacpp.annotation.ByRef(true) com.apple.mediaservices.amskit.bindings.HTTPRequest r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"buildSPtr().value"})
    @org.bytedeco.javacpp.annotation.SharedPtr
    public final native com.apple.mediaservices.amskit.bindings.HTTPRequest buildSPtr();

    @org.bytedeco.javacpp.annotation.NoException
    public final native void withAdditionalHeaders(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap r1);

    @org.bytedeco.javacpp.annotation.NoException
    public final native void withBody(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.DataBuffer r1);

    @org.bytedeco.javacpp.annotation.NoException
    public final native void withBody(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r1, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"AMSCore::IData::Encoding"}) byte r2);

    @org.bytedeco.javacpp.annotation.NoException
    public final native void withHeader(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r2);

    @org.bytedeco.javacpp.annotation.NoException
    public final native void withHeaders(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap r1);

    @org.bytedeco.javacpp.annotation.NoException
    public final native void withMethod(@org.bytedeco.javacpp.annotation.Cast({"AMSCore::IHTTPMethod"}) int r1);

    @org.bytedeco.javacpp.annotation.NoException
    public final native void withURL(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.AMSURL r1);

    @org.bytedeco.javacpp.annotation.NoException
    public final native void withURLAdditionalEncodedCharacters(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.CharSet r1);

    @org.bytedeco.javacpp.annotation.NoException
    public final native void withUseOnlyCacheData(boolean r1);
}
