.class public Lcom/auraudio/music/dingfang/DownloadingFragment3;
.super Landroidx/fragment/app/Fragment;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field private contentview:Landroid/view/View;

.field private isSuspendAll:Z

.field private mClear:Landroid/widget/TextView;

.field private mDownloadingAdapter:Lcom/auraudio/music/dingfang/DownloadingAdapter3;

.field private mOldoritation:I

.field private mRecyclerView:Landroidx/recyclerview/widget/RecyclerView;

.field private mSuspend:Landroid/widget/ImageView;

.field private mSuspendAll:Landroid/widget/TextView;

.field private mSuspendContainer:Landroid/widget/LinearLayout;

.field private onDownloadListener:Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/Fragment;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3;->isSuspendAll:Z

    .line 6
    .line 7
    new-instance v0, Lcom/auraudio/music/dingfang/DownloadingFragment3$3;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/DownloadingFragment3$3;-><init>(Lcom/auraudio/music/dingfang/DownloadingFragment3;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3;->onDownloadListener:Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;

    .line 13
    .line 14
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/dingfang/DownloadingFragment3;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/DownloadingFragment3;->updatePlayOrPauseButtonState()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$100(Lcom/auraudio/music/dingfang/DownloadingFragment3;)Lcom/auraudio/music/dingfang/DownloadingAdapter3;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3;->mDownloadingAdapter:Lcom/auraudio/music/dingfang/DownloadingAdapter3;

    .line 2
    .line 3
    return-object p0
.end method

.method private initListener()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3;->mSuspendContainer:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3;->mClear:Landroid/widget/TextView;

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private initRecyclerView()V
    .locals 5

    .line 1
    new-instance v0, Lcom/auraudio/music/dingfang/DownloadingAdapter3;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/dingfang/DownloadingAdapter3;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3;->mDownloadingAdapter:Lcom/auraudio/music/dingfang/DownloadingAdapter3;

    .line 7
    .line 8
    new-instance v1, Lcom/auraudio/music/dingfang/DownloadingFragment3$1;

    .line 9
    .line 10
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/DownloadingFragment3$1;-><init>(Lcom/auraudio/music/dingfang/DownloadingFragment3;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->setOnTasksChangedListener(Lcom/auraudio/music/dingfang/DownloadingAdapter3$OnTasksChangedListener;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3;->mRecyclerView:Landroidx/recyclerview/widget/RecyclerView;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setItemAnimator(Landroidx/recyclerview/widget/RecyclerView$l;)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3;->mDownloadingAdapter:Lcom/auraudio/music/dingfang/DownloadingAdapter3;

    .line 23
    .line 24
    const/4 v1, 0x1

    .line 25
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView$g;->setHasStableIds(Z)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3;->mRecyclerView:Landroidx/recyclerview/widget/RecyclerView;

    .line 29
    .line 30
    iget-object v2, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3;->mDownloadingAdapter:Lcom/auraudio/music/dingfang/DownloadingAdapter3;

    .line 31
    .line 32
    invoke-virtual {v0, v2}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3;->mRecyclerView:Landroidx/recyclerview/widget/RecyclerView;

    .line 36
    .line 37
    new-instance v2, Lcom/auraudio/music/dingfang/DownloadingFragment3$2;

    .line 38
    .line 39
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    const/4 v4, 0x0

    .line 44
    invoke-direct {v2, p0, v3, v1, v4}, Lcom/auraudio/music/dingfang/DownloadingFragment3$2;-><init>(Lcom/auraudio/music/dingfang/DownloadingFragment3;Landroid/content/Context;IZ)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, v2}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3;->mDownloadingAdapter:Lcom/auraudio/music/dingfang/DownloadingAdapter3;

    .line 51
    .line 52
    new-instance v1, Lcom/auraudio/music/dingfang/DefaultDownloaderDataSource;

    .line 53
    .line 54
    const-string v2, "Default"

    .line 55
    .line 56
    invoke-direct {v1, v2}, Lcom/auraudio/music/dingfang/DefaultDownloaderDataSource;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->addDataSource(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DataSource;)V

    .line 60
    .line 61
    .line 62
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3;->mDownloadingAdapter:Lcom/auraudio/music/dingfang/DownloadingAdapter3;

    .line 63
    .line 64
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->initializeDataFromDataSources()V

    .line 65
    .line 66
    .line 67
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/DownloadingFragment3;->startDataRefresh()V

    .line 68
    .line 69
    .line 70
    return-void
.end method

.method private initUI()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3;->contentview:Landroid/view/View;

    .line 2
    .line 3
    const v1, 0x7f0a04a6

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3;->mRecyclerView:Landroidx/recyclerview/widget/RecyclerView;

    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3;->contentview:Landroid/view/View;

    .line 15
    .line 16
    const v1, 0x7f0a0a19

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Landroid/widget/ImageView;

    .line 24
    .line 25
    iput-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3;->mSuspend:Landroid/widget/ImageView;

    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3;->contentview:Landroid/view/View;

    .line 28
    .line 29
    const v1, 0x7f0a0a1a

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Landroid/widget/TextView;

    .line 37
    .line 38
    iput-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3;->mSuspendAll:Landroid/widget/TextView;

    .line 39
    .line 40
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3;->contentview:Landroid/view/View;

    .line 41
    .line 42
    const v1, 0x7f0a0a1c

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    check-cast v0, Landroid/widget/TextView;

    .line 50
    .line 51
    iput-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3;->mClear:Landroid/widget/TextView;

    .line 52
    .line 53
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3;->contentview:Landroid/view/View;

    .line 54
    .line 55
    const v1, 0x7f0a0a1b

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    check-cast v0, Landroid/widget/LinearLayout;

    .line 63
    .line 64
    iput-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3;->mSuspendContainer:Landroid/widget/LinearLayout;

    .line 65
    .line 66
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    iget-object v1, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3;->mSuspend:Landroid/widget/ImageView;

    .line 71
    .line 72
    const/4 v2, 0x0

    .line 73
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 74
    .line 75
    .line 76
    return-void
.end method

.method private synthetic lambda$startDataRefresh$0(Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3;->mDownloadingAdapter:Lcom/auraudio/music/dingfang/DownloadingAdapter3;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getDownloadId()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-static {p1}, Lcom/auraudio/music/dingfang/DefaultDownloaderDataSource;->newDownloadTaskInfo(Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->updateData(ILcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private synthetic lambda$startDataRefresh$1(Ljava/lang/Integer;Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->isAdded()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3;->mDownloadingAdapter:Lcom/auraudio/music/dingfang/DownloadingAdapter3;

    .line 9
    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    new-instance p1, Lcom/auraudio/music/dingfang/s;

    .line 13
    .line 14
    invoke-direct {p1, p0, p2}, Lcom/auraudio/music/dingfang/s;-><init>(Lcom/auraudio/music/dingfang/DownloadingFragment3;Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)V

    .line 15
    .line 16
    .line 17
    invoke-static {p1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 18
    .line 19
    .line 20
    :cond_1
    return-void
.end method

.method private onClickPlayOrPauseButton()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3;->mDownloadingAdapter:Lcom/auraudio/music/dingfang/DownloadingAdapter3;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->checkIsDownloading()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3;->mDownloadingAdapter:Lcom/auraudio/music/dingfang/DownloadingAdapter3;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->pauseAllTask()V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3;->mDownloadingAdapter:Lcom/auraudio/music/dingfang/DownloadingAdapter3;

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->continueAllTask()V

    .line 18
    .line 19
    .line 20
    :goto_0
    return-void
.end method

.method public static synthetic s1(Lcom/auraudio/music/dingfang/DownloadingFragment3;Ljava/lang/Integer;Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/dingfang/DownloadingFragment3;->lambda$startDataRefresh$1(Ljava/lang/Integer;Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)V

    return-void
.end method

.method private startDataRefresh()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->getInstance()Lcom/auraudio/music/dingfang/libdownload/Downloader;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3;->onDownloadListener:Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->addOnDownloadListener(Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;)V

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->getInstance()Lcom/auraudio/music/dingfang/libdownload/Downloader;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    new-instance v1, Lcom/auraudio/music/dingfang/r;

    .line 15
    .line 16
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/r;-><init>(Lcom/auraudio/music/dingfang/DownloadingFragment3;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->setOnRequestStatusChangedListener(Lcom/auraudio/music/dingfang/libdownload/Downloader$OnRequestStatusChangedListener;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public static synthetic t1(Lcom/auraudio/music/dingfang/DownloadingFragment3;Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/DownloadingFragment3;->lambda$startDataRefresh$0(Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)V

    return-void
.end method

.method private updatePlayOrPauseButtonState()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->isAdded()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3;->mDownloadingAdapter:Lcom/auraudio/music/dingfang/DownloadingAdapter3;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->checkIsDownloading()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget-object v1, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3;->mSuspend:Landroid/widget/ImageView;

    .line 21
    .line 22
    const v2, 0x7f0804a6

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3;->mSuspendAll:Landroid/widget/TextView;

    .line 29
    .line 30
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    const v2, 0x7f13007e

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 42
    .line 43
    .line 44
    const/4 v0, 0x1

    .line 45
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3;->isSuspendAll:Z

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    const/4 v0, 0x0

    .line 49
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3;->isSuspendAll:Z

    .line 50
    .line 51
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    iget-object v1, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3;->mSuspend:Landroid/widget/ImageView;

    .line 56
    .line 57
    const v2, 0x7f0804a8

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 61
    .line 62
    .line 63
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3;->mSuspendAll:Landroid/widget/TextView;

    .line 64
    .line 65
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    const v2, 0x7f13069c

    .line 70
    .line 71
    .line 72
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 77
    .line 78
    .line 79
    :goto_0
    return-void
.end method


# virtual methods
.method public getDownloadingCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3;->mDownloadingAdapter:Lcom/auraudio/music/dingfang/DownloadingAdapter3;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->getItemCount()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    return v0
.end method

.method public onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    packed-switch p1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :pswitch_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3;->mDownloadingAdapter:Lcom/auraudio/music/dingfang/DownloadingAdapter3;

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->cancelAllTask()V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :pswitch_1
    invoke-virtual {p0}, Lcom/auraudio/music/dingfang/DownloadingFragment3;->getDownloadingCount()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-lez p1, :cond_0

    .line 22
    .line 23
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/DownloadingFragment3;->onClickPlayOrPauseButton()V

    .line 24
    .line 25
    .line 26
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/DownloadingFragment3;->updatePlayOrPauseButtonState()V

    .line 27
    .line 28
    .line 29
    :cond_0
    :goto_0
    return-void

    .line 30
    nop

    .line 31
    :pswitch_data_0
    .packed-switch 0x7f0a0a1b
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3;->mOldoritation:I

    .line 2
    .line 3
    iget v1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    iput v1, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3;->mOldoritation:I

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3;->mRecyclerView:Landroidx/recyclerview/widget/RecyclerView;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v1, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3;->mDownloadingAdapter:Lcom/auraudio/music/dingfang/DownloadingAdapter3;

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 0

    .line 1
    const p2, 0x7f0d01da

    .line 2
    .line 3
    .line 4
    const/4 p3, 0x0

    .line 5
    invoke-virtual {p1, p2, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3;->contentview:Landroid/view/View;

    .line 10
    .line 11
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/DownloadingFragment3;->initUI()V

    .line 12
    .line 13
    .line 14
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/DownloadingFragment3;->initRecyclerView()V

    .line 15
    .line 16
    .line 17
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/DownloadingFragment3;->initListener()V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3;->contentview:Landroid/view/View;

    .line 21
    .line 22
    return-object p1
.end method

.method public onDestroy()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/dingfang/DownloadingFragment3;->stopDataRefresh()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroy()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onResume()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/DownloadingFragment3;->updatePlayOrPauseButtonState()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onStart()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onStart()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public stopDataRefresh()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->getInstance()Lcom/auraudio/music/dingfang/libdownload/Downloader;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3;->onDownloadListener:Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->removeOnDownloadListener(Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;)V

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->getInstance()Lcom/auraudio/music/dingfang/libdownload/Downloader;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->setOnRequestStatusChangedListener(Lcom/auraudio/music/dingfang/libdownload/Downloader$OnRequestStatusChangedListener;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
