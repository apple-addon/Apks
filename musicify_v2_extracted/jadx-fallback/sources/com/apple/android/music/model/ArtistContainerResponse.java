package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ArtistContainerResponse extends com.apple.android.music.model.BaseStorePlatformResponse {

    @com.google.gson.annotations.Expose
    private java.lang.String containerId;
    private java.util.List<java.lang.String> ids;

    public ArtistContainerResponse() {
            r0 = this;
            r0.<init>()
            return
    }

    public java.lang.String getContainerId() {
            r0 = this;
            java.lang.String r0 = r0.containerId
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public java.util.Collection<java.lang.String> getItemIds() {
            r2 = this;
            java.util.List<java.lang.String> r0 = r2.ids
            if (r0 != 0) goto L14
            java.lang.String r0 = r2.containerId
            if (r0 == 0) goto L14
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.ids = r0
            java.lang.String r1 = r2.containerId
            r0.add(r1)
        L14:
            java.util.List<java.lang.String> r2 = r2.ids
            return r2
    }
}
