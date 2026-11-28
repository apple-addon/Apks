package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByPtr;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Optional;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.SharedPtr;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Core/URL Handling/Request Executing/ExecuteHTTPRequestTask.hpp", "AMSKit/Android/library/src/main/cpp/ExecuteHttpRequestHelper.hpp"})
@Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001:\u0002\f\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0087 ¨\u0006\u000e"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings;", "", "<init>", "()V", "perform", "Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestResultTask;", "session", "Lcom/apple/mediaservices/amskit/bindings/Session;", "result", "Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Result;", "options", "Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;", "Result", "Options", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ExecuteHTTPRequestBindings {
    public static final ExecuteHTTPRequestBindings INSTANCE = new ExecuteHTTPRequestBindings();

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("AMSCore::ExecuteHTTPRequestTask")
    @Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0087 J\u000b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0087 J\t\u0010\b\u001a\u00020\tH\u0087 J\t\u0010\n\u001a\u00020\u0005H\u0087 J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0087 J\t\u0010\r\u001a\u00020\u0005H\u0087 ¨\u0006\u000e"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "getCanPersistAccountHeaders", "", "getGrandSlamTokenIdentifier", "", "getMaxRetryCount", "", "getSendLoadURLMetrics", "getTimeout", "Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;", "getURLKnownToBeTrusted", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Options extends Pointer {
        @ByVal
        public final native boolean getCanPersistAccountHeaders();

        @OptionalStringAdapter
        public final native String getGrandSlamTokenIdentifier();

        @ByVal
        public final native int getMaxRetryCount();

        @ByVal
        public final native boolean getSendLoadURLMetrics();

        @ByVal
        @Optional
        public final native Chrono.Milliseconds getTimeout();

        @ByVal
        @Optional
        public final native boolean getURLKnownToBeTrusted();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("AMSCore::ExecuteHTTPRequestTask")
    @Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ'\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0082 J\t\u0010\f\u001a\u00020\u0007H\u0087 J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0087 ¨\u0006\u000e"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Result;", "Lorg/bytedeco/javacpp/Pointer;", "account", "Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;", "options", "Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;", "response", "Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;)V", "allocate", "", "getResponse", "getAccount", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Result extends Pointer {
        public Result(MediaAccountAdaptor account, Options options, HTTPResponse response) {
            C19981l.m26525g(account, "account");
            C19981l.m26525g(options, "options");
            C19981l.m26525g(response, "response");
            allocate(account, options, response);
        }

        private final native void allocate(@ByVal @SharedPtr @Cast({"", "std::shared_ptr<::AMSCore::IMediaAccount>&&"}) @ByPtr MediaAccountAdaptor account, @ByRef(true) Options options, @ByRef(true) HTTPResponse response);

        @ByPtr
        @SharedPtr("const AMSCore::IMediaAccount")
        public final native MediaAccountAdaptor getAccount();

        @ByVal
        @Const
        @SharedPtr("const AMSCore::HTTPResponse")
        public final native HTTPResponse getResponse();
    }

    private ExecuteHTTPRequestBindings() {
    }

    @ByVal
    @Namespace("AMSCore::ExecuteHTTPRequestTask")
    public final native ExecuteHTTPRequestResultTask perform(@ByVal Session session, @ByRef(true) EncodeHttpRequestBindings.Result result, @ByRef(true) Options options);
}
