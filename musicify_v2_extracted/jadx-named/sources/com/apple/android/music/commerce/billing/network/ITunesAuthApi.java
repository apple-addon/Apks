package com.apple.android.music.commerce.billing.network;

import com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse;
import com.apple.android.music.figarometrics.events.CarPlaybackEvent;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H¦@¢\u0006\u0002\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, m26487d2 = {"Lcom/apple/android/music/commerce/billing/network/ITunesAuthApi;", "", "getBabyToken", "Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;", CarPlaybackEvent.CLIENT_ID, "", "scope", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface ITunesAuthApi {
    Object getBabyToken(String str, String str2, Continuation<? super ITunesAuthBaseResponse> continuation);
}
