.class public Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$IsCanNotSavePluginValuesLisenter;,
        Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable;,
        Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$Respond;,
        Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$DownloadPluginItem;
    }
.end annotation


# static fields
.field public static final DOWNLOADMESSAGE_PLUGIN:Ljava/lang/String; = "download_plugin_before"

.field private static mInstance:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;


# instance fields
.field private final link_describe:Ljava/lang/String;

.field private mActivity:Landroid/app/Activity;

.field private mDatasReady:Z

.field private mList_DspPluginItemInfos:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/DspPluginItemInfo;",
            ">;"
        }
    .end annotation
.end field

.field private mListener:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$IsCanNotSavePluginValuesLisenter;

.field private mUrl_Describe:Ljava/lang/String;


# direct methods
.method private constructor <init>(Landroid/app/Activity;)V
    .locals 6

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "/app/plugin/findPluginList_v3.0?language=%s&channelType=%s&productName=%s&cpuBit=%s"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->link_describe:Ljava/lang/String;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    iput-boolean v1, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->mDatasReady:Z

    .line 10
    .line 11
    new-instance v2, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v2, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->mList_DspPluginItemInfos:Ljava/util/List;

    .line 17
    .line 18
    iput-object p1, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->mActivity:Landroid/app/Activity;

    .line 19
    .line 20
    new-instance v2, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 23
    .line 24
    .line 25
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->payServerUrl()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-static {p1}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->getCurrentLanguage(Landroid/content/Context;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    sget-object v3, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 37
    .line 38
    const-string v4, " "

    .line 39
    .line 40
    const-string v5, ""

    .line 41
    .line 42
    invoke-virtual {v3, v4, v5}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    const/4 v4, 0x4

    .line 47
    new-array v4, v4, [Ljava/lang/Object;

    .line 48
    .line 49
    aput-object p1, v4, v1

    .line 50
    .line 51
    const-string p1, "1"

    .line 52
    .line 53
    const/4 v1, 0x1

    .line 54
    aput-object p1, v4, v1

    .line 55
    .line 56
    const/4 p1, 0x2

    .line 57
    aput-object v3, v4, p1

    .line 58
    .line 59
    sget-object p1, Landroid/os/Build;->CPU_ABI:Ljava/lang/String;

    .line 60
    .line 61
    const/4 v1, 0x3

    .line 62
    aput-object p1, v4, v1

    .line 63
    .line 64
    invoke-static {v0, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    iput-object p1, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->mUrl_Describe:Ljava/lang/String;

    .line 76
    .line 77
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->showDescribeDialog(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->showUpgradeDialog(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$302(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->mDatasReady:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$400(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->mList_DspPluginItemInfos:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$700(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->startUpgradePlugin(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$800(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;)Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$IsCanNotSavePluginValuesLisenter;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->mListener:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$IsCanNotSavePluginValuesLisenter;

    .line 2
    .line 3
    return-object p0
.end method

.method private checklocalSoFileAndReplaceIt(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/DspPluginItemInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->getNeedUpgradeNameList(Ljava/util/List;)Ljava/util/ArrayList;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-lez v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->mActivity:Landroid/app/Activity;

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->isConnectInternet(Landroid/content/Context;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    iget-object p1, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->mActivity:Landroid/app/Activity;

    .line 20
    .line 21
    new-instance v0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$1;

    .line 22
    .line 23
    invoke-direct {v0, p0}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$1;-><init>(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->mActivity:Landroid/app/Activity;

    .line 31
    .line 32
    new-instance v1, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$2;

    .line 33
    .line 34
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$2;-><init>(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;Ljava/util/ArrayList;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 38
    .line 39
    .line 40
    :cond_1
    :goto_0
    return-void
.end method

.method private static getCurrentLanguage(Landroid/content/Context;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    iget-object v0, p0, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/util/Locale;->getCountry()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    iget-object p0, p0, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 22
    .line 23
    invoke-virtual {p0}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    :cond_0
    return-object v0
.end method

.method public static getInstance(Landroid/app/Activity;)Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->mInstance:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;-><init>(Landroid/app/Activity;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->mInstance:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;

    .line 11
    .line 12
    :cond_0
    sget-object p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->mInstance:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;

    .line 13
    .line 14
    return-object p0
.end method

.method private getNeedUpgradeNameList(Ljava/util/List;)Ljava/util/ArrayList;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/DspPluginItemInfo;",
            ">;)",
            "Ljava/util/ArrayList<",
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
    new-instance v1, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 9
    .line 10
    .line 11
    iget-object v2, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->mActivity:Landroid/app/Activity;

    .line 12
    .line 13
    invoke-virtual {v2}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string v2, "/Plugins"

    .line 25
    .line 26
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    new-instance v2, Ljava/io/File;

    .line 34
    .line 35
    invoke-direct {v2, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-eqz v1, :cond_1

    .line 43
    .line 44
    invoke-virtual {v2}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    const/4 v2, 0x0

    .line 49
    const/4 v3, 0x0

    .line 50
    :goto_0
    array-length v4, v1

    .line 51
    if-ge v3, v4, :cond_1

    .line 52
    .line 53
    aget-object v4, v1, v3

    .line 54
    .line 55
    invoke-virtual {v4}, Ljava/io/File;->exists()Z

    .line 56
    .line 57
    .line 58
    move-result v5

    .line 59
    if-eqz v5, :cond_0

    .line 60
    .line 61
    invoke-virtual {v4}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v5

    .line 65
    const-string v6, ".so"

    .line 66
    .line 67
    invoke-virtual {v5, v6}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 68
    .line 69
    .line 70
    move-result v5

    .line 71
    if-eqz v5, :cond_0

    .line 72
    .line 73
    invoke-virtual {v4}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    const-string v5, "."

    .line 78
    .line 79
    invoke-virtual {v4, v5}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 80
    .line 81
    .line 82
    move-result v5

    .line 83
    invoke-virtual {v4, v2, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v4

    .line 87
    invoke-direct {p0, v4, p1}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->getOnlinePluginInfo(Ljava/lang/String;Ljava/util/List;)Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 88
    .line 89
    .line 90
    move-result-object v5

    .line 91
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 92
    .line 93
    .line 94
    move-result-object v6

    .line 95
    new-instance v7, Ljava/lang/StringBuilder;

    .line 96
    .line 97
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 98
    .line 99
    .line 100
    const-string v8, "CPU_ABI_"

    .line 101
    .line 102
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v4

    .line 112
    iget-object v7, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->mActivity:Landroid/app/Activity;

    .line 113
    .line 114
    const-string v8, ""

    .line 115
    .line 116
    invoke-virtual {v6, v4, v7, v8}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v4

    .line 120
    if-eqz v5, :cond_0

    .line 121
    .line 122
    const-string v6, "arm64-v8a"

    .line 123
    .line 124
    invoke-virtual {v6, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v4

    .line 128
    if-nez v4, :cond_0

    .line 129
    .line 130
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 134
    .line 135
    goto :goto_0

    .line 136
    :cond_1
    return-object v0
.end method

.method private getOnlinePluginInfo(Ljava/lang/String;Ljava/util/List;)Lcom/auraudio/music/tools/DspPluginItemInfo;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/DspPluginItemInfo;",
            ">;)",
            "Lcom/auraudio/music/tools/DspPluginItemInfo;"
        }
    .end annotation

    .line 1
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    const/4 v0, 0x0

    .line 6
    :cond_0
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 17
    .line 18
    invoke-virtual {v1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getPlugin_name()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_0

    .line 27
    .line 28
    move-object v0, v1

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    return-object v0
.end method

.method private showDescribeDialog(Ljava/lang/String;)V
    .locals 4

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    const v2, 0x7f140154

    .line 6
    .line 7
    .line 8
    const/16 v3, 0x60

    .line 9
    .line 10
    invoke-direct {v0, v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 11
    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 15
    .line 16
    .line 17
    iget-object v1, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 18
    .line 19
    const v2, 0x7f130158

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(I)V

    .line 23
    .line 24
    .line 25
    new-instance v1, Landroid/widget/TextView;

    .line 26
    .line 27
    iget-object v2, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->mActivity:Landroid/app/Activity;

    .line 28
    .line 29
    invoke-direct {v1, v2}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->mActivity:Landroid/app/Activity;

    .line 36
    .line 37
    const/high16 v2, 0x41200000    # 10.0f

    .line 38
    .line 39
    invoke-static {p1, v2}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    invoke-virtual {v1, p1, p1, p1, p1}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 44
    .line 45
    .line 46
    const/4 p1, 0x0

    .line 47
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 48
    .line 49
    .line 50
    const/high16 p1, 0x41700000    # 15.0f

    .line 51
    .line 52
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 53
    .line 54
    .line 55
    const/4 p1, -0x1

    .line 56
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0, v1}, LP6/A;->p(Landroid/view/View;)V

    .line 60
    .line 61
    .line 62
    iget-object p1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 63
    .line 64
    new-instance v1, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$3;

    .line 65
    .line 66
    invoke-direct {v1, p0, v0}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$3;-><init>(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;LP6/A;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 70
    .line 71
    .line 72
    return-void
.end method

.method private showUpgradeDialog(Ljava/util/List;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/DspPluginItemInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    const v2, 0x7f140154

    .line 6
    .line 7
    .line 8
    const/16 v3, 0x60

    .line 9
    .line 10
    invoke-direct {v0, v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 11
    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 15
    .line 16
    .line 17
    iget-object v2, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 18
    .line 19
    const v3, 0x7f130543

    .line 20
    .line 21
    .line 22
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(I)V

    .line 23
    .line 24
    .line 25
    new-instance v2, Landroid/widget/TextView;

    .line 26
    .line 27
    iget-object v3, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->mActivity:Landroid/app/Activity;

    .line 28
    .line 29
    invoke-direct {v2, v3}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 30
    .line 31
    .line 32
    const v3, 0x7f13053d

    .line 33
    .line 34
    .line 35
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(I)V

    .line 36
    .line 37
    .line 38
    iget-object v3, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->mActivity:Landroid/app/Activity;

    .line 39
    .line 40
    const/high16 v4, 0x41200000    # 10.0f

    .line 41
    .line 42
    invoke-static {v3, v4}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    invoke-virtual {v2, v3, v3, v3, v3}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 50
    .line 51
    .line 52
    const/high16 v1, 0x41700000    # 15.0f

    .line 53
    .line 54
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 55
    .line 56
    .line 57
    const/4 v1, -0x1

    .line 58
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, v2}, LP6/A;->p(Landroid/view/View;)V

    .line 62
    .line 63
    .line 64
    iget-object v1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 65
    .line 66
    new-instance v2, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$4;

    .line 67
    .line 68
    invoke-direct {v2, p0, p1, v0}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$4;-><init>(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;Ljava/util/List;LP6/A;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 72
    .line 73
    .line 74
    iget-object p1, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 75
    .line 76
    new-instance v1, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$5;

    .line 77
    .line 78
    invoke-direct {v1, p0, v0}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$5;-><init>(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;LP6/A;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 82
    .line 83
    .line 84
    new-instance p1, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$6;

    .line 85
    .line 86
    invoke-direct {p1, p0}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$6;-><init>(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v0, p1}, Landroid/app/Dialog;->setOnKeyListener(Landroid/content/DialogInterface$OnKeyListener;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v0}, LP6/A;->show()V

    .line 93
    .line 94
    .line 95
    return-void
.end method

.method private startUpgradePlugin(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/DspPluginItemInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/Thread;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$DownloadPluginItem;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$DownloadPluginItem;-><init>(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;Ljava/util/List;)V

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


# virtual methods
.method public checkcurrentCupBit(Landroid/app/Activity;Ljava/util/List;Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$IsCanNotSavePluginValuesLisenter;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/DspPluginItemInfo;",
            ">;",
            "Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$IsCanNotSavePluginValuesLisenter;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "UMENG_CHANNEL"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/Util;->getAppMetaData(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "GooglePlay"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    iput-object p1, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->mActivity:Landroid/app/Activity;

    .line 17
    .line 18
    iput-object p3, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->mListener:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$IsCanNotSavePluginValuesLisenter;

    .line 19
    .line 20
    const-string p1, "arm64-v8a"

    .line 21
    .line 22
    sget-object p3, Landroid/os/Build;->CPU_ABI:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {p1, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    if-eqz p1, :cond_1

    .line 29
    .line 30
    invoke-direct {p0, p2}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->checklocalSoFileAndReplaceIt(Ljava/util/List;)V

    .line 31
    .line 32
    .line 33
    :cond_1
    return-void
.end method

.method public clearHelper()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    sput-object v0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->mInstance:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;

    .line 3
    .line 4
    return-void
.end method

.method public getOnlineDspDatas(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$Respond;)V
    .locals 8

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->mDatasReady:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->mList_DspPluginItemInfos:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->mList_DspPluginItemInfos:Ljava/util/List;

    .line 20
    .line 21
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 22
    .line 23
    .line 24
    if-eqz p1, :cond_2

    .line 25
    .line 26
    const/4 v1, 0x1

    .line 27
    invoke-interface {p1, v1, v0}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$Respond;->onRespond(ZLjava/util/List;)V

    .line 28
    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    :goto_0
    new-instance v0, Ljava/lang/Thread;

    .line 32
    .line 33
    new-instance v7, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable;

    .line 34
    .line 35
    const-wide/16 v3, 0x1f4

    .line 36
    .line 37
    iget-object v5, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->mUrl_Describe:Ljava/lang/String;

    .line 38
    .line 39
    move-object v1, v7

    .line 40
    move-object v2, p0

    .line 41
    move-object v6, p1

    .line 42
    invoke-direct/range {v1 .. v6}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable;-><init>(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;JLjava/lang/String;Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$Respond;)V

    .line 43
    .line 44
    .line 45
    invoke-direct {v0, v7}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 49
    .line 50
    .line 51
    :cond_2
    :goto_1
    return-void
.end method

.method public isConnectInternet(Landroid/content/Context;)Z
    .locals 1

    .line 1
    const-string v0, "connectivity"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroid/net/ConnectivityManager;

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/net/ConnectivityManager;->getActiveNetworkInfo()Landroid/net/NetworkInfo;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p1}, Landroid/net/NetworkInfo;->isAvailable()Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    const/4 p1, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 p1, 0x0

    .line 26
    :goto_0
    return p1
.end method

.method public resetOnlineDspDatas()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->mDatasReady:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->mList_DspPluginItemInfos:Ljava/util/List;

    .line 5
    .line 6
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 7
    .line 8
    .line 9
    return-void
.end method
