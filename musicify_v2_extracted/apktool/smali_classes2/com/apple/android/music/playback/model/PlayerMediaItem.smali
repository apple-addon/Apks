.class public interface abstract Lcom/apple/android/music/playback/model/PlayerMediaItem;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/os/Parcelable;


# virtual methods
.method public abstract addAssetForFlavor(Ljava/lang/String;Lcom/apple/android/music/playback/model/MediaItemAsset;)V
.end method

.method public abstract assetsRootDir()Ljava/lang/String;
.end method

.method public abstract containerCollaboratorStatus()I
.end method

.method public abstract getAlbumArtistName()Ljava/lang/String;
.end method

.method public abstract getAlbumDiscCount()I
.end method

.method public abstract getAlbumDiscNumber()I
.end method

.method public abstract getAlbumSubscriptionStoreId()Ljava/lang/String;
.end method

.method public abstract getAlbumTitle()Ljava/lang/String;
.end method

.method public abstract getAlbumTrackCount()I
.end method

.method public abstract getAlbumTrackNumber()I
.end method

.method public abstract getArtistName()Ljava/lang/String;
.end method

.method public abstract getArtistSubscriptionStoreId()Ljava/lang/String;
.end method

.method public abstract getArtworkBackgroundColor()I
.end method

.method public abstract getArtworkJoeColors()[Ljava/lang/String;
.end method

.method public abstract getArtworkUrl()Ljava/lang/String;
.end method

.method public abstract getArtworkUrl(II)Ljava/lang/String;
.end method

.method public abstract getAssetUrl()Ljava/lang/String;
.end method

.method public abstract getAssetUrlForPreferredFlavor([Ljava/lang/String;)Landroid/util/Pair;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/String;",
            ")",
            "Landroid/util/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract getAttribution()Ljava/lang/String;
.end method

.method public abstract getAudioTraits()I
.end method

.method public abstract getCloudLibraryUniversalId()Ljava/lang/String;
.end method

.method public abstract getCollectionPersistentId()J
.end method

.method public abstract getComposerName()Ljava/lang/String;
.end method

.method public abstract getCustomLyrics()Ljava/lang/String;
.end method

.method public abstract getDownloadMediaAssetType()I
.end method

.method public abstract getDownloadMediaAssetUrl()Ljava/lang/String;
.end method

.method public abstract getDownloadMediaAssetVariant()I
.end method

.method public abstract getDuration()J
.end method

.method public abstract getEditorialVideos()Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end method

.method public abstract getExplicitContentRating()I
.end method

.method public abstract getGenreName()Ljava/lang/String;
.end method

.method public abstract getLikeState()I
.end method

.method public abstract getPersistentId()J
.end method

.method public abstract getPlaybackEndpointParams()Ljava/lang/String;
.end method

.method public abstract getPlaybackEndpointType()I
.end method

.method public abstract getPlaybackQueryParams()Ljava/lang/String;
.end method

.method public abstract getPlaybackSource()Ljava/lang/String;
.end method

.method public abstract getPlaybackStoreId()Ljava/lang/String;
.end method

.method public abstract getPlaylistItemPersistentId()J
.end method

.method public abstract getPlaylistSubscriptionStoreId()Ljava/lang/String;
.end method

.method public abstract getRadioLikeState()I
.end method

.method public abstract getRadioStationId()Ljava/lang/String;
.end method

.method public abstract getReleaseDate()Ljava/util/Date;
.end method

.method public abstract getReportingAdamId()J
.end method

.method public abstract getSocialProfile()Lcom/apple/android/music/model/SocialProfile;
.end method

.method public abstract getStationProviderName()Ljava/lang/String;
.end method

.method public abstract getStreamType()Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;
.end method

.method public abstract getSubscriptionStoreId()Ljava/lang/String;
.end method

.method public abstract getTitle()Ljava/lang/String;
.end method

.method public abstract getType()I
.end method

.method public abstract getUrl()Ljava/lang/String;
.end method

.method public abstract hasCustomLyrics()Z
.end method

.method public abstract hasDynamicMetadata()Z
.end method

.method public abstract hasLyricsAvailable()Z
.end method

.method public hasOfflineLyrics()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public abstract inLibrary()Z
.end method

.method public abstract isCacheable()Z
.end method

.method public abstract isDownloadedAsset()Z
.end method

.method public abstract isExplicitContent()Z
.end method

.method public abstract isFromCollaborativeContainer()Z
.end method

.method public abstract isFromContinuousPlayback()Z
.end method

.method public abstract isLiveRadio()Z
.end method

.method public abstract isMediaKindVideo()Z
.end method

.method public abstract isPlayableContent()Z
.end method

.method public abstract isRadioEpisode()Z
.end method

.method public abstract isVocalAttenuationAllowed()Z
.end method

.method public offlineLyricsFilePath()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public abstract reactionCount()J
.end method

.method public abstract shouldBookmarkPlayPosition()Z
.end method

.method public abstract shouldShowComposerAsArtist()Z
.end method
