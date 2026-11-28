package com.apple.mediaservices.amsuikit.pageview.webcontainer.webview;

import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.datastorage.AMSAny;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a \u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0081@¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, m26487d2 = {"callAsyncJavaScript", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;", "js", "", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class IUIKitAndroidWebViewKt {
    public static final Object callAsyncJavaScript(IUIKitAndroidWebView iUIKitAndroidWebView, String str, Continuation<? super Expected<AMSAny>> continuation) {
        return iUIKitAndroidWebView.callAsyncJavaScriptRaw(str, continuation);
    }
}
