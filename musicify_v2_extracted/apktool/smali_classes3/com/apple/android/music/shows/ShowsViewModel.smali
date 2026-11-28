.class public Lcom/apple/android/music/shows/ShowsViewModel;
.super Lcom/apple/android/music/common/StoreResponseViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/apple/android/music/common/StoreResponseViewModel<",
        "Lcom/apple/android/music/shows/c;",
        ">;"
    }
.end annotation


# static fields
.field private static final PREFERRED_TRAILER_FLAVORS:[Ljava/lang/String;

.field private static final TAG:Ljava/lang/String; = "ShowsViewModel"


# instance fields
.field private bookkeeperData:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "LU9/b;",
            ">;"
        }
    .end annotation
.end field

.field private castCrewSubtitleTextAppearanceSpan:Landroid/text/style/TextAppearanceSpan;

.field private castCrewValuesTextAppearanceSpan:Landroid/text/style/TextAppearanceSpan;

.field private extrasBackgroundColor:I

.field private hasSeasons:Z

.field private isEpisode:Z

.field private mainContentType:I

.field private recommendationId:Ljava/lang/String;

.field private showsGroupingPageResponse:Lcom/apple/android/music/model/ShowsGroupingPageResponse;

.field private titleLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private url:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const-string v0, "hdMusicVideo"

    .line 2
    .line 3
    const-string v1, "sdVideo"

    .line 4
    .line 5
    const-string v2, "720pHdVideo"

    .line 6
    .line 7
    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lcom/apple/android/music/shows/ShowsViewModel;->PREFERRED_TRAILER_FLAVORS:[Ljava/lang/String;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/StoreResponseViewModel;-><init>(Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    iput-boolean p1, p0, Lcom/apple/android/music/shows/ShowsViewModel;->isEpisode:Z

    .line 6
    .line 7
    iput-boolean p1, p0, Lcom/apple/android/music/shows/ShowsViewModel;->hasSeasons:Z

    .line 8
    .line 9
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 10
    .line 11
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/android/music/shows/ShowsViewModel;->titleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 15
    .line 16
    return-void
.end method

.method public static synthetic access$000()Landroid/content/Context;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/common/StoreResponseViewModel;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic b(Lcom/apple/android/music/shows/ShowsViewModel;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/shows/ShowsViewModel;->lambda$loadDataFromServer$0(Ljava/lang/Throwable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private buildSection(Ljava/util/Collection;Ljava/lang/String;I)Lcom/apple/android/music/model/PageModule;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "+",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;",
            "Ljava/lang/String;",
            "I)",
            "Lcom/apple/android/music/model/PageModule;"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    if-nez p0, :cond_2

    .line 8
    .line 9
    new-instance p0, Lcom/apple/android/music/model/PageModule;

    .line 10
    .line 11
    invoke-direct {p0}, Lcom/apple/android/music/model/PageModule;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, p2}, Lcom/apple/android/music/model/PageModule;->setTitle(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, p3}, Lcom/apple/android/music/model/PageModule;->setKind(I)V

    .line 18
    .line 19
    .line 20
    new-instance p2, Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 23
    .line 24
    .line 25
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    .line 31
    .line 32
    move-result p3

    .line 33
    if-eqz p3, :cond_1

    .line 34
    .line 35
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p3

    .line 39
    check-cast p3, Lcom/apple/android/music/model/CollectionItemView;

    .line 40
    .line 41
    if-eqz p3, :cond_0

    .line 42
    .line 43
    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    invoke-virtual {p0, p2}, Lcom/apple/android/music/model/PageModule;->setContentItems(Ljava/util/List;)V

    .line 48
    .line 49
    .line 50
    return-object p0

    .line 51
    :cond_2
    const/4 p0, 0x0

    .line 52
    return-object p0
.end method

.method public static bridge synthetic c(Lcom/apple/android/music/shows/ShowsViewModel;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/shows/ShowsViewModel;->recommendationId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic d(Lcom/apple/android/music/shows/ShowsViewModel;Lcom/apple/android/music/model/Show;Ljava/util/Map;)Ljava/util/ArrayList;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/shows/ShowsViewModel;->extractEpisodeIds(Lcom/apple/android/music/model/Show;Ljava/util/Map;)Ljava/util/ArrayList;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static bridge synthetic e(Lcom/apple/android/music/shows/ShowsViewModel;Lcom/apple/android/music/shows/ShowsViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/shows/ShowsViewModel;->processResponse(Lcom/apple/android/music/shows/ShowsViewModel;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private extractEpisodeIds(Lcom/apple/android/music/model/Show;Ljava/util/Map;)Ljava/util/ArrayList;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/model/Show;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;)",
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/model/Show;->getSeasons()Ljava/util/Map;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    if-eqz p1, :cond_3

    .line 11
    .line 12
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_3

    .line 25
    .line 26
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Ljava/util/Map$Entry;

    .line 31
    .line 32
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Lcom/apple/android/music/model/TvSeason;

    .line 37
    .line 38
    if-eqz v0, :cond_0

    .line 39
    .line 40
    invoke-virtual {v0}, Lcom/apple/android/music/model/TvSeason;->getChildrenIds()Ljava/util/List;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_1

    .line 49
    .line 50
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-interface {p2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    check-cast v1, Lcom/apple/android/music/model/CollectionItemView;

    .line 59
    .line 60
    if-eqz v1, :cond_1

    .line 61
    .line 62
    move-object v0, v1

    .line 63
    check-cast v0, Lcom/apple/android/music/model/TvSeason;

    .line 64
    .line 65
    :cond_1
    invoke-virtual {v0}, Lcom/apple/android/music/model/TvSeason;->getEpisodeMap()Ljava/util/Map;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    :cond_2
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    if-eqz v1, :cond_0

    .line 82
    .line 83
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    check-cast v1, Ljava/util/Map$Entry;

    .line 88
    .line 89
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    check-cast v1, Lcom/apple/android/music/model/TvEpisode;

    .line 94
    .line 95
    if-eqz v1, :cond_2

    .line 96
    .line 97
    invoke-virtual {v1}, Lcom/apple/android/music/model/BasePlaybackItem;->shouldBookmarkPlayPosition()Z

    .line 98
    .line 99
    .line 100
    move-result v2

    .line 101
    if-eqz v2, :cond_2

    .line 102
    .line 103
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    goto :goto_0

    .line 111
    :cond_3
    return-object p0
.end method

.method public static bridge synthetic f(Lcom/apple/android/music/shows/ShowsViewModel;LF/a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/shows/ShowsViewModel;->setBookkeeperData(Ljava/util/Map;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private fetchShowId(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public static bridge synthetic g(Lcom/apple/android/music/shows/ShowsViewModel;Lcom/apple/android/music/model/ShowsGroupingPageResponse;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/shows/ShowsViewModel;->setResponse(Lcom/apple/android/music/model/ShowsGroupingPageResponse;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private getBookkeeperData()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "LU9/b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/shows/ShowsViewModel;->bookkeeperData:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method private getCollectionItemFromStorePlatform(Ljava/util/List;Ljava/util/Map;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Ljava/lang/String;

    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-interface {p2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Lcom/apple/android/music/model/CollectionItemView;

    .line 29
    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    return-object p0
.end method

.method private getSecondarySubtitleTvEpisodes(Lcom/apple/android/music/model/TvEpisode;Z)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/model/TvEpisode;->getBrandType()Lcom/apple/android/music/model/Show$BrandType;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget-object v0, Lcom/apple/android/music/model/Show$BrandType;->LINEAR:Lcom/apple/android/music/model/Show$BrandType;

    .line 8
    .line 9
    :cond_0
    sget-object v1, Lcom/apple/android/music/shows/ShowsViewModel$d;->b:[I

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/model/TvEpisode;->getVideoSubType()Lcom/apple/android/music/model/TvEpisode$VideoSubType;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    aget v1, v1, v2

    .line 20
    .line 21
    const/4 v2, 0x1

    .line 22
    if-eq v1, v2, :cond_5

    .line 23
    .line 24
    const/4 v2, 0x2

    .line 25
    if-eq v1, v2, :cond_2

    .line 26
    .line 27
    const/4 p1, 0x3

    .line 28
    if-eq v1, p1, :cond_1

    .line 29
    .line 30
    const/4 p1, 0x4

    .line 31
    if-eq v1, p1, :cond_1

    .line 32
    .line 33
    const/4 p0, 0x0

    .line 34
    return-object p0

    .line 35
    :cond_1
    const p1, 0x7f140a0c

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/StoreResponseViewModel;->getString(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0

    .line 43
    :cond_2
    sget-object v1, Lcom/apple/android/music/model/Show$BrandType;->NONLINEAR:Lcom/apple/android/music/model/Show$BrandType;

    .line 44
    .line 45
    if-ne v0, v1, :cond_3

    .line 46
    .line 47
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseShow;->getComputedReleaseDate()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    if-eqz v0, :cond_3

    .line 52
    .line 53
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseShow;->getComputedReleaseDate()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    return-object p0

    .line 58
    :cond_3
    const v0, 0x7f1404ab

    .line 59
    .line 60
    .line 61
    if-eqz p2, :cond_4

    .line 62
    .line 63
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseShow;->getTrackNumber()I

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/common/StoreResponseViewModel;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    return-object p0

    .line 80
    :cond_4
    new-instance p2, Ljava/lang/StringBuilder;

    .line 81
    .line 82
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 83
    .line 84
    .line 85
    invoke-virtual {p1}, Lcom/apple/android/music/model/TvEpisode;->getSeasonNumber()I

    .line 86
    .line 87
    .line 88
    move-result v1

    .line 89
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    const v2, 0x7f1408fd

    .line 98
    .line 99
    .line 100
    invoke-virtual {p0, v2, v1}, Lcom/apple/android/music/common/StoreResponseViewModel;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    const-string v1, " - "

    .line 108
    .line 109
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseShow;->getTrackNumber()I

    .line 113
    .line 114
    .line 115
    move-result p1

    .line 116
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/common/StoreResponseViewModel;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object p0

    .line 128
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    return-object p0

    .line 136
    :cond_5
    const p1, 0x7f140a0d

    .line 137
    .line 138
    .line 139
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/StoreResponseViewModel;->getString(I)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object p0

    .line 143
    return-object p0
.end method

.method private getShowInformationViews(Lcom/apple/android/music/model/BaseShow;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/model/BaseShow;",
            ")",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/TextBlockDItem;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseShow;->getStudioName()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    new-instance v2, Lcom/apple/android/music/model/TextBlockDItem;

    .line 13
    .line 14
    invoke-direct {v2}, Lcom/apple/android/music/model/TextBlockDItem;-><init>()V

    .line 15
    .line 16
    .line 17
    const v3, 0x7f1409f6

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, v3}, Lcom/apple/android/music/common/StoreResponseViewModel;->getString(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    invoke-virtual {v2, v3}, Lcom/apple/android/music/model/BaseContentItem;->setTitle(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v2, v1}, Lcom/apple/android/music/model/TextBlockDItem;->setSubTitle(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseShow;->getComputedGenreName()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    new-instance v2, Lcom/apple/android/music/model/TextBlockDItem;

    .line 40
    .line 41
    invoke-direct {v2}, Lcom/apple/android/music/model/TextBlockDItem;-><init>()V

    .line 42
    .line 43
    .line 44
    const v3, 0x7f1409f0

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0, v3}, Lcom/apple/android/music/common/StoreResponseViewModel;->getString(I)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    invoke-virtual {v2, v3}, Lcom/apple/android/music/model/BaseContentItem;->setTitle(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v2, v1}, Lcom/apple/android/music/model/TextBlockDItem;->setSubTitle(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseShow;->getComputedReleaseDate()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    if-eqz v1, :cond_2

    .line 65
    .line 66
    new-instance v2, Lcom/apple/android/music/model/TextBlockDItem;

    .line 67
    .line 68
    invoke-direct {v2}, Lcom/apple/android/music/model/TextBlockDItem;-><init>()V

    .line 69
    .line 70
    .line 71
    const v3, 0x7f1409ef

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0, v3}, Lcom/apple/android/music/common/StoreResponseViewModel;->getString(I)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    invoke-virtual {v2, v3}, Lcom/apple/android/music/model/BaseContentItem;->setTitle(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v2, v1}, Lcom/apple/android/music/model/TextBlockDItem;->setSubTitle(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    :cond_2
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseShow;->getContentRating()Lcom/apple/android/music/model/ContentRating;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    if-eqz v1, :cond_3

    .line 92
    .line 93
    invoke-virtual {v1}, Lcom/apple/android/music/model/ContentRating;->getName()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    goto :goto_0

    .line 98
    :cond_3
    const/4 v1, 0x0

    .line 99
    :goto_0
    if-eqz v1, :cond_4

    .line 100
    .line 101
    new-instance v2, Lcom/apple/android/music/model/TextBlockDItem;

    .line 102
    .line 103
    invoke-direct {v2}, Lcom/apple/android/music/model/TextBlockDItem;-><init>()V

    .line 104
    .line 105
    .line 106
    const v3, 0x7f1409f4

    .line 107
    .line 108
    .line 109
    invoke-virtual {p0, v3}, Lcom/apple/android/music/common/StoreResponseViewModel;->getString(I)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    invoke-virtual {v2, p0}, Lcom/apple/android/music/model/BaseContentItem;->setTitle(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v2, v1}, Lcom/apple/android/music/model/TextBlockDItem;->setSubTitle(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    :cond_4
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseShow;->getComputedReleaseDate()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getCopyright()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    if-eqz p0, :cond_5

    .line 130
    .line 131
    new-instance p1, Lcom/apple/android/music/model/TextBlockDItem;

    .line 132
    .line 133
    invoke-direct {p1}, Lcom/apple/android/music/model/TextBlockDItem;-><init>()V

    .line 134
    .line 135
    .line 136
    const-string v1, ""

    .line 137
    .line 138
    invoke-virtual {p1, v1}, Lcom/apple/android/music/model/BaseContentItem;->setTitle(Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {p1, v1}, Lcom/apple/android/music/model/TextBlockDItem;->setSubTitle(Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    new-instance p1, Lcom/apple/android/music/model/TextBlockDItem;

    .line 148
    .line 149
    invoke-direct {p1}, Lcom/apple/android/music/model/TextBlockDItem;-><init>()V

    .line 150
    .line 151
    .line 152
    invoke-virtual {p1, v1}, Lcom/apple/android/music/model/BaseContentItem;->setTitle(Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {p1, p0}, Lcom/apple/android/music/model/TextBlockDItem;->setSubTitle(Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    :cond_5
    return-object v0
.end method

.method private synthetic lambda$loadDataFromServer$0(Ljava/lang/Throwable;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/StoreResponseViewModel;->getPageResponse()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    new-instance v0, Lcom/apple/android/music/common/T0;

    .line 6
    .line 7
    sget-object v1, Lcom/apple/android/music/common/U0;->FAIL:Lcom/apple/android/music/common/U0;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-direct {v0, v1, v2, p1}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private postTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/shows/ShowsViewModel;->titleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private processResponse(Lcom/apple/android/music/shows/ShowsViewModel;)V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v6, v0, Lcom/apple/android/music/shows/ShowsViewModel;->showsGroupingPageResponse:Lcom/apple/android/music/model/ShowsGroupingPageResponse;

    .line 4
    .line 5
    iget-object v5, v0, Lcom/apple/android/music/shows/ShowsViewModel;->bookkeeperData:Ljava/util/Map;

    .line 6
    .line 7
    invoke-virtual {v6}, Lcom/apple/android/music/model/GroupingPageResponse;->getRootPageModule()Lcom/apple/android/music/model/PageModule;

    .line 8
    .line 9
    .line 10
    move-result-object v7

    .line 11
    invoke-virtual {v6}, Lcom/apple/android/music/model/GroupingPageResponse;->getPageData()Lcom/apple/android/music/model/GroupingPageData;

    .line 12
    .line 13
    .line 14
    move-result-object v8

    .line 15
    new-instance v9, Lcom/apple/android/music/model/ShowsPageModule;

    .line 16
    .line 17
    invoke-direct {v9}, Lcom/apple/android/music/model/ShowsPageModule;-><init>()V

    .line 18
    .line 19
    .line 20
    new-instance v1, Ljava/util/LinkedList;

    .line 21
    .line 22
    invoke-direct {v1}, Ljava/util/LinkedList;-><init>()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v9, v1}, Lcom/apple/android/music/model/PageModule;->setContentItems(Ljava/util/List;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v6}, Lcom/apple/android/music/model/BaseStorePlatformResponse;->getStorePlatformData()Ljava/util/Map;

    .line 29
    .line 30
    .line 31
    move-result-object v10

    .line 32
    const/4 v11, 0x0

    .line 33
    iput-boolean v11, v0, Lcom/apple/android/music/shows/ShowsViewModel;->isEpisode:Z

    .line 34
    .line 35
    if-eqz v8, :cond_37

    .line 36
    .line 37
    invoke-virtual {v8}, Lcom/apple/android/music/model/GroupingPageData;->getId()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    if-eqz v1, :cond_37

    .line 42
    .line 43
    invoke-virtual {v8}, Lcom/apple/android/music/model/GroupingPageData;->getId()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-interface {v10, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    move-object v13, v1

    .line 52
    check-cast v13, Lcom/apple/android/music/model/CollectionItemView;

    .line 53
    .line 54
    invoke-virtual {v0}, Lcom/apple/android/music/shows/ShowsViewModel;->getTitle()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    if-nez v1, :cond_0

    .line 59
    .line 60
    if-eqz v13, :cond_0

    .line 61
    .line 62
    invoke-interface {v13}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-direct {v0, v1}, Lcom/apple/android/music/shows/ShowsViewModel;->postTitle(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    :cond_0
    instance-of v14, v13, Lcom/apple/android/music/model/BaseShow;

    .line 70
    .line 71
    if-eqz v14, :cond_1

    .line 72
    .line 73
    invoke-virtual {v9, v13}, Lcom/apple/android/music/model/ShowsPageModule;->addCollection(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 74
    .line 75
    .line 76
    :cond_1
    instance-of v1, v13, Lcom/apple/android/music/model/Show;

    .line 77
    .line 78
    const/4 v15, 0x1

    .line 79
    const/16 v2, 0x146

    .line 80
    .line 81
    if-eqz v1, :cond_7

    .line 82
    .line 83
    move v1, v2

    .line 84
    move-object v2, v13

    .line 85
    check-cast v2, Lcom/apple/android/music/model/Show;

    .line 86
    .line 87
    invoke-virtual {v2}, Lcom/apple/android/music/model/Show;->getSeasons()Ljava/util/Map;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    if-eqz v3, :cond_6

    .line 92
    .line 93
    invoke-virtual {v2}, Lcom/apple/android/music/model/Show;->getSeasons()Ljava/util/Map;

    .line 94
    .line 95
    .line 96
    move-result-object v3

    .line 97
    invoke-interface {v3}, Ljava/util/Map;->size()I

    .line 98
    .line 99
    .line 100
    move-result v4

    .line 101
    if-le v4, v15, :cond_2

    .line 102
    .line 103
    iput-boolean v15, v0, Lcom/apple/android/music/shows/ShowsViewModel;->hasSeasons:Z

    .line 104
    .line 105
    :cond_2
    invoke-virtual {v2}, Lcom/apple/android/music/model/Show;->getSeasons()Ljava/util/Map;

    .line 106
    .line 107
    .line 108
    move-result-object v3

    .line 109
    new-instance v1, Ljava/util/ArrayList;

    .line 110
    .line 111
    invoke-interface {v3}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 116
    .line 117
    .line 118
    invoke-direct {v0, v1, v10}, Lcom/apple/android/music/shows/ShowsViewModel;->getCollectionItemFromStorePlatform(Ljava/util/List;Ljava/util/Map;)Ljava/util/List;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    new-instance v3, Ljava/util/ArrayList;

    .line 123
    .line 124
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 125
    .line 126
    .line 127
    new-instance v12, Ljava/util/ArrayList;

    .line 128
    .line 129
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 130
    .line 131
    .line 132
    new-instance v15, Ljava/util/ArrayList;

    .line 133
    .line 134
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 135
    .line 136
    .line 137
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 138
    .line 139
    .line 140
    move-result-object v17

    .line 141
    :goto_0
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->hasNext()Z

    .line 142
    .line 143
    .line 144
    move-result v1

    .line 145
    if-eqz v1, :cond_5

    .line 146
    .line 147
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v1

    .line 151
    check-cast v1, Lcom/apple/android/music/model/CollectionItemView;

    .line 152
    .line 153
    check-cast v1, Lcom/apple/android/music/model/TvSeason;

    .line 154
    .line 155
    invoke-virtual {v1}, Lcom/apple/android/music/model/TvSeason;->getEpisodeMap()Ljava/util/Map;

    .line 156
    .line 157
    .line 158
    move-result-object v18

    .line 159
    invoke-interface/range {v18 .. v18}, Ljava/util/Map;->size()I

    .line 160
    .line 161
    .line 162
    move-result v18

    .line 163
    if-lez v18, :cond_4

    .line 164
    .line 165
    invoke-virtual {v1}, Lcom/apple/android/music/model/TvSeason;->getEpisodeMap()Ljava/util/Map;

    .line 166
    .line 167
    .line 168
    move-result-object v18

    .line 169
    invoke-interface/range {v18 .. v18}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 170
    .line 171
    .line 172
    move-result-object v18

    .line 173
    move-object/from16 v20, v3

    .line 174
    .line 175
    move-object v3, v1

    .line 176
    move-object/from16 v1, v18

    .line 177
    .line 178
    move-object/from16 v18, v6

    .line 179
    .line 180
    move-object/from16 v6, v20

    .line 181
    .line 182
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/shows/ShowsViewModel;->sortEpisodes(Ljava/util/Collection;Lcom/apple/android/music/model/Show;Lcom/apple/android/music/model/TvSeason;ILjava/util/Map;)Ljava/util/HashMap;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    sget-object v11, Lcom/apple/android/music/model/TvEpisode$VideoSubType;->TRAILER:Lcom/apple/android/music/model/TvEpisode$VideoSubType;

    .line 187
    .line 188
    invoke-virtual {v1, v11}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v11

    .line 192
    check-cast v11, Ljava/util/Collection;

    .line 193
    .line 194
    move-object/from16 v19, v7

    .line 195
    .line 196
    const/4 v7, 0x0

    .line 197
    invoke-virtual {v6, v7, v11}, Ljava/util/ArrayList;->addAll(ILjava/util/Collection;)Z

    .line 198
    .line 199
    .line 200
    sget-object v11, Lcom/apple/android/music/model/TvEpisode$VideoSubType;->SEASONBONUS:Lcom/apple/android/music/model/TvEpisode$VideoSubType;

    .line 201
    .line 202
    invoke-virtual {v1, v11}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v11

    .line 206
    check-cast v11, Ljava/util/Collection;

    .line 207
    .line 208
    invoke-virtual {v12, v7, v11}, Ljava/util/ArrayList;->addAll(ILjava/util/Collection;)Z

    .line 209
    .line 210
    .line 211
    sget-object v7, Lcom/apple/android/music/model/TvEpisode$VideoSubType;->EPISODE:Lcom/apple/android/music/model/TvEpisode$VideoSubType;

    .line 212
    .line 213
    invoke-virtual {v1, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object v1

    .line 217
    check-cast v1, Ljava/util/List;

    .line 218
    .line 219
    invoke-virtual {v3, v1}, Lcom/apple/android/music/model/TvSeason;->setEpisodes(Ljava/util/List;)V

    .line 220
    .line 221
    .line 222
    const/4 v7, 0x1

    .line 223
    if-le v4, v7, :cond_3

    .line 224
    .line 225
    invoke-virtual {v3}, Lcom/apple/android/music/model/TvSeason;->getSeasonNumber()I

    .line 226
    .line 227
    .line 228
    move-result v7

    .line 229
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 230
    .line 231
    .line 232
    move-result-object v7

    .line 233
    filled-new-array {v7}, [Ljava/lang/Object;

    .line 234
    .line 235
    .line 236
    move-result-object v7

    .line 237
    const v11, 0x7f1408fd

    .line 238
    .line 239
    .line 240
    invoke-virtual {v0, v11, v7}, Lcom/apple/android/music/common/StoreResponseViewModel;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v7

    .line 244
    const/16 v11, 0x18f

    .line 245
    .line 246
    invoke-direct {v0, v1, v7, v11}, Lcom/apple/android/music/shows/ShowsViewModel;->buildSection(Ljava/util/Collection;Ljava/lang/String;I)Lcom/apple/android/music/model/PageModule;

    .line 247
    .line 248
    .line 249
    move-result-object v1

    .line 250
    invoke-virtual {v9, v1}, Lcom/apple/android/music/model/ShowsPageModule;->addCollection(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 251
    .line 252
    .line 253
    goto :goto_1

    .line 254
    :cond_3
    new-instance v7, Lcom/apple/android/music/model/PageModule;

    .line 255
    .line 256
    invoke-direct {v7}, Lcom/apple/android/music/model/PageModule;-><init>()V

    .line 257
    .line 258
    .line 259
    const v11, 0x7f1404ac

    .line 260
    .line 261
    .line 262
    invoke-virtual {v0, v11}, Lcom/apple/android/music/common/StoreResponseViewModel;->getString(I)Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object v11

    .line 266
    invoke-virtual {v7, v11}, Lcom/apple/android/music/model/PageModule;->setTitle(Ljava/lang/String;)V

    .line 267
    .line 268
    .line 269
    const/16 v11, 0x18e

    .line 270
    .line 271
    invoke-virtual {v7, v11}, Lcom/apple/android/music/model/PageModule;->setKind(I)V

    .line 272
    .line 273
    .line 274
    invoke-virtual {v9, v7}, Lcom/apple/android/music/model/ShowsPageModule;->addCollection(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 275
    .line 276
    .line 277
    invoke-virtual {v9, v1}, Lcom/apple/android/music/model/ShowsPageModule;->addCollections(Ljava/util/List;)V

    .line 278
    .line 279
    .line 280
    :goto_1
    invoke-virtual {v15, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 281
    .line 282
    .line 283
    goto :goto_2

    .line 284
    :cond_4
    move-object/from16 v18, v6

    .line 285
    .line 286
    move-object/from16 v19, v7

    .line 287
    .line 288
    move-object v6, v3

    .line 289
    :goto_2
    move-object v3, v6

    .line 290
    move-object/from16 v6, v18

    .line 291
    .line 292
    move-object/from16 v7, v19

    .line 293
    .line 294
    const/4 v11, 0x0

    .line 295
    goto/16 :goto_0

    .line 296
    .line 297
    :cond_5
    move-object/from16 v18, v6

    .line 298
    .line 299
    move-object/from16 v19, v7

    .line 300
    .line 301
    move-object v6, v3

    .line 302
    invoke-virtual {v6, v12}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 303
    .line 304
    .line 305
    const v1, 0x7f140b55

    .line 306
    .line 307
    .line 308
    invoke-virtual {v0, v1}, Lcom/apple/android/music/common/StoreResponseViewModel;->getString(I)Ljava/lang/String;

    .line 309
    .line 310
    .line 311
    move-result-object v1

    .line 312
    const/16 v3, 0x146

    .line 313
    .line 314
    invoke-direct {v0, v6, v1, v3}, Lcom/apple/android/music/shows/ShowsViewModel;->buildSection(Ljava/util/Collection;Ljava/lang/String;I)Lcom/apple/android/music/model/PageModule;

    .line 315
    .line 316
    .line 317
    move-result-object v1

    .line 318
    invoke-virtual {v9, v1}, Lcom/apple/android/music/model/ShowsPageModule;->addCollection(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 319
    .line 320
    .line 321
    invoke-virtual {v2, v15}, Lcom/apple/android/music/model/Show;->setTvSeasonList(Ljava/util/List;)V

    .line 322
    .line 323
    .line 324
    invoke-direct {v0, v2, v5}, Lcom/apple/android/music/shows/ShowsViewModel;->setBookMarkDataForShow(Lcom/apple/android/music/model/Show;Ljava/util/Map;)V

    .line 325
    .line 326
    .line 327
    goto/16 :goto_a

    .line 328
    .line 329
    :cond_6
    move v3, v1

    .line 330
    move-object/from16 v18, v6

    .line 331
    .line 332
    move-object/from16 v19, v7

    .line 333
    .line 334
    goto/16 :goto_a

    .line 335
    .line 336
    :cond_7
    move v3, v2

    .line 337
    move-object/from16 v18, v6

    .line 338
    .line 339
    move-object/from16 v19, v7

    .line 340
    .line 341
    instance-of v1, v13, Lcom/apple/android/music/model/Movie;

    .line 342
    .line 343
    if-eqz v1, :cond_e

    .line 344
    .line 345
    move-object v1, v13

    .line 346
    check-cast v1, Lcom/apple/android/music/model/Movie;

    .line 347
    .line 348
    invoke-virtual {v1}, Lcom/apple/android/music/model/Movie;->getMovieClips()Ljava/util/List;

    .line 349
    .line 350
    .line 351
    move-result-object v1

    .line 352
    new-instance v2, Ljava/util/ArrayList;

    .line 353
    .line 354
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 355
    .line 356
    .line 357
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 358
    .line 359
    .line 360
    move-result-object v1

    .line 361
    :goto_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 362
    .line 363
    .line 364
    move-result v4

    .line 365
    if-eqz v4, :cond_c

    .line 366
    .line 367
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 368
    .line 369
    .line 370
    move-result-object v4

    .line 371
    check-cast v4, Ljava/util/List;

    .line 372
    .line 373
    const/4 v7, 0x0

    .line 374
    :goto_4
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 375
    .line 376
    .line 377
    move-result v6

    .line 378
    if-ge v7, v6, :cond_b

    .line 379
    .line 380
    invoke-interface {v4, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 381
    .line 382
    .line 383
    move-result-object v6

    .line 384
    check-cast v6, Lcom/apple/android/music/model/Trailer;

    .line 385
    .line 386
    sget-object v11, Lcom/apple/android/music/shows/ShowsViewModel;->PREFERRED_TRAILER_FLAVORS:[Ljava/lang/String;

    .line 387
    .line 388
    array-length v12, v11

    .line 389
    const/4 v15, 0x0

    .line 390
    :goto_5
    if-ge v15, v12, :cond_9

    .line 391
    .line 392
    aget-object v3, v11, v15

    .line 393
    .line 394
    move-object/from16 v17, v1

    .line 395
    .line 396
    invoke-virtual {v6}, Lcom/apple/android/music/model/Trailer;->getFlavor()Ljava/lang/String;

    .line 397
    .line 398
    .line 399
    move-result-object v1

    .line 400
    invoke-virtual {v3, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 401
    .line 402
    .line 403
    move-result v1

    .line 404
    if-eqz v1, :cond_8

    .line 405
    .line 406
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 407
    .line 408
    .line 409
    goto :goto_6

    .line 410
    :cond_8
    add-int/lit8 v15, v15, 0x1

    .line 411
    .line 412
    move-object/from16 v1, v17

    .line 413
    .line 414
    const/16 v3, 0x146

    .line 415
    .line 416
    goto :goto_5

    .line 417
    :cond_9
    move-object/from16 v17, v1

    .line 418
    .line 419
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 420
    .line 421
    .line 422
    move-result v1

    .line 423
    const/16 v16, 0x1

    .line 424
    .line 425
    add-int/lit8 v1, v1, -0x1

    .line 426
    .line 427
    if-ne v7, v1, :cond_a

    .line 428
    .line 429
    invoke-virtual {v6}, Lcom/apple/android/music/model/Trailer;->getFlavor()Ljava/lang/String;

    .line 430
    .line 431
    .line 432
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 433
    .line 434
    .line 435
    goto :goto_6

    .line 436
    :cond_a
    add-int/lit8 v7, v7, 0x1

    .line 437
    .line 438
    move-object/from16 v1, v17

    .line 439
    .line 440
    const/16 v3, 0x146

    .line 441
    .line 442
    goto :goto_4

    .line 443
    :cond_b
    move-object/from16 v17, v1

    .line 444
    .line 445
    :goto_6
    move-object/from16 v1, v17

    .line 446
    .line 447
    const/16 v3, 0x146

    .line 448
    .line 449
    goto :goto_3

    .line 450
    :cond_c
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 451
    .line 452
    .line 453
    move-result v1

    .line 454
    if-nez v1, :cond_11

    .line 455
    .line 456
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 457
    .line 458
    .line 459
    move-result v1

    .line 460
    const/4 v7, 0x1

    .line 461
    if-ne v1, v7, :cond_d

    .line 462
    .line 463
    const v1, 0x7f140a0d

    .line 464
    .line 465
    .line 466
    :goto_7
    invoke-virtual {v0, v1}, Lcom/apple/android/music/common/StoreResponseViewModel;->getString(I)Ljava/lang/String;

    .line 467
    .line 468
    .line 469
    move-result-object v1

    .line 470
    const/16 v3, 0x146

    .line 471
    .line 472
    goto :goto_8

    .line 473
    :cond_d
    const v1, 0x7f140b54

    .line 474
    .line 475
    .line 476
    goto :goto_7

    .line 477
    :goto_8
    invoke-direct {v0, v2, v1, v3}, Lcom/apple/android/music/shows/ShowsViewModel;->buildSection(Ljava/util/Collection;Ljava/lang/String;I)Lcom/apple/android/music/model/PageModule;

    .line 478
    .line 479
    .line 480
    move-result-object v1

    .line 481
    invoke-virtual {v9, v1}, Lcom/apple/android/music/model/ShowsPageModule;->addCollection(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 482
    .line 483
    .line 484
    goto :goto_a

    .line 485
    :cond_e
    instance-of v1, v13, Lcom/apple/android/music/model/TvEpisode;

    .line 486
    .line 487
    if-eqz v1, :cond_11

    .line 488
    .line 489
    const/4 v7, 0x1

    .line 490
    iput-boolean v7, v0, Lcom/apple/android/music/shows/ShowsViewModel;->isEpisode:Z

    .line 491
    .line 492
    move-object v1, v13

    .line 493
    check-cast v1, Lcom/apple/android/music/model/TvEpisode;

    .line 494
    .line 495
    invoke-direct {v0, v1, v7}, Lcom/apple/android/music/shows/ShowsViewModel;->getSecondarySubtitleTvEpisodes(Lcom/apple/android/music/model/TvEpisode;Z)Ljava/lang/String;

    .line 496
    .line 497
    .line 498
    move-result-object v2

    .line 499
    invoke-virtual {v1, v2}, Lcom/apple/android/music/model/BaseShow;->setExtraInfo(Ljava/lang/String;)V

    .line 500
    .line 501
    .line 502
    invoke-virtual {v8}, Lcom/apple/android/music/model/GroupingPageData;->getOtherEpisodes()Ljava/util/List;

    .line 503
    .line 504
    .line 505
    move-result-object v1

    .line 506
    if-eqz v1, :cond_11

    .line 507
    .line 508
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 509
    .line 510
    .line 511
    move-result v2

    .line 512
    if-lez v2, :cond_11

    .line 513
    .line 514
    invoke-direct {v0, v1, v10}, Lcom/apple/android/music/shows/ShowsViewModel;->getCollectionItemFromStorePlatform(Ljava/util/List;Ljava/util/Map;)Ljava/util/List;

    .line 515
    .line 516
    .line 517
    move-result-object v1

    .line 518
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 519
    .line 520
    .line 521
    move-result v2

    .line 522
    if-lez v2, :cond_11

    .line 523
    .line 524
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 525
    .line 526
    .line 527
    move-result-object v2

    .line 528
    :cond_f
    :goto_9
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 529
    .line 530
    .line 531
    move-result v3

    .line 532
    if-eqz v3, :cond_10

    .line 533
    .line 534
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 535
    .line 536
    .line 537
    move-result-object v3

    .line 538
    check-cast v3, Lcom/apple/android/music/model/CollectionItemView;

    .line 539
    .line 540
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 541
    .line 542
    .line 543
    move-result v4

    .line 544
    const/16 v6, 0x1b

    .line 545
    .line 546
    if-ne v4, v6, :cond_f

    .line 547
    .line 548
    check-cast v3, Lcom/apple/android/music/model/TvEpisode;

    .line 549
    .line 550
    const/4 v7, 0x1

    .line 551
    invoke-direct {v0, v3, v7}, Lcom/apple/android/music/shows/ShowsViewModel;->getSecondarySubtitleTvEpisodes(Lcom/apple/android/music/model/TvEpisode;Z)Ljava/lang/String;

    .line 552
    .line 553
    .line 554
    move-result-object v4

    .line 555
    invoke-virtual {v3, v4}, Lcom/apple/android/music/model/TvEpisode;->setSecondarySubTitle(Ljava/lang/String;)V

    .line 556
    .line 557
    .line 558
    goto :goto_9

    .line 559
    :cond_10
    const v2, 0x7f1406f9

    .line 560
    .line 561
    .line 562
    invoke-virtual {v0, v2}, Lcom/apple/android/music/common/StoreResponseViewModel;->getString(I)Ljava/lang/String;

    .line 563
    .line 564
    .line 565
    move-result-object v2

    .line 566
    const/16 v3, 0x146

    .line 567
    .line 568
    invoke-direct {v0, v1, v2, v3}, Lcom/apple/android/music/shows/ShowsViewModel;->buildSection(Ljava/util/Collection;Ljava/lang/String;I)Lcom/apple/android/music/model/PageModule;

    .line 569
    .line 570
    .line 571
    move-result-object v1

    .line 572
    if-eqz v1, :cond_11

    .line 573
    .line 574
    invoke-virtual {v9, v1}, Lcom/apple/android/music/model/ShowsPageModule;->addCollection(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 575
    .line 576
    .line 577
    :cond_11
    :goto_a
    if-eqz v14, :cond_36

    .line 578
    .line 579
    check-cast v13, Lcom/apple/android/music/model/BaseShow;

    .line 580
    .line 581
    invoke-virtual {v13}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 582
    .line 583
    .line 584
    move-result-object v1

    .line 585
    invoke-interface {v5, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 586
    .line 587
    .line 588
    move-result-object v1

    .line 589
    check-cast v1, LU9/b;

    .line 590
    .line 591
    invoke-direct {v0, v13, v1}, Lcom/apple/android/music/shows/ShowsViewModel;->setBookKeeperTime(Lcom/apple/android/music/model/BaseShow;LU9/b;)V

    .line 592
    .line 593
    .line 594
    invoke-virtual {v13}, Lcom/apple/android/music/model/BasePlaybackItem;->getPlaybackDuration()J

    .line 595
    .line 596
    .line 597
    move-result-wide v1

    .line 598
    const-wide/16 v3, 0x0

    .line 599
    .line 600
    cmp-long v3, v1, v3

    .line 601
    .line 602
    if-lez v3, :cond_14

    .line 603
    .line 604
    const-wide/16 v3, 0x3c

    .line 605
    .line 606
    div-long/2addr v1, v3

    .line 607
    long-to-int v1, v1

    .line 608
    div-int/lit8 v2, v1, 0x3c

    .line 609
    .line 610
    rem-int/lit8 v1, v1, 0x3c

    .line 611
    .line 612
    new-instance v3, Ljava/lang/StringBuilder;

    .line 613
    .line 614
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 615
    .line 616
    .line 617
    if-lez v2, :cond_12

    .line 618
    .line 619
    invoke-virtual {v0}, Lcom/apple/android/music/common/StoreResponseViewModel;->getResources()Landroid/content/res/Resources;

    .line 620
    .line 621
    .line 622
    move-result-object v4

    .line 623
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 624
    .line 625
    .line 626
    move-result-object v2

    .line 627
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 628
    .line 629
    .line 630
    move-result-object v2

    .line 631
    const v5, 0x7f1409e7

    .line 632
    .line 633
    .line 634
    invoke-virtual {v4, v5, v2}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 635
    .line 636
    .line 637
    move-result-object v2

    .line 638
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 639
    .line 640
    .line 641
    const-string v2, " "

    .line 642
    .line 643
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 644
    .line 645
    .line 646
    :cond_12
    if-lez v1, :cond_13

    .line 647
    .line 648
    invoke-virtual {v0}, Lcom/apple/android/music/common/StoreResponseViewModel;->getResources()Landroid/content/res/Resources;

    .line 649
    .line 650
    .line 651
    move-result-object v2

    .line 652
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 653
    .line 654
    .line 655
    move-result-object v1

    .line 656
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 657
    .line 658
    .line 659
    move-result-object v1

    .line 660
    const v4, 0x7f1409e8

    .line 661
    .line 662
    .line 663
    invoke-virtual {v2, v4, v1}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 664
    .line 665
    .line 666
    move-result-object v1

    .line 667
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 668
    .line 669
    .line 670
    :cond_13
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 671
    .line 672
    .line 673
    move-result-object v1

    .line 674
    invoke-virtual {v13, v1}, Lcom/apple/android/music/model/BaseShow;->setDurationInMins(Ljava/lang/String;)V

    .line 675
    .line 676
    .line 677
    :cond_14
    invoke-virtual {v13}, Lcom/apple/android/music/model/BaseShow;->getPlaylistIds()Ljava/util/List;

    .line 678
    .line 679
    .line 680
    move-result-object v1

    .line 681
    if-eqz v1, :cond_19

    .line 682
    .line 683
    invoke-direct {v0, v1, v10}, Lcom/apple/android/music/shows/ShowsViewModel;->getCollectionItemFromStorePlatform(Ljava/util/List;Ljava/util/Map;)Ljava/util/List;

    .line 684
    .line 685
    .line 686
    move-result-object v1

    .line 687
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 688
    .line 689
    .line 690
    move-result-object v1

    .line 691
    :cond_15
    :goto_b
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 692
    .line 693
    .line 694
    move-result v2

    .line 695
    if-eqz v2, :cond_19

    .line 696
    .line 697
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 698
    .line 699
    .line 700
    move-result-object v2

    .line 701
    check-cast v2, Lcom/apple/android/music/model/CollectionItemView;

    .line 702
    .line 703
    check-cast v2, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 704
    .line 705
    if-eqz v2, :cond_15

    .line 706
    .line 707
    invoke-virtual {v2}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getChildren()Ljava/util/Map;

    .line 708
    .line 709
    .line 710
    move-result-object v3

    .line 711
    if-eqz v3, :cond_15

    .line 712
    .line 713
    invoke-virtual {v2}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getChildren()Ljava/util/Map;

    .line 714
    .line 715
    .line 716
    move-result-object v3

    .line 717
    invoke-interface {v3}, Ljava/util/Map;->size()I

    .line 718
    .line 719
    .line 720
    move-result v3

    .line 721
    if-lez v3, :cond_15

    .line 722
    .line 723
    const v3, 0x7f140ab5

    .line 724
    .line 725
    .line 726
    invoke-virtual {v0, v3}, Lcom/apple/android/music/common/StoreResponseViewModel;->getString(I)Ljava/lang/String;

    .line 727
    .line 728
    .line 729
    move-result-object v3

    .line 730
    instance-of v4, v13, Lcom/apple/android/music/model/Movie;

    .line 731
    .line 732
    if-eqz v4, :cond_16

    .line 733
    .line 734
    const v3, 0x7f140a07

    .line 735
    .line 736
    .line 737
    invoke-virtual {v0, v3}, Lcom/apple/android/music/common/StoreResponseViewModel;->getString(I)Ljava/lang/String;

    .line 738
    .line 739
    .line 740
    move-result-object v3

    .line 741
    :cond_16
    new-instance v4, Ljava/util/ArrayList;

    .line 742
    .line 743
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 744
    .line 745
    .line 746
    invoke-virtual {v2}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getChildrenIds()Ljava/util/List;

    .line 747
    .line 748
    .line 749
    move-result-object v5

    .line 750
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 751
    .line 752
    .line 753
    move-result-object v5

    .line 754
    :cond_17
    :goto_c
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 755
    .line 756
    .line 757
    move-result v6

    .line 758
    if-eqz v6, :cond_18

    .line 759
    .line 760
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 761
    .line 762
    .line 763
    move-result-object v6

    .line 764
    check-cast v6, Ljava/lang/String;

    .line 765
    .line 766
    invoke-virtual {v2}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getChildren()Ljava/util/Map;

    .line 767
    .line 768
    .line 769
    move-result-object v7

    .line 770
    invoke-interface {v7, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 771
    .line 772
    .line 773
    move-result-object v6

    .line 774
    check-cast v6, Lcom/apple/android/music/model/CollectionItemView;

    .line 775
    .line 776
    if-eqz v6, :cond_17

    .line 777
    .line 778
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 779
    .line 780
    .line 781
    goto :goto_c

    .line 782
    :cond_18
    const/16 v2, 0x147

    .line 783
    .line 784
    invoke-direct {v0, v4, v3, v2}, Lcom/apple/android/music/shows/ShowsViewModel;->buildSection(Ljava/util/Collection;Ljava/lang/String;I)Lcom/apple/android/music/model/PageModule;

    .line 785
    .line 786
    .line 787
    move-result-object v2

    .line 788
    invoke-virtual {v9, v2}, Lcom/apple/android/music/model/ShowsPageModule;->addCollection(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 789
    .line 790
    .line 791
    goto :goto_b

    .line 792
    :cond_19
    instance-of v1, v13, Lcom/apple/android/music/model/Movie;

    .line 793
    .line 794
    if-eqz v1, :cond_1a

    .line 795
    .line 796
    invoke-virtual {v8}, Lcom/apple/android/music/model/GroupingPageData;->getXmerchAdamIds()Ljava/util/List;

    .line 797
    .line 798
    .line 799
    move-result-object v2

    .line 800
    if-eqz v2, :cond_1a

    .line 801
    .line 802
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 803
    .line 804
    .line 805
    move-result v3

    .line 806
    if-lez v3, :cond_1a

    .line 807
    .line 808
    invoke-direct {v0, v2, v10}, Lcom/apple/android/music/shows/ShowsViewModel;->getCollectionItemFromStorePlatform(Ljava/util/List;Ljava/util/Map;)Ljava/util/List;

    .line 809
    .line 810
    .line 811
    move-result-object v2

    .line 812
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 813
    .line 814
    .line 815
    move-result v3

    .line 816
    if-lez v3, :cond_1a

    .line 817
    .line 818
    const v3, 0x7f1409e9

    .line 819
    .line 820
    .line 821
    invoke-virtual {v0, v3}, Lcom/apple/android/music/common/StoreResponseViewModel;->getString(I)Ljava/lang/String;

    .line 822
    .line 823
    .line 824
    move-result-object v3

    .line 825
    const/16 v4, 0x146

    .line 826
    .line 827
    invoke-direct {v0, v2, v3, v4}, Lcom/apple/android/music/shows/ShowsViewModel;->buildSection(Ljava/util/Collection;Ljava/lang/String;I)Lcom/apple/android/music/model/PageModule;

    .line 828
    .line 829
    .line 830
    move-result-object v2

    .line 831
    if-eqz v2, :cond_1a

    .line 832
    .line 833
    invoke-virtual {v9, v2}, Lcom/apple/android/music/model/ShowsPageModule;->addCollection(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 834
    .line 835
    .line 836
    :cond_1a
    if-eqz v19, :cond_1c

    .line 837
    .line 838
    invoke-virtual/range {v19 .. v19}, Lcom/apple/android/music/model/PageModule;->getChildren()Ljava/util/List;

    .line 839
    .line 840
    .line 841
    move-result-object v2

    .line 842
    if-eqz v2, :cond_1c

    .line 843
    .line 844
    invoke-virtual/range {v19 .. v19}, Lcom/apple/android/music/model/PageModule;->getChildren()Ljava/util/List;

    .line 845
    .line 846
    .line 847
    move-result-object v2

    .line 848
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 849
    .line 850
    .line 851
    move-result v2

    .line 852
    if-lez v2, :cond_1c

    .line 853
    .line 854
    invoke-virtual/range {v19 .. v19}, Lcom/apple/android/music/model/PageModule;->getChildren()Ljava/util/List;

    .line 855
    .line 856
    .line 857
    move-result-object v2

    .line 858
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 859
    .line 860
    .line 861
    move-result-object v2

    .line 862
    :cond_1b
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 863
    .line 864
    .line 865
    move-result v3

    .line 866
    if-eqz v3, :cond_1c

    .line 867
    .line 868
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 869
    .line 870
    .line 871
    move-result-object v3

    .line 872
    check-cast v3, Lcom/apple/android/music/model/PageModule;

    .line 873
    .line 874
    if-eqz v3, :cond_1b

    .line 875
    .line 876
    invoke-virtual {v9, v3}, Lcom/apple/android/music/model/ShowsPageModule;->addCollection(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 877
    .line 878
    .line 879
    invoke-virtual {v3}, Lcom/apple/android/music/model/PageModule;->getChildren()Ljava/util/List;

    .line 880
    .line 881
    .line 882
    move-result-object v3

    .line 883
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 884
    .line 885
    .line 886
    move-result-object v3

    .line 887
    :goto_d
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 888
    .line 889
    .line 890
    move-result v4

    .line 891
    if-eqz v4, :cond_1b

    .line 892
    .line 893
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 894
    .line 895
    .line 896
    move-result-object v4

    .line 897
    check-cast v4, Lcom/apple/android/music/model/PageModule;

    .line 898
    .line 899
    invoke-virtual {v9, v4}, Lcom/apple/android/music/model/ShowsPageModule;->addCollection(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 900
    .line 901
    .line 902
    goto :goto_d

    .line 903
    :cond_1c
    invoke-virtual {v13}, Lcom/apple/android/music/model/BaseShow;->getCredits()Ljava/util/Map;

    .line 904
    .line 905
    .line 906
    move-result-object v2

    .line 907
    if-eqz v2, :cond_23

    .line 908
    .line 909
    invoke-interface {v2}, Ljava/util/Map;->isEmpty()Z

    .line 910
    .line 911
    .line 912
    move-result v3

    .line 913
    if-nez v3, :cond_23

    .line 914
    .line 915
    new-instance v3, Ljava/util/LinkedHashMap;

    .line 916
    .line 917
    invoke-direct {v3}, Ljava/util/LinkedHashMap;-><init>()V

    .line 918
    .line 919
    .line 920
    invoke-interface {v2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 921
    .line 922
    .line 923
    move-result-object v4

    .line 924
    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 925
    .line 926
    .line 927
    move-result-object v4

    .line 928
    :goto_e
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 929
    .line 930
    .line 931
    move-result v5

    .line 932
    if-eqz v5, :cond_22

    .line 933
    .line 934
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 935
    .line 936
    .line 937
    move-result-object v5

    .line 938
    check-cast v5, Ljava/lang/String;

    .line 939
    .line 940
    invoke-static {v5}, Lcom/apple/android/music/shows/ShowsFragment$b;->a(Ljava/lang/String;)Lcom/apple/android/music/shows/ShowsFragment$b;

    .line 941
    .line 942
    .line 943
    move-result-object v6

    .line 944
    if-nez v6, :cond_1d

    .line 945
    .line 946
    goto :goto_f

    .line 947
    :cond_1d
    sget-object v7, Lcom/apple/android/music/shows/ShowsViewModel$d;->a:[I

    .line 948
    .line 949
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    .line 950
    .line 951
    .line 952
    move-result v6

    .line 953
    aget v6, v7, v6

    .line 954
    .line 955
    const/4 v7, 0x1

    .line 956
    if-eq v6, v7, :cond_21

    .line 957
    .line 958
    const/4 v7, 0x2

    .line 959
    if-eq v6, v7, :cond_20

    .line 960
    .line 961
    const/4 v7, 0x3

    .line 962
    if-eq v6, v7, :cond_1f

    .line 963
    .line 964
    const/4 v7, 0x4

    .line 965
    if-eq v6, v7, :cond_1e

    .line 966
    .line 967
    :goto_f
    move-object v6, v5

    .line 968
    goto :goto_10

    .line 969
    :cond_1e
    const v6, 0x7f1409e0

    .line 970
    .line 971
    .line 972
    invoke-virtual {v0, v6}, Lcom/apple/android/music/common/StoreResponseViewModel;->getString(I)Ljava/lang/String;

    .line 973
    .line 974
    .line 975
    move-result-object v6

    .line 976
    goto :goto_10

    .line 977
    :cond_1f
    const v6, 0x7f1409de

    .line 978
    .line 979
    .line 980
    invoke-virtual {v0, v6}, Lcom/apple/android/music/common/StoreResponseViewModel;->getString(I)Ljava/lang/String;

    .line 981
    .line 982
    .line 983
    move-result-object v6

    .line 984
    goto :goto_10

    .line 985
    :cond_20
    const v6, 0x7f1409df

    .line 986
    .line 987
    .line 988
    invoke-virtual {v0, v6}, Lcom/apple/android/music/common/StoreResponseViewModel;->getString(I)Ljava/lang/String;

    .line 989
    .line 990
    .line 991
    move-result-object v6

    .line 992
    goto :goto_10

    .line 993
    :cond_21
    const v6, 0x7f1409dd

    .line 994
    .line 995
    .line 996
    invoke-virtual {v0, v6}, Lcom/apple/android/music/common/StoreResponseViewModel;->getString(I)Ljava/lang/String;

    .line 997
    .line 998
    .line 999
    move-result-object v6

    .line 1000
    :goto_10
    invoke-interface {v2, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1001
    .line 1002
    .line 1003
    move-result-object v5

    .line 1004
    check-cast v5, Ljava/util/List;

    .line 1005
    .line 1006
    invoke-virtual {v3, v6, v5}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1007
    .line 1008
    .line 1009
    goto :goto_e

    .line 1010
    :cond_22
    invoke-virtual {v3}, Ljava/util/AbstractMap;->isEmpty()Z

    .line 1011
    .line 1012
    .line 1013
    move-result v2

    .line 1014
    if-nez v2, :cond_23

    .line 1015
    .line 1016
    new-instance v2, Lcom/apple/android/music/model/Credits;

    .line 1017
    .line 1018
    const v4, 0x7f1402ae

    .line 1019
    .line 1020
    .line 1021
    invoke-virtual {v0, v4}, Lcom/apple/android/music/common/StoreResponseViewModel;->getString(I)Ljava/lang/String;

    .line 1022
    .line 1023
    .line 1024
    move-result-object v4

    .line 1025
    iget-object v5, v0, Lcom/apple/android/music/shows/ShowsViewModel;->castCrewSubtitleTextAppearanceSpan:Landroid/text/style/TextAppearanceSpan;

    .line 1026
    .line 1027
    iget-object v6, v0, Lcom/apple/android/music/shows/ShowsViewModel;->castCrewValuesTextAppearanceSpan:Landroid/text/style/TextAppearanceSpan;

    .line 1028
    .line 1029
    invoke-direct {v2, v3, v4, v5, v6}, Lcom/apple/android/music/model/Credits;-><init>(Ljava/util/Map;Ljava/lang/String;Landroid/text/style/TextAppearanceSpan;Landroid/text/style/TextAppearanceSpan;)V

    .line 1030
    .line 1031
    .line 1032
    invoke-virtual {v9, v2}, Lcom/apple/android/music/model/ShowsPageModule;->addCollection(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 1033
    .line 1034
    .line 1035
    :cond_23
    invoke-virtual {v8}, Lcom/apple/android/music/model/GroupingPageData;->getMusicArtists()Ljava/util/List;

    .line 1036
    .line 1037
    .line 1038
    move-result-object v2

    .line 1039
    if-eqz v2, :cond_25

    .line 1040
    .line 1041
    invoke-direct {v0, v2, v10}, Lcom/apple/android/music/shows/ShowsViewModel;->getCollectionItemFromStorePlatform(Ljava/util/List;Ljava/util/Map;)Ljava/util/List;

    .line 1042
    .line 1043
    .line 1044
    move-result-object v2

    .line 1045
    const v3, 0x7f14020e

    .line 1046
    .line 1047
    .line 1048
    invoke-virtual {v0, v3}, Lcom/apple/android/music/common/StoreResponseViewModel;->getString(I)Ljava/lang/String;

    .line 1049
    .line 1050
    .line 1051
    move-result-object v3

    .line 1052
    if-eqz v1, :cond_24

    .line 1053
    .line 1054
    const v1, 0x7f1409dc

    .line 1055
    .line 1056
    .line 1057
    invoke-virtual {v0, v1}, Lcom/apple/android/music/common/StoreResponseViewModel;->getString(I)Ljava/lang/String;

    .line 1058
    .line 1059
    .line 1060
    move-result-object v3

    .line 1061
    :cond_24
    const/16 v1, 0x146

    .line 1062
    .line 1063
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/android/music/shows/ShowsViewModel;->buildSection(Ljava/util/Collection;Ljava/lang/String;I)Lcom/apple/android/music/model/PageModule;

    .line 1064
    .line 1065
    .line 1066
    move-result-object v1

    .line 1067
    if-eqz v1, :cond_25

    .line 1068
    .line 1069
    iget v2, v0, Lcom/apple/android/music/shows/ShowsViewModel;->extrasBackgroundColor:I

    .line 1070
    .line 1071
    invoke-virtual {v1, v2}, Lcom/apple/android/music/model/PageModule;->setBackgroundColor(I)V

    .line 1072
    .line 1073
    .line 1074
    invoke-virtual {v9, v1}, Lcom/apple/android/music/model/ShowsPageModule;->addCollection(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 1075
    .line 1076
    .line 1077
    :cond_25
    invoke-direct {v0, v13}, Lcom/apple/android/music/shows/ShowsViewModel;->getShowInformationViews(Lcom/apple/android/music/model/BaseShow;)Ljava/util/List;

    .line 1078
    .line 1079
    .line 1080
    move-result-object v1

    .line 1081
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 1082
    .line 1083
    .line 1084
    move-result v2

    .line 1085
    const/16 v3, 0x18d

    .line 1086
    .line 1087
    if-nez v2, :cond_26

    .line 1088
    .line 1089
    const v2, 0x7f1409f2

    .line 1090
    .line 1091
    .line 1092
    invoke-virtual {v0, v2}, Lcom/apple/android/music/common/StoreResponseViewModel;->getString(I)Ljava/lang/String;

    .line 1093
    .line 1094
    .line 1095
    move-result-object v2

    .line 1096
    invoke-direct {v0, v1, v2, v3}, Lcom/apple/android/music/shows/ShowsViewModel;->buildSection(Ljava/util/Collection;Ljava/lang/String;I)Lcom/apple/android/music/model/PageModule;

    .line 1097
    .line 1098
    .line 1099
    move-result-object v1

    .line 1100
    if-eqz v1, :cond_26

    .line 1101
    .line 1102
    iget v2, v0, Lcom/apple/android/music/shows/ShowsViewModel;->extrasBackgroundColor:I

    .line 1103
    .line 1104
    invoke-virtual {v1, v2}, Lcom/apple/android/music/model/PageModule;->setBackgroundColor(I)V

    .line 1105
    .line 1106
    .line 1107
    invoke-virtual {v9, v1}, Lcom/apple/android/music/model/ShowsPageModule;->addCollection(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 1108
    .line 1109
    .line 1110
    :cond_26
    invoke-virtual/range {v18 .. v18}, Lcom/apple/android/music/model/GroupingPageResponse;->getPageData()Lcom/apple/android/music/model/GroupingPageData;

    .line 1111
    .line 1112
    .line 1113
    move-result-object v1

    .line 1114
    invoke-virtual {v1}, Lcom/apple/android/music/model/GroupingPageData;->getLanguages()Lcom/apple/android/music/model/ShowsAndMoviesLanguages;

    .line 1115
    .line 1116
    .line 1117
    move-result-object v1

    .line 1118
    if-eqz v1, :cond_27

    .line 1119
    .line 1120
    invoke-virtual {v13, v1}, Lcom/apple/android/music/model/BaseShow;->setLanguages(Lcom/apple/android/music/model/ShowsAndMoviesLanguages;)V

    .line 1121
    .line 1122
    .line 1123
    :cond_27
    invoke-virtual {v13}, Lcom/apple/android/music/model/BaseShow;->getLanguages()Lcom/apple/android/music/model/ShowsAndMoviesLanguages;

    .line 1124
    .line 1125
    .line 1126
    move-result-object v1

    .line 1127
    new-instance v2, LAd/c;

    .line 1128
    .line 1129
    invoke-static {}, Lcom/apple/android/music/common/StoreResponseViewModel;->getContext()Landroid/content/Context;

    .line 1130
    .line 1131
    .line 1132
    move-result-object v4

    .line 1133
    const/4 v5, 0x2

    .line 1134
    invoke-direct {v2, v5}, LAd/c;-><init>(I)V

    .line 1135
    .line 1136
    .line 1137
    sget-object v5, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 1138
    .line 1139
    iput-object v5, v2, LAd/c;->b:Ljava/lang/Object;

    .line 1140
    .line 1141
    iput-object v4, v2, LAd/c;->d:Ljava/lang/Object;

    .line 1142
    .line 1143
    invoke-virtual {v1}, Lcom/apple/android/music/model/ShowsAndMoviesLanguages;->getPrimary()Lcom/apple/android/music/model/Language;

    .line 1144
    .line 1145
    .line 1146
    move-result-object v5

    .line 1147
    iput-object v5, v2, LAd/c;->c:Ljava/lang/Object;

    .line 1148
    .line 1149
    invoke-virtual {v1}, Lcom/apple/android/music/model/ShowsAndMoviesLanguages;->getAdditional()Ljava/util/List;

    .line 1150
    .line 1151
    .line 1152
    move-result-object v1

    .line 1153
    iput-object v1, v2, LAd/c;->b:Ljava/lang/Object;

    .line 1154
    .line 1155
    new-instance v6, Ljava/util/ArrayList;

    .line 1156
    .line 1157
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 1158
    .line 1159
    .line 1160
    if-eqz v5, :cond_28

    .line 1161
    .line 1162
    new-instance v7, Lcom/apple/android/music/model/TextBlockDItem;

    .line 1163
    .line 1164
    invoke-direct {v7}, Lcom/apple/android/music/model/TextBlockDItem;-><init>()V

    .line 1165
    .line 1166
    .line 1167
    const v8, 0x7f1409fc

    .line 1168
    .line 1169
    .line 1170
    invoke-virtual {v4, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1171
    .line 1172
    .line 1173
    move-result-object v8

    .line 1174
    invoke-virtual {v7, v8}, Lcom/apple/android/music/model/BaseContentItem;->setTitle(Ljava/lang/String;)V

    .line 1175
    .line 1176
    .line 1177
    new-instance v8, Ljava/lang/StringBuilder;

    .line 1178
    .line 1179
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 1180
    .line 1181
    .line 1182
    invoke-virtual {v2, v5}, LAd/c;->a(Lcom/apple/android/music/model/Language;)Ljava/lang/String;

    .line 1183
    .line 1184
    .line 1185
    move-result-object v5

    .line 1186
    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1187
    .line 1188
    .line 1189
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1190
    .line 1191
    .line 1192
    move-result-object v5

    .line 1193
    invoke-virtual {v7, v5}, Lcom/apple/android/music/model/TextBlockDItem;->setSubTitle(Ljava/lang/String;)V

    .line 1194
    .line 1195
    .line 1196
    goto :goto_11

    .line 1197
    :cond_28
    const/4 v7, 0x0

    .line 1198
    :goto_11
    if-eqz v7, :cond_29

    .line 1199
    .line 1200
    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1201
    .line 1202
    .line 1203
    :cond_29
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 1204
    .line 1205
    .line 1206
    move-result v5

    .line 1207
    if-nez v5, :cond_2c

    .line 1208
    .line 1209
    new-instance v5, Lcom/apple/android/music/model/TextBlockDItem;

    .line 1210
    .line 1211
    invoke-direct {v5}, Lcom/apple/android/music/model/TextBlockDItem;-><init>()V

    .line 1212
    .line 1213
    .line 1214
    const v7, 0x7f1409d7

    .line 1215
    .line 1216
    .line 1217
    invoke-virtual {v4, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1218
    .line 1219
    .line 1220
    move-result-object v4

    .line 1221
    invoke-virtual {v5, v4}, Lcom/apple/android/music/model/BaseContentItem;->setTitle(Ljava/lang/String;)V

    .line 1222
    .line 1223
    .line 1224
    new-instance v4, Ljava/lang/StringBuilder;

    .line 1225
    .line 1226
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 1227
    .line 1228
    .line 1229
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 1230
    .line 1231
    .line 1232
    move-result v7

    .line 1233
    if-nez v7, :cond_2b

    .line 1234
    .line 1235
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 1236
    .line 1237
    .line 1238
    move-result-object v1

    .line 1239
    :goto_12
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 1240
    .line 1241
    .line 1242
    move-result v7

    .line 1243
    if-eqz v7, :cond_2a

    .line 1244
    .line 1245
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1246
    .line 1247
    .line 1248
    move-result-object v7

    .line 1249
    check-cast v7, Lcom/apple/android/music/model/Language;

    .line 1250
    .line 1251
    invoke-virtual {v2, v7}, LAd/c;->a(Lcom/apple/android/music/model/Language;)Ljava/lang/String;

    .line 1252
    .line 1253
    .line 1254
    move-result-object v7

    .line 1255
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1256
    .line 1257
    .line 1258
    const-string v7, "\n"

    .line 1259
    .line 1260
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1261
    .line 1262
    .line 1263
    goto :goto_12

    .line 1264
    :cond_2a
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->length()I

    .line 1265
    .line 1266
    .line 1267
    move-result v1

    .line 1268
    const/16 v16, 0x1

    .line 1269
    .line 1270
    add-int/lit8 v1, v1, -0x1

    .line 1271
    .line 1272
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 1273
    .line 1274
    .line 1275
    :cond_2b
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1276
    .line 1277
    .line 1278
    move-result-object v1

    .line 1279
    invoke-virtual {v5, v1}, Lcom/apple/android/music/model/TextBlockDItem;->setSubTitle(Ljava/lang/String;)V

    .line 1280
    .line 1281
    .line 1282
    goto :goto_13

    .line 1283
    :cond_2c
    const/4 v5, 0x0

    .line 1284
    :goto_13
    if-eqz v5, :cond_2d

    .line 1285
    .line 1286
    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1287
    .line 1288
    .line 1289
    :cond_2d
    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1290
    .line 1291
    .line 1292
    move-result v1

    .line 1293
    if-nez v1, :cond_2e

    .line 1294
    .line 1295
    const v1, 0x7f1405cb

    .line 1296
    .line 1297
    .line 1298
    invoke-virtual {v0, v1}, Lcom/apple/android/music/common/StoreResponseViewModel;->getString(I)Ljava/lang/String;

    .line 1299
    .line 1300
    .line 1301
    move-result-object v1

    .line 1302
    invoke-direct {v0, v6, v1, v3}, Lcom/apple/android/music/shows/ShowsViewModel;->buildSection(Ljava/util/Collection;Ljava/lang/String;I)Lcom/apple/android/music/model/PageModule;

    .line 1303
    .line 1304
    .line 1305
    move-result-object v1

    .line 1306
    if-eqz v1, :cond_2e

    .line 1307
    .line 1308
    iget v4, v0, Lcom/apple/android/music/shows/ShowsViewModel;->extrasBackgroundColor:I

    .line 1309
    .line 1310
    invoke-virtual {v1, v4}, Lcom/apple/android/music/model/PageModule;->setBackgroundColor(I)V

    .line 1311
    .line 1312
    .line 1313
    invoke-virtual {v9, v1}, Lcom/apple/android/music/model/ShowsPageModule;->addCollection(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 1314
    .line 1315
    .line 1316
    :cond_2e
    iget-object v1, v2, LAd/c;->c:Ljava/lang/Object;

    .line 1317
    .line 1318
    check-cast v1, Lcom/apple/android/music/model/Language;

    .line 1319
    .line 1320
    if-eqz v1, :cond_2f

    .line 1321
    .line 1322
    invoke-virtual {v1}, Lcom/apple/android/music/model/Language;->hasClosedCaptioning()Z

    .line 1323
    .line 1324
    .line 1325
    move-result v7

    .line 1326
    goto :goto_14

    .line 1327
    :cond_2f
    const/4 v7, 0x0

    .line 1328
    :goto_14
    invoke-virtual {v13, v7}, Lcom/apple/android/music/model/BaseShow;->setHasCC(Z)V

    .line 1329
    .line 1330
    .line 1331
    new-instance v1, Ljava/util/ArrayList;

    .line 1332
    .line 1333
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 1334
    .line 1335
    .line 1336
    iget-object v4, v2, LAd/c;->c:Ljava/lang/Object;

    .line 1337
    .line 1338
    check-cast v4, Lcom/apple/android/music/model/Language;

    .line 1339
    .line 1340
    if-eqz v4, :cond_30

    .line 1341
    .line 1342
    invoke-virtual {v4}, Lcom/apple/android/music/model/Language;->hasAudioDescription()Z

    .line 1343
    .line 1344
    .line 1345
    move-result v7

    .line 1346
    goto :goto_15

    .line 1347
    :cond_30
    const/4 v7, 0x0

    .line 1348
    :goto_15
    iget-object v5, v2, LAd/c;->d:Ljava/lang/Object;

    .line 1349
    .line 1350
    check-cast v5, Landroid/content/Context;

    .line 1351
    .line 1352
    if-eqz v7, :cond_31

    .line 1353
    .line 1354
    new-instance v6, Lcom/apple/android/music/model/TextBlockDItem;

    .line 1355
    .line 1356
    invoke-direct {v6}, Lcom/apple/android/music/model/TextBlockDItem;-><init>()V

    .line 1357
    .line 1358
    .line 1359
    const v7, 0x7f1409ea

    .line 1360
    .line 1361
    .line 1362
    invoke-virtual {v5, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1363
    .line 1364
    .line 1365
    move-result-object v7

    .line 1366
    invoke-virtual {v6, v7}, Lcom/apple/android/music/model/BaseContentItem;->setTitle(Ljava/lang/String;)V

    .line 1367
    .line 1368
    .line 1369
    const/4 v7, 0x1

    .line 1370
    invoke-virtual {v6, v7}, Lcom/apple/android/music/model/TextBlockDItem;->setAccessibilityItem(Z)V

    .line 1371
    .line 1372
    .line 1373
    const v7, 0x7f1409d3

    .line 1374
    .line 1375
    .line 1376
    invoke-virtual {v5, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1377
    .line 1378
    .line 1379
    move-result-object v7

    .line 1380
    invoke-virtual {v6, v7}, Lcom/apple/android/music/model/TextBlockDItem;->setSubTitle(Ljava/lang/String;)V

    .line 1381
    .line 1382
    .line 1383
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1384
    .line 1385
    .line 1386
    :cond_31
    if-eqz v4, :cond_32

    .line 1387
    .line 1388
    invoke-virtual {v4}, Lcom/apple/android/music/model/Language;->hasSDH()Z

    .line 1389
    .line 1390
    .line 1391
    move-result v7

    .line 1392
    goto :goto_16

    .line 1393
    :cond_32
    const/4 v7, 0x0

    .line 1394
    :goto_16
    if-eqz v7, :cond_33

    .line 1395
    .line 1396
    new-instance v4, Lcom/apple/android/music/model/TextBlockDItem;

    .line 1397
    .line 1398
    invoke-direct {v4}, Lcom/apple/android/music/model/TextBlockDItem;-><init>()V

    .line 1399
    .line 1400
    .line 1401
    const v6, 0x7f1409ec

    .line 1402
    .line 1403
    .line 1404
    invoke-virtual {v5, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1405
    .line 1406
    .line 1407
    move-result-object v6

    .line 1408
    invoke-virtual {v4, v6}, Lcom/apple/android/music/model/BaseContentItem;->setTitle(Ljava/lang/String;)V

    .line 1409
    .line 1410
    .line 1411
    const/4 v7, 0x1

    .line 1412
    invoke-virtual {v4, v7}, Lcom/apple/android/music/model/TextBlockDItem;->setAccessibilityItem(Z)V

    .line 1413
    .line 1414
    .line 1415
    const v6, 0x7f1409d5

    .line 1416
    .line 1417
    .line 1418
    invoke-virtual {v5, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1419
    .line 1420
    .line 1421
    move-result-object v6

    .line 1422
    invoke-virtual {v4, v6}, Lcom/apple/android/music/model/TextBlockDItem;->setSubTitle(Ljava/lang/String;)V

    .line 1423
    .line 1424
    .line 1425
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1426
    .line 1427
    .line 1428
    :cond_33
    iget-object v2, v2, LAd/c;->c:Ljava/lang/Object;

    .line 1429
    .line 1430
    check-cast v2, Lcom/apple/android/music/model/Language;

    .line 1431
    .line 1432
    if-eqz v2, :cond_34

    .line 1433
    .line 1434
    invoke-virtual {v2}, Lcom/apple/android/music/model/Language;->hasClosedCaptioning()Z

    .line 1435
    .line 1436
    .line 1437
    move-result v7

    .line 1438
    goto :goto_17

    .line 1439
    :cond_34
    const/4 v7, 0x0

    .line 1440
    :goto_17
    if-eqz v7, :cond_35

    .line 1441
    .line 1442
    new-instance v2, Lcom/apple/android/music/model/TextBlockDItem;

    .line 1443
    .line 1444
    invoke-direct {v2}, Lcom/apple/android/music/model/TextBlockDItem;-><init>()V

    .line 1445
    .line 1446
    .line 1447
    const v4, 0x7f1409e1

    .line 1448
    .line 1449
    .line 1450
    invoke-virtual {v5, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1451
    .line 1452
    .line 1453
    move-result-object v4

    .line 1454
    invoke-virtual {v2, v4}, Lcom/apple/android/music/model/BaseContentItem;->setTitle(Ljava/lang/String;)V

    .line 1455
    .line 1456
    .line 1457
    const/4 v7, 0x1

    .line 1458
    invoke-virtual {v2, v7}, Lcom/apple/android/music/model/TextBlockDItem;->setAccessibilityItem(Z)V

    .line 1459
    .line 1460
    .line 1461
    const v4, 0x7f1409d4

    .line 1462
    .line 1463
    .line 1464
    invoke-virtual {v5, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1465
    .line 1466
    .line 1467
    move-result-object v4

    .line 1468
    invoke-virtual {v2, v4}, Lcom/apple/android/music/model/TextBlockDItem;->setSubTitle(Ljava/lang/String;)V

    .line 1469
    .line 1470
    .line 1471
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1472
    .line 1473
    .line 1474
    :cond_35
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1475
    .line 1476
    .line 1477
    move-result v2

    .line 1478
    if-nez v2, :cond_36

    .line 1479
    .line 1480
    const v2, 0x7f1409d2

    .line 1481
    .line 1482
    .line 1483
    invoke-virtual {v0, v2}, Lcom/apple/android/music/common/StoreResponseViewModel;->getString(I)Ljava/lang/String;

    .line 1484
    .line 1485
    .line 1486
    move-result-object v2

    .line 1487
    invoke-direct {v0, v1, v2, v3}, Lcom/apple/android/music/shows/ShowsViewModel;->buildSection(Ljava/util/Collection;Ljava/lang/String;I)Lcom/apple/android/music/model/PageModule;

    .line 1488
    .line 1489
    .line 1490
    move-result-object v1

    .line 1491
    if-eqz v1, :cond_36

    .line 1492
    .line 1493
    iget v2, v0, Lcom/apple/android/music/shows/ShowsViewModel;->extrasBackgroundColor:I

    .line 1494
    .line 1495
    invoke-virtual {v1, v2}, Lcom/apple/android/music/model/PageModule;->setBackgroundColor(I)V

    .line 1496
    .line 1497
    .line 1498
    invoke-virtual {v9, v1}, Lcom/apple/android/music/model/ShowsPageModule;->addCollection(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 1499
    .line 1500
    .line 1501
    :cond_36
    const/4 v7, 0x0

    .line 1502
    goto :goto_18

    .line 1503
    :cond_37
    move v7, v11

    .line 1504
    :goto_18
    invoke-virtual {v9, v7}, Lcom/apple/android/music/model/ShowsPageModule;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 1505
    .line 1506
    .line 1507
    move-result-object v1

    .line 1508
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 1509
    .line 1510
    .line 1511
    move-result v1

    .line 1512
    iput v1, v0, Lcom/apple/android/music/shows/ShowsViewModel;->mainContentType:I

    .line 1513
    .line 1514
    new-instance v1, Lcom/apple/android/music/shows/c;

    .line 1515
    .line 1516
    invoke-direct {v1, v9}, Lcom/apple/android/music/shows/c;-><init>(Lcom/apple/android/music/model/ShowsPageModule;)V

    .line 1517
    .line 1518
    .line 1519
    invoke-virtual {v0}, Lcom/apple/android/music/common/StoreResponseViewModel;->getPageResponse()Landroidx/lifecycle/MutableLiveData;

    .line 1520
    .line 1521
    .line 1522
    move-result-object v0

    .line 1523
    new-instance v2, Lcom/apple/android/music/common/T0;

    .line 1524
    .line 1525
    sget-object v3, Lcom/apple/android/music/common/U0;->SUCCESS:Lcom/apple/android/music/common/U0;

    .line 1526
    .line 1527
    const/4 v4, 0x0

    .line 1528
    invoke-direct {v2, v3, v1, v4}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 1529
    .line 1530
    .line 1531
    invoke-virtual {v0, v2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 1532
    .line 1533
    .line 1534
    return-void
.end method

.method private setBookKeeperTime(Lcom/apple/android/music/model/BaseShow;LU9/b;)V
    .locals 4

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/apple/android/music/model/BasePlaybackItem;->shouldBookmarkPlayPosition()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/model/BasePlaybackItem;->getPlaybackDuration()J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    const-wide/16 v2, 0x0

    .line 16
    .line 17
    cmp-long p0, v0, v2

    .line 18
    .line 19
    if-lez p0, :cond_0

    .line 20
    .line 21
    iget-wide v0, p2, LU9/b;->b:J

    .line 22
    .line 23
    const-wide/16 v2, 0x64

    .line 24
    .line 25
    mul-long/2addr v0, v2

    .line 26
    invoke-virtual {p1}, Lcom/apple/android/music/model/BasePlaybackItem;->getPlaybackDuration()J

    .line 27
    .line 28
    .line 29
    move-result-wide v2

    .line 30
    div-long/2addr v0, v2

    .line 31
    long-to-int p0, v0

    .line 32
    invoke-virtual {p1, p0}, Lcom/apple/android/music/model/BaseShow;->setBookMarkPercentage(I)V

    .line 33
    .line 34
    .line 35
    instance-of p0, p1, Lcom/apple/android/music/model/TvEpisode;

    .line 36
    .line 37
    if-eqz p0, :cond_0

    .line 38
    .line 39
    check-cast p1, Lcom/apple/android/music/model/TvEpisode;

    .line 40
    .line 41
    iget-boolean p0, p2, LU9/b;->c:Z

    .line 42
    .line 43
    invoke-virtual {p1, p0}, Lcom/apple/android/music/model/TvEpisode;->setHasBeenPlayed(Z)V

    .line 44
    .line 45
    .line 46
    :cond_0
    return-void
.end method

.method private setBookMarkDataForShow(Lcom/apple/android/music/model/Show;Ljava/util/Map;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/model/Show;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "LU9/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    sget-object p2, Lcom/apple/android/music/shows/ShowsViewModel$d;->c:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/model/Show;->getBrandType()Lcom/apple/android/music/model/Show$BrandType;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    aget p2, p2, v0

    .line 12
    .line 13
    const v0, 0x7f1409fd

    .line 14
    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    const/4 v2, 0x1

    .line 18
    const/4 v3, 0x0

    .line 19
    if-eq p2, v2, :cond_9

    .line 20
    .line 21
    const/4 v4, 0x2

    .line 22
    if-eq p2, v4, :cond_0

    .line 23
    .line 24
    goto/16 :goto_a

    .line 25
    .line 26
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/model/Show;->getAllSeasons()Ljava/util/List;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    if-eqz p2, :cond_1

    .line 31
    .line 32
    invoke-interface {p2}, Ljava/util/Collection;->size()I

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    if-lez v4, :cond_1

    .line 37
    .line 38
    invoke-interface {p2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    check-cast v1, Lcom/apple/android/music/model/TvSeason;

    .line 47
    .line 48
    invoke-virtual {v1}, Lcom/apple/android/music/model/TvSeason;->getFirstEpisode()Lcom/apple/android/music/model/CollectionItemView;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    check-cast v1, Lcom/apple/android/music/model/TvEpisode;

    .line 53
    .line 54
    :cond_1
    if-eqz p2, :cond_7

    .line 55
    .line 56
    invoke-interface {p2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    move v4, v3

    .line 61
    :cond_2
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 62
    .line 63
    .line 64
    move-result v5

    .line 65
    if-eqz v5, :cond_6

    .line 66
    .line 67
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    check-cast v5, Lcom/apple/android/music/model/TvSeason;

    .line 72
    .line 73
    invoke-virtual {v5}, Lcom/apple/android/music/model/TvSeason;->getAllEpisodes()Ljava/util/List;

    .line 74
    .line 75
    .line 76
    move-result-object v5

    .line 77
    if-eqz v5, :cond_2

    .line 78
    .line 79
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 80
    .line 81
    .line 82
    move-result-object v5

    .line 83
    :goto_0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 84
    .line 85
    .line 86
    move-result v6

    .line 87
    if-eqz v6, :cond_2

    .line 88
    .line 89
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v4

    .line 93
    check-cast v4, Lcom/apple/android/music/model/TvEpisode;

    .line 94
    .line 95
    invoke-virtual {v4}, Lcom/apple/android/music/model/TvEpisode;->hasBeenPlayed()Z

    .line 96
    .line 97
    .line 98
    move-result v6

    .line 99
    if-nez v6, :cond_4

    .line 100
    .line 101
    if-eqz v1, :cond_3

    .line 102
    .line 103
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseShow;->getBookMarkPercentage()I

    .line 104
    .line 105
    .line 106
    move-result p2

    .line 107
    if-lez p2, :cond_3

    .line 108
    .line 109
    goto :goto_2

    .line 110
    :cond_3
    move v2, v3

    .line 111
    move-object v1, v4

    .line 112
    goto :goto_2

    .line 113
    :cond_4
    invoke-virtual {v4}, Lcom/apple/android/music/model/BaseShow;->getBookMarkPercentage()I

    .line 114
    .line 115
    .line 116
    move-result v1

    .line 117
    if-lez v1, :cond_5

    .line 118
    .line 119
    move v1, v2

    .line 120
    goto :goto_1

    .line 121
    :cond_5
    move v1, v3

    .line 122
    :goto_1
    move-object v8, v4

    .line 123
    move v4, v1

    .line 124
    move-object v1, v8

    .line 125
    goto :goto_0

    .line 126
    :cond_6
    move v2, v4

    .line 127
    goto :goto_2

    .line 128
    :cond_7
    move v2, v3

    .line 129
    :goto_2
    if-eqz v1, :cond_15

    .line 130
    .line 131
    if-eqz v2, :cond_8

    .line 132
    .line 133
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/StoreResponseViewModel;->getString(I)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    invoke-virtual {p1, p0}, Lcom/apple/android/music/model/BaseShow;->setTitleEpisodeBookmark(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    goto :goto_3

    .line 141
    :cond_8
    new-instance p2, Ljava/lang/StringBuilder;

    .line 142
    .line 143
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v1}, Lcom/apple/android/music/model/TvEpisode;->getSeasonNumber()I

    .line 147
    .line 148
    .line 149
    move-result v0

    .line 150
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    const v2, 0x7f1408fd

    .line 159
    .line 160
    .line 161
    invoke-virtual {p0, v2, v0}, Lcom/apple/android/music/common/StoreResponseViewModel;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 166
    .line 167
    .line 168
    const-string v0, ", "

    .line 169
    .line 170
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseShow;->getTrackNumber()I

    .line 174
    .line 175
    .line 176
    move-result v0

    .line 177
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    const v2, 0x7f1404ab

    .line 186
    .line 187
    .line 188
    invoke-virtual {p0, v2, v0}, Lcom/apple/android/music/common/StoreResponseViewModel;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object p0

    .line 192
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 193
    .line 194
    .line 195
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object p0

    .line 199
    invoke-virtual {p1, p0}, Lcom/apple/android/music/model/BaseShow;->setTitleEpisodeBookmark(Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    :goto_3
    invoke-virtual {p1, v1}, Lcom/apple/android/music/model/BaseShow;->setBookmarkEpisodeToPlay(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 203
    .line 204
    .line 205
    return-void

    .line 206
    :cond_9
    invoke-virtual {p1}, Lcom/apple/android/music/model/Show;->getAllSeasons()Ljava/util/List;

    .line 207
    .line 208
    .line 209
    move-result-object p2

    .line 210
    if-eqz p2, :cond_a

    .line 211
    .line 212
    invoke-interface {p2}, Ljava/util/Collection;->size()I

    .line 213
    .line 214
    .line 215
    move-result v4

    .line 216
    if-lez v4, :cond_a

    .line 217
    .line 218
    invoke-interface {p2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 219
    .line 220
    .line 221
    move-result-object v1

    .line 222
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    move-result-object v1

    .line 226
    check-cast v1, Lcom/apple/android/music/model/TvSeason;

    .line 227
    .line 228
    invoke-virtual {v1}, Lcom/apple/android/music/model/TvSeason;->getFirstEpisode()Lcom/apple/android/music/model/CollectionItemView;

    .line 229
    .line 230
    .line 231
    move-result-object v1

    .line 232
    check-cast v1, Lcom/apple/android/music/model/TvEpisode;

    .line 233
    .line 234
    :cond_a
    if-eqz p2, :cond_12

    .line 235
    .line 236
    invoke-interface {p2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 237
    .line 238
    .line 239
    move-result-object p2

    .line 240
    move v4, v3

    .line 241
    :cond_b
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 242
    .line 243
    .line 244
    move-result v5

    .line 245
    if-eqz v5, :cond_11

    .line 246
    .line 247
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 248
    .line 249
    .line 250
    move-result-object v5

    .line 251
    check-cast v5, Lcom/apple/android/music/model/TvSeason;

    .line 252
    .line 253
    invoke-virtual {v5}, Lcom/apple/android/music/model/TvSeason;->getAllEpisodes()Ljava/util/List;

    .line 254
    .line 255
    .line 256
    move-result-object v5

    .line 257
    if-eqz v5, :cond_b

    .line 258
    .line 259
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 260
    .line 261
    .line 262
    move-result-object v6

    .line 263
    :goto_4
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 264
    .line 265
    .line 266
    move-result v7

    .line 267
    if-eqz v7, :cond_b

    .line 268
    .line 269
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    move-result-object v4

    .line 273
    check-cast v4, Lcom/apple/android/music/model/TvEpisode;

    .line 274
    .line 275
    invoke-virtual {v4}, Lcom/apple/android/music/model/TvEpisode;->hasBeenPlayed()Z

    .line 276
    .line 277
    .line 278
    move-result v7

    .line 279
    if-nez v7, :cond_e

    .line 280
    .line 281
    if-eqz v1, :cond_c

    .line 282
    .line 283
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseShow;->getBookMarkPercentage()I

    .line 284
    .line 285
    .line 286
    move-result p2

    .line 287
    if-lez p2, :cond_c

    .line 288
    .line 289
    goto :goto_8

    .line 290
    :cond_c
    invoke-virtual {v4}, Lcom/apple/android/music/model/TvEpisode;->getEpisodeNumber()I

    .line 291
    .line 292
    .line 293
    move-result p2

    .line 294
    invoke-interface {v5, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 295
    .line 296
    .line 297
    move-result-object v1

    .line 298
    check-cast v1, Lcom/apple/android/music/model/TvEpisode;

    .line 299
    .line 300
    invoke-virtual {v1}, Lcom/apple/android/music/model/TvEpisode;->getEpisodeNumber()I

    .line 301
    .line 302
    .line 303
    move-result v1

    .line 304
    if-ne p2, v1, :cond_d

    .line 305
    .line 306
    move v1, v3

    .line 307
    move v3, v2

    .line 308
    :goto_5
    move v2, v1

    .line 309
    :goto_6
    move-object v1, v4

    .line 310
    goto :goto_8

    .line 311
    :cond_d
    move v2, v3

    .line 312
    goto :goto_6

    .line 313
    :cond_e
    invoke-virtual {v4}, Lcom/apple/android/music/model/BaseShow;->getBookMarkPercentage()I

    .line 314
    .line 315
    .line 316
    move-result v1

    .line 317
    if-lez v1, :cond_f

    .line 318
    .line 319
    move v1, v2

    .line 320
    goto :goto_7

    .line 321
    :cond_f
    move v1, v3

    .line 322
    :goto_7
    if-eqz v1, :cond_10

    .line 323
    .line 324
    goto :goto_5

    .line 325
    :cond_10
    move-object v8, v4

    .line 326
    move v4, v1

    .line 327
    move-object v1, v8

    .line 328
    goto :goto_4

    .line 329
    :cond_11
    move v2, v4

    .line 330
    goto :goto_8

    .line 331
    :cond_12
    move v2, v3

    .line 332
    :goto_8
    if-eqz v1, :cond_15

    .line 333
    .line 334
    if-eqz v2, :cond_13

    .line 335
    .line 336
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/StoreResponseViewModel;->getString(I)Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    move-result-object p0

    .line 340
    invoke-virtual {p1, p0}, Lcom/apple/android/music/model/BaseShow;->setTitleEpisodeBookmark(Ljava/lang/String;)V

    .line 341
    .line 342
    .line 343
    goto :goto_9

    .line 344
    :cond_13
    if-eqz v3, :cond_14

    .line 345
    .line 346
    const p2, 0x7f1409fa

    .line 347
    .line 348
    .line 349
    invoke-virtual {p0, p2}, Lcom/apple/android/music/common/StoreResponseViewModel;->getString(I)Ljava/lang/String;

    .line 350
    .line 351
    .line 352
    move-result-object p0

    .line 353
    invoke-virtual {p1, p0}, Lcom/apple/android/music/model/BaseShow;->setTitleEpisodeBookmark(Ljava/lang/String;)V

    .line 354
    .line 355
    .line 356
    goto :goto_9

    .line 357
    :cond_14
    const p2, 0x7f1409fb

    .line 358
    .line 359
    .line 360
    invoke-virtual {p0, p2}, Lcom/apple/android/music/common/StoreResponseViewModel;->getString(I)Ljava/lang/String;

    .line 361
    .line 362
    .line 363
    move-result-object p0

    .line 364
    invoke-virtual {p1, p0}, Lcom/apple/android/music/model/BaseShow;->setTitleEpisodeBookmark(Ljava/lang/String;)V

    .line 365
    .line 366
    .line 367
    :goto_9
    invoke-virtual {p1, v1}, Lcom/apple/android/music/model/BaseShow;->setBookmarkEpisodeToPlay(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 368
    .line 369
    .line 370
    :cond_15
    :goto_a
    return-void
.end method

.method private setBookkeeperData(Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "LU9/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/shows/ShowsViewModel;->bookkeeperData:Ljava/util/Map;

    .line 2
    .line 3
    return-void
.end method

.method private setResponse(Lcom/apple/android/music/model/ShowsGroupingPageResponse;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/shows/ShowsViewModel;->showsGroupingPageResponse:Lcom/apple/android/music/model/ShowsGroupingPageResponse;

    .line 2
    .line 3
    return-void
.end method

.method private setTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/shows/ShowsViewModel;->titleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private setUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/shows/ShowsViewModel;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method private sortEpisodes(Ljava/util/Collection;Lcom/apple/android/music/model/Show;Lcom/apple/android/music/model/TvSeason;ILjava/util/Map;)Ljava/util/HashMap;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "Lcom/apple/android/music/model/TvEpisode;",
            ">;",
            "Lcom/apple/android/music/model/Show;",
            "Lcom/apple/android/music/model/TvSeason;",
            "I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "LU9/b;",
            ">;)",
            "Ljava/util/HashMap<",
            "Lcom/apple/android/music/model/TvEpisode$VideoSubType;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/TvEpisode;",
            ">;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v2, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    const/4 v4, 0x0

    .line 25
    const/4 v5, 0x1

    .line 26
    if-eqz v3, :cond_4

    .line 27
    .line 28
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    check-cast v3, Lcom/apple/android/music/model/CollectionItemView;

    .line 33
    .line 34
    check-cast v3, Lcom/apple/android/music/model/TvEpisode;

    .line 35
    .line 36
    invoke-virtual {p2}, Lcom/apple/android/music/model/Show;->getBrandType()Lcom/apple/android/music/model/Show$BrandType;

    .line 37
    .line 38
    .line 39
    move-result-object v6

    .line 40
    invoke-virtual {v3, v6}, Lcom/apple/android/music/model/TvEpisode;->setEditorBrandType(Lcom/apple/android/music/model/Show$BrandType;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v3}, Lcom/apple/android/music/model/TvEpisode;->getVideoSubType()Lcom/apple/android/music/model/TvEpisode$VideoSubType;

    .line 44
    .line 45
    .line 46
    move-result-object v6

    .line 47
    invoke-virtual {p3}, Lcom/apple/android/music/model/TvSeason;->getSeasonNumber()I

    .line 48
    .line 49
    .line 50
    move-result v7

    .line 51
    invoke-virtual {v3, v7}, Lcom/apple/android/music/model/TvEpisode;->setSeasonNumber(I)V

    .line 52
    .line 53
    .line 54
    invoke-direct {p0, v3, v4}, Lcom/apple/android/music/shows/ShowsViewModel;->getSecondarySubtitleTvEpisodes(Lcom/apple/android/music/model/TvEpisode;Z)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v7

    .line 58
    invoke-virtual {v3, v7}, Lcom/apple/android/music/model/TvEpisode;->setSecondarySubTitle(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    sget-object v7, Lcom/apple/android/music/shows/ShowsViewModel$d;->b:[I

    .line 62
    .line 63
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    .line 64
    .line 65
    .line 66
    move-result v6

    .line 67
    aget v6, v7, v6

    .line 68
    .line 69
    if-eq v6, v5, :cond_3

    .line 70
    .line 71
    const/4 v7, 0x2

    .line 72
    if-eq v6, v7, :cond_1

    .line 73
    .line 74
    const/4 v4, 0x3

    .line 75
    if-eq v6, v4, :cond_0

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_0
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_1
    if-le p4, v5, :cond_2

    .line 83
    .line 84
    move v4, v5

    .line 85
    :cond_2
    invoke-virtual {v3, v4}, Lcom/apple/android/music/model/TvEpisode;->setMultipleSeasons(Z)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_3
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_4
    sget-object p1, Lcom/apple/android/music/shows/ShowsViewModel$d;->c:[I

    .line 97
    .line 98
    invoke-virtual {p2}, Lcom/apple/android/music/model/Show;->getBrandType()Lcom/apple/android/music/model/Show$BrandType;

    .line 99
    .line 100
    .line 101
    move-result-object p2

    .line 102
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 103
    .line 104
    .line 105
    move-result p2

    .line 106
    aget p1, p1, p2

    .line 107
    .line 108
    if-eq p1, v5, :cond_5

    .line 109
    .line 110
    move p1, v4

    .line 111
    goto :goto_1

    .line 112
    :cond_5
    move p1, v5

    .line 113
    :goto_1
    invoke-direct {p0, v0, v5}, Lcom/apple/android/music/shows/ShowsViewModel;->sortSeason(Ljava/util/List;Z)V

    .line 114
    .line 115
    .line 116
    invoke-direct {p0, v1, p1}, Lcom/apple/android/music/shows/ShowsViewModel;->sortSeason(Ljava/util/List;Z)V

    .line 117
    .line 118
    .line 119
    invoke-direct {p0, v2, v4}, Lcom/apple/android/music/shows/ShowsViewModel;->sortSeason(Ljava/util/List;Z)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 127
    .line 128
    .line 129
    move-result p2

    .line 130
    if-eqz p2, :cond_6

    .line 131
    .line 132
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object p2

    .line 136
    check-cast p2, Lcom/apple/android/music/model/TvEpisode;

    .line 137
    .line 138
    invoke-virtual {p2}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object p3

    .line 142
    invoke-interface {p5, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object p3

    .line 146
    check-cast p3, LU9/b;

    .line 147
    .line 148
    invoke-direct {p0, p2, p3}, Lcom/apple/android/music/shows/ShowsViewModel;->setBookKeeperTime(Lcom/apple/android/music/model/BaseShow;LU9/b;)V

    .line 149
    .line 150
    .line 151
    goto :goto_2

    .line 152
    :cond_6
    new-instance p0, Ljava/util/HashMap;

    .line 153
    .line 154
    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    .line 155
    .line 156
    .line 157
    sget-object p1, Lcom/apple/android/music/model/TvEpisode$VideoSubType;->TRAILER:Lcom/apple/android/music/model/TvEpisode$VideoSubType;

    .line 158
    .line 159
    invoke-virtual {p0, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    sget-object p1, Lcom/apple/android/music/model/TvEpisode$VideoSubType;->EPISODE:Lcom/apple/android/music/model/TvEpisode$VideoSubType;

    .line 163
    .line 164
    invoke-virtual {p0, p1, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    sget-object p1, Lcom/apple/android/music/model/TvEpisode$VideoSubType;->SEASONBONUS:Lcom/apple/android/music/model/TvEpisode$VideoSubType;

    .line 168
    .line 169
    invoke-virtual {p0, p1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    return-object p0
.end method

.method private sortSeason(Ljava/util/List;Z)V
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/android/music/shows/ShowsViewModel$c;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lcom/apple/android/music/shows/ShowsViewModel$c;-><init>(Z)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1, p0}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public getMainContentType()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/shows/ShowsViewModel;->mainContentType:I

    .line 2
    .line 3
    return p0
.end method

.method public getResponse()Lcom/apple/android/music/model/ShowsGroupingPageResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/shows/ShowsViewModel;->showsGroupingPageResponse:Lcom/apple/android/music/model/ShowsGroupingPageResponse;

    .line 2
    .line 3
    return-object p0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/shows/ShowsViewModel;->titleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/String;

    .line 8
    .line 9
    return-object p0
.end method

.method public getTitleLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/shows/ShowsViewModel;->titleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/shows/ShowsViewModel;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public hasSeasons()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/shows/ShowsViewModel;->hasSeasons:Z

    .line 2
    .line 3
    return p0
.end method

.method public init(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    const-string v0, "titleOfPage"

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const-string v1, "url"

    .line 6
    .line 7
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-direct {p0, v1}, Lcom/apple/android/music/shows/ShowsViewModel;->setUrl(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-direct {p0, p1}, Lcom/apple/android/music/shows/ShowsViewModel;->setTitle(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    if-eqz p1, :cond_1

    .line 29
    .line 30
    const-string v1, "adamId"

    .line 31
    .line 32
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    if-eqz v2, :cond_1

    .line 37
    .line 38
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-direct {p0, v1}, Lcom/apple/android/music/shows/ShowsViewModel;->fetchShowId(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-direct {p0, p1}, Lcom/apple/android/music/shows/ShowsViewModel;->setTitle(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    :cond_1
    return-void
.end method

.method public isEpisode()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/shows/ShowsViewModel;->isEpisode:Z

    .line 2
    .line 3
    return p0
.end method

.method public loadDataFromServer()V
    .locals 6

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/shows/ShowsViewModel;->getResponse()Lcom/apple/android/music/model/ShowsGroupingPageResponse;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/apple/android/music/shows/ShowsViewModel;->getBookkeeperData()Ljava/util/Map;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-direct {p0, p0}, Lcom/apple/android/music/shows/ShowsViewModel;->processResponse(Lcom/apple/android/music/shows/ShowsViewModel;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/StoreResponseViewModel;->getCompositeDisposable()LAh/a;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iget-object v1, p0, Lcom/apple/android/music/shows/ShowsViewModel;->url:Ljava/lang/String;

    .line 22
    .line 23
    const-class v2, Lcom/apple/android/music/model/ShowsGroupingPageResponse;

    .line 24
    .line 25
    const/4 v3, 0x0

    .line 26
    invoke-static {v1, v3, v3, v2}, Lkb/f;->a(Ljava/lang/String;Ljava/util/HashMap;Ljava/util/Map;Ljava/lang/Class;)LMh/m;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    new-instance v2, Lcom/apple/android/music/shows/ShowsViewModel$b;

    .line 31
    .line 32
    invoke-direct {v2, p0}, Lcom/apple/android/music/shows/ShowsViewModel$b;-><init>(Lcom/apple/android/music/shows/ShowsViewModel;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1, v2}, Lzh/m;->f(LDh/g;)LMh/i;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    new-instance v2, Lcom/apple/android/music/shows/ShowsViewModel$a;

    .line 40
    .line 41
    invoke-direct {v2, p0}, Lcom/apple/android/music/shows/ShowsViewModel$a;-><init>(Lcom/apple/android/music/shows/ShowsViewModel;)V

    .line 42
    .line 43
    .line 44
    new-instance v3, Lcom/apple/android/music/common/D0;

    .line 45
    .line 46
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 47
    .line 48
    .line 49
    new-instance v4, LJ4/G0;

    .line 50
    .line 51
    const/4 v5, 0x6

    .line 52
    invoke-direct {v4, p0, v5}, LJ4/G0;-><init>(Ljava/lang/Object;I)V

    .line 53
    .line 54
    .line 55
    iput-object v4, v3, Lcom/apple/android/music/common/D0;->a:LDh/e;

    .line 56
    .line 57
    invoke-virtual {v3}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    invoke-virtual {v1, v2, p0}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    invoke-virtual {v0, p0}, LAh/a;->c(LAh/b;)Z

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method public setCastCrewTextAppearanceSpans(Landroid/text/style/TextAppearanceSpan;Landroid/text/style/TextAppearanceSpan;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/shows/ShowsViewModel;->castCrewSubtitleTextAppearanceSpan:Landroid/text/style/TextAppearanceSpan;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/shows/ShowsViewModel;->castCrewValuesTextAppearanceSpan:Landroid/text/style/TextAppearanceSpan;

    .line 4
    .line 5
    return-void
.end method

.method public setExtrasBackgroundColor(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/shows/ShowsViewModel;->extrasBackgroundColor:I

    .line 2
    .line 3
    return-void
.end method

.method public setRecommendationId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/shows/ShowsViewModel;->recommendationId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
