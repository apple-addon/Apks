.class public Lcom/auraudio/music/tools/ScanMusicDialogTool;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/tools/ScanMusicDialogTool$CheckScanEnableListener;,
        Lcom/auraudio/music/tools/ScanMusicDialogTool$PositiveClickListener;,
        Lcom/auraudio/music/tools/ScanMusicDialogTool$UpdateScanTask;
    }
.end annotation


# static fields
.field private static volatile mInstance:Lcom/auraudio/music/tools/ScanMusicDialogTool;


# instance fields
.field private ignoreUsbAt:J

.field private isDataCleared:Z

.field private isRefresh:Z

.field private mActivityWeakReference:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/app/Activity;",
            ">;"
        }
    .end annotation
.end field

.field private mScanCancel:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanCancelListener;

.field private mScanDialog:LP6/A;

.field mScanFile:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

.field private mScanStart:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStartListener;

.field private mSortDialog:LP6/v1;

.field private mTimer:Ljava/util/Timer;

.field private permissionsIntroView:Landroid/view/View;

.field private startScanAt:J

.field private startedAt:J

.field private timerTask:Ljava/util/TimerTask;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->isRefresh:Z

    .line 6
    .line 7
    new-instance v0, Lcom/auraudio/music/tools/ScanMusicDialogTool$4;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool$4;-><init>(Lcom/auraudio/music/tools/ScanMusicDialogTool;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mScanStart:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStartListener;

    .line 13
    .line 14
    new-instance v0, Lcom/auraudio/music/tools/ScanMusicDialogTool$5;

    .line 15
    .line 16
    invoke-direct {v0, p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool$5;-><init>(Lcom/auraudio/music/tools/ScanMusicDialogTool;)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mScanCancel:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanCancelListener;

    .line 20
    .line 21
    invoke-direct {p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->registerEventBus()V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public static synthetic a(Ljava/lang/Runnable;LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->lambda$showUsbTipsDialog$14(Ljava/lang/Runnable;LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/tools/ScanMusicDialogTool;)Landroid/view/View;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->permissionsIntroView:Landroid/view/View;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$002(Lcom/auraudio/music/tools/ScanMusicDialogTool;Landroid/view/View;)Landroid/view/View;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->permissionsIntroView:Landroid/view/View;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$100(Lcom/auraudio/music/tools/ScanMusicDialogTool;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->doScan(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1000(Lcom/auraudio/music/tools/ScanMusicDialogTool;)Ljava/util/Timer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mTimer:Ljava/util/Timer;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1002(Lcom/auraudio/music/tools/ScanMusicDialogTool;Ljava/util/Timer;)Ljava/util/Timer;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mTimer:Ljava/util/Timer;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$1100(Lcom/auraudio/music/tools/ScanMusicDialogTool;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->dismissSortDialog()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1200(Lcom/auraudio/music/tools/ScanMusicDialogTool;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->isRefresh:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$1202(Lcom/auraudio/music/tools/ScanMusicDialogTool;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->isRefresh:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$1300(Lcom/auraudio/music/tools/ScanMusicDialogTool;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->doScanFinish(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1400(Lcom/auraudio/music/tools/ScanMusicDialogTool;)Ljava/util/TimerTask;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->timerTask:Ljava/util/TimerTask;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1402(Lcom/auraudio/music/tools/ScanMusicDialogTool;Ljava/util/TimerTask;)Ljava/util/TimerTask;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->timerTask:Ljava/util/TimerTask;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$1500(Lcom/auraudio/music/tools/ScanMusicDialogTool;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanCancelListener;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mScanCancel:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanCancelListener;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/tools/ScanMusicDialogTool;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->updataDialogView()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$300(Lcom/auraudio/music/tools/ScanMusicDialogTool;)Landroid/app/Activity;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->getActivity()Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$400(Lcom/auraudio/music/tools/ScanMusicDialogTool;)LP6/A;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mScanDialog:LP6/A;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$500(Lcom/auraudio/music/tools/ScanMusicDialogTool;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->showScanDialog()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$600(Lcom/auraudio/music/tools/ScanMusicDialogTool;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->dismissScanDialog()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$700(Lcom/auraudio/music/tools/ScanMusicDialogTool;)LP6/v1;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mSortDialog:LP6/v1;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$800(Lcom/auraudio/music/tools/ScanMusicDialogTool;)Z
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->activityIsDestroy()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$900(Lcom/auraudio/music/tools/ScanMusicDialogTool;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->startScanAt:J

    .line 2
    .line 3
    return-wide v0
.end method

.method private activityIsDestroy()Z
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->getActivity()Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->getActivity()Landroid/app/Activity;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    invoke-direct {p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->getActivity()Landroid/app/Activity;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v0, 0x0

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 31
    :goto_1
    return v0
.end method

.method public static synthetic b(Lcom/auraudio/music/tools/ScanMusicDialogTool;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->lambda$startScan$4()V

    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/tools/ScanMusicDialogTool;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->lambda$startScan$5()V

    return-void
.end method

.method private clearData()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getScanFile()Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->clearData()V

    .line 10
    .line 11
    .line 12
    :try_start_0
    invoke-static {}, La5/g;->f()La5/g;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, La5/g;->b()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v0

    .line 21
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 22
    .line 23
    .line 24
    :goto_0
    const/4 v0, 0x1

    .line 25
    iput-boolean v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->isDataCleared:Z

    .line 26
    .line 27
    return-void
.end method

.method public static synthetic d(Lcom/auraudio/music/tools/ScanMusicDialogTool;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->lambda$dismissScanDialog$10()V

    return-void
.end method

.method private dismissScanDialog()V
    .locals 1

    .line 1
    :try_start_0
    new-instance v0, Lcom/auraudio/music/tools/O1;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/tools/O1;-><init>(Lcom/auraudio/music/tools/ScanMusicDialogTool;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :catchall_0
    move-exception v0

    .line 11
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 12
    .line 13
    .line 14
    :goto_0
    return-void
.end method

.method private dismissSortDialog()V
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mSortDialog:LP6/v1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->activityIsDestroy()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mSortDialog:LP6/v1;

    .line 12
    .line 13
    invoke-virtual {v0}, LP6/v1;->c()V

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mSortDialog:LP6/v1;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v0

    .line 21
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    :goto_0
    return-void
.end method

.method private doScan(Z)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getScanFile()Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lcom/auraudio/music/tools/ScanMusicDialogTool$CheckScanEnableListener;

    .line 10
    .line 11
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/tools/ScanMusicDialogTool$CheckScanEnableListener;-><init>(Lcom/auraudio/music/tools/ScanMusicDialogTool;Z)V

    .line 12
    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->hasFilePermission()Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    invoke-interface {v0, p1, v1, v2}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->checkScanEnable(ZLcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;Z)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method private doScanFinish(I)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->getActivity()Landroid/app/Activity;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    invoke-virtual {v1}, Landroid/app/Activity;->isFinishing()Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-nez v2, :cond_1

    .line 13
    .line 14
    if-lez p1, :cond_0

    .line 15
    .line 16
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    const/4 v4, 0x1

    .line 25
    new-array v4, v4, [Ljava/lang/Object;

    .line 26
    .line 27
    aput-object v3, v4, v0

    .line 28
    .line 29
    const v3, 0x7f1305c1

    .line 30
    .line 31
    .line 32
    invoke-virtual {v2, v3, v4}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-static {v1, v2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    if-nez p1, :cond_1

    .line 41
    .line 42
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    const v3, 0x7f130475

    .line 47
    .line 48
    .line 49
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-static {v1, v2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    :cond_1
    :goto_0
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-static {v1}, Lcom/auraudio/music/tools/Util;->saveCurrentDatabaseVersion(Landroid/content/Context;)V

    .line 61
    .line 62
    .line 63
    new-instance v1, Landroid/content/Intent;

    .line 64
    .line 65
    const-string v2, "scanfile_broadcast"

    .line 66
    .line 67
    invoke-direct {v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-static {v2}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    invoke-virtual {v2, v1}, LK0/a;->d(Landroid/content/Intent;)Z

    .line 79
    .line 80
    .line 81
    iget-boolean v1, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->isDataCleared:Z

    .line 82
    .line 83
    if-eqz v1, :cond_2

    .line 84
    .line 85
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->clear()V

    .line 90
    .line 91
    .line 92
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->stop()V

    .line 97
    .line 98
    .line 99
    :cond_2
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    new-instance v2, LH4/D;

    .line 104
    .line 105
    sget-object v3, LH4/D;->i:Ljava/lang/String;

    .line 106
    .line 107
    const/4 v4, -0x1

    .line 108
    invoke-direct {v2, v3, v4}, LH4/D;-><init>(Ljava/lang/String;I)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v1, v2}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    const-string v1, ""

    .line 115
    .line 116
    invoke-static {v0, p1, v1}, Lcom/hiby/music/smartlink/server/JNIManager;->native_hl_notify_media_scan_state(ZILjava/lang/String;)I

    .line 117
    .line 118
    .line 119
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/server/JNIManager;->haveClien()Z

    .line 124
    .line 125
    .line 126
    move-result p1

    .line 127
    if-eqz p1, :cond_3

    .line 128
    .line 129
    invoke-static {}, Lcom/hiby/music/smartlink/util/NotifyProgressHandler;->getInstance()Lcom/hiby/music/smartlink/util/NotifyProgressHandler;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    new-instance v0, Lcom/auraudio/music/tools/R1;

    .line 134
    .line 135
    invoke-direct {v0}, Lcom/auraudio/music/tools/R1;-><init>()V

    .line 136
    .line 137
    .line 138
    const-wide/16 v1, 0x64

    .line 139
    .line 140
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 141
    .line 142
    .line 143
    :cond_3
    invoke-static {}, Lcom/auraudio/music/media/api/service/MediaService;->getInstance()Lcom/auraudio/music/media/api/service/MediaService;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 148
    .line 149
    .line 150
    move-result-wide v0

    .line 151
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/media/api/service/MediaService;->setLocalContentChangedAt(J)V

    .line 152
    .line 153
    .line 154
    invoke-direct {p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->dismissScanDialog()V

    .line 155
    .line 156
    .line 157
    return-void
.end method

.method public static synthetic e(Ljava/lang/Runnable;LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->lambda$showClearConfirmDialog$11(Ljava/lang/Runnable;LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(Ljava/lang/Runnable;LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->lambda$showUsbTipsDialog$15(Ljava/lang/Runnable;LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic g()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->lambda$doScanFinish$9()V

    return-void
.end method

.method private getActivity()Landroid/app/Activity;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mActivityWeakReference:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/app/Activity;

    .line 8
    .line 9
    return-object v0
.end method

.method public static getInstance()Lcom/auraudio/music/tools/ScanMusicDialogTool;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mInstance:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mInstance:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/auraudio/music/tools/ScanMusicDialogTool;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v1, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mInstance:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    monitor-exit v0

    .line 23
    goto :goto_2

    .line 24
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw v1

    .line 26
    :cond_1
    :goto_2
    sget-object v0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mInstance:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 27
    .line 28
    return-object v0
.end method

.method public static synthetic h(Lcom/auraudio/music/tools/ScanMusicDialogTool;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->lambda$startScan$3()V

    return-void
.end method

.method public static synthetic i(Lcom/auraudio/music/tools/ScanMusicDialogTool;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->lambda$startScan$1()V

    return-void
.end method

.method public static synthetic j(Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->lambda$showUsbTipsDialog$13(Landroid/widget/CompoundButton;Z)V

    return-void
.end method

.method public static synthetic k(Lcom/auraudio/music/tools/ScanMusicDialogTool;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->lambda$startScan$6()V

    return-void
.end method

.method public static synthetic l(Ljava/lang/Runnable;LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->lambda$showClearConfirmDialog$12(Ljava/lang/Runnable;LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$checkEnableScan$0(Z)V
    .locals 2

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iput-wide v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->ignoreUsbAt:J

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->checkEnableScan(Z)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private synthetic lambda$dismissScanDialog$10()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mScanDialog:LP6/A;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, LP6/A;->dismiss()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mScanDialog:LP6/A;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method private static synthetic lambda$doScanFinish$9()V
    .locals 1

    .line 1
    const-string v0, "1#1@[01]"

    .line 2
    .line 3
    invoke-static {v0}, Lcom/hiby/music/smartlink/server/JNIManager;->native_notify_media_reset_data(Ljava/lang/String;)I

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private static synthetic lambda$showClearConfirmDialog$11(Ljava/lang/Runnable;LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/lang/Runnable;->run()V

    .line 4
    .line 5
    .line 6
    :cond_0
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private static synthetic lambda$showClearConfirmDialog$12(Ljava/lang/Runnable;LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/lang/Runnable;->run()V

    .line 4
    .line 5
    .line 6
    :cond_0
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private synthetic lambda$showScanDialog$8(Landroid/content/DialogInterface;ILandroid/view/KeyEvent;)Z
    .locals 0

    .line 1
    const/4 p1, 0x4

    .line 2
    if-ne p2, p1, :cond_0

    .line 3
    .line 4
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getScanFile()Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object p2, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mScanCancel:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanCancelListener;

    .line 13
    .line 14
    invoke-interface {p1, p2}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->scan_cancel(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanCancelListener;)V

    .line 15
    .line 16
    .line 17
    const/4 p1, 0x1

    .line 18
    return p1

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    return p1
.end method

.method private static synthetic lambda$showUsbTipsDialog$13(Landroid/widget/CompoundButton;Z)V
    .locals 0

    return-void
.end method

.method private static synthetic lambda$showUsbTipsDialog$14(Ljava/lang/Runnable;LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/lang/Runnable;->run()V

    .line 4
    .line 5
    .line 6
    :cond_0
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private static synthetic lambda$showUsbTipsDialog$15(Ljava/lang/Runnable;LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/lang/Runnable;->run()V

    .line 4
    .line 5
    .line 6
    :cond_0
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private synthetic lambda$startScan$1()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->clearData()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->startScanImpl()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private synthetic lambda$startScan$2()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->clearData()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->startScanImpl()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private synthetic lambda$startScan$3()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->clearData()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->startScanImpl()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private synthetic lambda$startScan$4()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/Thread;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/tools/K1;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/tools/K1;-><init>(Lcom/auraudio/music/tools/ScanMusicDialogTool;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private synthetic lambda$startScan$5()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->isDataCleared:Z

    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->startScanImpl()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private synthetic lambda$startScan$6()V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->getActivity()Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/tools/V1;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/auraudio/music/tools/V1;-><init>(Lcom/auraudio/music/tools/ScanMusicDialogTool;)V

    .line 8
    .line 9
    .line 10
    new-instance v2, Lcom/auraudio/music/tools/W1;

    .line 11
    .line 12
    invoke-direct {v2, p0}, Lcom/auraudio/music/tools/W1;-><init>(Lcom/auraudio/music/tools/ScanMusicDialogTool;)V

    .line 13
    .line 14
    .line 15
    invoke-direct {p0, v0, v1, v2}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->showClearConfirmDialog(Landroid/app/Activity;Ljava/lang/Runnable;Ljava/lang/Runnable;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method private synthetic lambda$startScanFull$7()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->clearData()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->startScanImpl()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public static synthetic m(Lcom/auraudio/music/tools/ScanMusicDialogTool;Landroid/content/DialogInterface;ILandroid/view/KeyEvent;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->lambda$showScanDialog$8(Landroid/content/DialogInterface;ILandroid/view/KeyEvent;)Z

    move-result p0

    return p0
.end method

.method public static synthetic n(Lcom/auraudio/music/tools/ScanMusicDialogTool;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->lambda$startScan$2()V

    return-void
.end method

.method public static synthetic o(Lcom/auraudio/music/tools/ScanMusicDialogTool;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->lambda$startScanFull$7()V

    return-void
.end method

.method public static onDestroy()V
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mInstance:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mInstance:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->unregisterEventBus()V

    .line 8
    .line 9
    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    sput-object v0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mInstance:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 12
    .line 13
    return-void
.end method

.method public static synthetic p(Lcom/auraudio/music/tools/ScanMusicDialogTool;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->lambda$checkEnableScan$0(Z)V

    return-void
.end method

.method private registerEventBus()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->register(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method private showClearConfirmDialog(Landroid/app/Activity;Ljava/lang/Runnable;Ljava/lang/Runnable;)V
    .locals 3

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    const v1, 0x7f140154

    .line 4
    .line 5
    .line 6
    const/16 v2, 0x63

    .line 7
    .line 8
    invoke-direct {v0, p1, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 9
    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-virtual {v0, p1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 13
    .line 14
    .line 15
    const p1, 0x7f0d00d4

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, p1}, LP6/A;->o(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    const v1, 0x7f0a08fb

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    check-cast v1, Landroid/widget/TextView;

    .line 33
    .line 34
    const v2, 0x7f1305c5

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(I)V

    .line 38
    .line 39
    .line 40
    const v1, 0x7f0a08d1

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    new-instance v2, Lcom/auraudio/music/tools/M1;

    .line 48
    .line 49
    invoke-direct {v2, p2, v0}, Lcom/auraudio/music/tools/M1;-><init>(Ljava/lang/Runnable;LP6/A;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 53
    .line 54
    .line 55
    const p2, 0x7f0a08d2

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    new-instance p2, Lcom/auraudio/music/tools/N1;

    .line 63
    .line 64
    invoke-direct {p2, p3, v0}, Lcom/auraudio/music/tools/N1;-><init>(Ljava/lang/Runnable;LP6/A;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0}, LP6/A;->show()V

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method private showScanDialog()V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mScanDialog:LP6/A;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, LP6/A;->dismiss()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mScanDialog:LP6/A;

    .line 10
    .line 11
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->getActivity()Landroid/app/Activity;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-direct {p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->activityIsDestroy()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    return-void

    .line 22
    :cond_1
    new-instance v1, LP6/A;

    .line 23
    .line 24
    const v2, 0x7f140154

    .line 25
    .line 26
    .line 27
    const/16 v3, 0x63

    .line 28
    .line 29
    invoke-direct {v1, v0, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 30
    .line 31
    .line 32
    iput-object v1, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mScanDialog:LP6/A;

    .line 33
    .line 34
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->checkIsUserLandScreenSmallLayout(Landroid/content/Context;)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_2

    .line 39
    .line 40
    iget-object v1, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mScanDialog:LP6/A;

    .line 41
    .line 42
    const v2, 0x7f0d026a

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1, v2}, LP6/A;->o(I)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    iget-object v1, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mScanDialog:LP6/A;

    .line 50
    .line 51
    const v2, 0x7f0d0269

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1, v2}, LP6/A;->o(I)V

    .line 55
    .line 56
    .line 57
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mScanDialog:LP6/A;

    .line 58
    .line 59
    invoke-virtual {v1}, LP6/A;->s()Landroid/view/View;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    const v2, 0x7f0a06ba

    .line 64
    .line 65
    .line 66
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    check-cast v1, Landroid/widget/ProgressBar;

    .line 71
    .line 72
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    const v3, 0x7f08047f

    .line 77
    .line 78
    .line 79
    invoke-virtual {v2, v1, v3}, Lcom/auraudio/music/skinloader/a;->i0(Landroid/view/View;I)V

    .line 80
    .line 81
    .line 82
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    invoke-virtual {v2}, Lcom/auraudio/music/skinloader/a;->G()Z

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    const v3, 0x7f0a06bb

    .line 91
    .line 92
    .line 93
    if-eqz v2, :cond_3

    .line 94
    .line 95
    iget-object v2, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mScanDialog:LP6/A;

    .line 96
    .line 97
    invoke-virtual {v2}, LP6/A;->s()Landroid/view/View;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    check-cast v2, Landroid/widget/ImageView;

    .line 106
    .line 107
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 108
    .line 109
    .line 110
    move-result-object v3

    .line 111
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 112
    .line 113
    .line 114
    move-result-object v4

    .line 115
    invoke-virtual {v4}, Lcom/auraudio/music/skinloader/a;->u()I

    .line 116
    .line 117
    .line 118
    move-result v4

    .line 119
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getColor(I)I

    .line 120
    .line 121
    .line 122
    move-result v3

    .line 123
    sget-object v4, Landroid/graphics/PorterDuff$Mode;->SRC_ATOP:Landroid/graphics/PorterDuff$Mode;

    .line 124
    .line 125
    invoke-virtual {v2, v3, v4}, Landroid/widget/ImageView;->setColorFilter(ILandroid/graphics/PorterDuff$Mode;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v1}, Landroid/widget/ProgressBar;->getIndeterminateDrawable()Landroid/graphics/drawable/Drawable;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 137
    .line 138
    .line 139
    move-result-object v3

    .line 140
    invoke-virtual {v3}, Lcom/auraudio/music/skinloader/a;->u()I

    .line 141
    .line 142
    .line 143
    move-result v3

    .line 144
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getColor(I)I

    .line 145
    .line 146
    .line 147
    move-result v2

    .line 148
    invoke-virtual {v1, v2, v4}, Landroid/graphics/drawable/Drawable;->setColorFilter(ILandroid/graphics/PorterDuff$Mode;)V

    .line 149
    .line 150
    .line 151
    goto :goto_1

    .line 152
    :cond_3
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCAYIN()Z

    .line 153
    .line 154
    .line 155
    move-result v2

    .line 156
    if-eqz v2, :cond_4

    .line 157
    .line 158
    iget-object v2, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mScanDialog:LP6/A;

    .line 159
    .line 160
    invoke-virtual {v2}, LP6/A;->s()Landroid/view/View;

    .line 161
    .line 162
    .line 163
    move-result-object v2

    .line 164
    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 165
    .line 166
    .line 167
    move-result-object v2

    .line 168
    check-cast v2, Landroid/widget/ImageView;

    .line 169
    .line 170
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 171
    .line 172
    .line 173
    move-result-object v3

    .line 174
    const v4, 0x7f0603d8

    .line 175
    .line 176
    .line 177
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getColor(I)I

    .line 178
    .line 179
    .line 180
    move-result v3

    .line 181
    sget-object v5, Landroid/graphics/PorterDuff$Mode;->SRC_ATOP:Landroid/graphics/PorterDuff$Mode;

    .line 182
    .line 183
    invoke-virtual {v2, v3, v5}, Landroid/widget/ImageView;->setColorFilter(ILandroid/graphics/PorterDuff$Mode;)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {v1}, Landroid/widget/ProgressBar;->getIndeterminateDrawable()Landroid/graphics/drawable/Drawable;

    .line 187
    .line 188
    .line 189
    move-result-object v1

    .line 190
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 191
    .line 192
    .line 193
    move-result-object v2

    .line 194
    invoke-virtual {v2, v4}, Landroid/content/res/Resources;->getColor(I)I

    .line 195
    .line 196
    .line 197
    move-result v2

    .line 198
    invoke-virtual {v1, v2, v5}, Landroid/graphics/drawable/Drawable;->setColorFilter(ILandroid/graphics/PorterDuff$Mode;)V

    .line 199
    .line 200
    .line 201
    :cond_4
    :goto_1
    iget-object v1, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mScanDialog:LP6/A;

    .line 202
    .line 203
    invoke-virtual {v1}, LP6/A;->s()Landroid/view/View;

    .line 204
    .line 205
    .line 206
    move-result-object v1

    .line 207
    const v2, 0x7f0a012f

    .line 208
    .line 209
    .line 210
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 211
    .line 212
    .line 213
    move-result-object v1

    .line 214
    check-cast v1, Landroid/widget/TextView;

    .line 215
    .line 216
    invoke-direct {p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->getActivity()Landroid/app/Activity;

    .line 217
    .line 218
    .line 219
    move-result-object v2

    .line 220
    const v3, 0x7f1300ec

    .line 221
    .line 222
    .line 223
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v2

    .line 227
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 228
    .line 229
    .line 230
    iget-object v2, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mScanDialog:LP6/A;

    .line 231
    .line 232
    invoke-virtual {v2}, LP6/A;->s()Landroid/view/View;

    .line 233
    .line 234
    .line 235
    move-result-object v2

    .line 236
    const v3, 0x7f0a05bd

    .line 237
    .line 238
    .line 239
    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 240
    .line 241
    .line 242
    move-result-object v2

    .line 243
    check-cast v2, Landroid/widget/TextView;

    .line 244
    .line 245
    iget-object v3, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mScanDialog:LP6/A;

    .line 246
    .line 247
    invoke-virtual {v3}, LP6/A;->s()Landroid/view/View;

    .line 248
    .line 249
    .line 250
    move-result-object v3

    .line 251
    const v4, 0x7f0a0210

    .line 252
    .line 253
    .line 254
    invoke-virtual {v3, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 255
    .line 256
    .line 257
    move-result-object v3

    .line 258
    check-cast v3, Landroid/widget/TextView;

    .line 259
    .line 260
    iget-object v4, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mScanDialog:LP6/A;

    .line 261
    .line 262
    invoke-virtual {v4}, LP6/A;->s()Landroid/view/View;

    .line 263
    .line 264
    .line 265
    move-result-object v4

    .line 266
    const v5, 0x7f0a0211

    .line 267
    .line 268
    .line 269
    invoke-virtual {v4, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 270
    .line 271
    .line 272
    move-result-object v4

    .line 273
    check-cast v4, Landroid/widget/TextView;

    .line 274
    .line 275
    iget-object v5, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mScanDialog:LP6/A;

    .line 276
    .line 277
    iget-object v5, v5, LP6/A;->f:Landroid/widget/TextView;

    .line 278
    .line 279
    invoke-direct {p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->getActivity()Landroid/app/Activity;

    .line 280
    .line 281
    .line 282
    move-result-object v6

    .line 283
    const v7, 0x7f1305d2

    .line 284
    .line 285
    .line 286
    invoke-static {v6, v7}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object v6

    .line 290
    invoke-virtual {v5, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 291
    .line 292
    .line 293
    new-instance v5, Lcom/auraudio/music/tools/ScanMusicDialogTool$PositiveClickListener;

    .line 294
    .line 295
    invoke-direct {v5, p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool$PositiveClickListener;-><init>(Lcom/auraudio/music/tools/ScanMusicDialogTool;)V

    .line 296
    .line 297
    .line 298
    invoke-virtual {v1, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 299
    .line 300
    .line 301
    iget-object v1, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mScanDialog:LP6/A;

    .line 302
    .line 303
    new-instance v5, Lcom/auraudio/music/tools/Q1;

    .line 304
    .line 305
    invoke-direct {v5, p0}, Lcom/auraudio/music/tools/Q1;-><init>(Lcom/auraudio/music/tools/ScanMusicDialogTool;)V

    .line 306
    .line 307
    .line 308
    invoke-virtual {v1, v5}, Landroid/app/Dialog;->setOnKeyListener(Landroid/content/DialogInterface$OnKeyListener;)V

    .line 309
    .line 310
    .line 311
    iget-object v1, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mSortDialog:LP6/v1;

    .line 312
    .line 313
    if-eqz v1, :cond_5

    .line 314
    .line 315
    invoke-virtual {v1}, LP6/v1;->d()LP6/A;

    .line 316
    .line 317
    .line 318
    move-result-object v1

    .line 319
    invoke-virtual {v1}, Landroid/app/Dialog;->isShowing()Z

    .line 320
    .line 321
    .line 322
    move-result v1

    .line 323
    if-eqz v1, :cond_5

    .line 324
    .line 325
    iget-object v1, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mSortDialog:LP6/v1;

    .line 326
    .line 327
    invoke-virtual {v1}, LP6/v1;->c()V

    .line 328
    .line 329
    .line 330
    :cond_5
    new-instance v1, LP6/v1;

    .line 331
    .line 332
    invoke-direct {v1, v0}, LP6/v1;-><init>(Landroid/content/Context;)V

    .line 333
    .line 334
    .line 335
    iput-object v1, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mSortDialog:LP6/v1;

    .line 336
    .line 337
    const v5, 0x7f1301d4

    .line 338
    .line 339
    .line 340
    invoke-virtual {v1, v5}, LP6/v1;->l(I)V

    .line 341
    .line 342
    .line 343
    const-string v1, ""

    .line 344
    .line 345
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 346
    .line 347
    .line 348
    const-string v1, "0 "

    .line 349
    .line 350
    invoke-virtual {v3, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 351
    .line 352
    .line 353
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 354
    .line 355
    .line 356
    move-result-object v0

    .line 357
    const v1, 0x7f1301b9

    .line 358
    .line 359
    .line 360
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 361
    .line 362
    .line 363
    move-result-object v0

    .line 364
    invoke-virtual {v4, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 365
    .line 366
    .line 367
    iget-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mScanDialog:LP6/A;

    .line 368
    .line 369
    invoke-virtual {v0}, LP6/A;->show()V

    .line 370
    .line 371
    .line 372
    iget-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mScanDialog:LP6/A;

    .line 373
    .line 374
    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 375
    .line 376
    .line 377
    move-result-object v0

    .line 378
    const/16 v1, 0x80

    .line 379
    .line 380
    invoke-virtual {v0, v1, v1}, Landroid/view/Window;->setFlags(II)V

    .line 381
    .line 382
    .line 383
    const/4 v0, 0x0

    .line 384
    iput-boolean v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->isRefresh:Z

    .line 385
    .line 386
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 387
    .line 388
    .line 389
    move-result-wide v0

    .line 390
    iput-wide v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->startScanAt:J

    .line 391
    .line 392
    invoke-virtual {p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->setTimerUpdataProgress()V

    .line 393
    .line 394
    .line 395
    return-void
.end method

.method private showUsbTipsDialog(Landroid/app/Activity;Ljava/lang/Runnable;Ljava/lang/Runnable;)V
    .locals 3
    .param p2    # Ljava/lang/Runnable;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .param p3    # Ljava/lang/Runnable;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    const v1, 0x7f140154

    .line 4
    .line 5
    .line 6
    const/16 v2, 0x60

    .line 7
    .line 8
    invoke-direct {v0, p1, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 9
    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-virtual {v0, p1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 13
    .line 14
    .line 15
    const p1, 0x7f0d00ca

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, p1}, LP6/A;->o(I)V

    .line 19
    .line 20
    .line 21
    iget-object p1, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 22
    .line 23
    const v1, 0x7f1306da

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(I)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    const v1, 0x7f0a016d

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Landroid/widget/CheckBox;

    .line 41
    .line 42
    const v2, 0x7f0a092c

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    check-cast p1, Landroid/widget/TextView;

    .line 50
    .line 51
    const v2, 0x7f130482

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setText(I)V

    .line 55
    .line 56
    .line 57
    const/16 p1, 0x8

    .line 58
    .line 59
    invoke-virtual {v1, p1}, Landroid/view/View;->setVisibility(I)V

    .line 60
    .line 61
    .line 62
    new-instance p1, Lcom/auraudio/music/tools/Y1;

    .line 63
    .line 64
    invoke-direct {p1}, Lcom/auraudio/music/tools/Y1;-><init>()V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v1, p1}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 68
    .line 69
    .line 70
    iget-object p1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 71
    .line 72
    const v1, 0x7f1305c8

    .line 73
    .line 74
    .line 75
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(I)V

    .line 76
    .line 77
    .line 78
    iget-object p1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 79
    .line 80
    new-instance v1, Lcom/auraudio/music/tools/Z1;

    .line 81
    .line 82
    invoke-direct {v1, p2, v0}, Lcom/auraudio/music/tools/Z1;-><init>(Ljava/lang/Runnable;LP6/A;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 86
    .line 87
    .line 88
    iget-object p1, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 89
    .line 90
    const p2, 0x7f1300ec

    .line 91
    .line 92
    .line 93
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(I)V

    .line 94
    .line 95
    .line 96
    iget-object p1, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 97
    .line 98
    new-instance p2, Lcom/auraudio/music/tools/L1;

    .line 99
    .line 100
    invoke-direct {p2, p3, v0}, Lcom/auraudio/music/tools/L1;-><init>(Ljava/lang/Runnable;LP6/A;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v0}, LP6/A;->show()V

    .line 107
    .line 108
    .line 109
    return-void
.end method

.method private startScanImpl()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/server/JNIManager;->haveClien()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-static {}, Lcom/hiby/music/smartlink/service/BaseService;->clearCache()V

    .line 13
    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    const-string v2, ""

    .line 17
    .line 18
    invoke-static {v1, v0, v2}, Lcom/hiby/music/smartlink/server/JNIManager;->native_hl_notify_media_scan_state(ZILjava/lang/String;)I

    .line 19
    .line 20
    .line 21
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getScanFile()Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iget-object v2, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mScanStart:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStartListener;

    .line 30
    .line 31
    iget-boolean v3, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->isDataCleared:Z

    .line 32
    .line 33
    xor-int/2addr v1, v3

    .line 34
    invoke-interface {v0, v2, v1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->scan_start(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStartListener;Z)V

    .line 35
    .line 36
    .line 37
    invoke-static {}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->getInstance()Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->clearSortPolicy()V

    .line 42
    .line 43
    .line 44
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 45
    .line 46
    .line 47
    move-result-wide v0

    .line 48
    iput-wide v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->startScanAt:J

    .line 49
    .line 50
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->invalidCountOfAudioItems()V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method private unregisterEventBus()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->unregister(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method private updataDialogView()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getScanFile()Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mScanFile:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    new-instance v1, Lcom/auraudio/music/tools/ScanMusicDialogTool$3;

    .line 14
    .line 15
    invoke-direct {v1, p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool$3;-><init>(Lcom/auraudio/music/tools/ScanMusicDialogTool;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->get_scan_state(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStateListener;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method


# virtual methods
.method public checkEnableScan(Z)V
    .locals 6

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->getActivity()Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->activityIsDestroy()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_1

    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 18
    .line 19
    .line 20
    move-result-wide v1

    .line 21
    iget-wide v3, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->ignoreUsbAt:J

    .line 22
    .line 23
    sub-long/2addr v1, v3

    .line 24
    const-wide/16 v3, 0x3e8

    .line 25
    .line 26
    cmp-long v5, v1, v3

    .line 27
    .line 28
    if-lez v5, :cond_0

    .line 29
    .line 30
    invoke-static {}, Lcom/hiby/music/sdk/usb/SmartUsb;->get()Lcom/hiby/music/sdk/usb/SmartUsb;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v1}, Lcom/hiby/music/sdk/usb/SmartUsb;->getActiveDevices()Ljava/util/List;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-eqz v1, :cond_0

    .line 43
    .line 44
    new-instance v1, Lcom/auraudio/music/tools/P1;

    .line 45
    .line 46
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/tools/P1;-><init>(Lcom/auraudio/music/tools/ScanMusicDialogTool;Z)V

    .line 47
    .line 48
    .line 49
    const/4 p1, 0x0

    .line 50
    invoke-direct {p0, v0, v1, p1}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->showUsbTipsDialog(Landroid/app/Activity;Ljava/lang/Runnable;Ljava/lang/Runnable;)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :cond_0
    new-instance v1, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;

    .line 55
    .line 56
    invoke-direct {v1, v0}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;-><init>(Landroid/app/Activity;)V

    .line 57
    .line 58
    .line 59
    const v2, 0x7f130502

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    const v3, 0x7f130799

    .line 67
    .line 68
    .line 69
    invoke-static {v0, v3}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    new-instance v3, Lcom/auraudio/music/tools/ScanMusicDialogTool$2;

    .line 74
    .line 75
    invoke-direct {v3, p0, p1}, Lcom/auraudio/music/tools/ScanMusicDialogTool$2;-><init>(Lcom/auraudio/music/tools/ScanMusicDialogTool;Z)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v1, v2, v0, v3}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->checkPermissionsAndAcquire(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;)V

    .line 79
    .line 80
    .line 81
    :cond_1
    return-void
.end method

.method public getDataCleared()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->isDataCleared:Z

    .line 2
    .line 3
    return v0
.end method

.method public isScanDialogShowing()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mScanDialog:LP6/A;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    return v0
.end method

.method public onActivityPaused()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mScanDialog:LP6/A;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, LP6/A;->dismiss()V

    .line 7
    .line 8
    .line 9
    iput-object v1, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mScanDialog:LP6/A;

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mSortDialog:LP6/v1;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0}, LP6/v1;->d()LP6/A;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mSortDialog:LP6/v1;

    .line 26
    .line 27
    invoke-virtual {v0}, LP6/v1;->d()LP6/A;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0}, LP6/A;->dismiss()V

    .line 32
    .line 33
    .line 34
    iput-object v1, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mSortDialog:LP6/v1;

    .line 35
    .line 36
    :cond_1
    return-void
.end method

.method public onEvent(Lcom/auraudio/music/smartplayer/event/OnScanningEvent$OnScanDoneEvent;)V
    .locals 4
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 13
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iget-wide v2, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->startedAt:J

    sub-long/2addr v0, v2

    long-to-float v0, v0

    const/high16 v1, 0x447a0000    # 1000.0f

    div-float/2addr v0, v1

    .line 14
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    const/4 v1, 0x1

    new-array v1, v1, [Ljava/lang/Object;

    const/4 v2, 0x0

    aput-object v0, v1, v2

    const-string v0, "%.2fs"

    invoke-static {v0, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    .line 15
    const-class v1, Lcom/auraudio/music/tools/SmartPlayerApplication;

    invoke-static {v1}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "scanmusic took:"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 16
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v0

    invoke-virtual {v0, p1}, Lorg/greenrobot/eventbus/EventBus;->removeStickyEvent(Ljava/lang/Object;)Z

    return-void
.end method

.method public onEvent(Lcom/auraudio/music/smartplayer/event/OnScanningEvent$OnScanStartEvent;)V
    .locals 2
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 11
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->startedAt:J

    .line 12
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v0

    invoke-virtual {v0, p1}, Lorg/greenrobot/eventbus/EventBus;->removeStickyEvent(Ljava/lang/Object;)Z

    return-void
.end method

.method public onEvent(Lcom/auraudio/music/smartplayer/event/OnScanningEvent;)V
    .locals 2
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 8
    iget-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mScanDialog:LP6/A;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    move-result-object v0

    const v1, 0x7f0a08f3

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    .line 9
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/event/OnScanningEvent;->getFilePath()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 10
    :cond_1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v0

    invoke-virtual {v0, p1}, Lorg/greenrobot/eventbus/EventBus;->removeStickyEvent(Ljava/lang/Object;)Z

    return-void
.end method

.method public onEvent(Lcom/auraudio/music/smartplayer/event/ScanEvent;)V
    .locals 2
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    iget v0, p1, Lcom/auraudio/music/smartplayer/event/ScanEvent;->mScanType:I

    if-nez v0, :cond_4

    .line 2
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    move-result-object v0

    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->OnPauseAll()V

    .line 3
    iget v0, p1, Lcom/auraudio/music/smartplayer/event/ScanEvent;->mComeFrom:I

    if-nez v0, :cond_1

    .line 4
    iget-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mScanDialog:LP6/A;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    move-result v0

    if-nez v0, :cond_3

    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->showScanDialog()V

    goto :goto_0

    :cond_1
    const/4 v1, 0x1

    if-ne v0, v1, :cond_2

    .line 5
    invoke-virtual {p0, v1}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->checkEnableScan(Z)V

    goto :goto_0

    :cond_2
    const/4 v1, 0x2

    if-ne v0, v1, :cond_3

    .line 6
    invoke-virtual {p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->startScan()V

    .line 7
    :cond_3
    :goto_0
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v0

    invoke-virtual {v0, p1}, Lorg/greenrobot/eventbus/EventBus;->removeStickyEvent(Ljava/lang/Object;)Z

    :cond_4
    return-void
.end method

.method public setActivity(Landroid/app/Activity;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 4
    .line 5
    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iput-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mActivityWeakReference:Ljava/lang/ref/WeakReference;

    .line 9
    .line 10
    invoke-direct {p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->dismissScanDialog()V

    .line 11
    .line 12
    .line 13
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getScanFile()Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->init(Landroid/app/Activity;)V

    .line 22
    .line 23
    .line 24
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getScanFile()Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    instance-of v0, v0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;

    .line 33
    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getScanFile()Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;

    .line 45
    .line 46
    new-instance v1, Lcom/auraudio/music/tools/ScanMusicDialogTool$1;

    .line 47
    .line 48
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/tools/ScanMusicDialogTool$1;-><init>(Lcom/auraudio/music/tools/ScanMusicDialogTool;Landroid/app/Activity;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->setOnFilesPermissionListener(Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$OnFilesPermissionListener;)V

    .line 52
    .line 53
    .line 54
    :cond_1
    const/4 p1, 0x0

    .line 55
    iput-boolean p1, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->isRefresh:Z

    .line 56
    .line 57
    return-void
.end method

.method public setTimerUpdataProgress()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mTimer:Ljava/util/Timer;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/Timer;->cancel()V

    .line 6
    .line 7
    .line 8
    :cond_0
    new-instance v0, Ljava/util/Timer;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/util/Timer;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mTimer:Ljava/util/Timer;

    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->timerTask:Ljava/util/TimerTask;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/util/TimerTask;->cancel()Z

    .line 20
    .line 21
    .line 22
    :cond_1
    new-instance v0, Lcom/auraudio/music/tools/ScanMusicDialogTool$UpdateScanTask;

    .line 23
    .line 24
    invoke-direct {v0, p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool$UpdateScanTask;-><init>(Lcom/auraudio/music/tools/ScanMusicDialogTool;)V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->timerTask:Ljava/util/TimerTask;

    .line 28
    .line 29
    iget-object v1, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool;->mTimer:Ljava/util/Timer;

    .line 30
    .line 31
    const-wide/16 v2, 0x64

    .line 32
    .line 33
    invoke-virtual {v1, v0, v2, v3}, Ljava/util/Timer;->schedule(Ljava/util/TimerTask;J)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public startScan()V
    .locals 5

    .line 1
    const-string v0, "ScanMusicDialogTool"

    .line 2
    .line 3
    const-string v1, "#Check Scan sate# startScan"

    .line 4
    .line 5
    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_3

    .line 17
    .line 18
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/server/JNIManager;->haveClien()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    :try_start_0
    invoke-static {}, La5/g;->f()La5/g;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, La5/g;->d()J

    .line 34
    .line 35
    .line 36
    move-result-wide v0

    .line 37
    const-wide/16 v2, 0x0

    .line 38
    .line 39
    cmp-long v4, v0, v2

    .line 40
    .line 41
    if-nez v4, :cond_1

    .line 42
    .line 43
    new-instance v0, Ljava/lang/Thread;

    .line 44
    .line 45
    new-instance v1, Lcom/auraudio/music/tools/T1;

    .line 46
    .line 47
    invoke-direct {v1, p0}, Lcom/auraudio/music/tools/T1;-><init>(Lcom/auraudio/music/tools/ScanMusicDialogTool;)V

    .line 48
    .line 49
    .line 50
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :catchall_0
    move-exception v0

    .line 58
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 59
    .line 60
    .line 61
    :cond_1
    invoke-direct {p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->activityIsDestroy()Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-eqz v0, :cond_2

    .line 66
    .line 67
    return-void

    .line 68
    :cond_2
    new-instance v0, Lcom/auraudio/music/tools/U1;

    .line 69
    .line 70
    invoke-direct {v0, p0}, Lcom/auraudio/music/tools/U1;-><init>(Lcom/auraudio/music/tools/ScanMusicDialogTool;)V

    .line 71
    .line 72
    .line 73
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :cond_3
    :goto_0
    new-instance v0, Ljava/lang/Thread;

    .line 78
    .line 79
    new-instance v1, Lcom/auraudio/music/tools/S1;

    .line 80
    .line 81
    invoke-direct {v1, p0}, Lcom/auraudio/music/tools/S1;-><init>(Lcom/auraudio/music/tools/ScanMusicDialogTool;)V

    .line 82
    .line 83
    .line 84
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 88
    .line 89
    .line 90
    return-void
.end method

.method public startScanFull()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/Thread;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/tools/X1;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/tools/X1;-><init>(Lcom/auraudio/music/tools/ScanMusicDialogTool;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 12
    .line 13
    .line 14
    return-void
.end method
