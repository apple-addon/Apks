package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Android/library/src/main/cpp/AndroidHTTPProvider.hpp"})
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b!\u0018\u00002\u00020\u0001:\u0002\r\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0083 J\t\u0010\u0006\u001a\u00020\u0005H\u0083 J\u001c\u0010\u0007\u001a\u00020\u00052\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000bH%J\b\u0010\f\u001a\u00020\u0005H$¨\u0006\u000f"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "allocate", "", "init", "submitRequest", "httpResponse", "Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$HTTPRequest;", "callback", "Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$Callback;", "shutdown", "Callback", "HTTPRequest", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class IAndroidHTTPProvider extends org.bytedeco.javacpp.Pointer {

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\b\u0004\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0087 J\u0013\u0010\b\u001a\u00020\u00052\b\b\u0001\u0010\t\u001a\u00020\nH\u0087 ¨\u0006\u000b"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$Callback;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "complete", "", "response", "Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$Response;", "completeExceptionally", "throwable", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Callback extends org.bytedeco.javacpp.Pointer {
        private Callback() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.Raw(withEnv = true)
        public final native void complete(@org.bytedeco.javacpp.annotation.Cast({"jobject"}) com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.Response r1);

        @org.bytedeco.javacpp.annotation.Raw(withEnv = true)
        public final native void completeExceptionally(@org.bytedeco.javacpp.annotation.Cast({"jthrowable"}) java.lang.Throwable r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\b\u0004\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0087 J\t\u0010\u0006\u001a\u00020\u0007H\u0087 J\t\u0010\b\u001a\u00020\u0007H\u0087 J\t\u0010\t\u001a\u00020\nH\u0087 J\t\u0010\u000b\u001a\u00020\fH\u0087 ¨\u0006\r"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$HTTPRequest;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "urlString", "", "method", "", "headers", "body", "", "msTimeout", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class HTTPRequest extends org.bytedeco.javacpp.Pointer {
        private HTTPRequest() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.MemberGetter
        @org.bytedeco.javacpp.annotation.Raw
        public final native byte[] body();

        @org.bytedeco.javacpp.annotation.MemberGetter
        @org.bytedeco.javacpp.annotation.Raw
        public final native java.lang.Object headers();

        @org.bytedeco.javacpp.annotation.MemberGetter
        public final native java.lang.Object method();

        @org.bytedeco.javacpp.annotation.MemberGetter
        public final native int msTimeout();

        @org.bytedeco.javacpp.annotation.MemberGetter
        @org.bytedeco.javacpp.annotation.Raw
        public final native java.lang.String urlString();
    }

    public IAndroidHTTPProvider() {
            r0 = this;
            r0.<init>()
            r0.allocate()
            r0.init()
            return
    }

    @org.bytedeco.javacpp.annotation.Name({"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aIAndroidHTTPProvider>"})
    @org.bytedeco.javacpp.annotation.SharedPtr
    private final native void allocate();

    @org.bytedeco.javacpp.annotation.Raw(withEnv = true)
    private final native void init();

    public abstract void shutdown();

    @org.bytedeco.javacpp.annotation.Virtual(true)
    public abstract void submitRequest(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.IAndroidHTTPProvider.HTTPRequest r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.IAndroidHTTPProvider.Callback r2);
}
