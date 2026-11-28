.class public Lcom/apple/android/music/library/LibraryPrimaryViewModel;
.super Lcom/apple/android/music/library/LibraryBaseViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/library/LibraryPrimaryViewModel$f;,
        Lcom/apple/android/music/library/LibraryPrimaryViewModel$e;
    }
.end annotation

.annotation runtime Ljava/lang/Deprecated;
.end annotation


# static fields
.field private static final LIBRARY_PROGRESS_BANNER_ITEM_POSITION:I = 0x1

.field private static final TAG:Ljava/lang/String; = "LibraryPrimaryViewModel"


# instance fields
.field private backgroundWorkerThread:Lzh/l;

.field private canViewLibraryLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private cloudEventDisposable:LAh/b;

.field private compositeDisposable:LAh/a;

.field private dataSource:Lf9/g;

.field private enabledStateOfShows:Z

.field private forceRequeryRecentlyDownloads:Z

.field private headerLinkTextLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private headerSourceMutableLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/library/LibraryPrimaryViewModel$f<",
            "Lf9/a;",
            ">;>;"
        }
    .end annotation
.end field

.field private headersListDataSource:Lf9/a;

.field private volatile headersListViewModel:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/CommonHeaderCollectionItem;",
            ">;"
        }
    .end annotation
.end field

.field private ignoreAllLibraryImportUpdates:Z

.field private indexForLeftRightSpacingLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private isDownloadsEmpty:Z

.field private isEditButtonEnabledLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private isLibraryEmpty:Z

.field private isUserEnabled:Z

.field private libraryLoadingEventToItemPair:Landroid/util/Pair;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/Pair<",
            "Ljava/lang/Integer;",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;"
        }
    .end annotation
.end field

.field private librarySectionItemsMap:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lcom/apple/android/music/library/model/LibrarySections;",
            "Lcom/apple/android/music/model/CommonHeaderCollectionItem;",
            ">;"
        }
    .end annotation
.end field

.field private libraryViewModel:Lcom/apple/android/music/library/model/LibraryViewModel;

.field private mainDataSourceMutableLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/library/LibraryPrimaryViewModel$f<",
            "Lf9/g;",
            ">;>;"
        }
    .end annotation
.end field

.field private offlineFeedbackVisibleLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private volatile originaLibrarySections:Ljava/util/concurrent/CopyOnWriteArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/CopyOnWriteArrayList<",
            "Lcom/apple/android/music/library/model/LibrarySections;",
            ">;"
        }
    .end annotation
.end field

.field private playlistTrackCount:I

.field private progressLoaderLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field protected recentsQueryResult:Lcom/apple/android/medialibrary/results/l;

.field protected recentsQueryResultToRelease:Lcom/apple/android/medialibrary/results/l;

.field private recyclerViewVisibleLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private refreshHeadersDisposable:LAh/b;

.field private refreshLayoutEnabledLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private refreshLayoutIsRefreshingMutableLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private shouldFinishAppLiveData:Lcom/apple/android/music/viewmodel/DisposableEventObservable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/android/music/viewmodel/DisposableEventObservable<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private shouldRefreshLibraryOnRevisionUpdate:Z

.field private svQueryResultVersionNumber:I

.field private upsellMode:Z

.field private userSelectedPositionToEnabledList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroid/util/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Boolean;",
            ">;>;"
        }
    .end annotation
.end field

.field private userStatusUpdatedDirtyFlag:Z

.field private viewPagerTabsColorLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LAh/a;

    .line 5
    .line 6
    invoke-direct {v0}, LAh/a;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->compositeDisposable:LAh/a;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->playlistTrackCount:I

    .line 13
    .line 14
    iput-boolean v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->upsellMode:Z

    .line 15
    .line 16
    iput-boolean v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->shouldRefreshLibraryOnRevisionUpdate:Z

    .line 17
    .line 18
    iput v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->svQueryResultVersionNumber:I

    .line 19
    .line 20
    iput-boolean v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->forceRequeryRecentlyDownloads:Z

    .line 21
    .line 22
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 23
    .line 24
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->recyclerViewVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 28
    .line 29
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 30
    .line 31
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 32
    .line 33
    .line 34
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->progressLoaderLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 35
    .line 36
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 37
    .line 38
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 39
    .line 40
    .line 41
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->offlineFeedbackVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 42
    .line 43
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 44
    .line 45
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 46
    .line 47
    .line 48
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->refreshLayoutIsRefreshingMutableLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 49
    .line 50
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 51
    .line 52
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 53
    .line 54
    .line 55
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->refreshLayoutEnabledLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 56
    .line 57
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 58
    .line 59
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 60
    .line 61
    .line 62
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->indexForLeftRightSpacingLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 63
    .line 64
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 65
    .line 66
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 67
    .line 68
    .line 69
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->viewPagerTabsColorLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 70
    .line 71
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 72
    .line 73
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 74
    .line 75
    .line 76
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->mainDataSourceMutableLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 77
    .line 78
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 79
    .line 80
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 81
    .line 82
    .line 83
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->headerSourceMutableLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 84
    .line 85
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 86
    .line 87
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 88
    .line 89
    .line 90
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->headerLinkTextLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 91
    .line 92
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 93
    .line 94
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 95
    .line 96
    .line 97
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->canViewLibraryLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 98
    .line 99
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 100
    .line 101
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 102
    .line 103
    .line 104
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isEditButtonEnabledLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 105
    .line 106
    sget-object v0, LWh/a;->a:LOh/o;

    .line 107
    .line 108
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->backgroundWorkerThread:Lzh/l;

    .line 109
    .line 110
    new-instance v0, Lcom/apple/android/music/viewmodel/DisposableEventObservable;

    .line 111
    .line 112
    invoke-direct {v0}, Lcom/apple/android/music/viewmodel/DisposableEventObservable;-><init>()V

    .line 113
    .line 114
    .line 115
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->shouldFinishAppLiveData:Lcom/apple/android/music/viewmodel/DisposableEventObservable;

    .line 116
    .line 117
    return-void
.end method

.method public static bridge synthetic A(Lcom/apple/android/music/library/LibraryPrimaryViewModel;)Ljava/util/concurrent/CopyOnWriteArrayList;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->originaLibrarySections:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic B(Lcom/apple/android/music/library/LibraryPrimaryViewModel;)Lcom/apple/android/music/viewmodel/DisposableEventObservable;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->shouldFinishAppLiveData:Lcom/apple/android/music/viewmodel/DisposableEventObservable;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic C(Lcom/apple/android/music/library/LibraryPrimaryViewModel;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isDownloadsEmpty:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic D(Lcom/apple/android/music/library/LibraryPrimaryViewModel;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isLibraryEmpty:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic E(Lcom/apple/android/music/library/LibraryPrimaryViewModel;Ljava/util/concurrent/CopyOnWriteArrayList;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->originaLibrarySections:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic F(Lcom/apple/android/music/library/LibraryPrimaryViewModel;)Z
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isTablet()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static bridge synthetic G(Lcom/apple/android/music/library/LibraryPrimaryViewModel;Lcom/apple/android/medialibrary/results/l;Ljava/util/concurrent/CopyOnWriteArrayList;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->updatePage(Lcom/apple/android/medialibrary/results/l;Ljava/util/List;Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method private addLoadingBanner(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->dataSource:Lf9/g;

    .line 2
    .line 3
    iget-object v0, p0, Lf9/g;->y:Lcom/apple/android/music/common/w0;

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    iput-boolean v1, v0, Lcom/apple/android/music/common/w0;->b:Z

    .line 7
    .line 8
    invoke-virtual {p0, v1, p1}, Lcom/apple/android/music/common/g;->k(ILcom/apple/android/music/model/CollectionItemView;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private checkForEmptyLibraryObs()Lzh/m;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lzh/m<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isDownloadedMusicMode()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-static {v0, v1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->isLibraryEmpty(ZLcom/apple/android/music/library/model/LibraryState;)Lzh/m;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->backgroundWorkerThread:Lzh/l;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sget-object v1, Lcom/apple/android/music/library/model/LibrarySections;->MUSICVIDEOS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    sget-object v3, Lcom/apple/android/music/library/model/LibraryState;->DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    .line 26
    .line 27
    const/4 v4, 0x0

    .line 28
    const/4 v5, 0x1

    .line 29
    if-ne v2, v3, :cond_0

    .line 30
    .line 31
    move v2, v5

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    move v2, v4

    .line 34
    :goto_0
    invoke-static {v1, v2}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->isEntityEmpty(Lcom/apple/android/music/library/model/LibrarySections;Z)Lzh/m;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    iget-object v2, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->backgroundWorkerThread:Lzh/l;

    .line 39
    .line 40
    invoke-virtual {v1, v2}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    sget-object v2, Lcom/apple/android/music/library/model/LibrarySections;->SHOWS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 45
    .line 46
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 47
    .line 48
    .line 49
    move-result-object v6

    .line 50
    if-ne v6, v3, :cond_1

    .line 51
    .line 52
    move v6, v5

    .line 53
    goto :goto_1

    .line 54
    :cond_1
    move v6, v4

    .line 55
    :goto_1
    invoke-static {v2, v6}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->isEntityEmpty(Lcom/apple/android/music/library/model/LibrarySections;Z)Lzh/m;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    iget-object v6, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->backgroundWorkerThread:Lzh/l;

    .line 60
    .line 61
    invoke-virtual {v2, v6}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    sget-object v6, Lcom/apple/android/music/library/model/LibrarySections;->DOWNLOADED:Lcom/apple/android/music/library/model/LibrarySections;

    .line 66
    .line 67
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 68
    .line 69
    .line 70
    move-result-object v7

    .line 71
    if-ne v7, v3, :cond_2

    .line 72
    .line 73
    move v4, v5

    .line 74
    :cond_2
    invoke-static {v6, v4}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->isEntityEmpty(Lcom/apple/android/music/library/model/LibrarySections;Z)Lzh/m;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    iget-object v4, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->backgroundWorkerThread:Lzh/l;

    .line 79
    .line 80
    invoke-virtual {v3, v4}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    new-instance v4, Lcom/apple/android/music/library/LibraryPrimaryViewModel$c;

    .line 85
    .line 86
    invoke-direct {v4, p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel$c;-><init>(Lcom/apple/android/music/library/LibraryPrimaryViewModel;)V

    .line 87
    .line 88
    .line 89
    invoke-static {v0, v3, v2, v1, v4}, Lzh/m;->n(Lzh/m;Lzh/m;Lzh/m;Lzh/m;LDh/f;)Lzh/m;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    return-object p0
.end method

.method private createBaseCollectionItemView(Ljava/lang/String;Ljava/lang/String;F)Lcom/apple/android/music/model/CollectionItemView;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel$b;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/library/LibraryPrimaryViewModel$b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method private createDataSourceForPage(Lcom/apple/android/medialibrary/results/l;Ljava/util/List;Z)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/medialibrary/results/l;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/library/model/LibrarySections;",
            ">;Z)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x1

    .line 9
    if-eq v0, v1, :cond_0

    .line 10
    .line 11
    move v0, v3

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v0, v2

    .line 14
    :goto_0
    invoke-direct {p0, v0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->enableRefreshLayout(Z)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->progressLoaderLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 18
    .line 19
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 25
    .line 26
    .line 27
    invoke-direct {p0, p2}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getMostRecentSectionItems(Ljava/util/List;)Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    iput-object p2, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->headersListViewModel:Ljava/util/List;

    .line 32
    .line 33
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isTablet()Z

    .line 34
    .line 35
    .line 36
    move-result p2

    .line 37
    if-eqz p2, :cond_1

    .line 38
    .line 39
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->headersListViewModel:Ljava/util/List;

    .line 40
    .line 41
    invoke-direct {p0, p1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->generateHeadersListDataSource(Ljava/util/List;)Lf9/a;

    .line 42
    .line 43
    .line 44
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->headersListDataSource:Lf9/a;

    .line 45
    .line 46
    invoke-direct {p0, p1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->notifyHeaderChanged(Lf9/a;)V

    .line 47
    .line 48
    .line 49
    goto/16 :goto_6

    .line 50
    .line 51
    :cond_1
    sget-object p2, Lcom/apple/android/music/library/model/LibrarySections;->SHOWS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 52
    .line 53
    invoke-virtual {p2}, Lcom/apple/android/music/library/model/LibrarySections;->getTitleResourceId()I

    .line 54
    .line 55
    .line 56
    move-result p2

    .line 57
    invoke-virtual {p0, p2}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->headersListViewModel:Ljava/util/List;

    .line 62
    .line 63
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    :cond_2
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    if-eqz v1, :cond_3

    .line 72
    .line 73
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    check-cast v1, Lcom/apple/android/music/model/CommonHeaderCollectionItem;

    .line 78
    .line 79
    invoke-virtual {v1}, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->getTitle()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    if-eqz v1, :cond_2

    .line 88
    .line 89
    iput-boolean v3, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->enabledStateOfShows:Z

    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_3
    iget-object p2, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->headersListViewModel:Ljava/util/List;

    .line 93
    .line 94
    invoke-direct {p0, p2}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->generateHeadersListDataSource(Ljava/util/List;)Lf9/a;

    .line 95
    .line 96
    .line 97
    if-nez p1, :cond_4

    .line 98
    .line 99
    iget-object p2, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->dataSource:Lf9/g;

    .line 100
    .line 101
    if-eqz p2, :cond_4

    .line 102
    .line 103
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->headersListDataSource:Lf9/a;

    .line 104
    .line 105
    invoke-virtual {p2, v0}, Lf9/g;->t(Lf9/a;)V

    .line 106
    .line 107
    .line 108
    move-object v6, p1

    .line 109
    goto :goto_5

    .line 110
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isDownloadedMusicMode()Z

    .line 111
    .line 112
    .line 113
    move-result p2

    .line 114
    const/4 v0, 0x0

    .line 115
    if-eqz p2, :cond_6

    .line 116
    .line 117
    new-instance v4, Lf9/g;

    .line 118
    .line 119
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getContext()Landroid/content/Context;

    .line 120
    .line 121
    .line 122
    move-result-object v5

    .line 123
    iget-object v7, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->headersListDataSource:Lf9/a;

    .line 124
    .line 125
    iget-object p2, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->dataSource:Lf9/g;

    .line 126
    .line 127
    if-nez p2, :cond_5

    .line 128
    .line 129
    :goto_2
    move-object v8, v0

    .line 130
    goto :goto_3

    .line 131
    :cond_5
    iget-object v0, p2, Lf9/g;->y:Lcom/apple/android/music/common/w0;

    .line 132
    .line 133
    goto :goto_2

    .line 134
    :goto_3
    const v9, 0x7f140862

    .line 135
    .line 136
    .line 137
    move-object v6, p1

    .line 138
    invoke-direct/range {v4 .. v9}, Lf9/g;-><init>(Landroid/content/Context;Lcom/apple/android/medialibrary/results/l;Lf9/a;Lcom/apple/android/music/common/w0;I)V

    .line 139
    .line 140
    .line 141
    iput-object v4, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->dataSource:Lf9/g;

    .line 142
    .line 143
    goto :goto_5

    .line 144
    :cond_6
    move-object v6, p1

    .line 145
    new-instance p1, Lf9/g;

    .line 146
    .line 147
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getContext()Landroid/content/Context;

    .line 148
    .line 149
    .line 150
    move-result-object p2

    .line 151
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->headersListDataSource:Lf9/a;

    .line 152
    .line 153
    iget-object v4, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->dataSource:Lf9/g;

    .line 154
    .line 155
    if-nez v4, :cond_7

    .line 156
    .line 157
    goto :goto_4

    .line 158
    :cond_7
    iget-object v0, v4, Lf9/g;->y:Lcom/apple/android/music/common/w0;

    .line 159
    .line 160
    :goto_4
    invoke-direct {p1, p2, v6, v1, v0}, Lf9/g;-><init>(Landroid/content/Context;Lcom/apple/android/medialibrary/results/l;Lf9/a;Lcom/apple/android/music/common/w0;)V

    .line 161
    .line 162
    .line 163
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->dataSource:Lf9/g;

    .line 164
    .line 165
    :goto_5
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->dataSource:Lf9/g;

    .line 166
    .line 167
    iget-object p2, p1, Lf9/g;->f:Lcom/apple/android/music/common/w0;

    .line 168
    .line 169
    iput-boolean v2, p2, Lcom/apple/android/music/common/w0;->b:Z

    .line 170
    .line 171
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isDownloadedMusicMode()Z

    .line 172
    .line 173
    .line 174
    move-result p2

    .line 175
    iget-object p1, p1, Lf9/g;->e:Lcom/apple/android/music/common/w0;

    .line 176
    .line 177
    xor-int/2addr p2, v3

    .line 178
    iput-boolean p2, p1, Lcom/apple/android/music/common/w0;->b:Z

    .line 179
    .line 180
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->headersListDataSource:Lf9/a;

    .line 181
    .line 182
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 183
    .line 184
    .line 185
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->dataSource:Lf9/g;

    .line 186
    .line 187
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isDownloadedMusicMode()Z

    .line 188
    .line 189
    .line 190
    move-result p2

    .line 191
    iget-object p1, p1, Lf9/g;->e:Lcom/apple/android/music/common/w0;

    .line 192
    .line 193
    xor-int/2addr p2, v3

    .line 194
    iput-boolean p2, p1, Lcom/apple/android/music/common/w0;->b:Z

    .line 195
    .line 196
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->dataSource:Lf9/g;

    .line 197
    .line 198
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 199
    .line 200
    .line 201
    move-result-object p2

    .line 202
    sget-object v0, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    .line 203
    .line 204
    if-ne p2, v0, :cond_8

    .line 205
    .line 206
    move v2, v3

    .line 207
    :cond_8
    invoke-virtual {p1, v2}, Lf9/g;->v(Z)V

    .line 208
    .line 209
    .line 210
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->dataSource:Lf9/g;

    .line 211
    .line 212
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isAddMusicToPlaylistMode()Z

    .line 213
    .line 214
    .line 215
    move-result p2

    .line 216
    iput-boolean p2, p1, Lf9/g;->x:Z

    .line 217
    .line 218
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->indexForLeftRightSpacingLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 219
    .line 220
    iget-object p2, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->dataSource:Lf9/g;

    .line 221
    .line 222
    invoke-virtual {p2}, Lf9/g;->r()I

    .line 223
    .line 224
    .line 225
    move-result p2

    .line 226
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 227
    .line 228
    .line 229
    move-result-object p2

    .line 230
    invoke-virtual {p1, p2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 231
    .line 232
    .line 233
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->dataSource:Lf9/g;

    .line 234
    .line 235
    invoke-direct {p0, p1, p3}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->notifyAllDataChanged(Lf9/g;Z)V

    .line 236
    .line 237
    .line 238
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isDownloadedMusicMode()Z

    .line 239
    .line 240
    .line 241
    move-result p1

    .line 242
    if-eqz p1, :cond_a

    .line 243
    .line 244
    if-eqz v6, :cond_9

    .line 245
    .line 246
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->dataSource:Lf9/g;

    .line 247
    .line 248
    invoke-virtual {p1}, Lcom/apple/android/music/common/g;->getItemCount()I

    .line 249
    .line 250
    .line 251
    move-result p1

    .line 252
    if-nez p1, :cond_a

    .line 253
    .line 254
    :cond_9
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->shouldFinishAppLiveData:Lcom/apple/android/music/viewmodel/DisposableEventObservable;

    .line 255
    .line 256
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 257
    .line 258
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 259
    .line 260
    .line 261
    return-void

    .line 262
    :cond_a
    :goto_6
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isEditButtonEnabledLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 263
    .line 264
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 265
    .line 266
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 267
    .line 268
    .line 269
    return-void
.end method

.method private enableRefreshLayout(Z)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isAddMusicToPlaylistMode()Z

    .line 9
    .line 10
    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sget-object v1, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    .line 18
    .line 19
    if-eq v0, v1, :cond_0

    .line 20
    .line 21
    invoke-static {}, Lja/Y;->g()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isAddMusicToPlaylistMode()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->refreshLayoutEnabledLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 34
    .line 35
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    :cond_0
    return-void

    .line 43
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->refreshLayoutEnabledLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 44
    .line 45
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method private generateHeadersListDataSource(Ljava/util/List;)Lf9/a;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/CommonHeaderCollectionItem;",
            ">;)",
            "Lf9/a;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isTablet()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    new-instance v1, Lcom/apple/android/music/model/CommonHeaderCollectionItem;

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getContext()Landroid/content/Context;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    const v3, 0x7f140861

    .line 19
    .line 20
    .line 21
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v2}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-direct {v1, v2}, Lcom/apple/android/music/model/CommonHeaderCollectionItem;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 36
    .line 37
    .line 38
    new-instance p1, Lf9/a;

    .line 39
    .line 40
    invoke-direct {p1, v0}, Lf9/a;-><init>(Ljava/util/List;)V

    .line 41
    .line 42
    .line 43
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->headersListDataSource:Lf9/a;

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    new-instance v0, Lf9/a;

    .line 47
    .line 48
    invoke-direct {v0, p1}, Lf9/a;-><init>(Ljava/util/List;)V

    .line 49
    .line 50
    .line 51
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->headersListDataSource:Lf9/a;

    .line 52
    .line 53
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->headersListDataSource:Lf9/a;

    .line 54
    .line 55
    return-object p0
.end method

.method private generateHeadersListViewModel(Ljava/util/List;)Ljava/util/ArrayList;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/library/model/LibrarySections;",
            ">;)",
            "Ljava/util/ArrayList<",
            "Lcom/apple/android/music/model/CommonHeaderCollectionItem;",
            ">;"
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
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Lcom/apple/android/music/library/model/LibrarySections;

    .line 25
    .line 26
    invoke-direct {p0, v1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getLibrarySectionItem(Lcom/apple/android/music/library/model/LibrarySections;)Lcom/apple/android/music/model/CommonHeaderCollectionItem;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    return-object v0
.end method

.method private getEditPlaylistSessionId()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method private getLibrarySectionId(Lcom/apple/android/music/library/model/LibrarySections;)Ljava/lang/String;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/library/model/LibrarySections;->MADEFORYOU:Lcom/apple/android/music/library/model/LibrarySections;

    .line 2
    .line 3
    if-ne p1, p0, :cond_0

    .line 4
    .line 5
    const-string p0, "MadeForYou"

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/library/model/LibrarySections;->getPlayActivityFeatureName()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method private getLibrarySectionItem(Lcom/apple/android/music/library/model/LibrarySections;)Lcom/apple/android/music/model/CommonHeaderCollectionItem;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->librarySectionItemsMap:Ljava/util/Map;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/HashMap;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->librarySectionItemsMap:Ljava/util/Map;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->librarySectionItemsMap:Ljava/util/Map;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->librarySectionItemsMap:Ljava/util/Map;

    .line 21
    .line 22
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    check-cast p0, Lcom/apple/android/music/model/CommonHeaderCollectionItem;

    .line 27
    .line 28
    invoke-virtual {p1}, Lcom/apple/android/music/library/model/LibrarySections;->isEnabled()Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->setInLibrary(Z)V

    .line 33
    .line 34
    .line 35
    return-object p0

    .line 36
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getContext()Landroid/content/Context;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {p1}, Lcom/apple/android/music/library/model/LibrarySections;->getTitleResourceId()I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    new-instance v1, Lcom/apple/android/music/library/LibraryPrimaryViewModel$a;

    .line 53
    .line 54
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isTablet()Z

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    if-eqz v2, :cond_2

    .line 59
    .line 60
    invoke-virtual {v0}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getContext()Landroid/content/Context;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    invoke-virtual {p1}, Lcom/apple/android/music/library/model/LibrarySections;->getIconResource()I

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    invoke-direct {v1, v0, v2, p1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel$a;-><init>(Ljava/lang/String;Landroid/graphics/drawable/Drawable;Lcom/apple/android/music/library/model/LibrarySections;)V

    .line 81
    .line 82
    .line 83
    invoke-direct {p0, p1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getLibrarySectionId(Lcom/apple/android/music/library/model/LibrarySections;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-virtual {v1, v0}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->librarySectionItemsMap:Ljava/util/Map;

    .line 91
    .line 92
    invoke-interface {p0, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    return-object v1
.end method

.method private getLoadingStatusItem(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)Lcom/apple/android/music/model/CollectionItemView;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->libraryLoadingEventToItemPair:Landroid/util/Pair;

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    iget-object v0, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Ljava/lang/Integer;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    iget v1, p1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->a:I

    .line 14
    .line 15
    if-eq v0, v1, :cond_0

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->libraryLoadingEventToItemPair:Landroid/util/Pair;

    .line 19
    .line 20
    iget-object p0, p0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p0, Lcom/apple/android/music/model/CollectionItemView;

    .line 23
    .line 24
    const/16 v0, 0x15

    .line 25
    .line 26
    if-eq v0, v1, :cond_2

    .line 27
    .line 28
    const/16 v0, 0x16

    .line 29
    .line 30
    if-ne v0, v1, :cond_1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    return-object p0

    .line 34
    :cond_2
    :goto_0
    check-cast p1, Ly6/c;

    .line 35
    .line 36
    iget-wide v0, p1, Ly6/c;->d:J

    .line 37
    .line 38
    long-to-float v0, v0

    .line 39
    iget-wide v1, p1, Ly6/c;->e:J

    .line 40
    .line 41
    long-to-float p1, v1

    .line 42
    const/4 v1, 0x0

    .line 43
    cmpl-float v2, p1, v1

    .line 44
    .line 45
    if-lez v2, :cond_3

    .line 46
    .line 47
    const/high16 v1, 0x42c80000    # 100.0f

    .line 48
    .line 49
    mul-float/2addr v0, v1

    .line 50
    div-float v1, v0, p1

    .line 51
    .line 52
    :cond_3
    invoke-interface {p0, v1}, Lcom/apple/android/music/model/CollectionItemView;->setProgress(F)V

    .line 53
    .line 54
    .line 55
    return-object p0

    .line 56
    :cond_4
    :goto_1
    invoke-direct {p0, p1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getNewLibraryLoadingStatusItem(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)Lcom/apple/android/music/model/CollectionItemView;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    new-instance v1, Landroid/util/Pair;

    .line 61
    .line 62
    iget p1, p1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->a:I

    .line 63
    .line 64
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-direct {v1, p1, v0}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    iput-object v1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->libraryLoadingEventToItemPair:Landroid/util/Pair;

    .line 72
    .line 73
    return-object v0
.end method

.method private getMostRecentSectionItems(Ljava/util/List;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/library/model/LibrarySections;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/CommonHeaderCollectionItem;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sget-object v1, Lja/Y;->a:Lja/Y;

    .line 15
    .line 16
    const-string v1, "state"

    .line 17
    .line 18
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 22
    .line 23
    sget-object v1, LXj/b;->b:LXj/b;

    .line 24
    .line 25
    new-instance v2, Lja/e0;

    .line 26
    .line 27
    const/4 v3, 0x0

    .line 28
    invoke-direct {v2, v0, v3}, Lja/e0;-><init>(Lcom/apple/android/music/library/model/LibraryState;Lkotlin/coroutines/Continuation;)V

    .line 29
    .line 30
    .line 31
    invoke-static {v1, v2}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Ljava/util/List;

    .line 36
    .line 37
    if-nez v0, :cond_1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    move-object p1, v0

    .line 41
    :goto_0
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isTablet()Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_2

    .line 46
    .line 47
    sget-object v0, Lcom/apple/android/music/library/model/LibrarySections;->DOWNLOADED:Lcom/apple/android/music/library/model/LibrarySections;

    .line 48
    .line 49
    invoke-interface {p1, v0}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    :cond_2
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {v0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->areMusicVideosAllowed()Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    if-nez v0, :cond_3

    .line 61
    .line 62
    sget-object v0, Lcom/apple/android/music/library/model/LibrarySections;->MUSICVIDEOS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 63
    .line 64
    invoke-interface {p1, v0}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    :cond_3
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 68
    .line 69
    invoke-direct {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>(Ljava/util/Collection;)V

    .line 70
    .line 71
    .line 72
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->originaLibrarySections:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 73
    .line 74
    new-instance v0, Ljava/util/ArrayList;

    .line 75
    .line 76
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 81
    .line 82
    .line 83
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    if-eqz v1, :cond_4

    .line 92
    .line 93
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    check-cast v1, Lcom/apple/android/music/library/model/LibrarySections;

    .line 98
    .line 99
    invoke-direct {p0, v1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getLibrarySectionItem(Lcom/apple/android/music/library/model/LibrarySections;)Lcom/apple/android/music/model/CommonHeaderCollectionItem;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_4
    return-object v0
.end method

.method private getNewLibraryLoadingStatusItem(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)Lcom/apple/android/music/model/CollectionItemView;
    .locals 3

    .line 1
    iget p1, p1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->a:I

    .line 2
    .line 3
    const/4 v0, -0x1

    .line 4
    const/high16 v1, -0x40800000    # -1.0f

    .line 5
    .line 6
    const v2, 0x7f1405da

    .line 7
    .line 8
    .line 9
    if-ne p1, v0, :cond_1

    .line 10
    .line 11
    const p1, 0x7f1405d3

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p0, v2}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-direct {p0, p1, v0, v1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->createBaseCollectionItemView(Ljava/lang/String;Ljava/lang/String;F)Lcom/apple/android/music/model/CollectionItemView;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    if-eqz p0, :cond_0

    .line 27
    .line 28
    move-object p1, p0

    .line 29
    check-cast p1, Lcom/apple/android/music/library/LibraryPrimaryViewModel$e;

    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    iput-boolean v0, p1, Lcom/apple/android/music/library/LibraryPrimaryViewModel$e;->b:Z

    .line 33
    .line 34
    iput-boolean v0, p1, Lcom/apple/android/music/library/LibraryPrimaryViewModel$e;->d:Z

    .line 35
    .line 36
    :cond_0
    return-object p0

    .line 37
    :cond_1
    const/4 v0, 0x4

    .line 38
    if-eq p1, v0, :cond_4

    .line 39
    .line 40
    const/16 v0, 0x32

    .line 41
    .line 42
    if-eq p1, v0, :cond_3

    .line 43
    .line 44
    const/16 v0, 0x1e

    .line 45
    .line 46
    if-eq p1, v0, :cond_2

    .line 47
    .line 48
    const/16 v0, 0x1f

    .line 49
    .line 50
    if-eq p1, v0, :cond_2

    .line 51
    .line 52
    packed-switch p1, :pswitch_data_0

    .line 53
    .line 54
    .line 55
    const p1, 0x7f1405d2

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {p0, v2}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-direct {p0, p1, v0, v1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->createBaseCollectionItemView(Ljava/lang/String;Ljava/lang/String;F)Lcom/apple/android/music/model/CollectionItemView;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    return-object p0

    .line 71
    :pswitch_0
    const p1, 0x7f1405d1

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-virtual {p0, v2}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-direct {p0, p1, v0, v1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->createBaseCollectionItemView(Ljava/lang/String;Ljava/lang/String;F)Lcom/apple/android/music/model/CollectionItemView;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    return-object p0

    .line 87
    :cond_2
    const/4 p0, 0x0

    .line 88
    return-object p0

    .line 89
    :cond_3
    const p1, 0x7f1405d4

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-virtual {p0, v2}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-direct {p0, p1, v0, v1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->createBaseCollectionItemView(Ljava/lang/String;Ljava/lang/String;F)Lcom/apple/android/music/model/CollectionItemView;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    return-object p0

    .line 105
    :cond_4
    const p1, 0x7f1405f8

    .line 106
    .line 107
    .line 108
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    invoke-virtual {p0, v2}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    invoke-direct {p0, p1, v0, v1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->createBaseCollectionItemView(Ljava/lang/String;Ljava/lang/String;F)Lcom/apple/android/music/model/CollectionItemView;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    return-object p0

    .line 121
    :pswitch_data_0
    .packed-switch 0x3d
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method private getRecentsQuerySingle()Lzh/m;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->recentsQueryResult:Lcom/apple/android/medialibrary/results/l;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l;->h()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->recentsQueryResult:Lcom/apple/android/medialibrary/results/l;

    .line 20
    .line 21
    invoke-static {v0}, Lzh/m;->g(Ljava/lang/Object;)LMh/k;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->backgroundWorkerThread:Lzh/l;

    .line 26
    .line 27
    invoke-virtual {v0, p0}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0

    .line 32
    :cond_0
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    if-nez v0, :cond_1

    .line 37
    .line 38
    new-instance p0, Ljava/lang/Throwable;

    .line 39
    .line 40
    new-instance v0, Ljava/lang/StringBuilder;

    .line 41
    .line 42
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 43
    .line 44
    .line 45
    sget-object v1, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->TAG:Ljava/lang/String;

    .line 46
    .line 47
    const-string v2, " : getRecentsQuerySingle: MediaLibrary is null"

    .line 48
    .line 49
    invoke-static {v0, v1, v2}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-direct {p0, v0}, Ljava/lang/Throwable;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-static {p0}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    return-object p0

    .line 61
    :cond_1
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 62
    .line 63
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->q0()J

    .line 64
    .line 65
    .line 66
    move-result-wide v1

    .line 67
    long-to-int v1, v1

    .line 68
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    sget-object v3, Lcom/apple/android/music/library/model/LibraryState;->DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    .line 73
    .line 74
    if-ne v2, v3, :cond_3

    .line 75
    .line 76
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->a0()J

    .line 77
    .line 78
    .line 79
    move-result-wide v2

    .line 80
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->recentsQueryResult:Lcom/apple/android/medialibrary/results/l;

    .line 81
    .line 82
    if-eqz v0, :cond_2

    .line 83
    .line 84
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l;->k()I

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    int-to-long v4, v0

    .line 89
    goto :goto_0

    .line 90
    :cond_2
    const-wide v4, 0x7fffffffffffffffL

    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    :goto_0
    cmp-long v0, v2, v4

    .line 96
    .line 97
    if-lez v0, :cond_3

    .line 98
    .line 99
    const/4 v0, 0x1

    .line 100
    iput-boolean v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->forceRequeryRecentlyDownloads:Z

    .line 101
    .line 102
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getPreviousLibraryStateObserved()Lcom/apple/android/music/library/model/LibraryState;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    iget-boolean v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->forceRequeryRecentlyDownloads:Z

    .line 117
    .line 118
    if-nez v0, :cond_5

    .line 119
    .line 120
    if-eqz v1, :cond_5

    .line 121
    .line 122
    iget v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->svQueryResultVersionNumber:I

    .line 123
    .line 124
    if-ne v0, v1, :cond_5

    .line 125
    .line 126
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->recentsQueryResult:Lcom/apple/android/medialibrary/results/l;

    .line 127
    .line 128
    if-eqz v0, :cond_5

    .line 129
    .line 130
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l;->h()Z

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    if-nez v0, :cond_5

    .line 135
    .line 136
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getPreviousLibraryStateObserved()Lcom/apple/android/music/library/model/LibraryState;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    if-eq v0, v1, :cond_4

    .line 145
    .line 146
    goto :goto_1

    .line 147
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isDownloadedMusicMode()Z

    .line 148
    .line 149
    .line 150
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->recentsQueryResult:Lcom/apple/android/medialibrary/results/l;

    .line 151
    .line 152
    invoke-static {v0}, Lzh/m;->g(Ljava/lang/Object;)LMh/k;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->backgroundWorkerThread:Lzh/l;

    .line 157
    .line 158
    invoke-virtual {v0, p0}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    return-object p0

    .line 163
    :cond_5
    :goto_1
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isDownloadedMusicMode()Z

    .line 164
    .line 165
    .line 166
    const/4 v0, 0x0

    .line 167
    iput-boolean v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->forceRequeryRecentlyDownloads:Z

    .line 168
    .line 169
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isDownloadedMusicMode()Z

    .line 170
    .line 171
    .line 172
    move-result v0

    .line 173
    if-eqz v0, :cond_6

    .line 174
    .line 175
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->setPreviousLibraryStateObserved(Lcom/apple/android/music/library/model/LibraryState;)V

    .line 180
    .line 181
    .line 182
    new-instance v0, Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 183
    .line 184
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isDownloadedMusicMode()Z

    .line 185
    .line 186
    .line 187
    move-result v1

    .line 188
    invoke-direct {v0, v1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;-><init>(Z)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 192
    .line 193
    .line 194
    move-result-object v1

    .line 195
    invoke-virtual {v0, v1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryRecentlyDownloaded(Lcom/apple/android/music/library/model/LibraryState;)Lzh/m;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->backgroundWorkerThread:Lzh/l;

    .line 200
    .line 201
    invoke-virtual {v0, p0}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 202
    .line 203
    .line 204
    move-result-object p0

    .line 205
    return-object p0

    .line 206
    :cond_6
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->setPreviousLibraryStateObserved(Lcom/apple/android/music/library/model/LibraryState;)V

    .line 211
    .line 212
    .line 213
    new-instance v0, Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 214
    .line 215
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isDownloadedMusicMode()Z

    .line 216
    .line 217
    .line 218
    move-result v1

    .line 219
    invoke-direct {v0, v1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;-><init>(Z)V

    .line 220
    .line 221
    .line 222
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 223
    .line 224
    .line 225
    move-result-object v1

    .line 226
    invoke-virtual {v0, v1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryRecentlyAdded(Lcom/apple/android/music/library/model/LibraryState;)Lzh/m;

    .line 227
    .line 228
    .line 229
    move-result-object v0

    .line 230
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->backgroundWorkerThread:Lzh/l;

    .line 231
    .line 232
    invoke-virtual {v0, p0}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 233
    .line 234
    .line 235
    move-result-object p0

    .line 236
    return-object p0
.end method

.method private getSectionHeaderListSingle(Ljava/util/List;)Lzh/m;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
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
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isTablet()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sget-object v1, Lcom/apple/android/music/library/model/LibraryState;->DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    .line 12
    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    invoke-static {p1}, Lzh/m;->g(Ljava/lang/Object;)LMh/k;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_0
    new-instance v0, Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    invoke-direct {v0, v1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;-><init>(Z)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v0, p1, v1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getSectionsToShow(Ljava/util/List;Lcom/apple/android/music/library/model/LibraryState;)Lzh/m;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->backgroundWorkerThread:Lzh/l;

    .line 37
    .line 38
    invoke-virtual {p1, p0}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0
.end method

.method private getUserSelectedSectionHeaders(Z)Ljava/util/List;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)",
            "Ljava/util/List<",
            "Lcom/apple/android/music/library/model/LibrarySections;",
            ">;"
        }
    .end annotation

    const/4 v0, 0x1

    .line 2
    sget-boolean v1, Lja/Y;->N:Z

    if-eqz v1, :cond_0

    sget-object v1, Lja/Y;->M:Ljava/util/List;

    goto :goto_1

    .line 3
    :cond_0
    sget-object v1, Lja/Y;->a:Lja/Y;

    monitor-enter v1

    .line 4
    :try_start_0
    sget-boolean v2, Lja/Y;->N:Z

    if-eqz v2, :cond_1

    sget-object v2, Lja/Y;->M:Ljava/util/List;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v1

    :goto_0
    move-object v1, v2

    goto :goto_1

    :catchall_0
    move-exception p0

    goto/16 :goto_a

    .line 5
    :cond_1
    :try_start_1
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 6
    sget-object v2, LXj/b;->b:LXj/b;

    .line 7
    new-instance v3, Lja/b0;

    const/4 v4, 0x2

    const/4 v5, 0x0

    .line 8
    invoke-direct {v3, v4, v5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    invoke-static {v2, v3}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    .line 10
    sput-object v2, Lja/Y;->M:Ljava/util/List;

    .line 11
    sput-boolean v0, Lja/Y;->N:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 12
    monitor-exit v1

    goto :goto_0

    .line 13
    :goto_1
    iput-object v1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->userSelectedPositionToEnabledList:Ljava/util/List;

    .line 14
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isTablet()Z

    move-result v1

    if-nez v1, :cond_2

    iget-object v1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->userSelectedPositionToEnabledList:Ljava/util/List;

    if-eqz v1, :cond_2

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    invoke-static {}, Lcom/apple/android/music/library/model/LibrarySections;->values()[Lcom/apple/android/music/library/model/LibrarySections;

    move-result-object v2

    array-length v2, v2

    if-eq v1, v2, :cond_2

    .line 15
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->repairLibrarySections()V

    .line 16
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->userSelectedPositionToEnabledList:Ljava/util/List;

    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 17
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->userSelectedPositionToEnabledList:Ljava/util/List;

    const/4 v2, 0x0

    if-nez v1, :cond_b

    .line 18
    new-instance v1, Ljava/util/ArrayList;

    invoke-static {}, Lcom/apple/android/music/library/model/LibrarySections;->values()[Lcom/apple/android/music/library/model/LibrarySections;

    move-result-object v3

    array-length v3, v3

    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 19
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isTablet()Z

    move-result v3

    invoke-static {v3}, Lcom/apple/android/music/library/model/LibrarySections;->getDefaultEnabledSections(Z)Ljava/util/Set;

    move-result-object v3

    .line 20
    invoke-static {}, Lcom/apple/android/music/library/model/LibrarySections;->values()[Lcom/apple/android/music/library/model/LibrarySections;

    move-result-object v4

    array-length v5, v4

    move v6, v2

    :goto_2
    if-ge v6, v5, :cond_a

    aget-object v7, v4, v6

    .line 21
    invoke-interface {v3, v7}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_3

    .line 22
    invoke-virtual {v7, v2}, Lcom/apple/android/music/library/model/LibrarySections;->setEnabled(Z)V

    goto :goto_4

    .line 23
    :cond_3
    sget-object v8, Lcom/apple/android/music/library/model/LibrarySections;->DOWNLOADED:Lcom/apple/android/music/library/model/LibrarySections;

    if-ne v7, v8, :cond_6

    if-nez p1, :cond_5

    .line 24
    iget-boolean v8, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isDownloadsEmpty:Z

    if-nez v8, :cond_5

    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isDownloadedMusicMode()Z

    move-result v8

    if-eqz v8, :cond_4

    goto :goto_3

    .line 25
    :cond_4
    iget-boolean v8, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isDownloadsEmpty:Z

    if-nez v8, :cond_6

    .line 26
    invoke-virtual {v7, v0}, Lcom/apple/android/music/library/model/LibrarySections;->setEnabled(Z)V

    goto :goto_4

    .line 27
    :cond_5
    :goto_3
    invoke-virtual {v7, v2}, Lcom/apple/android/music/library/model/LibrarySections;->setEnabled(Z)V

    .line 28
    :cond_6
    :goto_4
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    move-result-object v8

    sget-object v9, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    if-ne v8, v9, :cond_8

    .line 29
    sget-object v8, Lcom/apple/android/music/library/model/LibrarySections;->MADEFORYOU:Lcom/apple/android/music/library/model/LibrarySections;

    if-ne v7, v8, :cond_7

    .line 30
    invoke-virtual {v7, v2}, Lcom/apple/android/music/library/model/LibrarySections;->setEnabled(Z)V

    .line 31
    :cond_7
    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_5

    .line 32
    :cond_8
    invoke-virtual {v7}, Lcom/apple/android/music/library/model/LibrarySections;->isEnabled()Z

    move-result v8

    if-eqz v8, :cond_9

    .line 33
    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_9
    :goto_5
    add-int/2addr v6, v0

    goto :goto_2

    :cond_a
    return-object v1

    .line 34
    :cond_b
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    move-result-object p1

    sget-object v1, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    if-ne p1, v1, :cond_d

    .line 35
    new-instance p1, Ljava/util/ArrayList;

    invoke-static {}, Lcom/apple/android/music/library/model/LibrarySections;->values()[Lcom/apple/android/music/library/model/LibrarySections;

    move-result-object v0

    array-length v0, v0

    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 36
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->userSelectedPositionToEnabledList:Ljava/util/List;

    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_6
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_c

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/util/Pair;

    .line 37
    iget-object v1, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-static {v1}, Lcom/apple/android/music/library/model/LibrarySections;->getItemAtPosition(I)Lcom/apple/android/music/library/model/LibrarySections;

    move-result-object v1

    .line 38
    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    invoke-virtual {v1, v0}, Lcom/apple/android/music/library/model/LibrarySections;->setEnabled(Z)V

    .line 39
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_6

    :cond_c
    return-object p1

    .line 40
    :cond_d
    new-instance p1, Ljava/util/ArrayList;

    iget-object v1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->userSelectedPositionToEnabledList:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    invoke-direct {p1, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 41
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->userSelectedPositionToEnabledList:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_e
    :goto_7
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_14

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/util/Pair;

    .line 42
    iget-object v4, v3, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    invoke-static {v4}, Lcom/apple/android/music/library/model/LibrarySections;->getItemAtPosition(I)Lcom/apple/android/music/library/model/LibrarySections;

    move-result-object v4

    .line 43
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    move-result-object v5

    sget-object v6, Lcom/apple/android/music/library/model/LibraryState;->NORMAL:Lcom/apple/android/music/library/model/LibraryState;

    if-eq v5, v6, :cond_10

    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    move-result-object v5

    sget-object v6, Lcom/apple/android/music/library/model/LibraryState;->DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    if-ne v5, v6, :cond_f

    goto :goto_8

    :cond_f
    move v5, v2

    goto :goto_9

    :cond_10
    :goto_8
    move v5, v0

    :goto_9
    if-eqz v5, :cond_11

    .line 44
    iget-object v6, v3, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v6, Ljava/lang/Boolean;

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    if-nez v6, :cond_12

    :cond_11
    if-nez v5, :cond_13

    .line 45
    :cond_12
    iget-object v3, v3, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    invoke-virtual {v4, v3}, Lcom/apple/android/music/library/model/LibrarySections;->setEnabled(Z)V

    .line 46
    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_7

    .line 47
    :cond_13
    sget-object v3, Lcom/apple/android/music/library/model/LibrarySections;->DOWNLOADED:Lcom/apple/android/music/library/model/LibrarySections;

    if-ne v4, v3, :cond_e

    invoke-direct {p0, v4}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->shouldShowDownloadedLibrarySection(Lcom/apple/android/music/library/model/LibrarySections;)Z

    move-result v3

    if-eqz v3, :cond_e

    .line 48
    invoke-virtual {v4, v0}, Lcom/apple/android/music/library/model/LibrarySections;->setEnabled(Z)V

    .line 49
    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_7

    :cond_14
    return-object p1

    .line 50
    :goto_a
    monitor-exit v1

    throw p0
.end method

.method private ignoreUpdateEvent(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Lcom/apple/android/music/library/model/LibraryState;->DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    if-ne p0, v0, :cond_0

    .line 9
    .line 10
    return v1

    .line 11
    :cond_0
    iget p0, p1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->a:I

    .line 12
    .line 13
    if-eqz p0, :cond_1

    .line 14
    .line 15
    if-eq p0, v1, :cond_1

    .line 16
    .line 17
    const/4 p1, 0x2

    .line 18
    if-eq p0, p1, :cond_1

    .line 19
    .line 20
    const/4 p1, 0x3

    .line 21
    if-eq p0, p1, :cond_1

    .line 22
    .line 23
    const/16 p1, 0xa

    .line 24
    .line 25
    if-eq p0, p1, :cond_1

    .line 26
    .line 27
    const/16 p1, 0x3c

    .line 28
    .line 29
    if-eq p0, p1, :cond_1

    .line 30
    .line 31
    const/16 p1, 0x65

    .line 32
    .line 33
    if-eq p0, p1, :cond_1

    .line 34
    .line 35
    const/16 p1, 0x13

    .line 36
    .line 37
    if-eq p0, p1, :cond_1

    .line 38
    .line 39
    const/16 p1, 0x14

    .line 40
    .line 41
    if-eq p0, p1, :cond_1

    .line 42
    .line 43
    const/4 p0, 0x0

    .line 44
    return p0

    .line 45
    :cond_1
    return v1
.end method

.method private initBanner(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V
    .locals 2

    .line 1
    iget p0, p2, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->a:I

    .line 2
    .line 3
    const/16 p2, 0x32

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    const/4 v1, 0x1

    .line 7
    if-ne p0, p2, :cond_0

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    move-object p2, p1

    .line 12
    check-cast p2, Lcom/apple/android/music/library/LibraryPrimaryViewModel$e;

    .line 13
    .line 14
    iput-boolean v1, p2, Lcom/apple/android/music/library/LibraryPrimaryViewModel$e;->b:Z

    .line 15
    .line 16
    iput-boolean v0, p2, Lcom/apple/android/music/library/LibraryPrimaryViewModel$e;->d:Z

    .line 17
    .line 18
    :cond_0
    const/4 p2, 0x4

    .line 19
    if-ne p0, p2, :cond_1

    .line 20
    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    check-cast p1, Lcom/apple/android/music/library/LibraryPrimaryViewModel$e;

    .line 24
    .line 25
    iput-boolean v0, p1, Lcom/apple/android/music/library/LibraryPrimaryViewModel$e;->b:Z

    .line 26
    .line 27
    iput-boolean v1, p1, Lcom/apple/android/music/library/LibraryPrimaryViewModel$e;->d:Z

    .line 28
    .line 29
    :cond_1
    return-void
.end method

.method private initializeEmptyLibraryPage()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->enableRefreshLayout(Z)V

    .line 3
    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->recentsQueryResult:Lcom/apple/android/medialibrary/results/l;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-lez v1, :cond_1

    .line 15
    .line 16
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->recentsQueryResultToRelease:Lcom/apple/android/medialibrary/results/l;

    .line 17
    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 21
    .line 22
    .line 23
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->recentsQueryResult:Lcom/apple/android/medialibrary/results/l;

    .line 24
    .line 25
    iput-object v1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->recentsQueryResultToRelease:Lcom/apple/android/medialibrary/results/l;

    .line 26
    .line 27
    iput-object v2, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->recentsQueryResult:Lcom/apple/android/medialibrary/results/l;

    .line 28
    .line 29
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    sget-object v3, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    .line 34
    .line 35
    if-eq v1, v3, :cond_2

    .line 36
    .line 37
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->originaLibrarySections:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 38
    .line 39
    if-eqz v1, :cond_2

    .line 40
    .line 41
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->originaLibrarySections:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 42
    .line 43
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    invoke-static {v1, v3}, Lja/Y;->r(Ljava/util/List;Lcom/apple/android/music/library/model/LibraryState;)V

    .line 48
    .line 49
    .line 50
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getUserSelectedSectionHeaders()Ljava/util/List;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-direct {p0, v1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getMostRecentSectionItems(Ljava/util/List;)Ljava/util/List;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    iput-object v1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->headersListViewModel:Ljava/util/List;

    .line 59
    .line 60
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isTablet()Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_3

    .line 65
    .line 66
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->recyclerViewVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 67
    .line 68
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 69
    .line 70
    invoke-virtual {v1, v3}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isTablet()Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    invoke-direct {p0, v2, v1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->updatePage(Lcom/apple/android/medialibrary/results/l;Z)V

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_3
    iget-boolean v1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->userStatusUpdatedDirtyFlag:Z

    .line 82
    .line 83
    if-eqz v1, :cond_5

    .line 84
    .line 85
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->recentsQueryResultToRelease:Lcom/apple/android/medialibrary/results/l;

    .line 86
    .line 87
    if-eqz v1, :cond_4

    .line 88
    .line 89
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 90
    .line 91
    .line 92
    :cond_4
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isTablet()Z

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    invoke-direct {p0, v2, v1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->updatePage(Lcom/apple/android/medialibrary/results/l;Z)V

    .line 97
    .line 98
    .line 99
    :cond_5
    :goto_0
    invoke-direct {p0, v2, v0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->updatePage(Lcom/apple/android/medialibrary/results/l;Z)V

    .line 100
    .line 101
    .line 102
    return-void
.end method

.method private isTablet()Z
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method private synthetic lambda$initializePage$5(Ljava/lang/Boolean;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->initializeEmptyLibraryPage()V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->removeEmptyState()V

    .line 12
    .line 13
    .line 14
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->loadEntirePageContent()V

    .line 15
    .line 16
    .line 17
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->hideProgressBars()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method private synthetic lambda$loadEntirePageContent$6(Lcom/apple/android/medialibrary/results/l;Ljava/util/List;)Ljava/lang/Boolean;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    if-eqz p1, :cond_1

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->h()Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-nez v2, :cond_1

    .line 10
    .line 11
    iget-object v2, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->recentsQueryResult:Lcom/apple/android/medialibrary/results/l;

    .line 12
    .line 13
    if-eq p1, v2, :cond_2

    .line 14
    .line 15
    iput-object v2, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->recentsQueryResultToRelease:Lcom/apple/android/medialibrary/results/l;

    .line 16
    .line 17
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->recentsQueryResult:Lcom/apple/android/medialibrary/results/l;

    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->l()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    iput v2, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->svQueryResultVersionNumber:I

    .line 24
    .line 25
    if-lez v2, :cond_0

    .line 26
    .line 27
    move v2, v0

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move v2, v1

    .line 30
    :goto_0
    invoke-direct {p0, v2}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->enableRefreshLayout(Z)V

    .line 31
    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    iget-object v2, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->recentsQueryResult:Lcom/apple/android/medialibrary/results/l;

    .line 35
    .line 36
    if-eqz v2, :cond_2

    .line 37
    .line 38
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/results/l;->l()I

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->l()I

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    if-eq v2, v3, :cond_2

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_2
    move v0, v1

    .line 50
    :goto_1
    new-instance v2, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 51
    .line 52
    invoke-direct {v2, p2}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>(Ljava/util/Collection;)V

    .line 53
    .line 54
    .line 55
    iput-object v2, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->originaLibrarySections:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 56
    .line 57
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    sget-object v2, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    .line 62
    .line 63
    if-eq p2, v2, :cond_3

    .line 64
    .line 65
    iget-object p2, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->originaLibrarySections:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 66
    .line 67
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    invoke-static {p2, v2}, Lja/Y;->r(Ljava/util/List;Lcom/apple/android/music/library/model/LibraryState;)V

    .line 72
    .line 73
    .line 74
    :cond_3
    iget-object p2, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->dataSource:Lf9/g;

    .line 75
    .line 76
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isTablet()Z

    .line 80
    .line 81
    .line 82
    move-result p2

    .line 83
    if-nez p2, :cond_6

    .line 84
    .line 85
    iget-object p2, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->dataSource:Lf9/g;

    .line 86
    .line 87
    if-eqz p2, :cond_4

    .line 88
    .line 89
    iget-boolean p2, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->userStatusUpdatedDirtyFlag:Z

    .line 90
    .line 91
    if-eqz p2, :cond_6

    .line 92
    .line 93
    :cond_4
    iget-object p2, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->recentsQueryResultToRelease:Lcom/apple/android/medialibrary/results/l;

    .line 94
    .line 95
    if-eqz p2, :cond_5

    .line 96
    .line 97
    invoke-virtual {p2}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 98
    .line 99
    .line 100
    :cond_5
    iput-boolean v1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->userStatusUpdatedDirtyFlag:Z

    .line 101
    .line 102
    :cond_6
    iget-object p2, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->progressLoaderLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 103
    .line 104
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 105
    .line 106
    invoke-virtual {p2, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    iget-object p2, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->originaLibrarySections:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 110
    .line 111
    invoke-direct {p0, p1, p2, v0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->updatePage(Lcom/apple/android/medialibrary/results/l;Ljava/util/List;Z)V

    .line 112
    .line 113
    .line 114
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 115
    .line 116
    return-object p0
.end method

.method private static synthetic lambda$loadEntirePageContent$7(Ljava/lang/Throwable;)Ljava/lang/Boolean;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 5
    .line 6
    return-object p0
.end method

.method private static synthetic lambda$loadEntirePageContent$8(Ljava/lang/Boolean;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    return-void
.end method

.method private synthetic lambda$onStart$10(Lw6/c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->onCloudServiceUpdate(Lw6/c;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private lambda$onStart$9(Ljava/lang/Boolean;)Lzh/j;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 6
    .line 7
    iget-object p1, p1, Lcom/apple/android/medialibrary/library/a;->r:LXh/b;

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->backgroundWorkerThread:Lzh/l;

    .line 10
    .line 11
    invoke-virtual {p1, p0}, Lzh/i;->i(Lzh/l;)LKh/p;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method private synthetic lambda$refresh$0(Lcom/apple/android/medialibrary/results/SVMediaError;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->isRefreshingLibrary:Z

    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->refreshLayoutIsRefreshingMutableLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 5
    .line 6
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private synthetic lambda$refresh$1(Ljava/lang/Throwable;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->isRefreshingLibrary:Z

    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->refreshLayoutIsRefreshingMutableLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 5
    .line 6
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private synthetic lambda$refreshHeaders$2()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getUserSelectedSectionHeaders()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, v0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getMostRecentSectionItems(Ljava/util/List;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method private synthetic lambda$refreshHeaders$3(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->headersListViewModel:Ljava/util/List;

    .line 2
    .line 3
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->headersListViewModel:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {p0, p1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->generateHeadersListDataSource(Ljava/util/List;)Lf9/a;

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->headersListDataSource:Lf9/a;

    .line 9
    .line 10
    invoke-direct {p0, p1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->notifyHeaderChanged(Lf9/a;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private static synthetic lambda$refreshHeaders$4(Ljava/lang/Throwable;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    return-void
.end method

.method private lambda$refreshRecentlyAddedOnly$11(Lcom/apple/android/medialibrary/results/l;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->h()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_2

    .line 8
    .line 9
    new-instance v0, Lf9/g;

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    iget-object v2, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->headersListDataSource:Lf9/a;

    .line 16
    .line 17
    iget-object v3, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->dataSource:Lf9/g;

    .line 18
    .line 19
    if-nez v3, :cond_0

    .line 20
    .line 21
    const/4 v3, 0x0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object v3, v3, Lf9/g;->y:Lcom/apple/android/music/common/w0;

    .line 24
    .line 25
    :goto_0
    invoke-direct {v0, v1, p1, v2, v3}, Lf9/g;-><init>(Landroid/content/Context;Lcom/apple/android/medialibrary/results/l;Lf9/a;Lcom/apple/android/music/common/w0;)V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->dataSource:Lf9/g;

    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isDownloadedMusicMode()Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    iget-object v0, v0, Lf9/g;->e:Lcom/apple/android/music/common/w0;

    .line 35
    .line 36
    const/4 v1, 0x1

    .line 37
    xor-int/2addr p1, v1

    .line 38
    iput-boolean p1, v0, Lcom/apple/android/music/common/w0;->b:Z

    .line 39
    .line 40
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->dataSource:Lf9/g;

    .line 41
    .line 42
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    sget-object v2, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    .line 47
    .line 48
    if-ne v0, v2, :cond_1

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_1
    const/4 v1, 0x0

    .line 52
    :goto_1
    invoke-virtual {p1, v1}, Lf9/g;->v(Z)V

    .line 53
    .line 54
    .line 55
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->indexForLeftRightSpacingLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 56
    .line 57
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->dataSource:Lf9/g;

    .line 58
    .line 59
    invoke-virtual {p0}, Lf9/g;->r()I

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-virtual {p1, p0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    :cond_2
    return-void
.end method

.method private loadEntirePageContent()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->mainDataSourceMutableLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->progressLoaderLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 17
    .line 18
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getRecentsQuerySingle()Lzh/m;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getUserSelectedSectionHeaders()Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-direct {p0, v1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getSectionHeaderListSingle(Ljava/util/List;)Lzh/m;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    iget-object v2, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->backgroundWorkerThread:Lzh/l;

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    new-instance v2, LJ4/P2;

    .line 42
    .line 43
    invoke-direct {v2, p0}, LJ4/P2;-><init>(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    .line 48
    .line 49
    invoke-static {v0, v1, v2}, Lzh/m;->m(Lzh/m;Lzh/m;LDh/c;)Lzh/m;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    new-instance v1, LHd/a;

    .line 54
    .line 55
    const/4 v2, 0x6

    .line 56
    invoke-direct {v1, v2}, LHd/a;-><init>(I)V

    .line 57
    .line 58
    .line 59
    new-instance v2, LMh/n;

    .line 60
    .line 61
    invoke-direct {v2, v0, v1}, LMh/n;-><init>(Lzh/m;LDh/g;)V

    .line 62
    .line 63
    .line 64
    new-instance v0, LHd/b;

    .line 65
    .line 66
    const/4 v1, 0x7

    .line 67
    invoke-direct {v0, v1}, LHd/b;-><init>(I)V

    .line 68
    .line 69
    .line 70
    new-instance v1, Lcom/apple/android/music/common/D0;

    .line 71
    .line 72
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v1}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-virtual {v2, v0, v1}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->compositeDisposable:LAh/a;

    .line 84
    .line 85
    invoke-virtual {p0, v0}, LAh/a;->c(LAh/b;)Z

    .line 86
    .line 87
    .line 88
    return-void
.end method

.method public static synthetic n(Lcom/apple/android/music/library/LibraryPrimaryViewModel;Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->lambda$initializePage$5(Ljava/lang/Boolean;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private notifyAllDataChanged(Lf9/g;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->notifyAllDataChanged(Lf9/g;Z)V

    return-void
.end method

.method private notifyAllDataChanged(Lf9/g;Z)V
    .locals 2

    .line 2
    new-instance v0, Lcom/apple/android/music/library/LibraryPrimaryViewModel$f;

    invoke-virtual {p1}, Lf9/g;->clone()Lcom/apple/android/music/model/CollectionItemView;

    move-result-object p1

    check-cast p1, Lf9/g;

    invoke-direct {v0, p1, p2}, Lcom/apple/android/music/library/LibraryPrimaryViewModel$f;-><init>(Lcom/apple/android/music/common/w0;Z)V

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getShowErrorLiveData()Landroidx/lifecycle/MutableLiveData;

    move-result-object p1

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {p1, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->restoreDisplayOfflineBanner()V

    .line 5
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->mainDataSourceMutableLiveData:Landroidx/lifecycle/MutableLiveData;

    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 6
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isTablet()Z

    move-result p1

    if-eqz p1, :cond_0

    .line 7
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->headersListDataSource:Lf9/a;

    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->notifyHeaderChanged(Lf9/a;Z)V

    :cond_0
    return-void
.end method

.method private notifyHeaderChanged(Lf9/a;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->notifyHeaderChanged(Lf9/a;Z)V

    return-void
.end method

.method private notifyHeaderChanged(Lf9/a;Z)V
    .locals 1

    if-eqz p1, :cond_0

    .line 2
    new-instance v0, Lcom/apple/android/music/library/LibraryPrimaryViewModel$f;

    invoke-virtual {p1}, Lcom/apple/android/music/common/w0;->clone()Lcom/apple/android/music/model/CollectionItemView;

    move-result-object p1

    check-cast p1, Lf9/a;

    invoke-direct {v0, p1, p2}, Lcom/apple/android/music/library/LibraryPrimaryViewModel$f;-><init>(Lcom/apple/android/music/common/w0;Z)V

    .line 3
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->headerSourceMutableLiveData:Landroidx/lifecycle/MutableLiveData;

    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 4
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isEditButtonEnabledLiveData:Landroidx/lifecycle/MutableLiveData;

    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void
.end method

.method public static synthetic o(Lcom/apple/android/music/library/LibraryPrimaryViewModel;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->lambda$refreshHeaders$3(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic p(Lcom/apple/android/music/library/LibraryPrimaryViewModel;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->lambda$refreshHeaders$2()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic q(Lcom/apple/android/music/library/LibraryPrimaryViewModel;Lw6/c;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->lambda$onStart$10(Lw6/c;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic r(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->lambda$refreshHeaders$4(Ljava/lang/Throwable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private refreshActionBarTitle()V
    .locals 0

    .line 1
    return-void
.end method

.method private removeLoadingBanner()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->dataSource:Lf9/g;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/g;->removeItemAt(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private repairLibrarySections()V
    .locals 8

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    move v2, v1

    .line 8
    :goto_0
    iget-object v3, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->userSelectedPositionToEnabledList:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    if-ge v2, v3, :cond_0

    .line 15
    .line 16
    iget-object v3, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->userSelectedPositionToEnabledList:Ljava/util/List;

    .line 17
    .line 18
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    check-cast v3, Landroid/util/Pair;

    .line 23
    .line 24
    iget-object v3, v3, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v3, Ljava/lang/Integer;

    .line 27
    .line 28
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    add-int/lit8 v2, v2, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    invoke-static {}, Lcom/apple/android/music/library/model/LibrarySections;->values()[Lcom/apple/android/music/library/model/LibrarySections;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    array-length v3, v2

    .line 39
    :goto_1
    if-ge v1, v3, :cond_2

    .line 40
    .line 41
    aget-object v4, v2, v1

    .line 42
    .line 43
    invoke-virtual {v4}, Lcom/apple/android/music/library/model/LibrarySections;->getPosition()I

    .line 44
    .line 45
    .line 46
    move-result v5

    .line 47
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v5

    .line 55
    if-nez v5, :cond_1

    .line 56
    .line 57
    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v4}, Lcom/apple/android/music/library/model/LibrarySections;->getPosition()I

    .line 61
    .line 62
    .line 63
    const/4 v5, 0x1

    .line 64
    invoke-virtual {v4, v5}, Lcom/apple/android/music/library/model/LibrarySections;->setEnabled(Z)V

    .line 65
    .line 66
    .line 67
    iget-object v5, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->userSelectedPositionToEnabledList:Ljava/util/List;

    .line 68
    .line 69
    new-instance v6, Landroid/util/Pair;

    .line 70
    .line 71
    invoke-virtual {v4}, Lcom/apple/android/music/library/model/LibrarySections;->getPosition()I

    .line 72
    .line 73
    .line 74
    move-result v4

    .line 75
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    sget-object v7, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 80
    .line 81
    invoke-direct {v6, v4, v7}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    invoke-interface {v5, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_2
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->userSelectedPositionToEnabledList:Ljava/util/List;

    .line 91
    .line 92
    invoke-static {p0}, Lja/Y;->y(Ljava/util/List;)V

    .line 93
    .line 94
    .line 95
    return-void
.end method

.method public static synthetic s(Ljava/lang/Throwable;)Ljava/lang/Boolean;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->lambda$loadEntirePageContent$7(Ljava/lang/Throwable;)Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private shouldRegisterCloudServiceUpdateListener()Z
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isTablet()Z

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
    return v1

    .line 9
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->cloudEventDisposable:LAh/b;

    .line 10
    .line 11
    if-eqz p0, :cond_2

    .line 12
    .line 13
    invoke-interface {p0}, LAh/b;->e()Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-eqz p0, :cond_1

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    return v1

    .line 21
    :cond_2
    :goto_0
    const/4 p0, 0x1

    .line 22
    return p0
.end method

.method private shouldShowDownloadedLibrarySection(Lcom/apple/android/music/library/model/LibrarySections;)Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/apple/android/music/library/model/LibraryState;->NORMAL:Lcom/apple/android/music/library/model/LibraryState;

    .line 6
    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sget-object v1, Lcom/apple/android/music/library/model/LibraryState;->DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    .line 14
    .line 15
    if-ne v0, v1, :cond_1

    .line 16
    .line 17
    :cond_0
    sget-object v0, Lcom/apple/android/music/library/model/LibrarySections;->DOWNLOADED:Lcom/apple/android/music/library/model/LibrarySections;

    .line 18
    .line 19
    if-ne p1, v0, :cond_1

    .line 20
    .line 21
    sget-object p1, Lja/Y;->a:Lja/Y;

    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    invoke-static {}, Lja/Y;->j()Lja/E0;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 31
    .line 32
    sget-object v1, Lja/Y;->c:LO2/e$a;

    .line 33
    .line 34
    invoke-virtual {p1, v1, v0}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    check-cast p1, Ljava/lang/Boolean;

    .line 39
    .line 40
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    if-nez p1, :cond_1

    .line 45
    .line 46
    iget-boolean p1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isDownloadsEmpty:Z

    .line 47
    .line 48
    if-nez p1, :cond_1

    .line 49
    .line 50
    iget-boolean p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isLibraryEmpty:Z

    .line 51
    .line 52
    if-nez p0, :cond_1

    .line 53
    .line 54
    const/4 p0, 0x1

    .line 55
    return p0

    .line 56
    :cond_1
    const/4 p0, 0x0

    .line 57
    return p0
.end method

.method public static synthetic t(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->lambda$loadEntirePageContent$8(Ljava/lang/Boolean;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic u(Lcom/apple/android/music/library/LibraryPrimaryViewModel;Lcom/apple/android/medialibrary/results/l;Ljava/util/List;)Ljava/lang/Boolean;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->lambda$loadEntirePageContent$6(Lcom/apple/android/medialibrary/results/l;Ljava/util/List;)Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private updatePage(Lcom/apple/android/medialibrary/results/l;Ljava/util/List;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/medialibrary/results/l;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/library/model/LibrarySections;",
            ">;Z)V"
        }
    .end annotation

    .line 3
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->createDataSourceForPage(Lcom/apple/android/medialibrary/results/l;Ljava/util/List;Z)V

    return-void
.end method

.method private updatePage(Lcom/apple/android/medialibrary/results/l;Z)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    move-result-object v0

    sget-object v1, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    if-ne v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-direct {p0, v0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getUserSelectedSectionHeaders(Z)Ljava/util/List;

    move-result-object v0

    invoke-direct {p0, p1, v0, p2}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->createDataSourceForPage(Lcom/apple/android/medialibrary/results/l;Ljava/util/List;Z)V

    return-void
.end method

.method private updatePageForEditMode()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getUserSelectedSectionHeaders()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, v0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getSectionHeaderListSingle(Ljava/util/List;)Lzh/m;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->backgroundWorkerThread:Lzh/l;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    new-instance v1, Lcom/apple/android/music/library/LibraryPrimaryViewModel$d;

    .line 16
    .line 17
    invoke-direct {v1, p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel$d;-><init>(Lcom/apple/android/music/library/LibraryPrimaryViewModel;)V

    .line 18
    .line 19
    .line 20
    sget-object p0, LFh/a;->e:LFh/a$j;

    .line 21
    .line 22
    invoke-virtual {v0, v1, p0}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method private updatePersistedSections()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->dataSource:Lf9/g;

    .line 2
    .line 3
    iget-object v0, v0, Lf9/g;->g:Lcom/apple/android/music/common/w0;

    .line 4
    .line 5
    instance-of v1, v0, Lf9/a;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    move-object v0, v2

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    check-cast v0, Lf9/a;

    .line 13
    .line 14
    :goto_0
    if-nez v0, :cond_1

    .line 15
    .line 16
    return-void

    .line 17
    :cond_1
    new-instance v0, Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 20
    .line 21
    .line 22
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->dataSource:Lf9/g;

    .line 23
    .line 24
    iget-object p0, p0, Lf9/g;->g:Lcom/apple/android/music/common/w0;

    .line 25
    .line 26
    instance-of v1, p0, Lf9/a;

    .line 27
    .line 28
    if-nez v1, :cond_2

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_2
    move-object v2, p0

    .line 32
    check-cast v2, Lf9/a;

    .line 33
    .line 34
    :goto_1
    invoke-virtual {v2}, Lf9/a;->o()Ljava/util/List;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    check-cast p0, Ljava/util/ArrayList;

    .line 39
    .line 40
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_3

    .line 49
    .line 50
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    check-cast v1, Ljava/lang/Integer;

    .line 55
    .line 56
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    invoke-static {v1}, Lcom/apple/android/music/library/model/LibrarySections;->getItemAtPosition(I)Lcom/apple/android/music/library/model/LibrarySections;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_3
    sget-object p0, Lcom/apple/android/music/library/model/LibraryState;->NORMAL:Lcom/apple/android/music/library/model/LibraryState;

    .line 69
    .line 70
    invoke-static {v0, p0}, Lja/Y;->r(Ljava/util/List;Lcom/apple/android/music/library/model/LibraryState;)V

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method private updateSubscriptionUpsellButton()V
    .locals 0

    .line 1
    return-void
.end method

.method private updateUpsellButton()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic v(Lcom/apple/android/music/library/LibraryPrimaryViewModel;Ljava/lang/Boolean;)Lzh/j;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->lambda$onStart$9(Ljava/lang/Boolean;)Lzh/j;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic w(Lcom/apple/android/music/library/LibraryPrimaryViewModel;Lcom/apple/android/medialibrary/results/l;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->lambda$refreshRecentlyAddedOnly$11(Lcom/apple/android/medialibrary/results/l;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic x(Lcom/apple/android/music/library/LibraryPrimaryViewModel;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->lambda$refresh$1(Ljava/lang/Throwable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic y(Lcom/apple/android/music/library/LibraryPrimaryViewModel;Lcom/apple/android/medialibrary/results/SVMediaError;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->lambda$refresh$0(Lcom/apple/android/medialibrary/results/SVMediaError;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static bridge synthetic z(Lcom/apple/android/music/library/LibraryPrimaryViewModel;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isDownloadsEmpty:Z

    .line 2
    .line 3
    return p0
.end method


# virtual methods
.method public commitChangesToLibraryHeader()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->dataSource:Lf9/g;

    .line 2
    .line 3
    iget-object v0, v0, Lf9/g;->g:Lcom/apple/android/music/common/w0;

    .line 4
    .line 5
    instance-of v1, v0, Lf9/a;

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    check-cast v0, Lf9/a;

    .line 12
    .line 13
    :goto_0
    invoke-virtual {v0}, Lf9/a;->n()Ljava/util/ArrayList;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->userSelectedPositionToEnabledList:Ljava/util/List;

    .line 18
    .line 19
    invoke-static {v0}, Lja/Y;->y(Ljava/util/List;)V

    .line 20
    .line 21
    .line 22
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->updatePersistedSections()V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public configurePageTopUI()V
    .locals 3

    .line 1
    invoke-static {}, LA/b;->g()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_2

    .line 7
    .line 8
    sget-object v0, LQb/a;->a:LQb/a;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    invoke-static {}, LQb/a;->j()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    invoke-static {}, Lja/Y;->g()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isDownloadedMusicMode()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_0

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isAddMusicToPlaylistMode()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->refreshActionBarTitle()V

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->viewPagerTabsColorLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 41
    .line 42
    const v2, 0x7f0603f0

    .line 43
    .line 44
    .line 45
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {v0, v2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->refreshActionBarTitle()V

    .line 54
    .line 55
    .line 56
    const/4 v0, 0x1

    .line 57
    invoke-direct {p0, v0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->enableRefreshLayout(Z)V

    .line 58
    .line 59
    .line 60
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->viewPagerTabsColorLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 61
    .line 62
    const v2, 0x7f060031

    .line 63
    .line 64
    .line 65
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    invoke-virtual {v0, v2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_2
    invoke-direct {p0, v1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->enableRefreshLayout(Z)V

    .line 74
    .line 75
    .line 76
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->updateViewLibraryStatus()V

    .line 77
    .line 78
    .line 79
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-virtual {v0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-interface {v0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->isLoggedIn()Z

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    if-nez v0, :cond_3

    .line 92
    .line 93
    sget-object v0, LQb/a;->a:LQb/a;

    .line 94
    .line 95
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 96
    .line 97
    .line 98
    invoke-static {}, LQb/a;->j()Z

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    if-nez v0, :cond_3

    .line 103
    .line 104
    invoke-direct {p0, v1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->enableRefreshLayout(Z)V

    .line 105
    .line 106
    .line 107
    :cond_3
    return-void
.end method

.method public getCanViewLibraryLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->canViewLibraryLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->libraryViewModel:Lcom/apple/android/music/library/model/LibraryViewModel;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/library/model/LibraryViewModel;->getLibraryStateLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/android/music/library/model/LibraryState;

    .line 12
    .line 13
    return-object p0
.end method

.method public getEditPlaylistSessionTrackCount()I
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getPlaylistSession()LJ6/f;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    return p0

    .line 9
    :cond_0
    invoke-interface {p0}, LJ6/f;->numOfItems()I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public getHeaderLinkTextLiveData()Landroidx/lifecycle/MutableLiveData;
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
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->headerLinkTextLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getHeaderSourceMutableLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/library/LibraryPrimaryViewModel$f<",
            "Lf9/a;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->headerSourceMutableLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getIndexForLeftRightSpacingLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->indexForLeftRightSpacingLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getIsEditButtonEnabledLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isEditButtonEnabledLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getMainDataSourceMutableLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/library/LibraryPrimaryViewModel$f<",
            "Lf9/g;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->mainDataSourceMutableLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getOriginaLibrarySections()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/library/model/LibrarySections;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->originaLibrarySections:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPlaylistSession()LJ6/f;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->activityLevelAttributesReaderWriterInterface:Lcom/apple/android/music/viewmodel/b;

    .line 2
    .line 3
    const/16 v0, 0x20

    .line 4
    .line 5
    const-class v1, LJ6/f;

    .line 6
    .line 7
    invoke-interface {p0, v0, v1}, Lcom/apple/android/music/viewmodel/a;->getAttributeValue(ILjava/lang/Class;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, LJ6/f;

    .line 12
    .line 13
    return-object p0
.end method

.method public getPlaylistTrackCount()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->playlistTrackCount:I

    .line 2
    .line 3
    return p0
.end method

.method public getPreviousLibraryStateObserved()Lcom/apple/android/music/library/model/LibraryState;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->libraryViewModel:Lcom/apple/android/music/library/model/LibraryViewModel;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/library/model/LibraryViewModel;->getPreviousLibraryStateObserved()Lcom/apple/android/music/library/model/LibraryState;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getProgressLoaderLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->progressLoaderLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getRecyclerViewVisibleLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->recyclerViewVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getRefreshLayoutEnabledLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->refreshLayoutEnabledLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getRefreshLayoutIsRefreshingMutableLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->refreshLayoutIsRefreshingMutableLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getShouldFinishAppLiveData()Lcom/apple/android/music/viewmodel/DisposableEventObservable;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/apple/android/music/viewmodel/DisposableEventObservable<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->shouldFinishAppLiveData:Lcom/apple/android/music/viewmodel/DisposableEventObservable;

    .line 2
    .line 3
    return-object p0
.end method

.method public getUserSelectedSectionHeaders()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/library/model/LibrarySections;",
            ">;"
        }
    .end annotation

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getUserSelectedSectionHeaders(Z)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method public getViewPagerTabsColorLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->viewPagerTabsColorLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public hideEditModeState()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->headerLinkTextLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    const v1, 0x7f14059e

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    invoke-direct {p0, v0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->enableRefreshLayout(Z)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->dataSource:Lf9/g;

    .line 18
    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    iget-object v0, v0, Lf9/g;->g:Lcom/apple/android/music/common/w0;

    .line 23
    .line 24
    instance-of v1, v0, Lf9/a;

    .line 25
    .line 26
    if-nez v1, :cond_1

    .line 27
    .line 28
    const/4 v0, 0x0

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    check-cast v0, Lf9/a;

    .line 31
    .line 32
    :goto_0
    if-nez v0, :cond_2

    .line 33
    .line 34
    :goto_1
    return-void

    .line 35
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->updateDataSourceForEditMode()V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public hideRefreshAnimation()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->refreshLayoutIsRefreshingMutableLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public ignoreAllLibraryImportUpdates(Z)V
    .locals 1

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->ignoreAllLibraryImportUpdates:Z

    .line 2
    .line 3
    new-instance p1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-direct {p1, v0}, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;-><init>(I)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->refreshLoadingStatusBanner(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public initUI()V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->configurePageTopUI()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    sget-object v1, LQb/a;->a:LQb/a;

    .line 9
    .line 10
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    invoke-static {}, LQb/a;->h()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    iput-boolean v1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isUserEnabled:Z

    .line 18
    .line 19
    invoke-static {}, LA/b;->g()Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    iget-boolean v2, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isUserEnabled:Z

    .line 24
    .line 25
    const/4 v3, 0x0

    .line 26
    if-eqz v1, :cond_7

    .line 27
    .line 28
    if-eqz v2, :cond_7

    .line 29
    .line 30
    if-nez v0, :cond_0

    .line 31
    .line 32
    const/4 v0, 0x0

    .line 33
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->showErrorView(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 38
    .line 39
    iget-object v1, v0, Lcom/apple/android/medialibrary/library/a;->k:Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 40
    .line 41
    if-eqz v1, :cond_3

    .line 42
    .line 43
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->E()Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-nez v1, :cond_3

    .line 48
    .line 49
    iget-object v1, v0, Lcom/apple/android/medialibrary/library/a;->k:Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 50
    .line 51
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    iget-object v1, v0, Lcom/apple/android/medialibrary/library/a;->k:Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 59
    .line 60
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    sget-object v2, Lcom/apple/android/medialibrary/results/SVMediaError$a;->DeviceOutOfMemory:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 65
    .line 66
    if-ne v1, v2, :cond_1

    .line 67
    .line 68
    invoke-virtual {p0, v2}, Lcom/apple/android/music/library/LibraryBaseViewModel;->showErrorView(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V

    .line 69
    .line 70
    .line 71
    return-void

    .line 72
    :cond_1
    iget-object v1, v0, Lcom/apple/android/medialibrary/library/a;->k:Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 73
    .line 74
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    sget-object v2, Lcom/apple/android/medialibrary/results/SVMediaError$a;->Unknown:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 79
    .line 80
    if-ne v1, v2, :cond_2

    .line 81
    .line 82
    iget-object v0, v0, Lcom/apple/android/medialibrary/library/a;->k:Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 83
    .line 84
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->showErrorView(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V

    .line 89
    .line 90
    .line 91
    return-void

    .line 92
    :cond_2
    invoke-virtual {p0, v3}, Lcom/apple/android/music/library/LibraryBaseViewModel;->showErrorView(Z)V

    .line 93
    .line 94
    .line 95
    return-void

    .line 96
    :cond_3
    invoke-static {}, LF9/o;->t()Z

    .line 97
    .line 98
    .line 99
    move-result v1

    .line 100
    const/4 v2, 0x1

    .line 101
    if-eqz v1, :cond_4

    .line 102
    .line 103
    iget-object v0, v0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 104
    .line 105
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->hideProgressBars()V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->showContent()V

    .line 112
    .line 113
    .line 114
    invoke-static {v2}, Lja/Y;->x(Z)V

    .line 115
    .line 116
    .line 117
    return-void

    .line 118
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getLatestUpdateEvent()Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->canLoadContent()Z

    .line 126
    .line 127
    .line 128
    move-result v1

    .line 129
    if-nez v1, :cond_5

    .line 130
    .line 131
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->showContent()V

    .line 132
    .line 133
    .line 134
    return-void

    .line 135
    :cond_5
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->libraryProgressLoaderVisibileLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 136
    .line 137
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 138
    .line 139
    invoke-virtual {v1, v4}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->libraryProgressLoaderisIndeterminateLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 143
    .line 144
    invoke-virtual {v1, v4}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getLatestUpdateEvent()Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

    .line 148
    .line 149
    .line 150
    move-result-object v1

    .line 151
    if-nez v1, :cond_6

    .line 152
    .line 153
    iget-object v0, v0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 154
    .line 155
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getStatusTextToDisplay(Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    invoke-virtual {p0, v2, v0, v3}, Lcom/apple/android/music/library/LibraryBaseViewModel;->updateMainLoader(ZLjava/lang/String;I)V

    .line 160
    .line 161
    .line 162
    return-void

    .line 163
    :cond_6
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getLatestUpdateEvent()Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->updateMainLoaderWithEvent(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V

    .line 168
    .line 169
    .line 170
    return-void

    .line 171
    :cond_7
    invoke-static {}, Lja/a1;->h()Lcom/apple/android/music/model/subscription/MusicReason;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    sget-object v1, Lcom/apple/android/music/model/subscription/MusicReason;->INVALID_TOKEN:Lcom/apple/android/music/model/subscription/MusicReason;

    .line 176
    .line 177
    if-ne v0, v1, :cond_8

    .line 178
    .line 179
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->showExpiredTokenErrorView()V

    .line 180
    .line 181
    .line 182
    invoke-virtual {p0, v3}, Lcom/apple/android/music/library/LibraryBaseViewModel;->showErrorView(Z)V

    .line 183
    .line 184
    .line 185
    return-void

    .line 186
    :cond_8
    invoke-static {v3}, Lja/Y;->x(Z)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->hideProgressBars()V

    .line 190
    .line 191
    .line 192
    iget-boolean v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->upsellMode:Z

    .line 193
    .line 194
    if-nez v0, :cond_9

    .line 195
    .line 196
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->showUpsellContent()V

    .line 197
    .line 198
    .line 199
    return-void

    .line 200
    :cond_9
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->dataSource:Lf9/g;

    .line 201
    .line 202
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->updateSubscriptionUpsellButton()V

    .line 206
    .line 207
    .line 208
    return-void
.end method

.method public initializePage()V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->checkForEmptyLibraryObs()Lzh/m;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LI3/F;

    .line 6
    .line 7
    const/4 v2, 0x6

    .line 8
    invoke-direct {v1, p0, v2}, LI3/F;-><init>(Ljava/lang/Object;I)V

    .line 9
    .line 10
    .line 11
    new-instance v2, Lcom/apple/android/music/common/D0;

    .line 12
    .line 13
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v2}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v0, v1, v2}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->compositeDisposable:LAh/a;

    .line 25
    .line 26
    invoke-virtual {p0, v0}, LAh/a;->c(LAh/b;)Z

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public isAddMusicToPlaylistMode()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->activityLevelAttributesReaderWriterInterface:Lcom/apple/android/music/viewmodel/b;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return p0

    .line 7
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-static {p0}, Lcom/apple/android/music/library/model/LibraryStateInterpretor;->generateState(Lcom/apple/android/music/library/model/LibraryState;)Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;->isAddMusicMode()Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0
.end method

.method public isDownloadedMusicMode()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->activityLevelAttributesReaderWriterInterface:Lcom/apple/android/music/viewmodel/b;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return p0

    .line 7
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-static {p0}, Lcom/apple/android/music/library/model/LibraryStateInterpretor;->generateState(Lcom/apple/android/music/library/model/LibraryState;)Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;->isDownloadMode()Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0
.end method

.method public needsUpdate()Z
    .locals 5

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-boolean v1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->shouldRefreshLibraryOnRevisionUpdate:Z

    .line 6
    .line 7
    if-nez v1, :cond_1

    .line 8
    .line 9
    iget p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->svQueryResultVersionNumber:I

    .line 10
    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    int-to-long v1, p0

    .line 16
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->q0()J

    .line 19
    .line 20
    .line 21
    move-result-wide v3

    .line 22
    cmp-long p0, v1, v3

    .line 23
    .line 24
    if-eqz p0, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 p0, 0x0

    .line 28
    return p0

    .line 29
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 30
    return p0
.end method

.method public onCleared()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->onCleared()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->compositeDisposable:LAh/a;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, LAh/a;->d()V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->dataSource:Lf9/g;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0}, Lf9/g;->release()V

    .line 16
    .line 17
    .line 18
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->recentsQueryResult:Lcom/apple/android/medialibrary/results/l;

    .line 19
    .line 20
    if-eqz v0, :cond_2

    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 23
    .line 24
    .line 25
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->recentsQueryResultToRelease:Lcom/apple/android/medialibrary/results/l;

    .line 26
    .line 27
    if-eqz v0, :cond_3

    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 30
    .line 31
    .line 32
    const/4 v0, 0x0

    .line 33
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->recentsQueryResultToRelease:Lcom/apple/android/medialibrary/results/l;

    .line 34
    .line 35
    :cond_3
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->compositeDisposable:LAh/a;

    .line 36
    .line 37
    invoke-virtual {p0}, LAh/a;->d()V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public onCloudServiceUpdate(Lw6/c;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->needsUpdate()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object p1, p1, Lw6/c;->a:Lw6/c$a;

    .line 6
    .line 7
    sget-object v1, Lw6/c$a;->REVISION_NUMBER_UPDATE:Lw6/c$a;

    .line 8
    .line 9
    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    iput-boolean p1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->shouldRefreshLibraryOnRevisionUpdate:Z

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->initializePage()V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public onMediaLibraryStateUpdate(Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;)V
    .locals 0

    .line 1
    iget-boolean p1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->upsellMode:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    iput-boolean p1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->upsellMode:Z

    .line 7
    .line 8
    const/4 p1, 0x1

    .line 9
    iput-boolean p1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->userStatusUpdatedDirtyFlag:Z

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->initUI()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public onRemoveFromLibrarySuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->shouldRefreshLibraryOnRevisionUpdate:Z

    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->canLoadContent()Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->initializePage()V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public onSetOfflineAvailableSuccessMLEvent(Lcom/apple/android/music/medialibrary/events/SetOfflineAvailableSuccessMLEvent;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    sget-object v0, Lcom/apple/android/music/library/model/LibraryState;->DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    if-ne p1, v0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    sget-object v0, Lcom/apple/android/music/library/model/LibraryState;->NORMAL:Lcom/apple/android/music/library/model/LibraryState;

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    if-ne p1, v0, :cond_2

    .line 19
    .line 20
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->userSelectedPositionToEnabledList:Ljava/util/List;

    .line 21
    .line 22
    if-eqz p1, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getUserSelectedSectionHeaders()Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    sget-object v0, Lcom/apple/android/music/library/model/LibrarySections;->DOWNLOADED:Lcom/apple/android/music/library/model/LibrarySections;

    .line 29
    .line 30
    invoke-interface {p1, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_2

    .line 35
    .line 36
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->originaLibrarySections:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 37
    .line 38
    if-eqz p1, :cond_2

    .line 39
    .line 40
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->originaLibrarySections:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 41
    .line 42
    sget-object v0, Lcom/apple/android/music/library/model/LibrarySections;->DOWNLOADED:Lcom/apple/android/music/library/model/LibrarySections;

    .line 43
    .line 44
    invoke-virtual {p1, v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->contains(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    if-nez p1, :cond_2

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    move v1, v2

    .line 52
    :goto_0
    if-eqz v1, :cond_3

    .line 53
    .line 54
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->initializePage()V

    .line 55
    .line 56
    .line 57
    :cond_3
    return-void
.end method

.method public onStart()V
    .locals 7

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->onStart()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->upsellMode:Z

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->originaLibrarySections:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 15
    .line 16
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->originaLibrarySections:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 20
    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    sget-object v2, Lcom/apple/android/music/library/model/LibraryState;->ADD_MUSIC_TO_PLAYLIST:Lcom/apple/android/music/library/model/LibraryState;

    .line 28
    .line 29
    if-eq v1, v2, :cond_0

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    sget-object v2, Lcom/apple/android/music/library/model/LibraryState;->ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    .line 36
    .line 37
    if-ne v1, v2, :cond_1

    .line 38
    .line 39
    :cond_0
    return-void

    .line 40
    :cond_1
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->shouldRegisterCloudServiceUpdateListener()Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_2

    .line 45
    .line 46
    sget-object v1, Lcom/apple/android/medialibrary/library/a;->F:LXh/c;

    .line 47
    .line 48
    new-instance v2, LI3/w;

    .line 49
    .line 50
    const/4 v3, 0x2

    .line 51
    invoke-direct {v2, p0, v3}, LI3/w;-><init>(Ljava/lang/Object;I)V

    .line 52
    .line 53
    .line 54
    const v3, 0x7fffffff

    .line 55
    .line 56
    .line 57
    invoke-virtual {v1, v2, v3}, Lzh/i;->g(LDh/g;I)Lzh/i;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    new-instance v2, LI3/x;

    .line 62
    .line 63
    const/4 v3, 0x4

    .line 64
    invoke-direct {v2, p0, v3}, LI3/x;-><init>(Ljava/lang/Object;I)V

    .line 65
    .line 66
    .line 67
    new-instance v3, Lcom/apple/android/music/common/D0;

    .line 68
    .line 69
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v3}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    invoke-virtual {v1, v2, v3}, Lzh/i;->j(LDh/e;LDh/e;)LHh/i;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    iput-object v1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->cloudEventDisposable:LAh/b;

    .line 81
    .line 82
    iget-object v2, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->compositeDisposable:LAh/a;

    .line 83
    .line 84
    invoke-virtual {v2, v1}, LAh/a;->c(LAh/b;)Z

    .line 85
    .line 86
    .line 87
    :cond_2
    iget v1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->svQueryResultVersionNumber:I

    .line 88
    .line 89
    const/4 v2, 0x1

    .line 90
    if-lez v1, :cond_3

    .line 91
    .line 92
    move v1, v2

    .line 93
    goto :goto_0

    .line 94
    :cond_3
    move v1, v0

    .line 95
    :goto_0
    invoke-direct {p0, v1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->enableRefreshLayout(Z)V

    .line 96
    .line 97
    .line 98
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    if-eqz v1, :cond_5

    .line 103
    .line 104
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    check-cast v1, Lcom/apple/android/medialibrary/library/a;

    .line 109
    .line 110
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 111
    .line 112
    .line 113
    move-result v1

    .line 114
    if-eqz v1, :cond_5

    .line 115
    .line 116
    iget v1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->svQueryResultVersionNumber:I

    .line 117
    .line 118
    if-eqz v1, :cond_4

    .line 119
    .line 120
    int-to-long v3, v1

    .line 121
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    check-cast v1, Lcom/apple/android/medialibrary/library/a;

    .line 126
    .line 127
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/library/a;->q0()J

    .line 128
    .line 129
    .line 130
    move-result-wide v5

    .line 131
    cmp-long v1, v3, v5

    .line 132
    .line 133
    if-eqz v1, :cond_5

    .line 134
    .line 135
    :cond_4
    move v0, v2

    .line 136
    :cond_5
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->dataSource:Lf9/g;

    .line 137
    .line 138
    if-eqz v1, :cond_6

    .line 139
    .line 140
    iget-object v1, v1, Lf9/g;->f:Lcom/apple/android/music/common/w0;

    .line 141
    .line 142
    invoke-virtual {v1}, Lcom/apple/android/music/common/w0;->isEnabled()Z

    .line 143
    .line 144
    .line 145
    move-result v1

    .line 146
    if-eqz v1, :cond_6

    .line 147
    .line 148
    sget-object v1, LQb/a;->a:LQb/a;

    .line 149
    .line 150
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 151
    .line 152
    .line 153
    invoke-static {}, LQb/a;->h()Z

    .line 154
    .line 155
    .line 156
    move-result v1

    .line 157
    if-eqz v1, :cond_6

    .line 158
    .line 159
    iput-boolean v2, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->userStatusUpdatedDirtyFlag:Z

    .line 160
    .line 161
    goto :goto_1

    .line 162
    :cond_6
    if-eqz v0, :cond_7

    .line 163
    .line 164
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isTablet()Z

    .line 165
    .line 166
    .line 167
    move-result v0

    .line 168
    if-nez v0, :cond_7

    .line 169
    .line 170
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 175
    .line 176
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->q0()J

    .line 177
    .line 178
    .line 179
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->initUI()V

    .line 180
    .line 181
    .line 182
    return-void

    .line 183
    :cond_7
    :goto_1
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isTablet()Z

    .line 184
    .line 185
    .line 186
    move-result v0

    .line 187
    if-eqz v0, :cond_9

    .line 188
    .line 189
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->headersListViewModel:Ljava/util/List;

    .line 190
    .line 191
    if-nez v0, :cond_8

    .line 192
    .line 193
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->initUI()V

    .line 194
    .line 195
    .line 196
    return-void

    .line 197
    :cond_8
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->showContent()V

    .line 198
    .line 199
    .line 200
    return-void

    .line 201
    :cond_9
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->recentsQueryResult:Lcom/apple/android/medialibrary/results/l;

    .line 202
    .line 203
    if-nez v0, :cond_a

    .line 204
    .line 205
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->initUI()V

    .line 206
    .line 207
    .line 208
    return-void

    .line 209
    :cond_a
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->showContent()V

    .line 210
    .line 211
    .line 212
    return-void
.end method

.method public onStop()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->onStop()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->recentsQueryResultToRelease:Lcom/apple/android/medialibrary/results/l;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->recentsQueryResultToRelease:Lcom/apple/android/medialibrary/results/l;

    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public onUpdateLibraryEvent(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->onUpdateLibraryEvent(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V

    .line 2
    .line 3
    .line 4
    iget v0, p1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->a:I

    .line 5
    .line 6
    iget-boolean v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->upsellMode:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    iput-boolean p1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->upsellMode:Z

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    iput-boolean p1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->userStatusUpdatedDirtyFlag:Z

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->initUI()V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->dataSource:Lf9/g;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-direct {p0, p1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->ignoreUpdateEvent(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->refreshLoadingStatusBanner(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V

    .line 31
    .line 32
    .line 33
    :cond_1
    return-void
.end method

.method public parseArguments(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    const-string v0, "intent_key_playlist_track_count"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    iput v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->playlistTrackCount:I

    .line 9
    .line 10
    const-string v0, "intent_key_show_offline_banner"

    .line 11
    .line 12
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->setDefaultOfflineBannerVisibility(Z)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isDownloadedMusicMode()Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->offlineFeedbackVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 26
    .line 27
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 28
    .line 29
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->offlineFeedbackVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 34
    .line 35
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 36
    .line 37
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public refresh()V
    .locals 5

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    if-eqz v1, :cond_2

    .line 7
    .line 8
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Lcom/apple/android/medialibrary/library/a;

    .line 13
    .line 14
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->canLoadContent()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    const/4 v1, 0x1

    .line 28
    iput-boolean v1, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->isRefreshingLibrary:Z

    .line 29
    .line 30
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 31
    .line 32
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    sget-object v2, Lcom/apple/android/medialibrary/library/MediaLibrary$g;->UserInitiatedPoll:Lcom/apple/android/medialibrary/library/MediaLibrary$g;

    .line 37
    .line 38
    new-instance v3, LJ4/k0;

    .line 39
    .line 40
    invoke-direct {v3, p0, v0}, LJ4/k0;-><init>(Ljava/lang/Object;I)V

    .line 41
    .line 42
    .line 43
    new-instance v4, LA6/e;

    .line 44
    .line 45
    invoke-direct {v4, p0, v0}, LA6/e;-><init>(Ljava/lang/Object;I)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v1, v2, v3, v4}, Lcom/apple/android/music/AppleMusicApplication;->l(Lcom/apple/android/medialibrary/library/MediaLibrary$g;LDh/e;LDh/e;)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->refreshLayoutIsRefreshingMutableLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 53
    .line 54
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 55
    .line 56
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_2
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->refreshLayoutIsRefreshingMutableLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 61
    .line 62
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 63
    .line 64
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public refreshHeaders()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->refreshHeadersDisposable:LAh/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, LAh/b;->dispose()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->compositeDisposable:LAh/a;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->refreshHeadersDisposable:LAh/b;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, LAh/a;->a(LAh/b;)Z

    .line 13
    .line 14
    .line 15
    :cond_0
    new-instance v0, Lcom/apple/android/music/library/b;

    .line 16
    .line 17
    invoke-direct {v0, p0}, Lcom/apple/android/music/library/b;-><init>(Lcom/apple/android/music/library/LibraryPrimaryViewModel;)V

    .line 18
    .line 19
    .line 20
    new-instance v1, LMh/j;

    .line 21
    .line 22
    invoke-direct {v1, v0}, LMh/j;-><init>(Ljava/util/concurrent/Callable;)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->backgroundWorkerThread:Lzh/l;

    .line 26
    .line 27
    invoke-virtual {v1, v0}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v0, v1}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    new-instance v1, LJ4/j0;

    .line 40
    .line 41
    const/4 v2, 0x2

    .line 42
    invoke-direct {v1, p0, v2}, LJ4/j0;-><init>(Ljava/lang/Object;I)V

    .line 43
    .line 44
    .line 45
    new-instance v2, LJ3/A;

    .line 46
    .line 47
    const/4 v3, 0x4

    .line 48
    invoke-direct {v2, v3}, LJ3/A;-><init>(I)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, v1, v2}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->refreshHeadersDisposable:LAh/b;

    .line 56
    .line 57
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->compositeDisposable:LAh/a;

    .line 58
    .line 59
    invoke-virtual {p0, v0}, LAh/a;->c(LAh/b;)Z

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method public refreshLoadingStatusBanner(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->dataSource:Lf9/g;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_4

    .line 6
    :cond_0
    iget-boolean v1, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->isRefreshingLibrary:Z

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    if-nez v1, :cond_5

    .line 10
    .line 11
    iget-boolean v1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->ignoreAllLibraryImportUpdates:Z

    .line 12
    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    goto :goto_3

    .line 16
    :cond_1
    invoke-direct {p0, p1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getLoadingStatusItem(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)Lcom/apple/android/music/model/CollectionItemView;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-direct {p0, v0, p1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->initBanner(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V

    .line 21
    .line 22
    .line 23
    new-instance p1, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    const-string v1, "refreshStatusBanner at pos: 1, null? "

    .line 26
    .line 27
    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    if-nez v0, :cond_2

    .line 31
    .line 32
    move v1, v2

    .line 33
    goto :goto_0

    .line 34
    :cond_2
    const/4 v1, 0x0

    .line 35
    :goto_0
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    const-string v1, "LPVM"

    .line 43
    .line 44
    invoke-static {v1, p1, v2}, Ldc/c;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 45
    .line 46
    .line 47
    if-nez v0, :cond_4

    .line 48
    .line 49
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->dataSource:Lf9/g;

    .line 50
    .line 51
    if-eqz p1, :cond_3

    .line 52
    .line 53
    iget-object p1, p1, Lf9/g;->y:Lcom/apple/android/music/common/w0;

    .line 54
    .line 55
    invoke-virtual {p1}, Lcom/apple/android/music/common/w0;->isEnabled()Z

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    if-nez p1, :cond_3

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_3
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->removeLoadingBanner()V

    .line 63
    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_4
    :goto_1
    invoke-direct {p0, v0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->addLoadingBanner(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 67
    .line 68
    .line 69
    :goto_2
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->dataSource:Lf9/g;

    .line 70
    .line 71
    invoke-direct {p0, p1, v2}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->notifyAllDataChanged(Lf9/g;Z)V

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :cond_5
    :goto_3
    if-eqz v0, :cond_6

    .line 76
    .line 77
    iget-object p1, v0, Lf9/g;->y:Lcom/apple/android/music/common/w0;

    .line 78
    .line 79
    invoke-virtual {p1}, Lcom/apple/android/music/common/w0;->isEnabled()Z

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    if-eqz p1, :cond_6

    .line 84
    .line 85
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->removeLoadingBanner()V

    .line 86
    .line 87
    .line 88
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->dataSource:Lf9/g;

    .line 89
    .line 90
    invoke-direct {p0, p1, v2}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->notifyAllDataChanged(Lf9/g;Z)V

    .line 91
    .line 92
    .line 93
    :cond_6
    :goto_4
    return-void
.end method

.method public refreshRecentlyAddedOnly()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->dataSource:Lf9/g;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-boolean v1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->shouldRefreshLibraryOnRevisionUpdate:Z

    .line 7
    .line 8
    if-nez v1, :cond_2

    .line 9
    .line 10
    iget-object v0, v0, Lf9/g;->j:Lf9/b;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0}, Lf9/b;->getItemCount()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    move v0, v1

    .line 21
    :goto_0
    if-nez v0, :cond_3

    .line 22
    .line 23
    :cond_2
    const/4 v1, 0x1

    .line 24
    :cond_3
    iput-boolean v1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->shouldRefreshLibraryOnRevisionUpdate:Z

    .line 25
    .line 26
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getRecentsQuerySingle()Lzh/m;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    new-instance v1, LI3/v;

    .line 31
    .line 32
    const/4 v2, 0x7

    .line 33
    invoke-direct {v1, p0, v2}, LI3/v;-><init>(Ljava/lang/Object;I)V

    .line 34
    .line 35
    .line 36
    invoke-static {}, LF9/o;->e()LDh/e;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-virtual {v0, v1, p0}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public setForceRequeryRecentlyDownloads(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->forceRequeryRecentlyDownloads:Z

    .line 2
    .line 3
    return-void
.end method

.method public setLibraryViewModel(Lcom/apple/android/music/library/model/LibraryViewModel;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->libraryViewModel:Lcom/apple/android/music/library/model/LibraryViewModel;

    .line 2
    .line 3
    return-void
.end method

.method public setPreviousLibraryStateObserved(Lcom/apple/android/music/library/model/LibraryState;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->libraryViewModel:Lcom/apple/android/music/library/model/LibraryViewModel;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/model/LibraryViewModel;->setPreviousLibraryStateObserved(Lcom/apple/android/music/library/model/LibraryState;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public showLibraryEdit()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->headerLinkTextLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    const v1, 0x7f1405d8

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-direct {p0, v0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->enableRefreshLayout(Z)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getUserSelectedSectionHeaders()Ljava/util/List;

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->updateDataSourceForEditMode()V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public showRefreshAnimation()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->refreshLayoutIsRefreshingMutableLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public showUpsellContent()V
    .locals 5

    .line 1
    sget-object v0, LQb/a;->a:LQb/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {}, LQb/a;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isTablet()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->recyclerViewVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 17
    .line 18
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->offlineFeedbackVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 24
    .line 25
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    const/4 v1, 0x0

    .line 31
    invoke-direct {p0, v1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->enableRefreshLayout(Z)V

    .line 32
    .line 33
    .line 34
    const/4 v1, 0x1

    .line 35
    iput-boolean v1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->upsellMode:Z

    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->hideProgressBars()V

    .line 38
    .line 39
    .line 40
    new-instance v2, Lf9/g;

    .line 41
    .line 42
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getContext()Landroid/content/Context;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    const/4 v4, 0x0

    .line 47
    invoke-direct {v2, v3, v4, v4, v4}, Lf9/g;-><init>(Landroid/content/Context;Lcom/apple/android/medialibrary/results/l;Lf9/a;Lcom/apple/android/music/common/w0;)V

    .line 48
    .line 49
    .line 50
    iput-object v2, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->dataSource:Lf9/g;

    .line 51
    .line 52
    iget-object v3, v2, Lf9/g;->f:Lcom/apple/android/music/common/w0;

    .line 53
    .line 54
    iput-boolean v1, v3, Lcom/apple/android/music/common/w0;->b:Z

    .line 55
    .line 56
    iput-boolean v0, v2, Lf9/g;->l:Z

    .line 57
    .line 58
    new-instance v2, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    const-string v3, "upsellContent:carrier?"

    .line 61
    .line 62
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    const-string v2, "LPVM"

    .line 73
    .line 74
    invoke-static {v2, v0, v1}, Ldc/c;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 75
    .line 76
    .line 77
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->dataSource:Lf9/g;

    .line 78
    .line 79
    invoke-direct {p0, v0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->notifyAllDataChanged(Lf9/g;)V

    .line 80
    .line 81
    .line 82
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->updateSubscriptionUpsellButton()V

    .line 83
    .line 84
    .line 85
    return-void
.end method

.method public updateDataSourceForEditMode()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getUserSelectedSectionHeaders()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->dataSource:Lf9/g;

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    sget-object v2, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    .line 13
    .line 14
    if-ne v1, v2, :cond_0

    .line 15
    .line 16
    const/4 v1, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v1, 0x0

    .line 19
    :goto_0
    invoke-virtual {v0, v1}, Lf9/g;->v(Z)V

    .line 20
    .line 21
    .line 22
    :cond_1
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isTablet()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_2

    .line 27
    .line 28
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->updatePageForEditMode()V

    .line 29
    .line 30
    .line 31
    :cond_2
    return-void
.end method

.method public updateHeaders()V
    .locals 0

    .line 1
    return-void
.end method

.method public updateViewLibraryStatus()V
    .locals 1

    .line 1
    invoke-static {}, LA/b;->g()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    sget-object v0, LQb/a;->a:LQb/a;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    invoke-static {}, LQb/a;->j()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->canViewLibraryLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 19
    .line 20
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 21
    .line 22
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->canViewLibraryLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 27
    .line 28
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 29
    .line 30
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method
