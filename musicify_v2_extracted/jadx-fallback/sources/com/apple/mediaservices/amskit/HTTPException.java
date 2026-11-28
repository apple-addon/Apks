package com.apple.mediaservices.amskit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fR\u0010\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/apple/mediaservices/amskit/HTTPException;", "Lcom/apple/mediaservices/amskit/AMSException;", "errorCode", "", "errorMessage", "", "category", "errorChain", "cause", "", "userInfo", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "httpMetrics", "Lcom/apple/mediaservices/amskit/network/HTTPMetrics;", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/network/HTTPMetrics;)V", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HTTPException extends com.apple.mediaservices.amskit.AMSException {
    public final com.apple.mediaservices.amskit.network.HTTPMetrics httpMetrics;

    public HTTPException(int r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.Throwable r6, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r7, com.apple.mediaservices.amskit.network.HTTPMetrics r8) {
            r1 = this;
            java.lang.String r0 = "errorMessage"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "category"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "errorChain"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "httpMetrics"
            kotlin.jvm.internal.l.g(r8, r0)
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r1.httpMetrics = r8
            return
    }
}
