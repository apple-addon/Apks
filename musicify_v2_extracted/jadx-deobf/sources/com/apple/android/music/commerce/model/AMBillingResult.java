package com.apple.android.music.commerce.model;

import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m26487d2 = {"Lcom/apple/android/music/commerce/model/AMBillingResult;", "", "<init>", "()V", "debugMessage", "", "getDebugMessage", "()Ljava/lang/String;", "setDebugMessage", "(Ljava/lang/String;)V", "responseCode", "", "getResponseCode", "()Ljava/lang/Integer;", "setResponseCode", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AMBillingResult {
    private String debugMessage;
    private Integer responseCode;

    public final String getDebugMessage() {
        return this.debugMessage;
    }

    public final Integer getResponseCode() {
        return this.responseCode;
    }

    public final void setDebugMessage(String str) {
        this.debugMessage = str;
    }

    public final void setResponseCode(Integer num) {
        this.responseCode = num;
    }
}
