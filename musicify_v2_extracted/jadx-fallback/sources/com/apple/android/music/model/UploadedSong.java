package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class UploadedSong extends com.apple.android.music.model.Song {

    @com.google.gson.annotations.SerializedName("aucType")
    protected java.lang.String aucType;

    @com.google.gson.annotations.SerializedName("duration")
    protected long duration;

    @com.google.gson.annotations.SerializedName("postId")
    protected java.lang.String postId;

    @com.google.gson.annotations.SerializedName("postUrl")
    protected java.lang.String postUrl;

    @com.google.gson.annotations.SerializedName("uploadingBrandName")
    protected java.lang.String uploadingBrandName;

    public UploadedSong() {
            r1 = this;
            r0 = 42
            r1.<init>(r0)
            return
    }

    public java.lang.String getAucType() {
            r0 = this;
            java.lang.String r0 = r0.aucType
            return r0
    }

    @Override // com.apple.android.music.model.Song, com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public float getImageAspectRatio() {
            r0 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            return r0
    }

    @Override // com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.PlaybackItem
    public java.lang.String getNowPlayingSubtitle() {
            r0 = this;
            java.lang.String r0 = r0.artistName
            return r0
    }

    @Override // com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.PlaybackItem
    public long getPlaybackDuration() {
            r2 = this;
            long r0 = r2.duration
            return r0
    }

    @Override // com.apple.android.music.model.Song, com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public int getPosition() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.Song, com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getSecondarySubTitle() {
            r1 = this;
            java.lang.String r0 = super.getSecondarySubTitle()
            if (r0 == 0) goto Lb
            java.lang.String r1 = super.getSecondarySubTitle()
            return r1
        Lb:
            java.lang.String r0 = r1.artistName
            if (r0 == 0) goto L10
            return r0
        L10:
            java.lang.String r1 = r1.name
            return r1
    }

    @Override // com.apple.android.music.model.Song, com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getSubTitle() {
            r1 = this;
            java.lang.String r0 = r1.uploadingBrandName
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r1 = r1.artistName
            return r1
    }

    public java.lang.String getUploadingBrandName() {
            r0 = this;
            java.lang.String r0 = r0.uploadingBrandName
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getUrl() {
            r0 = this;
            java.lang.String r0 = r0.postUrl
            return r0
    }

    @Override // com.apple.android.music.model.Song, com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.PlaybackItem
    public boolean hasVideo() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.PlaybackItem
    public boolean requiresSubscriptionForPlayback() {
            r0 = this;
            r0 = 0
            return r0
    }
}
