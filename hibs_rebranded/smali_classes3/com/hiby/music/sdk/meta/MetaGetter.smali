.class public Lcom/hiby/music/sdk/meta/MetaGetter;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hiby/music/sdk/meta/MetaGetter$InstanceHolder;,
        Lcom/hiby/music/sdk/meta/MetaGetter$IPersists;,
        Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;,
        Lcom/hiby/music/sdk/meta/MetaGetter$IMetaGetCallback;
    }
.end annotation


# static fields
.field private static final LOCAL_FILE_META_ENABLED:Z = false


# instance fields
.field private cachedMediaInfo:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/hiby/music/sdk/MediaInfo;",
            ">;"
        }
    .end annotation
.end field

.field private isTaskQueueLooping:Z

.field private lastMediaInfo:Lcom/hiby/music/sdk/MediaInfo;

.field private metaGetCallbacks:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/hiby/music/sdk/meta/MetaGetter$IMetaGetCallback;",
            ">;"
        }
    .end annotation
.end field

.field private persistsImpl:Lcom/hiby/music/sdk/meta/MetaGetter$IPersists;

.field private taskQueue:Ljava/util/concurrent/ArrayBlockingQueue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ArrayBlockingQueue<",
            "Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;",
            ">;"
        }
    .end annotation
.end field

.field private thread:Ljava/lang/Thread;


# direct methods
.method private constructor <init>()V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, Lcom/hiby/music/sdk/meta/MetaGetter;->cachedMediaInfo:Ljava/util/Map;

    .line 4
    new-instance v0, Ljava/util/concurrent/ArrayBlockingQueue;

    const/16 v1, 0x64

    invoke-direct {v0, v1}, Ljava/util/concurrent/ArrayBlockingQueue;-><init>(I)V

    iput-object v0, p0, Lcom/hiby/music/sdk/meta/MetaGetter;->taskQueue:Ljava/util/concurrent/ArrayBlockingQueue;

    .line 5
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/hiby/music/sdk/meta/MetaGetter;->metaGetCallbacks:Ljava/util/List;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/hiby/music/sdk/meta/MetaGetter$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/hiby/music/sdk/meta/MetaGetter;-><init>()V

    return-void
.end method

.method public static synthetic a(Lcom/hiby/music/sdk/meta/MetaGetter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/hiby/music/sdk/meta/MetaGetter;->lambda$doLoopQueue$0()V

    return-void
.end method

.method public static synthetic access$1002(Lcom/hiby/music/sdk/meta/MetaGetter;Lcom/hiby/music/sdk/MediaInfo;)Lcom/hiby/music/sdk/MediaInfo;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/sdk/meta/MetaGetter;->lastMediaInfo:Lcom/hiby/music/sdk/MediaInfo;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$200(Lcom/hiby/music/sdk/meta/MetaGetter;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/hiby/music/sdk/meta/MetaGetter;->handleUri(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$900(Lcom/hiby/music/sdk/meta/MetaGetter;)Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/music/sdk/meta/MetaGetter;->cachedMediaInfo:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method private callMetaGetCallbacksFailed(Ljava/lang/Throwable;Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/meta/MetaGetter;->metaGetCallbacks:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/hiby/music/sdk/meta/MetaGetter$IMetaGetCallback;

    .line 18
    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-interface {v1, p1, p2}, Lcom/hiby/music/sdk/meta/MetaGetter$IMetaGetCallback;->onFailed(Ljava/lang/Throwable;Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    return-void
.end method

.method private callMetaGetCallbacksSuccess(Lcom/hiby/music/sdk/MediaInfo;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/meta/MetaGetter;->metaGetCallbacks:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/hiby/music/sdk/meta/MetaGetter$IMetaGetCallback;

    .line 18
    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    :try_start_0
    invoke-interface {v1, p1}, Lcom/hiby/music/sdk/meta/MetaGetter$IMetaGetCallback;->onSuccess(Lcom/hiby/music/sdk/MediaInfo;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catch_0
    move-exception v1

    .line 27
    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    return-void
.end method

.method public static canMeta(Ljava/lang/String;)Z
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/hiby/music/sdk/meta/MetaGetter;->isSmbProxyUrl(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-static {p0}, Lcom/hiby/music/sdk/meta/MetaGetter;->isOneDriveUrl(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    invoke-static {p0}, Lcom/hiby/music/sdk/meta/MetaGetter;->isCloud189Url(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    invoke-static {p0}, Lcom/hiby/music/sdk/meta/MetaGetter;->isInternalIPUrl(Ljava/lang/String;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    invoke-static {p0}, Lcom/hiby/music/sdk/meta/MetaGetter;->isBaiduUrl(Ljava/lang/String;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_1

    .line 30
    .line 31
    invoke-static {p0}, Lcom/hiby/music/sdk/meta/MetaGetter;->isCustomOnlineUrl(Ljava/lang/String;)Z

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    if-eqz p0, :cond_0

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 p0, 0x0

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 41
    :goto_1
    return p0
.end method

.method private doLoopQueue()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/meta/MetaGetter;->thread:Ljava/lang/Thread;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    iput-boolean v1, p0, Lcom/hiby/music/sdk/meta/MetaGetter;->isTaskQueueLooping:Z

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 9
    .line 10
    .line 11
    :cond_0
    new-instance v0, Ljava/lang/Thread;

    .line 12
    .line 13
    new-instance v1, Lcom/hiby/music/sdk/meta/a;

    .line 14
    .line 15
    invoke-direct {v1, p0}, Lcom/hiby/music/sdk/meta/a;-><init>(Lcom/hiby/music/sdk/meta/MetaGetter;)V

    .line 16
    .line 17
    .line 18
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Lcom/hiby/music/sdk/meta/MetaGetter;->thread:Ljava/lang/Thread;

    .line 22
    .line 23
    const-string v1, "metaGetter_thread"

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/Thread;->setName(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/hiby/music/sdk/meta/MetaGetter;->thread:Ljava/lang/Thread;

    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method private exists(Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/meta/MetaGetter;->taskQueue:Ljava/util/concurrent/ArrayBlockingQueue;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/ArrayBlockingQueue;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;

    .line 18
    .line 19
    invoke-static {v1}, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->access$300(Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-static {p1}, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->access$300(Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_0

    .line 32
    .line 33
    const/4 p1, 0x1

    .line 34
    return p1

    .line 35
    :cond_1
    const/4 p1, 0x0

    .line 36
    return p1
.end method

.method public static getInstance()Lcom/hiby/music/sdk/meta/MetaGetter;
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/meta/MetaGetter$InstanceHolder;->access$100()Lcom/hiby/music/sdk/meta/MetaGetter;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private getObjectAttr(Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;I)V
    .locals 5

    .line 1
    const-string v0, " 00"

    .line 2
    .line 3
    if-lez p2, :cond_7

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->allowRetry()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    goto/16 :goto_2

    .line 12
    .line 13
    :cond_0
    invoke-static {p1}, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->access$300(Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {v1}, Lcom/hiby/music/sdk/meta/MetaGetter;->isLocalFile(Ljava/lang/String;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    const/4 v2, 0x1

    .line 22
    if-eqz v1, :cond_2

    .line 23
    .line 24
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-instance v3, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 31
    .line 32
    .line 33
    const-string v4, "meta"

    .line 34
    .line 35
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-static {p1}, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->access$300(Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    invoke-virtual {v1, v3}, Lcom/hiby/music/sdk/SmartAv;->getObjectAttr(Ljava/lang/String;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    instance-of v3, v1, Lcom/hiby/music/sdk/MediaInfo;

    .line 54
    .line 55
    if-eqz v3, :cond_1

    .line 56
    .line 57
    check-cast v1, Lcom/hiby/music/sdk/MediaInfo;

    .line 58
    .line 59
    invoke-static {p1}, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->access$300(Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    const/4 v4, 0x0

    .line 64
    invoke-static {v1, v3, v4}, Lcom/hiby/music/sdk/MediaMetaProvider;->fix(Lcom/hiby/music/sdk/MediaInfo;Ljava/lang/String;Z)Lcom/hiby/music/sdk/MediaInfo;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    goto :goto_0

    .line 69
    :cond_1
    const/4 v1, 0x0

    .line 70
    goto :goto_0

    .line 71
    :cond_2
    invoke-static {p1}, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->access$300(Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    const/4 v3, 0x2

    .line 76
    invoke-static {v1, v3, v2}, Lcom/hiby/music/sdk/MediaMetaProvider;->nativeGetObjectAttr(Ljava/lang/String;IZ)Lcom/hiby/music/sdk/MediaInfo;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    :goto_0
    invoke-static {p1}, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->access$400(Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;)Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask$IGetMediaInfo;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    if-eqz v3, :cond_3

    .line 85
    .line 86
    invoke-static {p1}, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->access$400(Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;)Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask$IGetMediaInfo;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    invoke-static {p1}, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->access$300(Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    invoke-interface {v1, v3}, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask$IGetMediaInfo;->getMediaInfo(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    :cond_3
    if-eqz v1, :cond_6

    .line 99
    .line 100
    :try_start_0
    iget-object p2, v1, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 101
    .line 102
    invoke-virtual {p2, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 103
    .line 104
    .line 105
    move-result p2

    .line 106
    if-eqz p2, :cond_4

    .line 107
    .line 108
    iget-object p2, v1, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 109
    .line 110
    const-string v3, "/"

    .line 111
    .line 112
    invoke-virtual {p2, v3}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 113
    .line 114
    .line 115
    move-result v3

    .line 116
    add-int/2addr v3, v2

    .line 117
    iget-object v2, v1, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 118
    .line 119
    invoke-virtual {v2, v0}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 120
    .line 121
    .line 122
    move-result v0

    .line 123
    invoke-virtual {p2, v3, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object p2

    .line 127
    iput-object p2, v1, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 128
    .line 129
    goto :goto_1

    .line 130
    :catch_0
    move-exception p2

    .line 131
    invoke-virtual {p2}, Ljava/lang/Throwable;->printStackTrace()V

    .line 132
    .line 133
    .line 134
    :cond_4
    :goto_1
    invoke-static {p1}, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->access$300(Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object p2

    .line 138
    iput-object p2, v1, Lcom/hiby/music/sdk/MediaInfo;->uri:Ljava/lang/String;

    .line 139
    .line 140
    iget-object p2, p0, Lcom/hiby/music/sdk/meta/MetaGetter;->persistsImpl:Lcom/hiby/music/sdk/meta/MetaGetter$IPersists;

    .line 141
    .line 142
    if-eqz p2, :cond_5

    .line 143
    .line 144
    invoke-interface {p2, v1}, Lcom/hiby/music/sdk/meta/MetaGetter$IPersists;->save(Lcom/hiby/music/sdk/MediaInfo;)Z

    .line 145
    .line 146
    .line 147
    :cond_5
    invoke-direct {p0, v1}, Lcom/hiby/music/sdk/meta/MetaGetter;->callMetaGetCallbacksSuccess(Lcom/hiby/music/sdk/MediaInfo;)V

    .line 148
    .line 149
    .line 150
    invoke-static {p1}, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->access$500(Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;)Lcom/hiby/music/sdk/meta/MetaGetter$IMetaGetCallback;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    invoke-interface {p1, v1}, Lcom/hiby/music/sdk/meta/MetaGetter$IMetaGetCallback;->onSuccess(Lcom/hiby/music/sdk/MediaInfo;)V

    .line 155
    .line 156
    .line 157
    return-void

    .line 158
    :cond_6
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 159
    .line 160
    .line 161
    move-result-wide v0

    .line 162
    invoke-static {p1, v0, v1}, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->access$602(Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;J)J

    .line 163
    .line 164
    .line 165
    invoke-static {p1}, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->access$708(Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;)I

    .line 166
    .line 167
    .line 168
    new-instance v0, Ljava/lang/RuntimeException;

    .line 169
    .line 170
    const-string v1, "err"

    .line 171
    .line 172
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    invoke-static {p1}, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->access$500(Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;)Lcom/hiby/music/sdk/meta/MetaGetter$IMetaGetCallback;

    .line 176
    .line 177
    .line 178
    move-result-object v1

    .line 179
    invoke-interface {v1, v0, p1}, Lcom/hiby/music/sdk/meta/MetaGetter$IMetaGetCallback;->onFailed(Ljava/lang/Throwable;Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;)V

    .line 180
    .line 181
    .line 182
    invoke-direct {p0, v0, p1}, Lcom/hiby/music/sdk/meta/MetaGetter;->callMetaGetCallbacksFailed(Ljava/lang/Throwable;Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {p1}, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->allowRetry()Z

    .line 186
    .line 187
    .line 188
    move-result v0

    .line 189
    if-eqz v0, :cond_7

    .line 190
    .line 191
    sub-int/2addr p2, v2

    .line 192
    invoke-direct {p0, p1, p2}, Lcom/hiby/music/sdk/meta/MetaGetter;->getObjectAttr(Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;I)V

    .line 193
    .line 194
    .line 195
    :cond_7
    :goto_2
    return-void
.end method

.method private handleUri(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer;->getCurrentPlayingUri()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {p1}, Lcom/hiby/music/sdk/meta/MetaGetter;->canMeta(Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/DatabaseImpl;->getInstance()Lcom/hiby/music/sdk/DatabaseImpl;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/DatabaseImpl;->getMetaMediaInfo(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-direct {p0, v0}, Lcom/hiby/music/sdk/meta/MetaGetter;->callMetaGetCallbacksSuccess(Lcom/hiby/music/sdk/MediaInfo;)V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, Lcom/hiby/music/sdk/meta/MetaGetter;->lastMediaInfo:Lcom/hiby/music/sdk/MediaInfo;

    .line 30
    .line 31
    return-void

    .line 32
    :cond_1
    new-instance v0, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;

    .line 33
    .line 34
    const/4 v1, 0x0

    .line 35
    invoke-direct {v0, p1, v1}, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;-><init>(Ljava/lang/String;Z)V

    .line 36
    .line 37
    .line 38
    const/4 p1, 0x0

    .line 39
    invoke-virtual {p0, v0, p1}, Lcom/hiby/music/sdk/meta/MetaGetter;->put(Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;Lcom/hiby/music/sdk/meta/MetaGetter$IMetaGetCallback;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public static isBaiduUrl(Ljava/lang/String;)Z
    .locals 1

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    const-string v0, "https://pcs.baidu.com/"

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    :goto_0
    return p0
.end method

.method public static isCloud189Url(Ljava/lang/String;)Z
    .locals 1

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    const-string v0, "cloud189"

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const-string v0, "cloud.189"

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-eqz p0, :cond_1

    .line 18
    .line 19
    :cond_0
    const/4 p0, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    const/4 p0, 0x0

    .line 22
    :goto_0
    return p0
.end method

.method public static isCustomOnlineUrl(Ljava/lang/String;)Z
    .locals 1

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    const-string v0, "[common]http://"

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    :goto_0
    return p0
.end method

.method public static isInternalIPUrl(Ljava/lang/String;)Z
    .locals 2

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    :try_start_0
    invoke-static {p0}, Lcom/hiby/music/sdk/meta/MetaGetter;->isLocalFile(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-static {p0}, Lcom/hiby/music/sdk/meta/MetaGetter;->isOneDriveUrl(Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    invoke-static {p0}, Lcom/hiby/music/sdk/meta/MetaGetter;->isSmbProxyUrl(Ljava/lang/String;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    const-string v0, "^((http://)|(\\[common\\]http://))(\\d{1,3}.\\d{1,3}.\\d{1,3}.\\d{1,3})"

    .line 22
    .line 23
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->find()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_0

    .line 36
    .line 37
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->groupCount()I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    invoke-virtual {p0, v0}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    new-instance v0, Ljava/lang/StringBuilder;

    .line 46
    .line 47
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 48
    .line 49
    .line 50
    const-string v1, "ip:"

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-static {v0}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    invoke-static {p0}, Lcom/hiby/music/sdk/util/IPUtil;->isInternalIp(Ljava/lang/String;)Z

    .line 66
    .line 67
    .line 68
    move-result p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 69
    return p0

    .line 70
    :catch_0
    move-exception p0

    .line 71
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 72
    .line 73
    .line 74
    :cond_0
    const/4 p0, 0x0

    .line 75
    return p0
.end method

.method public static isLocalFile(Ljava/lang/String;)Z
    .locals 1

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    const-string v0, "/storage"

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const-string v0, "file://"

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-eqz p0, :cond_1

    .line 18
    .line 19
    :cond_0
    const/4 p0, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    const/4 p0, 0x0

    .line 22
    :goto_0
    return p0
.end method

.method public static isOneDriveUrl(Ljava/lang/String;)Z
    .locals 1

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    const-string v0, "https://public.dm.files"

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    :goto_0
    return p0
.end method

.method public static isSmbProxyUrl(Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/hiby/music/sdk/net/smb/SmbUtils;->isSmbProxyUrl(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private synthetic lambda$doLoopQueue$0()V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/hiby/music/sdk/meta/MetaGetter;->isTaskQueueLooping:Z

    .line 3
    .line 4
    :goto_0
    iget-boolean v0, p0, Lcom/hiby/music/sdk/meta/MetaGetter;->isTaskQueueLooping:Z

    .line 5
    .line 6
    if-eqz v0, :cond_6

    .line 7
    .line 8
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Ljava/lang/Thread;->isInterrupted()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_6

    .line 17
    .line 18
    :try_start_0
    iget-object v0, p0, Lcom/hiby/music/sdk/meta/MetaGetter;->taskQueue:Ljava/util/concurrent/ArrayBlockingQueue;

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/util/concurrent/ArrayBlockingQueue;->take()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;

    .line 25
    .line 26
    if-nez v0, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-static {v0}, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->access$1100(Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-nez v1, :cond_1

    .line 34
    .line 35
    invoke-static {}, Lcom/hiby/music/sdk/DatabaseImpl;->getInstance()Lcom/hiby/music/sdk/DatabaseImpl;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-static {v0}, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->access$300(Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {v1, v2}, Lcom/hiby/music/sdk/DatabaseImpl;->getMetaMediaInfo(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    if-eqz v1, :cond_1

    .line 48
    .line 49
    invoke-static {v0}, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->access$300(Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    iput-object v2, v1, Lcom/hiby/music/sdk/MediaInfo;->uri:Ljava/lang/String;

    .line 54
    .line 55
    invoke-direct {p0, v1}, Lcom/hiby/music/sdk/meta/MetaGetter;->callMetaGetCallbacksSuccess(Lcom/hiby/music/sdk/MediaInfo;)V

    .line 56
    .line 57
    .line 58
    invoke-static {v0}, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->access$500(Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;)Lcom/hiby/music/sdk/meta/MetaGetter$IMetaGetCallback;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-interface {v0, v1}, Lcom/hiby/music/sdk/meta/MetaGetter$IMetaGetCallback;->onSuccess(Lcom/hiby/music/sdk/MediaInfo;)V

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :catch_0
    move-exception v0

    .line 67
    goto :goto_1

    .line 68
    :catch_1
    move-exception v0

    .line 69
    goto :goto_2

    .line 70
    :cond_1
    const-wide/16 v1, 0x3e8

    .line 71
    .line 72
    invoke-static {v1, v2}, Landroid/os/SystemClock;->sleep(J)V

    .line 73
    .line 74
    .line 75
    :cond_2
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-virtual {v1}, Lcom/hiby/music/sdk/MediaPlayer;->isPlaying()Z

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    if-nez v1, :cond_3

    .line 84
    .line 85
    invoke-static {v0}, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->access$1200(Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;)Z

    .line 86
    .line 87
    .line 88
    move-result v1

    .line 89
    if-eqz v1, :cond_4

    .line 90
    .line 91
    :cond_3
    const/4 v1, 0x2

    .line 92
    invoke-direct {p0, v0, v1}, Lcom/hiby/music/sdk/meta/MetaGetter;->getObjectAttr(Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;I)V

    .line 93
    .line 94
    .line 95
    :cond_4
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-virtual {v1}, Lcom/hiby/music/sdk/MediaPlayer;->isPlaying()Z

    .line 100
    .line 101
    .line 102
    move-result v1

    .line 103
    if-nez v1, :cond_5

    .line 104
    .line 105
    invoke-static {v0}, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->access$1200(Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;)Z

    .line 106
    .line 107
    .line 108
    move-result v1

    .line 109
    if-eqz v1, :cond_2

    .line 110
    .line 111
    :cond_5
    const-wide/16 v0, 0x64

    .line 112
    .line 113
    invoke-static {v0, v1}, Landroid/os/SystemClock;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 114
    .line 115
    .line 116
    goto :goto_0

    .line 117
    :goto_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 118
    .line 119
    .line 120
    goto :goto_0

    .line 121
    :goto_2
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 122
    .line 123
    .line 124
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 129
    .line 130
    .line 131
    goto :goto_0

    .line 132
    :cond_6
    return-void
.end method


# virtual methods
.method public addMetaGetCallback(Lcom/hiby/music/sdk/meta/MetaGetter$IMetaGetCallback;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/meta/MetaGetter;->metaGetCallbacks:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/hiby/music/sdk/meta/MetaGetter;->metaGetCallbacks:Ljava/util/List;

    .line 11
    .line 12
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public cacheMediaInfo(Ljava/lang/String;Lcom/hiby/music/sdk/MediaInfo;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/meta/MetaGetter;->cachedMediaInfo:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public dispose()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/hiby/music/sdk/meta/MetaGetter;->isTaskQueueLooping:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/hiby/music/sdk/meta/MetaGetter;->thread:Ljava/lang/Thread;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 9
    .line 10
    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Lcom/hiby/music/sdk/meta/MetaGetter;->thread:Ljava/lang/Thread;

    .line 13
    .line 14
    return-void
.end method

.method public getCachedMediaInfo(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/meta/MetaGetter;->cachedMediaInfo:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/hiby/music/sdk/MediaInfo;

    .line 8
    .line 9
    return-object p1
.end method

.method public getLastMediaInfo()Lcom/hiby/music/sdk/MediaInfo;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/meta/MetaGetter;->lastMediaInfo:Lcom/hiby/music/sdk/MediaInfo;

    .line 2
    .line 3
    return-object v0
.end method

.method public init(Lcom/hiby/music/sdk/meta/MetaGetter$IPersists;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/hiby/music/sdk/meta/MetaGetter;->persistsImpl:Lcom/hiby/music/sdk/meta/MetaGetter$IPersists;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/hiby/music/sdk/meta/MetaGetter;->doLoopQueue()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    new-instance v0, Lcom/hiby/music/sdk/meta/MetaGetter$1;

    .line 11
    .line 12
    invoke-direct {v0, p0}, Lcom/hiby/music/sdk/meta/MetaGetter$1;-><init>(Lcom/hiby/music/sdk/meta/MetaGetter;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, Lcom/hiby/music/sdk/MediaPlayer;->addMediaEventListener(Lcom/hiby/music/sdk/MediaPlayer$MediaEventListener;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public put(Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;Lcom/hiby/music/sdk/meta/MetaGetter$IMetaGetCallback;)V
    .locals 5

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hiby/music/sdk/meta/MetaGetter;->taskQueue:Ljava/util/concurrent/ArrayBlockingQueue;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/ArrayBlockingQueue;->clear()V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->access$800(Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;)J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    const-wide/16 v2, 0x0

    .line 11
    .line 12
    cmp-long v4, v0, v2

    .line 13
    .line 14
    if-nez v4, :cond_0

    .line 15
    .line 16
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 17
    .line 18
    .line 19
    move-result-wide v0

    .line 20
    invoke-static {p1, v0, v1}, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->access$802(Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;J)J

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :catch_0
    move-exception p1

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    :goto_0
    new-instance v0, Lcom/hiby/music/sdk/meta/MetaGetter$2;

    .line 27
    .line 28
    invoke-direct {v0, p0, p2}, Lcom/hiby/music/sdk/meta/MetaGetter$2;-><init>(Lcom/hiby/music/sdk/meta/MetaGetter;Lcom/hiby/music/sdk/meta/MetaGetter$IMetaGetCallback;)V

    .line 29
    .line 30
    .line 31
    invoke-static {p1, v0}, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->access$502(Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;Lcom/hiby/music/sdk/meta/MetaGetter$IMetaGetCallback;)Lcom/hiby/music/sdk/meta/MetaGetter$IMetaGetCallback;

    .line 32
    .line 33
    .line 34
    iget-object p2, p0, Lcom/hiby/music/sdk/meta/MetaGetter;->taskQueue:Ljava/util/concurrent/ArrayBlockingQueue;

    .line 35
    .line 36
    invoke-virtual {p2, p1}, Ljava/util/concurrent/ArrayBlockingQueue;->put(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    .line 38
    .line 39
    goto :goto_2

    .line 40
    :goto_1
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 41
    .line 42
    .line 43
    :goto_2
    return-void
.end method

.method public removeMetaGetCallback(Lcom/hiby/music/sdk/meta/MetaGetter$IMetaGetCallback;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/meta/MetaGetter;->metaGetCallbacks:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method
