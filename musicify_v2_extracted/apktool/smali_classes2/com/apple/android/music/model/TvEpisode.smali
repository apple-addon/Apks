.class public Lcom/apple/android/music/model/TvEpisode;
.super Lcom/apple/android/music/model/BaseShow;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/model/TvEpisode$VideoSubType;
    }
.end annotation


# static fields
.field private static final IMAGE_ASPECT_RATIO:F = 1.7777778f


# instance fields
.field private brandType:Lcom/apple/android/music/model/Show$BrandType;

.field private episodeSecondarySubTitle:Ljava/lang/String;

.field private episodeTypeDisplayName:Ljava/lang/String;

.field private hasBeenPlayed:Z

.field private multipleSeasons:Z

.field protected screenshots:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/JsonAdapter;
        value = Lcom/apple/android/music/typeadapter/ArtworkUrlTypeAdapter;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "screenshots"
    .end annotation
.end field

.field private seasonNumber:I

.field private subTitle:Ljava/lang/String;

.field private videoSubType:Lcom/apple/android/music/model/TvEpisode$VideoSubType;
    .annotation runtime Lcom/google/gson/annotations/JsonAdapter;
        value = Lcom/apple/android/music/typeadapter/TvEpisodeSubTypeAdapter;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "videoSubType"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const/16 v0, 0x1b

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/apple/android/music/model/BaseShow;-><init>(I)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/model/TvEpisode$VideoSubType;->EPISODE:Lcom/apple/android/music/model/TvEpisode$VideoSubType;

    .line 7
    .line 8
    iput-object v0, p0, Lcom/apple/android/music/model/TvEpisode;->videoSubType:Lcom/apple/android/music/model/TvEpisode$VideoSubType;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public getBrandType()Lcom/apple/android/music/model/Show$BrandType;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/TvEpisode;->brandType:Lcom/apple/android/music/model/Show$BrandType;

    .line 2
    .line 3
    return-object p0
.end method

.method public getContentType()I
    .locals 0

    .line 1
    const/16 p0, 0x1b

    .line 2
    .line 3
    return p0
.end method

.method public getDescription()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/BaseShow;->storeDescription:Lcom/apple/android/music/model/Notes;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/model/Notes;->getStandardNotes()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    invoke-super {p0}, Lcom/apple/android/music/model/BaseShow;->getDescription()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public getEpisodeNumber()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/BasePlaybackItem;->trackNumber:I

    .line 2
    .line 3
    return p0
.end method

.method public getEpisodeTypeDisplayName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/TvEpisode;->episodeTypeDisplayName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getImageAspectRatio()F
    .locals 0

    .line 1
    const p0, 0x3fe38e39

    .line 2
    .line 3
    .line 4
    return p0
.end method

.method public getImageUrl()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/TvEpisode;->screenshots:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    invoke-super {p0}, Lcom/apple/android/music/model/BaseContentItem;->getImageUrl()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public getSeasonNumber()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/TvEpisode;->seasonNumber:I

    .line 2
    .line 3
    return p0
.end method

.method public getSecondaryImageUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->artwork:Lcom/apple/android/music/model/Artwork;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/model/Artwork;->url:Ljava/lang/String;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return-object p0
.end method

.method public getSecondarySubTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/TvEpisode;->episodeSecondarySubTitle:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const/4 p0, 0x0

    .line 7
    return-object p0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getVideoSubType()Lcom/apple/android/music/model/TvEpisode$VideoSubType;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/TvEpisode;->videoSubType:Lcom/apple/android/music/model/TvEpisode$VideoSubType;

    .line 2
    .line 3
    return-object p0
.end method

.method public hasBeenPlayed()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/TvEpisode;->hasBeenPlayed:Z

    .line 2
    .line 3
    return p0
.end method

.method public hasVideo()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public isMultipleSeasons()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/TvEpisode;->multipleSeasons:Z

    .line 2
    .line 3
    return p0
.end method

.method public setEditorBrandType(Lcom/apple/android/music/model/Show$BrandType;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/TvEpisode;->brandType:Lcom/apple/android/music/model/Show$BrandType;

    .line 2
    .line 3
    return-void
.end method

.method public setEpisodeTypeDisplayName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/TvEpisode;->episodeTypeDisplayName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setHasBeenPlayed(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/TvEpisode;->hasBeenPlayed:Z

    .line 2
    .line 3
    return-void
.end method

.method public setMultipleSeasons(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/TvEpisode;->multipleSeasons:Z

    .line 2
    .line 3
    return-void
.end method

.method public setSeasonNumber(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/model/TvEpisode;->seasonNumber:I

    .line 2
    .line 3
    return-void
.end method

.method public setSecondarySubTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/TvEpisode;->episodeSecondarySubTitle:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
