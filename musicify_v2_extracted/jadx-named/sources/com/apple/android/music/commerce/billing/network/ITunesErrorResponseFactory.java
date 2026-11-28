package com.apple.android.music.commerce.billing.network;

import com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.ErrorMeta;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import p279N5.C3874b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/commerce/billing/network/ITunesErrorResponseFactory;", "", "<init>", "()V", "createBabyTokenApiResponse", "Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;", "code", "", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ITunesErrorResponseFactory {
    public static final int $stable = 0;
    public static final ITunesErrorResponseFactory INSTANCE = new ITunesErrorResponseFactory();

    private ITunesErrorResponseFactory() {
    }

    public final ITunesAuthBaseResponse createBabyTokenApiResponse(int code) {
        ITunesAuthBaseResponse iTunesAuthBaseResponse = new ITunesAuthBaseResponse();
        iTunesAuthBaseResponse.setErrors(new Error[]{new Error((String) null, Integer.valueOf(code), (String) null, C3874b0.m5968m(code), C3874b0.m5960e(code), (ErrorMeta) null, 37, (C19976g) null)});
        return iTunesAuthBaseResponse;
    }
}
