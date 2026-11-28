.class public Lcom/apple/android/music/model/RadioStation;
.super Lcom/apple/android/music/model/BaseContentItem;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/model/PlaybackItem;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/model/RadioStation$StreamType;,
        Lcom/apple/android/music/model/RadioStation$StationType;
    }
.end annotation


# static fields
.field private static final DEFAULT_EPISODE_NUM:I = -0x1

.field public static final EPISODE:Ljava/lang/String; = "Episode"

.field public static final STATION_TYPE_HLS:I = 0x5

.field private static final WIDEVINE_DRM:Ljava/lang/String; = "widevine"


# instance fields
.field private airTime:Lcom/apple/android/music/model/AirTime;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "airTime"
    .end annotation
.end field

.field private containerId:Ljava/lang/String;

.field protected contentRating:Lcom/apple/android/music/model/ContentRating;
    .annotation runtime Lcom/google/gson/annotations/JsonAdapter;
        value = Lcom/apple/android/music/typeadapter/ContentRatingsTypeAdapter;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "contentRatingsBySystem"
    .end annotation
.end field

.field private episodeNumber:I
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "episodeNumber"
    .end annotation
.end field

.field protected explicit:Z

.field private hashId:Ljava/lang/String;

.field isLikeEnabled:Z

.field private isLiveEventNow:Z

.field protected isLiveRadio:Z
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "isLive"
    .end annotation
.end field

.field private isMediaKindVideo:Z

.field private mediaKind:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "mediaKind"
    .end annotation
.end field

.field private playActivityTrackInfo:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "**>;"
        }
    .end annotation
.end field

.field private radioStationTypeId:I
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "radioStationTypeId"
    .end annotation
.end field

.field private stationProviderName:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "stationProviderName"
    .end annotation
.end field

.field private streamType:Lcom/apple/android/music/model/RadioStation$StreamType;

.field private streamingRadioSubType:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "streamingRadioSubType"
    .end annotation
.end field

.field private supportedDrms:Ljava/util/List;
    .annotation runtime Lcom/google/gson/annotations/JsonAdapter;
        value = Lcom/apple/android/music/typeadapter/SupportedDrmsTypeAdapter;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "supportedDrms"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const/16 v0, 0x9

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/apple/android/music/model/BaseContentItem;-><init>(I)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 7
    .line 8
    iput-object v0, p0, Lcom/apple/android/music/model/RadioStation;->playActivityTrackInfo:Ljava/util/Map;

    .line 9
    .line 10
    const/4 v0, -0x1

    .line 11
    iput v0, p0, Lcom/apple/android/music/model/RadioStation;->episodeNumber:I

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    iput-boolean v0, p0, Lcom/apple/android/music/model/RadioStation;->isLiveRadio:Z

    .line 15
    .line 16
    iput-boolean v0, p0, Lcom/apple/android/music/model/RadioStation;->isLiveEventNow:Z

    .line 17
    .line 18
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

.method public getAirTime()Lcom/apple/android/music/model/AirTime;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/RadioStation;->airTime:Lcom/apple/android/music/model/AirTime;

    .line 2
    .line 3
    return-object p0
.end method

.method public getAlbumDiscNumber()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getArtistName()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getAssetUrl()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getCaption()Ljava/lang/String;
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
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public getContainerId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/RadioStation;->containerId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getDescription()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->notes:Lcom/apple/android/music/model/Notes;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/model/Notes;->getStandardNotes()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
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

.method public getEpisodeNumber()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/RadioStation;->episodeNumber:I

    .line 2
    .line 3
    return p0
.end method

.method public getHashId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/RadioStation;->hashId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getIsMediaKindVideo()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/model/RadioStation;->isMediaKindVideo:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/model/RadioStation;->mediaKind:Ljava/lang/String;

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    const-string v0, "video"

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return p0

    .line 20
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 21
    return p0
.end method

.method public getNowPlayingSubtitle()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/model/RadioStation;->getStationProviderName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public getNowPlayingTitle()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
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
    iget-object p0, p0, Lcom/apple/android/music/model/RadioStation;->playActivityTrackInfo:Ljava/util/Map;

    .line 2
    .line 3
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
    const/4 p0, 0x3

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

.method public getRadioStationTypeId()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/RadioStation;->radioStationTypeId:I

    .line 2
    .line 3
    return p0
.end method

.method public getShortUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getStationProviderName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/RadioStation;->stationProviderName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getStreamType()Lcom/apple/android/music/model/RadioStation$StreamType;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/RadioStation;->streamType:Lcom/apple/android/music/model/RadioStation$StreamType;

    .line 2
    .line 3
    return-object p0
.end method

.method public getStreamingRadioSubType()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/RadioStation;->streamingRadioSubType:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSubTitle()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/model/RadioStation;->isLiveRadio()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/model/BaseContentItem;->notes:Lcom/apple/android/music/model/Notes;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/apple/android/music/model/Notes;->getTagline()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move-object v0, v1

    .line 18
    :goto_0
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_2

    .line 23
    .line 24
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->notes:Lcom/apple/android/music/model/Notes;

    .line 25
    .line 26
    if-eqz p0, :cond_1

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/apple/android/music/model/Notes;->getShortNotes()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0

    .line 33
    :cond_1
    return-object v1

    .line 34
    :cond_2
    return-object v0
.end method

.method public getSubscriptionStoreId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSupportedDrms()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/RadioStation;->supportedDrms:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getTrackNumber()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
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

.method public hasWidevineEncryption()Z
    .locals 3

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/RadioStation;->supportedDrms:Ljava/util/List;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-nez p0, :cond_0

    .line 5
    .line 6
    return v0

    .line 7
    :cond_0
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    :cond_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_2

    .line 16
    .line 17
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Ljava/lang/String;

    .line 22
    .line 23
    const-string v2, "widevine"

    .line 24
    .line 25
    invoke-virtual {v1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    const/4 p0, 0x1

    .line 32
    return p0

    .line 33
    :cond_2
    return v0
.end method

.method public isAvailable()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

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

.method public isDownloaded()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public isExplicit()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/RadioStation;->contentRating:Lcom/apple/android/music/model/ContentRating;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/model/ContentRating;->isExplicit()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-boolean v0, p0, Lcom/apple/android/music/model/RadioStation;->explicit:Z

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/model/RadioStation;->contentRating:Lcom/apple/android/music/model/ContentRating;

    .line 14
    .line 15
    invoke-virtual {v1}, Lcom/apple/android/music/model/ContentRating;->isExplicit()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    or-int/2addr v0, v1

    .line 20
    iput-boolean v0, p0, Lcom/apple/android/music/model/RadioStation;->explicit:Z

    .line 21
    .line 22
    :cond_0
    iget-boolean p0, p0, Lcom/apple/android/music/model/RadioStation;->explicit:Z

    .line 23
    .line 24
    return p0
.end method

.method public isInLibrary()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public isLikeEnabled()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/RadioStation;->isLikeEnabled:Z

    .line 2
    .line 3
    return p0
.end method

.method public isLiveEventNow()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/RadioStation;->isLiveEventNow:Z

    .line 2
    .line 3
    return p0
.end method

.method public isLiveRadio()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/RadioStation;->streamType:Lcom/apple/android/music/model/RadioStation$StreamType;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/model/RadioStation$StreamType;->HLS:Lcom/apple/android/music/model/RadioStation$StreamType;

    .line 4
    .line 5
    if-eq v0, v1, :cond_1

    .line 6
    .line 7
    iget-boolean p0, p0, Lcom/apple/android/music/model/RadioStation;->isLiveRadio:Z

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return p0

    .line 14
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 15
    return p0
.end method

.method public isOfflineLyricsExpired()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public isPlayableContent()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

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
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/RadioStation;->streamType:Lcom/apple/android/music/model/RadioStation$StreamType;

    .line 2
    .line 3
    sget-object v0, Lcom/apple/android/music/model/RadioStation$StreamType;->HLS:Lcom/apple/android/music/model/RadioStation$StreamType;

    .line 4
    .line 5
    if-eq p0, v0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public setAirTime(Lcom/apple/android/music/model/AirTime;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/RadioStation;->airTime:Lcom/apple/android/music/model/AirTime;

    .line 2
    .line 3
    return-void
.end method

.method public setArtistName(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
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
    iput-object p1, p0, Lcom/apple/android/music/model/RadioStation;->containerId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setCustomLyrics(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public setEpisodeNumber(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, -0x1

    .line 9
    :goto_0
    iput p1, p0, Lcom/apple/android/music/model/RadioStation;->episodeNumber:I

    .line 10
    .line 11
    return-void
.end method

.method public setExplicitContent(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/RadioStation;->explicit:Z

    .line 2
    .line 3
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

.method public setHashId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/RadioStation;->hashId:Ljava/lang/String;

    .line 2
    .line 3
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
    iput-boolean p1, p0, Lcom/apple/android/music/model/RadioStation;->isLiveRadio:Z

    .line 2
    .line 3
    return-void
.end method

.method public setIsMediaKindVideo(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/RadioStation;->isMediaKindVideo:Z

    .line 2
    .line 3
    return-void
.end method

.method public setIsVocalAttenuationAllowed(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public setLikeEnabled(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/RadioStation;->isLikeEnabled:Z

    .line 2
    .line 3
    return-void
.end method

.method public setLiveEventNow(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/RadioStation;->isLiveEventNow:Z

    .line 2
    .line 3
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
    iput-object p1, p0, Lcom/apple/android/music/model/RadioStation;->playActivityTrackInfo:Ljava/util/Map;

    .line 2
    .line 3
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

.method public setRadioStationTypeId(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/model/RadioStation;->radioStationTypeId:I

    .line 2
    .line 3
    return-void
.end method

.method public setStationProviderName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/RadioStation;->stationProviderName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setStreamType(Lcom/apple/android/music/model/RadioStation$StreamType;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/RadioStation;->streamType:Lcom/apple/android/music/model/RadioStation$StreamType;

    .line 2
    .line 3
    return-void
.end method

.method public setStreamingRadioSubType(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/RadioStation;->streamingRadioSubType:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setSupportedDrms(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/RadioStation;->supportedDrms:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setTrackNumber(I)V
    .locals 0

    .line 1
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
    const/4 p0, 0x1

    .line 2
    return p0
.end method
