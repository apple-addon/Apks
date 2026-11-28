package com.apple.android.music.commerce.billing.network;

import N5.b0;
import com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.ErrorMeta;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/commerce/billing/network/ITunesErrorResponseFactory;", "", "<init>", "()V", "createBabyTokenApiResponse", "Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;", "code", "", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ITunesErrorResponseFactory {
    public static final int $stable = 0;
    public static final ITunesErrorResponseFactory INSTANCE = new ITunesErrorResponseFactory();

    private ITunesErrorResponseFactory() {
    }

    public final ITunesAuthBaseResponse createBabyTokenApiResponse(int code) {
        ITunesAuthBaseResponse iTunesAuthBaseResponse = new ITunesAuthBaseResponse();
        iTunesAuthBaseResponse.setErrors(new Error[]{new Error((String) null, Integer.valueOf(code), (String) null, b0.m(code), b0.e(code), (ErrorMeta) null, 37, (C5263g) null)});
        return iTunesAuthBaseResponse;
    }
}
