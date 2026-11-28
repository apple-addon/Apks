.class public Lcom/apple/android/music/library/LibraryShowsDetailViewModel;
.super Lcom/apple/android/music/library/LibrarySortOptionsViewModel;
.source "MusicApp"


# static fields
.field private static final TAG:Ljava/lang/String; = "LibraryShowsDetailViewModel"


# instance fields
.field private compositeDisposable:LAh/a;

.field private contentType:I

.field private dataSourceMutableLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lf9/b;",
            ">;"
        }
    .end annotation
.end field

.field private isDownloadedMusicMode:Z

.field private isErrorLayoutVisibleLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private isFastScrollerEnabled:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private isRefreshLibraryProgressBarVisible:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private libraryProgressBarProgress:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private pageTitle:Ljava/lang/String;

.field private queryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

.field private refreshLayoutRefreshing:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;-><init>(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, LAh/a;

    .line 5
    .line 6
    invoke-direct {p1}, LAh/a;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->compositeDisposable:LAh/a;

    .line 10
    .line 11
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 12
    .line 13
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->isRefreshLibraryProgressBarVisible:Landroidx/lifecycle/MutableLiveData;

    .line 17
    .line 18
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 19
    .line 20
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->libraryProgressBarProgress:Landroidx/lifecycle/MutableLiveData;

    .line 24
    .line 25
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 26
    .line 27
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->refreshLayoutRefreshing:Landroidx/lifecycle/MutableLiveData;

    .line 31
    .line 32
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 33
    .line 34
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->isErrorLayoutVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 38
    .line 39
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 40
    .line 41
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 42
    .line 43
    .line 44
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->isFastScrollerEnabled:Landroidx/lifecycle/MutableLiveData;

    .line 45
    .line 46
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 47
    .line 48
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 49
    .line 50
    .line 51
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->dataSourceMutableLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 52
    .line 53
    return-void
.end method

.method public static synthetic b(Lcom/apple/android/music/library/LibraryShowsDetailViewModel;Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->lambda$loadData$1(Ljava/lang/Boolean;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->lambda$onStart$0(Ljava/lang/Boolean;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private createDataSource(Lcom/apple/android/medialibrary/results/l;I)Lf9/b;
    .locals 8

    .line 1
    const/16 v0, 0x1e

    .line 2
    .line 3
    if-eq p2, v0, :cond_0

    .line 4
    .line 5
    const/16 v0, 0x21

    .line 6
    .line 7
    if-eq p2, v0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    new-instance v0, Lf9/f;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->getContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    iget-object v6, p0, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->pageTitle:Ljava/lang/String;

    .line 18
    .line 19
    const/4 v5, 0x0

    .line 20
    const/4 v3, 0x0

    .line 21
    const/4 v4, 0x0

    .line 22
    move-object v2, p1

    .line 23
    move v7, p2

    .line 24
    invoke-direct/range {v0 .. v7}, Lf9/f;-><init>(Landroid/content/Context;Lcom/apple/android/medialibrary/results/l;ZZZLjava/lang/String;I)V

    .line 25
    .line 26
    .line 27
    move-object p0, v0

    .line 28
    :goto_0
    return-object p0
.end method

.method public static bridge synthetic d(Lcom/apple/android/music/library/LibraryShowsDetailViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->dataSourceMutableLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic e(Lcom/apple/android/music/library/LibraryShowsDetailViewModel;Lcom/apple/android/medialibrary/results/l;I)Lf9/b;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->createDataSource(Lcom/apple/android/medialibrary/results/l;I)Lf9/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static bridge synthetic f(Lcom/apple/android/music/library/LibraryShowsDetailViewModel;Lcom/apple/android/medialibrary/results/l;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->setupResults(Lcom/apple/android/medialibrary/results/l;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private getQueryResultConsumer()LDh/e;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LDh/e<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/library/LibraryShowsDetailViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/apple/android/music/library/LibraryShowsDetailViewModel$a;-><init>(Lcom/apple/android/music/library/LibraryShowsDetailViewModel;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private getUpdateLibraryObserver()LSh/a;
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/library/LibraryShowsDetailViewModel$b;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/apple/android/music/library/LibraryShowsDetailViewModel$b;-><init>(Lcom/apple/android/music/library/LibraryShowsDetailViewModel;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->compositeDisposable:LAh/a;

    .line 7
    .line 8
    invoke-virtual {p0, v0}, LAh/a;->c(LAh/b;)Z

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method private synthetic lambda$loadData$1(Ljava/lang/Boolean;)V
    .locals 1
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
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->isErrorLayoutVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 8
    .line 9
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->isErrorLayoutVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 16
    .line 17
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 18
    .line 19
    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->setupDetailPage()V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method private static synthetic lambda$onStart$0(Ljava/lang/Boolean;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    return-void
.end method

.method private setupDetailPage()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->getContentType()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x1e

    .line 6
    .line 7
    if-eq v0, v1, :cond_1

    .line 8
    .line 9
    const/16 v1, 0x21

    .line 10
    .line 11
    if-eq v0, v1, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->compositeDisposable:LAh/a;

    .line 15
    .line 16
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->queryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 17
    .line 18
    invoke-virtual {v1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryShows()Lzh/m;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->getQueryResultConsumer()LDh/e;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    new-instance v2, Lcom/apple/android/music/common/D0;

    .line 27
    .line 28
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v2}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {v1, p0, v2}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-virtual {v0, p0}, LAh/a;->c(LAh/b;)Z

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->compositeDisposable:LAh/a;

    .line 44
    .line 45
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->queryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 46
    .line 47
    invoke-virtual {v1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryMovies()Lzh/m;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->getQueryResultConsumer()LDh/e;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    new-instance v2, Lcom/apple/android/music/common/D0;

    .line 56
    .line 57
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v2}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    invoke-virtual {v1, p0, v2}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    invoke-virtual {v0, p0}, LAh/a;->c(LAh/b;)Z

    .line 69
    .line 70
    .line 71
    return-void
.end method

.method private setupResults(Lcom/apple/android/medialibrary/results/l;)V
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/android/music/medialibrary/a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, p0}, Lcom/apple/android/medialibrary/results/l;->addObserver(LZ6/f$a;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public getContentType()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->contentType:I

    .line 2
    .line 3
    return p0
.end method

.method public getContext()Landroid/content/Context;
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

.method public getDataSourceMutableLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Lf9/b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->dataSourceMutableLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getIsErrorLayoutVisibleLiveData()Landroidx/lifecycle/MutableLiveData;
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
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->isErrorLayoutVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getIsFastScrollerEnabled()Landroidx/lifecycle/MutableLiveData;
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
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->isFastScrollerEnabled:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getIsRefreshLibraryProgressBarVisible()Landroidx/lifecycle/MutableLiveData;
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
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->isRefreshLibraryProgressBarVisible:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getLibraryProgressBarProgress()Landroidx/lifecycle/MutableLiveData;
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
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->libraryProgressBarProgress:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPageTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->pageTitle:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getRefreshLayoutRefreshing()Landroidx/lifecycle/MutableLiveData;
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
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->refreshLayoutRefreshing:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public loadData()V
    .locals 4

    .line 1
    iget v0, p0, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->contentType:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->compositeDisposable:LAh/a;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->detailTypeSection:Lcom/apple/android/music/library/model/LibrarySections;

    .line 14
    .line 15
    iget-boolean v2, p0, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->isDownloadedMusicMode:Z

    .line 16
    .line 17
    invoke-static {v1, v2}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->isEntityEmpty(Lcom/apple/android/music/library/model/LibrarySections;Z)Lzh/m;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v1, v2}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    new-instance v2, LA6/i;

    .line 30
    .line 31
    const/4 v3, 0x3

    .line 32
    invoke-direct {v2, p0, v3}, LA6/i;-><init>(Ljava/lang/Object;I)V

    .line 33
    .line 34
    .line 35
    new-instance p0, Lcom/apple/android/music/common/D0;

    .line 36
    .line 37
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-virtual {v1, v2, p0}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-virtual {v0, p0}, LAh/a;->c(LAh/b;)Z

    .line 49
    .line 50
    .line 51
    :cond_0
    return-void
.end method

.method public onCleared()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseViewModel;->onCleared()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->compositeDisposable:LAh/a;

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
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->dataSourceMutableLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->dataSourceMutableLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    check-cast p0, Lf9/b;

    .line 26
    .line 27
    invoke-virtual {p0}, Lf9/b;->release()V

    .line 28
    .line 29
    .line 30
    :cond_1
    return-void
.end method

.method public onStart()V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->getUpdateLibraryObserver()LSh/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-static {v0, v1}, LF9/o;->l(Lzh/k;Lzh/k;)LKh/o;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    new-instance v1, LCg/a;

    .line 11
    .line 12
    const/4 v2, 0x6

    .line 13
    invoke-direct {v1, v2}, LCg/a;-><init>(I)V

    .line 14
    .line 15
    .line 16
    new-instance v2, Lcom/apple/android/music/common/D0;

    .line 17
    .line 18
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v2}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v0, v1, v2}, Lzh/i;->j(LDh/e;LDh/e;)LHh/i;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->compositeDisposable:LAh/a;

    .line 30
    .line 31
    invoke-virtual {v1, v0}, LAh/a;->c(LAh/b;)Z

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->loadData()V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public onUpdateLibraryEvent(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V
    .locals 2

    .line 1
    iget v0, p1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->a:I

    .line 2
    .line 3
    const/16 v1, 0x13

    .line 4
    .line 5
    if-eq v0, v1, :cond_2

    .line 6
    .line 7
    const/16 p1, 0x1e

    .line 8
    .line 9
    if-eq v0, p1, :cond_1

    .line 10
    .line 11
    const/16 p1, 0x1f

    .line 12
    .line 13
    if-eq v0, p1, :cond_0

    .line 14
    .line 15
    const/16 p1, 0x32

    .line 16
    .line 17
    if-eq v0, p1, :cond_0

    .line 18
    .line 19
    const/16 p1, 0x33

    .line 20
    .line 21
    if-eq v0, p1, :cond_0

    .line 22
    .line 23
    const/16 p1, 0x3c

    .line 24
    .line 25
    if-eq v0, p1, :cond_1

    .line 26
    .line 27
    const/16 p1, 0x3d

    .line 28
    .line 29
    if-eq v0, p1, :cond_1

    .line 30
    .line 31
    return-void

    .line 32
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->isRefreshLibraryProgressBarVisible:Landroidx/lifecycle/MutableLiveData;

    .line 33
    .line 34
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 35
    .line 36
    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->refreshLayoutRefreshing:Landroidx/lifecycle/MutableLiveData;

    .line 40
    .line 41
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 42
    .line 43
    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->loadData()V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_2
    check-cast p1, Ly6/b;

    .line 51
    .line 52
    iget-wide v0, p1, Ly6/b;->d:D

    .line 53
    .line 54
    double-to-int p1, v0

    .line 55
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->updateRefreshLoader(I)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public setContentType(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->contentType:I

    .line 2
    .line 3
    return-void
.end method

.method public setDownloadedMusicMode(Z)V
    .locals 1

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->isDownloadedMusicMode:Z

    .line 2
    .line 3
    new-instance v0, Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 4
    .line 5
    invoke-direct {v0, p1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;-><init>(Z)V

    .line 6
    .line 7
    .line 8
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->queryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 9
    .line 10
    return-void
.end method

.method public setIsErrorLayoutVisibleLiveData(Landroidx/lifecycle/MutableLiveData;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->isErrorLayoutVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-void
.end method

.method public setPageTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->pageTitle:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setupIndexListView(ZI)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    if-lt p2, p1, :cond_0

    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->isFastScrollerEnabled:Landroidx/lifecycle/MutableLiveData;

    .line 7
    .line 8
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->isFastScrollerEnabled:Landroidx/lifecycle/MutableLiveData;

    .line 15
    .line 16
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public updateRefreshLoader(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->isRefreshLibraryProgressBarVisible:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->libraryProgressBarProgress:Landroidx/lifecycle/MutableLiveData;

    .line 9
    .line 10
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
