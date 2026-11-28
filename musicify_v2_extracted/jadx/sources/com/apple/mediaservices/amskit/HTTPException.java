package com.apple.mediaservices.amskit;

import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.network.HTTPMetrics;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fR\u0010\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/apple/mediaservices/amskit/HTTPException;", "Lcom/apple/mediaservices/amskit/AMSException;", "errorCode", "", "errorMessage", "", "category", "errorChain", "cause", "", "userInfo", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "httpMetrics", "Lcom/apple/mediaservices/amskit/network/HTTPMetrics;", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/network/HTTPMetrics;)V", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HTTPException extends AMSException {
    public final HTTPMetrics httpMetrics;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HTTPException(int i10, String errorMessage, String category, String errorChain, Throwable th2, AMSAnyMap aMSAnyMap, HTTPMetrics httpMetrics) {
        super(i10, errorMessage, category, errorChain, th2, aMSAnyMap);
        l.g(errorMessage, "errorMessage");
        l.g(category, "category");
        l.g(errorChain, "errorChain");
        l.g(httpMetrics, "httpMetrics");
        this.httpMetrics = httpMetrics;
    }
}
