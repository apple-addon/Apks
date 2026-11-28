package com.apple.mediaservices.amskit.bindings.webcontainers;

import com.apple.mediaservices.amskit.bindings.AMSAnyImplTask;
import com.apple.mediaservices.amskit.bindings.LongVector;
import com.apple.mediaservices.amskit.bindings.StringTask;
import com.apple.mediaservices.amskit.bindings.WebClientContext;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoException;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.StdMove;
import org.bytedeco.javacpp.annotation.StdString;
import org.bytedeco.javacpp.annotation.Virtual;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Core/Web Containers/Actions/WebAction.hpp"})
@Namespace("AMSCore::AndroidWebActionRegistry")
@Metadata(m26486d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0011\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H\u0085 J\u0013\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\u0000H\u0097 J\t\u0010\r\u001a\u00020\u000eH\u0087 J\t\u0010\u000f\u001a\u00020\u0005H\u0087 J\t\u0010\u0010\u001a\u00020\u0011H\u0087 J\t\u0010\u0012\u001a\u00020\u0013H\u0087 ¨\u0006\u0014"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;", "Lcom/apple/mediaservices/amskit/bindings/webcontainers/IWebAction;", "jsObject", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;", "context", "Lcom/apple/mediaservices/amskit/bindings/WebClientContext;", "<init>", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;Lcom/apple/mediaservices/amskit/bindings/WebClientContext;)V", "allocate", "", "runActionAndroid", "Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask;", "self", "getAcceptedResponseVersions", "Lcom/apple/mediaservices/amskit/bindings/LongVector;", "getContext", "getPresentingSceneBundleIdentifier", "", "getPresentingSceneIdentifier", "Lcom/apple/mediaservices/amskit/bindings/StringTask;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public class AndroidWebAction extends IWebAction {
    public AndroidWebAction(AMSAnyMapImpl jsObject, WebClientContext context) {
        C19981l.m26525g(jsObject, "jsObject");
        C19981l.m26525g(context, "context");
        allocate(jsObject, context);
    }

    @Name({"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidWebActionRegistry_0003a_0003aAndroidWebAction>"})
    @NoException
    @SharedPtr
    public final native void allocate(@ByVal AMSAnyMapImpl jsObject, @ByVal @Cast({"", "std::shared_ptr<AMSCore::WebClientContext>"}) @SharedPtr WebClientContext context);

    @ByVal
    @NoException
    public final native LongVector getAcceptedResponseVersions();

    @ByVal
    @NoException
    @SharedPtr
    public final native WebClientContext getContext();

    @StdString
    @NoException
    public final native String getPresentingSceneBundleIdentifier();

    @ByVal
    @NoException
    public final native StringTask getPresentingSceneIdentifier();

    @ByVal
    @StdMove
    @Virtual(true)
    public native AMSAnyImplTask runActionAndroid(@ByVal @Cast({"", "std::shared_ptr<AMSCore::AndroidWebActionRegistry::AndroidWebAction>"}) @SharedPtr AndroidWebAction self);
}
