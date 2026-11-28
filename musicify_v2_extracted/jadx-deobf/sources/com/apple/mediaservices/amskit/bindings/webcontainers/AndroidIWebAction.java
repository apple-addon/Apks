package com.apple.mediaservices.amskit.bindings.webcontainers;

import com.apple.mediaservices.amskit.bindings.AMSAnyImplTask;
import kotlin.Metadata;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdMove;
import org.bytedeco.javacpp.annotation.Virtual;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Core/Web Containers/Actions/WebAction.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidWebActionRegistry.hpp"})
@Namespace("AMSCore::AndroidWebActionRegistry")
@Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0011\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0097 ¨\u0006\u0006"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidIWebAction;", "Lcom/apple/mediaservices/amskit/bindings/webcontainers/IWebAction;", "<init>", "()V", "runAndroid", "Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public class AndroidIWebAction extends IWebAction {
    @ByVal
    @StdMove
    @Virtual(true)
    public native AMSAnyImplTask runAndroid();
}
