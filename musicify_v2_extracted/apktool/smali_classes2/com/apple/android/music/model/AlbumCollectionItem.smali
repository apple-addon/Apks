.class public Lcom/apple/android/music/model/AlbumCollectionItem;
.super Lcom/apple/android/music/model/BaseContentItem;
.source "MusicApp"


# static fields
.field public static final RELEASE_YEAR_FORMAT:Ljava/text/Format;


# instance fields
.field private PRE_RELEASE_STRING:Ljava/lang/String;

.field private albumMediaType:I

.field private albumType:I
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "albumType"
    .end annotation
.end field

.field private availableItemCount:I

.field private channelId:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "channelId"
    .end annotation
.end field

.field private classicalUrl:Ljava/lang/String;

.field private cloudId:Ljava/lang/String;

.field private expectedReleaseDate:J
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "expectedReleaseDate"
    .end annotation
.end field

.field private explicit:Z
    .annotation runtime Lcom/google/gson/annotations/JsonAdapter;
        value = Lcom/apple/android/music/typeadapter/ExplicitTypeAdapter;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "contentRatingsBySystem"
    .end annotation
.end field

.field private fileSize:J

.field private genreName:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/JsonAdapter;
        value = Lcom/apple/android/music/typeadapter/GenreNamesTypeAdapter;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "genreNames"
    .end annotation
.end field

.field private hasCleanTracks:Z

.field private isCountdownEnabled:Z
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "isReleaseCountdownEnabled"
    .end annotation
.end field

.field private isFollowed:Z
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "isFollowed"
    .end annotation
.end field

.field private isPreOrder:Z
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "isPreorder"
    .end annotation
.end field

.field private isPrerelease:Z
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "isPrerelease"
    .end annotation
.end field

.field private itemPlayCount:J

.field private latestItemDateAdded:Ljava/util/Date;

.field private latestItemDateDownloaded:Ljava/util/Date;

.field private latestItemDatePlayed:Ljava/util/Date;

.field private libraryContainerState:I

.field private likeState:I

.field private nonRepresentativeAlbumTitle:Ljava/lang/String;

.field private pinAction:I

.field private representativeItemPersistentID:J

.field private shortUrl:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "shortUrl"
    .end annotation
.end field

.field private subTitle:Ljava/lang/String;

.field private trackCount:I
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "trackCount"
    .end annotation
.end field

.field private year:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ljava/text/SimpleDateFormat;

    .line 2
    .line 3
    const-string v1, "yyyy"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lcom/apple/android/music/model/AlbumCollectionItem;->RELEASE_YEAR_FORMAT:Ljava/text/Format;

    .line 9
    .line 10
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-direct {p0, v0}, Lcom/apple/android/music/model/BaseContentItem;-><init>(I)V

    .line 3
    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->hasCleanTracks:Z

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput v0, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->likeState:I

    .line 10
    .line 11
    iput v0, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->libraryContainerState:I

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public getAlbumMediaType()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->albumMediaType:I

    .line 2
    .line 3
    return p0
.end method

.method public getAlbumType()Lcom/apple/android/music/model/AlbumType;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->albumType:I

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/model/AlbumType;->fromInt(I)Lcom/apple/android/music/model/AlbumType;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getAvailableItemCount()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->availableItemCount:I

    .line 2
    .line 3
    return p0
.end method

.method public getCaption()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getChannelId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->channelId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getClassicalUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->classicalUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getCloudId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->cloudId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getExpectedReleaseDate()Ljava/util/Date;
    .locals 5

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->expectedReleaseDate:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v0, v0, v2

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-super {p0}, Lcom/apple/android/music/model/BaseContentItem;->getExpectedReleaseDate()Ljava/util/Date;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    new-instance v0, Ljava/util/Date;

    .line 15
    .line 16
    iget-wide v1, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->expectedReleaseDate:J

    .line 17
    .line 18
    const-wide/16 v3, 0x3e8

    .line 19
    .line 20
    mul-long/2addr v1, v3

    .line 21
    invoke-direct {v0, v1, v2}, Ljava/util/Date;-><init>(J)V

    .line 22
    .line 23
    .line 24
    return-object v0
.end method

.method public getFileSize()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->fileSize:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getGenreName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->genreName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getItemPlayCount()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->itemPlayCount:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getLatestItemDateAdded()Ljava/util/Date;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->latestItemDateAdded:Ljava/util/Date;

    .line 2
    .line 3
    return-object p0
.end method

.method public getLatestItemDateDownloaded()Ljava/util/Date;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->latestItemDateDownloaded:Ljava/util/Date;

    .line 2
    .line 3
    return-object p0
.end method

.method public getLatestItemDatePlayed()Ljava/util/Date;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->latestItemDatePlayed:Ljava/util/Date;

    .line 2
    .line 3
    return-object p0
.end method

.method public getLibraryContainerState()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->libraryContainerState:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0}, Lcom/apple/android/music/model/BaseContentItem;->getLibraryContainerState()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    return v0
.end method

.method public getLikeState()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->likeState:I

    .line 2
    .line 3
    return p0
.end method

.method public getNonRepresentativeAlbumTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->nonRepresentativeAlbumTitle:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPinAction()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->pinAction:I

    .line 2
    .line 3
    return p0
.end method

.method public getReleaseDate()Ljava/util/Date;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->releaseDate:Ljava/util/Date;

    .line 2
    .line 3
    return-object p0
.end method

.method public getReleasedYear()Ljava/lang/String;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/BaseContentItem;->releaseDate:Ljava/util/Date;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/Date;->getTime()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    const-wide/16 v2, 0x0

    .line 10
    .line 11
    cmp-long v0, v0, v2

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    sget-object v0, Lcom/apple/android/music/model/AlbumCollectionItem;->RELEASE_YEAR_FORMAT:Ljava/text/Format;

    .line 16
    .line 17
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->releaseDate:Ljava/util/Date;

    .line 18
    .line 19
    invoke-virtual {v0, p0}, Ljava/text/Format;->format(Ljava/lang/Object;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :cond_0
    iget v0, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->year:I

    .line 25
    .line 26
    const-string v1, ""

    .line 27
    .line 28
    if-lez v0, :cond_1

    .line 29
    .line 30
    new-instance v0, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    iget p0, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->year:I

    .line 36
    .line 37
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0

    .line 45
    :cond_1
    return-object v1
.end method

.method public getRepresentativeItemPersistentID()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->representativeItemPersistentID:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getSecondarySubTitle()Ljava/lang/String;
    .locals 7

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/model/BaseContentItem;->getSecondarySubTitle()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-super {p0}, Lcom/apple/android/music/model/BaseContentItem;->getSecondarySubTitle()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/model/BaseContentItem;->offer:Lcom/apple/android/music/model/Offer;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    iget-boolean v0, v0, Lcom/apple/android/music/model/Offer;->isPrerelease:Z

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    iget-object p0, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->PRE_RELEASE_STRING:Ljava/lang/String;

    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->genreName:Ljava/lang/String;

    .line 29
    .line 30
    if-eqz v1, :cond_2

    .line 31
    .line 32
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-nez v1, :cond_2

    .line 37
    .line 38
    iget-object v1, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->genreName:Ljava/lang/String;

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/model/BaseContentItem;->releaseDate:Ljava/util/Date;

    .line 44
    .line 45
    const-string v2, " \u2022 "

    .line 46
    .line 47
    if-eqz v1, :cond_4

    .line 48
    .line 49
    invoke-virtual {v1}, Ljava/util/Date;->getTime()J

    .line 50
    .line 51
    .line 52
    move-result-wide v3

    .line 53
    const-wide/16 v5, 0x0

    .line 54
    .line 55
    cmp-long v1, v3, v5

    .line 56
    .line 57
    if-eqz v1, :cond_4

    .line 58
    .line 59
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    if-lez v1, :cond_3

    .line 64
    .line 65
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    :cond_3
    sget-object v1, Lcom/apple/android/music/model/AlbumCollectionItem;->RELEASE_YEAR_FORMAT:Ljava/text/Format;

    .line 69
    .line 70
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->releaseDate:Ljava/util/Date;

    .line 71
    .line 72
    invoke-virtual {v1, p0}, Ljava/text/Format;->format(Ljava/lang/Object;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_4
    iget v1, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->year:I

    .line 81
    .line 82
    if-eqz v1, :cond_6

    .line 83
    .line 84
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    if-lez v1, :cond_5

    .line 89
    .line 90
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    :cond_5
    iget p0, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->year:I

    .line 94
    .line 95
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    :cond_6
    :goto_0
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    return-object p0
.end method

.method public getShortUrl()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->shortUrl:Ljava/lang/String;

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
    iget-object p0, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->shortUrl:Ljava/lang/String;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->url:Ljava/lang/String;

    .line 15
    .line 16
    return-object p0
.end method

.method public getSubTitle()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->subTitle:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->artistName:Ljava/lang/String;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    return-object v0
.end method

.method public getTrackCount()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->trackCount:I

    .line 2
    .line 3
    return p0
.end method

.method public isCountdownEnabled()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->isCountdownEnabled:Z

    .line 2
    .line 3
    return p0
.end method

.method public isExplicit()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->explicit:Z

    .line 2
    .line 3
    return p0
.end method

.method public isFollowed()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->isFollowed:Z

    .line 2
    .line 3
    return p0
.end method

.method public isHasCleanTracks()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->hasCleanTracks:Z

    .line 2
    .line 3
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

.method public isPreOrder()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->isPreOrder:Z

    .line 2
    .line 3
    return p0
.end method

.method public isPrerelease()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->isPrerelease:Z

    .line 2
    .line 3
    return p0
.end method

.method public setAlbumMediaType(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->albumMediaType:I

    .line 2
    .line 3
    return-void
.end method

.method public setAlbumType(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->albumType:I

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

.method public setAvailableItemCount(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->availableItemCount:I

    .line 2
    .line 3
    return-void
.end method

.method public setChannelId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->channelId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setClassicalUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->classicalUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setCloudId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->cloudId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setContentType(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/model/BaseContentItem;->contentType:I

    .line 2
    .line 3
    return-void
.end method

.method public setCountdownEnabled(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->isCountdownEnabled:Z

    .line 2
    .line 3
    return-void
.end method

.method public setExpectedReleaseDate(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->expectedReleaseDate:J

    .line 2
    .line 3
    return-void
.end method

.method public setExplicit(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->explicit:Z

    .line 2
    .line 3
    return-void
.end method

.method public setFileSize(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->fileSize:J

    .line 2
    .line 3
    return-void
.end method

.method public setGenreName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->genreName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setHasCleanTracks(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->hasCleanTracks:Z

    .line 2
    .line 3
    return-void
.end method

.method public setIsFollowed(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->isFollowed:Z

    .line 2
    .line 3
    return-void
.end method

.method public setItemPlayCount(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->itemPlayCount:J

    .line 2
    .line 3
    return-void
.end method

.method public setLatestItemDateAdded(Ljava/util/Date;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->latestItemDateAdded:Ljava/util/Date;

    .line 2
    .line 3
    return-void
.end method

.method public setLatestItemDateDownloaded(Ljava/util/Date;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->latestItemDateDownloaded:Ljava/util/Date;

    .line 2
    .line 3
    return-void
.end method

.method public setLatestItemDatePlayed(Ljava/util/Date;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->latestItemDatePlayed:Ljava/util/Date;

    .line 2
    .line 3
    return-void
.end method

.method public setLibraryContainerState(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->libraryContainerState:I

    .line 2
    .line 3
    return-void
.end method

.method public setLikeState(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->likeState:I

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

.method public setNonRepresentativeAlbumTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->nonRepresentativeAlbumTitle:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setPinAction(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->pinAction:I

    .line 2
    .line 3
    return-void
.end method

.method public setPreReleaseString(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->PRE_RELEASE_STRING:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setPrerelease(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->isPrerelease:Z

    .line 2
    .line 3
    return-void
.end method

.method public setReleaseDate(Ljava/util/Date;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/BaseContentItem;->releaseDate:Ljava/util/Date;

    .line 2
    .line 3
    const/16 p1, 0x172

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setReleaseYear(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->year:I

    .line 2
    .line 3
    const/16 p1, 0x172

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setRepresentativeItemPersistentID(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->representativeItemPersistentID:J

    .line 2
    .line 3
    return-void
.end method

.method public setShortUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->shortUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setSubTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->subTitle:Ljava/lang/String;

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

.method public setUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/BaseContentItem;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public uniteDataFrom(Lcom/apple/android/music/model/BaseContentItem;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/model/BaseContentItem;->uniteDataFrom(Lcom/apple/android/music/model/BaseContentItem;)V

    .line 2
    .line 3
    .line 4
    instance-of v0, p1, Lcom/apple/android/music/model/AlbumCollectionItem;

    .line 5
    .line 6
    if-eqz v0, :cond_4

    .line 7
    .line 8
    check-cast p1, Lcom/apple/android/music/model/AlbumCollectionItem;

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/model/AlbumCollectionItem;->getCloudId()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/apple/android/music/model/AlbumCollectionItem;->getCloudId()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/AlbumCollectionItem;->setCloudId(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/model/AlbumCollectionItem;->getLikeState()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/apple/android/music/model/AlbumCollectionItem;->getLikeState()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/AlbumCollectionItem;->setLikeState(I)V

    .line 34
    .line 35
    .line 36
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->isStrictLibraryInstance()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-nez v0, :cond_4

    .line 41
    .line 42
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->isInLibrary()Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_3

    .line 47
    .line 48
    iget v0, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->libraryContainerState:I

    .line 49
    .line 50
    if-nez v0, :cond_3

    .line 51
    .line 52
    iget v0, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->trackCount:I

    .line 53
    .line 54
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getItemCount()I

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    if-ne v0, p1, :cond_2

    .line 59
    .line 60
    const/4 p1, 0x3

    .line 61
    iput p1, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->libraryContainerState:I

    .line 62
    .line 63
    return-void

    .line 64
    :cond_2
    const/4 p1, 0x2

    .line 65
    iput p1, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->libraryContainerState:I

    .line 66
    .line 67
    return-void

    .line 68
    :cond_3
    iget p1, p1, Lcom/apple/android/music/model/AlbumCollectionItem;->libraryContainerState:I

    .line 69
    .line 70
    iput p1, p0, Lcom/apple/android/music/model/AlbumCollectionItem;->libraryContainerState:I

    .line 71
    .line 72
    :cond_4
    return-void
.end method
