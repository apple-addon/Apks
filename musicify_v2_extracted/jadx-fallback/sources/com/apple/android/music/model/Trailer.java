package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class Trailer extends com.apple.android.music.model.BasePlaybackItem {
    private static final float IMAGE_ASPECT_RATIO = 1.7777778f;
    private java.lang.String assetUrl;

    @com.google.gson.annotations.SerializedName("duration")
    private long duration;
    public java.lang.String flavor;

    public Trailer() {
            r1 = this;
            r0 = 31
            r1.<init>(r0)
            return
    }

    @Override // com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.PlaybackItem
    public java.lang.String getAssetUrl() {
            r0 = this;
            java.lang.String r0 = r0.assetUrl
            return r0
    }

    public java.lang.String getFlavor() {
            r0 = this;
            java.lang.String r0 = r0.flavor
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public float getImageAspectRatio() {
            r0 = this;
            r0 = 1071877689(0x3fe38e39, float:1.7777778)
            return r0
    }

    @Override // com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.PlaybackItem
    public long getPlaybackDuration() {
            r2 = this;
            long r0 = r2.duration
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getTitle() {
            r0 = this;
            java.lang.String r0 = super.getTitle()
            return r0
    }

    @Override // com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.PlaybackItem
    public boolean hasVideo() {
            r0 = this;
            r0 = 1
            return r0
    }

    public void setAssetUrl(java.lang.String r1) {
            r0 = this;
            r0.assetUrl = r1
            return
    }

    public void setFlavor(java.lang.String r1) {
            r0 = this;
            r0.flavor = r1
            return
    }

    @Override // com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.PlaybackItem
    public void setPlaybackDuration(long r1) {
            r0 = this;
            r0.duration = r1
            return
    }
}
