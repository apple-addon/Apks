package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class Genre extends com.apple.android.music.model.BaseCollectionItemView {
    private java.lang.String label;
    private long persistentId;

    public Genre() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public long getCollectionPersistentId() {
            r2 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
            r0 = this;
            r0 = 8
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public android.graphics.drawable.Drawable getIconDrawable() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getId() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public float getImageAspectRatio() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getImageUrl() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getImageUrlWithEditorialType(java.lang.String... r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String[] getImageUrls() {
            r0 = this;
            r0 = 0
            java.lang.String[] r0 = new java.lang.String[r0]
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.PlaybackItem
    public long getPersistentId() {
            r2 = this;
            long r0 = r2.persistentId
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getSecondarySubTitle() {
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
    public java.lang.String getTitle() {
            r0 = this;
            java.lang.String r0 = r0.label
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setInLibrary(boolean r1) {
            r0 = this;
            return
    }

    public void setLabel(java.lang.String r1) {
            r0 = this;
            r0.label = r1
            return
    }

    public void setPersistentId(long r1) {
            r0 = this;
            r0.persistentId = r1
            return
    }
}
