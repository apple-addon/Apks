package com.apple.android.music.data.affiliates;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ProcessRedirectUrlResponse extends com.apple.android.music.model.BaseResponse implements java.io.Serializable {
    private java.lang.String redirectUrl;
    private java.util.List<java.util.HashMap<java.lang.String, java.lang.String>> setCookies;

    public ProcessRedirectUrlResponse() {
            r0 = this;
            r0.<init>()
            return
    }

    public java.lang.String getRedirectUrl() {
            r0 = this;
            java.lang.String r0 = r0.redirectUrl
            return r0
    }

    public java.util.List<java.util.HashMap<java.lang.String, java.lang.String>> getSetCookies() {
            r0 = this;
            java.util.List<java.util.HashMap<java.lang.String, java.lang.String>> r0 = r0.setCookies
            return r0
    }
}
