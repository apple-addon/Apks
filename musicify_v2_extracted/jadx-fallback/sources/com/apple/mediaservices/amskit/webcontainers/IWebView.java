package com.apple.mediaservices.amskit.webcontainers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0005\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\u0007J\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH¦@¢\u0006\u0002\u0010\u0007J$\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eH¦@¢\u0006\u0002\u0010\u000fJ\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\t2\u0006\u0010\f\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\u0012J&\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H¦@¢\u0006\u0002\u0010\u0018J\b\u0010\u0019\u001a\u00020\nH&J\u001c\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\t2\u0006\u0010\u001c\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010\u001eJ\b\u0010\u001f\u001a\u00020\nH&J\b\u0010 \u001a\u00020\nH&J\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00010\tH¦@¢\u0006\u0002\u0010\u0007J\"\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00060$H¦@¢\u0006\u0002\u0010%R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006&À\u0006\u0001"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/IWebView;", "Lcom/apple/mediaservices/amskit/webcontainers/IView;", "isContentLoaded", "", "()Z", "getTint", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitNextStablePresentationUpdate", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "", "callAsyncJavaScript", "function", "arguments", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "evaluateJavaScript", "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadRequest", "request", "Lcom/apple/mediaservices/amskit/network/HTTPRequest;", "response", "Lcom/apple/mediaservices/amskit/network/HTTPResponse;", "(Lcom/apple/mediaservices/amskit/network/HTTPRequest;Lcom/apple/mediaservices/amskit/network/HTTPResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setIsContentLoaded", "sendJSRequest", "Lcom/apple/mediaservices/amskit/webcontainers/WebJSResponse;", "jsRequest", "Lcom/apple/mediaservices/amskit/webcontainers/WebJSRequest;", "(Lcom/apple/mediaservices/amskit/webcontainers/WebJSRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setUpRefreshControl", "tearDownRefreshControl", "takeSnapshot", "updateUserScripts", "additionalScripts", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface IWebView extends com.apple.mediaservices.amskit.webcontainers.IView {
    java.lang.Object awaitNextStablePresentationUpdate(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r1);

    java.lang.Object callAsyncJavaScript(java.lang.String r1, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r3);

    java.lang.Object evaluateJavaScript(java.lang.String r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAny>> r2);

    java.lang.Object getTint(kotlin.coroutines.Continuation<? super java.lang.String> r1);

    boolean isContentLoaded();

    java.lang.Object loadRequest(com.apple.mediaservices.amskit.network.HTTPRequest r1, com.apple.mediaservices.amskit.network.HTTPResponse r2, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r3);

    java.lang.Object sendJSRequest(com.apple.mediaservices.amskit.webcontainers.WebJSRequest r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.webcontainers.WebJSResponse>> r2);

    void setIsContentLoaded();

    void setUpRefreshControl();

    java.lang.Object takeSnapshot(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.webcontainers.IView>> r1);

    void tearDownRefreshControl();

    java.lang.Object updateUserScripts(java.util.List<java.lang.String> r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r2);
}
