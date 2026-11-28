.class public Lcom/auraudio/music/smartplayer/analysis/HibyAnalysis;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/analysis/HibyAnalysis$DacInfo;
    }
.end annotation


# static fields
.field public static SETTING:Ljava/lang/String; = "OPTION"

.field private static logger:Lorg/apache/log4j/Logger;

.field private static sContext:Landroid/content/Context;

.field private static sInited:Z

.field private static sUploadManager:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/analysis/HibyAnalysis;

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
    sput-object v0, Lcom/auraudio/music/smartplayer/analysis/HibyAnalysis;->logger:Lorg/apache/log4j/Logger;

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    sput-boolean v0, Lcom/auraudio/music/smartplayer/analysis/HibyAnalysis;->sInited:Z

    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static addDacInfo(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    return-void
.end method

.method public static appPause()V
    .locals 0

    return-void
.end method

.method public static appResume()V
    .locals 0

    return-void
.end method

.method private static dacPlugin(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    return-void
.end method

.method public static dacPullOut()V
    .locals 0

    return-void
.end method

.method public static declared-synchronized init(Landroid/content/Context;)V
    .locals 2

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/analysis/HibyAnalysis;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-boolean v1, Lcom/auraudio/music/smartplayer/analysis/HibyAnalysis;->sInited:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    monitor-exit v0

    .line 9
    return-void

    .line 10
    :cond_0
    :try_start_1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    sput-object p0, Lcom/auraudio/music/smartplayer/analysis/HibyAnalysis;->sContext:Landroid/content/Context;

    .line 15
    .line 16
    invoke-static {}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->getInstance()Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    sput-object p0, Lcom/auraudio/music/smartplayer/analysis/HibyAnalysis;->sUploadManager:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;

    .line 21
    .line 22
    const/4 p0, 0x1

    .line 23
    sput-boolean p0, Lcom/auraudio/music/smartplayer/analysis/HibyAnalysis;->sInited:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 24
    .line 25
    monitor-exit v0

    .line 26
    return-void

    .line 27
    :catchall_0
    move-exception p0

    .line 28
    monitor-exit v0

    .line 29
    throw p0
.end method

.method public static updateAudioCount(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V
    .locals 0

    return-void
.end method

.method private static uploadDacUsageStatistical(Lcom/auraudio/music/smartplayer/analysis/HibyAnalysis$DacInfo;)V
    .locals 0

    return-void
.end method
