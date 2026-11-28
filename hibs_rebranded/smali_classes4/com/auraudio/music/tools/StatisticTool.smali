.class public Lcom/auraudio/music/tools/StatisticTool;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/tools/StatisticTool$StartStatisticInfo;
    }
.end annotation


# static fields
.field public static final ALBUMCATEGORY:Ljava/lang/String; = "albumcategory"

.field public static final ARTISTCATEGORY:Ljava/lang/String; = "artistcategory"

.field public static final CLCIK_TYPE:I = 0x1

.field public static final DOWLOAD_CATEGORY:Ljava/lang/String; = "download_category_"

.field public static final DOWNLOAD:Ljava/lang/String; = "download"

.field public static final HIFI_CHANNEL:I = 0x1

.field public static final INDEX:Ljava/lang/String; = "index"

.field public static final MORE:Ljava/lang/String; = "_more"

.field public static final PLAYLISTCATEGORY:Ljava/lang/String; = "playlistcategory"

.field public static final Qobuz_CHANNEL:I = 0x4

.field public static final RANKING:Ljava/lang/String; = "ranking"

.field public static final SLIDE_TYPE:I = 0x2

.field public static final SONY_CHANNEL:I = 0x2

.field public static final STREAMING:Ljava/lang/String; = "streaming"

.field public static final TIDALGENRES:Ljava/lang/String; = "genres"

.field public static final TIDAL_CHANNEL:I = 0x3

.field private static inStance:Lcom/auraudio/music/tools/StatisticTool;

.field private static logger:Lorg/apache/log4j/Logger;


# instance fields
.field private final ALL_START_TIME:Ljava/lang/String;

.field private final ONE_START_TIME:Ljava/lang/String;

.field private final START_DATE:Ljava/lang/String;

.field private allJsonArray:Lorg/json/JSONArray;

.field private dateFormat:Ljava/text/SimpleDateFormat;

.field private info:Lcom/auraudio/music/tools/StatisticTool$StartStatisticInfo;

.field private isUpload:Z

.field private mContext:Landroid/content/Context;

.field private timeFormat:Ljava/text/SimpleDateFormat;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/tools/StatisticTool;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/tools/StatisticTool;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "start_date"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/tools/StatisticTool;->START_DATE:Ljava/lang/String;

    .line 7
    .line 8
    const-string v0, "one_start_time"

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/tools/StatisticTool;->ONE_START_TIME:Ljava/lang/String;

    .line 11
    .line 12
    const-string v0, "all_start_time"

    .line 13
    .line 14
    iput-object v0, p0, Lcom/auraudio/music/tools/StatisticTool;->ALL_START_TIME:Ljava/lang/String;

    .line 15
    .line 16
    new-instance v0, Ljava/text/SimpleDateFormat;

    .line 17
    .line 18
    const-string v1, "yyyy-MM-dd"

    .line 19
    .line 20
    invoke-direct {v0, v1}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/auraudio/music/tools/StatisticTool;->dateFormat:Ljava/text/SimpleDateFormat;

    .line 24
    .line 25
    new-instance v0, Ljava/text/SimpleDateFormat;

    .line 26
    .line 27
    const-string v1, "yyyy-MM-dd HH:mm:ss"

    .line 28
    .line 29
    invoke-direct {v0, v1}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, Lcom/auraudio/music/tools/StatisticTool;->timeFormat:Ljava/text/SimpleDateFormat;

    .line 33
    .line 34
    const/4 v0, 0x0

    .line 35
    iput-boolean v0, p0, Lcom/auraudio/music/tools/StatisticTool;->isUpload:Z

    .line 36
    .line 37
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    iput-object v0, p0, Lcom/auraudio/music/tools/StatisticTool;->mContext:Landroid/content/Context;

    .line 42
    .line 43
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/tools/StatisticTool;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/StatisticTool;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$102(Lcom/auraudio/music/tools/StatisticTool;Lorg/json/JSONArray;)Lorg/json/JSONArray;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/StatisticTool;->allJsonArray:Lorg/json/JSONArray;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$200(Lcom/auraudio/music/tools/StatisticTool;Lorg/json/JSONArray;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/StatisticTool;->saveInfos(Lorg/json/JSONArray;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$302(Lcom/auraudio/music/tools/StatisticTool;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/tools/StatisticTool;->isUpload:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$400()Lorg/apache/log4j/Logger;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/StatisticTool;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method private getChannel()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductR6()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v1, "app_"

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    sget-object v1, Landroid/os/Build;->PRODUCT:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const-string v0, "app_international"

    .line 28
    .line 29
    :goto_0
    return-object v0
.end method

.method private getCountry()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/util/Locale;->getCountry()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public static getInStance()Lcom/auraudio/music/tools/StatisticTool;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/StatisticTool;->inStance:Lcom/auraudio/music/tools/StatisticTool;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/tools/StatisticTool;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, Lcom/auraudio/music/tools/StatisticTool;->inStance:Lcom/auraudio/music/tools/StatisticTool;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/tools/StatisticTool;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/auraudio/music/tools/StatisticTool;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v1, Lcom/auraudio/music/tools/StatisticTool;->inStance:Lcom/auraudio/music/tools/StatisticTool;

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
    sget-object v0, Lcom/auraudio/music/tools/StatisticTool;->inStance:Lcom/auraudio/music/tools/StatisticTool;

    .line 27
    .line 28
    return-object v0
.end method

.method private getInfos()Lorg/json/JSONArray;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/StatisticTool;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "all_start_time"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    new-instance v0, Lorg/json/JSONArray;

    .line 16
    .line 17
    invoke-direct {v0}, Lorg/json/JSONArray;-><init>()V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-object v0
.end method

.method private saveInfos(Lorg/json/JSONArray;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/StatisticTool;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "all_start_time"

    .line 8
    .line 9
    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->put(Ljava/lang/String;Lorg/json/JSONArray;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public addDeviceInfo()V
    .locals 5

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/StatisticTool;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    const-string v1, "addDeviceInfo"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/tools/StatisticTool;->mContext:Landroid/content/Context;

    .line 9
    .line 10
    invoke-static {v0}, LO5/g;->h(Landroid/content/Context;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iget-object v1, p0, Lcom/auraudio/music/tools/StatisticTool;->mContext:Landroid/content/Context;

    .line 22
    .line 23
    const-string v2, ""

    .line 24
    .line 25
    const-string v3, "start_date"

    .line 26
    .line 27
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iget-object v1, p0, Lcom/auraudio/music/tools/StatisticTool;->dateFormat:Ljava/text/SimpleDateFormat;

    .line 32
    .line 33
    new-instance v2, Ljava/util/Date;

    .line 34
    .line 35
    invoke-direct {v2}, Ljava/util/Date;-><init>()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1, v2}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_1

    .line 47
    .line 48
    return-void

    .line 49
    :cond_1
    invoke-static {}, Lcom/auraudio/music/tools/UsbDeviceService;->getInstance()Lcom/auraudio/music/tools/UsbDeviceService;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-direct {p0}, Lcom/auraudio/music/tools/StatisticTool;->getChannel()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    invoke-direct {p0}, Lcom/auraudio/music/tools/StatisticTool;->getCountry()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    new-instance v4, Lcom/auraudio/music/tools/StatisticTool$1;

    .line 62
    .line 63
    invoke-direct {v4, p0, v1}, Lcom/auraudio/music/tools/StatisticTool$1;-><init>(Lcom/auraudio/music/tools/StatisticTool;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    const-string v1, "5587"

    .line 67
    .line 68
    invoke-virtual {v0, v2, v1, v3, v4}, Lcom/auraudio/music/tools/UsbDeviceService;->addDeviceInfo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0}, Lcom/auraudio/music/tools/StatisticTool;->uploadRecordTime()V

    .line 72
    .line 73
    .line 74
    return-void
.end method

.method public recordOnlineVisitStatistics(Ljava/lang/String;II)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/StatisticTool;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, LO5/g;->h(Landroid/content/Context;)Z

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
    new-instance v0, Lorg/json/JSONObject;

    .line 11
    .line 12
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 13
    .line 14
    .line 15
    :try_start_0
    const-string v1, "code"

    .line 16
    .line 17
    invoke-virtual {v0, v1, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 18
    .line 19
    .line 20
    const-string v1, "deviceMark"

    .line 21
    .line 22
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-static {v2}, Lcom/hiby/music/sdk/Util;->getMacAddress(Landroid/content/Context;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 31
    .line 32
    .line 33
    const-string v1, "resouceChannel"

    .line 34
    .line 35
    invoke-virtual {v0, v1, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 36
    .line 37
    .line 38
    const-string v1, "operationType"

    .line 39
    .line 40
    invoke-virtual {v0, v1, p3}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 41
    .line 42
    .line 43
    const-string v1, "systemVersion"

    .line 44
    .line 45
    new-instance v2, Ljava/lang/StringBuilder;

    .line 46
    .line 47
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 48
    .line 49
    .line 50
    const-string v3, "Android "

    .line 51
    .line 52
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    sget-object v3, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    .line 56
    .line 57
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :catch_0
    move-exception v1

    .line 69
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 70
    .line 71
    .line 72
    :goto_0
    invoke-static {}, Lcom/auraudio/music/tools/UsbDeviceService;->getInstance()Lcom/auraudio/music/tools/UsbDeviceService;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    new-instance v2, Lcom/auraudio/music/tools/StatisticTool$3;

    .line 77
    .line 78
    invoke-direct {v2, p0, p1, p2, p3}, Lcom/auraudio/music/tools/StatisticTool$3;-><init>(Lcom/auraudio/music/tools/StatisticTool;Ljava/lang/String;II)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v1, v0, v2}, Lcom/auraudio/music/tools/UsbDeviceService;->addOnlineVisitStatistics(Lorg/json/JSONObject;Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 82
    .line 83
    .line 84
    return-void
.end method

.method public recordTime()V
    .locals 6

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/tools/StatisticTool;->mContext:Landroid/content/Context;

    .line 6
    .line 7
    const-string v2, "one_start_time"

    .line 8
    .line 9
    const-string v3, ""

    .line 10
    .line 11
    invoke-virtual {v0, v2, v1, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, Lcom/auraudio/music/tools/StatisticTool;->info:Lcom/auraudio/music/tools/StatisticTool$StartStatisticInfo;

    .line 16
    .line 17
    if-nez v1, :cond_1

    .line 18
    .line 19
    new-instance v1, Lcom/auraudio/music/tools/StatisticTool$StartStatisticInfo;

    .line 20
    .line 21
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 22
    .line 23
    .line 24
    move-result-wide v4

    .line 25
    invoke-direct {v1, p0, v4, v5}, Lcom/auraudio/music/tools/StatisticTool$StartStatisticInfo;-><init>(Lcom/auraudio/music/tools/StatisticTool;J)V

    .line 26
    .line 27
    .line 28
    iput-object v1, p0, Lcom/auraudio/music/tools/StatisticTool;->info:Lcom/auraudio/music/tools/StatisticTool$StartStatisticInfo;

    .line 29
    .line 30
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_2

    .line 35
    .line 36
    :try_start_0
    new-instance v1, Lorg/json/JSONObject;

    .line 37
    .line 38
    invoke-direct {v1, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/tools/StatisticTool;->allJsonArray:Lorg/json/JSONArray;

    .line 42
    .line 43
    if-nez v0, :cond_0

    .line 44
    .line 45
    invoke-direct {p0}, Lcom/auraudio/music/tools/StatisticTool;->getInfos()Lorg/json/JSONArray;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    iput-object v0, p0, Lcom/auraudio/music/tools/StatisticTool;->allJsonArray:Lorg/json/JSONArray;

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :catch_0
    move-exception v0

    .line 53
    goto :goto_1

    .line 54
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/tools/StatisticTool;->allJsonArray:Lorg/json/JSONArray;

    .line 55
    .line 56
    invoke-virtual {v0, v1}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 57
    .line 58
    .line 59
    iget-object v0, p0, Lcom/auraudio/music/tools/StatisticTool;->allJsonArray:Lorg/json/JSONArray;

    .line 60
    .line 61
    invoke-direct {p0, v0}, Lcom/auraudio/music/tools/StatisticTool;->saveInfos(Lorg/json/JSONArray;)V

    .line 62
    .line 63
    .line 64
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    iget-object v1, p0, Lcom/auraudio/music/tools/StatisticTool;->mContext:Landroid/content/Context;

    .line 69
    .line 70
    invoke-virtual {v0, v2, v3, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 71
    .line 72
    .line 73
    goto :goto_2

    .line 74
    :goto_1
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 75
    .line 76
    .line 77
    goto :goto_2

    .line 78
    :cond_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 79
    .line 80
    .line 81
    move-result-wide v3

    .line 82
    invoke-virtual {v1, v3, v4}, Lcom/auraudio/music/tools/StatisticTool$StartStatisticInfo;->setEndTime(J)V

    .line 83
    .line 84
    .line 85
    :try_start_1
    new-instance v0, Lorg/json/JSONObject;

    .line 86
    .line 87
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 88
    .line 89
    .line 90
    const-string v1, "startTime"

    .line 91
    .line 92
    iget-object v3, p0, Lcom/auraudio/music/tools/StatisticTool;->info:Lcom/auraudio/music/tools/StatisticTool$StartStatisticInfo;

    .line 93
    .line 94
    invoke-virtual {v3}, Lcom/auraudio/music/tools/StatisticTool$StartStatisticInfo;->getStartTime()J

    .line 95
    .line 96
    .line 97
    move-result-wide v3

    .line 98
    invoke-virtual {v0, v1, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 99
    .line 100
    .line 101
    const-string v1, "endTime"

    .line 102
    .line 103
    iget-object v3, p0, Lcom/auraudio/music/tools/StatisticTool;->info:Lcom/auraudio/music/tools/StatisticTool$StartStatisticInfo;

    .line 104
    .line 105
    invoke-virtual {v3}, Lcom/auraudio/music/tools/StatisticTool$StartStatisticInfo;->getEndTime()J

    .line 106
    .line 107
    .line 108
    move-result-wide v3

    .line 109
    invoke-virtual {v0, v1, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 110
    .line 111
    .line 112
    const-string v1, "times"

    .line 113
    .line 114
    iget-object v3, p0, Lcom/auraudio/music/tools/StatisticTool;->info:Lcom/auraudio/music/tools/StatisticTool$StartStatisticInfo;

    .line 115
    .line 116
    invoke-virtual {v3}, Lcom/auraudio/music/tools/StatisticTool$StartStatisticInfo;->getTimes()J

    .line 117
    .line 118
    .line 119
    move-result-wide v3

    .line 120
    invoke-virtual {v0, v1, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 121
    .line 122
    .line 123
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    iget-object v3, p0, Lcom/auraudio/music/tools/StatisticTool;->mContext:Landroid/content/Context;

    .line 132
    .line 133
    invoke-virtual {v1, v2, v0, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1

    .line 134
    .line 135
    .line 136
    goto :goto_2

    .line 137
    :catch_1
    move-exception v0

    .line 138
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 139
    .line 140
    .line 141
    :cond_2
    :goto_2
    return-void
.end method

.method public uploadRecordTime()V
    .locals 13

    .line 1
    const-string v0, "times"

    .line 2
    .line 3
    const-string v1, "endTime"

    .line 4
    .line 5
    const-string v2, "startTime"

    .line 6
    .line 7
    iget-object v3, p0, Lcom/auraudio/music/tools/StatisticTool;->mContext:Landroid/content/Context;

    .line 8
    .line 9
    invoke-static {v3}, LO5/g;->h(Landroid/content/Context;)Z

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    if-eqz v3, :cond_5

    .line 14
    .line 15
    iget-boolean v3, p0, Lcom/auraudio/music/tools/StatisticTool;->isUpload:Z

    .line 16
    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    goto/16 :goto_5

    .line 20
    .line 21
    :cond_0
    const/4 v3, 0x1

    .line 22
    iput-boolean v3, p0, Lcom/auraudio/music/tools/StatisticTool;->isUpload:Z

    .line 23
    .line 24
    new-instance v3, Lorg/json/JSONObject;

    .line 25
    .line 26
    invoke-direct {v3}, Lorg/json/JSONObject;-><init>()V

    .line 27
    .line 28
    .line 29
    :try_start_0
    const-string v4, "deviceMark"

    .line 30
    .line 31
    iget-object v5, p0, Lcom/auraudio/music/tools/StatisticTool;->mContext:Landroid/content/Context;

    .line 32
    .line 33
    invoke-static {v5}, Lcom/hiby/music/sdk/Util;->getMacAddress(Landroid/content/Context;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :catch_0
    move-exception v4

    .line 42
    invoke-static {v4}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 43
    .line 44
    .line 45
    :goto_0
    iget-object v4, p0, Lcom/auraudio/music/tools/StatisticTool;->allJsonArray:Lorg/json/JSONArray;

    .line 46
    .line 47
    if-nez v4, :cond_1

    .line 48
    .line 49
    invoke-direct {p0}, Lcom/auraudio/music/tools/StatisticTool;->getInfos()Lorg/json/JSONArray;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    iput-object v4, p0, Lcom/auraudio/music/tools/StatisticTool;->allJsonArray:Lorg/json/JSONArray;

    .line 54
    .line 55
    :cond_1
    iget-object v4, p0, Lcom/auraudio/music/tools/StatisticTool;->allJsonArray:Lorg/json/JSONArray;

    .line 56
    .line 57
    invoke-virtual {v4}, Lorg/json/JSONArray;->length()I

    .line 58
    .line 59
    .line 60
    move-result v4

    .line 61
    if-nez v4, :cond_2

    .line 62
    .line 63
    return-void

    .line 64
    :cond_2
    new-instance v4, Lorg/json/JSONArray;

    .line 65
    .line 66
    invoke-direct {v4}, Lorg/json/JSONArray;-><init>()V

    .line 67
    .line 68
    .line 69
    new-instance v5, Lorg/json/JSONArray;

    .line 70
    .line 71
    invoke-direct {v5}, Lorg/json/JSONArray;-><init>()V

    .line 72
    .line 73
    .line 74
    const/4 v6, 0x0

    .line 75
    :goto_1
    :try_start_1
    iget-object v7, p0, Lcom/auraudio/music/tools/StatisticTool;->allJsonArray:Lorg/json/JSONArray;

    .line 76
    .line 77
    invoke-virtual {v7}, Lorg/json/JSONArray;->length()I

    .line 78
    .line 79
    .line 80
    move-result v7

    .line 81
    if-ge v6, v7, :cond_4

    .line 82
    .line 83
    const/16 v7, 0x64

    .line 84
    .line 85
    if-ge v6, v7, :cond_3

    .line 86
    .line 87
    iget-object v7, p0, Lcom/auraudio/music/tools/StatisticTool;->allJsonArray:Lorg/json/JSONArray;

    .line 88
    .line 89
    invoke-virtual {v7, v6}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 90
    .line 91
    .line 92
    move-result-object v7

    .line 93
    new-instance v8, Lorg/json/JSONObject;

    .line 94
    .line 95
    invoke-direct {v8}, Lorg/json/JSONObject;-><init>()V

    .line 96
    .line 97
    .line 98
    iget-object v9, p0, Lcom/auraudio/music/tools/StatisticTool;->timeFormat:Ljava/text/SimpleDateFormat;

    .line 99
    .line 100
    invoke-virtual {v7, v2}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 101
    .line 102
    .line 103
    move-result-wide v10

    .line 104
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 105
    .line 106
    .line 107
    move-result-object v10

    .line 108
    invoke-virtual {v9, v10}, Ljava/text/Format;->format(Ljava/lang/Object;)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v9

    .line 112
    iget-object v10, p0, Lcom/auraudio/music/tools/StatisticTool;->timeFormat:Ljava/text/SimpleDateFormat;

    .line 113
    .line 114
    invoke-virtual {v7, v1}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 115
    .line 116
    .line 117
    move-result-wide v11

    .line 118
    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 119
    .line 120
    .line 121
    move-result-object v11

    .line 122
    invoke-virtual {v10, v11}, Ljava/text/Format;->format(Ljava/lang/Object;)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v10

    .line 126
    invoke-virtual {v8, v2, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 127
    .line 128
    .line 129
    invoke-virtual {v8, v1, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 130
    .line 131
    .line 132
    invoke-virtual {v7, v0}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 133
    .line 134
    .line 135
    move-result-wide v9

    .line 136
    invoke-virtual {v8, v0, v9, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 137
    .line 138
    .line 139
    invoke-virtual {v4, v8}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 140
    .line 141
    .line 142
    goto :goto_2

    .line 143
    :catch_1
    move-exception v0

    .line 144
    goto :goto_3

    .line 145
    :cond_3
    iget-object v7, p0, Lcom/auraudio/music/tools/StatisticTool;->allJsonArray:Lorg/json/JSONArray;

    .line 146
    .line 147
    invoke-virtual {v7, v6}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 148
    .line 149
    .line 150
    move-result-object v7

    .line 151
    invoke-virtual {v5, v7}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 152
    .line 153
    .line 154
    :goto_2
    add-int/lit8 v6, v6, 0x1

    .line 155
    .line 156
    goto :goto_1

    .line 157
    :cond_4
    const-string v0, "list"

    .line 158
    .line 159
    invoke-virtual {v3, v0, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1

    .line 160
    .line 161
    .line 162
    goto :goto_4

    .line 163
    :goto_3
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 164
    .line 165
    .line 166
    :goto_4
    invoke-static {}, Lcom/auraudio/music/tools/UsbDeviceService;->getInstance()Lcom/auraudio/music/tools/UsbDeviceService;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    new-instance v1, Lcom/auraudio/music/tools/StatisticTool$2;

    .line 171
    .line 172
    invoke-direct {v1, p0, v5}, Lcom/auraudio/music/tools/StatisticTool$2;-><init>(Lcom/auraudio/music/tools/StatisticTool;Lorg/json/JSONArray;)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v0, v3, v1}, Lcom/auraudio/music/tools/UsbDeviceService;->addDeviceStartRecord(Lorg/json/JSONObject;Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 176
    .line 177
    .line 178
    :cond_5
    :goto_5
    return-void
.end method
