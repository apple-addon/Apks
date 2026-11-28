package com.apple.mediaservices.amskit.bindings.webcontainers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Core/Web Containers/Actions/WebAction.hpp"})
@org.bytedeco.javacpp.annotation.Namespace("AMSCore::AndroidWebActionRegistry")
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0011\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H\u0085 J\u0013\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\u0000H\u0097 J\t\u0010\r\u001a\u00020\u000eH\u0087 J\t\u0010\u000f\u001a\u00020\u0005H\u0087 J\t\u0010\u0010\u001a\u00020\u0011H\u0087 J\t\u0010\u0012\u001a\u00020\u0013H\u0087 ¨\u0006\u0014"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;", "Lcom/apple/mediaservices/amskit/bindings/webcontainers/IWebAction;", "jsObject", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;", "context", "Lcom/apple/mediaservices/amskit/bindings/WebClientContext;", "<init>", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;Lcom/apple/mediaservices/amskit/bindings/WebClientContext;)V", "allocate", "", "runActionAndroid", "Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask;", "self", "getAcceptedResponseVersions", "Lcom/apple/mediaservices/amskit/bindings/LongVector;", "getContext", "getPresentingSceneBundleIdentifier", "", "getPresentingSceneIdentifier", "Lcom/apple/mediaservices/amskit/bindings/StringTask;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class AndroidWebAction extends com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction {
    public AndroidWebAction(com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r2, com.apple.mediaservices.amskit.bindings.WebClientContext r3) {
            r1 = this;
            java.lang.String r0 = "jsObject"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.allocate(r2, r3)
            return
    }

    @org.bytedeco.javacpp.annotation.Name({"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidWebActionRegistry_0003a_0003aAndroidWebAction>"})
    @org.bytedeco.javacpp.annotation.NoException
    @org.bytedeco.javacpp.annotation.SharedPtr
    public final native void allocate(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::WebClientContext>"}) @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.WebClientContext r2);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.NoException
    public final native com.apple.mediaservices.amskit.bindings.LongVector getAcceptedResponseVersions();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.NoException
    @org.bytedeco.javacpp.annotation.SharedPtr
    public final native com.apple.mediaservices.amskit.bindings.WebClientContext getContext();

    @org.bytedeco.javacpp.annotation.StdString
    @org.bytedeco.javacpp.annotation.NoException
    public final native java.lang.String getPresentingSceneBundleIdentifier();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.NoException
    public final native com.apple.mediaservices.amskit.bindings.StringTask getPresentingSceneIdentifier();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native com.apple.mediaservices.amskit.bindings.AMSAnyImplTask runActionAndroid(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::AndroidWebActionRegistry::AndroidWebAction>"}) @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.webcontainers.AndroidWebAction r1);
}
