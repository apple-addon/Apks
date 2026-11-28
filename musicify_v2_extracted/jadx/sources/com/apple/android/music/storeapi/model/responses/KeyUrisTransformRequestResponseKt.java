package com.apple.android.music.storeapi.model.responses;

import com.google.gson.Gson;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toJsonString", "", "Lcom/apple/android/music/storeapi/model/responses/KeyUrisTransformRequestResponse;", "StoreApi_musicRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class KeyUrisTransformRequestResponseKt {
    public static final String toJsonString(KeyUrisTransformRequestResponse keyUrisTransformRequestResponse) {
        l.g(keyUrisTransformRequestResponse, "<this>");
        String json = new Gson().toJson(keyUrisTransformRequestResponse);
        l.f(json, "toJson(...)");
        return json;
    }
}
