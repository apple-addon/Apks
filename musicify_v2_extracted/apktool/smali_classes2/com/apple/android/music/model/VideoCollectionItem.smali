.class public Lcom/apple/android/music/model/VideoCollectionItem;
.super Lcom/apple/android/music/model/BaseContentItem;
.source "MusicApp"


# instance fields
.field private artistName:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "artistName"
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

.field private genreName:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/JsonAdapter;
        value = Lcom/apple/android/music/typeadapter/GenreNamesTypeAdapter;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "genreNames"
    .end annotation
.end field

.field private isDownloaded:Z

.field private isInLibrary:Z

.field private likeState:I

.field private persistentId:J

.field private shortUrl:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "shortUrl"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, v0}, Lcom/apple/android/music/model/BaseContentItem;-><init>(I)V

    .line 3
    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput v0, p0, Lcom/apple/android/music/model/VideoCollectionItem;->likeState:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getCaption()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getDescription()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getShortUrl()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/VideoCollectionItem;->shortUrl:Ljava/lang/String;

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
    iget-object p0, p0, Lcom/apple/android/music/model/VideoCollectionItem;->shortUrl:Ljava/lang/String;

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
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/VideoCollectionItem;->artistName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public isDownloaded()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/VideoCollectionItem;->isDownloaded:Z

    .line 2
    .line 3
    return p0
.end method

.method public isExplicit()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/VideoCollectionItem;->explicit:Z

    .line 2
    .line 3
    return p0
.end method

.method public isInLibrary()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/VideoCollectionItem;->isInLibrary:Z

    .line 2
    .line 3
    return p0
.end method

.method public setArtistName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/VideoCollectionItem;->artistName:Ljava/lang/String;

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

.method public setDownloaded(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/VideoCollectionItem;->isDownloaded:Z

    .line 2
    .line 3
    return-void
.end method

.method public setExplicit(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/VideoCollectionItem;->explicit:Z

    .line 2
    .line 3
    return-void
.end method

.method public setGenreName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/VideoCollectionItem;->genreName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setImageUrl(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/BaseContentItem;->artwork:Lcom/apple/android/music/model/Artwork;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/apple/android/music/model/Artwork;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/apple/android/music/model/Artwork;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/apple/android/music/model/BaseContentItem;->artwork:Lcom/apple/android/music/model/Artwork;

    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->artwork:Lcom/apple/android/music/model/Artwork;

    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/android/music/model/Artwork;->url:Ljava/lang/String;

    .line 15
    .line 16
    return-void
.end method

.method public setInLibrary(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/VideoCollectionItem;->isInLibrary:Z

    .line 2
    .line 3
    return-void
.end method

.method public setLikeState(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/model/VideoCollectionItem;->likeState:I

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

.method public setPersistentId(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/model/VideoCollectionItem;->persistentId:J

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
    return-void
.end method

.method public setShortUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/VideoCollectionItem;->shortUrl:Ljava/lang/String;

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
