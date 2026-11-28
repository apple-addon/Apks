package com.apple.android.music.storeapi.model.responses;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toJsonString", "", "Lcom/apple/android/music/storeapi/model/responses/KeyUrisTransformRequestResponse;", "StoreApi_musicRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class KeyUrisTransformRequestResponseKt {
    public static final java.lang.String toJsonString(com.apple.android.music.storeapi.model.responses.KeyUrisTransformRequestResponse r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            com.google.gson.Gson r0 = new com.google.gson.Gson
            r0.<init>()
            java.lang.String r1 = r0.toJson(r1)
            java.lang.String r0 = "toJson(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }
}
