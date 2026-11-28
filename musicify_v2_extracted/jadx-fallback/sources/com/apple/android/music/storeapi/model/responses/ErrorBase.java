package com.apple.android.music.storeapi.model.responses;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/ErrorBase;", "", "<init>", "()V", "error", "Lcom/apple/android/music/storeapi/model/responses/Error;", "getError", "()Lcom/apple/android/music/storeapi/model/responses/Error;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class ErrorBase {

    @com.google.gson.annotations.SerializedName("name")
    private final com.apple.android.music.storeapi.model.responses.Error error;

    public ErrorBase() {
            r0 = this;
            r0.<init>()
            return
    }

    public final com.apple.android.music.storeapi.model.responses.Error getError() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.Error r0 = r0.error
            return r0
    }
}
