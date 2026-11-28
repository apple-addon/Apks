.class Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;
.super Landroid/os/HandlerThread;
.source "SourceFile"

# interfaces
.implements Landroid/os/Handler$Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "SynchronizeThread"
.end annotation


# instance fields
.field private mExecRequestPool:Ljava/util/concurrent/ThreadPoolExecutor;

.field private mHandle:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;

.field mIsInWifi:Z

.field private mLastSynchronizeTime:Ljava/util/Date;

.field private mPolicy:Lcom/auraudio/music/smartplayer/analysis/IStatisticalPolicy;

.field private mRunning:Z

.field mSendInPlan:Z

.field private myHandler:Landroid/os/Handler;

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;)V
    .locals 9

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->this$0:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;

    .line 2
    .line 3
    const-string v0, "SynchronizeThread"

    .line 4
    .line 5
    invoke-direct {p0, v0}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->mSendInPlan:Z

    .line 10
    .line 11
    new-instance v0, Ljava/util/concurrent/ThreadPoolExecutor;

    .line 12
    .line 13
    sget-object v6, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 14
    .line 15
    new-instance v7, Ljava/util/concurrent/LinkedBlockingQueue;

    .line 16
    .line 17
    const/16 v1, 0xa

    .line 18
    .line 19
    invoke-direct {v7, v1}, Ljava/util/concurrent/LinkedBlockingQueue;-><init>(I)V

    .line 20
    .line 21
    .line 22
    new-instance v8, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$RequestRejectHandler;

    .line 23
    .line 24
    invoke-direct {v8, p1}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$RequestRejectHandler;-><init>(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;)V

    .line 25
    .line 26
    .line 27
    const/4 v2, 0x0

    .line 28
    const/16 v3, 0xa

    .line 29
    .line 30
    const-wide/16 v4, 0x14

    .line 31
    .line 32
    move-object v1, v0

    .line 33
    invoke-direct/range {v1 .. v8}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;Ljava/util/concurrent/RejectedExecutionHandler;)V

    .line 34
    .line 35
    .line 36
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->mExecRequestPool:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 37
    .line 38
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    const-string v0, "sum_pref"

    .line 43
    .line 44
    const/4 v1, 0x0

    .line 45
    invoke-virtual {p1, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    const-string v0, "LastSynchronizeTime"

    .line 50
    .line 51
    const-wide/16 v1, 0x0

    .line 52
    .line 53
    invoke-interface {p1, v0, v1, v2}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    .line 54
    .line 55
    .line 56
    move-result-wide v3

    .line 57
    cmp-long v0, v3, v1

    .line 58
    .line 59
    if-eqz v0, :cond_0

    .line 60
    .line 61
    new-instance v0, Ljava/util/Date;

    .line 62
    .line 63
    invoke-direct {v0, v3, v4}, Ljava/util/Date;-><init>(J)V

    .line 64
    .line 65
    .line 66
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->mLastSynchronizeTime:Ljava/util/Date;

    .line 67
    .line 68
    :cond_0
    const/4 v0, 0x0

    .line 69
    const-string v1, "policy_clz_name"

    .line 70
    .line 71
    invoke-interface {p1, v1, v0}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->transformOldPkgNameToNewNameIfNeeded(Ljava/lang/String;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    if-eqz v0, :cond_1

    .line 80
    .line 81
    :try_start_0
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-virtual {v0}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    check-cast v0, Lcom/auraudio/music/smartplayer/analysis/IStatisticalPolicy;

    .line 90
    .line 91
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->mPolicy:Lcom/auraudio/music/smartplayer/analysis/IStatisticalPolicy;
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/InstantiationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0

    .line 92
    .line 93
    goto :goto_3

    .line 94
    :catch_0
    move-exception v0

    .line 95
    goto :goto_0

    .line 96
    :catch_1
    move-exception v0

    .line 97
    goto :goto_1

    .line 98
    :catch_2
    move-exception v0

    .line 99
    goto :goto_2

    .line 100
    :goto_0
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 101
    .line 102
    .line 103
    goto :goto_3

    .line 104
    :goto_1
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 105
    .line 106
    .line 107
    goto :goto_3

    .line 108
    :goto_2
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 109
    .line 110
    .line 111
    :cond_1
    :goto_3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->mPolicy:Lcom/auraudio/music/smartplayer/analysis/IStatisticalPolicy;

    .line 112
    .line 113
    if-nez v0, :cond_2

    .line 114
    .line 115
    new-instance v0, Lcom/auraudio/music/smartplayer/analysis/PerActionInfo_Policy;

    .line 116
    .line 117
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/analysis/PerActionInfo_Policy;-><init>()V

    .line 118
    .line 119
    .line 120
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->mPolicy:Lcom/auraudio/music/smartplayer/analysis/IStatisticalPolicy;

    .line 121
    .line 122
    invoke-interface {p1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->mPolicy:Lcom/auraudio/music/smartplayer/analysis/IStatisticalPolicy;

    .line 127
    .line 128
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    invoke-virtual {v0}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    invoke-interface {p1, v1, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 137
    .line 138
    .line 139
    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 140
    .line 141
    .line 142
    :cond_2
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->mRunning:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;)Lcom/auraudio/music/smartplayer/analysis/IStatisticalPolicy;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->mPolicy:Lcom/auraudio/music/smartplayer/analysis/IStatisticalPolicy;

    .line 2
    .line 3
    return-object p0
.end method

.method private transformOldPkgNameToNewNameIfNeeded(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    return-object p1

    .line 5
    :cond_0
    const-string v0, "com.smartaction.libsmartplayer.analysis.PerActionInfo_Policy"

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    const-string p1, "com.auraudio.music.smartplayer.analysis.PerActionInfo_Policy"

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_1
    const-string v0, "com.smartaction.libsmartplayer.analysis.CIAS_Policy"

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    const-string p1, "com.auraudio.music.smartplayer.analysis.CIAS_Policy"

    .line 25
    .line 26
    :cond_2
    :goto_0
    return-object p1
.end method


# virtual methods
.method public getSynchronizeHandler()Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->mHandle:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;

    .line 2
    .line 3
    return-object v0
.end method

.method public handleMessage(Landroid/os/Message;)Z
    .locals 10

    .line 1
    iget v0, p1, Landroid/os/Message;->what:I

    const-string v1, "mm:ss.SSS"

    const/4 v2, 0x5

    const/4 v3, 0x4

    const/4 v4, 0x1

    const/4 v5, 0x0

    packed-switch v0, :pswitch_data_0

    .line 2
    invoke-static {}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->access$200()Lorg/apache/log4j/Logger;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "unknown msg : "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget p1, p1, Landroid/os/Message;->what:I

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 3
    :pswitch_0
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast p1, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$AddDacEventInfo;

    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->this$0:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;

    iget-object v1, p1, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$AddDacEventInfo;->pid:Ljava/lang/String;

    iget-object v2, p1, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$AddDacEventInfo;->vid:Ljava/lang/String;

    iget v3, p1, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$AddDacEventInfo;->usbVersion:I

    iget-object p1, p1, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$AddDacEventInfo;->product:Ljava/lang/String;

    invoke-static {v0, v1, v2, v3, p1}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->access$600(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V

    goto/16 :goto_4

    .line 5
    :pswitch_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->access$200()Lorg/apache/log4j/Logger;

    move-result-object p1

    const-string v0, "EVENT_SYNCHRONIZE_LOOP_END"

    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 6
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->mHandle:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;

    if-nez p1, :cond_0

    goto/16 :goto_4

    .line 7
    :cond_0
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;->needToBeDelete:Ljava/util/List;

    if-eqz p1, :cond_2

    .line 8
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->beginTransaction()V

    .line 9
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->mHandle:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;

    iget-object p1, p1, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;->needToBeDelete:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;

    .line 10
    invoke-static {}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->access$200()Lorg/apache/log4j/Logger;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "delete audio="

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;->getId()Ljava/lang/Long;

    move-result-object v5

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 11
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;->delete()V

    goto :goto_0

    .line 12
    :cond_1
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->endTransaction()V

    .line 13
    :cond_2
    new-instance p1, Ljava/text/SimpleDateFormat;

    invoke-direct {p1, v1}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;)V

    .line 14
    invoke-static {}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->access$200()Lorg/apache/log4j/Logger;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "loop end, time="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    new-instance v2, Ljava/util/Date;

    invoke-direct {v2}, Ljava/util/Date;-><init>()V

    invoke-virtual {v2}, Ljava/util/Date;->getTime()J

    move-result-wide v2

    iget-object v5, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->mHandle:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;

    iget-object v5, v5, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;->beginTime:Ljava/util/Date;

    invoke-virtual {v5}, Ljava/util/Date;->getTime()J

    move-result-wide v5

    sub-long/2addr v2, v5

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    invoke-virtual {p1, v2}, Ljava/text/Format;->format(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " :"

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 15
    invoke-static {}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->access$200()Lorg/apache/log4j/Logger;

    move-result-object p1

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "   needdelete counts="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->mHandle:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;

    iget-object v1, v1, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;->needToBeDelete:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 16
    invoke-static {}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->access$200()Lorg/apache/log4j/Logger;

    move-result-object p1

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "   success counts="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->mHandle:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;

    iget v1, v1, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;->successCount:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 17
    invoke-static {}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->access$200()Lorg/apache/log4j/Logger;

    move-result-object p1

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "   failed counts="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->mHandle:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;

    iget v1, v1, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;->deleteCount:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 18
    invoke-static {}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->access$200()Lorg/apache/log4j/Logger;

    move-result-object p1

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "   backToDb counts="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->mHandle:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;

    iget v1, v1, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;->backToDbCount:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    const/4 p1, 0x0

    .line 19
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->mHandle:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;

    goto/16 :goto_4

    .line 20
    :pswitch_2
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->mHandle:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;

    iget v0, p1, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;->concurrentCount:I

    .line 21
    iget v1, p1, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;->currentPos:I

    add-int v6, v1, v0

    iget v7, p1, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;->size:I

    if-le v6, v7, :cond_3

    sub-int v0, v7, v1

    .line 22
    :cond_3
    iput v5, p1, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;->concurrentFinishedCount:I

    .line 23
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->mPolicy:Lcom/auraudio/music/smartplayer/analysis/IStatisticalPolicy;

    if-nez p1, :cond_4

    .line 24
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->myHandler:Landroid/os/Handler;

    invoke-virtual {p1, v3}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    goto/16 :goto_4

    .line 25
    :cond_4
    invoke-interface {p1, v0, v1}, Lcom/auraudio/music/smartplayer/analysis/IStatisticalPolicy;->getRecords(II)Ljava/util/List;

    move-result-object p1

    .line 26
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v1

    .line 27
    invoke-static {}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->access$200()Lorg/apache/log4j/Logger;

    move-result-object v6

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "EVENT_SYNCHRONIZE_LOOP, listSize = "

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v7}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    if-nez v1, :cond_5

    .line 28
    invoke-static {}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->access$200()Lorg/apache/log4j/Logger;

    move-result-object p1

    const-string v0, "stop synchronize because of empty list. "

    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 29
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->myHandler:Landroid/os/Handler;

    invoke-virtual {p1, v2, v5, v5}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    return v4

    .line 30
    :cond_5
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_6

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;

    .line 31
    invoke-static {}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->access$200()Lorg/apache/log4j/Logger;

    move-result-object v7

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "EVENT_SYNCHRONIZE_LOOP : audio="

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {v6}, Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;->getId()Ljava/lang/Long;

    move-result-object v9

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7, v8}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 32
    iget-object v7, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->mExecRequestPool:Ljava/util/concurrent/ThreadPoolExecutor;

    new-instance v8, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor;

    iget-object v9, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->this$0:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;

    invoke-direct {v8, v9, v6}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor;-><init>(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;)V

    invoke-virtual {v7, v8}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    goto :goto_1

    :cond_6
    const-wide/16 v6, 0x64

    .line 33
    :try_start_0
    invoke-static {v6, v7}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception p1

    .line 34
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 35
    :goto_2
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->mHandle:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;

    iget p1, p1, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;->concurrentFinishedCount:I

    if-eq p1, v0, :cond_7

    iget-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->mExecRequestPool:Ljava/util/concurrent/ThreadPoolExecutor;

    invoke-virtual {p1}, Ljava/util/concurrent/ThreadPoolExecutor;->getActiveCount()I

    move-result p1

    if-eqz p1, :cond_7

    .line 36
    invoke-static {}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->access$200()Lorg/apache/log4j/Logger;

    move-result-object p1

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "active_count = "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v7, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->mHandle:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;

    iget v7, v7, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;->concurrentFinishedCount:I

    sub-int v7, v0, v7

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {p1, v6}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    const-wide/16 v6, 0x1f4

    .line 37
    :try_start_1
    invoke-static {v6, v7}, Ljava/lang/Thread;->sleep(J)V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_2

    :catch_1
    move-exception p1

    .line 38
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    goto :goto_2

    .line 39
    :cond_7
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->mHandle:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;

    iget v0, p1, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;->currentPos:I

    add-int/2addr v0, v1

    iput v0, p1, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;->currentPos:I

    .line 40
    iget p1, p1, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;->size:I

    if-ge v0, p1, :cond_8

    .line 41
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->myHandler:Landroid/os/Handler;

    invoke-virtual {p1, v3}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    goto/16 :goto_4

    .line 42
    :cond_8
    invoke-static {}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->access$200()Lorg/apache/log4j/Logger;

    move-result-object p1

    const-string v0, "stop synchronize because of reaching the end. "

    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 43
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->myHandler:Landroid/os/Handler;

    invoke-virtual {p1, v2, v5, v5}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    goto/16 :goto_4

    .line 44
    :pswitch_3
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->mHandle:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;

    if-eqz p1, :cond_9

    goto/16 :goto_4

    .line 45
    :cond_9
    new-instance p1, Ljava/util/Date;

    invoke-direct {p1}, Ljava/util/Date;-><init>()V

    .line 46
    new-instance v0, Ljava/text/SimpleDateFormat;

    invoke-direct {v0, v1}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;)V

    .line 47
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->mLastSynchronizeTime:Ljava/util/Date;

    const-string v2, "mLastSynchronizeTime = "

    if-eqz v1, :cond_a

    invoke-virtual {p1}, Ljava/util/Date;->getTime()J

    move-result-wide v6

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->mLastSynchronizeTime:Ljava/util/Date;

    invoke-virtual {v1}, Ljava/util/Date;->getTime()J

    move-result-wide v8

    sub-long/2addr v6, v8

    const-wide/32 v8, 0x5265c00

    cmp-long v1, v6, v8

    if-gez v1, :cond_a

    .line 48
    invoke-static {}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->access$200()Lorg/apache/log4j/Logger;

    move-result-object v1

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->mLastSynchronizeTime:Ljava/util/Date;

    invoke-virtual {v0, v2}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 49
    invoke-static {}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->access$200()Lorg/apache/log4j/Logger;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "now = "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 50
    :cond_a
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->mLastSynchronizeTime:Ljava/util/Date;

    if-eqz v1, :cond_b

    .line 51
    invoke-static {}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->access$200()Lorg/apache/log4j/Logger;

    move-result-object v1

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->mLastSynchronizeTime:Ljava/util/Date;

    invoke-virtual {v0, v2}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 52
    :cond_b
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->mPolicy:Lcom/auraudio/music/smartplayer/analysis/IStatisticalPolicy;

    if-nez v0, :cond_c

    goto/16 :goto_4

    .line 53
    :cond_c
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->mLastSynchronizeTime:Ljava/util/Date;

    .line 54
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    move-result-object p1

    const-string v0, "sum_pref"

    invoke-virtual {p1, v0, v5}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p1

    .line 55
    invoke-interface {p1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    .line 56
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->mLastSynchronizeTime:Ljava/util/Date;

    invoke-virtual {v0}, Ljava/util/Date;->getTime()J

    move-result-wide v0

    const-string v2, "LastSynchronizeTime"

    invoke-interface {p1, v2, v0, v1}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 57
    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 58
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->mPolicy:Lcom/auraudio/music/smartplayer/analysis/IStatisticalPolicy;

    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/analysis/IStatisticalPolicy;->getRecordCounts()I

    move-result p1

    .line 59
    invoke-static {}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->access$200()Lorg/apache/log4j/Logger;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "EVENT_SYNCHRONIZE_LOOP_START, count="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 60
    new-instance v0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->this$0:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->mLastSynchronizeTime:Ljava/util/Date;

    invoke-direct {v0, v1, v2, p1}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;-><init>(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;Ljava/util/Date;I)V

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->mHandle:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;

    .line 61
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->myHandler:Landroid/os/Handler;

    invoke-virtual {p1, v3}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    goto/16 :goto_4

    .line 62
    :pswitch_4
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast p1, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizEvent;

    .line 63
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizEvent;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    if-eqz p1, :cond_11

    .line 64
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->mPolicy:Lcom/auraudio/music/smartplayer/analysis/IStatisticalPolicy;

    if-nez v0, :cond_d

    goto/16 :goto_4

    .line 65
    :cond_d
    invoke-static {}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->access$200()Lorg/apache/log4j/Logger;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "EVENT_ADD_AUDIO_COUNT :  audio="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 66
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->mPolicy:Lcom/auraudio/music/smartplayer/analysis/IStatisticalPolicy;

    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/analysis/IStatisticalPolicy;->createRecord(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;

    move-result-object v0

    .line 67
    iget-boolean v1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->mIsInWifi:Z

    if-eqz v1, :cond_e

    iget-boolean v1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->mSendInPlan:Z

    if-nez v1, :cond_e

    .line 68
    new-instance p1, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$UnblockRequestExecutor;

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->this$0:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;

    invoke-direct {p1, v1, v0}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$UnblockRequestExecutor;-><init>(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;)V

    .line 69
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$RequestExecutor;->run()V

    goto :goto_4

    .line 70
    :cond_e
    invoke-static {}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->access$200()Lorg/apache/log4j/Logger;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "No Wifi or mSendInPlan is true, , save "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " to db."

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Lorg/apache/log4j/Category;->warn(Ljava/lang/Object;)V

    .line 71
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->this$0:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;

    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->access$500(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;)V

    goto :goto_4

    .line 72
    :pswitch_5
    iget p1, p1, Landroid/os/Message;->arg1:I

    if-ne p1, v4, :cond_f

    const/4 p1, 0x1

    goto :goto_3

    :cond_f
    const/4 p1, 0x0

    :goto_3
    if-eqz p1, :cond_10

    .line 73
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->mIsInWifi:Z

    if-nez v0, :cond_10

    .line 74
    invoke-static {}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->access$200()Lorg/apache/log4j/Logger;

    move-result-object p1

    const-string v0, "network changed to wifi, begin sync"

    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 75
    iput-boolean v4, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->mIsInWifi:Z

    .line 76
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->myHandler:Landroid/os/Handler;

    const/4 v0, 0x3

    invoke-virtual {p1, v0}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    goto :goto_4

    :cond_10
    if-nez p1, :cond_11

    .line 77
    iget-boolean p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->mIsInWifi:Z

    if-eqz p1, :cond_11

    .line 78
    invoke-static {}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->access$200()Lorg/apache/log4j/Logger;

    move-result-object p1

    const-string v0, "stop synchronize because of not in wifi."

    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 79
    iput-boolean v5, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->mIsInWifi:Z

    .line 80
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->myHandler:Landroid/os/Handler;

    invoke-virtual {p1, v3}, Landroid/os/Handler;->removeMessages(I)V

    .line 81
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->mHandle:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;

    if-eqz p1, :cond_11

    .line 82
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->myHandler:Landroid/os/Handler;

    invoke-virtual {p1, v2, v5, v5}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    :cond_11
    :goto_4
    return v4

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public networkChanged(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->myHandler:Landroid/os/Handler;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-virtual {v0, v2, p1, v1}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onLooperPrepared()V
    .locals 2

    .line 1
    new-instance v0, Landroid/os/Handler;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1, p0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->myHandler:Landroid/os/Handler;

    .line 11
    .line 12
    monitor-enter p0

    .line 13
    const/4 v0, 0x1

    .line 14
    :try_start_0
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->mRunning:Z

    .line 15
    .line 16
    invoke-virtual {p0}, Ljava/lang/Object;->notifyAll()V

    .line 17
    .line 18
    .line 19
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    invoke-static {}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->access$200()Lorg/apache/log4j/Logger;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const-string v1, "SynchronizeThread started."

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :catchall_0
    move-exception v0

    .line 31
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 32
    throw v0
.end method

.method public requestAddDacInfo(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->myHandler:Landroid/os/Handler;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v7, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$AddDacEventInfo;

    .line 7
    .line 8
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->this$0:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;

    .line 9
    .line 10
    move-object v1, v7

    .line 11
    move-object v3, p1

    .line 12
    move-object v4, p2

    .line 13
    move v5, p3

    .line 14
    move-object v6, p4

    .line 15
    invoke-direct/range {v1 .. v6}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$AddDacEventInfo;-><init>(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const/4 p1, 0x6

    .line 19
    invoke-virtual {v0, p1, v7}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public requestUpdateAudioCount(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->myHandler:Landroid/os/Handler;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v1, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizEvent;

    .line 7
    .line 8
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->this$0:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;

    .line 9
    .line 10
    invoke-direct {v1, v2, p1}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizEvent;-><init>(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 11
    .line 12
    .line 13
    const/4 p1, 0x2

    .line 14
    invoke-virtual {v0, p1, v1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 19
    .line 20
    .line 21
    return-void
.end method
