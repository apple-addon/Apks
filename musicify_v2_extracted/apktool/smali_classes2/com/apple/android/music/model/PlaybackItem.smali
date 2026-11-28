.class public interface abstract Lcom/apple/android/music/model/PlaybackItem;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/model/CollectionItemView;


# virtual methods
.method public abstract synthetic addOnPropertyChangedCallback(Landroidx/databinding/h$a;)V
.end method

.method public abstract customLyrics()Ljava/lang/String;
.end method

.method public abstract getAlbumDiscNumber()I
.end method

.method public abstract getArtistName()Ljava/lang/String;
.end method

.method public abstract getAssetRootDir()Ljava/lang/String;
.end method

.method public abstract getAssetUrl()Ljava/lang/String;
.end method

.method public abstract getCloudId()J
.end method

.method public abstract getCloudLibraryUniversalId()Ljava/lang/String;
.end method

.method public abstract getCollectionName()Ljava/lang/String;
.end method

.method public abstract getContainerId()Ljava/lang/String;
.end method

.method public abstract getDownloadLocation()Ljava/lang/String;
.end method

.method public abstract getDownloadParams()Ljava/lang/String;
.end method

.method public abstract getNowPlayingSubtitle()Ljava/lang/String;
.end method

.method public abstract getNowPlayingTitle()Ljava/lang/String;
.end method

.method public abstract getPersistentId()J
.end method

.method public abstract getPlayActivityTrackInfo()Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "**>;"
        }
    .end annotation
.end method

.method public abstract getPlaybackDuration()J
.end method

.method public abstract getPlaybackEndpointType()I
.end method

.method public abstract getQueueId()J
.end method

.method public abstract getRadioLikeState()I
.end method

.method public abstract getRadioStationId()Ljava/lang/String;
.end method

.method public abstract getStationProviderName()Ljava/lang/String;
.end method

.method public abstract getSubscriptionStoreId()Ljava/lang/String;
.end method

.method public abstract getTrackNumber()I
.end method

.method public abstract hasCustomLyrics()Z
.end method

.method public abstract hasLyrics()Z
.end method

.method public abstract hasOfflineLyrics()Z
.end method

.method public abstract hasTimeSyncedLyrics()Z
.end method

.method public abstract hasVideo()Z
.end method

.method public abstract isAvailable()Z
.end method

.method public abstract isContinuousPlayback()Z
.end method

.method public abstract isLiveRadio()Z
.end method

.method public abstract isOfflineLyricsExpired()Z
.end method

.method public abstract isPlaying()Z
.end method

.method public abstract isVocalAttenuationAllowed()Z
.end method

.method public abstract offlineLyricsExpirationDateMillis()J
.end method

.method public abstract offlineLyricsFilePath()Ljava/lang/String;
.end method

.method public abstract synthetic removeOnPropertyChangedCallback(Landroidx/databinding/h$a;)V
.end method

.method public abstract requiresSubscriptionForPlayback()Z
.end method

.method public abstract setArtistId(Ljava/lang/String;)V
.end method

.method public abstract setArtistName(Ljava/lang/String;)V
.end method

.method public abstract setCollectionId(Ljava/lang/String;)V
.end method

.method public abstract setCollectionName(Ljava/lang/String;)V
.end method

.method public abstract setContainerId(Ljava/lang/String;)V
.end method

.method public abstract setCustomLyrics(Ljava/lang/String;)V
.end method

.method public abstract setExplicitContent(Z)V
.end method

.method public abstract setHasCustomLyrics(Z)V
.end method

.method public abstract setHasLyrics(Z)V
.end method

.method public abstract setHasTimeSyncedLyrics(Z)V
.end method

.method public abstract setId(Ljava/lang/String;)V
.end method

.method public abstract setIsContinuousPlayback(Z)V
.end method

.method public abstract setIsLiveRadio(Z)V
.end method

.method public abstract setIsVocalAttenuationAllowed(Z)V
.end method

.method public abstract setOfflineLyricsExpirationDateMillis(J)V
.end method

.method public abstract setOfflineLyricsFilePath(Ljava/lang/String;)V
.end method

.method public abstract setPersistentId(J)V
.end method

.method public abstract setPlayActivityTrackInfo(Ljava/util/Map;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "**>;)V"
        }
    .end annotation
.end method

.method public abstract setPlaybackDuration(J)V
.end method

.method public abstract setQueueId(J)V
.end method

.method public abstract setRadioLikeState(I)V
.end method

.method public abstract setRadioStationId(Ljava/lang/String;)V
.end method

.method public abstract setStationProviderName(Ljava/lang/String;)V
.end method

.method public abstract setTrackNumber(I)V
.end method

.method public abstract shouldBookmarkPlayPosition()Z
.end method

.method public abstract shouldReportPlayActivity()Z
.end method
