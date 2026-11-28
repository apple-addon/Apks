.class public Lcom/auraudio/music/Presenter/LanActivityPresenter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt5/A;


# instance fields
.field private mActivity:Landroid/app/Activity;

.field private mAllServiceList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LH4/t;",
            ">;"
        }
    .end annotation
.end field

.field private mDialog:LP6/K0;

.field private mDlnaDeviceSearchCallback:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaDeviceSearchCallback;

.field private mDlnaManager:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

.field private mDlnaNames:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private mSmbDeviceSearchCallback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbDeviceSearchCallback;

.field private mSmbManager:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

.field private mSmbNames:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private mView:Lt5/A$a;

.field private type:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x3

    .line 5
    iput v0, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->type:I

    .line 6
    .line 7
    new-instance v0, Lcom/auraudio/music/Presenter/LanActivityPresenter$1;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/LanActivityPresenter$1;-><init>(Lcom/auraudio/music/Presenter/LanActivityPresenter;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mDlnaDeviceSearchCallback:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaDeviceSearchCallback;

    .line 13
    .line 14
    new-instance v0, Lcom/auraudio/music/Presenter/LanActivityPresenter$2;

    .line 15
    .line 16
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/LanActivityPresenter$2;-><init>(Lcom/auraudio/music/Presenter/LanActivityPresenter;)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mSmbDeviceSearchCallback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbDeviceSearchCallback;

    .line 20
    .line 21
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Presenter/LanActivityPresenter;Ljava/util/List;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/LanActivityPresenter;->lambda$updateData$2(Ljava/util/List;Z)V

    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/Presenter/LanActivityPresenter;Ljava/util/List;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/LanActivityPresenter;->updateAllService(Ljava/util/List;Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$100(Lcom/auraudio/music/Presenter/LanActivityPresenter;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/Presenter/LanActivityPresenter;)Lt5/A$a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mView:Lt5/A$a;

    .line 2
    .line 3
    return-object p0
.end method

.method private addServerItem()V
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->getLastDlnaDevice()Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->getLastDlnaDevice()Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v1, 0x0

    .line 30
    :goto_0
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->setName(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    const-string v1, "{}"

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->setTarget(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    const/4 v1, 0x1

    .line 39
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->setCount(I)V

    .line 40
    .line 41
    .line 42
    const/4 v1, 0x2

    .line 43
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->setType(I)V

    .line 44
    .line 45
    .line 46
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    iget-object v2, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 51
    .line 52
    invoke-virtual {v1, v2, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager;->saveServerItem(Landroid/content/Context;Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;)Z

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public static synthetic b(LH4/t;LH4/t;)I
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Presenter/LanActivityPresenter;->lambda$updateAllService$3(LH4/t;LH4/t;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic c(Lcom/auraudio/music/Presenter/LanActivityPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/LanActivityPresenter;->lambda$showNetworkError$0()V

    return-void
.end method

.method private clearAllDevices()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mAllServiceList:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mDlnaNames:Ljava/util/List;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 13
    .line 14
    .line 15
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mSmbNames:Ljava/util/List;

    .line 16
    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 20
    .line 21
    .line 22
    :cond_2
    return-void
.end method

.method public static synthetic d(Lcom/auraudio/music/Presenter/LanActivityPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/LanActivityPresenter;->lambda$updateData$1()V

    return-void
.end method

.method private doSearch()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/tools/NetStatus;->isNetwork_Normal(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 11
    .line 12
    const v1, 0x7f13034e

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mSmbManager:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->isScanning()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    return-void

    .line 31
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mView:Lt5/A$a;

    .line 32
    .line 33
    const/4 v1, 0x1

    .line 34
    invoke-interface {v0, v1}, Lt5/A$a;->u0(Z)V

    .line 35
    .line 36
    .line 37
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/LanActivityPresenter;->queueNextSearchIp()V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method private initDialog()V
    .locals 2

    .line 1
    new-instance v0, LP6/K0;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    invoke-direct {v0, v1}, LP6/K0;-><init>(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    iput-object v0, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mDialog:LP6/K0;

    .line 9
    .line 10
    return-void
.end method

.method private initDlna()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mDlnaManager:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 6
    .line 7
    return-void
.end method

.method private initLastServices()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mDlnaManager:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->checkIsFirstTime()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mDlnaManager:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->getLastDevices()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mSmbManager:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 16
    .line 17
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->getLastDevices()Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/Presenter/LanActivityPresenter;->updateAllService(Ljava/util/List;Ljava/util/List;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method private initSmb()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mSmbManager:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 6
    .line 7
    return-void
.end method

.method private synthetic lambda$showNetworkError$0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mView:Lt5/A$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, Lt5/A$a;->u0(Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private static synthetic lambda$updateAllService$3(LH4/t;LH4/t;)I
    .locals 0

    .line 1
    iget-object p0, p0, LH4/t;->a:Ljava/lang/String;

    .line 2
    .line 3
    iget-object p1, p1, LH4/t;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Ljava/lang/String;->compareTo(Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method private synthetic lambda$updateData$1()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mView:Lt5/A$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, Lt5/A$a;->u0(Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private synthetic lambda$updateData$2(Ljava/util/List;Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mView:Lt5/A$a;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lt5/A$a;->a1(Ljava/util/List;Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private queueNextSearchIp()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/tools/NetStatus;->isNetwork_Normal(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/LanActivityPresenter;->showNetworkError()V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 14
    .line 15
    invoke-static {v0}, Lcom/auraudio/music/tools/NetStatus;->isWifi(Landroid/content/Context;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/LanActivityPresenter;->showNetworkError()V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mSmbManager:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 26
    .line 27
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->isScanning()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 34
    .line 35
    const v1, 0x7f13034e

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_2
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/LanActivityPresenter;->clearAllDevices()V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mAllServiceList:Ljava/util/List;

    .line 50
    .line 51
    const/4 v1, 0x0

    .line 52
    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/Presenter/LanActivityPresenter;->updateData(Ljava/util/List;Z)V

    .line 53
    .line 54
    .line 55
    iget v0, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->type:I

    .line 56
    .line 57
    const/4 v1, 0x1

    .line 58
    const/4 v2, 0x3

    .line 59
    if-eq v0, v1, :cond_3

    .line 60
    .line 61
    if-ne v0, v2, :cond_4

    .line 62
    .line 63
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mDlnaManager:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 64
    .line 65
    iget-object v1, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mDlnaDeviceSearchCallback:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaDeviceSearchCallback;

    .line 66
    .line 67
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->search(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaDeviceSearchCallback;)V

    .line 68
    .line 69
    .line 70
    :cond_4
    iget v0, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->type:I

    .line 71
    .line 72
    const/4 v1, 0x2

    .line 73
    if-eq v0, v1, :cond_5

    .line 74
    .line 75
    if-ne v0, v2, :cond_6

    .line 76
    .line 77
    :cond_5
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mSmbManager:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 78
    .line 79
    iget-object v1, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mSmbDeviceSearchCallback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbDeviceSearchCallback;

    .line 80
    .line 81
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->search(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbDeviceSearchCallback;)V

    .line 82
    .line 83
    .line 84
    :cond_6
    return-void
.end method

.method private showNetworkError()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/Presenter/M1;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/M1;-><init>(Lcom/auraudio/music/Presenter/LanActivityPresenter;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private updateAllService(Ljava/util/List;Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iput-object p1, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mDlnaNames:Ljava/util/List;

    .line 4
    .line 5
    :cond_0
    if-eqz p2, :cond_1

    .line 6
    .line 7
    iput-object p2, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mSmbNames:Ljava/util/List;

    .line 8
    .line 9
    :cond_1
    new-instance p1, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    :try_start_0
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mDlnaNames:Ljava/util/List;

    .line 15
    .line 16
    if-eqz p2, :cond_2

    .line 17
    .line 18
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Ljava/lang/String;

    .line 33
    .line 34
    new-instance v1, LH4/t;

    .line 35
    .line 36
    const/4 v2, 0x5

    .line 37
    invoke-direct {v1, v2, v0}, LH4/t;-><init>(ILjava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :catch_0
    move-exception p1

    .line 45
    goto :goto_2

    .line 46
    :cond_2
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mSmbNames:Ljava/util/List;

    .line 47
    .line 48
    if-eqz p2, :cond_4

    .line 49
    .line 50
    new-instance p2, Ljava/util/HashMap;

    .line 51
    .line 52
    invoke-direct {p2}, Ljava/util/HashMap;-><init>()V

    .line 53
    .line 54
    .line 55
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mSmbNames:Ljava/util/List;

    .line 56
    .line 57
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-eqz v1, :cond_3

    .line 66
    .line 67
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    check-cast v1, Ljava/lang/String;

    .line 72
    .line 73
    new-instance v2, LH4/t;

    .line 74
    .line 75
    const/4 v3, 0x6

    .line 76
    invoke-direct {v2, v3, v1}, LH4/t;-><init>(ILjava/lang/String;)V

    .line 77
    .line 78
    .line 79
    invoke-interface {p2, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_3
    new-instance v0, Ljava/util/ArrayList;

    .line 84
    .line 85
    invoke-interface {p2}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 86
    .line 87
    .line 88
    move-result-object p2

    .line 89
    invoke-direct {v0, p2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 90
    .line 91
    .line 92
    new-instance p2, Lcom/auraudio/music/Presenter/L1;

    .line 93
    .line 94
    invoke-direct {p2}, Lcom/auraudio/music/Presenter/L1;-><init>()V

    .line 95
    .line 96
    .line 97
    invoke-static {v0, p2}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 98
    .line 99
    .line 100
    invoke-interface {p1, v0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 101
    .line 102
    .line 103
    :cond_4
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mSmbManager:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 104
    .line 105
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->isScanning()Z

    .line 106
    .line 107
    .line 108
    move-result p2

    .line 109
    xor-int/lit8 p2, p2, 0x1

    .line 110
    .line 111
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/LanActivityPresenter;->updateData(Ljava/util/List;Z)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 112
    .line 113
    .line 114
    goto :goto_3

    .line 115
    :goto_2
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 116
    .line 117
    .line 118
    :goto_3
    return-void
.end method

.method private updateData(Ljava/util/List;Z)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LH4/t;",
            ">;Z)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/Presenter/N1;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/N1;-><init>(Lcom/auraudio/music/Presenter/LanActivityPresenter;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mAllServiceList:Ljava/util/List;

    .line 12
    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 23
    .line 24
    new-instance v1, Lcom/auraudio/music/Presenter/O1;

    .line 25
    .line 26
    invoke-direct {v1, p0, p1, p2}, Lcom/auraudio/music/Presenter/O1;-><init>(Lcom/auraudio/music/Presenter/LanActivityPresenter;Ljava/util/List;Z)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 30
    .line 31
    .line 32
    :cond_1
    :goto_0
    return-void
.end method


# virtual methods
.method public onDestroy()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->stopSearch()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onItemClick(Landroid/view/View;I)V
    .locals 6

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/tools/NetStatus;->isNetwork_Normal(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mSmbManager:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->stopSearch()V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mView:Lt5/A$a;

    .line 16
    .line 17
    invoke-interface {p1}, Lt5/A$a;->G()Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    if-eqz p1, :cond_4

    .line 22
    .line 23
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mView:Lt5/A$a;

    .line 24
    .line 25
    invoke-interface {p1}, Lt5/A$a;->G()Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-eqz p1, :cond_4

    .line 34
    .line 35
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mView:Lt5/A$a;

    .line 36
    .line 37
    invoke-interface {p1}, Lt5/A$a;->G()Ljava/util/List;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    if-lt p2, p1, :cond_1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mView:Lt5/A$a;

    .line 49
    .line 50
    invoke-interface {p1}, Lt5/A$a;->G()Ljava/util/List;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    check-cast p1, LH4/t;

    .line 59
    .line 60
    iget v0, p1, LH4/t;->b:I

    .line 61
    .line 62
    const/4 v1, 0x5

    .line 63
    if-ne v0, v1, :cond_2

    .line 64
    .line 65
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mDlnaManager:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 66
    .line 67
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->createRootPath(I)Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 68
    .line 69
    .line 70
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mView:Lt5/A$a;

    .line 71
    .line 72
    invoke-interface {p1}, Lt5/A$a;->F0()V

    .line 73
    .line 74
    .line 75
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/LanActivityPresenter;->addServerItem()V

    .line 76
    .line 77
    .line 78
    return-void

    .line 79
    :cond_2
    const/4 p2, 0x6

    .line 80
    if-ne v0, p2, :cond_4

    .line 81
    .line 82
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    const-string v1, "type_smb_plugin_smbj_rpc"

    .line 91
    .line 92
    invoke-virtual {p2, v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->savePluginTypeInSP(Landroid/content/Context;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    iget-object p1, p1, LH4/t;->a:Ljava/lang/String;

    .line 96
    .line 97
    sget-object p2, Lcom/auraudio/music/smartplayer/utils/RecorderL;->signSplit:Ljava/lang/String;

    .line 98
    .line 99
    invoke-virtual {p1, p2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    const/4 p2, 0x0

    .line 104
    aget-object v1, p1, p2

    .line 105
    .line 106
    const/4 p2, 0x1

    .line 107
    aget-object v2, p1, p2

    .line 108
    .line 109
    const/4 p2, 0x2

    .line 110
    aget-object v3, p1, p2

    .line 111
    .line 112
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mSmbManager:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 113
    .line 114
    invoke-virtual {p1, v1, v2, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->readMemoryDevice(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 115
    .line 116
    .line 117
    move-result-object v5

    .line 118
    invoke-virtual {v5}, Lcom/hiby/music/sdk/net/smb/SmbDevice;->isShowDialog()Z

    .line 119
    .line 120
    .line 121
    move-result p1

    .line 122
    if-eqz p1, :cond_3

    .line 123
    .line 124
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mDialog:LP6/K0;

    .line 125
    .line 126
    invoke-virtual {p1, v1, v2, v3, v5}, LP6/K0;->W(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/hiby/music/sdk/net/smb/SmbDevice;)V

    .line 127
    .line 128
    .line 129
    goto :goto_0

    .line 130
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mSmbManager:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 131
    .line 132
    invoke-virtual {p1, v5}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->getFileUrl(Lcom/hiby/music/sdk/net/smb/SmbDevice;)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v4

    .line 136
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mDialog:LP6/K0;

    .line 137
    .line 138
    invoke-virtual/range {v0 .. v5}, LP6/K0;->v(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/hiby/music/sdk/net/smb/SmbDevice;)V

    .line 139
    .line 140
    .line 141
    :cond_4
    :goto_0
    return-void
.end method

.method public onItemLongClick(Landroid/view/View;I)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mSmbManager:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->stopSearch()V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mAllServiceList:Ljava/util/List;

    .line 7
    .line 8
    if-eqz p1, :cond_1

    .line 9
    .line 10
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mAllServiceList:Ljava/util/List;

    .line 17
    .line 18
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-lt p2, p1, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mAllServiceList:Ljava/util/List;

    .line 26
    .line 27
    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    check-cast p1, LH4/t;

    .line 32
    .line 33
    iget p1, p1, LH4/t;->b:I

    .line 34
    .line 35
    const/4 v0, 0x6

    .line 36
    if-ne p1, v0, :cond_1

    .line 37
    .line 38
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    const-string v1, "type_smb_plugin_smbj_rpc"

    .line 47
    .line 48
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->savePluginTypeInSP(Landroid/content/Context;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mAllServiceList:Ljava/util/List;

    .line 52
    .line 53
    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    check-cast p1, LH4/t;

    .line 58
    .line 59
    iget-object p1, p1, LH4/t;->a:Ljava/lang/String;

    .line 60
    .line 61
    sget-object p2, Lcom/auraudio/music/smartplayer/utils/RecorderL;->signSplit:Ljava/lang/String;

    .line 62
    .line 63
    invoke-virtual {p1, p2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    const/4 p2, 0x0

    .line 68
    aget-object p2, p1, p2

    .line 69
    .line 70
    const/4 v0, 0x1

    .line 71
    aget-object v0, p1, v0

    .line 72
    .line 73
    const/4 v1, 0x2

    .line 74
    aget-object p1, p1, v1

    .line 75
    .line 76
    iget-object v1, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mSmbManager:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 77
    .line 78
    invoke-virtual {v1, p2, v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->readMemoryDevice(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    iget-object v2, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mDialog:LP6/K0;

    .line 83
    .line 84
    invoke-virtual {v2, p2, v0, p1, v1}, LP6/K0;->W(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/hiby/music/sdk/net/smb/SmbDevice;)V

    .line 85
    .line 86
    .line 87
    :cond_1
    :goto_0
    return-void
.end method

.method public onPause()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->stopSearch()V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->dismissProgress()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onRefreshClick()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/LanActivityPresenter;->doSearch()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onSearchClick()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/LanActivityPresenter;->doSearch()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public setType(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->type:I

    .line 2
    .line 3
    return-void
.end method

.method public setView(Lt5/A$a;Landroid/app/Activity;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/auraudio/music/Presenter/LanActivityPresenter;->mView:Lt5/A$a;

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/LanActivityPresenter;->initDialog()V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/LanActivityPresenter;->initDlna()V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/LanActivityPresenter;->initSmb()V

    .line 12
    .line 13
    .line 14
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/LanActivityPresenter;->initLastServices()V

    .line 15
    .line 16
    .line 17
    return-void
.end method
