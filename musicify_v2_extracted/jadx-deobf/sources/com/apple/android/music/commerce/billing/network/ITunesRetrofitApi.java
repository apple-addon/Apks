package com.apple.android.music.commerce.billing.network;

import com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse;
import com.apple.android.music.figarometrics.events.CarPlaybackEvent;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J4\u0010\u0002\u001a\u00020\u00032\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\t¨\u0006\nÀ\u0006\u0003"}, m26487d2 = {"Lcom/apple/android/music/commerce/billing/network/ITunesRetrofitApi;", "", "getBabyToken", "Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;", "headerParams", "", "", CarPlaybackEvent.CLIENT_ID, "scope", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface ITunesRetrofitApi {
    Object getBabyToken(Map<String, String> map, String str, String str2, Continuation<? super ITunesAuthBaseResponse> continuation);
}
