.class public Lcom/apple/android/music/model/Work;
.super Lcom/apple/android/music/model/BaseContentItem;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/model/PlaybackItem;


# instance fields
.field private composerName:Ljava/lang/String;

.field private containerId:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    const/16 v0, 0x23

    .line 1
    invoke-direct {p0, v0}, Lcom/apple/android/music/model/BaseContentItem;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 1

    const/16 v0, 0x23

    .line 2
    invoke-direct {p0, v0}, Lcom/apple/android/music/model/BaseContentItem;-><init>(I)V

    .line 3
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getWorkName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/BaseContentItem;->setTitle(Ljava/lang/String;)V

    .line 4
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getDescription()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/Work;->setSubTitle(Ljava/lang/String;)V

    .line 5
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getWorkArtistName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/Work;->setWorkArtist(Ljava/lang/String;)V

    .line 6
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->isDownloaded()Z

    move-result p1

    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/Work;->setDownloaded(Z)V

    return-void
.end method


# virtual methods
.method public customLyrics()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getAlbumDiscNumber()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getAssetUrl()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getCloudId()J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public getCloudLibraryUniversalId()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getCollectionName()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getContainerId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/Work;->containerId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getDescription()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/Work;->composerName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getDownloadLocation()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getDownloadParams()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getNowPlayingSubtitle()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getNowPlayingTitle()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getPlayActivityTrackInfo()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "**>;"
        }
    .end annotation

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getPlaybackDuration()J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public getPlaybackEndpointType()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getQueueId()J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public getRadioLikeState()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getSubTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/Work;->composerName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSubscriptionStoreId()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getTrackNumber()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getWorkArtistName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->artistName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public hasCustomLyrics()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public hasLyrics()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public hasOfflineLyrics()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public hasTimeSyncedLyrics()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public hasVideo()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public isContinuousPlayback()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public isLiveRadio()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public isOfflineLyricsExpired()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public isPlaying()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public isVocalAttenuationAllowed()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public offlineLyricsExpirationDateMillis()J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public offlineLyricsFilePath()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, ""

    .line 2
    .line 3
    return-object p0
.end method

.method public requiresSubscriptionForPlayback()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public setCollectionId(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public setCollectionName(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public setContainerId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/Work;->containerId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setCustomLyrics(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public setDownloaded(Z)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->isDownloaded()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eq v0, p1, :cond_0

    .line 6
    .line 7
    invoke-super {p0, p1}, Lcom/apple/android/music/model/BaseContentItem;->setDownloaded(Z)V

    .line 8
    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public setExplicitContent(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public setHasCustomLyrics(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public setHasLyrics(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public setHasTimeSyncedLyrics(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public setIsContinuousPlayback(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public setIsLiveRadio(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public setIsVocalAttenuationAllowed(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public setOfflineLyricsExpirationDateMillis(J)V
    .locals 0

    .line 1
    return-void
.end method

.method public setOfflineLyricsFilePath(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public setPlayActivityTrackInfo(Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "**>;)V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public setPlaybackDuration(J)V
    .locals 0

    .line 1
    return-void
.end method

.method public setQueueId(J)V
    .locals 0

    .line 1
    return-void
.end method

.method public setRadioLikeState(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public setStationProviderName(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public setSubTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/Work;->composerName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setTrackNumber(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public setWorkArtist(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/BaseContentItem;->artistName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public shouldBookmarkPlayPosition()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public shouldReportPlayActivity()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method
