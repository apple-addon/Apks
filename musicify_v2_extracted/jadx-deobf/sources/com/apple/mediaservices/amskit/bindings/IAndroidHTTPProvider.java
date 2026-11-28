package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.network.IAndroidNetworkProvider;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.MemberGetter;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.Raw;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.Virtual;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Android/library/src/main/cpp/AndroidHTTPProvider.hpp"})
@Namespace("AMSCore")
@Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b!\u0018\u00002\u00020\u0001:\u0002\r\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0083 J\t\u0010\u0006\u001a\u00020\u0005H\u0083 J\u001c\u0010\u0007\u001a\u00020\u00052\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000bH%J\b\u0010\f\u001a\u00020\u0005H$¨\u0006\u000f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "allocate", "", "init", "submitRequest", "httpResponse", "Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$HTTPRequest;", "callback", "Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$Callback;", "shutdown", "Callback", "HTTPRequest", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public abstract class IAndroidHTTPProvider extends Pointer {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\b\u0004\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0087 J\u0013\u0010\b\u001a\u00020\u00052\b\b\u0001\u0010\t\u001a\u00020\nH\u0087 ¨\u0006\u000b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$Callback;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "complete", "", "response", "Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$Response;", "completeExceptionally", "throwable", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Callback extends Pointer {
        private Callback() {
        }

        @Raw(withEnv = true)
        public final native void complete(@Cast({"jobject"}) IAndroidNetworkProvider.Response response);

        @Raw(withEnv = true)
        public final native void completeExceptionally(@Cast({"jthrowable"}) Throwable throwable);
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\b\u0004\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0087 J\t\u0010\u0006\u001a\u00020\u0007H\u0087 J\t\u0010\b\u001a\u00020\u0007H\u0087 J\t\u0010\t\u001a\u00020\nH\u0087 J\t\u0010\u000b\u001a\u00020\fH\u0087 ¨\u0006\r"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$HTTPRequest;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "urlString", "", "method", "", "headers", TtmlNode.TAG_BODY, "", "msTimeout", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class HTTPRequest extends Pointer {
        private HTTPRequest() {
        }

        @MemberGetter
        @Raw
        public final native byte[] body();

        @MemberGetter
        @Raw
        public final native Object headers();

        @MemberGetter
        public final native Object method();

        @MemberGetter
        public final native int msTimeout();

        @MemberGetter
        @Raw
        public final native String urlString();
    }

    public IAndroidHTTPProvider() {
        allocate();
        init();
    }

    @Name({"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aIAndroidHTTPProvider>"})
    @SharedPtr
    private final native void allocate();

    @Raw(withEnv = true)
    private final native void init();

    public abstract void shutdown();

    @Virtual(true)
    public abstract void submitRequest(@ByVal HTTPRequest httpResponse, @ByVal Callback callback);
}
