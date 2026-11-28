.class public Lcom/apple/android/music/model/Composer;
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

.field private likeState:I

.field private shortUrl:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "shortUrl"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x7

    .line 2
    invoke-direct {p0, v0}, Lcom/apple/android/music/model/BaseContentItem;-><init>(I)V

    .line 3
    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput v0, p0, Lcom/apple/android/music/model/Composer;->likeState:I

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
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/Composer;->shortUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSubTitle()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public isExplicit()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public setArtistName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/Composer;->artistName:Ljava/lang/String;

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

.method public setExplicit(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/Composer;->explicit:Z

    .line 2
    .line 3
    return-void
.end method

.method public setGenreName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/Composer;->genreName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setLikeState(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/model/Composer;->likeState:I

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
    iput-object p1, p0, Lcom/apple/android/music/model/Composer;->shortUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setSubTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/Composer;->artistName:Ljava/lang/String;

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
