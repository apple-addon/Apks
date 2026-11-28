package com.apple.mediaservices.amskit.purchase.google;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB/\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseError;", "Lcom/apple/mediaservices/amskit/AMSException;", "", "message", "Lcom/apple/mediaservices/amskit/AMSErrorCode;", "errorCode", "", "cause", "<init>", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/AMSErrorCode;Ljava/lang/Throwable;)V", "Lcom/android/billingclient/api/d;", "result", "context", "(Lcom/android/billingclient/api/d;Ljava/lang/String;Lcom/apple/mediaservices/amskit/AMSErrorCode;Ljava/lang/Throwable;)V", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GooglePurchaseError extends com.apple.mediaservices.amskit.AMSException {
    public GooglePurchaseError(com.android.billingclient.api.d r2, java.lang.String r3, com.apple.mediaservices.amskit.AMSErrorCode r4, java.lang.Throwable r5) {
            r1 = this;
            java.lang.String r0 = "result"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "errorCode"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r3)
            java.lang.String r3 = " failed with error: "
            r0.append(r3)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            r1.<init>(r2, r4, r5)
            return
    }

    public /* synthetic */ GooglePurchaseError(com.android.billingclient.api.d r1, java.lang.String r2, com.apple.mediaservices.amskit.AMSErrorCode r3, java.lang.Throwable r4, int r5, kotlin.jvm.internal.C5263g r6) {
            r0 = this;
            r6 = r5 & 4
            if (r6 == 0) goto L6
            com.apple.mediaservices.amskit.AMSErrorCode$Purchase r3 = com.apple.mediaservices.amskit.AMSErrorCode.Purchase.PurchaseFailed
        L6:
            r5 = r5 & 8
            if (r5 == 0) goto Lb
            r4 = 0
        Lb:
            r0.<init>(r1, r2, r3, r4)
            return
    }

    public GooglePurchaseError(java.lang.String r10, com.apple.mediaservices.amskit.AMSErrorCode r11, java.lang.Throwable r12) {
            r9 = this;
            java.lang.String r0 = "message"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "errorCode"
            kotlin.jvm.internal.l.g(r11, r0)
            r7 = 20
            r8 = 0
            r4 = 0
            r6 = 0
            r1 = r9
            r3 = r10
            r2 = r11
            r5 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            return
    }

    public /* synthetic */ GooglePurchaseError(java.lang.String r1, com.apple.mediaservices.amskit.AMSErrorCode r2, java.lang.Throwable r3, int r4, kotlin.jvm.internal.C5263g r5) {
            r0 = this;
            r5 = r4 & 2
            if (r5 == 0) goto L6
            com.apple.mediaservices.amskit.AMSErrorCode$Purchase r2 = com.apple.mediaservices.amskit.AMSErrorCode.Purchase.PurchaseFailed
        L6:
            r4 = r4 & 4
            if (r4 == 0) goto Lb
            r3 = 0
        Lb:
            r0.<init>(r1, r2, r3)
            return
    }
}
