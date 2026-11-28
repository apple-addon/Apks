package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002¨\u0006\u0004"}, d2 = {"makeException", "Lcom/apple/mediaservices/amskit/AMSException;", "error", "Lcom/apple/mediaservices/amskit/bindings/Error;", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ErrorKt {
    public static final /* synthetic */ com.apple.mediaservices.amskit.AMSException access$makeException(com.apple.mediaservices.amskit.bindings.Error r0) {
            com.apple.mediaservices.amskit.AMSException r0 = makeException(r0)
            return r0
    }

    private static final com.apple.mediaservices.amskit.AMSException makeException(com.apple.mediaservices.amskit.bindings.Error r7) {
            com.apple.mediaservices.amskit.bindings.Error r0 = r7.cause()
            if (r0 == 0) goto Lc
            com.apple.mediaservices.amskit.AMSException r0 = makeException(r0)
        La:
            r5 = r0
            goto Le
        Lc:
            r0 = 0
            goto La
        Le:
            com.apple.mediaservices.amskit.AMSException r1 = new com.apple.mediaservices.amskit.AMSException
            int r2 = r7.code()
            java.lang.String r3 = r7.what()
            java.lang.String r4 = r7.toErrorChainString()
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r6 = new com.apple.mediaservices.amskit.datastorage.AMSAnyMap
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r7 = r7.getUserInfo()
            r6.<init>(r7)
            r1.<init>(r2, r3, r4, r5, r6)
            return r1
    }
}
