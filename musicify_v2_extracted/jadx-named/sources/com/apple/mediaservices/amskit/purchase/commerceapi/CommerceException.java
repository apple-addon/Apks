package com.apple.mediaservices.amskit.purchase.commerceapi;

import com.apple.mediaservices.amskit.AMSErrorCode;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceException;", "Lcom/apple/mediaservices/amskit/AMSException;", "message", "", "commerceResponse", "Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;", "errorCode", "Lcom/apple/mediaservices/amskit/AMSErrorCode;", "userInfo", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "cause", "", "<init>", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;Lcom/apple/mediaservices/amskit/AMSErrorCode;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Ljava/lang/Throwable;)V", "getCommerceResponse", "()Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class CommerceException extends AMSException {
    private final CommerceBaseResponse commerceResponse;

    public /* synthetic */ CommerceException(String str, CommerceBaseResponse commerceBaseResponse, AMSErrorCode aMSErrorCode, AMSAnyMap aMSAnyMap, Throwable th2, int i10, C19976g c19976g) {
        this(str, (i10 & 2) != 0 ? null : commerceBaseResponse, (i10 & 4) != 0 ? AMSErrorCode.Purchase.PurchaseFailed : aMSErrorCode, (i10 & 8) != 0 ? null : aMSAnyMap, (i10 & 16) != 0 ? null : th2);
    }

    public final CommerceBaseResponse getCommerceResponse() {
        return this.commerceResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommerceException(String message, CommerceBaseResponse commerceBaseResponse, AMSErrorCode errorCode, AMSAnyMap aMSAnyMap, Throwable th2) {
        super(errorCode, message, (String) null, th2, aMSAnyMap, 4, (C19976g) null);
        C19981l.m26525g(message, "message");
        C19981l.m26525g(errorCode, "errorCode");
        this.commerceResponse = commerceBaseResponse;
    }
}
