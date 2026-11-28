package com.apple.android.music.commerce.billing.network;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J4\u0010\u0002\u001a\u00020\u00032\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/apple/android/music/commerce/billing/network/ITunesRetrofitApi;", "", "getBabyToken", "Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;", "headerParams", "", "", "clientId", "scope", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ITunesRetrofitApi {
    java.lang.Object getBabyToken(java.util.Map<java.lang.String, java.lang.String> r1, java.lang.String r2, java.lang.String r3, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse> r4);
}
