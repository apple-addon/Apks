package com.apple.mediaservices.amskit.bindings.webcontainers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Core/Web Containers/Actions/WebAction.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidWebActionRegistry.hpp"})
@org.bytedeco.javacpp.annotation.Namespace("AMSCore::AndroidWebActionRegistry")
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0011\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0097 ¨\u0006\u0006"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidIWebAction;", "Lcom/apple/mediaservices/amskit/bindings/webcontainers/IWebAction;", "<init>", "()V", "runAndroid", "Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class AndroidIWebAction extends com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction {
    public AndroidIWebAction() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native com.apple.mediaservices.amskit.bindings.AMSAnyImplTask runAndroid();
}
