package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@java.lang.Deprecated
public class AppPermissionsResponse extends com.apple.android.music.model.BaseResponse {

    @com.google.gson.annotations.SerializedName("data")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.AppPermissionsTypeAdapter.class)
    private java.util.List<com.apple.android.music.model.AppPermissionsData> appList;

    public AppPermissionsResponse() {
            r0 = this;
            r0.<init>()
            return
    }

    public java.util.List<com.apple.android.music.model.AppPermissionsData> getAppList() {
            r0 = this;
            java.util.List<com.apple.android.music.model.AppPermissionsData> r0 = r0.appList
            if (r0 != 0) goto L9
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L9:
            return r0
    }
}
