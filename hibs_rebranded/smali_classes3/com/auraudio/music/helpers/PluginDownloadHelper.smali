.class public Lcom/auraudio/music/helpers/PluginDownloadHelper;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/helpers/PluginDownloadHelper$DspOnlineDataGetLisenter;,
        Lcom/auraudio/music/helpers/PluginDownloadHelper$PluginDownLoadLisenter;,
        Lcom/auraudio/music/helpers/PluginDownloadHelper$SearchOnlineDspItems;,
        Lcom/auraudio/music/helpers/PluginDownloadHelper$DownloadPluginItem;
    }
.end annotation


# static fields
.field private static final ONLINE_DATA_SAVE_TO_LOCAL_FOR_DSP:Ljava/lang/String; = "online_data_save_to local_for_dsp"

.field private static final TAG:Ljava/lang/String; = "PluginDownloadHelper"

.field private static volatile helper:Lcom/auraudio/music/helpers/PluginDownloadHelper; = null

.field private static link_download:Ljava/lang/String; = null

.field private static logger:Lorg/apache/log4j/Logger; = null

.field private static final timeout:I = 0x7d0


# instance fields
.field describe_url:Ljava/lang/String;

.field private final link_describe:Ljava/lang/String;

.field private mDownLoadLisenter:Lcom/auraudio/music/helpers/PluginDownloadHelper$PluginDownLoadLisenter;

.field private mList_AllOnlineDspPluginItemInfo:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private mOnlineLisenter:Lcom/auraudio/music/helpers/PluginDownloadHelper$DspOnlineDataGetLisenter;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/helpers/PluginDownloadHelper;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/String;)Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lcom/auraudio/music/helpers/PluginDownloadHelper;->logger:Lorg/apache/log4j/Logger;

    .line 12
    .line 13
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->payServerUrl()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Lcom/auraudio/music/helpers/PluginDownloadHelper;->link_download:Ljava/lang/String;

    .line 18
    .line 19
    return-void
.end method

.method private constructor <init>()V
    .locals 6

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "/app/plugin/findPluginList_v3.0?language=%s&channelType=%s&productName=%s&cpuBit=%s"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper;->link_describe:Ljava/lang/String;

    .line 7
    .line 8
    new-instance v1, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 11
    .line 12
    .line 13
    sget-object v2, Lcom/auraudio/music/helpers/PluginDownloadHelper;->link_download:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->getCurrentLanguage()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    sget-object v3, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 23
    .line 24
    const-string v4, " "

    .line 25
    .line 26
    const-string v5, ""

    .line 27
    .line 28
    invoke-virtual {v3, v4, v5}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    const/4 v4, 0x4

    .line 33
    new-array v4, v4, [Ljava/lang/Object;

    .line 34
    .line 35
    const/4 v5, 0x0

    .line 36
    aput-object v2, v4, v5

    .line 37
    .line 38
    const-string v2, "1"

    .line 39
    .line 40
    const/4 v5, 0x1

    .line 41
    aput-object v2, v4, v5

    .line 42
    .line 43
    const/4 v2, 0x2

    .line 44
    aput-object v3, v4, v2

    .line 45
    .line 46
    sget-object v2, Landroid/os/Build;->CPU_ABI:Ljava/lang/String;

    .line 47
    .line 48
    const/4 v3, 0x3

    .line 49
    aput-object v2, v4, v3

    .line 50
    .line 51
    invoke-static {v0, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    iput-object v0, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper;->describe_url:Ljava/lang/String;

    .line 63
    .line 64
    new-instance v0, Ljava/util/ArrayList;

    .line 65
    .line 66
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 67
    .line 68
    .line 69
    iput-object v0, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper;->mList_AllOnlineDspPluginItemInfo:Ljava/util/List;

    .line 70
    .line 71
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/helpers/PluginDownloadHelper;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->initIntDspData(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$100(Lcom/auraudio/music/helpers/PluginDownloadHelper;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->pasherPluginData(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/helpers/PluginDownloadHelper;Lcom/auraudio/music/helpers/PluginDownloadHelper$DspOnlineDataGetLisenter$ERROR_OLINE;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->notifyError(Lcom/auraudio/music/helpers/PluginDownloadHelper$DspOnlineDataGetLisenter$ERROR_OLINE;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$300()Lorg/apache/log4j/Logger;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/helpers/PluginDownloadHelper;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$400()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/helpers/PluginDownloadHelper;->link_download:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$500(Lcom/auraudio/music/helpers/PluginDownloadHelper;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->notifyDownloadSuccess()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$600(Lcom/auraudio/music/helpers/PluginDownloadHelper;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->notifyDownloadFailed()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private addOnlineInfoToLocalInfoForIntApp(Lcom/auraudio/music/tools/DspPluginItemInfo;Ljava/lang/String;)Lcom/auraudio/music/tools/DspPluginItemInfo;
    .locals 3

    .line 1
    invoke-direct {p0, p2}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->getOnlineInfo(Ljava/lang/String;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    :cond_0
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getPlugin_name()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {p1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getPlugin_name()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_0

    .line 34
    .line 35
    invoke-virtual {v0}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getLanguage()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {p1, v1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setLanguage(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getDescribes()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {p1, v1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setDescribes(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getVersionNumber()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {p1, v0}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setVersionNumber(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    return-object p1
.end method

.method private createData(Ljava/lang/String;)Lcom/auraudio/music/tools/DspPluginItemInfo;
    .locals 4

    .line 1
    new-instance v0, Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/tools/DspPluginItemInfo;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setRealName(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, p1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setShowName(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, p1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setPlugin_name(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    sget-object p1, Landroid/os/Build;->CPU_ABI:Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCpuBit(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const-string p1, "1.0"

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setVersionNumber(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->getCurrentLanguage()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {v0, p1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setLanguage(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {v0}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getPlugin_name()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    const-string v3, ""

    .line 45
    .line 46
    invoke-virtual {p1, v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-nez v1, :cond_0

    .line 55
    .line 56
    invoke-virtual {v0, p1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setDescribes(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    :cond_0
    return-object v0
.end method

.method public static getHelper()Lcom/auraudio/music/helpers/PluginDownloadHelper;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/helpers/PluginDownloadHelper;->helper:Lcom/auraudio/music/helpers/PluginDownloadHelper;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/helpers/PluginDownloadHelper;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, Lcom/auraudio/music/helpers/PluginDownloadHelper;->helper:Lcom/auraudio/music/helpers/PluginDownloadHelper;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/helpers/PluginDownloadHelper;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/auraudio/music/helpers/PluginDownloadHelper;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v1, Lcom/auraudio/music/helpers/PluginDownloadHelper;->helper:Lcom/auraudio/music/helpers/PluginDownloadHelper;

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
    sget-object v0, Lcom/auraudio/music/helpers/PluginDownloadHelper;->helper:Lcom/auraudio/music/helpers/PluginDownloadHelper;

    .line 27
    .line 28
    return-object v0
.end method

.method private getLocalDspPluginItemInfo(Landroid/content/Context;)Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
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
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    iget-object v1, v1, Lcom/hiby/music/sdk/util/DspUtil;->activatedDsp:Ljava/util/List;

    .line 11
    .line 12
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v2, p1}, Lcom/hiby/music/sdk/util/DspUtil;->getLangusgecode(Landroid/content/Context;)I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    if-eqz v3, :cond_3

    .line 29
    .line 30
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    check-cast v3, Ljava/lang/String;

    .line 35
    .line 36
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    invoke-interface {v1, v3}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    .line 41
    .line 42
    .line 43
    move-result v5

    .line 44
    const-string v6, "param_list"

    .line 45
    .line 46
    invoke-virtual {v4, v5, v6, p1}, Lcom/hiby/music/sdk/util/DspUtil;->GetDspDislayName(ILjava/lang/String;I)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    new-instance v5, Ljava/lang/StringBuilder;

    .line 51
    .line 52
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 53
    .line 54
    .line 55
    const-string v6, "getLocalDspPluginItemInfo: param_list: "

    .line 56
    .line 57
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v5

    .line 67
    const-string v6, "PluginDownloadHelper"

    .line 68
    .line 69
    invoke-static {v6, v5}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 70
    .line 71
    .line 72
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 73
    .line 74
    .line 75
    move-result v5

    .line 76
    const/4 v6, 0x0

    .line 77
    const/4 v7, 0x1

    .line 78
    if-eqz v5, :cond_1

    .line 79
    .line 80
    invoke-direct {p0, v3}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->getOnlineDspPluginItemInfo(Ljava/lang/String;)Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    if-eqz v3, :cond_0

    .line 85
    .line 86
    invoke-virtual {v3, v7}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCanSlideRemove(Z)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v3, v7}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCanMove(Z)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v3, v6}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCanChangeRecycler(Z)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v3, v6}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCanReDrag(Z)V

    .line 96
    .line 97
    .line 98
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_0
    invoke-direct {p0, v4}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->createData(Ljava/lang/String;)Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    invoke-virtual {v3, v7}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCanSlideRemove(Z)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v3, v7}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCanMove(Z)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v3, v6}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCanChangeRecycler(Z)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v3, v6}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCanReDrag(Z)V

    .line 116
    .line 117
    .line 118
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    goto :goto_0

    .line 122
    :cond_1
    invoke-direct {p0, v3}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->getOnlineDspPluginItemInfo(Ljava/lang/String;)Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    if-eqz v3, :cond_2

    .line 127
    .line 128
    invoke-virtual {v3, v7}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCanSlideRemove(Z)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v3, v7}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCanMove(Z)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v3, v6}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCanChangeRecycler(Z)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v3, v6}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCanReDrag(Z)V

    .line 138
    .line 139
    .line 140
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    goto :goto_0

    .line 144
    :cond_2
    invoke-direct {p0, v4}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->createData(Ljava/lang/String;)Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 145
    .line 146
    .line 147
    move-result-object v3

    .line 148
    invoke-virtual {v3, v7}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCanSlideRemove(Z)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {v3, v7}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCanMove(Z)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v3, v6}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCanChangeRecycler(Z)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v3, v6}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCanReDrag(Z)V

    .line 158
    .line 159
    .line 160
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    goto/16 :goto_0

    .line 164
    .line 165
    :cond_3
    return-object v0
.end method

.method private getOnlineDspPluginItemInfo(Ljava/lang/String;)Lcom/auraudio/music/tools/DspPluginItemInfo;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper;->mList_AllOnlineDspPluginItemInfo:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-eqz v2, :cond_1

    .line 13
    .line 14
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    check-cast v2, Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 19
    .line 20
    invoke-virtual {v2}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getPlugin_name()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    if-eqz p1, :cond_0

    .line 25
    .line 26
    invoke-virtual {p1, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-eqz v3, :cond_0

    .line 31
    .line 32
    move-object v1, v2

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    return-object v1
.end method

.method private getOnlineInfo(Ljava/lang/String;)Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/DspPluginItemInfo;",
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
    :try_start_0
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-nez v1, :cond_3

    .line 11
    .line 12
    new-instance v1, Lorg/json/JSONObject;

    .line 13
    .line 14
    invoke-direct {v1, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string p1, "success"

    .line 18
    .line 19
    const-string v2, "msg"

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-eqz p1, :cond_3

    .line 30
    .line 31
    const-string p1, "data"

    .line 32
    .line 33
    invoke-virtual {v1, p1}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    const/4 v1, 0x0

    .line 38
    const/4 v2, 0x0

    .line 39
    :goto_0
    invoke-virtual {p1}, Lorg/json/JSONArray;->length()I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    const/4 v4, 0x1

    .line 44
    if-ge v2, v3, :cond_0

    .line 45
    .line 46
    invoke-virtual {p1, v2}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    new-instance v5, Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 51
    .line 52
    invoke-direct {v5}, Lcom/auraudio/music/tools/DspPluginItemInfo;-><init>()V

    .line 53
    .line 54
    .line 55
    const-string v6, "create_time"

    .line 56
    .line 57
    invoke-virtual {v3, v6}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 58
    .line 59
    .line 60
    move-result-wide v6

    .line 61
    invoke-virtual {v5, v6, v7}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCreateTime(J)V

    .line 62
    .line 63
    .line 64
    const-string v6, "show_name"

    .line 65
    .line 66
    invoke-virtual {v3, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v6

    .line 70
    invoke-virtual {v5, v6}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setShowName(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    const-string v6, "real_name"

    .line 74
    .line 75
    invoke-virtual {v3, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v6

    .line 79
    invoke-virtual {v5, v6}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setRealName(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    const-string v6, "version_number"

    .line 83
    .line 84
    invoke-virtual {v3, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v6

    .line 88
    invoke-virtual {v5, v6}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setVersionNumber(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    const-string v6, "channelType"

    .line 92
    .line 93
    invoke-virtual {v3, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v6

    .line 97
    invoke-virtual {v5, v6}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setChannelType(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    const-string v6, "language"

    .line 101
    .line 102
    invoke-virtual {v3, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v6

    .line 106
    invoke-virtual {v5, v6}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setLanguage(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    const-string v6, "sort"

    .line 110
    .line 111
    invoke-virtual {v3, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v6

    .line 115
    invoke-virtual {v5, v6}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setSort(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    const-string v6, "plugin_name"

    .line 119
    .line 120
    invoke-virtual {v3, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v6

    .line 124
    invoke-virtual {v5, v6}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setPlugin_name(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    const-string v6, "describes"

    .line 128
    .line 129
    invoke-virtual {v3, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v6

    .line 133
    invoke-virtual {v5, v6}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setDescribes(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    const-string v6, "update_time"

    .line 137
    .line 138
    invoke-virtual {v3, v6}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 139
    .line 140
    .line 141
    move-result-wide v6

    .line 142
    invoke-virtual {v5, v6, v7}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setUpdateTime(J)V

    .line 143
    .line 144
    .line 145
    const-string v6, "cpuBit"

    .line 146
    .line 147
    invoke-virtual {v3, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v6

    .line 151
    invoke-virtual {v5, v6}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCpuBit(Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    const-string v6, "id"

    .line 155
    .line 156
    invoke-virtual {v3, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v6

    .line 160
    invoke-virtual {v5, v6}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setId(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    const-string v6, "status"

    .line 164
    .line 165
    invoke-virtual {v3, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v3

    .line 169
    invoke-virtual {v5, v3}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setStatus(Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v5, v4}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCanReDrag(Z)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v5, v4}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCanDrag(Z)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {v5, v4}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCanChangeRecycler(Z)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v5, v1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCanSlideRemove(Z)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v5, v1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCanMove(Z)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {v5, v1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setFromLocalCopy(Z)V

    .line 188
    .line 189
    .line 190
    invoke-interface {v0, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 191
    .line 192
    .line 193
    add-int/lit8 v2, v2, 0x1

    .line 194
    .line 195
    goto/16 :goto_0

    .line 196
    .line 197
    :catch_0
    move-exception p1

    .line 198
    goto/16 :goto_3

    .line 199
    .line 200
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper;->mList_AllOnlineDspPluginItemInfo:Ljava/util/List;

    .line 201
    .line 202
    invoke-interface {p1, v0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 203
    .line 204
    .line 205
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 206
    .line 207
    .line 208
    move-result-object p1

    .line 209
    iget-object p1, p1, Lcom/hiby/music/sdk/util/DspUtil;->list:Ljava/util/List;

    .line 210
    .line 211
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 212
    .line 213
    .line 214
    move-result-object p1

    .line 215
    :cond_1
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 216
    .line 217
    .line 218
    move-result v2

    .line 219
    if-eqz v2, :cond_2

    .line 220
    .line 221
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    move-result-object v2

    .line 225
    check-cast v2, Ljava/lang/String;

    .line 226
    .line 227
    invoke-direct {p0, v2}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->getOnlineDspPluginItemInfo(Ljava/lang/String;)Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 228
    .line 229
    .line 230
    move-result-object v3

    .line 231
    if-nez v3, :cond_1

    .line 232
    .line 233
    const-string v3, "PluginDownloadHelper"

    .line 234
    .line 235
    new-instance v5, Ljava/lang/StringBuilder;

    .line 236
    .line 237
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 238
    .line 239
    .line 240
    const-string v6, "pasherPluginData: pluginName\uff1a"

    .line 241
    .line 242
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 243
    .line 244
    .line 245
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 246
    .line 247
    .line 248
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object v5

    .line 252
    invoke-static {v3, v5}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 253
    .line 254
    .line 255
    invoke-direct {p0, v2}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->createData(Ljava/lang/String;)Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 256
    .line 257
    .line 258
    move-result-object v2

    .line 259
    invoke-virtual {v2, v4}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCanReDrag(Z)V

    .line 260
    .line 261
    .line 262
    invoke-virtual {v2, v4}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCanDrag(Z)V

    .line 263
    .line 264
    .line 265
    invoke-virtual {v2, v4}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCanChangeRecycler(Z)V

    .line 266
    .line 267
    .line 268
    invoke-virtual {v2, v1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCanSlideRemove(Z)V

    .line 269
    .line 270
    .line 271
    invoke-virtual {v2, v1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCanMove(Z)V

    .line 272
    .line 273
    .line 274
    invoke-virtual {v2, v4}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setFromLocalCopy(Z)V

    .line 275
    .line 276
    .line 277
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 278
    .line 279
    .line 280
    goto :goto_1

    .line 281
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper;->describe_url:Ljava/lang/String;

    .line 282
    .line 283
    const-string v1, "findPluginList_v3.0"

    .line 284
    .line 285
    invoke-virtual {p1, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 286
    .line 287
    .line 288
    move-result p1

    .line 289
    if-eqz p1, :cond_3

    .line 290
    .line 291
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 292
    .line 293
    .line 294
    move-result-object p1

    .line 295
    iget-object p1, p1, Lcom/hiby/music/sdk/util/DspUtil;->showNameList:Ljava/util/List;

    .line 296
    .line 297
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 298
    .line 299
    .line 300
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 301
    .line 302
    .line 303
    move-result-object p1

    .line 304
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 305
    .line 306
    .line 307
    move-result v1

    .line 308
    if-eqz v1, :cond_3

    .line 309
    .line 310
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 311
    .line 312
    .line 313
    move-result-object v1

    .line 314
    check-cast v1, Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 315
    .line 316
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 317
    .line 318
    .line 319
    invoke-virtual {v1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getShowName()Ljava/lang/String;

    .line 320
    .line 321
    .line 322
    move-result-object v1

    .line 323
    invoke-static {v1}, Lcom/hiby/music/sdk/util/DspUtil;->addShowNameList(Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 324
    .line 325
    .line 326
    goto :goto_2

    .line 327
    :goto_3
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 328
    .line 329
    .line 330
    :cond_3
    return-object v0
.end method

.method private initIntDspData(Ljava/lang/String;)V
    .locals 8

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    new-instance v2, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v1, "/Plugins/"

    .line 27
    .line 28
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    new-instance v2, Ljava/io/File;

    .line 36
    .line 37
    invoke-direct {v2, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v2}, Ljava/io/File;->list()[Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    array-length v2, v1

    .line 45
    const/4 v3, 0x0

    .line 46
    const/4 v4, 0x0

    .line 47
    :goto_0
    if-ge v4, v2, :cond_1

    .line 48
    .line 49
    aget-object v5, v1, v4

    .line 50
    .line 51
    new-instance v6, Ljava/lang/StringBuilder;

    .line 52
    .line 53
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 54
    .line 55
    .line 56
    const-string v7, "initIntDspData: "

    .line 57
    .line 58
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v6

    .line 68
    const-string v7, "PluginDownloadHelper"

    .line 69
    .line 70
    invoke-static {v7, v6}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 71
    .line 72
    .line 73
    const-string v6, ".so"

    .line 74
    .line 75
    invoke-virtual {v5, v6}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 76
    .line 77
    .line 78
    move-result v7

    .line 79
    if-eqz v7, :cond_0

    .line 80
    .line 81
    new-instance v7, Ljava/io/File;

    .line 82
    .line 83
    invoke-direct {v7, v5}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v7}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    const-string v7, ""

    .line 91
    .line 92
    invoke-virtual {v5, v6, v7}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v5

    .line 96
    invoke-direct {p0, v5}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->createData(Ljava/lang/String;)Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 97
    .line 98
    .line 99
    move-result-object v5

    .line 100
    invoke-direct {p0, v5, p1}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->addOnlineInfoToLocalInfoForIntApp(Lcom/auraudio/music/tools/DspPluginItemInfo;Ljava/lang/String;)Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 101
    .line 102
    .line 103
    move-result-object v5

    .line 104
    const/4 v6, 0x1

    .line 105
    invoke-virtual {v5, v6}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCanReDrag(Z)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v5, v6}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCanDrag(Z)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v5, v6}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCanChangeRecycler(Z)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v5, v3}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCanSlideRemove(Z)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v5, v3}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCanMove(Z)V

    .line 118
    .line 119
    .line 120
    invoke-interface {v0, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 124
    .line 125
    goto :goto_0

    .line 126
    :cond_1
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    iget-object p1, p1, Lcom/hiby/music/sdk/util/DspUtil;->showNameList:Ljava/util/List;

    .line 131
    .line 132
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 133
    .line 134
    .line 135
    :goto_1
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 136
    .line 137
    .line 138
    move-result p1

    .line 139
    if-ge v3, p1, :cond_2

    .line 140
    .line 141
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    check-cast p1, Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 146
    .line 147
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 148
    .line 149
    .line 150
    invoke-virtual {p1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getShowName()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    invoke-static {p1}, Lcom/hiby/music/sdk/util/DspUtil;->addShowNameList(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    add-int/lit8 v3, v3, 0x1

    .line 158
    .line 159
    goto :goto_1

    .line 160
    :cond_2
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 161
    .line 162
    .line 163
    move-result p1

    .line 164
    if-nez p1, :cond_3

    .line 165
    .line 166
    sget-object p1, Lcom/auraudio/music/helpers/PluginDownloadHelper$DspOnlineDataGetLisenter$ERROR_OLINE;->NO_PLUGIN:Lcom/auraudio/music/helpers/PluginDownloadHelper$DspOnlineDataGetLisenter$ERROR_OLINE;

    .line 167
    .line 168
    invoke-direct {p0, p1}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->notifyError(Lcom/auraudio/music/helpers/PluginDownloadHelper$DspOnlineDataGetLisenter$ERROR_OLINE;)V

    .line 169
    .line 170
    .line 171
    goto :goto_2

    .line 172
    :cond_3
    invoke-direct {p0, v0}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->notifySuccessOnline(Ljava/util/List;)V

    .line 173
    .line 174
    .line 175
    :goto_2
    return-void
.end method

.method private notifyDownloadFailed()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper;->mDownLoadLisenter:Lcom/auraudio/music/helpers/PluginDownloadHelper$PluginDownLoadLisenter;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/helpers/PluginDownloadHelper$PluginDownLoadLisenter;->onFailed()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method private notifyDownloadSuccess()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper;->mDownLoadLisenter:Lcom/auraudio/music/helpers/PluginDownloadHelper$PluginDownLoadLisenter;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/helpers/PluginDownloadHelper$PluginDownLoadLisenter;->onSuccess()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method private notifyError(Lcom/auraudio/music/helpers/PluginDownloadHelper$DspOnlineDataGetLisenter$ERROR_OLINE;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper;->mOnlineLisenter:Lcom/auraudio/music/helpers/PluginDownloadHelper$DspOnlineDataGetLisenter;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/helpers/PluginDownloadHelper$DspOnlineDataGetLisenter;->onFailedOnline(Lcom/auraudio/music/helpers/PluginDownloadHelper$DspOnlineDataGetLisenter$ERROR_OLINE;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method private notifySuccessLocal(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper;->mOnlineLisenter:Lcom/auraudio/music/helpers/PluginDownloadHelper$DspOnlineDataGetLisenter;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/helpers/PluginDownloadHelper$DspOnlineDataGetLisenter;->onSuccessLocal(Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method private notifySuccessOnline(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper;->mOnlineLisenter:Lcom/auraudio/music/helpers/PluginDownloadHelper$DspOnlineDataGetLisenter;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/helpers/PluginDownloadHelper$DspOnlineDataGetLisenter;->onSuccessOnline(Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method private pasherPluginData(Ljava/lang/String;)V
    .locals 8

    .line 1
    :try_start_0
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_5

    .line 6
    .line 7
    new-instance v0, Lorg/json/JSONObject;

    .line 8
    .line 9
    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string p1, "success"

    .line 13
    .line 14
    const-string v1, "msg"

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_5

    .line 25
    .line 26
    new-instance p1, Ljava/util/ArrayList;

    .line 27
    .line 28
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 29
    .line 30
    .line 31
    const-string v1, "data"

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    const/4 v1, 0x0

    .line 38
    const/4 v2, 0x0

    .line 39
    :goto_0
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    const/4 v4, 0x1

    .line 44
    if-ge v2, v3, :cond_0

    .line 45
    .line 46
    invoke-virtual {v0, v2}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    new-instance v5, Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 51
    .line 52
    invoke-direct {v5}, Lcom/auraudio/music/tools/DspPluginItemInfo;-><init>()V

    .line 53
    .line 54
    .line 55
    const-string v6, "create_time"

    .line 56
    .line 57
    invoke-virtual {v3, v6}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 58
    .line 59
    .line 60
    move-result-wide v6

    .line 61
    invoke-virtual {v5, v6, v7}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCreateTime(J)V

    .line 62
    .line 63
    .line 64
    const-string v6, "show_name"

    .line 65
    .line 66
    invoke-virtual {v3, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v6

    .line 70
    invoke-virtual {v5, v6}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setShowName(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    const-string v6, "md5_code"

    .line 74
    .line 75
    invoke-virtual {v3, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v6

    .line 79
    invoke-virtual {v5, v6}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setMd5_code(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    const-string v6, "real_name"

    .line 83
    .line 84
    invoke-virtual {v3, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v6

    .line 88
    invoke-virtual {v5, v6}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setRealName(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    const-string v6, "version_number"

    .line 92
    .line 93
    invoke-virtual {v3, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v6

    .line 97
    invoke-virtual {v5, v6}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setVersionNumber(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    const-string v6, "channelType"

    .line 101
    .line 102
    invoke-virtual {v3, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v6

    .line 106
    invoke-virtual {v5, v6}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setChannelType(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    const-string v6, "language"

    .line 110
    .line 111
    invoke-virtual {v3, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v6

    .line 115
    invoke-virtual {v5, v6}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setLanguage(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    const-string v6, "sort"

    .line 119
    .line 120
    invoke-virtual {v3, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v6

    .line 124
    invoke-virtual {v5, v6}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setSort(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    const-string v6, "plugin_name"

    .line 128
    .line 129
    invoke-virtual {v3, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v6

    .line 133
    invoke-virtual {v5, v6}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setPlugin_name(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    const-string v6, "url"

    .line 137
    .line 138
    invoke-virtual {v3, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v6

    .line 142
    invoke-virtual {v5, v6}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setUrl(Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    const-string v6, "describes"

    .line 146
    .line 147
    invoke-virtual {v3, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v6

    .line 151
    invoke-virtual {v5, v6}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setDescribes(Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    const-string v6, "update_time"

    .line 155
    .line 156
    invoke-virtual {v3, v6}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 157
    .line 158
    .line 159
    move-result-wide v6

    .line 160
    invoke-virtual {v5, v6, v7}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setUpdateTime(J)V

    .line 161
    .line 162
    .line 163
    const-string v6, "cpuBit"

    .line 164
    .line 165
    invoke-virtual {v3, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v6

    .line 169
    invoke-virtual {v5, v6}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCpuBit(Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    const-string v6, "id"

    .line 173
    .line 174
    invoke-virtual {v3, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v6

    .line 178
    invoke-virtual {v5, v6}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setId(Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    const-string v6, "status"

    .line 182
    .line 183
    invoke-virtual {v3, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v3

    .line 187
    invoke-virtual {v5, v3}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setStatus(Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {v5, v4}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCanReDrag(Z)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {v5, v4}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCanDrag(Z)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {v5, v4}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCanChangeRecycler(Z)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {v5, v1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCanSlideRemove(Z)V

    .line 200
    .line 201
    .line 202
    invoke-virtual {v5, v1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCanMove(Z)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {v5, v1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setFromLocalCopy(Z)V

    .line 206
    .line 207
    .line 208
    invoke-interface {p1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 209
    .line 210
    .line 211
    add-int/lit8 v2, v2, 0x1

    .line 212
    .line 213
    goto/16 :goto_0

    .line 214
    .line 215
    :catch_0
    move-exception p1

    .line 216
    goto/16 :goto_3

    .line 217
    .line 218
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper;->mList_AllOnlineDspPluginItemInfo:Ljava/util/List;

    .line 219
    .line 220
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 221
    .line 222
    .line 223
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    iget-object v0, v0, Lcom/hiby/music/sdk/util/DspUtil;->list:Ljava/util/List;

    .line 228
    .line 229
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 230
    .line 231
    .line 232
    move-result-object v0

    .line 233
    :cond_1
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 234
    .line 235
    .line 236
    move-result v2

    .line 237
    if-eqz v2, :cond_2

    .line 238
    .line 239
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 240
    .line 241
    .line 242
    move-result-object v2

    .line 243
    check-cast v2, Ljava/lang/String;

    .line 244
    .line 245
    invoke-direct {p0, v2}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->getOnlineDspPluginItemInfo(Ljava/lang/String;)Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 246
    .line 247
    .line 248
    move-result-object v3

    .line 249
    if-nez v3, :cond_1

    .line 250
    .line 251
    const-string v3, "PluginDownloadHelper"

    .line 252
    .line 253
    new-instance v5, Ljava/lang/StringBuilder;

    .line 254
    .line 255
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 256
    .line 257
    .line 258
    const-string v6, "pasherPluginData: pluginName\uff1a"

    .line 259
    .line 260
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 261
    .line 262
    .line 263
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 264
    .line 265
    .line 266
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object v5

    .line 270
    invoke-static {v3, v5}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 271
    .line 272
    .line 273
    invoke-direct {p0, v2}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->createData(Ljava/lang/String;)Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 274
    .line 275
    .line 276
    move-result-object v2

    .line 277
    invoke-virtual {v2, v4}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCanReDrag(Z)V

    .line 278
    .line 279
    .line 280
    invoke-virtual {v2, v4}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCanDrag(Z)V

    .line 281
    .line 282
    .line 283
    invoke-virtual {v2, v4}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCanChangeRecycler(Z)V

    .line 284
    .line 285
    .line 286
    invoke-virtual {v2, v1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCanSlideRemove(Z)V

    .line 287
    .line 288
    .line 289
    invoke-virtual {v2, v1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCanMove(Z)V

    .line 290
    .line 291
    .line 292
    invoke-virtual {v2, v4}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setFromLocalCopy(Z)V

    .line 293
    .line 294
    .line 295
    invoke-interface {p1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 296
    .line 297
    .line 298
    goto :goto_1

    .line 299
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper;->describe_url:Ljava/lang/String;

    .line 300
    .line 301
    const-string v1, "findPluginList_v3.0"

    .line 302
    .line 303
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 304
    .line 305
    .line 306
    move-result v0

    .line 307
    if-eqz v0, :cond_3

    .line 308
    .line 309
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 310
    .line 311
    .line 312
    move-result-object v0

    .line 313
    iget-object v0, v0, Lcom/hiby/music/sdk/util/DspUtil;->showNameList:Ljava/util/List;

    .line 314
    .line 315
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 316
    .line 317
    .line 318
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 319
    .line 320
    .line 321
    move-result-object v0

    .line 322
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 323
    .line 324
    .line 325
    move-result v1

    .line 326
    if-eqz v1, :cond_3

    .line 327
    .line 328
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 329
    .line 330
    .line 331
    move-result-object v1

    .line 332
    check-cast v1, Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 333
    .line 334
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 335
    .line 336
    .line 337
    invoke-virtual {v1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getShowName()Ljava/lang/String;

    .line 338
    .line 339
    .line 340
    move-result-object v1

    .line 341
    invoke-static {v1}, Lcom/hiby/music/sdk/util/DspUtil;->addShowNameList(Ljava/lang/String;)V

    .line 342
    .line 343
    .line 344
    goto :goto_2

    .line 345
    :cond_3
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 346
    .line 347
    .line 348
    move-result v0

    .line 349
    if-nez v0, :cond_4

    .line 350
    .line 351
    sget-object p1, Lcom/auraudio/music/helpers/PluginDownloadHelper$DspOnlineDataGetLisenter$ERROR_OLINE;->NO_PLUGIN:Lcom/auraudio/music/helpers/PluginDownloadHelper$DspOnlineDataGetLisenter$ERROR_OLINE;

    .line 352
    .line 353
    invoke-direct {p0, p1}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->notifyError(Lcom/auraudio/music/helpers/PluginDownloadHelper$DspOnlineDataGetLisenter$ERROR_OLINE;)V

    .line 354
    .line 355
    .line 356
    goto :goto_4

    .line 357
    :cond_4
    invoke-direct {p0, p1}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->notifySuccessOnline(Ljava/util/List;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 358
    .line 359
    .line 360
    goto :goto_4

    .line 361
    :goto_3
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 362
    .line 363
    .line 364
    sget-object p1, Lcom/auraudio/music/helpers/PluginDownloadHelper$DspOnlineDataGetLisenter$ERROR_OLINE;->DOWNLODA_FAILED:Lcom/auraudio/music/helpers/PluginDownloadHelper$DspOnlineDataGetLisenter$ERROR_OLINE;

    .line 365
    .line 366
    invoke-direct {p0, p1}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->notifyError(Lcom/auraudio/music/helpers/PluginDownloadHelper$DspOnlineDataGetLisenter$ERROR_OLINE;)V

    .line 367
    .line 368
    .line 369
    :cond_5
    :goto_4
    return-void
.end method


# virtual methods
.method public downloadPlugin(Lcom/auraudio/music/tools/DspPluginItemInfo;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/Thread;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/helpers/PluginDownloadHelper$DownloadPluginItem;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/helpers/PluginDownloadHelper$DownloadPluginItem;-><init>(Lcom/auraudio/music/helpers/PluginDownloadHelper;Lcom/auraudio/music/tools/DspPluginItemInfo;)V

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

.method public getCurrentLanguage()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, v0, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/util/Locale;->getCountry()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    iget-object v0, v0, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    :cond_0
    return-object v1
.end method

.method public getOnlineDspData()V
    .locals 6

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lcom/auraudio/music/helpers/PluginDownloadHelper;->link_download:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->getCurrentLanguage()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    sget-object v2, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 16
    .line 17
    const-string v3, " "

    .line 18
    .line 19
    const-string v4, ""

    .line 20
    .line 21
    invoke-virtual {v2, v3, v4}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    const/4 v3, 0x4

    .line 26
    new-array v3, v3, [Ljava/lang/Object;

    .line 27
    .line 28
    const/4 v5, 0x0

    .line 29
    aput-object v1, v3, v5

    .line 30
    .line 31
    const-string v1, "1"

    .line 32
    .line 33
    const/4 v5, 0x1

    .line 34
    aput-object v1, v3, v5

    .line 35
    .line 36
    const/4 v1, 0x2

    .line 37
    aput-object v2, v3, v1

    .line 38
    .line 39
    sget-object v1, Landroid/os/Build;->CPU_ABI:Ljava/lang/String;

    .line 40
    .line 41
    const/4 v2, 0x3

    .line 42
    aput-object v1, v3, v2

    .line 43
    .line 44
    const-string v1, "/app/plugin/findPluginList_v3.0?language=%s&channelType=%s&productName=%s&cpuBit=%s"

    .line 45
    .line 46
    invoke-static {v1, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    iput-object v0, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper;->describe_url:Ljava/lang/String;

    .line 58
    .line 59
    new-instance v1, Lcom/auraudio/music/helpers/PluginDownloadHelper$SearchOnlineDspItems;

    .line 60
    .line 61
    const-wide/16 v2, 0x7d0

    .line 62
    .line 63
    invoke-direct {v1, p0, v2, v3, v0}, Lcom/auraudio/music/helpers/PluginDownloadHelper$SearchOnlineDspItems;-><init>(Lcom/auraudio/music/helpers/PluginDownloadHelper;JLjava/lang/String;)V

    .line 64
    .line 65
    .line 66
    new-instance v0, Ljava/lang/Thread;

    .line 67
    .line 68
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->updataLocalPluginData()V

    .line 75
    .line 76
    .line 77
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    const-string v1, "online_data_save_to local_for_dsp"

    .line 82
    .line 83
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    invoke-virtual {v0, v1, v2, v4}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->isInternationalAPPVersion()Z

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    if-eqz v1, :cond_0

    .line 96
    .line 97
    invoke-direct {p0, v0}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->initIntDspData(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_0
    invoke-direct {p0, v0}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->pasherPluginData(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    :goto_0
    return-void
.end method

.method public getPluginPositon(Ljava/lang/String;)I
    .locals 3

    .line 1
    const/4 v0, -0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 4
    .line 5
    .line 6
    move-result-object v2

    .line 7
    iget-object v2, v2, Lcom/hiby/music/sdk/util/DspUtil;->list:Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-ge v1, v2, :cond_1

    .line 14
    .line 15
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    iget-object v2, v2, Lcom/hiby/music/sdk/util/DspUtil;->list:Ljava/util/List;

    .line 20
    .line 21
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_0

    .line 30
    .line 31
    move v0, v1

    .line 32
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    return v0
.end method

.method public setDownLoadLisenter(Lcom/auraudio/music/helpers/PluginDownloadHelper$PluginDownLoadLisenter;)Lcom/auraudio/music/helpers/PluginDownloadHelper;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper;->mDownLoadLisenter:Lcom/auraudio/music/helpers/PluginDownloadHelper$PluginDownLoadLisenter;

    .line 2
    .line 3
    return-object p0
.end method

.method public setOnlineLisenter(Lcom/auraudio/music/helpers/PluginDownloadHelper$DspOnlineDataGetLisenter;)Lcom/auraudio/music/helpers/PluginDownloadHelper;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper;->mOnlineLisenter:Lcom/auraudio/music/helpers/PluginDownloadHelper$DspOnlineDataGetLisenter;

    .line 2
    .line 3
    return-object p0
.end method

.method public updataLocalPluginData()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, v0}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->getLocalDspPluginItemInfo(Landroid/content/Context;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-direct {p0, v0}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->notifySuccessLocal(Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    const-string v2, ""

    .line 21
    .line 22
    const-string v3, "online_data_save_to local_for_dsp"

    .line 23
    .line 24
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->isInternationalAPPVersion()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_0

    .line 33
    .line 34
    invoke-direct {p0, v0}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->initIntDspData(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-direct {p0, v0}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->pasherPluginData(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    :goto_0
    return-void
.end method
