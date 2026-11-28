package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface PlaybackItem extends com.apple.android.music.model.CollectionItemView {
    @Override // com.apple.android.music.model.CollectionItemView, androidx.databinding.h
    /* synthetic */ void addOnPropertyChangedCallback(androidx.databinding.h.a r1);

    java.lang.String customLyrics();

    int getAlbumDiscNumber();

    java.lang.String getArtistName();

    java.lang.String getAssetRootDir();

    java.lang.String getAssetUrl();

    long getCloudId();

    java.lang.String getCloudLibraryUniversalId();

    java.lang.String getCollectionName();

    java.lang.String getContainerId();

    java.lang.String getDownloadLocation();

    java.lang.String getDownloadParams();

    java.lang.String getNowPlayingSubtitle();

    java.lang.String getNowPlayingTitle();

    long getPersistentId();

    java.util.Map<?, ?> getPlayActivityTrackInfo();

    long getPlaybackDuration();

    int getPlaybackEndpointType();

    long getQueueId();

    int getRadioLikeState();

    java.lang.String getRadioStationId();

    @Override // com.apple.android.music.model.CollectionItemView
    java.lang.String getStationProviderName();

    java.lang.String getSubscriptionStoreId();

    int getTrackNumber();

    boolean hasCustomLyrics();

    boolean hasLyrics();

    boolean hasOfflineLyrics();

    boolean hasTimeSyncedLyrics();

    boolean hasVideo();

    @Override // com.apple.android.music.model.CollectionItemView
    boolean isAvailable();

    boolean isContinuousPlayback();

    boolean isLiveRadio();

    boolean isOfflineLyricsExpired();

    @Override // com.apple.android.music.model.CollectionItemView
    boolean isPlaying();

    boolean isVocalAttenuationAllowed();

    long offlineLyricsExpirationDateMillis();

    java.lang.String offlineLyricsFilePath();

    @Override // com.apple.android.music.model.CollectionItemView, androidx.databinding.h
    /* synthetic */ void removeOnPropertyChangedCallback(androidx.databinding.h.a r1);

    boolean requiresSubscriptionForPlayback();

    void setArtistId(java.lang.String r1);

    void setArtistName(java.lang.String r1);

    void setCollectionId(java.lang.String r1);

    void setCollectionName(java.lang.String r1);

    void setContainerId(java.lang.String r1);

    void setCustomLyrics(java.lang.String r1);

    void setExplicitContent(boolean r1);

    void setHasCustomLyrics(boolean r1);

    void setHasLyrics(boolean r1);

    void setHasTimeSyncedLyrics(boolean r1);

    void setId(java.lang.String r1);

    void setIsContinuousPlayback(boolean r1);

    void setIsLiveRadio(boolean r1);

    void setIsVocalAttenuationAllowed(boolean r1);

    void setOfflineLyricsExpirationDateMillis(long r1);

    void setOfflineLyricsFilePath(java.lang.String r1);

    void setPersistentId(long r1);

    void setPlayActivityTrackInfo(java.util.Map<?, ?> r1);

    void setPlaybackDuration(long r1);

    void setQueueId(long r1);

    void setRadioLikeState(int r1);

    void setRadioStationId(java.lang.String r1);

    void setStationProviderName(java.lang.String r1);

    void setTrackNumber(int r1);

    boolean shouldBookmarkPlayPosition();

    boolean shouldReportPlayActivity();
}
