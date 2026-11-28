package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class Work extends com.apple.android.music.model.BaseContentItem implements com.apple.android.music.model.PlaybackItem {
    private java.lang.String composerName;
    private java.lang.String containerId;

    public Work() {
            r1 = this;
            r0 = 35
            r1.<init>(r0)
            return
    }

    public Work(com.apple.android.music.model.CollectionItemView r2) {
            r1 = this;
            r0 = 35
            r1.<init>(r0)
            java.lang.String r0 = r2.getWorkName()
            r1.setTitle(r0)
            java.lang.String r0 = r2.getDescription()
            r1.setSubTitle(r0)
            java.lang.String r0 = r2.getWorkArtistName()
            r1.setWorkArtist(r0)
            boolean r2 = r2.isDownloaded()
            r1.setDownloaded(r2)
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public java.lang.String customLyrics() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public int getAlbumDiscNumber() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public java.lang.String getAssetUrl() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public long getCloudId() {
            r2 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public java.lang.String getCloudLibraryUniversalId() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public java.lang.String getCollectionName() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public java.lang.String getContainerId() {
            r0 = this;
            java.lang.String r0 = r0.containerId
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getDescription() {
            r0 = this;
            java.lang.String r0 = r0.composerName
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public java.lang.String getDownloadLocation() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public java.lang.String getDownloadParams() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public java.lang.String getNowPlayingSubtitle() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public java.lang.String getNowPlayingTitle() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public java.util.Map<?, ?> getPlayActivityTrackInfo() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public long getPlaybackDuration() {
            r2 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public int getPlaybackEndpointType() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public long getQueueId() {
            r2 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public int getRadioLikeState() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getSubTitle() {
            r0 = this;
            java.lang.String r0 = r0.composerName
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public java.lang.String getSubscriptionStoreId() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public int getTrackNumber() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getWorkArtistName() {
            r0 = this;
            java.lang.String r0 = r0.artistName
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean hasCustomLyrics() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean hasLyrics() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean hasOfflineLyrics() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean hasTimeSyncedLyrics() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean hasVideo() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean isContinuousPlayback() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean isLiveRadio() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean isOfflineLyricsExpired() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isPlaying() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean isVocalAttenuationAllowed() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public long offlineLyricsExpirationDateMillis() {
            r2 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public java.lang.String offlineLyricsFilePath() {
            r0 = this;
            java.lang.String r0 = ""
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean requiresSubscriptionForPlayback() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setCollectionId(java.lang.String r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setCollectionName(java.lang.String r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setContainerId(java.lang.String r1) {
            r0 = this;
            r0.containerId = r1
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setCustomLyrics(java.lang.String r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setDownloaded(boolean r2) {
            r1 = this;
            boolean r0 = r1.isDownloaded()
            if (r0 == r2) goto Ld
            super.setDownloaded(r2)
            r2 = 0
            r1.notifyPropertyChanged(r2)
        Ld:
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setExplicitContent(boolean r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setHasCustomLyrics(boolean r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setHasLyrics(boolean r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setHasTimeSyncedLyrics(boolean r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setIsContinuousPlayback(boolean r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setIsLiveRadio(boolean r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setIsVocalAttenuationAllowed(boolean r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setOfflineLyricsExpirationDateMillis(long r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setOfflineLyricsFilePath(java.lang.String r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setPlayActivityTrackInfo(java.util.Map<?, ?> r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setPlaybackDuration(long r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setQueueId(long r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setRadioLikeState(int r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setStationProviderName(java.lang.String r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setSubTitle(java.lang.String r1) {
            r0 = this;
            r0.composerName = r1
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setTrackNumber(int r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setWorkArtist(java.lang.String r1) {
            r0 = this;
            r0.artistName = r1
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean shouldBookmarkPlayPosition() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean shouldReportPlayActivity() {
            r0 = this;
            r0 = 0
            return r0
    }
}
