package com.apple.mediaservices.amskit.purchase.commerceapi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceException;", "Lcom/apple/mediaservices/amskit/AMSException;", "message", "", "commerceResponse", "Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;", "errorCode", "Lcom/apple/mediaservices/amskit/AMSErrorCode;", "userInfo", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "cause", "", "<init>", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;Lcom/apple/mediaservices/amskit/AMSErrorCode;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Ljava/lang/Throwable;)V", "getCommerceResponse", "()Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CommerceException extends com.apple.mediaservices.amskit.AMSException {
    private final com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse commerceResponse;

    public CommerceException(java.lang.String r10, com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse r11, com.apple.mediaservices.amskit.AMSErrorCode r12, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r13, java.lang.Throwable r14) {
            r9 = this;
            java.lang.String r0 = "message"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "errorCode"
            kotlin.jvm.internal.l.g(r12, r0)
            r7 = 4
            r8 = 0
            r4 = 0
            r1 = r9
            r3 = r10
            r2 = r12
            r6 = r13
            r5 = r14
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            r1.commerceResponse = r11
            return
    }

    public /* synthetic */ CommerceException(java.lang.String r2, com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse r3, com.apple.mediaservices.amskit.AMSErrorCode r4, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r5, java.lang.Throwable r6, int r7, kotlin.jvm.internal.C5263g r8) {
            r1 = this;
            r8 = r7 & 2
            r0 = 0
            if (r8 == 0) goto L6
            r3 = r0
        L6:
            r8 = r7 & 4
            if (r8 == 0) goto Lc
            com.apple.mediaservices.amskit.AMSErrorCode$Purchase r4 = com.apple.mediaservices.amskit.AMSErrorCode.Purchase.PurchaseFailed
        Lc:
            r8 = r7 & 8
            if (r8 == 0) goto L11
            r5 = r0
        L11:
            r7 = r7 & 16
            if (r7 == 0) goto L16
            r6 = r0
        L16:
            r1.<init>(r2, r3, r4, r5, r6)
            return
    }

    public final com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse getCommerceResponse() {
            r0 = this;
            com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse r0 = r0.commerceResponse
            return r0
    }
}
