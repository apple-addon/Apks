package com.apple.mediaservices.amskit.bindings;

import kotlin.Metadata;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Core/URL Handling/Request Encoding/EncodeHTTPRequestTask.hpp"})
@Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001:\u0002\u000e\u000fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\tH\u0087 J\u0013\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\rH\u0087 ¨\u0006\u0010"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings;", "", "<init>", "()V", "perform", "Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestResultTask;", "session", "Lcom/apple/mediaservices/amskit/bindings/Session;", "options", "Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Options;", "setAccountToNull", "", "builder", "Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;", "Result", "Options", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class EncodeHttpRequestBindings {
    public static final EncodeHttpRequestBindings INSTANCE = new EncodeHttpRequestBindings();

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("AMSCore::EncodeHTTPRequestTask")
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Options;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Options extends Pointer {
    }

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("AMSCore::EncodeHTTPRequestTask")
    @Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0087 J\t\u0010\u0006\u001a\u00020\u0007H\u0087 J\t\u0010\b\u001a\u00020\tH\u0087 J\t\u0010\n\u001a\u00020\u000bH\u0087 J\t\u0010\f\u001a\u00020\u0007H\u0087 ¨\u0006\r"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Result;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "getURL", "", "getMethod", "", "getHeaders", "Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;", "getBody", "Lorg/bytedeco/javacpp/BytePointer;", "getBodySize", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Result extends Pointer {
        @Cast({"signed char *"})
        @Name({"getRequest()->getBody().data"})
        public final native BytePointer getBody();

        @Name({"getRequest()->getBody().size"})
        public final native int getBodySize();

        @ByRef
        @Const
        @Name({"getRequest()->getHeaders"})
        public final native IHTTPHeaderMap getHeaders();

        @Cast({"int"})
        @Name({"getRequest()->getMethod"})
        public final native int getMethod();

        @Name({"getRequest()->getURL().getStringRepresentation"})
        @StdString
        public final native String getURL();
    }

    private EncodeHttpRequestBindings() {
    }

    @Namespace("AMSCore")
    public static final native void setAccountToNull(@ByRef EncodeHTTPRequestTaskOptionsBuilder builder);

    @ByVal
    @Namespace("AMSCore::EncodeHTTPRequestTask")
    public final native EncodeHttpRequestResultTask perform(@ByVal Session session, @ByRef(true) Options options);
}
