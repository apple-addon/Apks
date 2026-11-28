.class public abstract Lcom/apple/android/music/model/BaseShow;
.super Lcom/apple/android/music/model/BasePlaybackItem;
.source "MusicApp"


# static fields
.field protected static final AIRDATE_DATE_FORMAT:Ljava/text/Format;

.field protected static final RELEASE_YEAR_FORMAT:Ljava/text/Format;


# instance fields
.field public bookMarkPercentage:I

.field private bookmarkEpisodeToPlay:Lcom/apple/android/music/model/CollectionItemView;

.field private credits:Ljava/util/Map;
    .annotation runtime Lcom/google/gson/annotations/JsonAdapter;
        value = Lcom/apple/android/music/typeadapter/CreditsTypeAdapter;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "credits"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/Link;",
            ">;>;"
        }
    .end annotation
.end field

.field private durationInMins:Ljava/lang/String;

.field private extraInfo:Ljava/lang/String;

.field private genreName:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/JsonAdapter;
        value = Lcom/apple/android/music/typeadapter/GenreNamesTypeAdapter;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "genreNames"
    .end annotation
.end field

.field private hasCC:Z

.field private languages:Lcom/apple/android/music/model/ShowsAndMoviesLanguages;

.field private playlistIds:Ljava/util/List;
    .annotation runtime Lcom/google/gson/annotations/JsonAdapter;
        value = Lcom/apple/android/music/typeadapter/ContentIdAdapter;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "playlistIds"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field protected storeDescription:Lcom/apple/android/music/model/Notes;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "description"
    .end annotation
.end field

.field protected studioName:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "studioName"
    .end annotation
.end field

.field private subtitle:Ljava/lang/String;

.field private titleEpisodeBookmark:Ljava/lang/String;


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
    sput-object v0, Lcom/apple/android/music/model/BaseShow;->RELEASE_YEAR_FORMAT:Ljava/text/Format;

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    invoke-static {v0}, Ljava/text/DateFormat;->getDateInstance(I)Ljava/text/DateFormat;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lcom/apple/android/music/model/BaseShow;->AIRDATE_DATE_FORMAT:Ljava/text/Format;

    .line 16
    .line 17
    return-void
.end method

.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/model/BasePlaybackItem;-><init>(I)V

    .line 2
    .line 3
    .line 4
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/model/BaseShow;->playlistIds:Ljava/util/List;

    .line 7
    .line 8
    sget-object p1, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 9
    .line 10
    iput-object p1, p0, Lcom/apple/android/music/model/BaseShow;->credits:Ljava/util/Map;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public getAssetRootDir()Ljava/lang/String;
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

.method public getBookMarkPercentage()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/BaseShow;->bookMarkPercentage:I

    .line 2
    .line 3
    return p0
.end method

.method public getBookmarkEpisodeToPlay()Lcom/apple/android/music/model/CollectionItemView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseShow;->bookmarkEpisodeToPlay:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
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

.method public getComputedGenreName()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseShow;->getGenreName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public getComputedReleaseDate()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->releaseDate:Ljava/util/Date;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    sget-object v0, Lcom/apple/android/music/model/BaseShow;->AIRDATE_DATE_FORMAT:Ljava/text/Format;

    .line 6
    .line 7
    invoke-virtual {v0, p0}, Ljava/text/Format;->format(Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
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

.method public getCredits()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/Link;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseShow;->credits:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public getDescription()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/BaseShow;->storeDescription:Lcom/apple/android/music/model/Notes;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/model/Notes;->getStandardNotes()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/model/BaseShow;->storeDescription:Lcom/apple/android/music/model/Notes;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/model/Notes;->getStandardNotes()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/model/BaseShow;->storeDescription:Lcom/apple/android/music/model/Notes;

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/model/Notes;->getShortNotes()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/model/BaseContentItem;->notes:Lcom/apple/android/music/model/Notes;

    .line 26
    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/apple/android/music/model/Notes;->getShortNotes()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->notes:Lcom/apple/android/music/model/Notes;

    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/apple/android/music/model/Notes;->getShortNotes()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0

    .line 42
    :cond_2
    const-string p0, ""

    .line 43
    .line 44
    return-object p0
.end method

.method public getDurationInMins()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseShow;->durationInMins:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getExtraInfo()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseShow;->extraInfo:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getGenreName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseShow;->genreName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getGenreYearDescription()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/apple/android/music/model/BaseShow;->genreName:Ljava/lang/String;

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
    iget-object v1, p0, Lcom/apple/android/music/model/BaseShow;->genreName:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/model/BaseContentItem;->releaseDate:Ljava/util/Date;

    .line 22
    .line 23
    if-eqz v1, :cond_2

    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-lez v1, :cond_1

    .line 30
    .line 31
    const-string v1, " \u2022 "

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseShow;->getReleaseDate()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    :cond_2
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    return-object p0
.end method

.method public getLanguages()Lcom/apple/android/music/model/ShowsAndMoviesLanguages;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseShow;->languages:Lcom/apple/android/music/model/ShowsAndMoviesLanguages;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPlaylistIds()Ljava/util/List;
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
    iget-object p0, p0, Lcom/apple/android/music/model/BaseShow;->playlistIds:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getRatingName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BasePlaybackItem;->contentRating:Lcom/apple/android/music/model/ContentRating;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/model/ContentRating;->getName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const-string p0, "NR"

    .line 11
    .line 12
    return-object p0
.end method

.method public getReleaseDate()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->releaseDate:Ljava/util/Date;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    sget-object v0, Lcom/apple/android/music/model/BaseShow;->RELEASE_YEAR_FORMAT:Ljava/text/Format;

    .line 6
    .line 7
    invoke-virtual {v0, p0}, Ljava/text/Format;->format(Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method

.method public getSecondarySubTitle()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseShow;->getGenreYearDescription()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public getShortUrl()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getStudioName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseShow;->studioName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSubTitle()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/BaseShow;->subtitle:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->artistName:Ljava/lang/String;

    .line 7
    .line 8
    return-object p0
.end method

.method public getTitleEpisodeBookmark()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseShow;->titleEpisodeBookmark:Ljava/lang/String;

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

.method public hasCC()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/BaseShow;->hasCC:Z

    .line 2
    .line 3
    return p0
.end method

.method public hasHD()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->offer:Lcom/apple/android/music/model/Offer;

    .line 2
    .line 3
    iget-boolean p0, p0, Lcom/apple/android/music/model/Offer;->hasHD:Z

    .line 4
    .line 5
    return p0
.end method

.method public hasVideo()Z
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

.method public setBookMarkPercentage(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/model/BaseShow;->bookMarkPercentage:I

    .line 2
    .line 3
    const/16 p1, 0x2e

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setBookmarkEpisodeToPlay(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/BaseShow;->bookmarkEpisodeToPlay:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    return-void
.end method

.method public setDurationInMins(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/BaseShow;->durationInMins:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setExtraInfo(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/BaseShow;->extraInfo:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setHasCC(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/BaseShow;->hasCC:Z

    .line 2
    .line 3
    return-void
.end method

.method public setLanguages(Lcom/apple/android/music/model/ShowsAndMoviesLanguages;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/BaseShow;->languages:Lcom/apple/android/music/model/ShowsAndMoviesLanguages;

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

.method public setSubTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/BaseShow;->subtitle:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setTitleEpisodeBookmark(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/BaseShow;->titleEpisodeBookmark:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
