.class public Lcom/apple/android/music/library/model/LibraryQueryHelper;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field private static final TAG:Ljava/lang/String; = "LibraryQueryHelper"


# instance fields
.field private currentLibraryState:Lcom/apple/android/music/library/model/LibraryState;

.field private final isDownloadedMusicMode:Z

.field private final isInLibraryItemsOnly:Z


# direct methods
.method public constructor <init>(Z)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget-object v0, Lcom/apple/android/music/library/model/LibraryState;->NORMAL:Lcom/apple/android/music/library/model/LibraryState;

    iput-object v0, p0, Lcom/apple/android/music/library/model/LibraryQueryHelper;->currentLibraryState:Lcom/apple/android/music/library/model/LibraryState;

    .line 3
    iput-boolean p1, p0, Lcom/apple/android/music/library/model/LibraryQueryHelper;->isDownloadedMusicMode:Z

    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, Lcom/apple/android/music/library/model/LibraryQueryHelper;->isInLibraryItemsOnly:Z

    return-void
.end method

.method public constructor <init>(ZZ)V
    .locals 1

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    sget-object v0, Lcom/apple/android/music/library/model/LibraryState;->NORMAL:Lcom/apple/android/music/library/model/LibraryState;

    iput-object v0, p0, Lcom/apple/android/music/library/model/LibraryQueryHelper;->currentLibraryState:Lcom/apple/android/music/library/model/LibraryState;

    .line 7
    iput-boolean p1, p0, Lcom/apple/android/music/library/model/LibraryQueryHelper;->isDownloadedMusicMode:Z

    .line 8
    iput-boolean p2, p0, Lcom/apple/android/music/library/model/LibraryQueryHelper;->isInLibraryItemsOnly:Z

    return-void
.end method

.method public static synthetic a(Ljava/lang/Boolean;Ljava/lang/Boolean;)Ljava/lang/Boolean;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->lambda$isLibraryEmpty$0(Ljava/lang/Boolean;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static addLibraryAndMoviesRestrictions(LN6/h$a;)V
    .locals 5

    .line 1
    new-instance v0, LN6/d;

    .line 2
    .line 3
    invoke-direct {v0}, LN6/d;-><init>()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    invoke-static {}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryMoviesCurrentSettingRatingLevel()I

    .line 7
    .line 8
    .line 9
    move-result v1
    :try_end_0
    .catch LA6/b; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    const-string v2, "Illegal tvShows rank"

    .line 11
    .line 12
    if-ltz v1, :cond_1

    .line 13
    .line 14
    const/16 v3, 0x3e8

    .line 15
    .line 16
    if-gt v1, v3, :cond_1

    .line 17
    .line 18
    :try_start_1
    iget-object v4, v0, LN6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/ContentRestrictionsNative;

    .line 19
    .line 20
    invoke-virtual {v4, v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/ContentRestrictionsNative;->setRestrictedMoviesRank(I)V

    .line 21
    .line 22
    .line 23
    invoke-static {}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryShowsCurrentSettingRatingLevel()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-ltz v1, :cond_0

    .line 28
    .line 29
    if-gt v1, v3, :cond_0

    .line 30
    .line 31
    iget-object v2, v0, LN6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/ContentRestrictionsNative;

    .line 32
    .line 33
    invoke-virtual {v2, v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/ContentRestrictionsNative;->setRestrictedTVShowsRank(I)V

    .line 34
    .line 35
    .line 36
    iput-object v0, p0, LN6/h$a;->e:LN6/d;

    .line 37
    .line 38
    return-void

    .line 39
    :cond_0
    new-instance p0, LA6/b;

    .line 40
    .line 41
    invoke-direct {p0, v2}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw p0

    .line 45
    :cond_1
    new-instance p0, LA6/b;

    .line 46
    .line 47
    invoke-direct {p0, v2}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p0
    :try_end_1
    .catch LA6/b; {:try_start_1 .. :try_end_1} :catch_0

    .line 51
    :catch_0
    return-void
.end method

.method private static addLibraryMovieRatingsParams(LN6/h$a;)V
    .locals 3

    .line 1
    new-instance v0, LN6/d;

    .line 2
    .line 3
    invoke-direct {v0}, LN6/d;-><init>()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    invoke-static {}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryMoviesCurrentSettingRatingLevel()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-ltz v1, :cond_0

    .line 11
    .line 12
    const/16 v2, 0x3e8

    .line 13
    .line 14
    if-gt v1, v2, :cond_0

    .line 15
    .line 16
    iget-object v2, v0, LN6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/ContentRestrictionsNative;

    .line 17
    .line 18
    invoke-virtual {v2, v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/ContentRestrictionsNative;->setRestrictedMoviesRank(I)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance v1, LA6/b;

    .line 23
    .line 24
    const-string v2, "Illegal tvShows rank"

    .line 25
    .line 26
    invoke-direct {v1, v2}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw v1
    :try_end_0
    .catch LA6/b; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    :catch_0
    :goto_0
    iput-object v0, p0, LN6/h$a;->e:LN6/d;

    .line 31
    .line 32
    return-void
.end method

.method private addLibrarySectionIfNotAdded(Ljava/util/List;Lcom/apple/android/music/library/model/LibrarySections;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/library/model/LibrarySections;",
            ">;",
            "Lcom/apple/android/music/library/model/LibrarySections;",
            ")V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-interface {p1, p2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    if-nez p0, :cond_1

    .line 11
    .line 12
    invoke-interface {p1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    :cond_1
    :goto_0
    return-void
.end method

.method private static addLibraryShowsRatingsParams(LN6/h$a;)V
    .locals 3

    .line 1
    new-instance v0, LN6/d;

    .line 2
    .line 3
    invoke-direct {v0}, LN6/d;-><init>()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    invoke-static {}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryShowsCurrentSettingRatingLevel()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-ltz v1, :cond_0

    .line 11
    .line 12
    const/16 v2, 0x3e8

    .line 13
    .line 14
    if-gt v1, v2, :cond_0

    .line 15
    .line 16
    iget-object v2, v0, LN6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/ContentRestrictionsNative;

    .line 17
    .line 18
    invoke-virtual {v2, v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/ContentRestrictionsNative;->setRestrictedTVShowsRank(I)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance v1, LA6/b;

    .line 23
    .line 24
    const-string v2, "Illegal tvShows rank"

    .line 25
    .line 26
    invoke-direct {v1, v2}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw v1
    :try_end_0
    .catch LA6/b; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    :catch_0
    :goto_0
    iput-object v0, p0, LN6/h$a;->e:LN6/d;

    .line 31
    .line 32
    return-void
.end method

.method public static synthetic b(Ljava/lang/Boolean;Ljava/lang/Boolean;)Ljava/lang/Boolean;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->lambda$isRecentlyAddedEmpty$1(Ljava/lang/Boolean;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Lcom/apple/android/music/library/model/LibraryQueryHelper;Ljava/util/List;ZLcom/apple/android/music/library/model/LibraryState;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->lambda$getFunctionToMap$2(Ljava/util/List;ZLcom/apple/android/music/library/model/LibraryState;Ljava/util/List;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private checkAndRemoveEmptySections(ZLjava/util/List;Ljava/util/List;)Lzh/m;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Ljava/util/List<",
            "Lcom/apple/android/music/library/model/LibrarySections;",
            ">;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/library/model/LibrarySections;",
            ">;)",
            "Lzh/m<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/library/model/LibrarySections;",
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
    invoke-interface {p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p3

    .line 10
    :cond_0
    :goto_0
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Lcom/apple/android/music/library/model/LibrarySections;

    .line 21
    .line 22
    invoke-interface {p2, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_0

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 33
    .line 34
    .line 35
    move-result p3

    .line 36
    if-eqz p3, :cond_2

    .line 37
    .line 38
    invoke-static {p2}, Lzh/m;->g(Ljava/lang/Object;)LMh/k;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0

    .line 43
    :cond_2
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryNonEmptySectionsSingle(Ljava/util/List;Z)Lzh/m;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    new-instance p3, Lcom/apple/android/music/library/model/LibraryQueryHelper$2;

    .line 48
    .line 49
    invoke-direct {p3, p0, p2, v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper$2;-><init>(Lcom/apple/android/music/library/model/LibraryQueryHelper;Ljava/util/List;Ljava/util/List;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1, p3}, Lzh/m;->h(LDh/g;)LMh/l;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    return-object p0
.end method

.method public static bridge synthetic d(Lcom/apple/android/music/library/model/LibrarySections;Z)LN6/h$a;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    invoke-static {p0, p1, v0, v1, v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->populateDownloadedQueryParams(Lcom/apple/android/music/library/model/LibrarySections;ZZZZ)LN6/h$a;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private doEmptyCheckIfNeeded(Ljava/util/List;Lcom/apple/android/music/library/model/LibraryState;)Lzh/m;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/library/model/LibrarySections;",
            ">;",
            "Lcom/apple/android/music/library/model/LibraryState;",
            ")",
            "Lzh/m<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/library/model/LibrarySections;",
            ">;>;"
        }
    .end annotation

    .line 1
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig;->isVideoSupported()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v0, v1

    .line 14
    :goto_0
    sget-object v2, Lcom/apple/android/music/library/model/LibraryState;->DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    .line 15
    .line 16
    if-eq p2, v2, :cond_2

    .line 17
    .line 18
    sget-object v2, Lcom/apple/android/music/library/model/LibraryState;->ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    .line 19
    .line 20
    if-ne p2, v2, :cond_1

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_1
    const/4 v1, 0x0

    .line 24
    :cond_2
    :goto_1
    sget-object v2, Lcom/apple/android/music/library/model/LibraryQueryHelper$3;->$SwitchMap$com$apple$android$music$library$model$LibraryState:[I

    .line 25
    .line 26
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    aget v2, v2, v3

    .line 31
    .line 32
    const/4 v3, 0x3

    .line 33
    if-eq v2, v3, :cond_4

    .line 34
    .line 35
    const/4 v3, 0x4

    .line 36
    if-eq v2, v3, :cond_3

    .line 37
    .line 38
    const/4 v3, 0x5

    .line 39
    if-eq v2, v3, :cond_3

    .line 40
    .line 41
    invoke-virtual {p0, p1, v1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryNonEmptySectionsSingle(Ljava/util/List;Z)Lzh/m;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-direct {p0, v0, p1, p2}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getFunctionToMap(ZLjava/util/List;Lcom/apple/android/music/library/model/LibraryState;)LDh/g;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    invoke-virtual {v1, p0}, Lzh/m;->h(LDh/g;)LMh/l;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    return-object p0

    .line 54
    :cond_3
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibrarySectionsToRemoveIfEmpty(Z)Ljava/util/List;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    invoke-direct {p0, v1, p1, p2}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->checkAndRemoveEmptySections(ZLjava/util/List;Ljava/util/List;)Lzh/m;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    return-object p0

    .line 63
    :cond_4
    if-eqz v0, :cond_5

    .line 64
    .line 65
    invoke-static {p1}, Lzh/m;->g(Ljava/lang/Object;)LMh/k;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    return-object p0

    .line 70
    :cond_5
    new-instance p2, Ljava/util/ArrayList;

    .line 71
    .line 72
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 73
    .line 74
    .line 75
    sget-object v0, Lcom/apple/android/music/library/model/LibrarySections;->SHOWS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 76
    .line 77
    invoke-virtual {p2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    sget-object v0, Lcom/apple/android/music/library/model/LibrarySections;->MUSICVIDEOS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 81
    .line 82
    invoke-virtual {p2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    invoke-direct {p0, v1, p1, p2}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->checkAndRemoveEmptySections(ZLjava/util/List;Ljava/util/List;)Lzh/m;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    return-object p0
.end method

.method public static getDefaultSortPreferenceForSection(Lcom/apple/android/music/library/model/LibrarySections;)I
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/library/model/LibraryQueryHelper$3;->$SwitchMap$com$apple$android$music$library$model$LibrarySections:[I

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    aget p0, v0, p0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p0, v0, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-eq p0, v0, :cond_0

    .line 14
    .line 15
    sget-object p0, LOa/d;->BY_TITLE:LOa/d;

    .line 16
    .line 17
    invoke-virtual {p0}, LOa/d;->getPosition()I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0

    .line 22
    :cond_0
    sget-object p0, LOa/d;->BY_PLAYLIST_TYPE:LOa/d;

    .line 23
    .line 24
    invoke-virtual {p0}, LOa/d;->getPosition()I

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    return p0
.end method

.method private getFunctionToMap(ZLjava/util/List;Lcom/apple/android/music/library/model/LibraryState;)LDh/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Ljava/util/List<",
            "Lcom/apple/android/music/library/model/LibrarySections;",
            ">;",
            "Lcom/apple/android/music/library/model/LibraryState;",
            ")",
            "LDh/g<",
            "Ljava/util/List<",
            "Ljava/lang/Boolean;",
            ">;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/library/model/LibrarySections;",
            ">;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/library/model/a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2, p1, p3}, Lcom/apple/android/music/library/model/a;-><init>(Lcom/apple/android/music/library/model/LibraryQueryHelper;Ljava/util/List;ZLcom/apple/android/music/library/model/LibraryState;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static getLibraryMoviesCurrentSettingRatingLevel()I
    .locals 3

    .line 1
    sget-object v0, Lja/L0;->a:Lja/L0;

    .line 2
    .line 3
    invoke-static {}, Lja/L0;->a()Lja/E0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lja/L0;->f:LO2/e$a;

    .line 8
    .line 9
    const-string v2, ""

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {v0}, LGj/v;->q(Ljava/lang/String;)Ljava/lang/Integer;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    return v0

    .line 28
    :cond_0
    const/16 v0, 0x384

    .line 29
    .line 30
    return v0
.end method

.method private getLibraryPins(Lcom/apple/android/music/library/model/LibraryState;)Lzh/m;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/library/model/LibraryState;",
            ")",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 2
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    move-result-object v0

    if-nez v0, :cond_0

    .line 3
    const-string p0, "MediaLibraryImp instance null!!"

    .line 4
    invoke-static {p0}, LA6/m;->a(Ljava/lang/String;)LMh/h;

    move-result-object p0

    return-object p0

    .line 5
    :cond_0
    sget-object v1, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    if-ne p1, v1, :cond_1

    const/4 p0, 0x1

    const/4 p1, 0x0

    .line 6
    invoke-static {p1, p0, p1}, Lcom/apple/android/medialibrary/results/i;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/i;

    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 8
    invoke-static {p0}, Lzh/m;->g(Ljava/lang/Object;)LMh/k;

    move-result-object p0

    return-object p0

    .line 9
    :cond_1
    iget-boolean p0, p0, Lcom/apple/android/music/library/model/LibraryQueryHelper;->isDownloadedMusicMode:Z

    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    invoke-virtual {v0, p0}, Lcom/apple/android/medialibrary/library/a;->l0(Z)Lzh/m;

    move-result-object p0

    return-object p0
.end method

.method private getLibraryRecentlyAddedOrDownloaded(Lcom/apple/android/music/library/model/LibraryState;Z)Lzh/m;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/library/model/LibraryState;",
            "Z)",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string p0, "MediaLibraryImp instance null!!"

    .line 8
    .line 9
    invoke-static {p0}, LA6/m;->a(Ljava/lang/String;)LMh/h;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    sget-object v1, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    .line 15
    .line 16
    const/4 v2, 0x1

    .line 17
    if-ne p1, v1, :cond_1

    .line 18
    .line 19
    const/4 p0, 0x0

    .line 20
    invoke-static {p0, v2, p0}, Lcom/apple/android/medialibrary/results/i;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/i;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 25
    .line 26
    .line 27
    invoke-static {p0}, Lzh/m;->g(Ljava/lang/Object;)LMh/k;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0

    .line 32
    :cond_1
    sget-object v1, Lcom/apple/android/music/library/model/LibraryState;->ADD_MUSIC_TO_PLAYLIST:Lcom/apple/android/music/library/model/LibraryState;

    .line 33
    .line 34
    if-eq p1, v1, :cond_3

    .line 35
    .line 36
    sget-object v1, Lcom/apple/android/music/library/model/LibraryState;->ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    .line 37
    .line 38
    if-ne p1, v1, :cond_2

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_2
    const/4 v2, 0x0

    .line 42
    :cond_3
    :goto_0
    iget-boolean p0, p0, Lcom/apple/android/music/library/model/LibraryQueryHelper;->isDownloadedMusicMode:Z

    .line 43
    .line 44
    invoke-static {v2, p2, p0, p1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getRecentlyAddedOrDownloadedQueryParams(ZZZLcom/apple/android/music/library/model/LibraryState;)Ljava/util/HashMap;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 49
    .line 50
    invoke-virtual {v0, p0}, Lcom/apple/android/medialibrary/library/a;->j(Ljava/util/Map;)Lzh/m;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    return-object p0
.end method

.method public static getLibrarySectionSortDescriptor(Lcom/apple/android/music/library/model/LibrarySections;)LN6/l;
    .locals 4

    .line 1
    sget-object v0, LN6/l$a;->NONE:LN6/l$a;

    .line 2
    .line 3
    invoke-static {v0}, LN6/l;->a(LN6/l$a;)LN6/l;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {p0}, Lja/Y;->h(Lcom/apple/android/music/library/model/LibrarySections;)I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    const/4 v3, -0x1

    .line 12
    if-ne v2, v3, :cond_0

    .line 13
    .line 14
    invoke-static {p0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getDefaultSortPreferenceForSection(Lcom/apple/android/music/library/model/LibrarySections;)I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    :cond_0
    sget-object p0, LOa/d;->BY_TITLE:LOa/d;

    .line 19
    .line 20
    invoke-virtual {p0}, LOa/d;->getPosition()I

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    if-ne v2, p0, :cond_1

    .line 25
    .line 26
    sget-object p0, LN6/l$a;->BY_TITLE:LN6/l$a;

    .line 27
    .line 28
    invoke-static {p0}, LN6/l;->a(LN6/l$a;)LN6/l;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0

    .line 33
    :cond_1
    sget-object p0, LOa/d;->BY_ARTIST:LOa/d;

    .line 34
    .line 35
    invoke-virtual {p0}, LOa/d;->getPosition()I

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    if-ne v2, p0, :cond_2

    .line 40
    .line 41
    sget-object p0, LN6/l$a;->BY_ARTIST_NAME:LN6/l$a;

    .line 42
    .line 43
    sget-object v0, LN6/l$b;->ASCENDING_ORDER:LN6/l$b;

    .line 44
    .line 45
    new-instance v1, LN6/l;

    .line 46
    .line 47
    invoke-direct {v1, p0, v0}, LN6/l;-><init>(LN6/l$a;LN6/l$b;)V

    .line 48
    .line 49
    .line 50
    return-object v1

    .line 51
    :cond_2
    sget-object p0, LOa/d;->BY_PLAYLIST_TYPE:LOa/d;

    .line 52
    .line 53
    invoke-virtual {p0}, LOa/d;->getPosition()I

    .line 54
    .line 55
    .line 56
    move-result p0

    .line 57
    if-ne v2, p0, :cond_3

    .line 58
    .line 59
    invoke-static {v0}, LN6/l;->a(LN6/l$a;)LN6/l;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    return-object p0

    .line 64
    :cond_3
    sget-object p0, LOa/d;->BY_OLDEST_FIRST:LOa/d;

    .line 65
    .line 66
    invoke-virtual {p0}, LOa/d;->getPosition()I

    .line 67
    .line 68
    .line 69
    move-result p0

    .line 70
    if-ne v2, p0, :cond_4

    .line 71
    .line 72
    sget-object p0, LN6/l$a;->BY_DATE_RELEASED:LN6/l$a;

    .line 73
    .line 74
    sget-object v0, LN6/l$b;->ASCENDING_ORDER:LN6/l$b;

    .line 75
    .line 76
    new-instance v1, LN6/l;

    .line 77
    .line 78
    invoke-direct {v1, p0, v0}, LN6/l;-><init>(LN6/l$a;LN6/l$b;)V

    .line 79
    .line 80
    .line 81
    return-object v1

    .line 82
    :cond_4
    sget-object p0, LOa/d;->BY_NEWEST_FIRST:LOa/d;

    .line 83
    .line 84
    invoke-virtual {p0}, LOa/d;->getPosition()I

    .line 85
    .line 86
    .line 87
    move-result p0

    .line 88
    if-ne v2, p0, :cond_5

    .line 89
    .line 90
    sget-object p0, LN6/l$a;->BY_DATE_RELEASED:LN6/l$a;

    .line 91
    .line 92
    sget-object v0, LN6/l$b;->DESCENDING_ORDER:LN6/l$b;

    .line 93
    .line 94
    new-instance v1, LN6/l;

    .line 95
    .line 96
    invoke-direct {v1, p0, v0}, LN6/l;-><init>(LN6/l$a;LN6/l$b;)V

    .line 97
    .line 98
    .line 99
    return-object v1

    .line 100
    :cond_5
    sget-object p0, LOa/d;->BY_RECENTLY_ADDED:LOa/d;

    .line 101
    .line 102
    invoke-virtual {p0}, LOa/d;->getPosition()I

    .line 103
    .line 104
    .line 105
    move-result p0

    .line 106
    if-ne v2, p0, :cond_6

    .line 107
    .line 108
    sget-object p0, LN6/l$a;->BY_DATE_ADDED:LN6/l$a;

    .line 109
    .line 110
    sget-object v0, LN6/l$b;->DESCENDING_ORDER:LN6/l$b;

    .line 111
    .line 112
    new-instance v1, LN6/l;

    .line 113
    .line 114
    invoke-direct {v1, p0, v0}, LN6/l;-><init>(LN6/l$a;LN6/l$b;)V

    .line 115
    .line 116
    .line 117
    return-object v1

    .line 118
    :cond_6
    sget-object p0, LOa/d;->BY_RECENTLY_PLAYED:LOa/d;

    .line 119
    .line 120
    invoke-virtual {p0}, LOa/d;->getPosition()I

    .line 121
    .line 122
    .line 123
    move-result p0

    .line 124
    if-ne v2, p0, :cond_7

    .line 125
    .line 126
    sget-object p0, LN6/l$a;->BY_DATE_PLAYED:LN6/l$a;

    .line 127
    .line 128
    sget-object v0, LN6/l$b;->DESCENDING_ORDER:LN6/l$b;

    .line 129
    .line 130
    new-instance v1, LN6/l;

    .line 131
    .line 132
    invoke-direct {v1, p0, v0}, LN6/l;-><init>(LN6/l$a;LN6/l$b;)V

    .line 133
    .line 134
    .line 135
    return-object v1

    .line 136
    :cond_7
    sget-object p0, LOa/d;->BY_RECENTLY_DOWNLOADED:LOa/d;

    .line 137
    .line 138
    invoke-virtual {p0}, LOa/d;->getPosition()I

    .line 139
    .line 140
    .line 141
    move-result p0

    .line 142
    if-ne v2, p0, :cond_8

    .line 143
    .line 144
    sget-object p0, LN6/l$a;->BY_RECENTLY_DOWNLOADED:LN6/l$a;

    .line 145
    .line 146
    sget-object v0, LN6/l$b;->DESCENDING_ORDER:LN6/l$b;

    .line 147
    .line 148
    new-instance v1, LN6/l;

    .line 149
    .line 150
    invoke-direct {v1, p0, v0}, LN6/l;-><init>(LN6/l$a;LN6/l$b;)V

    .line 151
    .line 152
    .line 153
    return-object v1

    .line 154
    :cond_8
    sget-object p0, LOa/d;->BY_RECENTLY_UPDATED:LOa/d;

    .line 155
    .line 156
    invoke-virtual {p0}, LOa/d;->getPosition()I

    .line 157
    .line 158
    .line 159
    move-result p0

    .line 160
    if-ne v2, p0, :cond_9

    .line 161
    .line 162
    sget-object p0, LN6/l$a;->BY_DATE_MODIFIED:LN6/l$a;

    .line 163
    .line 164
    sget-object v0, LN6/l$b;->DESCENDING_ORDER:LN6/l$b;

    .line 165
    .line 166
    new-instance v1, LN6/l;

    .line 167
    .line 168
    invoke-direct {v1, p0, v0}, LN6/l;-><init>(LN6/l$a;LN6/l$b;)V

    .line 169
    .line 170
    .line 171
    :cond_9
    return-object v1
.end method

.method public static getLibraryShowsCurrentSettingRatingLevel()I
    .locals 3

    .line 1
    sget-object v0, Lja/L0;->a:Lja/L0;

    .line 2
    .line 3
    invoke-static {}, Lja/L0;->a()Lja/E0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lja/L0;->g:LO2/e$a;

    .line 8
    .line 9
    const-string v2, ""

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {v0}, LGj/v;->q(Ljava/lang/String;)Ljava/lang/Integer;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    return v0

    .line 28
    :cond_0
    const/16 v0, 0x384

    .line 29
    .line 30
    return v0
.end method

.method private static getRecentlyAddedOrDownloadedQueryParams(ZZZLcom/apple/android/music/library/model/LibraryState;)Ljava/util/HashMap;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZZZ",
            "Lcom/apple/android/music/library/model/LibraryState;",
            ")",
            "Ljava/util/HashMap<",
            "Lcom/apple/android/medialibrary/library/MediaLibrary$e;",
            "LN6/g;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LN6/a$b;

    .line 2
    .line 3
    invoke-direct {v0}, LN6/a$b;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, LN6/a$a;->ALBUM:LN6/a$a;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, LN6/a$b;->b(LN6/a$a;)V

    .line 9
    .line 10
    .line 11
    sget-object v1, LN6/a$a;->COMPILATION:LN6/a$a;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, LN6/a$b;->b(LN6/a$a;)V

    .line 14
    .line 15
    .line 16
    sget-object v1, LN6/g$c;->MediaTypeSong:LN6/g$c;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, LN6/a$b;->e(LN6/g$c;)V

    .line 19
    .line 20
    .line 21
    sget-object v1, LN6/g$c;->MediaTypeMusicVideo:LN6/g$c;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, LN6/a$b;->c(LN6/g$c;)V

    .line 24
    .line 25
    .line 26
    if-nez p0, :cond_0

    .line 27
    .line 28
    sget-object p0, LN6/g$c;->MediaTypeMovie:LN6/g$c;

    .line 29
    .line 30
    invoke-virtual {v0, p0}, LN6/a$b;->c(LN6/g$c;)V

    .line 31
    .line 32
    .line 33
    sget-object p0, LN6/g$c;->MediaTypeTVShow:LN6/g$c;

    .line 34
    .line 35
    invoke-virtual {v0, p0}, LN6/a$b;->c(LN6/g$c;)V

    .line 36
    .line 37
    .line 38
    :cond_0
    new-instance p0, LN6/j;

    .line 39
    .line 40
    const/16 v1, 0x42

    .line 41
    .line 42
    invoke-direct {p0, v1}, LN6/j;-><init>(I)V

    .line 43
    .line 44
    .line 45
    iput-object p0, v0, LN6/h$a;->b:LN6/j;

    .line 46
    .line 47
    invoke-static {v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->addLibraryAndMoviesRestrictions(LN6/h$a;)V

    .line 48
    .line 49
    .line 50
    if-eqz p1, :cond_1

    .line 51
    .line 52
    sget-object p0, LN6/l$a;->BY_RECENTLY_ADDED:LN6/l$a;

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    sget-object p0, LN6/l$a;->BY_RECENTLY_DOWNLOADED:LN6/l$a;

    .line 56
    .line 57
    :goto_0
    sget-object v2, LN6/l$b;->DESCENDING_ORDER:LN6/l$b;

    .line 58
    .line 59
    new-instance v3, LN6/l;

    .line 60
    .line 61
    invoke-direct {v3, p0, v2}, LN6/l;-><init>(LN6/l$a;LN6/l$b;)V

    .line 62
    .line 63
    .line 64
    iput-object v3, v0, LN6/h$a;->a:LN6/l;

    .line 65
    .line 66
    if-eqz p2, :cond_2

    .line 67
    .line 68
    sget-object p0, LN6/g$a;->Downloaded:LN6/g$a;

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_2
    sget-object p0, LN6/g$a;->None:LN6/g$a;

    .line 72
    .line 73
    :goto_1
    iput-object p0, v0, LN6/a$b;->o:LN6/g$a;

    .line 74
    .line 75
    invoke-static {v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->addLibraryAndMoviesRestrictions(LN6/h$a;)V

    .line 76
    .line 77
    .line 78
    new-instance p0, LN6/i$a;

    .line 79
    .line 80
    invoke-direct {p0}, LN6/i$a;-><init>()V

    .line 81
    .line 82
    .line 83
    if-eqz p1, :cond_3

    .line 84
    .line 85
    sget-object v3, LN6/l$a;->BY_RECENTLY_ADDED:LN6/l$a;

    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_3
    sget-object v3, LN6/l$a;->BY_RECENTLY_DOWNLOADED:LN6/l$a;

    .line 89
    .line 90
    :goto_2
    new-instance v4, LN6/l;

    .line 91
    .line 92
    invoke-direct {v4, v3, v2}, LN6/l;-><init>(LN6/l$a;LN6/l$b;)V

    .line 93
    .line 94
    .line 95
    iput-object v4, p0, LN6/h$a;->a:LN6/l;

    .line 96
    .line 97
    new-instance v2, LN6/j;

    .line 98
    .line 99
    invoke-direct {v2, v1}, LN6/j;-><init>(I)V

    .line 100
    .line 101
    .line 102
    iput-object v2, p0, LN6/h$a;->b:LN6/j;

    .line 103
    .line 104
    if-eqz p2, :cond_4

    .line 105
    .line 106
    sget-object p2, LN6/g$a;->Downloaded:LN6/g$a;

    .line 107
    .line 108
    goto :goto_3

    .line 109
    :cond_4
    sget-object p2, LN6/g$a;->None:LN6/g$a;

    .line 110
    .line 111
    :goto_3
    iput-object p2, p0, LN6/h$a;->c:LN6/g$a;

    .line 112
    .line 113
    const/4 p2, 0x1

    .line 114
    iput-boolean p2, p0, LN6/i$a;->p:Z

    .line 115
    .line 116
    iput-boolean p2, p0, LN6/i$a;->n:Z

    .line 117
    .line 118
    if-nez p1, :cond_6

    .line 119
    .line 120
    sget-object p1, Lcom/apple/android/music/library/model/LibraryState;->ADD_MUSIC_TO_PLAYLIST:Lcom/apple/android/music/library/model/LibraryState;

    .line 121
    .line 122
    if-eq p3, p1, :cond_6

    .line 123
    .line 124
    sget-object p1, Lcom/apple/android/music/library/model/LibraryState;->ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    .line 125
    .line 126
    if-ne p3, p1, :cond_5

    .line 127
    .line 128
    goto :goto_4

    .line 129
    :cond_5
    const/4 p2, 0x0

    .line 130
    :cond_6
    :goto_4
    iput-boolean p2, p0, LN6/i$a;->r:Z

    .line 131
    .line 132
    new-instance p1, Ljava/util/HashMap;

    .line 133
    .line 134
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 135
    .line 136
    .line 137
    sget-object p2, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeAlbum:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 138
    .line 139
    invoke-virtual {v0}, LN6/a$b;->a()LN6/g;

    .line 140
    .line 141
    .line 142
    move-result-object p3

    .line 143
    invoke-virtual {p1, p2, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    sget-object p2, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 147
    .line 148
    invoke-virtual {p0}, LN6/i$a;->a()LN6/g;

    .line 149
    .line 150
    .line 151
    move-result-object p0

    .line 152
    invoke-virtual {p1, p2, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    return-object p1
.end method

.method public static isEmptyCollaborationPlaylists()Lzh/m;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lzh/m<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LN6/i$a;

    .line 2
    .line 3
    invoke-direct {v0}, LN6/i$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, LN6/g$a;->None:LN6/g$a;

    .line 7
    .line 8
    iput-object v1, v0, LN6/h$a;->c:LN6/g$a;

    .line 9
    .line 10
    sget-object v1, LN6/i$b;->COLLABORATIVE_PLAYLISTS:LN6/i$b;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, LN6/i$a;->b(LN6/i$b;)V

    .line 13
    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    iput-boolean v1, v0, LN6/i$a;->r:Z

    .line 17
    .line 18
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    if-nez v1, :cond_0

    .line 23
    .line 24
    const-string v0, "MediaLibrary instance null"

    .line 25
    .line 26
    invoke-static {v0}, LA6/m;->a(Ljava/lang/String;)LMh/h;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    return-object v0

    .line 31
    :cond_0
    invoke-virtual {v0}, LN6/i$a;->a()LN6/g;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v1, Lcom/apple/android/medialibrary/library/a;

    .line 36
    .line 37
    invoke-virtual {v1, v0}, Lcom/apple/android/medialibrary/library/a;->p(LN6/g;)Lzh/m;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    return-object v0
.end method

.method public static isEntityEmpty(Lcom/apple/android/music/library/model/LibrarySections;Z)Lzh/m;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/library/model/LibrarySections;",
            "Z)",
            "Lzh/m<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    const/4 v0, 0x0

    .line 2
    invoke-static {p0, p1, v0, v0, v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->isEntityEmpty(Lcom/apple/android/music/library/model/LibrarySections;ZZZZ)Lzh/m;

    move-result-object p0

    return-object p0
.end method

.method public static isEntityEmpty(Lcom/apple/android/music/library/model/LibrarySections;ZZZZ)Lzh/m;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/library/model/LibrarySections;",
            "ZZZZ)",
            "Lzh/m<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    const/4 v0, 0x1

    .line 3
    invoke-static {p0, p1, p2, v0, p4}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->populateDownloadedQueryParams(Lcom/apple/android/music/library/model/LibrarySections;ZZZZ)LN6/h$a;

    move-result-object p0

    .line 4
    instance-of p1, p0, LN6/i$a;

    if-eqz p1, :cond_0

    .line 5
    move-object p1, p0

    check-cast p1, LN6/i$a;

    .line 6
    iput-boolean p3, p1, LN6/i$a;->r:Z

    .line 7
    :cond_0
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    move-result-object p1

    if-nez p1, :cond_1

    .line 8
    const-string p0, "MediaLibrary instance null"

    .line 9
    invoke-static {p0}, LA6/m;->a(Ljava/lang/String;)LMh/h;

    move-result-object p0

    return-object p0

    .line 10
    :cond_1
    invoke-virtual {p0}, LN6/h$a;->a()LN6/g;

    move-result-object p0

    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    invoke-virtual {p1, p0}, Lcom/apple/android/medialibrary/library/a;->p(LN6/g;)Lzh/m;

    move-result-object p0

    return-object p0
.end method

.method public static isLibraryEmpty(ZLcom/apple/android/music/library/model/LibraryState;)Lzh/m;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lcom/apple/android/music/library/model/LibraryState;",
            ")",
            "Lzh/m<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/library/model/LibraryState;->ADD_MUSIC_TO_PLAYLIST:Lcom/apple/android/music/library/model/LibraryState;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    if-eq p1, v0, :cond_1

    .line 6
    .line 7
    sget-object v0, Lcom/apple/android/music/library/model/LibraryState;->ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    .line 8
    .line 9
    if-ne p1, v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move v0, v2

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    :goto_0
    move v0, v1

    .line 15
    :goto_1
    invoke-static {p0, v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->populateItemQueryParams(ZZ)LN6/h$a;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-nez v0, :cond_2

    .line 24
    .line 25
    const-string p0, "MediaLibrary instance null"

    .line 26
    .line 27
    invoke-static {p0}, LA6/m;->a(Ljava/lang/String;)LMh/h;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0

    .line 32
    :cond_2
    invoke-virtual {p0}, LN6/h$a;->a()LN6/g;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 37
    .line 38
    invoke-virtual {v0, p0}, Lcom/apple/android/medialibrary/library/a;->p(LN6/g;)Lzh/m;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {p0, v0}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    sget-object v0, Lcom/apple/android/music/library/model/LibrarySections;->PLAYLISTS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 51
    .line 52
    sget-object v3, Lcom/apple/android/music/library/model/LibraryState;->DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    .line 53
    .line 54
    if-ne p1, v3, :cond_3

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_3
    move v1, v2

    .line 58
    :goto_2
    invoke-static {v0, v1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->isEntityEmpty(Lcom/apple/android/music/library/model/LibrarySections;Z)Lzh/m;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-virtual {p1, v0}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    new-instance v0, LJ3/H;

    .line 71
    .line 72
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 73
    .line 74
    .line 75
    invoke-static {p0, p1, v0}, Lzh/m;->m(Lzh/m;Lzh/m;LDh/c;)Lzh/m;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    return-object p0
.end method

.method public static isRecentlyAddedEmpty()Lzh/m;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lzh/m<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/library/model/LibraryState;->ADD_MUSIC_TO_PLAYLIST:Lcom/apple/android/music/library/model/LibraryState;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-static {v1, v1, v2, v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getRecentlyAddedOrDownloadedQueryParams(ZZZLcom/apple/android/music/library/model/LibraryState;)Ljava/util/HashMap;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeAlbum:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast v1, LN6/g;

    .line 16
    .line 17
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    if-nez v2, :cond_0

    .line 22
    .line 23
    const-string v0, "MediaLibrary instance null"

    .line 24
    .line 25
    invoke-static {v0}, LA6/m;->a(Ljava/lang/String;)LMh/h;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    return-object v0

    .line 30
    :cond_0
    check-cast v2, Lcom/apple/android/medialibrary/library/a;

    .line 31
    .line 32
    invoke-virtual {v2, v1}, Lcom/apple/android/medialibrary/library/a;->p(LN6/g;)Lzh/m;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    sget-object v3, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 37
    .line 38
    invoke-virtual {v0, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, LN6/g;

    .line 43
    .line 44
    invoke-virtual {v2, v0}, Lcom/apple/android/medialibrary/library/a;->p(LN6/g;)Lzh/m;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    new-instance v2, LJ3/G;

    .line 49
    .line 50
    const/4 v3, 0x5

    .line 51
    invoke-direct {v2, v3}, LJ3/G;-><init>(I)V

    .line 52
    .line 53
    .line 54
    invoke-static {v0, v1, v2}, Lzh/m;->m(Lzh/m;Lzh/m;LDh/c;)Lzh/m;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    return-object v0
.end method

.method private isShowsRestrictedInSettings()Z
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryMoviesCurrentSettingRatingLevel()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryShowsCurrentSettingRatingLevel()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-nez p0, :cond_0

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

.method private synthetic lambda$getFunctionToMap$2(Ljava/util/List;ZLcom/apple/android/music/library/model/LibraryState;Ljava/util/List;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    invoke-interface {p4}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-ge v1, v2, :cond_2

    .line 16
    .line 17
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Lcom/apple/android/music/library/model/LibrarySections;

    .line 22
    .line 23
    invoke-interface {p4, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    check-cast v3, Ljava/lang/Boolean;

    .line 28
    .line 29
    invoke-direct {p0, p2, v2, v3}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->skipVideoForStoreFront(ZLcom/apple/android/music/library/model/LibrarySections;Ljava/lang/Boolean;)Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_0

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_0
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    check-cast v2, Lcom/apple/android/music/library/model/LibrarySections;

    .line 41
    .line 42
    invoke-interface {p4, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    check-cast v3, Ljava/lang/Boolean;

    .line 47
    .line 48
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    invoke-virtual {p0, p3, v2, v3}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->showSectionForMode(Lcom/apple/android/music/library/model/LibraryState;Lcom/apple/android/music/library/model/LibrarySections;Z)Z

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    if-eqz v2, :cond_1

    .line 57
    .line 58
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    check-cast v2, Lcom/apple/android/music/library/model/LibrarySections;

    .line 63
    .line 64
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    :cond_1
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_2
    return-object v0
.end method

.method private static synthetic lambda$isLibraryEmpty$0(Ljava/lang/Boolean;Ljava/lang/Boolean;)Ljava/lang/Boolean;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-object p1

    .line 8
    :cond_0
    return-object p0
.end method

.method private static synthetic lambda$isRecentlyAddedEmpty$1(Ljava/lang/Boolean;Ljava/lang/Boolean;)Ljava/lang/Boolean;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    :goto_0
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method private static populateDownloadedQueryParams(Lcom/apple/android/music/library/model/LibrarySections;ZZZZ)LN6/h$a;
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    if-nez p1, :cond_1

    .line 4
    .line 5
    sget-object p1, Lcom/apple/android/music/library/model/LibrarySections;->DOWNLOADED:Lcom/apple/android/music/library/model/LibrarySections;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move p1, v1

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    :goto_0
    move p1, v0

    .line 17
    :goto_1
    sget-object v2, Lcom/apple/android/music/library/model/LibraryQueryHelper$3;->$SwitchMap$com$apple$android$music$library$model$LibrarySections:[I

    .line 18
    .line 19
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    aget p0, v2, p0

    .line 24
    .line 25
    packed-switch p0, :pswitch_data_0

    .line 26
    .line 27
    .line 28
    new-instance p0, LN6/f$a;

    .line 29
    .line 30
    invoke-direct {p0}, LN6/f$a;-><init>()V

    .line 31
    .line 32
    .line 33
    if-nez p2, :cond_2

    .line 34
    .line 35
    sget-object p2, LN6/g$c;->MediaTypeMovie:LN6/g$c;

    .line 36
    .line 37
    invoke-virtual {p0, p2}, LN6/f$a;->b(LN6/g$c;)V

    .line 38
    .line 39
    .line 40
    sget-object p2, LN6/g$c;->MediaTypeTVShow:LN6/g$c;

    .line 41
    .line 42
    invoke-virtual {p0, p2}, LN6/f$a;->b(LN6/g$c;)V

    .line 43
    .line 44
    .line 45
    :cond_2
    sget-object p2, LN6/g$a;->Downloaded:LN6/g$a;

    .line 46
    .line 47
    iput-object p2, p0, LN6/h$a;->c:LN6/g$a;

    .line 48
    .line 49
    if-eqz p1, :cond_3

    .line 50
    .line 51
    iput-boolean v1, p0, LN6/h$a;->f:Z

    .line 52
    .line 53
    :cond_3
    return-object p0

    .line 54
    :pswitch_0
    new-instance p0, LN6/f$a;

    .line 55
    .line 56
    invoke-direct {p0}, LN6/f$a;-><init>()V

    .line 57
    .line 58
    .line 59
    sget-object p2, LN6/g$c;->MediaTypeTVShow:LN6/g$c;

    .line 60
    .line 61
    invoke-virtual {p0, p2}, LN6/f$a;->c(LN6/g$c;)V

    .line 62
    .line 63
    .line 64
    sget-object p2, LN6/g$c;->MediaTypeMovie:LN6/g$c;

    .line 65
    .line 66
    invoke-virtual {p0, p2}, LN6/f$a;->b(LN6/g$c;)V

    .line 67
    .line 68
    .line 69
    invoke-static {p0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->addLibraryAndMoviesRestrictions(LN6/h$a;)V

    .line 70
    .line 71
    .line 72
    if-eqz p1, :cond_4

    .line 73
    .line 74
    sget-object p1, LN6/g$a;->Downloaded:LN6/g$a;

    .line 75
    .line 76
    goto :goto_2

    .line 77
    :cond_4
    sget-object p1, LN6/g$a;->None:LN6/g$a;

    .line 78
    .line 79
    :goto_2
    iput-object p1, p0, LN6/h$a;->c:LN6/g$a;

    .line 80
    .line 81
    return-object p0

    .line 82
    :pswitch_1
    new-instance p0, LN6/c$a;

    .line 83
    .line 84
    invoke-direct {p0}, LN6/h$a;-><init>()V

    .line 85
    .line 86
    .line 87
    if-eqz p1, :cond_5

    .line 88
    .line 89
    sget-object p1, LN6/g$a;->Downloaded:LN6/g$a;

    .line 90
    .line 91
    goto :goto_3

    .line 92
    :cond_5
    sget-object p1, LN6/g$a;->None:LN6/g$a;

    .line 93
    .line 94
    :goto_3
    iput-object p1, p0, LN6/h$a;->c:LN6/g$a;

    .line 95
    .line 96
    return-object p0

    .line 97
    :pswitch_2
    new-instance p0, LN6/e$a;

    .line 98
    .line 99
    invoke-direct {p0}, LN6/h$a;-><init>()V

    .line 100
    .line 101
    .line 102
    if-eqz p1, :cond_6

    .line 103
    .line 104
    sget-object p1, LN6/g$a;->Downloaded:LN6/g$a;

    .line 105
    .line 106
    goto :goto_4

    .line 107
    :cond_6
    sget-object p1, LN6/g$a;->None:LN6/g$a;

    .line 108
    .line 109
    :goto_4
    iput-object p1, p0, LN6/h$a;->c:LN6/g$a;

    .line 110
    .line 111
    return-object p0

    .line 112
    :pswitch_3
    new-instance p0, LN6/f$a;

    .line 113
    .line 114
    invoke-direct {p0}, LN6/f$a;-><init>()V

    .line 115
    .line 116
    .line 117
    sget-object p2, LN6/g$c;->MediaTypeMusicVideo:LN6/g$c;

    .line 118
    .line 119
    invoke-virtual {p0, p2}, LN6/f$a;->c(LN6/g$c;)V

    .line 120
    .line 121
    .line 122
    if-eqz p1, :cond_7

    .line 123
    .line 124
    sget-object p1, LN6/g$a;->Downloaded:LN6/g$a;

    .line 125
    .line 126
    goto :goto_5

    .line 127
    :cond_7
    sget-object p1, LN6/g$a;->None:LN6/g$a;

    .line 128
    .line 129
    :goto_5
    iput-object p1, p0, LN6/h$a;->c:LN6/g$a;

    .line 130
    .line 131
    return-object p0

    .line 132
    :pswitch_4
    new-instance p0, LN6/f$a;

    .line 133
    .line 134
    invoke-direct {p0}, LN6/f$a;-><init>()V

    .line 135
    .line 136
    .line 137
    sget-object p2, LN6/g$c;->MediaTypeSong:LN6/g$c;

    .line 138
    .line 139
    invoke-virtual {p0, p2}, LN6/f$a;->c(LN6/g$c;)V

    .line 140
    .line 141
    .line 142
    if-eqz p1, :cond_8

    .line 143
    .line 144
    sget-object p1, LN6/g$a;->Downloaded:LN6/g$a;

    .line 145
    .line 146
    goto :goto_6

    .line 147
    :cond_8
    sget-object p1, LN6/g$a;->None:LN6/g$a;

    .line 148
    .line 149
    :goto_6
    iput-object p1, p0, LN6/h$a;->c:LN6/g$a;

    .line 150
    .line 151
    return-object p0

    .line 152
    :pswitch_5
    new-instance p0, LN6/a$b;

    .line 153
    .line 154
    invoke-direct {p0}, LN6/a$b;-><init>()V

    .line 155
    .line 156
    .line 157
    sget-object p2, LN6/a$a;->COMPILATION:LN6/a$a;

    .line 158
    .line 159
    invoke-virtual {p0, p2}, LN6/a$b;->d(LN6/a$a;)V

    .line 160
    .line 161
    .line 162
    if-eqz p1, :cond_9

    .line 163
    .line 164
    sget-object p1, LN6/g$a;->Downloaded:LN6/g$a;

    .line 165
    .line 166
    iput-object p1, p0, LN6/a$b;->o:LN6/g$a;

    .line 167
    .line 168
    :cond_9
    return-object p0

    .line 169
    :pswitch_6
    new-instance p0, LN6/b$a;

    .line 170
    .line 171
    invoke-direct {p0}, LN6/b$a;-><init>()V

    .line 172
    .line 173
    .line 174
    if-eqz p1, :cond_a

    .line 175
    .line 176
    sget-object p1, LN6/g$a;->Downloaded:LN6/g$a;

    .line 177
    .line 178
    goto :goto_7

    .line 179
    :cond_a
    sget-object p1, LN6/g$a;->None:LN6/g$a;

    .line 180
    .line 181
    :goto_7
    iput-object p1, p0, LN6/h$a;->c:LN6/g$a;

    .line 182
    .line 183
    if-eqz p3, :cond_b

    .line 184
    .line 185
    iput-boolean v1, p0, LN6/b$a;->n:Z

    .line 186
    .line 187
    :cond_b
    if-eqz p4, :cond_c

    .line 188
    .line 189
    iput-boolean v0, p0, LN6/b$a;->o:Z

    .line 190
    .line 191
    :cond_c
    return-object p0

    .line 192
    :pswitch_7
    new-instance p0, LN6/a$b;

    .line 193
    .line 194
    invoke-direct {p0}, LN6/a$b;-><init>()V

    .line 195
    .line 196
    .line 197
    sget-object p2, LN6/a$a;->ALBUM:LN6/a$a;

    .line 198
    .line 199
    invoke-virtual {p0, p2}, LN6/a$b;->d(LN6/a$a;)V

    .line 200
    .line 201
    .line 202
    if-eqz p1, :cond_d

    .line 203
    .line 204
    sget-object p1, LN6/g$a;->Downloaded:LN6/g$a;

    .line 205
    .line 206
    iput-object p1, p0, LN6/a$b;->o:LN6/g$a;

    .line 207
    .line 208
    :cond_d
    if-eqz p3, :cond_e

    .line 209
    .line 210
    iput-boolean v1, p0, LN6/a$b;->p:Z

    .line 211
    .line 212
    sget-object p1, LN6/a$a;->COMPILATION:LN6/a$a;

    .line 213
    .line 214
    invoke-virtual {p0, p1}, LN6/a$b;->b(LN6/a$a;)V

    .line 215
    .line 216
    .line 217
    :cond_e
    return-object p0

    .line 218
    :pswitch_8
    new-instance p0, LN6/i$a;

    .line 219
    .line 220
    invoke-direct {p0}, LN6/i$a;-><init>()V

    .line 221
    .line 222
    .line 223
    if-eqz p1, :cond_f

    .line 224
    .line 225
    sget-object p2, LN6/g$a;->Downloaded:LN6/g$a;

    .line 226
    .line 227
    goto :goto_8

    .line 228
    :cond_f
    sget-object p2, LN6/g$a;->None:LN6/g$a;

    .line 229
    .line 230
    :goto_8
    iput-object p2, p0, LN6/h$a;->c:LN6/g$a;

    .line 231
    .line 232
    if-eqz p1, :cond_10

    .line 233
    .line 234
    iput-boolean v1, p0, LN6/h$a;->f:Z

    .line 235
    .line 236
    :cond_10
    return-object p0

    .line 237
    :pswitch_9
    new-instance p0, LN6/i$a;

    .line 238
    .line 239
    invoke-direct {p0}, LN6/i$a;-><init>()V

    .line 240
    .line 241
    .line 242
    sget-object p2, LN6/i$b;->PERSONALIZED_PLAYLISTS:LN6/i$b;

    .line 243
    .line 244
    invoke-virtual {p0, p2}, LN6/i$a;->b(LN6/i$b;)V

    .line 245
    .line 246
    .line 247
    if-eqz p1, :cond_11

    .line 248
    .line 249
    sget-object p2, LN6/g$a;->Downloaded:LN6/g$a;

    .line 250
    .line 251
    goto :goto_9

    .line 252
    :cond_11
    sget-object p2, LN6/g$a;->None:LN6/g$a;

    .line 253
    .line 254
    :goto_9
    iput-object p2, p0, LN6/h$a;->c:LN6/g$a;

    .line 255
    .line 256
    if-eqz p1, :cond_12

    .line 257
    .line 258
    iput-boolean v1, p0, LN6/h$a;->f:Z

    .line 259
    .line 260
    :cond_12
    return-object p0

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private static populateItemQueryParams(ZZ)LN6/h$a;
    .locals 2

    .line 1
    new-instance v0, LN6/f$a;

    .line 2
    .line 3
    invoke-direct {v0}, LN6/f$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, LN6/g$c;->MediaTypeSong:LN6/g$c;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, LN6/f$a;->c(LN6/g$c;)V

    .line 9
    .line 10
    .line 11
    sget-object v1, LN6/g$c;->MediaTypeMusicVideo:LN6/g$c;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, LN6/f$a;->b(LN6/g$c;)V

    .line 14
    .line 15
    .line 16
    if-nez p1, :cond_0

    .line 17
    .line 18
    sget-object p1, LN6/g$c;->MediaTypeMovie:LN6/g$c;

    .line 19
    .line 20
    invoke-virtual {v0, p1}, LN6/f$a;->b(LN6/g$c;)V

    .line 21
    .line 22
    .line 23
    sget-object p1, LN6/g$c;->MediaTypeTVShow:LN6/g$c;

    .line 24
    .line 25
    invoke-virtual {v0, p1}, LN6/f$a;->b(LN6/g$c;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    if-eqz p0, :cond_1

    .line 29
    .line 30
    sget-object p0, LN6/g$a;->Downloaded:LN6/g$a;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    sget-object p0, LN6/g$a;->None:LN6/g$a;

    .line 34
    .line 35
    :goto_0
    iput-object p0, v0, LN6/h$a;->c:LN6/g$a;

    .line 36
    .line 37
    return-object v0
.end method

.method private setInLibraryItemsOnlyFilterParam(LN6/h$a;)V
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/library/model/LibraryQueryHelper;->isInLibraryItemsOnly:Z

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    iput-boolean p0, p1, LN6/h$a;->f:Z

    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method private setOfflineFilterParamForAlbumQuery(LN6/a$b;)V
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/library/model/LibraryQueryHelper;->isDownloadedMusicMode:Z

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    sget-object p0, LN6/g$a;->Downloaded:LN6/g$a;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    sget-object p0, LN6/g$a;->None:LN6/g$a;

    .line 9
    .line 10
    :goto_0
    iput-object p0, p1, LN6/a$b;->o:LN6/g$a;

    .line 11
    .line 12
    return-void
.end method

.method private shouldQueryFavoritesOnly(Lcom/apple/android/music/library/model/LibrarySections;Z)Z
    .locals 3

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/model/LibraryQueryHelper;->currentLibraryState:Lcom/apple/android/music/library/model/LibraryState;

    .line 2
    .line 3
    sget-object v0, Lcom/apple/android/music/library/model/LibraryState;->ADD_MUSIC_TO_PLAYLIST:Lcom/apple/android/music/library/model/LibraryState;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-ne p0, v0, :cond_0

    .line 8
    .line 9
    move p0, v2

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move p0, v1

    .line 12
    :goto_0
    if-eqz p2, :cond_1

    .line 13
    .line 14
    if-nez p0, :cond_1

    .line 15
    .line 16
    move v1, v2

    .line 17
    :cond_1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    return v1
.end method

.method private skipVideoForStoreFront(ZLcom/apple/android/music/library/model/LibrarySections;Ljava/lang/Boolean;)Z
    .locals 0

    .line 1
    if-nez p1, :cond_1

    .line 2
    .line 3
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    if-eqz p0, :cond_1

    .line 8
    .line 9
    sget-object p0, Lcom/apple/android/music/library/model/LibrarySections;->MUSICVIDEOS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 10
    .line 11
    if-eq p2, p0, :cond_0

    .line 12
    .line 13
    sget-object p0, Lcom/apple/android/music/library/model/LibrarySections;->SHOWS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 14
    .line 15
    if-ne p2, p0, :cond_1

    .line 16
    .line 17
    :cond_0
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_1
    const/4 p0, 0x0

    .line 20
    return p0
.end method


# virtual methods
.method public getAllDownloadedArtists()Lzh/m;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LN6/b$a;

    .line 2
    .line 3
    invoke-direct {v0}, LN6/b$a;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->setOfflineFilterParam(LN6/h$a;)V

    .line 7
    .line 8
    .line 9
    invoke-direct {p0, v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->setInLibraryItemsOnlyFilterParam(LN6/h$a;)V

    .line 10
    .line 11
    .line 12
    sget-object p0, LN6/g$c;->MediaTypeMusicVideo:LN6/g$c;

    .line 13
    .line 14
    iget v1, v0, LN6/b$a;->m:I

    .line 15
    .line 16
    invoke-virtual {p0}, LN6/g$c;->a()I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    or-int/2addr p0, v1

    .line 21
    iput p0, v0, LN6/b$a;->m:I

    .line 22
    .line 23
    sget-object p0, Lcom/apple/android/music/library/model/LibrarySections;->ARTISTS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 24
    .line 25
    invoke-static {p0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibrarySectionSortDescriptor(Lcom/apple/android/music/library/model/LibrarySections;)LN6/l;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    iput-object p0, v0, LN6/h$a;->a:LN6/l;

    .line 30
    .line 31
    const/4 p0, 0x0

    .line 32
    iput-boolean p0, v0, LN6/b$a;->n:Z

    .line 33
    .line 34
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    if-nez p0, :cond_0

    .line 39
    .line 40
    const-string p0, "MediaLibrary instance null"

    .line 41
    .line 42
    invoke-static {p0}, LA6/m;->a(Ljava/lang/String;)LMh/h;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    return-object p0

    .line 47
    :cond_0
    new-instance v1, LN6/b;

    .line 48
    .line 49
    invoke-direct {v1, v0}, LN6/b;-><init>(LN6/b$a;)V

    .line 50
    .line 51
    .line 52
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 53
    .line 54
    invoke-virtual {p0, v1}, Lcom/apple/android/medialibrary/library/a;->h(LN6/g;)Lzh/m;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    return-object p0
.end method

.method public getAllDownloadedAssets()Lzh/m;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p0, LN6/f$a;

    .line 2
    .line 3
    invoke-direct {p0}, LN6/f$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v0, LN6/g$c;->MediaTypeSong:LN6/g$c;

    .line 7
    .line 8
    invoke-virtual {p0, v0}, LN6/f$a;->c(LN6/g$c;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, LN6/g$c;->MediaTypeMusicVideo:LN6/g$c;

    .line 12
    .line 13
    invoke-virtual {p0, v0}, LN6/f$a;->b(LN6/g$c;)V

    .line 14
    .line 15
    .line 16
    sget-object v0, LN6/g$c;->MediaTypeMovie:LN6/g$c;

    .line 17
    .line 18
    invoke-virtual {p0, v0}, LN6/f$a;->b(LN6/g$c;)V

    .line 19
    .line 20
    .line 21
    sget-object v0, LN6/g$c;->MediaTypeTVShow:LN6/g$c;

    .line 22
    .line 23
    invoke-virtual {p0, v0}, LN6/f$a;->b(LN6/g$c;)V

    .line 24
    .line 25
    .line 26
    const/4 v0, 0x0

    .line 27
    iput-boolean v0, p0, LN6/h$a;->f:Z

    .line 28
    .line 29
    sget-object v0, LN6/g$a;->Downloaded:LN6/g$a;

    .line 30
    .line 31
    iput-object v0, p0, LN6/h$a;->c:LN6/g$a;

    .line 32
    .line 33
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    if-nez v0, :cond_0

    .line 38
    .line 39
    const-string p0, "MediaLibrary instance null"

    .line 40
    .line 41
    invoke-static {p0}, LA6/m;->a(Ljava/lang/String;)LMh/h;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    return-object p0

    .line 46
    :cond_0
    new-instance v1, LN6/f;

    .line 47
    .line 48
    invoke-direct {v1, p0}, LN6/f;-><init>(LN6/f$a;)V

    .line 49
    .line 50
    .line 51
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Lcom/apple/android/medialibrary/library/a;->g(LN6/g;)Lzh/m;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    return-object p0
.end method

.method public getAllDownloadedEpisodes()Lzh/m;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LN6/f$a;

    .line 2
    .line 3
    invoke-direct {v0}, LN6/f$a;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->setOfflineFilterParam(LN6/h$a;)V

    .line 7
    .line 8
    .line 9
    invoke-direct {p0, v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->setInLibraryItemsOnlyFilterParam(LN6/h$a;)V

    .line 10
    .line 11
    .line 12
    sget-object p0, LN6/g$c;->MediaTypeTVShow:LN6/g$c;

    .line 13
    .line 14
    invoke-virtual {v0, p0}, LN6/f$a;->c(LN6/g$c;)V

    .line 15
    .line 16
    .line 17
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    if-nez p0, :cond_0

    .line 22
    .line 23
    const-string p0, "MediaLibrary instance null"

    .line 24
    .line 25
    invoke-static {p0}, LA6/m;->a(Ljava/lang/String;)LMh/h;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0

    .line 30
    :cond_0
    new-instance v1, LN6/f;

    .line 31
    .line 32
    invoke-direct {v1, v0}, LN6/f;-><init>(LN6/f$a;)V

    .line 33
    .line 34
    .line 35
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 36
    .line 37
    invoke-virtual {p0, v1}, Lcom/apple/android/medialibrary/library/a;->g(LN6/g;)Lzh/m;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0
.end method

.method public getAllDownloadedMovies()Lzh/m;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LN6/f$a;

    .line 2
    .line 3
    invoke-direct {v0}, LN6/f$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, LN6/g$c;->MediaTypeMovie:LN6/g$c;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, LN6/f$a;->c(LN6/g$c;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->setOfflineFilterParam(LN6/h$a;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {p0, v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->setInLibraryItemsOnlyFilterParam(LN6/h$a;)V

    .line 15
    .line 16
    .line 17
    new-instance p0, LN6/f;

    .line 18
    .line 19
    invoke-direct {p0, v0}, LN6/f;-><init>(LN6/f$a;)V

    .line 20
    .line 21
    .line 22
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-nez v0, :cond_0

    .line 27
    .line 28
    const-string p0, "MediaLibrary instance null"

    .line 29
    .line 30
    invoke-static {p0}, LA6/m;->a(Ljava/lang/String;)LMh/h;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0

    .line 35
    :cond_0
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 36
    .line 37
    invoke-virtual {v0, p0}, Lcom/apple/android/medialibrary/library/a;->g(LN6/g;)Lzh/m;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0
.end method

.method public getAllDownloadedSongsFileSize()Lzh/m;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lzh/m<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LN6/f$a;

    .line 2
    .line 3
    invoke-direct {v0}, LN6/f$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, LN6/g$c;->MediaTypeMovie:LN6/g$c;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, LN6/f$a;->b(LN6/g$c;)V

    .line 9
    .line 10
    .line 11
    sget-object v1, LN6/g$c;->MediaTypeTVShow:LN6/g$c;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, LN6/f$a;->b(LN6/g$c;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->setOfflineFilterParam(LN6/h$a;)V

    .line 17
    .line 18
    .line 19
    invoke-direct {p0, v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->setInLibraryItemsOnlyFilterParam(LN6/h$a;)V

    .line 20
    .line 21
    .line 22
    new-instance p0, LN6/f;

    .line 23
    .line 24
    invoke-direct {p0, v0}, LN6/f;-><init>(LN6/f$a;)V

    .line 25
    .line 26
    .line 27
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    const-string p0, "MediaLibrary instance null"

    .line 34
    .line 35
    invoke-static {p0}, LA6/m;->a(Ljava/lang/String;)LMh/h;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    return-object p0

    .line 40
    :cond_0
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 41
    .line 42
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-eqz v1, :cond_1

    .line 47
    .line 48
    iget-object v1, v0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 49
    .line 50
    new-instance v2, LF6/l;

    .line 51
    .line 52
    iget-object v3, v0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 53
    .line 54
    iget-object v3, v3, LE5/b;->a:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v3, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 57
    .line 58
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    const-string v4, "l"

    .line 63
    .line 64
    invoke-direct {v2, v3, v4, v0}, LF6/n;-><init>(ILjava/lang/String;LG6/g;)V

    .line 65
    .line 66
    .line 67
    iput-object v1, v2, LF6/l;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 68
    .line 69
    iput-object p0, v2, LF6/l;->f:LN6/f;

    .line 70
    .line 71
    sget-object p0, LF6/n;->e:Ljava/util/concurrent/ExecutorService;

    .line 72
    .line 73
    sget-object v1, LWh/a;->a:LOh/o;

    .line 74
    .line 75
    new-instance v1, LOh/d;

    .line 76
    .line 77
    invoke-direct {v1, p0}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v2, v1}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    new-instance v1, LG6/i;

    .line 85
    .line 86
    iget-object v0, v0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 87
    .line 88
    invoke-direct {v1, v2, v0}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 89
    .line 90
    .line 91
    new-instance v3, LMh/f;

    .line 92
    .line 93
    invoke-direct {v3, p0, v1}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 94
    .line 95
    .line 96
    new-instance p0, LG6/h;

    .line 97
    .line 98
    invoke-direct {p0, v2, v0}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 99
    .line 100
    .line 101
    new-instance v1, LMh/d;

    .line 102
    .line 103
    invoke-direct {v1, v3, p0}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 104
    .line 105
    .line 106
    new-instance p0, LG6/j;

    .line 107
    .line 108
    invoke-direct {p0, v2, v0}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 109
    .line 110
    .line 111
    new-instance v0, LMh/g;

    .line 112
    .line 113
    invoke-direct {v0, v1, p0}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 114
    .line 115
    .line 116
    return-object v0

    .line 117
    :cond_1
    new-instance p0, LA6/b;

    .line 118
    .line 119
    new-instance v1, Ljava/lang/StringBuilder;

    .line 120
    .line 121
    const-string v2, "getTotalDownloadedSpace error, state = "

    .line 122
    .line 123
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    iget-object v0, v0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 127
    .line 128
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    invoke-direct {p0, v0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    invoke-static {p0}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 139
    .line 140
    .line 141
    move-result-object p0

    .line 142
    return-object p0
.end method

.method public getArtistAlbums(J)Lzh/m;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x6

    .line 2
    invoke-static {v0, p1, p2}, LF9/o;->h(IJ)LM6/d;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    if-nez p2, :cond_0

    .line 11
    .line 12
    const-string p0, "MediaLibrary instance null"

    .line 13
    .line 14
    invoke-static {p0}, LA6/m;->a(Ljava/lang/String;)LMh/h;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0

    .line 19
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getArtistAlbumsParams()LN6/g;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    check-cast p2, Lcom/apple/android/medialibrary/library/a;

    .line 24
    .line 25
    invoke-virtual {p2, p1, p0}, Lcom/apple/android/medialibrary/library/a;->t(LM6/d;LN6/g;)Lzh/m;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0
.end method

.method public getArtistAlbumsParams()LN6/g;
    .locals 3

    .line 1
    new-instance v0, LN6/a$b;

    .line 2
    .line 3
    invoke-direct {v0}, LN6/a$b;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, LN6/g$c;->MediaTypeSong:LN6/g$c;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, LN6/a$b;->e(LN6/g$c;)V

    .line 9
    .line 10
    .line 11
    sget-object v1, LN6/a$a;->ALBUM:LN6/a$a;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, LN6/a$b;->d(LN6/a$a;)V

    .line 14
    .line 15
    .line 16
    sget-object v1, LN6/a$a;->COMPILATION:LN6/a$a;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, LN6/a$b;->b(LN6/a$a;)V

    .line 19
    .line 20
    .line 21
    sget-object v1, Lcom/apple/android/music/library/model/LibrarySections;->ARTISTS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 22
    .line 23
    invoke-static {v1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibrarySectionSortDescriptor(Lcom/apple/android/music/library/model/LibrarySections;)LN6/l;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    iput-object v2, v0, LN6/h$a;->a:LN6/l;

    .line 28
    .line 29
    invoke-static {v1}, Lja/Y;->n(Lcom/apple/android/music/library/model/LibrarySections;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    iput-boolean v1, v0, LN6/h$a;->j:Z

    .line 34
    .line 35
    invoke-direct {p0, v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->setOfflineFilterParamForAlbumQuery(LN6/a$b;)V

    .line 36
    .line 37
    .line 38
    invoke-direct {p0, v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->setInLibraryItemsOnlyFilterParam(LN6/h$a;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, LN6/a$b;->a()LN6/g;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    return-object p0
.end method

.method public getComposerAlbums(J)Lzh/m;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeComposer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 2
    .line 3
    sget-object v1, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 4
    .line 5
    new-instance v2, LM6/d;

    .line 6
    .line 7
    invoke-direct {v2, v0, v1, p1, p2}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    const-string p0, "MediaLibrary instance null"

    .line 17
    .line 18
    invoke-static {p0}, LA6/m;->a(Ljava/lang/String;)LMh/h;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getComposerAlbumsParams()LN6/g;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 28
    .line 29
    invoke-virtual {p1, v2, p0}, Lcom/apple/android/medialibrary/library/a;->H(LM6/d;LN6/g;)Lzh/m;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method

.method public getComposerAlbumsParams()LN6/g;
    .locals 3

    .line 1
    new-instance v0, LN6/a$b;

    .line 2
    .line 3
    invoke-direct {v0}, LN6/a$b;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, LN6/l$a;->NONE:LN6/l$a;

    .line 7
    .line 8
    invoke-static {v1}, LN6/l;->a(LN6/l$a;)LN6/l;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    iput-object v1, v0, LN6/h$a;->a:LN6/l;

    .line 13
    .line 14
    invoke-direct {p0, v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->setOfflineFilterParamForAlbumQuery(LN6/a$b;)V

    .line 15
    .line 16
    .line 17
    sget-object p0, LN6/a$a;->COMPILATION:LN6/a$a;

    .line 18
    .line 19
    invoke-virtual {v0, p0}, LN6/a$b;->b(LN6/a$a;)V

    .line 20
    .line 21
    .line 22
    sget-object v1, Lcom/apple/android/music/library/model/LibrarySections;->COMPOSERS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 23
    .line 24
    invoke-static {v1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibrarySectionSortDescriptor(Lcom/apple/android/music/library/model/LibrarySections;)LN6/l;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    iput-object v2, v0, LN6/h$a;->a:LN6/l;

    .line 29
    .line 30
    invoke-static {v1}, Lja/Y;->n(Lcom/apple/android/music/library/model/LibrarySections;)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    iput-boolean v1, v0, LN6/h$a;->j:Z

    .line 35
    .line 36
    sget-object v1, LN6/a$a;->ALBUM:LN6/a$a;

    .line 37
    .line 38
    invoke-virtual {v0, v1}, LN6/a$b;->d(LN6/a$a;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, p0}, LN6/a$b;->b(LN6/a$a;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0}, LN6/a$b;->a()LN6/g;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0
.end method

.method public getDownloadedSongsForAlbum(J)Lzh/m;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LN6/f$a;

    .line 2
    .line 3
    invoke-direct {v0}, LN6/f$a;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->setOfflineFilterParam(LN6/h$a;)V

    .line 7
    .line 8
    .line 9
    invoke-direct {p0, v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->setInLibraryItemsOnlyFilterParam(LN6/h$a;)V

    .line 10
    .line 11
    .line 12
    sget-object p0, LN6/g$c;->MediaTypeSong:LN6/g$c;

    .line 13
    .line 14
    invoke-virtual {v0, p0}, LN6/f$a;->c(LN6/g$c;)V

    .line 15
    .line 16
    .line 17
    sget-object p0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeAlbum:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 18
    .line 19
    sget-object v1, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 20
    .line 21
    new-instance v2, LM6/d;

    .line 22
    .line 23
    invoke-direct {v2, p0, v1, p1, p2}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 24
    .line 25
    .line 26
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    if-nez p0, :cond_0

    .line 31
    .line 32
    const-string p0, "MediaLibrary instance null"

    .line 33
    .line 34
    invoke-static {p0}, LA6/m;->a(Ljava/lang/String;)LMh/h;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0

    .line 39
    :cond_0
    new-instance p1, LN6/f;

    .line 40
    .line 41
    invoke-direct {p1, v0}, LN6/f;-><init>(LN6/f$a;)V

    .line 42
    .line 43
    .line 44
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 45
    .line 46
    invoke-virtual {p0, v2, p1}, Lcom/apple/android/medialibrary/library/a;->d(LM6/d;LN6/g;)Lzh/m;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0
.end method

.method public getGenreAlbums(J)Lzh/m;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeGenre:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 2
    .line 3
    sget-object v1, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 4
    .line 5
    new-instance v2, LM6/d;

    .line 6
    .line 7
    invoke-direct {v2, v0, v1, p1, p2}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    const-string p0, "MediaLibrary instance null"

    .line 17
    .line 18
    invoke-static {p0}, LA6/m;->a(Ljava/lang/String;)LMh/h;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getGenreAlbumsParams()LN6/g;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 28
    .line 29
    invoke-virtual {p1, v2, p0}, Lcom/apple/android/medialibrary/library/a;->M(LM6/d;LN6/g;)Lzh/m;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method

.method public getGenreAlbumsParams()LN6/g;
    .locals 2

    .line 1
    new-instance v0, LN6/a$b;

    .line 2
    .line 3
    invoke-direct {v0}, LN6/a$b;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, LN6/l$a;->NONE:LN6/l$a;

    .line 7
    .line 8
    invoke-static {v1}, LN6/l;->a(LN6/l$a;)LN6/l;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    iput-object v1, v0, LN6/h$a;->a:LN6/l;

    .line 13
    .line 14
    invoke-direct {p0, v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->setOfflineFilterParamForAlbumQuery(LN6/a$b;)V

    .line 15
    .line 16
    .line 17
    sget-object p0, Lcom/apple/android/music/library/model/LibrarySections;->GENRES:Lcom/apple/android/music/library/model/LibrarySections;

    .line 18
    .line 19
    invoke-static {p0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibrarySectionSortDescriptor(Lcom/apple/android/music/library/model/LibrarySections;)LN6/l;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    iput-object v1, v0, LN6/h$a;->a:LN6/l;

    .line 24
    .line 25
    invoke-static {p0}, Lja/Y;->n(Lcom/apple/android/music/library/model/LibrarySections;)Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    iput-boolean p0, v0, LN6/h$a;->j:Z

    .line 30
    .line 31
    const/4 p0, 0x0

    .line 32
    iput-boolean p0, v0, LN6/a$b;->p:Z

    .line 33
    .line 34
    sget-object p0, LN6/a$a;->COMPILATION:LN6/a$a;

    .line 35
    .line 36
    invoke-virtual {v0, p0}, LN6/a$b;->b(LN6/a$a;)V

    .line 37
    .line 38
    .line 39
    sget-object p0, LN6/g$c;->MediaTypeMovie:LN6/g$c;

    .line 40
    .line 41
    invoke-virtual {v0, p0}, LN6/a$b;->c(LN6/g$c;)V

    .line 42
    .line 43
    .line 44
    sget-object p0, LN6/g$c;->MediaTypeMusicVideo:LN6/g$c;

    .line 45
    .line 46
    invoke-virtual {v0, p0}, LN6/a$b;->c(LN6/g$c;)V

    .line 47
    .line 48
    .line 49
    sget-object p0, LN6/g$c;->MediaTypeTVShow:LN6/g$c;

    .line 50
    .line 51
    invoke-virtual {v0, p0}, LN6/a$b;->c(LN6/g$c;)V

    .line 52
    .line 53
    .line 54
    sget-object p0, LN6/g$c;->MediaTypeSong:LN6/g$c;

    .line 55
    .line 56
    invoke-virtual {v0, p0}, LN6/a$b;->c(LN6/g$c;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0}, LN6/a$b;->a()LN6/g;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    return-object p0
.end method

.method public getLibraryAlbums()Lzh/m;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string p0, "MediaLibrary instance null"

    .line 8
    .line 9
    invoke-static {p0}, LA6/m;->a(Ljava/lang/String;)LMh/h;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryAlbumsParams()LN6/g;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 19
    .line 20
    invoke-virtual {v0, p0}, Lcom/apple/android/medialibrary/library/a;->v(LN6/g;)Lzh/m;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public getLibraryAlbumsParams()LN6/g;
    .locals 3

    .line 1
    new-instance v0, LN6/a$b;

    .line 2
    .line 3
    invoke-direct {v0}, LN6/a$b;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, LN6/a$a;->ALBUM:LN6/a$a;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, LN6/a$b;->d(LN6/a$a;)V

    .line 9
    .line 10
    .line 11
    sget-object v1, LN6/a$a;->COMPILATION:LN6/a$a;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, LN6/a$b;->b(LN6/a$a;)V

    .line 14
    .line 15
    .line 16
    sget-object v1, LN6/g$c;->MediaTypeSong:LN6/g$c;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, LN6/a$b;->e(LN6/g$c;)V

    .line 19
    .line 20
    .line 21
    sget-object v1, LN6/g$c;->MediaTypeMusicVideo:LN6/g$c;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, LN6/a$b;->c(LN6/g$c;)V

    .line 24
    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    iput-boolean v1, v0, LN6/a$b;->p:Z

    .line 28
    .line 29
    invoke-direct {p0, v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->setOfflineFilterParamForAlbumQuery(LN6/a$b;)V

    .line 30
    .line 31
    .line 32
    invoke-direct {p0, v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->setInLibraryItemsOnlyFilterParam(LN6/h$a;)V

    .line 33
    .line 34
    .line 35
    sget-object v1, Lcom/apple/android/music/library/model/LibrarySections;->ALBUMS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 36
    .line 37
    invoke-static {v1}, Lja/Y;->e(Lcom/apple/android/music/library/model/LibrarySections;)Z

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    invoke-direct {p0, v1, v2}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->shouldQueryFavoritesOnly(Lcom/apple/android/music/library/model/LibrarySections;Z)Z

    .line 42
    .line 43
    .line 44
    move-result p0

    .line 45
    iput-boolean p0, v0, LN6/h$a;->j:Z

    .line 46
    .line 47
    invoke-static {v1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibrarySectionSortDescriptor(Lcom/apple/android/music/library/model/LibrarySections;)LN6/l;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    iput-object p0, v0, LN6/h$a;->a:LN6/l;

    .line 52
    .line 53
    invoke-virtual {v0}, LN6/a$b;->a()LN6/g;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    return-object p0
.end method

.method public getLibraryArtists()Lzh/m;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string p0, "MediaLibrary instance null"

    .line 8
    .line 9
    invoke-static {p0}, LA6/m;->a(Ljava/lang/String;)LMh/h;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryArtistsParams()LN6/g;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 19
    .line 20
    invoke-virtual {v0, p0}, Lcom/apple/android/medialibrary/library/a;->h(LN6/g;)Lzh/m;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public getLibraryArtistsParams()LN6/g;
    .locals 3

    .line 1
    new-instance v0, LN6/b$a;

    .line 2
    .line 3
    invoke-direct {v0}, LN6/b$a;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->setOfflineFilterParam(LN6/h$a;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lcom/apple/android/music/library/model/LibrarySections;->ARTISTS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 10
    .line 11
    invoke-static {v1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibrarySectionSortDescriptor(Lcom/apple/android/music/library/model/LibrarySections;)LN6/l;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    iput-object v2, v0, LN6/h$a;->a:LN6/l;

    .line 16
    .line 17
    invoke-static {v1}, Lja/Y;->e(Lcom/apple/android/music/library/model/LibrarySections;)Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    invoke-direct {p0, v1, v2}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->shouldQueryFavoritesOnly(Lcom/apple/android/music/library/model/LibrarySections;Z)Z

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    iput-boolean p0, v0, LN6/h$a;->j:Z

    .line 26
    .line 27
    sget-object p0, LN6/g$c;->MediaTypeMusicVideo:LN6/g$c;

    .line 28
    .line 29
    iget v1, v0, LN6/b$a;->m:I

    .line 30
    .line 31
    invoke-virtual {p0}, LN6/g$c;->a()I

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    or-int/2addr p0, v1

    .line 36
    iput p0, v0, LN6/b$a;->m:I

    .line 37
    .line 38
    const/4 p0, 0x0

    .line 39
    iput-boolean p0, v0, LN6/b$a;->n:Z

    .line 40
    .line 41
    new-instance p0, LN6/b;

    .line 42
    .line 43
    invoke-direct {p0, v0}, LN6/b;-><init>(LN6/b$a;)V

    .line 44
    .line 45
    .line 46
    return-object p0
.end method

.method public getLibraryCompilations()Lzh/m;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string p0, "MediaLibrary instance null"

    .line 8
    .line 9
    invoke-static {p0}, LA6/m;->a(Ljava/lang/String;)LMh/h;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryCompilationsParams()LN6/g;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 19
    .line 20
    invoke-virtual {v0, p0}, Lcom/apple/android/medialibrary/library/a;->v(LN6/g;)Lzh/m;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public getLibraryCompilationsParams()LN6/g;
    .locals 3

    .line 1
    new-instance v0, LN6/a$b;

    .line 2
    .line 3
    invoke-direct {v0}, LN6/a$b;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, LN6/a$a;->COMPILATION:LN6/a$a;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, LN6/a$b;->d(LN6/a$a;)V

    .line 9
    .line 10
    .line 11
    sget-object v1, LN6/g$c;->MediaTypeMusicVideo:LN6/g$c;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, LN6/a$b;->e(LN6/g$c;)V

    .line 14
    .line 15
    .line 16
    sget-object v1, LN6/g$c;->MediaTypeSong:LN6/g$c;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, LN6/a$b;->c(LN6/g$c;)V

    .line 19
    .line 20
    .line 21
    sget-object v1, Lcom/apple/android/music/library/model/LibrarySections;->COMPILATIONS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 22
    .line 23
    invoke-static {v1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibrarySectionSortDescriptor(Lcom/apple/android/music/library/model/LibrarySections;)LN6/l;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    iput-object v2, v0, LN6/h$a;->a:LN6/l;

    .line 28
    .line 29
    invoke-static {v1}, Lja/Y;->e(Lcom/apple/android/music/library/model/LibrarySections;)Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    invoke-direct {p0, v1, v2}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->shouldQueryFavoritesOnly(Lcom/apple/android/music/library/model/LibrarySections;Z)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    iput-boolean v1, v0, LN6/h$a;->j:Z

    .line 38
    .line 39
    invoke-direct {p0, v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->setOfflineFilterParamForAlbumQuery(LN6/a$b;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0}, LN6/a$b;->a()LN6/g;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    return-object p0
.end method

.method public getLibraryComposers()Lzh/m;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string p0, "MediaLibrary instance null"

    .line 8
    .line 9
    invoke-static {p0}, LA6/m;->a(Ljava/lang/String;)LMh/h;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryComposersParams()LN6/g;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 19
    .line 20
    invoke-virtual {v0, p0}, Lcom/apple/android/medialibrary/library/a;->L(LN6/g;)Lzh/m;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public getLibraryComposersParams()LN6/g;
    .locals 1

    .line 1
    new-instance v0, LN6/c$a;

    .line 2
    .line 3
    invoke-direct {v0}, LN6/h$a;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->setOfflineFilterParam(LN6/h$a;)V

    .line 7
    .line 8
    .line 9
    sget-object p0, Lcom/apple/android/music/library/model/LibrarySections;->COMPOSERS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 10
    .line 11
    invoke-static {p0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibrarySectionSortDescriptor(Lcom/apple/android/music/library/model/LibrarySections;)LN6/l;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    iput-object p0, v0, LN6/h$a;->a:LN6/l;

    .line 16
    .line 17
    invoke-virtual {v0}, LN6/c$a;->a()LN6/g;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public getLibraryGenres()Lzh/m;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string p0, "MediaLibrary instance null"

    .line 8
    .line 9
    invoke-static {p0}, LA6/m;->a(Ljava/lang/String;)LMh/h;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryGenresParams()LN6/g;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 19
    .line 20
    invoke-virtual {v0, p0}, Lcom/apple/android/medialibrary/library/a;->O(LN6/g;)Lzh/m;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public getLibraryGenresParams()LN6/g;
    .locals 1

    .line 1
    new-instance v0, LN6/e$a;

    .line 2
    .line 3
    invoke-direct {v0}, LN6/h$a;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->setOfflineFilterParam(LN6/h$a;)V

    .line 7
    .line 8
    .line 9
    sget-object p0, Lcom/apple/android/music/library/model/LibrarySections;->GENRES:Lcom/apple/android/music/library/model/LibrarySections;

    .line 10
    .line 11
    invoke-static {p0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibrarySectionSortDescriptor(Lcom/apple/android/music/library/model/LibrarySections;)LN6/l;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    iput-object p0, v0, LN6/h$a;->a:LN6/l;

    .line 16
    .line 17
    invoke-virtual {v0}, LN6/e$a;->a()LN6/g;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public getLibraryMadeForYou(JLN6/i$b;)Lzh/m;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "LN6/i$b;",
            ")",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string p0, "MediaLibrary instance null"

    .line 8
    .line 9
    invoke-static {p0}, LA6/m;->a(Ljava/lang/String;)LMh/h;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryMadeForYouParams(JLN6/i$b;)LN6/g;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 19
    .line 20
    invoke-virtual {v0, p0}, Lcom/apple/android/medialibrary/library/a;->R(LN6/g;)Lzh/m;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public getLibraryMadeForYouParams(JLN6/i$b;)LN6/g;
    .locals 0

    .line 1
    new-instance p1, LN6/i$a;

    .line 2
    .line 3
    invoke-direct {p1}, LN6/i$a;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->setOfflineFilterParam(LN6/h$a;)V

    .line 7
    .line 8
    .line 9
    const/4 p2, 0x1

    .line 10
    iput-boolean p2, p1, LN6/h$a;->f:Z

    .line 11
    .line 12
    iput-boolean p2, p1, LN6/i$a;->p:Z

    .line 13
    .line 14
    sget-object p2, LN6/i$b;->PERSONALIZED_PLAYLISTS:LN6/i$b;

    .line 15
    .line 16
    invoke-virtual {p1, p2}, LN6/i$a;->b(LN6/i$b;)V

    .line 17
    .line 18
    .line 19
    sget-object p2, Lcom/apple/android/music/library/model/LibrarySections;->MADEFORYOU:Lcom/apple/android/music/library/model/LibrarySections;

    .line 20
    .line 21
    invoke-static {p2}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibrarySectionSortDescriptor(Lcom/apple/android/music/library/model/LibrarySections;)LN6/l;

    .line 22
    .line 23
    .line 24
    move-result-object p3

    .line 25
    iput-object p3, p1, LN6/h$a;->a:LN6/l;

    .line 26
    .line 27
    invoke-static {p2}, Lja/Y;->e(Lcom/apple/android/music/library/model/LibrarySections;)Z

    .line 28
    .line 29
    .line 30
    move-result p3

    .line 31
    invoke-direct {p0, p2, p3}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->shouldQueryFavoritesOnly(Lcom/apple/android/music/library/model/LibrarySections;Z)Z

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    iput-boolean p0, p1, LN6/h$a;->j:Z

    .line 36
    .line 37
    invoke-virtual {p1}, LN6/i$a;->a()LN6/g;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0
.end method

.method public getLibraryMovies()Lzh/m;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LN6/f$a;

    .line 2
    .line 3
    invoke-direct {v0}, LN6/f$a;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->addLibraryMovieRatingsParams(LN6/h$a;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, LN6/g$c;->MediaTypeMovie:LN6/g$c;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, LN6/f$a;->c(LN6/g$c;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->setOfflineFilterParam(LN6/h$a;)V

    .line 15
    .line 16
    .line 17
    sget-object p0, Lcom/apple/android/music/library/model/LibrarySections;->SHOWS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 18
    .line 19
    invoke-static {p0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibrarySectionSortDescriptor(Lcom/apple/android/music/library/model/LibrarySections;)LN6/l;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    iput-object p0, v0, LN6/h$a;->a:LN6/l;

    .line 24
    .line 25
    new-instance p0, LN6/f;

    .line 26
    .line 27
    invoke-direct {p0, v0}, LN6/f;-><init>(LN6/f$a;)V

    .line 28
    .line 29
    .line 30
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    if-nez v0, :cond_0

    .line 35
    .line 36
    const-string p0, "MediaLibrary instance null"

    .line 37
    .line 38
    invoke-static {p0}, LA6/m;->a(Ljava/lang/String;)LMh/h;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0

    .line 43
    :cond_0
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 44
    .line 45
    invoke-virtual {v0, p0}, Lcom/apple/android/medialibrary/library/a;->g(LN6/g;)Lzh/m;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    return-object p0
.end method

.method public getLibraryMusicVideos()Lzh/m;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string p0, "MediaLibrary instance null"

    .line 8
    .line 9
    invoke-static {p0}, LA6/m;->a(Ljava/lang/String;)LMh/h;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryMusicVideosParams()LN6/g;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 19
    .line 20
    invoke-virtual {v0, p0}, Lcom/apple/android/medialibrary/library/a;->g(LN6/g;)Lzh/m;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public getLibraryMusicVideosParams()LN6/g;
    .locals 3

    .line 1
    new-instance v0, LN6/f$a;

    .line 2
    .line 3
    invoke-direct {v0}, LN6/f$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, LN6/g$c;->MediaTypeMusicVideo:LN6/g$c;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, LN6/f$a;->c(LN6/g$c;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->setOfflineFilterParam(LN6/h$a;)V

    .line 12
    .line 13
    .line 14
    sget-object v1, Lcom/apple/android/music/library/model/LibrarySections;->MUSICVIDEOS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 15
    .line 16
    invoke-static {v1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibrarySectionSortDescriptor(Lcom/apple/android/music/library/model/LibrarySections;)LN6/l;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    iput-object v2, v0, LN6/h$a;->a:LN6/l;

    .line 21
    .line 22
    invoke-static {v1}, Lja/Y;->e(Lcom/apple/android/music/library/model/LibrarySections;)Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    invoke-direct {p0, v1, v2}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->shouldQueryFavoritesOnly(Lcom/apple/android/music/library/model/LibrarySections;Z)Z

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    iput-boolean p0, v0, LN6/h$a;->j:Z

    .line 31
    .line 32
    new-instance p0, LN6/f;

    .line 33
    .line 34
    invoke-direct {p0, v0}, LN6/f;-><init>(LN6/f$a;)V

    .line 35
    .line 36
    .line 37
    return-object p0
.end method

.method public getLibraryNonEmptySectionsSingle(Ljava/util/List;Z)Lzh/m;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/library/model/LibrarySections;",
            ">;Z)",
            "Lzh/m<",
            "Ljava/util/List<",
            "Ljava/lang/Boolean;",
            ">;>;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    sget v2, Lzh/c;->a:I

    .line 7
    .line 8
    if-ltz v1, :cond_3

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    sget-object v1, LIh/f;->b:LIh/f;

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_0
    const/4 v2, 0x0

    .line 16
    if-ne v1, v0, :cond_1

    .line 17
    .line 18
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    new-instance v2, LIh/l;

    .line 23
    .line 24
    invoke-direct {v2, v1}, LIh/l;-><init>(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    move-object v1, v2

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    int-to-long v2, v2

    .line 30
    add-int/lit8 v4, v1, -0x1

    .line 31
    .line 32
    int-to-long v4, v4

    .line 33
    add-long/2addr v2, v4

    .line 34
    const-wide/32 v4, 0x7fffffff

    .line 35
    .line 36
    .line 37
    cmp-long v2, v2, v4

    .line 38
    .line 39
    if-gtz v2, :cond_2

    .line 40
    .line 41
    new-instance v2, LIh/s;

    .line 42
    .line 43
    invoke-direct {v2, v1}, LIh/s;-><init>(I)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :goto_1
    new-instance v2, Lcom/apple/android/music/library/model/LibraryQueryHelper$1;

    .line 48
    .line 49
    invoke-direct {v2, p0, p1, p2}, Lcom/apple/android/music/library/model/LibraryQueryHelper$1;-><init>(Lcom/apple/android/music/library/model/LibraryQueryHelper;Ljava/util/List;Z)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    .line 54
    .line 55
    const-string p0, "maxConcurrency"

    .line 56
    .line 57
    const/16 p1, 0x8

    .line 58
    .line 59
    invoke-static {p1, p0}, Lcom/apple/android/music/library3/librarypin/j;->i(ILjava/lang/String;)V

    .line 60
    .line 61
    .line 62
    const-string p0, "prefetch"

    .line 63
    .line 64
    invoke-static {v0, p0}, Lcom/apple/android/music/library3/librarypin/j;->i(ILjava/lang/String;)V

    .line 65
    .line 66
    .line 67
    new-instance p0, LIh/d;

    .line 68
    .line 69
    sget-object p1, LRh/e;->IMMEDIATE:LRh/e;

    .line 70
    .line 71
    invoke-direct {p0, v1, v2, p1}, LIh/d;-><init>(Lzh/c;LDh/g;LRh/e;)V

    .line 72
    .line 73
    .line 74
    new-instance p1, LIh/w;

    .line 75
    .line 76
    invoke-direct {p1, p0}, LIh/w;-><init>(LIh/d;)V

    .line 77
    .line 78
    .line 79
    return-object p1

    .line 80
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 81
    .line 82
    const-string p1, "Integer overflow"

    .line 83
    .line 84
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    throw p0

    .line 88
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 89
    .line 90
    const-string p1, "count >= 0 required but it was "

    .line 91
    .line 92
    invoke-static {v1, p1}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    throw p0
.end method

.method public getLibraryPins()Lzh/m;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/model/LibraryQueryHelper;->currentLibraryState:Lcom/apple/android/music/library/model/LibraryState;

    invoke-direct {p0, v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryPins(Lcom/apple/android/music/library/model/LibraryState;)Lzh/m;

    move-result-object p0

    return-object p0
.end method

.method public getLibraryPlaylists(JLjava/util/List;)Lzh/m;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/List<",
            "LN6/i$b;",
            ">;)",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 8
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    move-result-object v0

    if-nez v0, :cond_0

    .line 9
    const-string p0, "MediaLibrary instance null"

    .line 10
    invoke-static {p0}, LA6/m;->a(Ljava/lang/String;)LMh/h;

    move-result-object p0

    return-object p0

    :cond_0
    const/4 v1, 0x0

    .line 11
    invoke-virtual {p0, p1, p2, p3, v1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryPlaylistsParams(JLjava/util/List;Z)LN6/g;

    move-result-object p0

    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    invoke-virtual {v0, p0}, Lcom/apple/android/medialibrary/library/a;->R(LN6/g;)Lzh/m;

    move-result-object p0

    return-object p0
.end method

.method public getLibraryPlaylists(JLjava/util/List;Z)Lzh/m;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/List<",
            "LN6/i$b;",
            ">;Z)",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    move-result-object v0

    if-nez v0, :cond_0

    .line 2
    const-string p0, "MediaLibrary instance null"

    .line 3
    invoke-static {p0}, LA6/m;->a(Ljava/lang/String;)LMh/h;

    move-result-object p0

    return-object p0

    .line 4
    :cond_0
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryPlaylistsParams(JLjava/util/List;Z)LN6/g;

    move-result-object p0

    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    invoke-virtual {v0, p0}, Lcom/apple/android/medialibrary/library/a;->R(LN6/g;)Lzh/m;

    move-result-object p0

    return-object p0
.end method

.method public getLibraryPlaylistsParams(JLjava/util/List;)LN6/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/List<",
            "LN6/i$b;",
            ">;)",
            "LN6/g;"
        }
    .end annotation

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, p2, p3, v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryPlaylistsParams(JLjava/util/List;Z)LN6/g;

    move-result-object p0

    return-object p0
.end method

.method public getLibraryPlaylistsParams(JLjava/util/List;Z)LN6/g;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/List<",
            "LN6/i$b;",
            ">;Z)",
            "LN6/g;"
        }
    .end annotation

    .line 2
    new-instance v0, LN6/i$a;

    invoke-direct {v0}, LN6/i$a;-><init>()V

    .line 3
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->setOfflineFilterParam(LN6/h$a;)V

    .line 4
    iget-boolean v1, p0, Lcom/apple/android/music/library/model/LibraryQueryHelper;->isDownloadedMusicMode:Z

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    .line 5
    iput-boolean v2, v0, LN6/h$a;->f:Z

    .line 6
    :cond_0
    iput-wide p1, v0, LN6/i$a;->m:J

    if-eqz p3, :cond_3

    .line 7
    invoke-interface {p3}, Ljava/util/List;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_3

    .line 8
    :goto_0
    invoke-interface {p3}, Ljava/util/List;->size()I

    move-result p1

    if-ge v2, p1, :cond_3

    .line 9
    invoke-interface {p3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LN6/i$b;

    if-eqz p1, :cond_2

    if-nez v2, :cond_1

    .line 10
    invoke-virtual {p1}, LN6/i$b;->a()I

    move-result p1

    iput p1, v0, LN6/i$a;->o:I

    goto :goto_1

    .line 11
    :cond_1
    iget p2, v0, LN6/i$a;->o:I

    invoke-virtual {p1}, LN6/i$b;->a()I

    move-result p1

    or-int/2addr p1, p2

    iput p1, v0, LN6/i$a;->o:I

    :cond_2
    :goto_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 12
    :cond_3
    sget-object p1, Lcom/apple/android/music/library/model/LibrarySections;->PLAYLISTS:Lcom/apple/android/music/library/model/LibrarySections;

    invoke-static {p1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibrarySectionSortDescriptor(Lcom/apple/android/music/library/model/LibrarySections;)LN6/l;

    move-result-object p2

    .line 13
    iput-object p2, v0, LN6/h$a;->a:LN6/l;

    .line 14
    invoke-static {p1}, Lja/Y;->e(Lcom/apple/android/music/library/model/LibrarySections;)Z

    move-result p2

    .line 15
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->shouldQueryFavoritesOnly(Lcom/apple/android/music/library/model/LibrarySections;Z)Z

    move-result p0

    .line 16
    iput-boolean p0, v0, LN6/h$a;->j:Z

    .line 17
    iput-boolean p4, v0, LN6/i$a;->r:Z

    .line 18
    invoke-virtual {v0}, LN6/i$a;->a()LN6/g;

    move-result-object p0

    return-object p0
.end method

.method public getLibraryRecentPlaylists(JI)Lzh/m;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JI)",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LN6/i$a;

    .line 2
    .line 3
    invoke-direct {v0}, LN6/i$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, LN6/l$a;->BY_DATE_MODIFIED:LN6/l$a;

    .line 7
    .line 8
    sget-object v2, LN6/l$b;->DESCENDING_ORDER:LN6/l$b;

    .line 9
    .line 10
    new-instance v3, LN6/l;

    .line 11
    .line 12
    invoke-direct {v3, v1, v2}, LN6/l;-><init>(LN6/l$a;LN6/l$b;)V

    .line 13
    .line 14
    .line 15
    iput-object v3, v0, LN6/h$a;->a:LN6/l;

    .line 16
    .line 17
    sget-object v1, LN6/i$b;->USER_CREATED_PLAYLISTS:LN6/i$b;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, LN6/i$a;->b(LN6/i$b;)V

    .line 20
    .line 21
    .line 22
    sget-object v1, LN6/i$b;->COLLABORATIVE_PLAYLISTS:LN6/i$b;

    .line 23
    .line 24
    iget v2, v0, LN6/i$a;->o:I

    .line 25
    .line 26
    invoke-virtual {v1}, LN6/i$b;->a()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    or-int/2addr v1, v2

    .line 31
    iput v1, v0, LN6/i$a;->o:I

    .line 32
    .line 33
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->setOfflineFilterParam(LN6/h$a;)V

    .line 34
    .line 35
    .line 36
    iget-boolean p0, p0, Lcom/apple/android/music/library/model/LibraryQueryHelper;->isDownloadedMusicMode:Z

    .line 37
    .line 38
    if-eqz p0, :cond_0

    .line 39
    .line 40
    const/4 p0, 0x0

    .line 41
    iput-boolean p0, v0, LN6/h$a;->f:Z

    .line 42
    .line 43
    :cond_0
    iput-wide p1, v0, LN6/i$a;->m:J

    .line 44
    .line 45
    new-instance p0, LN6/j;

    .line 46
    .line 47
    invoke-direct {p0, p3}, LN6/j;-><init>(I)V

    .line 48
    .line 49
    .line 50
    iput-object p0, v0, LN6/h$a;->b:LN6/j;

    .line 51
    .line 52
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    if-nez p0, :cond_1

    .line 57
    .line 58
    const-string p0, "MediaLibrary instance null"

    .line 59
    .line 60
    invoke-static {p0}, LA6/m;->a(Ljava/lang/String;)LMh/h;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    return-object p0

    .line 65
    :cond_1
    invoke-virtual {v0}, LN6/i$a;->a()LN6/g;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 70
    .line 71
    invoke-virtual {p0, p1}, Lcom/apple/android/medialibrary/library/a;->R(LN6/g;)Lzh/m;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    return-object p0
.end method

.method public getLibraryRecentlyAdded(Lcom/apple/android/music/library/model/LibraryState;)Lzh/m;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/library/model/LibraryState;",
            ")",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryRecentlyAddedOrDownloaded(Lcom/apple/android/music/library/model/LibraryState;Z)Lzh/m;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public getLibraryRecentlyDownloaded(Lcom/apple/android/music/library/model/LibraryState;)Lzh/m;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/library/model/LibraryState;",
            ")",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryRecentlyAddedOrDownloaded(Lcom/apple/android/music/library/model/LibraryState;Z)Lzh/m;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public getLibrarySectionsToRemoveIfEmpty(Z)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)",
            "Ljava/util/List<",
            "Lcom/apple/android/music/library/model/LibrarySections;",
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
    invoke-static {}, Lja/Y;->l()Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Landroid/util/Pair;

    .line 27
    .line 28
    iget-object v1, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v1, Ljava/lang/Integer;

    .line 31
    .line 32
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    invoke-static {v1}, Lcom/apple/android/music/library/model/LibrarySections;->getItemAtPosition(I)Lcom/apple/android/music/library/model/LibrarySections;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    sget-object v2, Lcom/apple/android/music/library/model/LibrarySections;->MADEFORYOU:Lcom/apple/android/music/library/model/LibrarySections;

    .line 41
    .line 42
    if-ne v1, v2, :cond_0

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    sget-object v0, Lcom/apple/android/music/library/model/LibrarySections;->MADEFORYOU:Lcom/apple/android/music/library/model/LibrarySections;

    .line 46
    .line 47
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    :goto_0
    if-eqz p1, :cond_2

    .line 51
    .line 52
    sget-object p1, Lcom/apple/android/music/library/model/LibrarySections;->DOWNLOADED:Lcom/apple/android/music/library/model/LibrarySections;

    .line 53
    .line 54
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    return-object p0

    .line 58
    :cond_2
    sget-object p1, Lcom/apple/android/music/library/model/LibrarySections;->SHOWS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 59
    .line 60
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    sget-object p1, Lcom/apple/android/music/library/model/LibrarySections;->MUSICVIDEOS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 64
    .line 65
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    sget-object p1, Lcom/apple/android/music/library/model/LibrarySections;->DOWNLOADED:Lcom/apple/android/music/library/model/LibrarySections;

    .line 69
    .line 70
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    return-object p0
.end method

.method public getLibraryShows()Lzh/m;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LN6/b$a;

    .line 2
    .line 3
    invoke-direct {v0}, LN6/b$a;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->addLibraryShowsRatingsParams(LN6/h$a;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->setOfflineFilterParam(LN6/h$a;)V

    .line 10
    .line 11
    .line 12
    sget-object p0, LN6/g$c;->MediaTypeTVShow:LN6/g$c;

    .line 13
    .line 14
    invoke-virtual {p0}, LN6/g$c;->a()I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    iput p0, v0, LN6/b$a;->m:I

    .line 19
    .line 20
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    if-nez p0, :cond_0

    .line 25
    .line 26
    const-string p0, "MediaLibrary instance null"

    .line 27
    .line 28
    invoke-static {p0}, LA6/m;->a(Ljava/lang/String;)LMh/h;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0

    .line 33
    :cond_0
    new-instance v1, LN6/b;

    .line 34
    .line 35
    invoke-direct {v1, v0}, LN6/b;-><init>(LN6/b$a;)V

    .line 36
    .line 37
    .line 38
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 39
    .line 40
    invoke-virtual {p0, v1}, Lcom/apple/android/medialibrary/library/a;->K(LN6/g;)Lzh/m;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0
.end method

.method public getLibrarySongs()Lzh/m;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string p0, "MediaLibrary instance null"

    .line 8
    .line 9
    invoke-static {p0}, LA6/m;->a(Ljava/lang/String;)LMh/h;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibrarySongsParams()LN6/g;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 19
    .line 20
    invoke-virtual {v0, p0}, Lcom/apple/android/medialibrary/library/a;->g(LN6/g;)Lzh/m;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public getLibrarySongsParams()LN6/g;
    .locals 3

    .line 1
    new-instance v0, LN6/f$a;

    .line 2
    .line 3
    invoke-direct {v0}, LN6/f$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, LN6/g$c;->MediaTypeSong:LN6/g$c;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, LN6/f$a;->c(LN6/g$c;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->setOfflineFilterParam(LN6/h$a;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {p0, v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->setInLibraryItemsOnlyFilterParam(LN6/h$a;)V

    .line 15
    .line 16
    .line 17
    sget-object v1, Lcom/apple/android/music/library/model/LibrarySections;->SONGS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 18
    .line 19
    invoke-static {v1}, Lja/Y;->e(Lcom/apple/android/music/library/model/LibrarySections;)Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    invoke-direct {p0, v1, v2}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->shouldQueryFavoritesOnly(Lcom/apple/android/music/library/model/LibrarySections;Z)Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    iput-boolean p0, v0, LN6/h$a;->j:Z

    .line 28
    .line 29
    invoke-static {v1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibrarySectionSortDescriptor(Lcom/apple/android/music/library/model/LibrarySections;)LN6/l;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    iput-object p0, v0, LN6/h$a;->a:LN6/l;

    .line 34
    .line 35
    new-instance p0, LN6/f;

    .line 36
    .line 37
    invoke-direct {p0, v0}, LN6/f;-><init>(LN6/f$a;)V

    .line 38
    .line 39
    .line 40
    return-object p0
.end method

.method public getMusicVideosForArtist(JZ)Lzh/m;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JZ)",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LN6/f$a;

    .line 2
    .line 3
    invoke-direct {v0}, LN6/f$a;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->setOfflineFilterParam(LN6/h$a;)V

    .line 7
    .line 8
    .line 9
    invoke-direct {p0, v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->setInLibraryItemsOnlyFilterParam(LN6/h$a;)V

    .line 10
    .line 11
    .line 12
    if-eqz p3, :cond_1

    .line 13
    .line 14
    sget-object p0, Lcom/apple/android/music/library/model/LibrarySections;->ARTISTS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 15
    .line 16
    invoke-static {p0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibrarySectionSortDescriptor(Lcom/apple/android/music/library/model/LibrarySections;)LN6/l;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    iget-object p3, p0, LN6/l;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVSortDescriptor;

    .line 21
    .line 22
    invoke-virtual {p3}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVSortDescriptor;->sortType()I

    .line 23
    .line 24
    .line 25
    move-result p3

    .line 26
    invoke-static {p3}, LN6/l$a;->a(I)LN6/l$a;

    .line 27
    .line 28
    .line 29
    move-result-object p3

    .line 30
    sget-object v1, LN6/l$a;->BY_TITLE:LN6/l$a;

    .line 31
    .line 32
    if-ne p3, v1, :cond_0

    .line 33
    .line 34
    sget-object p3, LN6/l$a;->BY_TITLE_ONLY:LN6/l$a;

    .line 35
    .line 36
    iget-object v1, p0, LN6/l;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVSortDescriptor;

    .line 37
    .line 38
    invoke-virtual {p3}, LN6/l$a;->e()I

    .line 39
    .line 40
    .line 41
    move-result p3

    .line 42
    invoke-virtual {v1, p3}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVSortDescriptor;->setSortType(I)V

    .line 43
    .line 44
    .line 45
    :cond_0
    iput-object p0, v0, LN6/h$a;->a:LN6/l;

    .line 46
    .line 47
    :cond_1
    sget-object p0, LN6/g$c;->MediaTypeMusicVideo:LN6/g$c;

    .line 48
    .line 49
    invoke-virtual {v0, p0}, LN6/f$a;->c(LN6/g$c;)V

    .line 50
    .line 51
    .line 52
    sget-object p0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeAlbumArtist:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 53
    .line 54
    sget-object p3, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 55
    .line 56
    new-instance v1, LM6/d;

    .line 57
    .line 58
    invoke-direct {v1, p0, p3, p1, p2}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 59
    .line 60
    .line 61
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    if-nez p0, :cond_2

    .line 66
    .line 67
    const-string p0, "MediaLibrary instance null"

    .line 68
    .line 69
    invoke-static {p0}, LA6/m;->a(Ljava/lang/String;)LMh/h;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    return-object p0

    .line 74
    :cond_2
    new-instance p1, LN6/f;

    .line 75
    .line 76
    invoke-direct {p1, v0}, LN6/f;-><init>(LN6/f$a;)V

    .line 77
    .line 78
    .line 79
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 80
    .line 81
    invoke-virtual {p0, v1, p1}, Lcom/apple/android/medialibrary/library/a;->k(LM6/d;LN6/g;)Lzh/m;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    return-object p0
.end method

.method public getSeasonEpisodes(J)Lzh/m;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeAlbum:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 2
    .line 3
    sget-object v1, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 4
    .line 5
    new-instance v2, LM6/d;

    .line 6
    .line 7
    invoke-direct {v2, v0, v1, p1, p2}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    const-string p0, "MediaLibrary instance null"

    .line 17
    .line 18
    invoke-static {p0}, LA6/m;->a(Ljava/lang/String;)LMh/h;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getSeasonEpisodesParams()LN6/g;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 28
    .line 29
    invoke-virtual {p1, v2, p0}, Lcom/apple/android/medialibrary/library/a;->Q(LM6/d;LN6/g;)Lzh/m;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method

.method public getSeasonEpisodesParams()LN6/g;
    .locals 2

    .line 1
    new-instance v0, LN6/f$a;

    .line 2
    .line 3
    invoke-direct {v0}, LN6/f$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, LN6/g$c;->MediaTypeTVShow:LN6/g$c;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, LN6/f$a;->c(LN6/g$c;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->setOfflineFilterParam(LN6/h$a;)V

    .line 12
    .line 13
    .line 14
    new-instance p0, LN6/f;

    .line 15
    .line 16
    invoke-direct {p0, v0}, LN6/f;-><init>(LN6/f$a;)V

    .line 17
    .line 18
    .line 19
    return-object p0
.end method

.method public getSectionsToShow(Ljava/util/List;Lcom/apple/android/music/library/model/LibraryState;)Lzh/m;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/library/model/LibrarySections;",
            ">;",
            "Lcom/apple/android/music/library/model/LibraryState;",
            ")",
            "Lzh/m<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/library/model/LibrarySections;",
            ">;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lcom/apple/android/music/library/model/LibraryQueryHelper$3;->$SwitchMap$com$apple$android$music$library$model$LibraryState:[I

    .line 7
    .line 8
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    aget v1, v1, v2

    .line 13
    .line 14
    packed-switch v1, :pswitch_data_0

    .line 15
    .line 16
    .line 17
    goto/16 :goto_3

    .line 18
    .line 19
    :pswitch_0
    sget-object v0, Lcom/apple/android/music/library/model/LibrarySections;->DOWNLOADED:Lcom/apple/android/music/library/model/LibrarySections;

    .line 20
    .line 21
    invoke-interface {p1, v0}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    sget-object v0, Lcom/apple/android/music/library/model/LibrarySections;->CURRENTLY_DOWNLOADING:Lcom/apple/android/music/library/model/LibrarySections;

    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/apple/android/music/library/model/LibrarySections;->isHidden()Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    invoke-interface {p1, v0}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->addLibrarySectionIfNotAdded(Ljava/util/List;Lcom/apple/android/music/library/model/LibrarySections;)V

    .line 37
    .line 38
    .line 39
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 40
    .line 41
    .line 42
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    goto :goto_4

    .line 46
    :pswitch_1
    invoke-static {}, Lcom/apple/android/music/library/model/LibrarySections;->values()[Lcom/apple/android/music/library/model/LibrarySections;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    array-length v1, p1

    .line 51
    const/4 v2, 0x0

    .line 52
    move v3, v2

    .line 53
    :goto_1
    if-ge v3, v1, :cond_3

    .line 54
    .line 55
    aget-object v4, p1, v3

    .line 56
    .line 57
    invoke-virtual {v4}, Lcom/apple/android/music/library/model/LibrarySections;->isHidden()Z

    .line 58
    .line 59
    .line 60
    move-result v5

    .line 61
    if-eqz v5, :cond_1

    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_1
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v5

    .line 68
    if-nez v5, :cond_2

    .line 69
    .line 70
    invoke-virtual {v4, v2}, Lcom/apple/android/music/library/model/LibrarySections;->setEnabled(Z)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    :cond_2
    :goto_2
    add-int/lit8 v3, v3, 0x1

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_3
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    goto :goto_3

    .line 83
    :pswitch_2
    sget-object p1, Lcom/apple/android/music/library/model/LibrarySections;->SHOWS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 84
    .line 85
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    sget-object p1, Lcom/apple/android/music/library/model/LibrarySections;->DOWNLOADED:Lcom/apple/android/music/library/model/LibrarySections;

    .line 89
    .line 90
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 94
    .line 95
    .line 96
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    goto :goto_3

    .line 100
    :pswitch_3
    sget-object p1, Lcom/apple/android/music/library/model/LibrarySections;->SHOWS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 101
    .line 102
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    sget-object p1, Lcom/apple/android/music/library/model/LibrarySections;->PLAYLISTS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 106
    .line 107
    invoke-direct {p0, v0, p1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->addLibrarySectionIfNotAdded(Ljava/util/List;Lcom/apple/android/music/library/model/LibrarySections;)V

    .line 108
    .line 109
    .line 110
    sget-object p1, Lcom/apple/android/music/library/model/LibrarySections;->ARTISTS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 111
    .line 112
    invoke-direct {p0, v0, p1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->addLibrarySectionIfNotAdded(Ljava/util/List;Lcom/apple/android/music/library/model/LibrarySections;)V

    .line 113
    .line 114
    .line 115
    sget-object p1, Lcom/apple/android/music/library/model/LibrarySections;->ALBUMS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 116
    .line 117
    invoke-direct {p0, v0, p1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->addLibrarySectionIfNotAdded(Ljava/util/List;Lcom/apple/android/music/library/model/LibrarySections;)V

    .line 118
    .line 119
    .line 120
    sget-object p1, Lcom/apple/android/music/library/model/LibrarySections;->SONGS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 121
    .line 122
    invoke-direct {p0, v0, p1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->addLibrarySectionIfNotAdded(Ljava/util/List;Lcom/apple/android/music/library/model/LibrarySections;)V

    .line 123
    .line 124
    .line 125
    sget-object p1, Lcom/apple/android/music/library/model/LibrarySections;->MUSICVIDEOS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 126
    .line 127
    invoke-direct {p0, v0, p1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->addLibrarySectionIfNotAdded(Ljava/util/List;Lcom/apple/android/music/library/model/LibrarySections;)V

    .line 128
    .line 129
    .line 130
    sget-object p1, Lcom/apple/android/music/library/model/LibrarySections;->GENRES:Lcom/apple/android/music/library/model/LibrarySections;

    .line 131
    .line 132
    invoke-direct {p0, v0, p1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->addLibrarySectionIfNotAdded(Ljava/util/List;Lcom/apple/android/music/library/model/LibrarySections;)V

    .line 133
    .line 134
    .line 135
    sget-object p1, Lcom/apple/android/music/library/model/LibrarySections;->COMPILATIONS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 136
    .line 137
    invoke-direct {p0, v0, p1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->addLibrarySectionIfNotAdded(Ljava/util/List;Lcom/apple/android/music/library/model/LibrarySections;)V

    .line 138
    .line 139
    .line 140
    sget-object p1, Lcom/apple/android/music/library/model/LibrarySections;->COMPOSERS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 141
    .line 142
    invoke-direct {p0, v0, p1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->addLibrarySectionIfNotAdded(Ljava/util/List;Lcom/apple/android/music/library/model/LibrarySections;)V

    .line 143
    .line 144
    .line 145
    :goto_3
    move-object p1, v0

    .line 146
    :goto_4
    :pswitch_4
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->doEmptyCheckIfNeeded(Ljava/util/List;Lcom/apple/android/music/library/model/LibraryState;)Lzh/m;

    .line 147
    .line 148
    .line 149
    move-result-object p0

    .line 150
    return-object p0

    .line 151
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_4
        :pswitch_4
        :pswitch_0
    .end packed-switch
.end method

.method public getShowSeasons(J)Lzh/m;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    const/16 v0, 0x21

    .line 2
    .line 3
    invoke-static {v0, p1, p2}, LF9/o;->h(IJ)LM6/d;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    if-nez p2, :cond_0

    .line 12
    .line 13
    const-string p0, "MediaLibrary instance null"

    .line 14
    .line 15
    invoke-static {p0}, LA6/m;->a(Ljava/lang/String;)LMh/h;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0

    .line 20
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getShowSeasonsParams()LN6/g;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    check-cast p2, Lcom/apple/android/medialibrary/library/a;

    .line 25
    .line 26
    invoke-virtual {p2, p1, p0}, Lcom/apple/android/medialibrary/library/a;->F(LM6/d;LN6/g;)Lzh/m;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0
.end method

.method public getShowSeasonsParams()LN6/g;
    .locals 2

    .line 1
    new-instance v0, LN6/a$b;

    .line 2
    .line 3
    invoke-direct {v0}, LN6/a$b;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, LN6/g$c;->MediaTypeTVShow:LN6/g$c;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, LN6/a$b;->e(LN6/g$c;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->setOfflineFilterParamForAlbumQuery(LN6/a$b;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, LN6/a$b;->a()LN6/g;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public getUpcomingPrereleaseAlbums(I)Lzh/m;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string p0, "MediaLibrary instance null"

    .line 8
    .line 9
    invoke-static {p0}, LA6/m;->a(Ljava/lang/String;)LMh/h;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getUpcomingPrereleaseAlbumsParams(I)LN6/g;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 19
    .line 20
    invoke-virtual {v0, p0}, Lcom/apple/android/medialibrary/library/a;->v(LN6/g;)Lzh/m;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public getUpcomingPrereleaseAlbumsParams(I)LN6/g;
    .locals 3

    .line 1
    new-instance p0, LN6/a$b;

    .line 2
    .line 3
    invoke-direct {p0}, LN6/a$b;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v0, LN6/a$a;->ALBUM:LN6/a$a;

    .line 7
    .line 8
    invoke-virtual {p0, v0}, LN6/a$b;->d(LN6/a$a;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, LN6/a$a;->COMPILATION:LN6/a$a;

    .line 12
    .line 13
    invoke-virtual {p0, v0}, LN6/a$b;->b(LN6/a$a;)V

    .line 14
    .line 15
    .line 16
    sget-object v0, LN6/g$c;->MediaTypeSong:LN6/g$c;

    .line 17
    .line 18
    invoke-virtual {p0, v0}, LN6/a$b;->e(LN6/g$c;)V

    .line 19
    .line 20
    .line 21
    sget-object v0, LN6/g$c;->MediaTypeMusicVideo:LN6/g$c;

    .line 22
    .line 23
    invoke-virtual {p0, v0}, LN6/a$b;->c(LN6/g$c;)V

    .line 24
    .line 25
    .line 26
    const/4 v0, 0x0

    .line 27
    iput-boolean v0, p0, LN6/a$b;->p:Z

    .line 28
    .line 29
    const/4 v0, 0x1

    .line 30
    iput-boolean v0, p0, LN6/a$b;->q:Z

    .line 31
    .line 32
    sget-object v0, LN6/l$a;->BY_EXPECTED_RELEASE_DATE:LN6/l$a;

    .line 33
    .line 34
    sget-object v1, LN6/l$b;->ASCENDING_ORDER:LN6/l$b;

    .line 35
    .line 36
    new-instance v2, LN6/l;

    .line 37
    .line 38
    invoke-direct {v2, v0, v1}, LN6/l;-><init>(LN6/l$a;LN6/l$b;)V

    .line 39
    .line 40
    .line 41
    iput-object v2, p0, LN6/h$a;->a:LN6/l;

    .line 42
    .line 43
    new-instance v0, LN6/j;

    .line 44
    .line 45
    invoke-direct {v0, p1}, LN6/j;-><init>(I)V

    .line 46
    .line 47
    .line 48
    iput-object v0, p0, LN6/h$a;->b:LN6/j;

    .line 49
    .line 50
    invoke-virtual {p0}, LN6/a$b;->a()LN6/g;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    return-object p0
.end method

.method public setCurrentLibraryState(Lcom/apple/android/music/library/model/LibraryState;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/model/LibraryQueryHelper;->currentLibraryState:Lcom/apple/android/music/library/model/LibraryState;

    .line 2
    .line 3
    return-void
.end method

.method public setOfflineFilterParam(LN6/h$a;)V
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/library/model/LibraryQueryHelper;->isDownloadedMusicMode:Z

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    sget-object p0, LN6/g$a;->Downloaded:LN6/g$a;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    sget-object p0, LN6/g$a;->None:LN6/g$a;

    .line 9
    .line 10
    :goto_0
    iput-object p0, p1, LN6/h$a;->c:LN6/g$a;

    .line 11
    .line 12
    return-void
.end method

.method public showSectionForMode(Lcom/apple/android/music/library/model/LibraryState;Lcom/apple/android/music/library/model/LibrarySections;Z)Z
    .locals 3

    .line 1
    sget-object v0, Lcom/apple/android/music/library/model/LibraryQueryHelper$3;->$SwitchMap$com$apple$android$music$library$model$LibraryState:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    const/4 v1, 0x1

    .line 11
    if-eq p1, v1, :cond_9

    .line 12
    .line 13
    const/4 v2, 0x2

    .line 14
    if-eq p1, v2, :cond_6

    .line 15
    .line 16
    const/4 v2, 0x3

    .line 17
    if-eq p1, v2, :cond_5

    .line 18
    .line 19
    const/4 v2, 0x4

    .line 20
    if-eq p1, v2, :cond_4

    .line 21
    .line 22
    const/4 v2, 0x6

    .line 23
    if-eq p1, v2, :cond_0

    .line 24
    .line 25
    return v0

    .line 26
    :cond_0
    sget-object p1, Lcom/apple/android/music/library/model/LibrarySections;->DOWNLOADED:Lcom/apple/android/music/library/model/LibrarySections;

    .line 27
    .line 28
    if-ne p2, p1, :cond_1

    .line 29
    .line 30
    return v0

    .line 31
    :cond_1
    sget-object p1, Lcom/apple/android/music/library/model/LibrarySections;->SHOWS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 32
    .line 33
    if-ne p2, p1, :cond_3

    .line 34
    .line 35
    invoke-direct {p0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->isShowsRestrictedInSettings()Z

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    if-nez p0, :cond_2

    .line 40
    .line 41
    if-nez p3, :cond_2

    .line 42
    .line 43
    return v1

    .line 44
    :cond_2
    return v0

    .line 45
    :cond_3
    xor-int/lit8 p0, p3, 0x1

    .line 46
    .line 47
    return p0

    .line 48
    :cond_4
    sget-object p1, Lcom/apple/android/music/library/model/LibrarySections;->SHOWS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 49
    .line 50
    if-ne p2, p1, :cond_5

    .line 51
    .line 52
    invoke-direct {p0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->isShowsRestrictedInSettings()Z

    .line 53
    .line 54
    .line 55
    move-result p0

    .line 56
    xor-int/2addr p0, v1

    .line 57
    return p0

    .line 58
    :cond_5
    return v1

    .line 59
    :cond_6
    sget-object p0, Lcom/apple/android/music/library/model/LibrarySections;->SHOWS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 60
    .line 61
    if-eq p2, p0, :cond_8

    .line 62
    .line 63
    sget-object p0, Lcom/apple/android/music/library/model/LibrarySections;->DOWNLOADED:Lcom/apple/android/music/library/model/LibrarySections;

    .line 64
    .line 65
    if-ne p2, p0, :cond_7

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_7
    xor-int/lit8 p0, p3, 0x1

    .line 69
    .line 70
    return p0

    .line 71
    :cond_8
    :goto_0
    return v0

    .line 72
    :cond_9
    sget-object p0, Lcom/apple/android/music/library/model/LibrarySections;->SHOWS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 73
    .line 74
    if-ne p2, p0, :cond_a

    .line 75
    .line 76
    return v0

    .line 77
    :cond_a
    xor-int/lit8 p0, p3, 0x1

    .line 78
    .line 79
    return p0
.end method
