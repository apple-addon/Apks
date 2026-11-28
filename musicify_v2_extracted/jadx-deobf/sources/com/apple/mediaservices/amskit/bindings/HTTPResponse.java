package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.AMSException;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Core/URL Handling/HTTPResponse.hpp"})
@Namespace("AMSCore")
@Metadata(m26486d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0011\b\u0012\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\t\u0010\u0005\u001a\u00020\u0006H\u0087 J\t\u0010\u0007\u001a\u00020\bH\u0087 J\t\u0010\t\u001a\u00020\nH\u0087 J\t\u0010\u000b\u001a\u00020\fH\u0087 J\t\u0010\r\u001a\u00020\u000eH\u0087 J\t\u0010\u000f\u001a\u00020\u000eH\u0087 J\t\u0010\u0010\u001a\u00020\u000eH\u0087 J\t\u0010\u0011\u001a\u00020\u000eH\u0087 J\t\u0010\u0012\u001a\u00020\u0013H\u0087 J\t\u0010\u0014\u001a\u00020\u0015H\u0087 J\t\u0010\u0016\u001a\u00020\u0017H\u0087 ¨\u0006\u0019"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;", "Lorg/bytedeco/javacpp/Pointer;", "pointer", "<init>", "(Lorg/bytedeco/javacpp/Pointer;)V", "getBody", "Lcom/apple/mediaservices/amskit/bindings/DataBufferView;", "getHeaders", "Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;", "getStatusCode", "", "getURL", "", "getIsStatusCodeRedirect", "", "getIsStatusCodeSuccessful", "getIsStatusCodeClientError", "getIsStatusCodeServerError", "getDecodedBody", "Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSAnyImpl;", "getDecodedObject", "Lcom/apple/mediaservices/amskit/bindings/ExpectedAnyMapReferenceWrapper;", "getMetrics", "Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class HTTPResponse extends Pointer {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\n\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\rH\u0087 J\u0006\u0010\u000e\u001a\u00020\u0005¨\u0006\u000f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/HTTPResponse$Companion;", "", "<init>", "()V", "make", "Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;", "url", "Lcom/apple/mediaservices/amskit/bindings/AMSURL;", AMSException.ErrorStatusCode, "", "headerMap", "Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;", TtmlNode.TAG_BODY, "Lcom/apple/mediaservices/amskit/bindings/DataBuffer;", "nullType", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        @Name({"::std::make_shared<AMSCore::HTTPResponse>"})
        @Namespace("")
        @SharedPtr
        public final HTTPResponse make(@ByVal AMSURL url, @Cast({"AMSCore::HTTPResponse::StatusCode"}) short statusCode, @ByVal IHTTPHeaderMap headerMap, @ByVal DataBuffer body) {
            return HTTPResponse.make(url, statusCode, headerMap, body);
        }

        public final HTTPResponse nullType() {
            return new HTTPResponse(new Pointer(), null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ HTTPResponse(Pointer pointer, C19976g c19976g) {
        this(pointer);
    }

    @Name({"::std::make_shared<AMSCore::HTTPResponse>"})
    @Namespace("")
    @SharedPtr
    public static final native HTTPResponse make(@ByVal AMSURL amsurl, @Cast({"AMSCore::HTTPResponse::StatusCode"}) short s10, @ByVal IHTTPHeaderMap iHTTPHeaderMap, @ByVal DataBuffer dataBuffer);

    @ByVal
    public final native DataBufferView getBody();

    @ByVal
    public final native ExpectedAMSAnyImpl getDecodedBody();

    @ByVal
    public final native ExpectedAnyMapReferenceWrapper getDecodedObject();

    @ByRef
    @Const
    public final native IHTTPHeaderMap getHeaders();

    @ByVal
    public final native boolean getIsStatusCodeClientError();

    @ByVal
    public final native boolean getIsStatusCodeRedirect();

    @ByVal
    public final native boolean getIsStatusCodeServerError();

    @ByVal
    public final native boolean getIsStatusCodeSuccessful();

    @ByRef
    @Const
    public final native HTTPTransactionMetrics getMetrics();

    @ByVal
    public final native int getStatusCode();

    @ByVal
    @Name({"getURL().getStringRepresentation"})
    @StdString
    public final native String getURL();

    private HTTPResponse(Pointer pointer) {
        super(pointer);
    }
}
