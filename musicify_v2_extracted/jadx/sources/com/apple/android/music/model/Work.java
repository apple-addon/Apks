package com.apple.android.music.model;

import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class Work extends BaseContentItem implements PlaybackItem {
    private String composerName;
    private String containerId;

    public Work() {
        super(35);
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public String customLyrics() {
        return null;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public int getAlbumDiscNumber() {
        return 0;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public String getAssetUrl() {
        return null;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public long getCloudId() {
        return 0L;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public String getCloudLibraryUniversalId() {
        return null;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public String getCollectionName() {
        return null;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public String getContainerId() {
        return this.containerId;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getDescription() {
        return this.composerName;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public String getDownloadLocation() {
        return null;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public String getDownloadParams() {
        return null;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public String getNowPlayingSubtitle() {
        return null;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public String getNowPlayingTitle() {
        return null;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public Map<?, ?> getPlayActivityTrackInfo() {
        return null;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public long getPlaybackDuration() {
        return 0L;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public int getPlaybackEndpointType() {
        return 0;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public long getQueueId() {
        return 0L;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public int getRadioLikeState() {
        return 0;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getSubTitle() {
        return this.composerName;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public String getSubscriptionStoreId() {
        return null;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public int getTrackNumber() {
        return 0;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getWorkArtistName() {
        return this.artistName;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean hasCustomLyrics() {
        return false;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean hasLyrics() {
        return false;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean hasOfflineLyrics() {
        return false;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean hasTimeSyncedLyrics() {
        return false;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean hasVideo() {
        return false;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean isContinuousPlayback() {
        return false;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean isLiveRadio() {
        return false;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean isOfflineLyricsExpired() {
        return false;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isPlaying() {
        return false;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean isVocalAttenuationAllowed() {
        return false;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public long offlineLyricsExpirationDateMillis() {
        return 0L;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public String offlineLyricsFilePath() {
        return "";
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean requiresSubscriptionForPlayback() {
        return false;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setContainerId(String str) {
        this.containerId = str;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setDownloaded(boolean z10) {
        if (isDownloaded() != z10) {
            super.setDownloaded(z10);
            notifyPropertyChanged(0);
        }
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setSubTitle(String str) {
        this.composerName = str;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setWorkArtist(String str) {
        this.artistName = str;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean shouldBookmarkPlayPosition() {
        return false;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean shouldReportPlayActivity() {
        return false;
    }

    public Work(CollectionItemView collectionItemView) {
        super(35);
        setTitle(collectionItemView.getWorkName());
        setSubTitle(collectionItemView.getDescription());
        setWorkArtist(collectionItemView.getWorkArtistName());
        setDownloaded(collectionItemView.isDownloaded());
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setCollectionId(String str) {
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setCollectionName(String str) {
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setCustomLyrics(String str) {
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setExplicitContent(boolean z10) {
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setHasCustomLyrics(boolean z10) {
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setHasLyrics(boolean z10) {
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setHasTimeSyncedLyrics(boolean z10) {
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setIsContinuousPlayback(boolean z10) {
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setIsLiveRadio(boolean z10) {
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setIsVocalAttenuationAllowed(boolean z10) {
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setOfflineLyricsExpirationDateMillis(long j10) {
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setOfflineLyricsFilePath(String str) {
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setPlayActivityTrackInfo(Map<?, ?> map) {
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setPlaybackDuration(long j10) {
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setQueueId(long j10) {
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setRadioLikeState(int i10) {
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setStationProviderName(String str) {
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setTrackNumber(int i10) {
    }
}
