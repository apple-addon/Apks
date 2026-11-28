.class public abstract Lcom/apple/android/music/model/BasePlaybackItem;
.super Lcom/apple/android/music/model/BaseContentItem;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/model/PlaybackItem;


# static fields
.field private static final POPULARITY_THRESHOLD:F = 0.7f


# instance fields
.field private bookmarkPlayPosition:Z
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "shouldBookmarkPlayPosition"
    .end annotation
.end field

.field protected cloudId:J

.field private cloudLibraryUniversalId:Ljava/lang/String;

.field protected collectionId:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "collectionId"
    .end annotation
.end field

.field protected collectionName:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "collectionName"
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

.field private customLyrics:Ljava/lang/String;

.field public discNumber:I
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "discNumber"
    .end annotation
.end field

.field private downloadLocation:Ljava/lang/String;

.field private downloadParams:Ljava/lang/String;

.field protected explicit:Z

.field private fileSize:J

.field private hasCustomLyrics:Z

.field private hasLyrics:Z
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "hasLyrics"
    .end annotation
.end field

.field private hasTimeSyncedLyrics:Z

.field private isArtistUploadedContent:J

.field private isPlaying:Z

.field private isPlaylistEditorialSpatial:Z

.field protected likeState:I

.field private offLineLyricsExpirationDateMillis:J

.field private offlineLyricsFilePath:Ljava/lang/String;

.field protected pinAction:I

.field private playActivityTrackInfo:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "**>;"
        }
    .end annotation
.end field

.field private playbackEndPointType:I

.field private popularity:F

.field protected queueId:J

.field private radioLikeState:I

.field private reportPlayActivity:Z

.field protected shortUrl:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "shortUrl"
    .end annotation
.end field

.field protected stationProviderName:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "stationProviderName"
    .end annotation
.end field

.field private subscriptionStoreId:Ljava/lang/String;

.field public trackNumber:I
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "trackNumber"
    .end annotation
.end field


# direct methods
.method public constructor <init>(I)V
    .locals 2

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/model/BaseContentItem;-><init>(I)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x3

    .line 5
    iput p1, p0, Lcom/apple/android/music/model/BasePlaybackItem;->playbackEndPointType:I

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    iput-boolean p1, p0, Lcom/apple/android/music/model/BasePlaybackItem;->reportPlayActivity:Z

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    iput-boolean p1, p0, Lcom/apple/android/music/model/BasePlaybackItem;->isPlaying:Z

    .line 12
    .line 13
    sget-object p1, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 14
    .line 15
    iput-object p1, p0, Lcom/apple/android/music/model/BasePlaybackItem;->playActivityTrackInfo:Ljava/util/Map;

    .line 16
    .line 17
    const-wide/16 v0, 0x0

    .line 18
    .line 19
    iput-wide v0, p0, Lcom/apple/android/music/model/BasePlaybackItem;->isArtistUploadedContent:J

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public customLyrics()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BasePlaybackItem;->customLyrics:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/apple/android/music/model/BasePlaybackItem;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    check-cast p1, Lcom/apple/android/music/model/BasePlaybackItem;

    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->id:Ljava/lang/String;

    .line 13
    .line 14
    if-eqz p0, :cond_1

    .line 15
    .line 16
    iget-object p1, p1, Lcom/apple/android/music/model/BaseContentItem;->id:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    if-eqz p0, :cond_1

    .line 23
    .line 24
    return v0

    .line 25
    :cond_1
    return v2
.end method

.method public getAlbumDiscNumber()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/BasePlaybackItem;->discNumber:I

    .line 2
    .line 3
    return p0
.end method

.method public getArtistName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->artistName:Ljava/lang/String;

    .line 2
    .line 3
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
    iget-wide v0, p0, Lcom/apple/android/music/model/BasePlaybackItem;->cloudId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getCloudLibraryUniversalId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BasePlaybackItem;->cloudLibraryUniversalId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getCollectionId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BasePlaybackItem;->collectionId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getCollectionName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BasePlaybackItem;->collectionName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getContainerId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BasePlaybackItem;->containerId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getContentRating()Lcom/apple/android/music/model/ContentRating;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BasePlaybackItem;->contentRating:Lcom/apple/android/music/model/ContentRating;

    .line 2
    .line 3
    return-object p0
.end method

.method public getDownloadLocation()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BasePlaybackItem;->downloadLocation:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getDownloadParams()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BasePlaybackItem;->downloadParams:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getFileSize()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/model/BasePlaybackItem;->fileSize:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getLikeState()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/BasePlaybackItem;->likeState:I

    .line 2
    .line 3
    return p0
.end method

.method public getNowPlayingSubtitle()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/apple/android/music/model/BaseContentItem;->artistName:Ljava/lang/String;

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->artistName:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    :cond_0
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method public getNowPlayingTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getOffer()Lcom/apple/android/music/model/Offer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->offer:Lcom/apple/android/music/model/Offer;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPinAction()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/BasePlaybackItem;->pinAction:I

    .line 2
    .line 3
    return p0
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
    iget-object p0, p0, Lcom/apple/android/music/model/BasePlaybackItem;->playActivityTrackInfo:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPlaybackDuration()J
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->offer:Lcom/apple/android/music/model/Offer;

    .line 2
    .line 3
    iget-wide v0, p0, Lcom/apple/android/music/model/Offer;->duration:J

    .line 4
    .line 5
    return-wide v0
.end method

.method public getPlaybackEndpointType()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/BasePlaybackItem;->playbackEndPointType:I

    .line 2
    .line 3
    return p0
.end method

.method public getPopularity()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/BasePlaybackItem;->popularity:F

    .line 2
    .line 3
    return p0
.end method

.method public getPosition()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/BasePlaybackItem;->trackNumber:I

    .line 2
    .line 3
    return p0
.end method

.method public getQueueId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/model/BasePlaybackItem;->queueId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getRadioLikeState()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/BasePlaybackItem;->radioLikeState:I

    .line 2
    .line 3
    return p0
.end method

.method public getShortUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BasePlaybackItem;->shortUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getStationProviderName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BasePlaybackItem;->stationProviderName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSubTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BasePlaybackItem;->collectionName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSubscriptionStoreId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BasePlaybackItem;->subscriptionStoreId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getTrackNumber()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/BasePlaybackItem;->trackNumber:I

    .line 2
    .line 3
    return p0
.end method

.method public hasCustomLyrics()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/BasePlaybackItem;->hasCustomLyrics:Z

    .line 2
    .line 3
    return p0
.end method

.method public hasLyrics()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/BasePlaybackItem;->hasLyrics:Z

    .line 2
    .line 3
    return p0
.end method

.method public hasOfflineLyrics()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/BasePlaybackItem;->offlineLyricsFilePath:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Ljava/io/File;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/model/BasePlaybackItem;->offlineLyricsFilePath:Ljava/lang/String;

    .line 14
    .line 15
    invoke-direct {v0, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    if-eqz p0, :cond_0

    .line 23
    .line 24
    const/4 p0, 0x1

    .line 25
    return p0

    .line 26
    :cond_0
    const/4 p0, 0x0

    .line 27
    return p0
.end method

.method public hasTimeSyncedLyrics()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/BasePlaybackItem;->hasTimeSyncedLyrics:Z

    .line 2
    .line 3
    return p0
.end method

.method public hasVideo()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/BaseContentItem;->id:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    invoke-super {p0}, Ljava/lang/Object;->hashCode()I

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    return p0
.end method

.method public isArtistUploadedContent()Z
    .locals 4

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/model/BasePlaybackItem;->isArtistUploadedContent:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long p0, v0, v2

    .line 6
    .line 7
    if-lez p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
.end method

.method public isAvailable()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/model/BasePlaybackItem;->isArtistUploadedContent()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->offer:Lcom/apple/android/music/model/Offer;

    .line 8
    .line 9
    iget-boolean p0, p0, Lcom/apple/android/music/model/Offer;->available:Z

    .line 10
    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return p0

    .line 16
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 17
    return p0
.end method

.method public isContinuousPlayback()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public isExplicit()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/BasePlaybackItem;->contentRating:Lcom/apple/android/music/model/ContentRating;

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
    iget-boolean v0, p0, Lcom/apple/android/music/model/BasePlaybackItem;->explicit:Z

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/model/BasePlaybackItem;->contentRating:Lcom/apple/android/music/model/ContentRating;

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
    iput-boolean v0, p0, Lcom/apple/android/music/model/BasePlaybackItem;->explicit:Z

    .line 21
    .line 22
    :cond_0
    iget-boolean p0, p0, Lcom/apple/android/music/model/BasePlaybackItem;->explicit:Z

    .line 23
    .line 24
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
    .locals 4

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/model/BasePlaybackItem;->offlineLyricsExpirationDateMillis()J

    .line 6
    .line 7
    .line 8
    move-result-wide v2

    .line 9
    cmp-long p0, v2, v0

    .line 10
    .line 11
    if-gtz p0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0
.end method

.method public isPinned()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/model/BasePlaybackItem;->getPinAction()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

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

.method public isPlayableContent()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->offer:Lcom/apple/android/music/model/Offer;

    .line 2
    .line 3
    iget-boolean p0, p0, Lcom/apple/android/music/model/Offer;->available:Z

    .line 4
    .line 5
    return p0
.end method

.method public isPlaying()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/BasePlaybackItem;->isPlaying:Z

    .line 2
    .line 3
    return p0
.end method

.method public isPlaylistEditorialSpatial()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/BasePlaybackItem;->isPlaylistEditorialSpatial:Z

    .line 2
    .line 3
    return p0
.end method

.method public isPopular()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/BasePlaybackItem;->popularity:F

    .line 2
    .line 3
    const v0, 0x3f333333    # 0.7f

    .line 4
    .line 5
    .line 6
    cmpl-float p0, p0, v0

    .line 7
    .line 8
    if-ltz p0, :cond_0

    .line 9
    .line 10
    const/4 p0, 0x1

    .line 11
    return p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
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
    iget-wide v0, p0, Lcom/apple/android/music/model/BasePlaybackItem;->offLineLyricsExpirationDateMillis:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public offlineLyricsFilePath()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BasePlaybackItem;->offlineLyricsFilePath:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public overwriteLibraryDataFrom(Lcom/apple/android/music/model/BaseContentItem;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/model/BaseContentItem;->overwriteLibraryDataFrom(Lcom/apple/android/music/model/BaseContentItem;)V

    .line 2
    .line 3
    .line 4
    instance-of v0, p1, Lcom/apple/android/music/model/BasePlaybackItem;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    check-cast p1, Lcom/apple/android/music/model/BasePlaybackItem;

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/model/BasePlaybackItem;->getLikeState()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/BasePlaybackItem;->setLikeState(I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/apple/android/music/model/BasePlaybackItem;->getCloudId()J

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/model/BasePlaybackItem;->setCloudId(J)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1}, Lcom/apple/android/music/model/BasePlaybackItem;->getDownloadLocation()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/BasePlaybackItem;->setDownloadLocation(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/apple/android/music/model/BasePlaybackItem;->getDownloadParams()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/BasePlaybackItem;->setDownloadParams(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1}, Lcom/apple/android/music/model/BasePlaybackItem;->getPlaybackEndpointType()I

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/BasePlaybackItem;->setPlaybackEndPointType(I)V

    .line 43
    .line 44
    .line 45
    :cond_0
    return-void
.end method

.method public requiresSubscriptionForPlayback()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public setAssetRootDir(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/BaseContentItem;->assetRootDir:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setAvailable(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->offer:Lcom/apple/android/music/model/Offer;

    .line 2
    .line 3
    iput-boolean p1, p0, Lcom/apple/android/music/model/Offer;->available:Z

    .line 4
    .line 5
    return-void
.end method

.method public setBookmarkPlayPosition(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/BasePlaybackItem;->bookmarkPlayPosition:Z

    .line 2
    .line 3
    return-void
.end method

.method public setCloudId(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/model/BasePlaybackItem;->cloudId:J

    .line 2
    .line 3
    return-void
.end method

.method public setCloudLibraryUniversalId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/BasePlaybackItem;->cloudLibraryUniversalId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setCollectionId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/BasePlaybackItem;->collectionId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setCollectionName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/BasePlaybackItem;->collectionName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setContainerId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/BasePlaybackItem;->containerId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setContentRating(Lcom/apple/android/music/model/ContentRating;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/BasePlaybackItem;->contentRating:Lcom/apple/android/music/model/ContentRating;

    .line 2
    .line 3
    return-void
.end method

.method public setCustomLyrics(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/BasePlaybackItem;->customLyrics:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setDownloadLocation(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/BasePlaybackItem;->downloadLocation:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setDownloadParams(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/BasePlaybackItem;->downloadParams:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setExplicit(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/BasePlaybackItem;->explicit:Z

    .line 2
    .line 3
    return-void
.end method

.method public setExplicitContent(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/BasePlaybackItem;->explicit:Z

    .line 2
    .line 3
    return-void
.end method

.method public setFileSize(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/model/BasePlaybackItem;->fileSize:J

    .line 2
    .line 3
    return-void
.end method

.method public setHasCustomLyrics(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/BasePlaybackItem;->hasCustomLyrics:Z

    .line 2
    .line 3
    return-void
.end method

.method public setHasLyrics(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/BasePlaybackItem;->hasLyrics:Z

    .line 2
    .line 3
    return-void
.end method

.method public setHasTimeSyncedLyrics(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/BasePlaybackItem;->hasTimeSyncedLyrics:Z

    .line 2
    .line 3
    return-void
.end method

.method public setIsArtistUploadedContent(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/model/BasePlaybackItem;->isArtistUploadedContent:J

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
    return-void
.end method

.method public setIsVocalAttenuationAllowed(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public setLikeState(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/model/BasePlaybackItem;->likeState:I

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public setOffer(Lcom/apple/android/music/model/Offer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/BaseContentItem;->offer:Lcom/apple/android/music/model/Offer;

    .line 2
    .line 3
    return-void
.end method

.method public setOfflineLyricsExpirationDateMillis(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/model/BasePlaybackItem;->offLineLyricsExpirationDateMillis:J

    .line 2
    .line 3
    return-void
.end method

.method public setOfflineLyricsFilePath(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/BasePlaybackItem;->offlineLyricsFilePath:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setPinAction(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/model/BasePlaybackItem;->pinAction:I

    .line 2
    .line 3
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
    iput-object p1, p0, Lcom/apple/android/music/model/BasePlaybackItem;->playActivityTrackInfo:Ljava/util/Map;

    .line 2
    .line 3
    return-void
.end method

.method public setPlaybackDuration(J)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->offer:Lcom/apple/android/music/model/Offer;

    .line 2
    .line 3
    iput-wide p1, p0, Lcom/apple/android/music/model/Offer;->duration:J

    .line 4
    .line 5
    return-void
.end method

.method public setPlaybackEndPointType(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/model/BasePlaybackItem;->playbackEndPointType:I

    .line 2
    .line 3
    return-void
.end method

.method public setPlaybackEndpointType(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/model/BasePlaybackItem;->playbackEndPointType:I

    .line 2
    .line 3
    return-void
.end method

.method public setPlaying(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/model/BaseCollectionItemView;->setPlaying(Z)V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/apple/android/music/model/BasePlaybackItem;->isPlaying:Z

    .line 5
    .line 6
    const/16 p1, 0xf4

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public setPlaylistEditorialSpatial(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/BasePlaybackItem;->isPlaylistEditorialSpatial:Z

    .line 2
    .line 3
    return-void
.end method

.method public setPopularity(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/model/BasePlaybackItem;->popularity:F

    .line 2
    .line 3
    const/16 p1, 0x14f

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setQueueId(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/model/BasePlaybackItem;->queueId:J

    .line 2
    .line 3
    return-void
.end method

.method public setRadioLikeState(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/model/BasePlaybackItem;->radioLikeState:I

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public setReportPlayActivity(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/BasePlaybackItem;->reportPlayActivity:Z

    .line 2
    .line 3
    return-void
.end method

.method public setShortUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/BasePlaybackItem;->shortUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setStationProviderName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/BasePlaybackItem;->stationProviderName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setSubscriptionStoreId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/BasePlaybackItem;->subscriptionStoreId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/BaseContentItem;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setTrackNumber(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/model/BasePlaybackItem;->trackNumber:I

    .line 2
    .line 3
    return-void
.end method

.method public setUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/BaseContentItem;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public shouldBookmarkPlayPosition()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/BasePlaybackItem;->bookmarkPlayPosition:Z

    .line 2
    .line 3
    return p0
.end method

.method public shouldReportPlayActivity()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/BasePlaybackItem;->reportPlayActivity:Z

    .line 2
    .line 3
    return p0
.end method

.method public uniteDataFrom(Lcom/apple/android/music/model/BaseContentItem;)V
    .locals 4

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/model/BaseContentItem;->uniteDataFrom(Lcom/apple/android/music/model/BaseContentItem;)V

    .line 2
    .line 3
    .line 4
    instance-of v0, p1, Lcom/apple/android/music/model/BasePlaybackItem;

    .line 5
    .line 6
    if-eqz v0, :cond_4

    .line 7
    .line 8
    check-cast p1, Lcom/apple/android/music/model/BasePlaybackItem;

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/model/BasePlaybackItem;->getLikeState()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/apple/android/music/model/BasePlaybackItem;->getLikeState()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/BasePlaybackItem;->setLikeState(I)V

    .line 21
    .line 22
    .line 23
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/model/BasePlaybackItem;->getCloudId()J

    .line 24
    .line 25
    .line 26
    move-result-wide v0

    .line 27
    const-wide/16 v2, 0x0

    .line 28
    .line 29
    cmp-long v0, v0, v2

    .line 30
    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    invoke-virtual {p1}, Lcom/apple/android/music/model/BasePlaybackItem;->getCloudId()J

    .line 34
    .line 35
    .line 36
    move-result-wide v0

    .line 37
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/model/BasePlaybackItem;->setCloudId(J)V

    .line 38
    .line 39
    .line 40
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/model/BasePlaybackItem;->getDownloadLocation()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    if-eqz v0, :cond_2

    .line 45
    .line 46
    invoke-virtual {p1}, Lcom/apple/android/music/model/BasePlaybackItem;->getDownloadLocation()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/BasePlaybackItem;->setDownloadLocation(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    :cond_2
    invoke-virtual {p1}, Lcom/apple/android/music/model/BasePlaybackItem;->getDownloadParams()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    if-eqz v0, :cond_3

    .line 58
    .line 59
    invoke-virtual {p1}, Lcom/apple/android/music/model/BasePlaybackItem;->getDownloadParams()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/BasePlaybackItem;->setDownloadParams(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    :cond_3
    iget-object p1, p1, Lcom/apple/android/music/model/BasePlaybackItem;->subscriptionStoreId:Ljava/lang/String;

    .line 67
    .line 68
    if-eqz p1, :cond_4

    .line 69
    .line 70
    iput-object p1, p0, Lcom/apple/android/music/model/BasePlaybackItem;->subscriptionStoreId:Ljava/lang/String;

    .line 71
    .line 72
    :cond_4
    return-void
.end method
