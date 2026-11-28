.class public Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;
.super Lcom/apple/android/music/common/BaseActivityFragmentViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel$b;
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "LibraryRecentlyAddedViewModel"


# instance fields
.field private activityLevelAttributesReaderWriterInterface:Lcom/apple/android/music/viewmodel/b;

.field private backgroundWorkerThread:Lzh/l;

.field private cloudEventDisposable:LAh/b;

.field private compositeDisposable:LAh/a;

.field private downloadsSvQueryResultVersionNumber:I

.field private errorDescriptionLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private errorLayoutVisibleLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private errorTitleLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private fullReload:Z

.field private hasLoadedOnce:Z

.field private isLoadInProgress:Z

.field private libraryViewModel:Lcom/apple/android/music/library2/LibraryViewModel;

.field private payloadLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel$b<",
            "Lf9/b;",
            ">;>;"
        }
    .end annotation
.end field

.field private playlistSessionId:I

.field private playlistTrackCount:I

.field private priorLibraryState:Lcom/apple/android/music/library/model/LibraryState;

.field private priorShowDownloaded:Z

.field private recentlyAddedDS:Lf9/b;

.field private recentlyAddedDisposable:LAh/b;

.field private recentsQueryResultToRelease:Lcom/apple/android/medialibrary/results/l;

.field private refreshLayoutRefreshingLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private svQueryResultVersionNumber:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/BaseActivityFragmentViewModel;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->hasLoadedOnce:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->isLoadInProgress:Z

    .line 8
    .line 9
    iput-boolean v0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->fullReload:Z

    .line 10
    .line 11
    iput v0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->svQueryResultVersionNumber:I

    .line 12
    .line 13
    const/4 v0, -0x1

    .line 14
    iput v0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->downloadsSvQueryResultVersionNumber:I

    .line 15
    .line 16
    new-instance v0, LAh/a;

    .line 17
    .line 18
    invoke-direct {v0}, LAh/a;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->compositeDisposable:LAh/a;

    .line 22
    .line 23
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 24
    .line 25
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->errorLayoutVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 29
    .line 30
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 31
    .line 32
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 33
    .line 34
    .line 35
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->refreshLayoutRefreshingLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 36
    .line 37
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 38
    .line 39
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 40
    .line 41
    .line 42
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->payloadLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 43
    .line 44
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 45
    .line 46
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 47
    .line 48
    .line 49
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->errorTitleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 50
    .line 51
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 52
    .line 53
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 54
    .line 55
    .line 56
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->errorDescriptionLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 57
    .line 58
    sget-object v0, LWh/a;->a:LOh/o;

    .line 59
    .line 60
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->backgroundWorkerThread:Lzh/l;

    .line 61
    .line 62
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;Ljava/lang/Boolean;)Lzh/j;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->lambda$onStart$0(Ljava/lang/Boolean;)Lzh/j;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;Lw6/c;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->lambda$onStart$1(Lw6/c;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static bridge synthetic c(Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->errorDescriptionLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic d(Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->errorLayoutVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic e(Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->errorTitleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic f(Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->refreshLayoutRefreshingLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic g(Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->hasLoadedOnce:Z

    .line 3
    .line 4
    return-void
.end method

.method private getContext()Landroid/content/Context;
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
    return-object p0
.end method

.method private getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->libraryViewModel:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private getString(I)Ljava/lang/String;
    .locals 0

    .line 2
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->getContext()Landroid/content/Context;

    move-result-object p0

    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static bridge synthetic h(Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->isLoadInProgress:Z

    .line 3
    .line 4
    return-void
.end method

.method public static bridge synthetic i(Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;)Landroid/content/Context;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private isDownloadedMusicMode()Z
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lcom/apple/android/music/library/model/LibraryStateInterpretor;->generateState(Lcom/apple/android/music/library/model/LibraryState;)Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;->isDownloadMode()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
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

.method public static bridge synthetic j(Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;I)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->getString(I)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static bridge synthetic k(Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;)Z
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->isDownloadedMusicMode()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static bridge synthetic l(Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;Lcom/apple/android/medialibrary/results/l;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->loadData(Lcom/apple/android/medialibrary/results/l;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private lambda$onStart$0(Ljava/lang/Boolean;)Lzh/j;
    .locals 1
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
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_1

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 15
    .line 16
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->backgroundWorkerThread:Lzh/l;

    .line 17
    .line 18
    iget-object p1, v0, Lcom/apple/android/medialibrary/library/a;->r:LXh/b;

    .line 19
    .line 20
    invoke-virtual {p1, p0}, Lzh/i;->i(Lzh/l;)LKh/p;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :cond_1
    :goto_0
    sget-object p0, LKh/i;->a:LKh/i;

    .line 26
    .line 27
    return-object p0
.end method

.method private synthetic lambda$onStart$1(Lw6/c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->onCloudServiceUpdate(Lw6/c;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private loadData(Lcom/apple/android/medialibrary/results/l;)V
    .locals 5

    .line 7
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->l()I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->svQueryResultVersionNumber:I

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->k()I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->downloadsSvQueryResultVersionNumber:I

    .line 9
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->recentlyAddedDS:Lf9/b;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    move v0, v1

    goto :goto_0

    .line 10
    :cond_0
    iget-boolean v0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->fullReload:Z

    xor-int/lit8 v0, v0, 0x1

    .line 11
    :goto_0
    new-instance v2, Lf9/b;

    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->getContext()Landroid/content/Context;

    move-result-object v3

    const/4 v4, 0x0

    invoke-direct {v2, v3, p1, v4, v1}, Lf9/b;-><init>(Landroid/content/Context;Lcom/apple/android/medialibrary/results/l;Ljava/lang/String;I)V

    iput-object v2, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->recentlyAddedDS:Lf9/b;

    .line 12
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->payloadLiveData:Landroidx/lifecycle/MutableLiveData;

    new-instance v3, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel$b;

    .line 13
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 14
    iput-boolean v0, v3, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel$b;->a:Z

    .line 15
    iput-object v2, v3, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel$b;->b:Lf9/b;

    .line 16
    invoke-virtual {p1, v3}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 17
    iput-boolean v1, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->fullReload:Z

    .line 18
    iput-boolean v1, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->isLoadInProgress:Z

    return-void
.end method

.method private shouldReload(Z)Z
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->priorShowDownloaded:Z

    .line 2
    .line 3
    if-eq p1, v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-boolean v0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->hasLoadedOnce:Z

    .line 7
    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-nez v0, :cond_2

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_2
    iget v1, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->svQueryResultVersionNumber:I

    .line 19
    .line 20
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->q0()J

    .line 23
    .line 24
    .line 25
    move-result-wide v2

    .line 26
    long-to-int v2, v2

    .line 27
    if-eq v1, v2, :cond_3

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_3
    if-eqz p1, :cond_4

    .line 31
    .line 32
    iget p0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->downloadsSvQueryResultVersionNumber:I

    .line 33
    .line 34
    const/4 p1, -0x1

    .line 35
    if-eq p0, p1, :cond_4

    .line 36
    .line 37
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->a0()J

    .line 38
    .line 39
    .line 40
    move-result-wide v0

    .line 41
    long-to-int p1, v0

    .line 42
    if-eq p0, p1, :cond_4

    .line 43
    .line 44
    :goto_0
    const/4 p0, 0x1

    .line 45
    return p0

    .line 46
    :cond_4
    :goto_1
    const/4 p0, 0x0

    .line 47
    return p0
.end method

.method private swipeRefreshLibraryUpdateCallback()V
    .locals 4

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
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->loadData()V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->q0()J

    .line 14
    .line 15
    .line 16
    move-result-wide v1

    .line 17
    long-to-int v1, v1

    .line 18
    iget v2, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->svQueryResultVersionNumber:I

    .line 19
    .line 20
    if-eqz v2, :cond_3

    .line 21
    .line 22
    if-eq v2, v1, :cond_1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->isDownloadedMusicMode()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_2

    .line 30
    .line 31
    iget v1, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->downloadsSvQueryResultVersionNumber:I

    .line 32
    .line 33
    const/4 v2, -0x1

    .line 34
    if-eq v1, v2, :cond_2

    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->a0()J

    .line 37
    .line 38
    .line 39
    move-result-wide v2

    .line 40
    long-to-int v0, v2

    .line 41
    if-eq v1, v0, :cond_2

    .line 42
    .line 43
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->loadData()V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_2
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->refreshLayoutRefreshingLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 48
    .line 49
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 50
    .line 51
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_3
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->loadData()V

    .line 56
    .line 57
    .line 58
    return-void
.end method


# virtual methods
.method public createView()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->isDownloadedMusicMode()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-direct {p0, v0}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->shouldReload(Z)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->loadData()V

    .line 12
    .line 13
    .line 14
    :cond_0
    iput-boolean v0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->priorShowDownloaded:Z

    .line 15
    .line 16
    return-void
.end method

.method public getErrorDescriptionLiveData()Landroidx/lifecycle/MutableLiveData;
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
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->errorDescriptionLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getErrorLayoutVisibleLiveData()Landroidx/lifecycle/MutableLiveData;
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
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->errorLayoutVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getErrorTitleLiveData()Landroidx/lifecycle/MutableLiveData;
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
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->errorTitleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPayloadLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel$b<",
            "Lf9/b;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->payloadLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPlaylistSession()LJ6/f;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->activityLevelAttributesReaderWriterInterface:Lcom/apple/android/music/viewmodel/b;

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

.method public getPlaylistSessionId()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->playlistSessionId:I

    .line 2
    .line 3
    return p0
.end method

.method public getPlaylistTrackCount()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->playlistTrackCount:I

    .line 2
    .line 3
    return p0
.end method

.method public getPriorLibraryState()Lcom/apple/android/music/library/model/LibraryState;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->priorLibraryState:Lcom/apple/android/music/library/model/LibraryState;

    .line 2
    .line 3
    return-object p0
.end method

.method public getRefreshLayoutRefreshingLiveData()Landroidx/lifecycle/MutableLiveData;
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
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->refreshLayoutRefreshingLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getResources()Landroid/content/res/Resources;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public varargs getString(I[Ljava/lang/Object;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->getContext()Landroid/content/Context;

    move-result-object p0

    invoke-virtual {p0, p1, p2}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public init(Lcom/apple/android/music/viewmodel/b;Lcom/apple/android/music/library2/LibraryViewModel;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->activityLevelAttributesReaderWriterInterface:Lcom/apple/android/music/viewmodel/b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->libraryViewModel:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 4
    .line 5
    return-void
.end method

.method public isAddMusicToPlaylistMode()Z
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lcom/apple/android/music/library/model/LibraryStateInterpretor;->generateState(Lcom/apple/android/music/library/model/LibraryState;)Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;->isAddMusicMode()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public loadData()V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->isTablet()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    move-result-object v0

    sget-object v1, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    if-ne v0, v1, :cond_0

    return-void

    .line 2
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->recentlyAddedDisposable:LAh/b;

    if-eqz v0, :cond_1

    invoke-interface {v0}, LAh/b;->e()Z

    move-result v0

    if-nez v0, :cond_1

    .line 3
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->recentlyAddedDisposable:LAh/b;

    invoke-interface {v0}, LAh/b;->dispose()V

    .line 4
    :cond_1
    new-instance v0, Lcom/apple/android/music/library/model/LibraryQueryHelper;

    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->isDownloadedMusicMode()Z

    move-result v1

    invoke-direct {v0, v1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;-><init>(Z)V

    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryRecentlyAdded(Lcom/apple/android/music/library/model/LibraryState;)Lzh/m;

    move-result-object v0

    invoke-static {}, Lyh/a;->a()Lzh/l;

    move-result-object v1

    invoke-virtual {v0, v1}, Lzh/m;->i(Lzh/l;)LMh/m;

    move-result-object v0

    new-instance v1, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel$a;

    invoke-direct {v1, p0}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel$a;-><init>(Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;)V

    .line 5
    invoke-static {}, LF9/o;->e()LDh/e;

    move-result-object v2

    .line 6
    invoke-virtual {v0, v1, v2}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->recentlyAddedDisposable:LAh/b;

    return-void
.end method

.method public onCleared()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModel;->onCleared()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->recentlyAddedDisposable:LAh/b;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, LAh/b;->e()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->recentlyAddedDisposable:LAh/b;

    .line 15
    .line 16
    invoke-interface {v0}, LAh/b;->dispose()V

    .line 17
    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->recentsQueryResultToRelease:Lcom/apple/android/medialibrary/results/l;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 24
    .line 25
    .line 26
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->compositeDisposable:LAh/a;

    .line 27
    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    invoke-virtual {v0}, LAh/a;->d()V

    .line 31
    .line 32
    .line 33
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->recentlyAddedDS:Lf9/b;

    .line 34
    .line 35
    if-eqz v0, :cond_3

    .line 36
    .line 37
    invoke-virtual {v0}, Lf9/b;->release()V

    .line 38
    .line 39
    .line 40
    const/4 v0, 0x0

    .line 41
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->recentlyAddedDS:Lf9/b;

    .line 42
    .line 43
    :cond_3
    return-void
.end method

.method public onCloudServiceUpdate(Lw6/c;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p1, Lw6/c;->a:Lw6/c$a;

    .line 5
    .line 6
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    iget-object p1, p1, Lw6/c;->a:Lw6/c$a;

    .line 10
    .line 11
    sget-object v0, Lw6/c$a;->REVISION_NUMBER_UPDATE:Lw6/c$a;

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->loadData()V

    .line 20
    .line 21
    .line 22
    :cond_1
    :goto_0
    return-void
.end method

.method public onDownloadedLibraryStateChanged()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->fullReload:Z

    .line 3
    .line 4
    return-void
.end method

.method public onRefresh()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->refreshLayoutRefreshingLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->swipeRefreshLibraryUpdateCallback()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onStart()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->cloudEventDisposable:LAh/b;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-interface {v0}, LAh/b;->e()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    return-void

    .line 13
    :cond_1
    :goto_0
    sget-object v0, Lcom/apple/android/medialibrary/library/a;->F:LXh/c;

    .line 14
    .line 15
    new-instance v1, LA6/g;

    .line 16
    .line 17
    const/4 v2, 0x6

    .line 18
    invoke-direct {v1, p0, v2}, LA6/g;-><init>(Ljava/lang/Object;I)V

    .line 19
    .line 20
    .line 21
    const v2, 0x7fffffff

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v1, v2}, Lzh/i;->g(LDh/g;I)Lzh/i;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    new-instance v1, LI3/G;

    .line 29
    .line 30
    const/4 v2, 0x5

    .line 31
    invoke-direct {v1, p0, v2}, LI3/G;-><init>(Ljava/lang/Object;I)V

    .line 32
    .line 33
    .line 34
    new-instance v2, Lcom/apple/android/music/common/D0;

    .line 35
    .line 36
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v2}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {v0, v1, v2}, Lzh/i;->j(LDh/e;LDh/e;)LHh/i;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->cloudEventDisposable:LAh/b;

    .line 48
    .line 49
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->compositeDisposable:LAh/a;

    .line 50
    .line 51
    invoke-virtual {p0, v0}, LAh/a;->c(LAh/b;)Z

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public parseArguments(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    const-string v0, "intent_key_playlist_edit_ongoing"

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    iput v0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->playlistSessionId:I

    .line 9
    .line 10
    const-string v0, "intent_key_playlist_track_count"

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    iput p1, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->playlistTrackCount:I

    .line 18
    .line 19
    return-void
.end method

.method public setPriorLibraryState(Lcom/apple/android/music/library/model/LibraryState;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->priorLibraryState:Lcom/apple/android/music/library/model/LibraryState;

    .line 2
    .line 3
    return-void
.end method
