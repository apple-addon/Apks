package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Core/URL Handling/HTTPResponse.hpp"})
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0011\b\u0012\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\t\u0010\u0005\u001a\u00020\u0006H\u0087 J\t\u0010\u0007\u001a\u00020\bH\u0087 J\t\u0010\t\u001a\u00020\nH\u0087 J\t\u0010\u000b\u001a\u00020\fH\u0087 J\t\u0010\r\u001a\u00020\u000eH\u0087 J\t\u0010\u000f\u001a\u00020\u000eH\u0087 J\t\u0010\u0010\u001a\u00020\u000eH\u0087 J\t\u0010\u0011\u001a\u00020\u000eH\u0087 J\t\u0010\u0012\u001a\u00020\u0013H\u0087 J\t\u0010\u0014\u001a\u00020\u0015H\u0087 J\t\u0010\u0016\u001a\u00020\u0017H\u0087 ¨\u0006\u0019"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;", "Lorg/bytedeco/javacpp/Pointer;", "pointer", "<init>", "(Lorg/bytedeco/javacpp/Pointer;)V", "getBody", "Lcom/apple/mediaservices/amskit/bindings/DataBufferView;", "getHeaders", "Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;", "getStatusCode", "", "getURL", "", "getIsStatusCodeRedirect", "", "getIsStatusCodeSuccessful", "getIsStatusCodeClientError", "getIsStatusCodeServerError", "getDecodedBody", "Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSAnyImpl;", "getDecodedObject", "Lcom/apple/mediaservices/amskit/bindings/ExpectedAnyMapReferenceWrapper;", "getMetrics", "Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HTTPResponse extends org.bytedeco.javacpp.Pointer {
    public static final com.apple.mediaservices.amskit.bindings.HTTPResponse.Companion Companion = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\n\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\rH\u0087 J\u0006\u0010\u000e\u001a\u00020\u0005¨\u0006\u000f"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/HTTPResponse$Companion;", "", "<init>", "()V", "make", "Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;", "url", "Lcom/apple/mediaservices/amskit/bindings/AMSURL;", "statusCode", "", "headerMap", "Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;", "body", "Lcom/apple/mediaservices/amskit/bindings/DataBuffer;", "nullType", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.Name({"::std::make_shared<AMSCore::HTTPResponse>"})
        @org.bytedeco.javacpp.annotation.Namespace("")
        @org.bytedeco.javacpp.annotation.SharedPtr
        public final com.apple.mediaservices.amskit.bindings.HTTPResponse make(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.AMSURL r1, @org.bytedeco.javacpp.annotation.Cast({"AMSCore::HTTPResponse::StatusCode"}) short r2, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap r3, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.DataBuffer r4) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.HTTPResponse r0 = com.apple.mediaservices.amskit.bindings.HTTPResponse.make(r1, r2, r3, r4)
                return r0
        }

        public final com.apple.mediaservices.amskit.bindings.HTTPResponse nullType() {
                r2 = this;
                com.apple.mediaservices.amskit.bindings.HTTPResponse r2 = new com.apple.mediaservices.amskit.bindings.HTTPResponse
                org.bytedeco.javacpp.Pointer r0 = new org.bytedeco.javacpp.Pointer
                r0.<init>()
                r1 = 0
                r2.<init>(r0, r1)
                return r2
        }
    }

    static {
            com.apple.mediaservices.amskit.bindings.HTTPResponse$Companion r0 = new com.apple.mediaservices.amskit.bindings.HTTPResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.bindings.HTTPResponse.Companion = r0
            return
    }

    private HTTPResponse(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public /* synthetic */ HTTPResponse(org.bytedeco.javacpp.Pointer r1, kotlin.jvm.internal.C5263g r2) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    @org.bytedeco.javacpp.annotation.Name({"::std::make_shared<AMSCore::HTTPResponse>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    @org.bytedeco.javacpp.annotation.SharedPtr
    public static final native com.apple.mediaservices.amskit.bindings.HTTPResponse make(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.AMSURL r0, @org.bytedeco.javacpp.annotation.Cast({"AMSCore::HTTPResponse::StatusCode"}) short r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap r2, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.DataBuffer r3);

    @org.bytedeco.javacpp.annotation.ByVal
    public final native com.apple.mediaservices.amskit.bindings.DataBufferView getBody();

    @org.bytedeco.javacpp.annotation.ByVal
    public final native com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyImpl getDecodedBody();

    @org.bytedeco.javacpp.annotation.ByVal
    public final native com.apple.mediaservices.amskit.bindings.ExpectedAnyMapReferenceWrapper getDecodedObject();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Const
    public final native com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap getHeaders();

    @org.bytedeco.javacpp.annotation.ByVal
    public final native boolean getIsStatusCodeClientError();

    @org.bytedeco.javacpp.annotation.ByVal
    public final native boolean getIsStatusCodeRedirect();

    @org.bytedeco.javacpp.annotation.ByVal
    public final native boolean getIsStatusCodeServerError();

    @org.bytedeco.javacpp.annotation.ByVal
    public final native boolean getIsStatusCodeSuccessful();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Const
    public final native com.apple.mediaservices.amskit.bindings.HTTPTransactionMetrics getMetrics();

    @org.bytedeco.javacpp.annotation.ByVal
    public final native int getStatusCode();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"getURL().getStringRepresentation"})
    @org.bytedeco.javacpp.annotation.StdString
    public final native java.lang.String getURL();
}
