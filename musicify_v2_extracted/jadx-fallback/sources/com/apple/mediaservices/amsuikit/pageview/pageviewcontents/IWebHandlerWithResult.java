package com.apple.mediaservices.amsuikit.pageview.pageviewcontents;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b`\u0018\u00002\u00020\u0001R \u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebHandlerWithResult;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler;", "result", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getResult", "()Lcom/apple/mediaservices/amskit/bindings/Expected;", "setResult", "(Lcom/apple/mediaservices/amskit/bindings/Expected;)V", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface IWebHandlerWithResult extends com.apple.mediaservices.amskit.webcontainers.IWebHandler {
    com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAnyMap> getResult();

    void setResult(com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAnyMap> r1);
}
