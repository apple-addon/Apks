package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ProminentStationResponse extends com.apple.android.music.model.BaseResponse {

    @com.google.gson.annotations.SerializedName("content")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.StorePlatformDataTypeAdapterFactory.class)
    private java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> contentItems;

    public ProminentStationResponse() {
            r1 = this;
            r1.<init>()
            java.util.Map r0 = java.util.Collections.EMPTY_MAP
            r1.contentItems = r0
            return
    }

    public java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> getContentItems() {
            r0 = this;
            java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> r0 = r0.contentItems
            return r0
    }
}
