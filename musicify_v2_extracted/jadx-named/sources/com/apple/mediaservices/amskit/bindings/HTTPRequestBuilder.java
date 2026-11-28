package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.datastorage.AMSAnyImpl;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoException;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Core/URL Handling/HTTPResponse.hpp"})
@Namespace("AMSCore")
@Metadata(m26486d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bJ\u0013\u0010\t\u001a\u00020\n2\b\b\u0001\u0010\u0002\u001a\u00020\u0003H\u0082 J\u0013\u0010\t\u001a\u00020\n2\b\b\u0001\u0010\u0002\u001a\u00020\u0007H\u0082 J\t\u0010\u000b\u001a\u00020\u0007H\u0087 J\u0013\u0010\f\u001a\u00020\n2\b\b\u0001\u0010\r\u001a\u00020\u000eH\u0087 J\u001d\u0010\u000f\u001a\u00020\n2\b\b\u0001\u0010\u0010\u001a\u00020\u00112\b\b\u0001\u0010\u0012\u001a\u00020\u0013H\u0087 J\u0013\u0010\u000f\u001a\u00020\n2\b\b\u0001\u0010\u0010\u001a\u00020\u0014H\u0087 J\u001f\u0010\u0015\u001a\u00020\n2\b\b\u0001\u0010\u0016\u001a\u00020\u00172\n\b\u0001\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0087 J\u0013\u0010\u0019\u001a\u00020\n2\b\b\u0001\u0010\r\u001a\u00020\u000eH\u0087 J\u0013\u0010\u001a\u001a\u00020\n2\b\b\u0001\u0010\u001b\u001a\u00020\u001cH\u0087 J\u0013\u0010\u001d\u001a\u00020\n2\b\b\u0001\u0010\u0002\u001a\u00020\u0003H\u0087 J\u0013\u0010\u001e\u001a\u00020\n2\b\b\u0001\u0010\u001f\u001a\u00020 H\u0087 J\u0011\u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020#H\u0087 ¨\u0006$"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/HTTPRequestBuilder;", "Lorg/bytedeco/javacpp/Pointer;", "url", "Lcom/apple/mediaservices/amskit/bindings/AMSURL;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/AMSURL;)V", "request", "Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;", "(Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;)V", "allocate", "", "buildSPtr", "withAdditionalHeaders", "headers", "Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;", "withBody", TtmlNode.TAG_BODY, "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;", "encoding", "", "Lcom/apple/mediaservices/amskit/bindings/DataBuffer;", "withHeader", "name", "", "value", "withHeaders", "withMethod", "method", "", "withURL", "withURLAdditionalEncodedCharacters", "characters", "Lcom/apple/mediaservices/amskit/bindings/CharSet;", "withUseOnlyCacheData", "useOnlyCacheData", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class HTTPRequestBuilder extends Pointer {
    public HTTPRequestBuilder(AMSURL url) {
        C19981l.m26525g(url, "url");
        allocate(url);
    }

    private final native void allocate(@ByVal AMSURL url);

    private final native void allocate(@ByRef(true) HTTPRequest url);

    @ByVal
    @Name({"buildSPtr().value"})
    @SharedPtr
    public final native HTTPRequest buildSPtr();

    @NoException
    public final native void withAdditionalHeaders(@ByRef @Const IHTTPHeaderMap headers);

    @NoException
    public final native void withBody(@ByVal DataBuffer body);

    @NoException
    public final native void withBody(@ByRef @Const AMSAnyImpl body, @ByVal @Cast({"AMSCore::IData::Encoding"}) byte encoding);

    @NoException
    public final native void withHeader(@ByVal @StdString String name, @ByVal @OptionalStringAdapter String value);

    @NoException
    public final native void withHeaders(@ByVal IHTTPHeaderMap headers);

    @NoException
    public final native void withMethod(@Cast({"AMSCore::IHTTPMethod"}) int method);

    @NoException
    public final native void withURL(@ByVal AMSURL url);

    @NoException
    public final native void withURLAdditionalEncodedCharacters(@ByVal CharSet characters);

    @NoException
    public final native void withUseOnlyCacheData(boolean useOnlyCacheData);

    public HTTPRequestBuilder(HTTPRequest request) {
        C19981l.m26525g(request, "request");
        allocate(request);
    }
}
