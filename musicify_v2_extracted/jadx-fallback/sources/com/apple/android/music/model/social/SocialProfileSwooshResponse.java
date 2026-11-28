package com.apple.android.music.model.social;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SocialProfileSwooshResponse extends com.apple.android.music.model.BaseStorePlatformResponse {

    @com.google.gson.annotations.SerializedName("ids")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.model.social.SocialProfileSwooshTypeAdapter.class)
    private com.apple.android.music.model.PageModule pageData;

    public SocialProfileSwooshResponse() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> getContentItems() {
            r0 = this;
            java.util.Map r0 = r0.getStorePlatformData()
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public java.util.Collection<java.lang.String> getItemIds() {
            r0 = this;
            com.apple.android.music.model.PageModule r0 = r0.pageData
            if (r0 != 0) goto L7
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            return r0
        L7:
            java.util.List r0 = r0.getContentIds()
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public com.apple.android.music.model.PageModule getRootPageModule() {
            r0 = this;
            com.apple.android.music.model.PageModule r0 = r0.pageData
            return r0
    }
}
