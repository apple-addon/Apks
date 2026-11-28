package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Core/URL Handling/Request Executing/ExecuteHTTPRequestTask.hpp", "AMSKit/Android/library/src/main/cpp/ExecuteHttpRequestHelper.hpp"})
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001:\u0002\f\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0087 ¨\u0006\u000e"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings;", "", "<init>", "()V", "perform", "Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestResultTask;", "session", "Lcom/apple/mediaservices/amskit/bindings/Session;", "result", "Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Result;", "options", "Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;", "Result", "Options", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ExecuteHTTPRequestBindings {
    public static final com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestBindings INSTANCE = null;

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::ExecuteHTTPRequestTask")
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0087 J\u000b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0087 J\t\u0010\b\u001a\u00020\tH\u0087 J\t\u0010\n\u001a\u00020\u0005H\u0087 J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0087 J\t\u0010\r\u001a\u00020\u0005H\u0087 ¨\u0006\u000e"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "getCanPersistAccountHeaders", "", "getGrandSlamTokenIdentifier", "", "getMaxRetryCount", "", "getSendLoadURLMetrics", "getTimeout", "Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;", "getURLKnownToBeTrusted", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Options extends org.bytedeco.javacpp.Pointer {
        public Options() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.ByVal
        public final native boolean getCanPersistAccountHeaders();

        @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter
        public final native java.lang.String getGrandSlamTokenIdentifier();

        @org.bytedeco.javacpp.annotation.ByVal
        public final native int getMaxRetryCount();

        @org.bytedeco.javacpp.annotation.ByVal
        public final native boolean getSendLoadURLMetrics();

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Optional
        public final native com.apple.mediaservices.amskit.bindings.Chrono.Milliseconds getTimeout();

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Optional
        public final native boolean getURLKnownToBeTrusted();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::ExecuteHTTPRequestTask")
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ'\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0082 J\t\u0010\f\u001a\u00020\u0007H\u0087 J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0087 ¨\u0006\u000e"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Result;", "Lorg/bytedeco/javacpp/Pointer;", "account", "Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;", "options", "Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;", "response", "Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;)V", "allocate", "", "getResponse", "getAccount", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Result extends org.bytedeco.javacpp.Pointer {
        public Result(com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r2, com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestBindings.Options r3, com.apple.mediaservices.amskit.bindings.HTTPResponse r4) {
                r1 = this;
                java.lang.String r0 = "account"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "options"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "response"
                kotlin.jvm.internal.l.g(r4, r0)
                r1.<init>()
                r1.allocate(r2, r3, r4)
                return
        }

        private final native void allocate(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.SharedPtr @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<::AMSCore::IMediaAccount>&&"}) @org.bytedeco.javacpp.annotation.ByPtr com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r1, @org.bytedeco.javacpp.annotation.ByRef(true) com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestBindings.Options r2, @org.bytedeco.javacpp.annotation.ByRef(true) com.apple.mediaservices.amskit.bindings.HTTPResponse r3);

        @org.bytedeco.javacpp.annotation.ByPtr
        @org.bytedeco.javacpp.annotation.SharedPtr("const AMSCore::IMediaAccount")
        public final native com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor getAccount();

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Const
        @org.bytedeco.javacpp.annotation.SharedPtr("const AMSCore::HTTPResponse")
        public final native com.apple.mediaservices.amskit.bindings.HTTPResponse getResponse();
    }

    static {
            com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestBindings r0 = new com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestBindings
            r0.<init>()
            com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestBindings.INSTANCE = r0
            return
    }

    private ExecuteHTTPRequestBindings() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore::ExecuteHTTPRequestTask")
    public final native com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestResultTask perform(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Session r1, @org.bytedeco.javacpp.annotation.ByRef(true) com.apple.mediaservices.amskit.bindings.EncodeHttpRequestBindings.Result r2, @org.bytedeco.javacpp.annotation.ByRef(true) com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestBindings.Options r3);
}
