package com.apple.mediaservices.amskit.purchase.google;

import com.android.billingclient.api.C10476d;
import com.apple.mediaservices.amskit.AMSErrorCode;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB/\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\r¨\u0006\u000e"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseError;", "Lcom/apple/mediaservices/amskit/AMSException;", "", "message", "Lcom/apple/mediaservices/amskit/AMSErrorCode;", "errorCode", "", "cause", "<init>", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/AMSErrorCode;Ljava/lang/Throwable;)V", "Lcom/android/billingclient/api/d;", "result", "context", "(Lcom/android/billingclient/api/d;Ljava/lang/String;Lcom/apple/mediaservices/amskit/AMSErrorCode;Ljava/lang/Throwable;)V", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class GooglePurchaseError extends AMSException {
    public /* synthetic */ GooglePurchaseError(String str, AMSErrorCode aMSErrorCode, Throwable th2, int i10, C19976g c19976g) {
        this(str, (i10 & 2) != 0 ? AMSErrorCode.Purchase.PurchaseFailed : aMSErrorCode, (i10 & 4) != 0 ? null : th2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GooglePurchaseError(String message, AMSErrorCode errorCode, Throwable th2) {
        super(errorCode, message, (String) null, th2, (AMSAnyMap) null, 20, (C19976g) null);
        C19981l.m26525g(message, "message");
        C19981l.m26525g(errorCode, "errorCode");
    }

    public /* synthetic */ GooglePurchaseError(C10476d c10476d, String str, AMSErrorCode aMSErrorCode, Throwable th2, int i10, C19976g c19976g) {
        this(c10476d, str, (i10 & 4) != 0 ? AMSErrorCode.Purchase.PurchaseFailed : aMSErrorCode, (i10 & 8) != 0 ? null : th2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GooglePurchaseError(C10476d result, String context, AMSErrorCode errorCode, Throwable th2) {
        this(context + " failed with error: " + result, errorCode, th2);
        C19981l.m26525g(result, "result");
        C19981l.m26525g(context, "context");
        C19981l.m26525g(errorCode, "errorCode");
    }
}
