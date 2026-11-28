package com.apple.android.music.commerce.billing.network;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/commerce/billing/network/ITunesErrorResponseFactory;", "", "<init>", "()V", "createBabyTokenApiResponse", "Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;", "code", "", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ITunesErrorResponseFactory {
    public static final int $stable = 0;
    public static final com.apple.android.music.commerce.billing.network.ITunesErrorResponseFactory INSTANCE = null;

    static {
            com.apple.android.music.commerce.billing.network.ITunesErrorResponseFactory r0 = new com.apple.android.music.commerce.billing.network.ITunesErrorResponseFactory
            r0.<init>()
            com.apple.android.music.commerce.billing.network.ITunesErrorResponseFactory.INSTANCE = r0
            return
    }

    private ITunesErrorResponseFactory() {
            r0 = this;
            r0.<init>()
            return
    }

    public final com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse createBabyTokenApiResponse(int r10) {
            r9 = this;
            com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse r9 = new com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse
            r9.<init>()
            com.apple.android.music.mediaapi.models.Error r0 = new com.apple.android.music.mediaapi.models.Error
            java.lang.Integer r2 = java.lang.Integer.valueOf(r10)
            java.lang.String r4 = N5.b0.m(r10)
            java.lang.String r5 = N5.b0.e(r10)
            r3 = 0
            r6 = 0
            r1 = 0
            r7 = 37
            r8 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            com.apple.android.music.mediaapi.models.Error[] r10 = new com.apple.android.music.mediaapi.models.Error[]{r0}
            r9.setErrors(r10)
            return r9
    }
}
