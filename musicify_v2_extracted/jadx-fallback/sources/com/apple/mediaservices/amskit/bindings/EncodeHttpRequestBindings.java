package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Core/URL Handling/Request Encoding/EncodeHTTPRequestTask.hpp"})
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001:\u0002\u000e\u000fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\tH\u0087 J\u0013\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\rH\u0087 ¨\u0006\u0010"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings;", "", "<init>", "()V", "perform", "Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestResultTask;", "session", "Lcom/apple/mediaservices/amskit/bindings/Session;", "options", "Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Options;", "setAccountToNull", "", "builder", "Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;", "Result", "Options", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EncodeHttpRequestBindings {
    public static final com.apple.mediaservices.amskit.bindings.EncodeHttpRequestBindings INSTANCE = null;

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::EncodeHTTPRequestTask")
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Options;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Options extends org.bytedeco.javacpp.Pointer {
        public Options() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::EncodeHTTPRequestTask")
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0087 J\t\u0010\u0006\u001a\u00020\u0007H\u0087 J\t\u0010\b\u001a\u00020\tH\u0087 J\t\u0010\n\u001a\u00020\u000bH\u0087 J\t\u0010\f\u001a\u00020\u0007H\u0087 ¨\u0006\r"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Result;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "getURL", "", "getMethod", "", "getHeaders", "Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;", "getBody", "Lorg/bytedeco/javacpp/BytePointer;", "getBodySize", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Result extends org.bytedeco.javacpp.Pointer {
        public Result() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.Cast({"signed char *"})
        @org.bytedeco.javacpp.annotation.Name({"getRequest()->getBody().data"})
        public final native org.bytedeco.javacpp.BytePointer getBody();

        @org.bytedeco.javacpp.annotation.Name({"getRequest()->getBody().size"})
        public final native int getBodySize();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Const
        @org.bytedeco.javacpp.annotation.Name({"getRequest()->getHeaders"})
        public final native com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap getHeaders();

        @org.bytedeco.javacpp.annotation.Cast({"int"})
        @org.bytedeco.javacpp.annotation.Name({"getRequest()->getMethod"})
        public final native int getMethod();

        @org.bytedeco.javacpp.annotation.Name({"getRequest()->getURL().getStringRepresentation"})
        @org.bytedeco.javacpp.annotation.StdString
        public final native java.lang.String getURL();
    }

    static {
            com.apple.mediaservices.amskit.bindings.EncodeHttpRequestBindings r0 = new com.apple.mediaservices.amskit.bindings.EncodeHttpRequestBindings
            r0.<init>()
            com.apple.mediaservices.amskit.bindings.EncodeHttpRequestBindings.INSTANCE = r0
            return
    }

    private EncodeHttpRequestBindings() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static final native void setAccountToNull(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder r0);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::EncodeHTTPRequestTask")
    public final native com.apple.mediaservices.amskit.bindings.EncodeHttpRequestResultTask perform(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Session r1, @org.bytedeco.javacpp.annotation.ByRef(true) com.apple.mediaservices.amskit.bindings.EncodeHttpRequestBindings.Options r2);
}
