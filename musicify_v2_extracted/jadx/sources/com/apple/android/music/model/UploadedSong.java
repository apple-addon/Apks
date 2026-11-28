package com.apple.android.music.model;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class UploadedSong extends Song {

    @SerializedName("aucType")
    protected String aucType;

    @SerializedName("duration")
    protected long duration;

    @SerializedName("postId")
    protected String postId;

    @SerializedName("postUrl")
    protected String postUrl;

    @SerializedName("uploadingBrandName")
    protected String uploadingBrandName;

    public UploadedSong() {
        super(42);
    }

    public String getAucType() {
        return this.aucType;
    }

    @Override // com.apple.android.music.model.Song, com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public float getImageAspectRatio() {
        return 1.0f;
    }

    @Override // com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.PlaybackItem
    public String getNowPlayingSubtitle() {
        return this.artistName;
    }

    @Override // com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.PlaybackItem
    public long getPlaybackDuration() {
        return this.duration;
    }

    @Override // com.apple.android.music.model.Song, com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public int getPosition() {
        return 0;
    }

    @Override // com.apple.android.music.model.Song, com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getSecondarySubTitle() {
        if (super.getSecondarySubTitle() != null) {
            return super.getSecondarySubTitle();
        }
        String str = this.artistName;
        return str != null ? str : this.name;
    }

    @Override // com.apple.android.music.model.Song, com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getSubTitle() {
        String str = this.uploadingBrandName;
        return str != null ? str : this.artistName;
    }

    public String getUploadingBrandName() {
        return this.uploadingBrandName;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getUrl() {
        return this.postUrl;
    }

    @Override // com.apple.android.music.model.Song, com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.PlaybackItem
    public boolean hasVideo() {
        return false;
    }

    @Override // com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.PlaybackItem
    public boolean requiresSubscriptionForPlayback() {
        return false;
    }
}
