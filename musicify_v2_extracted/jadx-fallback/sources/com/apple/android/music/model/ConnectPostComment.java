package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ConnectPostComment extends com.apple.android.music.model.BaseContentItem {

    @com.google.gson.annotations.SerializedName("dateCreated")
    public long date;

    @com.google.gson.annotations.SerializedName("message")
    public java.lang.String message;

    @com.google.gson.annotations.SerializedName("target")
    public com.apple.android.music.model.ConnectPost.PostTarget target;

    public ConnectPostComment() {
            r1 = this;
            r0 = 25
            r1.<init>(r0)
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getCaption() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getShortUrl() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getSubTitle() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isExplicit() {
            r0 = this;
            r0 = 0
            return r0
    }
}
