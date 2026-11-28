.class public Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$TimeOutTask;
    }
.end annotation


# static fields
.field private static final mRootPath:Ljava/lang/String; = "2#0@[06]\\"


# instance fields
.field private cancelListener:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanCancelListener;

.field private isEnableListener:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;

.field private isScanAll:Z

.field private mContext:Landroid/content/Context;

.field private mCurrentPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

.field private mScanState:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;

.field private mSelectList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private mSmartLinkListener:Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;

.field private mTimeOutIndex:I

.field private mTimeOutTask:Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$TimeOutTask;

.field private mTimer:Ljava/util/Timer;

.field private startListener:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStartListener;

.field private stateListener:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStateListener;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->isScanAll:Z

    .line 6
    .line 7
    sget-object v0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;->SCAN_DONE:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;

    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->mScanState:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->mTimeOutIndex:I

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->mCurrentPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 16
    .line 17
    new-instance v0, Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->mSelectList:Ljava/util/List;

    .line 23
    .line 24
    new-instance v0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$1;

    .line 25
    .line 26
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$1;-><init>(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;)V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->mSmartLinkListener:Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;

    .line 30
    .line 31
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->mContext:Landroid/content/Context;

    .line 32
    .line 33
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->mSmartLinkListener:Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;

    .line 38
    .line 39
    invoke-virtual {p1, v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->addOnStateEventListener(Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->mTimeOutIndex:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$008(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;)I
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->mTimeOutIndex:I

    .line 2
    .line 3
    add-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    iput v1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->mTimeOutIndex:I

    .line 6
    .line 7
    return v0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;)Ljava/util/Timer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->mTimer:Ljava/util/Timer;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->mScanState:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$202(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->mScanState:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$300(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->isEnableListener:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$400(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStartListener;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->startListener:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStartListener;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$500(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanCancelListener;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->cancelListener:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanCancelListener;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$600(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStateListener;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->stateListener:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStateListener;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$700(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->cancelTimeOutThread()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$800(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->mCurrentPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$802(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->mCurrentPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 2
    .line 3
    return-object p1
.end method

.method private cancelTimeOutThread()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->mTimeOutTask:Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$TimeOutTask;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$TimeOutTask;->cancelTask()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method private getScanDirectory()Ljava/lang/String;
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->isScanAll:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string v0, "{\\}"

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->mSelectList:Ljava/util/List;

    .line 9
    .line 10
    if-eqz v0, :cond_4

    .line 11
    .line 12
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    const-string v1, "{"

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->mSelectList:Ljava/util/List;

    .line 31
    .line 32
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-ge v1, v2, :cond_3

    .line 37
    .line 38
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->mSelectList:Ljava/util/List;

    .line 39
    .line 40
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    check-cast v2, Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->mSelectList:Ljava/util/List;

    .line 50
    .line 51
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    add-int/lit8 v2, v2, -0x1

    .line 56
    .line 57
    if-eq v1, v2, :cond_2

    .line 58
    .line 59
    const-string v2, ","

    .line 60
    .line 61
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_3
    const-string v1, "}"

    .line 68
    .line 69
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    return-object v0

    .line 77
    :cond_4
    :goto_1
    const-string v0, "{}"

    .line 78
    .line 79
    return-object v0
.end method


# virtual methods
.method public checkIsBelongToRoot(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public checkIsRoot(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Z
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v1, "2#0@[06]"

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    const-string v0, "2#0@[06]\\"

    .line 25
    .line 26
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-eqz p1, :cond_0

    .line 31
    .line 32
    const/4 p1, 0x1

    .line 33
    return p1

    .line 34
    :cond_0
    const/4 p1, 0x0

    .line 35
    return p1
.end method

.method public checkScanEnable(ZLcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;Z)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->isEnableListener:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;

    .line 2
    .line 3
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->isScanAll:Z

    .line 4
    .line 5
    sget-object p2, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;->SCAN_CHECKING:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;

    .line 6
    .line 7
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->mScanState:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;

    .line 8
    .line 9
    invoke-static {p1}, Lcom/hiby/music/smartlink/controller/ScanControlService;->setScanMusicFromRemote(Z)Z

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->setTimeOutThread()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public check_has_scan(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$CheckHasScan;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$CheckHasScan;->onCheckHasScan(Z)V

    .line 5
    .line 6
    .line 7
    :cond_0
    return-void
.end method

.method public clearData()V
    .locals 0

    return-void
.end method

.method public getCurrentPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->mCurrentPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string v1, ""

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    :cond_0
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkMediaPath;

    .line 14
    .line 15
    const-string v1, "2#0@[06]\\"

    .line 16
    .line 17
    invoke-direct {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkMediaPath;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->mCurrentPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 21
    .line 22
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->mCurrentPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 23
    .line 24
    return-object v0
.end method

.method public getLastSelectPath()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->mSelectList:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPathsFromRoot()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;",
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
    return-object v0
.end method

.method public getRootName()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "\\"

    .line 2
    .line 3
    return-object v0
.end method

.method public get_scan_config(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;)V
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$2;->$SwitchMap$com$hiby$music$smartplayer$contentprovider$filescan$IScanFile$ScanConfig:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    aget v0, v0, v1

    .line 8
    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-interface {p2, p1, v1, v1, v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;->onScanConfig(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;ZZZ)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public get_scan_state(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStateListener;)V
    .locals 8

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->stateListener:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStateListener;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->mScanState:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;

    .line 4
    .line 5
    sget-object v1, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;->SCANNING:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;

    .line 6
    .line 7
    if-eq v0, v1, :cond_1

    .line 8
    .line 9
    sget-object v1, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;->SCAN_STOPING:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;

    .line 10
    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getScanInfo()Lcom/hiby/music/smartlink/source/ScanInfo;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/source/ScanInfo;->getShowName()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/source/ScanInfo;->getScanCount()I

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    const/4 v6, 0x0

    .line 31
    const/4 v7, 0x0

    .line 32
    const/4 v4, 0x0

    .line 33
    const/4 v5, 0x0

    .line 34
    move-object v1, p1

    .line 35
    invoke-interface/range {v1 .. v7}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStateListener;->onScanState(Ljava/lang/String;IZZII)V

    .line 36
    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_1
    :goto_0
    invoke-static {}, Lcom/hiby/music/smartlink/controller/ScanControlService;->getScanStateFromRemote()Z

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->setTimeOutThread()V

    .line 43
    .line 44
    .line 45
    :goto_1
    return-void
.end method

.method public init(Landroid/app/Activity;)V
    .locals 0

    return-void
.end method

.method public isScan()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->mScanState:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;

    .line 2
    .line 3
    sget-object v1, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;->SCANNING:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public onDestory()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->mSmartLinkListener:Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->removeOnStateEventListener(Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public saveCurrentPath(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Z)V
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkMediaPath;

    .line 4
    .line 5
    const-string p2, "2#0@[06]\\"

    .line 6
    .line 7
    invoke-direct {p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkMediaPath;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->mCurrentPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->mCurrentPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 14
    .line 15
    :goto_0
    return-void
.end method

.method public saveSelectPath(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->mSelectList:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public scan_cancel(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanCancelListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->cancelListener:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanCancelListener;

    .line 2
    .line 3
    sget-object p1, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;->SCAN_STOPING:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;

    .line 4
    .line 5
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->mScanState:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;

    .line 6
    .line 7
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getScanInfo()Lcom/hiby/music/smartlink/source/ScanInfo;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/source/ScanInfo;->getDirectory()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-static {p1}, Lcom/hiby/music/smartlink/controller/ScanControlService;->stopScanMusicFromRemote(Ljava/lang/String;)Z

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->setTimeOutThread()V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public scan_start(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStartListener;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->startListener:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStartListener;

    .line 2
    .line 3
    sget-object p1, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;->SCAN_STARTING:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;

    .line 4
    .line 5
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->mScanState:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->getScanDirectory()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {p1}, Lcom/hiby/music/smartlink/controller/ScanControlService;->startScanMusicFromRemote(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->setTimeOutThread()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public setTimeOutThread()V
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->cancelTimeOutThread()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/Timer;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/Timer;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->mTimer:Ljava/util/Timer;

    .line 10
    .line 11
    new-instance v0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$TimeOutTask;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->mScanState:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;

    .line 14
    .line 15
    invoke-direct {v0, p0, v1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$TimeOutTask;-><init>(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->mTimeOutTask:Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$TimeOutTask;

    .line 19
    .line 20
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->mTimer:Ljava/util/Timer;

    .line 21
    .line 22
    const-wide/16 v2, 0xbb8

    .line 23
    .line 24
    invoke-virtual {v1, v0, v2, v3}, Ljava/util/Timer;->schedule(Ljava/util/TimerTask;J)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public set_scan_config(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;ZLcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;)V
    .locals 1

    .line 1
    sget-object p2, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$2;->$SwitchMap$com$hiby$music$smartplayer$contentprovider$filescan$IScanFile$ScanConfig:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    aget p2, p2, v0

    .line 8
    .line 9
    if-eqz p3, :cond_0

    .line 10
    .line 11
    const/4 p2, 0x0

    .line 12
    invoke-interface {p3, p1, p2, p2, p2}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;->onScanConfig(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;ZZZ)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method
