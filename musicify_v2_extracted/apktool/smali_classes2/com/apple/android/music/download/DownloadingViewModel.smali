.class public Lcom/apple/android/music/download/DownloadingViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"

# interfaces
.implements Lt8/c;


# static fields
.field private static final TAG:Ljava/lang/String; = "DownloadingViewModel"


# instance fields
.field private dataSource:Lcom/apple/android/music/common/w0;

.field public dataSourceMutableLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/common/w0;",
            ">;"
        }
    .end annotation
.end field

.field public goBack:Lcom/apple/android/music/viewmodel/DisposableEventObservable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/android/music/viewmodel/DisposableEventObservable<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field isBackActionPending:Z

.field private queryDownloadingItems:LAh/b;

.field public showLoader:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private svQueryResults:Lcom/apple/android/medialibrary/results/l;


# direct methods
.method public constructor <init>(Landroid/app/Application;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroidx/lifecycle/AndroidViewModel;-><init>(Landroid/app/Application;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    iput-boolean p1, p0, Lcom/apple/android/music/download/DownloadingViewModel;->isBackActionPending:Z

    .line 6
    .line 7
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 8
    .line 9
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object p1, p0, Lcom/apple/android/music/download/DownloadingViewModel;->showLoader:Landroidx/lifecycle/MutableLiveData;

    .line 13
    .line 14
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 15
    .line 16
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lcom/apple/android/music/download/DownloadingViewModel;->dataSourceMutableLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 20
    .line 21
    new-instance p1, Lcom/apple/android/music/viewmodel/DisposableEventObservable;

    .line 22
    .line 23
    invoke-direct {p1}, Lcom/apple/android/music/viewmodel/DisposableEventObservable;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object p1, p0, Lcom/apple/android/music/download/DownloadingViewModel;->goBack:Lcom/apple/android/music/viewmodel/DisposableEventObservable;

    .line 27
    .line 28
    return-void
.end method

.method private cloneDataSource()Lcom/apple/android/music/common/w0;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/download/DownloadingViewModel;->dataSource:Lcom/apple/android/music/common/w0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/common/w0;->clone()Lcom/apple/android/music/model/CollectionItemView;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/apple/android/music/common/w0;

    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/download/DownloadingViewModel;->dataSource:Lcom/apple/android/music/common/w0;

    .line 10
    .line 11
    return-object v0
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


# virtual methods
.method public declared-synchronized finish()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lcom/apple/android/music/download/DownloadingViewModel;->isBackActionPending:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :cond_0
    const/4 v0, 0x1

    .line 9
    :try_start_1
    iput-boolean v0, p0, Lcom/apple/android/music/download/DownloadingViewModel;->isBackActionPending:Z

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/download/DownloadingViewModel;->goBack:Lcom/apple/android/music/viewmodel/DisposableEventObservable;

    .line 12
    .line 13
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 16
    .line 17
    .line 18
    monitor-exit p0

    .line 19
    return-void

    .line 20
    :catchall_0
    move-exception v0

    .line 21
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 22
    throw v0
.end method

.method public getIdForDownloadProgress()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public loadDownloadingData()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/download/DownloadingViewModel;->showLoader:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, LF9/o;->t()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/download/DownloadingViewModel;->finish()V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    sget-object v0, Lcom/apple/android/music/download/controller/a;->c:Lcom/apple/android/music/download/controller/DownloadService$d;

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    iget-object v0, v0, Lcom/apple/android/music/download/controller/DownloadService$d;->f:Ljava/lang/ref/WeakReference;

    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Lcom/apple/android/music/download/controller/DownloadService;

    .line 30
    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    iget-object v0, v0, Lcom/apple/android/music/download/controller/DownloadService;->c:LE8/e;

    .line 34
    .line 35
    iget-object v0, v0, LE8/e;->f:LG8/x;

    .line 36
    .line 37
    invoke-virtual {v0}, LG8/x;->b()Ljava/util/ArrayList;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    :cond_1
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Lcom/apple/android/music/download/DownloadingViewModel;->showLoader:Landroidx/lifecycle/MutableLiveData;

    .line 45
    .line 46
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 47
    .line 48
    invoke-virtual {v0, v2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    if-nez v1, :cond_2

    .line 52
    .line 53
    invoke-virtual {p0}, Lcom/apple/android/music/download/DownloadingViewModel;->finish()V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :cond_2
    new-instance v0, Lcom/apple/android/music/download/e;

    .line 58
    .line 59
    invoke-direct {p0}, Lcom/apple/android/music/download/DownloadingViewModel;->getContext()Landroid/content/Context;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    invoke-direct {v0}, Lcom/apple/android/music/common/w0;-><init>()V

    .line 64
    .line 65
    .line 66
    new-instance v3, Lcom/apple/android/music/download/d;

    .line 67
    .line 68
    invoke-direct {v3}, Lcom/apple/android/music/common/w0;-><init>()V

    .line 69
    .line 70
    .line 71
    iput-object v2, v3, Lcom/apple/android/music/download/d;->c:Landroid/content/Context;

    .line 72
    .line 73
    new-instance v2, Lcom/apple/android/music/download/c;

    .line 74
    .line 75
    invoke-direct {v2, v3}, Lcom/apple/android/music/download/c;-><init>(Lcom/apple/android/music/download/d;)V

    .line 76
    .line 77
    .line 78
    iput-object v2, v3, Lcom/apple/android/music/download/d;->d:Lcom/apple/android/music/download/c;

    .line 79
    .line 80
    iput-object v3, v0, Lcom/apple/android/music/download/e;->c:Lcom/apple/android/music/download/d;

    .line 81
    .line 82
    new-instance v2, Lcom/apple/android/music/download/e$a;

    .line 83
    .line 84
    invoke-direct {v2, v0, v1}, Lcom/apple/android/music/download/e$a;-><init>(Lcom/apple/android/music/download/e;Ljava/util/ArrayList;)V

    .line 85
    .line 86
    .line 87
    iput-object v2, v0, Lcom/apple/android/music/download/e;->d:Lcom/apple/android/music/download/e$a;

    .line 88
    .line 89
    iput-object v0, p0, Lcom/apple/android/music/download/DownloadingViewModel;->dataSource:Lcom/apple/android/music/common/w0;

    .line 90
    .line 91
    iget-object v1, p0, Lcom/apple/android/music/download/DownloadingViewModel;->dataSourceMutableLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 92
    .line 93
    invoke-virtual {v1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p0}, Lcom/apple/android/music/download/DownloadingViewModel;->tryRegisterDownloadListener()V

    .line 97
    .line 98
    .line 99
    return-void
.end method

.method public onCleared()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/lifecycle/b0;->onCleared()V

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, Lcom/apple/android/music/download/controller/a;->u(Lt8/c;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/download/DownloadingViewModel;->svQueryResults:Lcom/apple/android/medialibrary/results/l;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/download/DownloadingViewModel;->queryDownloadingItems:LAh/b;

    .line 15
    .line 16
    if-eqz p0, :cond_1

    .line 17
    .line 18
    invoke-interface {p0}, LAh/b;->dispose()V

    .line 19
    .line 20
    .line 21
    :cond_1
    return-void
.end method

.method public bridge synthetic onCollectionsDownloadedRefresh()V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onDownloadEventData(Lt8/b;Ljava/lang/Object;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onDownloadProgressChanged(F)V
    .locals 0

    .line 1
    return-void
.end method

.method public onDownloadStateChanged(Lt8/b;Lt8/d;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/download/DownloadingViewModel;->dataSource:Lcom/apple/android/music/common/w0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_2

    .line 6
    :cond_0
    if-eqz p1, :cond_3

    .line 7
    .line 8
    invoke-virtual {p1}, Lt8/b;->getId()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    sget-object v0, Lcom/apple/android/music/download/DownloadingViewModel$a;->a:[I

    .line 15
    .line 16
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    aget v0, v0, v1

    .line 21
    .line 22
    const/4 v1, 0x1

    .line 23
    if-eq v0, v1, :cond_1

    .line 24
    .line 25
    const/4 v1, 0x2

    .line 26
    if-eq v0, v1, :cond_1

    .line 27
    .line 28
    const/4 v1, 0x3

    .line 29
    if-eq v0, v1, :cond_1

    .line 30
    .line 31
    goto :goto_2

    .line 32
    :cond_1
    monitor-enter p0

    .line 33
    :try_start_0
    invoke-direct {p0}, Lcom/apple/android/music/download/DownloadingViewModel;->cloneDataSource()Lcom/apple/android/music/common/w0;

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lcom/apple/android/music/download/DownloadingViewModel;->dataSource:Lcom/apple/android/music/common/w0;

    .line 37
    .line 38
    check-cast v0, Lcom/apple/android/music/download/e;

    .line 39
    .line 40
    iget-wide v1, p1, Lt8/b;->c:J

    .line 41
    .line 42
    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    :try_start_1
    iget-object v3, v0, Lcom/apple/android/music/download/e;->d:Lcom/apple/android/music/download/e$a;

    .line 44
    .line 45
    invoke-virtual {v3, v1, v2}, Lcom/apple/android/music/download/e$a;->n(J)I

    .line 46
    .line 47
    .line 48
    move-result v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 49
    :try_start_2
    monitor-exit v0

    .line 50
    invoke-virtual {p1}, Lt8/b;->getId()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    if-lez v1, :cond_2

    .line 57
    .line 58
    iget-object p1, p0, Lcom/apple/android/music/download/DownloadingViewModel;->dataSourceMutableLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 59
    .line 60
    iget-object p2, p0, Lcom/apple/android/music/download/DownloadingViewModel;->dataSource:Lcom/apple/android/music/common/w0;

    .line 61
    .line 62
    invoke-virtual {p1, p2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :catchall_0
    move-exception p1

    .line 67
    goto :goto_1

    .line 68
    :cond_2
    :goto_0
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 69
    return-void

    .line 70
    :catchall_1
    move-exception p1

    .line 71
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 72
    :try_start_4
    throw p1

    .line 73
    :goto_1
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 74
    throw p1

    .line 75
    :cond_3
    sget-object p1, Lcom/apple/android/music/download/DownloadingViewModel$a;->a:[I

    .line 76
    .line 77
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 78
    .line 79
    .line 80
    move-result p2

    .line 81
    aget p1, p1, p2

    .line 82
    .line 83
    const/4 p2, 0x4

    .line 84
    if-eq p1, p2, :cond_5

    .line 85
    .line 86
    const/4 p2, 0x5

    .line 87
    if-eq p1, p2, :cond_5

    .line 88
    .line 89
    const/4 p2, 0x6

    .line 90
    if-eq p1, p2, :cond_5

    .line 91
    .line 92
    const/4 p2, 0x7

    .line 93
    if-eq p1, p2, :cond_4

    .line 94
    .line 95
    :goto_2
    return-void

    .line 96
    :cond_4
    monitor-enter p0

    .line 97
    :try_start_5
    invoke-direct {p0}, Lcom/apple/android/music/download/DownloadingViewModel;->cloneDataSource()Lcom/apple/android/music/common/w0;

    .line 98
    .line 99
    .line 100
    iget-object p1, p0, Lcom/apple/android/music/download/DownloadingViewModel;->dataSourceMutableLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 101
    .line 102
    iget-object p2, p0, Lcom/apple/android/music/download/DownloadingViewModel;->dataSource:Lcom/apple/android/music/common/w0;

    .line 103
    .line 104
    invoke-virtual {p1, p2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    monitor-exit p0

    .line 108
    return-void

    .line 109
    :catchall_2
    move-exception p1

    .line 110
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 111
    throw p1

    .line 112
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/music/download/DownloadingViewModel;->finish()V

    .line 113
    .line 114
    .line 115
    return-void
.end method

.method public onSwiped(IJ)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-direct {p0}, Lcom/apple/android/music/download/DownloadingViewModel;->cloneDataSource()Lcom/apple/android/music/common/w0;

    .line 3
    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/download/DownloadingViewModel;->dataSource:Lcom/apple/android/music/common/w0;

    .line 6
    .line 7
    check-cast v0, Lcom/apple/android/music/download/e;

    .line 8
    .line 9
    invoke-virtual {v0, p1, p2, p3}, Lcom/apple/android/music/download/e;->n(IJ)Lcom/apple/android/music/model/BaseContentItem;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    invoke-static {p1}, Lcom/apple/android/music/download/controller/a;->b(Lcom/apple/android/music/model/BaseContentItem;)V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Lcom/apple/android/music/download/DownloadingViewModel;->dataSourceMutableLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 19
    .line 20
    iget-object p2, p0, Lcom/apple/android/music/download/DownloadingViewModel;->dataSource:Lcom/apple/android/music/common/w0;

    .line 21
    .line 22
    invoke-virtual {p1, p2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    :goto_0
    monitor-exit p0

    .line 29
    return-void

    .line 30
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    throw p1
.end method

.method public shouldReceiveDownloadProgress()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public tryRegisterDownloadListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/download/DownloadingViewModel;->dataSource:Lcom/apple/android/music/common/w0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/common/w0;->getItemCount()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-le v0, v1, :cond_0

    .line 11
    .line 12
    invoke-static {p0}, Lcom/apple/android/music/download/controller/a;->q(Lt8/c;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method
