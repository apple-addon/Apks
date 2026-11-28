.class public Lcom/apple/android/music/model/ArtistCollectionItem;
.super Lcom/apple/android/music/model/BaseContentItem;
.source "MusicApp"


# instance fields
.field private classicalUrl:Ljava/lang/String;

.field private cloudId:Ljava/lang/String;

.field private creditSongId:Ljava/lang/String;

.field private dateFavorited:Ljava/util/Date;

.field private favoriteState:I

.field private fileSize:J

.field private following:Z

.field private genresList:Ljava/util/List;
    .annotation runtime Lcom/google/gson/annotations/JsonAdapter;
        value = Lcom/apple/android/music/typeadapter/ArtistsGenresTypeAdapter;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "genres"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/Link;",
            ">;"
        }
    .end annotation
.end field

.field private hasSocialPosts:Z
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "hasSocialPosts"
    .end annotation
.end field

.field private inLibrary:Z

.field private itemPlayCount:J

.field private likeState:I

.field private pinAction:I

.field private shortUrl:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "shortUrl"
    .end annotation
.end field

.field private subTitle:Ljava/lang/String;

.field private umcArtistImageUrl:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "umcArtistImageUrl"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x6

    .line 2
    invoke-direct {p0, v0}, Lcom/apple/android/music/model/BaseContentItem;-><init>(I)V

    .line 3
    .line 4
    .line 5
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/apple/android/music/model/ArtistCollectionItem;->genresList:Ljava/util/List;

    .line 8
    .line 9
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

.method public getClassicalUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/ArtistCollectionItem;->classicalUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getCloudId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/ArtistCollectionItem;->cloudId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getCreditSongId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/ArtistCollectionItem;->creditSongId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getDescription()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getFileSize()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/model/ArtistCollectionItem;->fileSize:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getGenresList()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/Link;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/ArtistCollectionItem;->genresList:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getImageUrl()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/BaseContentItem;->artwork:Lcom/apple/android/music/model/Artwork;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lcom/apple/android/music/model/Artwork;->url:Ljava/lang/String;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/model/ArtistCollectionItem;->umcArtistImageUrl:Ljava/lang/String;

    .line 11
    .line 12
    return-object p0
.end method

.method public getItemPlayCount()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/model/ArtistCollectionItem;->itemPlayCount:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getLatestItemDateAdded()Ljava/util/Date;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getDateAdded()Ljava/util/Date;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public getLatestItemDateDownloaded()Ljava/util/Date;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getDateDownloaded()Ljava/util/Date;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public getLatestItemDatePlayed()Ljava/util/Date;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getDatePlayed()Ljava/util/Date;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public getLikeState()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/ArtistCollectionItem;->likeState:I

    .line 2
    .line 3
    return p0
.end method

.method public getPinAction()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/ArtistCollectionItem;->pinAction:I

    .line 2
    .line 3
    return p0
.end method

.method public getShortUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/ArtistCollectionItem;->shortUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSubTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/ArtistCollectionItem;->subTitle:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, ""

    .line 7
    .line 8
    return-object p0
.end method

.method public hasSocialPosts()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/ArtistCollectionItem;->hasSocialPosts:Z

    .line 2
    .line 3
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
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public isFollowing()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/ArtistCollectionItem;->following:Z

    .line 2
    .line 3
    return p0
.end method

.method public isInLibrary()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/ArtistCollectionItem;->inLibrary:Z

    .line 2
    .line 3
    return p0
.end method

.method public setArtistName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/BaseContentItem;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setClassicalUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/ArtistCollectionItem;->classicalUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setCloudId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/ArtistCollectionItem;->cloudId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setCreditSongId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/ArtistCollectionItem;->creditSongId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setDateFavorited(Ljava/util/Date;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/ArtistCollectionItem;->dateFavorited:Ljava/util/Date;

    .line 2
    .line 3
    return-void
.end method

.method public setFavoriteState(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/model/ArtistCollectionItem;->favoriteState:I

    .line 2
    .line 3
    iput p1, p0, Lcom/apple/android/music/model/ArtistCollectionItem;->likeState:I

    .line 4
    .line 5
    return-void
.end method

.method public setFileSize(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/model/ArtistCollectionItem;->fileSize:J

    .line 2
    .line 3
    return-void
.end method

.method public setFollowing(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/ArtistCollectionItem;->following:Z

    .line 2
    .line 3
    const/16 p1, 0x90

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setInLibrary(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/ArtistCollectionItem;->inLibrary:Z

    .line 2
    .line 3
    return-void
.end method

.method public setItemPlayCount(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/model/ArtistCollectionItem;->itemPlayCount:J

    .line 2
    .line 3
    return-void
.end method

.method public setLatestItemDateAdded(Ljava/util/Date;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/BaseContentItem;->setDateAdded(Ljava/util/Date;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public setLatestItemDateDownloaded(Ljava/util/Date;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/BaseContentItem;->setDateDownloaded(Ljava/util/Date;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public setLatestItemDatePlayed(Ljava/util/Date;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/BaseContentItem;->setDatePlayed(Ljava/util/Date;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public setLikeState(I)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/model/ArtistCollectionItem;->favoriteState:I

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/ArtistCollectionItem;->setFavoriteState(I)V

    .line 4
    .line 5
    .line 6
    iput p1, p0, Lcom/apple/android/music/model/ArtistCollectionItem;->likeState:I

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public setPinAction(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/model/ArtistCollectionItem;->pinAction:I

    .line 2
    .line 3
    return-void
.end method

.method public setSubTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/ArtistCollectionItem;->subTitle:Ljava/lang/String;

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
