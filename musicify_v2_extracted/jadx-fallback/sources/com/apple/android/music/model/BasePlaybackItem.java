package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class BasePlaybackItem extends com.apple.android.music.model.BaseContentItem implements com.apple.android.music.model.PlaybackItem {
    private static final float POPULARITY_THRESHOLD = 0.7f;

    @com.google.gson.annotations.SerializedName("shouldBookmarkPlayPosition")
    private boolean bookmarkPlayPosition;
    protected long cloudId;
    private java.lang.String cloudLibraryUniversalId;

    @com.google.gson.annotations.SerializedName("collectionId")
    protected java.lang.String collectionId;

    @com.google.gson.annotations.SerializedName("collectionName")
    protected java.lang.String collectionName;
    private java.lang.String containerId;

    @com.google.gson.annotations.SerializedName("contentRatingsBySystem")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.ContentRatingsTypeAdapter.class)
    protected com.apple.android.music.model.ContentRating contentRating;
    private java.lang.String customLyrics;

    @com.google.gson.annotations.SerializedName("discNumber")
    public int discNumber;
    private java.lang.String downloadLocation;
    private java.lang.String downloadParams;
    protected boolean explicit;
    private long fileSize;
    private boolean hasCustomLyrics;

    @com.google.gson.annotations.SerializedName("hasLyrics")
    private boolean hasLyrics;
    private boolean hasTimeSyncedLyrics;
    private long isArtistUploadedContent;
    private boolean isPlaying;
    private boolean isPlaylistEditorialSpatial;
    protected int likeState;
    private long offLineLyricsExpirationDateMillis;
    private java.lang.String offlineLyricsFilePath;
    protected int pinAction;
    private java.util.Map<?, ?> playActivityTrackInfo;
    private int playbackEndPointType;
    private float popularity;
    protected long queueId;
    private int radioLikeState;
    private boolean reportPlayActivity;

    @com.google.gson.annotations.SerializedName("shortUrl")
    protected java.lang.String shortUrl;

    @com.google.gson.annotations.SerializedName("stationProviderName")
    protected java.lang.String stationProviderName;
    private java.lang.String subscriptionStoreId;

    @com.google.gson.annotations.SerializedName("trackNumber")
    public int trackNumber;

    public BasePlaybackItem(int r3) {
            r2 = this;
            r2.<init>(r3)
            r3 = 3
            r2.playbackEndPointType = r3
            r3 = 1
            r2.reportPlayActivity = r3
            r3 = 0
            r2.isPlaying = r3
            java.util.Map r3 = java.util.Collections.EMPTY_MAP
            r2.playActivityTrackInfo = r3
            r0 = 0
            r2.isArtistUploadedContent = r0
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public java.lang.String customLyrics() {
            r0 = this;
            java.lang.String r0 = r0.customLyrics
            return r0
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof com.apple.android.music.model.BasePlaybackItem
            r2 = 0
            if (r1 == 0) goto L18
            com.apple.android.music.model.BasePlaybackItem r4 = (com.apple.android.music.model.BasePlaybackItem) r4
            java.lang.String r3 = r3.f45523id
            if (r3 == 0) goto L18
            java.lang.String r4 = r4.f45523id
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L18
            return r0
        L18:
            return r2
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public int getAlbumDiscNumber() {
            r0 = this;
            int r0 = r0.discNumber
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem
    public java.lang.String getArtistName() {
            r0 = this;
            java.lang.String r0 = r0.artistName
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public java.lang.String getAssetUrl() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getCaption() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public long getCloudId() {
            r2 = this;
            long r0 = r2.cloudId
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public java.lang.String getCloudLibraryUniversalId() {
            r0 = this;
            java.lang.String r0 = r0.cloudLibraryUniversalId
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getCollectionId() {
            r0 = this;
            java.lang.String r0 = r0.collectionId
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public java.lang.String getCollectionName() {
            r0 = this;
            java.lang.String r0 = r0.collectionName
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public java.lang.String getContainerId() {
            r0 = this;
            java.lang.String r0 = r0.containerId
            return r0
    }

    public com.apple.android.music.model.ContentRating getContentRating() {
            r0 = this;
            com.apple.android.music.model.ContentRating r0 = r0.contentRating
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public java.lang.String getDownloadLocation() {
            r0 = this;
            java.lang.String r0 = r0.downloadLocation
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public java.lang.String getDownloadParams() {
            r0 = this;
            java.lang.String r0 = r0.downloadParams
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public long getFileSize() {
            r2 = this;
            long r0 = r2.fileSize
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public int getLikeState() {
            r0 = this;
            int r0 = r0.likeState
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public java.lang.String getNowPlayingSubtitle() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r2.artistName
            if (r1 == 0) goto L14
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L14
            java.lang.String r2 = r2.artistName
            r0.append(r2)
        L14:
            java.lang.String r2 = r0.toString()
            return r2
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public java.lang.String getNowPlayingTitle() {
            r0 = this;
            java.lang.String r0 = r0.name
            return r0
    }

    public com.apple.android.music.model.Offer getOffer() {
            r0 = this;
            com.apple.android.music.model.Offer r0 = r0.offer
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public int getPinAction() {
            r0 = this;
            int r0 = r0.pinAction
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public java.util.Map<?, ?> getPlayActivityTrackInfo() {
            r0 = this;
            java.util.Map<?, ?> r0 = r0.playActivityTrackInfo
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public long getPlaybackDuration() {
            r2 = this;
            com.apple.android.music.model.Offer r2 = r2.offer
            long r0 = r2.duration
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public int getPlaybackEndpointType() {
            r0 = this;
            int r0 = r0.playbackEndPointType
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public float getPopularity() {
            r0 = this;
            float r0 = r0.popularity
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public int getPosition() {
            r0 = this;
            int r0 = r0.trackNumber
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public long getQueueId() {
            r2 = this;
            long r0 = r2.queueId
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public int getRadioLikeState() {
            r0 = this;
            int r0 = r0.radioLikeState
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getShortUrl() {
            r0 = this;
            java.lang.String r0 = r0.shortUrl
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getStationProviderName() {
            r0 = this;
            java.lang.String r0 = r0.stationProviderName
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getSubTitle() {
            r0 = this;
            java.lang.String r0 = r0.collectionName
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public java.lang.String getSubscriptionStoreId() {
            r0 = this;
            java.lang.String r0 = r0.subscriptionStoreId
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public int getTrackNumber() {
            r0 = this;
            int r0 = r0.trackNumber
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean hasCustomLyrics() {
            r0 = this;
            boolean r0 = r0.hasCustomLyrics
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean hasLyrics() {
            r0 = this;
            boolean r0 = r0.hasLyrics
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean hasOfflineLyrics() {
            r1 = this;
            java.lang.String r0 = r1.offlineLyricsFilePath
            if (r0 == 0) goto L19
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L19
            java.io.File r0 = new java.io.File
            java.lang.String r1 = r1.offlineLyricsFilePath
            r0.<init>(r1)
            boolean r1 = r0.exists()
            if (r1 == 0) goto L19
            r1 = 1
            return r1
        L19:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean hasTimeSyncedLyrics() {
            r0 = this;
            boolean r0 = r0.hasTimeSyncedLyrics
            return r0
    }

    public boolean hasVideo() {
            r0 = this;
            r0 = 0
            return r0
    }

    public int hashCode() {
            r1 = this;
            java.lang.String r0 = r1.f45523id
            if (r0 == 0) goto L9
            int r1 = r0.hashCode()
            return r1
        L9:
            int r1 = super.hashCode()
            return r1
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isArtistUploadedContent() {
            r4 = this;
            long r0 = r4.isArtistUploadedContent
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto La
            r4 = 1
            return r4
        La:
            r4 = 0
            return r4
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isAvailable() {
            r1 = this;
            boolean r0 = r1.isArtistUploadedContent()
            if (r0 != 0) goto Lf
            com.apple.android.music.model.Offer r1 = r1.offer
            boolean r1 = r1.available
            if (r1 == 0) goto Ld
            goto Lf
        Ld:
            r1 = 0
            return r1
        Lf:
            r1 = 1
            return r1
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean isContinuousPlayback() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isExplicit() {
            r2 = this;
            com.apple.android.music.model.ContentRating r0 = r2.contentRating
            if (r0 == 0) goto L15
            boolean r0 = r0.isExplicit()
            if (r0 == 0) goto L15
            boolean r0 = r2.explicit
            com.apple.android.music.model.ContentRating r1 = r2.contentRating
            boolean r1 = r1.isExplicit()
            r0 = r0 | r1
            r2.explicit = r0
        L15:
            boolean r2 = r2.explicit
            return r2
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean isLiveRadio() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean isOfflineLyricsExpired() {
            r4 = this;
            long r0 = java.lang.System.currentTimeMillis()
            long r2 = r4.offlineLyricsExpirationDateMillis()
            int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r4 > 0) goto Le
            r4 = 1
            return r4
        Le:
            r4 = 0
            return r4
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isPinned() {
            r0 = this;
            int r0 = r0.getPinAction()
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isPlayableContent() {
            r0 = this;
            com.apple.android.music.model.Offer r0 = r0.offer
            boolean r0 = r0.available
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isPlaying() {
            r0 = this;
            boolean r0 = r0.isPlaying
            return r0
    }

    public boolean isPlaylistEditorialSpatial() {
            r0 = this;
            boolean r0 = r0.isPlaylistEditorialSpatial
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isPopular() {
            r1 = this;
            float r1 = r1.popularity
            r0 = 1060320051(0x3f333333, float:0.7)
            int r1 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r1 < 0) goto Lb
            r1 = 1
            return r1
        Lb:
            r1 = 0
            return r1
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
            long r0 = r2.offLineLyricsExpirationDateMillis
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public java.lang.String offlineLyricsFilePath() {
            r0 = this;
            java.lang.String r0 = r0.offlineLyricsFilePath
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem
    public void overwriteLibraryDataFrom(com.apple.android.music.model.BaseContentItem r3) {
            r2 = this;
            super.overwriteLibraryDataFrom(r3)
            boolean r0 = r3 instanceof com.apple.android.music.model.BasePlaybackItem
            if (r0 == 0) goto L2c
            com.apple.android.music.model.BasePlaybackItem r3 = (com.apple.android.music.model.BasePlaybackItem) r3
            int r0 = r3.getLikeState()
            r2.setLikeState(r0)
            long r0 = r3.getCloudId()
            r2.setCloudId(r0)
            java.lang.String r0 = r3.getDownloadLocation()
            r2.setDownloadLocation(r0)
            java.lang.String r0 = r3.getDownloadParams()
            r2.setDownloadParams(r0)
            int r3 = r3.getPlaybackEndpointType()
            r2.setPlaybackEndPointType(r3)
        L2c:
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean requiresSubscriptionForPlayback() {
            r0 = this;
            r0 = 1
            return r0
    }

    public void setAssetRootDir(java.lang.String r1) {
            r0 = this;
            r0.assetRootDir = r1
            return
    }

    public void setAvailable(boolean r1) {
            r0 = this;
            com.apple.android.music.model.Offer r0 = r0.offer
            r0.available = r1
            return
    }

    public void setBookmarkPlayPosition(boolean r1) {
            r0 = this;
            r0.bookmarkPlayPosition = r1
            return
    }

    public void setCloudId(long r1) {
            r0 = this;
            r0.cloudId = r1
            return
    }

    public void setCloudLibraryUniversalId(java.lang.String r1) {
            r0 = this;
            r0.cloudLibraryUniversalId = r1
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setCollectionId(java.lang.String r1) {
            r0 = this;
            r0.collectionId = r1
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setCollectionName(java.lang.String r1) {
            r0 = this;
            r0.collectionName = r1
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setContainerId(java.lang.String r1) {
            r0 = this;
            r0.containerId = r1
            return
    }

    public void setContentRating(com.apple.android.music.model.ContentRating r1) {
            r0 = this;
            r0.contentRating = r1
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setCustomLyrics(java.lang.String r1) {
            r0 = this;
            r0.customLyrics = r1
            return
    }

    public void setDownloadLocation(java.lang.String r1) {
            r0 = this;
            r0.downloadLocation = r1
            return
    }

    public void setDownloadParams(java.lang.String r1) {
            r0 = this;
            r0.downloadParams = r1
            return
    }

    public void setExplicit(boolean r1) {
            r0 = this;
            r0.explicit = r1
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setExplicitContent(boolean r1) {
            r0 = this;
            r0.explicit = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setFileSize(long r1) {
            r0 = this;
            r0.fileSize = r1
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setHasCustomLyrics(boolean r1) {
            r0 = this;
            r0.hasCustomLyrics = r1
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setHasLyrics(boolean r1) {
            r0 = this;
            r0.hasLyrics = r1
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setHasTimeSyncedLyrics(boolean r1) {
            r0 = this;
            r0.hasTimeSyncedLyrics = r1
            return
    }

    public void setIsArtistUploadedContent(long r1) {
            r0 = this;
            r0.isArtistUploadedContent = r1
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

    @Override // com.apple.android.music.model.BaseContentItem
    public void setLikeState(int r1) {
            r0 = this;
            r0.likeState = r1
            r1 = 0
            r0.notifyPropertyChanged(r1)
            return
    }

    public void setOffer(com.apple.android.music.model.Offer r1) {
            r0 = this;
            r0.offer = r1
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setOfflineLyricsExpirationDateMillis(long r1) {
            r0 = this;
            r0.offLineLyricsExpirationDateMillis = r1
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setOfflineLyricsFilePath(java.lang.String r1) {
            r0 = this;
            r0.offlineLyricsFilePath = r1
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem
    public void setPinAction(int r1) {
            r0 = this;
            r0.pinAction = r1
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setPlayActivityTrackInfo(java.util.Map<?, ?> r1) {
            r0 = this;
            r0.playActivityTrackInfo = r1
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setPlaybackDuration(long r1) {
            r0 = this;
            com.apple.android.music.model.Offer r0 = r0.offer
            r0.duration = r1
            return
    }

    public void setPlaybackEndPointType(int r1) {
            r0 = this;
            r0.playbackEndPointType = r1
            return
    }

    public void setPlaybackEndpointType(int r1) {
            r0 = this;
            r0.playbackEndPointType = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setPlaying(boolean r1) {
            r0 = this;
            super.setPlaying(r1)
            r0.isPlaying = r1
            r1 = 244(0xf4, float:3.42E-43)
            r0.notifyPropertyChanged(r1)
            return
    }

    public void setPlaylistEditorialSpatial(boolean r1) {
            r0 = this;
            r0.isPlaylistEditorialSpatial = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setPopularity(float r1) {
            r0 = this;
            r0.popularity = r1
            r1 = 335(0x14f, float:4.7E-43)
            r0.notifyPropertyChanged(r1)
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setQueueId(long r1) {
            r0 = this;
            r0.queueId = r1
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setRadioLikeState(int r1) {
            r0 = this;
            r0.radioLikeState = r1
            r1 = 0
            r0.notifyPropertyChanged(r1)
            return
    }

    public void setReportPlayActivity(boolean r1) {
            r0 = this;
            r0.reportPlayActivity = r1
            return
    }

    public void setShortUrl(java.lang.String r1) {
            r0 = this;
            r0.shortUrl = r1
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setStationProviderName(java.lang.String r1) {
            r0 = this;
            r0.stationProviderName = r1
            return
    }

    public void setSubscriptionStoreId(java.lang.String r1) {
            r0 = this;
            r0.subscriptionStoreId = r1
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setTitle(java.lang.String r1) {
            r0 = this;
            r0.name = r1
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setTrackNumber(int r1) {
            r0 = this;
            r0.trackNumber = r1
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setUrl(java.lang.String r1) {
            r0 = this;
            r0.url = r1
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean shouldBookmarkPlayPosition() {
            r0 = this;
            boolean r0 = r0.bookmarkPlayPosition
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean shouldReportPlayActivity() {
            r0 = this;
            boolean r0 = r0.reportPlayActivity
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem
    public void uniteDataFrom(com.apple.android.music.model.BaseContentItem r5) {
            r4 = this;
            super.uniteDataFrom(r5)
            boolean r0 = r5 instanceof com.apple.android.music.model.BasePlaybackItem
            if (r0 == 0) goto L47
            com.apple.android.music.model.BasePlaybackItem r5 = (com.apple.android.music.model.BasePlaybackItem) r5
            int r0 = r5.getLikeState()
            if (r0 == 0) goto L16
            int r0 = r5.getLikeState()
            r4.setLikeState(r0)
        L16:
            long r0 = r5.getCloudId()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L27
            long r0 = r5.getCloudId()
            r4.setCloudId(r0)
        L27:
            java.lang.String r0 = r5.getDownloadLocation()
            if (r0 == 0) goto L34
            java.lang.String r0 = r5.getDownloadLocation()
            r4.setDownloadLocation(r0)
        L34:
            java.lang.String r0 = r5.getDownloadParams()
            if (r0 == 0) goto L41
            java.lang.String r0 = r5.getDownloadParams()
            r4.setDownloadParams(r0)
        L41:
            java.lang.String r5 = r5.subscriptionStoreId
            if (r5 == 0) goto L47
            r4.subscriptionStoreId = r5
        L47:
            return
    }
}
