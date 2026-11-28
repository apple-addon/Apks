package com.apple.android.music.storeapi.model.responses;

import com.google.gson.Gson;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, m26487d2 = {"toJsonString", "", "Lcom/apple/android/music/storeapi/model/responses/KeyUrisTransformRequestResponse;", "StoreApi_musicRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class KeyUrisTransformRequestResponseKt {
    public static final String toJsonString(KeyUrisTransformRequestResponse keyUrisTransformRequestResponse) {
        C19981l.m26525g(keyUrisTransformRequestResponse, "<this>");
        String json = new Gson().toJson(keyUrisTransformRequestResponse);
        C19981l.m26524f(json, "toJson(...)");
        return json;
    }
}
