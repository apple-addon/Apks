package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Core/URL Handling/HTTPError.hpp"})
@org.bytedeco.javacpp.annotation.Name({"AMSCore::HTTPError"})
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0011\b\u0012\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0006\u001a\u00020\u0007H\u0087 J\b\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/HTTPError;", "Lcom/apple/mediaservices/amskit/bindings/Error;", "pointer", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "(Lorg/bytedeco/javacpp/Pointer;)V", "getMetrics", "Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;", "toException", "Lcom/apple/mediaservices/amskit/AMSException;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HTTPError extends com.apple.mediaservices.amskit.bindings.Error {
    private HTTPError(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Const
    public final native com.apple.mediaservices.amskit.bindings.HTTPTransactionMetrics getMetrics();

    @Override // com.apple.mediaservices.amskit.bindings.Error
    public com.apple.mediaservices.amskit.AMSException toException() {
            r8 = this;
            com.apple.mediaservices.amskit.HTTPException r0 = new com.apple.mediaservices.amskit.HTTPException
            int r1 = r8.code()
            java.lang.String r2 = r8.what()
            java.lang.String r3 = r8.category()
            java.lang.String r4 = r8.toErrorChainString()
            com.apple.mediaservices.amskit.bindings.Error r5 = r8.cause()
            if (r5 == 0) goto L1d
            com.apple.mediaservices.amskit.AMSException r5 = r5.toException()
            goto L1e
        L1d:
            r5 = 0
        L1e:
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r6 = new com.apple.mediaservices.amskit.datastorage.AMSAnyMap
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r7 = r8.getUserInfo()
            r6.<init>(r7)
            com.apple.mediaservices.amskit.network.HTTPMetrics$Companion r7 = com.apple.mediaservices.amskit.network.HTTPMetrics.Companion
            com.apple.mediaservices.amskit.bindings.HTTPTransactionMetrics r8 = r8.getMetrics()
            com.apple.mediaservices.amskit.network.HTTPMetrics r7 = r7.fromNative$AMSKit_fullRelease(r8)
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r0
    }
}
