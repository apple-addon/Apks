.class public Lcom/auraudio/music/tools/HiByLinkSettingUtils;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/tools/HiByLinkSettingUtils$HiByEventLiemter;,
        Lcom/auraudio/music/tools/HiByLinkSettingUtils$SettingUtilGetValueLienter;
    }
.end annotation


# static fields
.field public static final DialogShow:I = 0x66

.field public static final IS_SUPPORT_HIBYLINK_SETTINGS:Ljava/lang/String; = "Is_Support_HiByLink_Settings"

.field public static final NewPageShow:I = 0x67

.field public static final SwitchButtn:I = 0x65

.field private static final TAG:Ljava/lang/String; = "HiByLinkSettingUtils"

.field private static utils:Lcom/auraudio/music/tools/HiByLinkSettingUtils;


# instance fields
.field private mHiByEventLiemter:Lcom/auraudio/music/tools/HiByLinkSettingUtils$HiByEventLiemter;

.field private mIsGettingValue:Z

.field private mLsenterlist:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/HiByLinkSettingUtils$SettingUtilGetValueLienter;",
            ">;"
        }
    .end annotation
.end field

.field private mTimer:Ljava/util/Timer;

.field private mTimerTask:Ljava/util/TimerTask;


# direct methods
.method private constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->mIsGettingValue:Z

    .line 6
    .line 7
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/tools/HiByLinkSettingUtils;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->cancelTheTimeOut()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/tools/HiByLinkSettingUtils;Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->notifyDeviceConfigsUpdata(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private cancelTheTimeOut()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->mIsGettingValue:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->mTimerTask:Ljava/util/TimerTask;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->mTimer:Ljava/util/Timer;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/util/TimerTask;->cancel()Z

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->mTimer:Ljava/util/Timer;

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/util/Timer;->cancel()V

    .line 18
    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    iput-object v0, p0, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->mTimerTask:Ljava/util/TimerTask;

    .line 22
    .line 23
    iput-object v0, p0, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->mTimer:Ljava/util/Timer;

    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public static getInstance()Lcom/auraudio/music/tools/HiByLinkSettingUtils;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->utils:Lcom/auraudio/music/tools/HiByLinkSettingUtils;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/tools/HiByLinkSettingUtils;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->utils:Lcom/auraudio/music/tools/HiByLinkSettingUtils;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/tools/HiByLinkSettingUtils;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v1, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->utils:Lcom/auraudio/music/tools/HiByLinkSettingUtils;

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
    sget-object v0, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->utils:Lcom/auraudio/music/tools/HiByLinkSettingUtils;

    .line 27
    .line 28
    return-object v0
.end method

.method public static getLinkType(Ljava/lang/String;)I
    .locals 1

    .line 1
    const-string v0, "_"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/16 p0, 0x65

    .line 10
    .line 11
    return p0

    .line 12
    :cond_0
    const-string v0, ">"

    .line 13
    .line 14
    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    const/16 p0, 0x67

    .line 21
    .line 22
    return p0

    .line 23
    :cond_1
    const-string v0, "<"

    .line 24
    .line 25
    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    if-eqz p0, :cond_2

    .line 30
    .line 31
    const/16 p0, 0x66

    .line 32
    .line 33
    return p0

    .line 34
    :cond_2
    const/4 p0, 0x0

    .line 35
    return p0
.end method

.method private notifyDeviceConfigsUpdata(Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->mLsenterlist:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-lez v0, :cond_1

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->mLsenterlist:Ljava/util/List;

    .line 14
    .line 15
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-ge v0, v1, :cond_1

    .line 20
    .line 21
    iget-object v1, p0, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->mLsenterlist:Ljava/util/List;

    .line 22
    .line 23
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Lcom/auraudio/music/tools/HiByLinkSettingUtils$SettingUtilGetValueLienter;

    .line 28
    .line 29
    invoke-interface {v1, p1, p2, p3}, Lcom/auraudio/music/tools/HiByLinkSettingUtils$SettingUtilGetValueLienter;->onDeciveConfigsUpdate(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 30
    .line 31
    .line 32
    add-int/lit8 v0, v0, 0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    return-void
.end method

.method private registerHibyLinkEvent()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->mHiByEventLiemter:Lcom/auraudio/music/tools/HiByLinkSettingUtils$HiByEventLiemter;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/tools/HiByLinkSettingUtils$HiByEventLiemter;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v0, p0, v1}, Lcom/auraudio/music/tools/HiByLinkSettingUtils$HiByEventLiemter;-><init>(Lcom/auraudio/music/tools/HiByLinkSettingUtils;Lcom/auraudio/music/tools/HiByLinkSettingUtils$1;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->mHiByEventLiemter:Lcom/auraudio/music/tools/HiByLinkSettingUtils$HiByEventLiemter;

    .line 12
    .line 13
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->mHiByEventLiemter:Lcom/auraudio/music/tools/HiByLinkSettingUtils$HiByEventLiemter;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->addOnStateEventListener(Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method private setTimerOutOF()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->mTimer:Ljava/util/Timer;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/Timer;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/Timer;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->mTimer:Ljava/util/Timer;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->mTimerTask:Ljava/util/TimerTask;

    .line 13
    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    new-instance v0, Lcom/auraudio/music/tools/HiByLinkSettingUtils$1;

    .line 17
    .line 18
    invoke-direct {v0, p0}, Lcom/auraudio/music/tools/HiByLinkSettingUtils$1;-><init>(Lcom/auraudio/music/tools/HiByLinkSettingUtils;)V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->mTimerTask:Ljava/util/TimerTask;

    .line 22
    .line 23
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->mTimer:Ljava/util/Timer;

    .line 24
    .line 25
    iget-object v1, p0, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->mTimerTask:Ljava/util/TimerTask;

    .line 26
    .line 27
    const-wide/16 v2, 0x3e8

    .line 28
    .line 29
    invoke-virtual {v0, v1, v2, v3}, Ljava/util/Timer;->schedule(Ljava/util/TimerTask;J)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method private unregisterHibyLinkEvent()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->mHiByEventLiemter:Lcom/auraudio/music/tools/HiByLinkSettingUtils$HiByEventLiemter;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->mHiByEventLiemter:Lcom/auraudio/music/tools/HiByLinkSettingUtils$HiByEventLiemter;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->removeOnStateEventListener(Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;)V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    iput-object v0, p0, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->mHiByEventLiemter:Lcom/auraudio/music/tools/HiByLinkSettingUtils$HiByEventLiemter;

    .line 16
    .line 17
    :cond_0
    return-void
.end method


# virtual methods
.method public addlGetValueLienter(Lcom/auraudio/music/tools/HiByLinkSettingUtils$SettingUtilGetValueLienter;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->mLsenterlist:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->mLsenterlist:Ljava/util/List;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->mLsenterlist:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->mLsenterlist:Ljava/util/List;

    .line 21
    .line 22
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    :cond_1
    return-void
.end method

.method public clear()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->unregisterHibyLinkEvent()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    sput-object v0, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->utils:Lcom/auraudio/music/tools/HiByLinkSettingUtils;

    .line 6
    .line 7
    return-void
.end method

.method public getGetJsonString(Ljava/lang/String;)V
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "getGetJsonString: key : "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const-string v1, "HiByLinkSettingUtils"

    .line 19
    .line 20
    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 21
    .line 22
    .line 23
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    iget-boolean v0, p0, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->mIsGettingValue:Z

    .line 34
    .line 35
    if-nez v0, :cond_0

    .line 36
    .line 37
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    const v1, 0xc505

    .line 42
    .line 43
    .line 44
    const/16 v2, 0x1401

    .line 45
    .line 46
    invoke-virtual {v0, v1, v2}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getAction(II)Lcom/hiby/music/smartlink/hl/HlAction;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    if-eqz v0, :cond_1

    .line 51
    .line 52
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/hl/HlAction;->getInValues()[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    if-eqz v1, :cond_1

    .line 57
    .line 58
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/hl/HlAction;->getInValues()[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    array-length v1, v1

    .line 63
    const/4 v2, 0x1

    .line 64
    if-lt v1, v2, :cond_1

    .line 65
    .line 66
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/hl/HlAction;->getInValues()[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    const/4 v3, 0x0

    .line 71
    aget-object v1, v1, v3

    .line 72
    .line 73
    invoke-virtual {v1, p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->setString(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    iput-boolean v2, p0, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->mIsGettingValue:Z

    .line 77
    .line 78
    invoke-direct {p0}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->setTimerOutOF()V

    .line 79
    .line 80
    .line 81
    invoke-static {v0}, Lcom/hiby/music/smartlink/controller/BaseService;->write(Lcom/hiby/music/smartlink/hl/HlAction;)V

    .line 82
    .line 83
    .line 84
    invoke-direct {p0}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->registerHibyLinkEvent()V

    .line 85
    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_0
    const-string p1, "getValue: HibyLink in disconnect!!!!!!!!"

    .line 89
    .line 90
    invoke-static {v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 91
    .line 92
    .line 93
    :cond_1
    :goto_0
    return-void
.end method

.method public getTableString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 7
    .line 8
    .line 9
    const-string p1, ";string_table;language="

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 26
    .line 27
    .line 28
    move-result p2

    .line 29
    const-string v0, "HiByLinkSettingUtils"

    .line 30
    .line 31
    if-eqz p2, :cond_0

    .line 32
    .line 33
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    const v1, 0xc505

    .line 38
    .line 39
    .line 40
    const/16 v2, 0x1401

    .line 41
    .line 42
    invoke-virtual {p2, v1, v2}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getAction(II)Lcom/hiby/music/smartlink/hl/HlAction;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    if-eqz p2, :cond_1

    .line 47
    .line 48
    invoke-virtual {p2}, Lcom/hiby/music/smartlink/hl/HlAction;->getInValues()[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    if-eqz v1, :cond_1

    .line 53
    .line 54
    invoke-virtual {p2}, Lcom/hiby/music/smartlink/hl/HlAction;->getInValues()[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    array-length v1, v1

    .line 59
    const/4 v2, 0x1

    .line 60
    if-lt v1, v2, :cond_1

    .line 61
    .line 62
    new-instance v1, Ljava/lang/StringBuilder;

    .line 63
    .line 64
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 65
    .line 66
    .line 67
    const-string v2, "getTableString:  rekey : "

    .line 68
    .line 69
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 80
    .line 81
    .line 82
    invoke-virtual {p2}, Lcom/hiby/music/smartlink/hl/HlAction;->getInValues()[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    const/4 v1, 0x0

    .line 87
    aget-object v0, v0, v1

    .line 88
    .line 89
    invoke-virtual {v0, p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->setString(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    invoke-static {p2}, Lcom/hiby/music/smartlink/controller/BaseService;->write(Lcom/hiby/music/smartlink/hl/HlAction;)V

    .line 93
    .line 94
    .line 95
    invoke-direct {p0}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->registerHibyLinkEvent()V

    .line 96
    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_0
    const-string p2, "getTableString: HibyLink in disconnect!!!!!!!!"

    .line 100
    .line 101
    invoke-static {v0, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 102
    .line 103
    .line 104
    :cond_1
    :goto_0
    return-object p1
.end method

.method public getValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 5

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 7
    .line 8
    .line 9
    const-string v1, ";get_value;"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    const-string v2, "HiByLinkSettingUtils"

    .line 30
    .line 31
    if-eqz v1, :cond_0

    .line 32
    .line 33
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    const v3, 0xc505

    .line 38
    .line 39
    .line 40
    const/16 v4, 0x1401

    .line 41
    .line 42
    invoke-virtual {v1, v3, v4}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getAction(II)Lcom/hiby/music/smartlink/hl/HlAction;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    if-eqz v1, :cond_1

    .line 47
    .line 48
    invoke-virtual {v1}, Lcom/hiby/music/smartlink/hl/HlAction;->getInValues()[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    if-eqz v3, :cond_1

    .line 53
    .line 54
    invoke-virtual {v1}, Lcom/hiby/music/smartlink/hl/HlAction;->getInValues()[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    array-length v3, v3

    .line 59
    const/4 v4, 0x1

    .line 60
    if-lt v3, v4, :cond_1

    .line 61
    .line 62
    new-instance v3, Ljava/lang/StringBuilder;

    .line 63
    .line 64
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 65
    .line 66
    .line 67
    const-string v4, "getValue Value:  key:"

    .line 68
    .line 69
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    const-string p1, ",name: "

    .line 76
    .line 77
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-static {v2, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 88
    .line 89
    .line 90
    invoke-virtual {v1}, Lcom/hiby/music/smartlink/hl/HlAction;->getInValues()[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    const/4 p2, 0x0

    .line 95
    aget-object p1, p1, p2

    .line 96
    .line 97
    invoke-virtual {p1, v0}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->setString(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    invoke-static {v1}, Lcom/hiby/music/smartlink/controller/BaseService;->write(Lcom/hiby/music/smartlink/hl/HlAction;)V

    .line 101
    .line 102
    .line 103
    invoke-direct {p0}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->registerHibyLinkEvent()V

    .line 104
    .line 105
    .line 106
    goto :goto_0

    .line 107
    :cond_0
    const-string p1, "getValue: HibyLink in disconnect!!!!!!!!"

    .line 108
    .line 109
    invoke-static {v2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 110
    .line 111
    .line 112
    :cond_1
    :goto_0
    return-object v0
.end method

.method public removeGetValueLienter(Lcom/auraudio/music/tools/HiByLinkSettingUtils$SettingUtilGetValueLienter;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->mLsenterlist:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setValue(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z
    .locals 6

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const-string v1, "HiByLinkSettingUtils"

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const v3, 0xc505

    .line 19
    .line 20
    .line 21
    const/16 v4, 0x1402

    .line 22
    .line 23
    invoke-virtual {v0, v3, v4}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getAction(II)Lcom/hiby/music/smartlink/hl/HlAction;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/hl/HlAction;->getInValues()[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    if-eqz v3, :cond_1

    .line 34
    .line 35
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/hl/HlAction;->getInValues()[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    array-length v3, v3

    .line 40
    const/4 v4, 0x1

    .line 41
    if-lt v3, v4, :cond_1

    .line 42
    .line 43
    new-instance v3, Ljava/lang/StringBuilder;

    .line 44
    .line 45
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 46
    .line 47
    .line 48
    const-string v5, "setValue Value:  key:"

    .line 49
    .line 50
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    const-string v5, ",name: "

    .line 57
    .line 58
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    const-string v5, ", value: "

    .line 65
    .line 66
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v3, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    invoke-static {v1, v3}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/hl/HlAction;->getInValues()[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    aget-object v2, v1, v2

    .line 84
    .line 85
    invoke-virtual {v2, p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->setString(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    aget-object p1, v1, v4

    .line 89
    .line 90
    new-instance v1, Ljava/lang/StringBuilder;

    .line 91
    .line 92
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    const-string p2, "="

    .line 99
    .line 100
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p2

    .line 110
    invoke-virtual {p1, p2}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->setValue(Ljava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    invoke-static {v0}, Lcom/hiby/music/smartlink/controller/BaseService;->write(Lcom/hiby/music/smartlink/hl/HlAction;)V

    .line 114
    .line 115
    .line 116
    invoke-direct {p0}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->registerHibyLinkEvent()V

    .line 117
    .line 118
    .line 119
    const/4 v2, 0x1

    .line 120
    goto :goto_0

    .line 121
    :cond_0
    const-string p1, "setValue: HibyLink in disconnect!!!!!!!!"

    .line 122
    .line 123
    invoke-static {v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 124
    .line 125
    .line 126
    :cond_1
    :goto_0
    return v2
.end method
