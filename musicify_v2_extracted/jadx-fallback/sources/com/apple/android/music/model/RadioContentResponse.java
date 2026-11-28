package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class RadioContentResponse extends com.apple.android.music.model.BaseStorePlatformResponse {

    @com.google.gson.annotations.SerializedName("contentIds")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.ContentIdAdapter.class)
    private java.util.List<java.lang.String> contentIds;

    public RadioContentResponse() {
            r1 = this;
            r1.<init>()
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r1.contentIds = r0
            return
    }

    public java.util.List<java.lang.String> getContentIds() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.contentIds
            return r0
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
            java.util.List<java.lang.String> r0 = r0.contentIds
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public com.apple.android.music.model.PageModule getRootPageModule() {
            r0 = this;
            r0 = 0
            return r0
    }
}
