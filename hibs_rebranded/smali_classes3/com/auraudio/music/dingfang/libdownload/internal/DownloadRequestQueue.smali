.class public Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue$InstanceHolder;
    }
.end annotation


# instance fields
.field private final currentRequestMap:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;",
            ">;"
        }
    .end annotation
.end field

.field private onRequestStatusChangedListener:Lcom/auraudio/music/dingfang/libdownload/Downloader$OnRequestStatusChangedListener;

.field private final sequenceGenerator:Ljava/util/concurrent/atomic/AtomicInteger;


# direct methods
.method private constructor <init>()V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Lcom/auraudio/music/dingfang/libdownload/internal/a;

    invoke-direct {v0}, Lcom/auraudio/music/dingfang/libdownload/internal/a;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;->onRequestStatusChangedListener:Lcom/auraudio/music/dingfang/libdownload/Downloader$OnRequestStatusChangedListener;

    .line 4
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;->currentRequestMap:Ljava/util/Map;

    .line 5
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;->sequenceGenerator:Ljava/util/concurrent/atomic/AtomicInteger;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;-><init>()V

    return-void
.end method

.method public static synthetic a(Ljava/lang/Integer;Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;->lambda$new$0(Ljava/lang/Integer;Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)V

    return-void
.end method

.method private cancelAndRemoveFromMap(Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)Z
    .locals 2

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->cancel()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;->currentRequestMap:Ljava/util/Map;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getDownloadId()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-interface {v0, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->getInstance()Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->getConfig()Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;->isDatabaseEnabled()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->getInstance()Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->getDbHelper()Lcom/auraudio/music/dingfang/libdownload/db/DbHelper;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getDownloadId()I

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    invoke-interface {v0, v1}, Lcom/auraudio/music/dingfang/libdownload/db/DbHelper;->remove(I)V

    .line 46
    .line 47
    .line 48
    :cond_0
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->getInstance()Lcom/auraudio/music/dingfang/libdownload/Downloader;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getDownloadId()I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->notifyOnCancel(I)V

    .line 57
    .line 58
    .line 59
    :cond_1
    if-eqz p1, :cond_2

    .line 60
    .line 61
    const/4 p1, 0x1

    .line 62
    goto :goto_0

    .line 63
    :cond_2
    const/4 p1, 0x0

    .line 64
    :goto_0
    return p1
.end method

.method private createAndInsertNewModel(Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;Ljava/lang/String;J)V
    .locals 2

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;->removeRequestFromDatabase(Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getDownloadId()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;->setId(I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getUrl()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;->setUrl(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, p2}, Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;->setETag(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getDirPath()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    invoke-virtual {v0, p2}, Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;->setDirPath(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getFileName()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    invoke-virtual {v0, p2}, Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;->setFileName(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getDownloadedBytes()J

    .line 41
    .line 42
    .line 43
    move-result-wide p1

    .line 44
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;->setDownloadedBytes(J)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, p3, p4}, Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;->setTotalBytes(J)V

    .line 48
    .line 49
    .line 50
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 51
    .line 52
    .line 53
    move-result-wide p1

    .line 54
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;->setLastModifiedAt(J)V

    .line 55
    .line 56
    .line 57
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->getInstance()Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->getDbHelper()Lcom/auraudio/music/dingfang/libdownload/db/DbHelper;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-interface {p1, v0}, Lcom/auraudio/music/dingfang/libdownload/db/DbHelper;->insert(Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;)V

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method public static getInstance()Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue$InstanceHolder;->instance:Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;

    .line 2
    .line 3
    return-object v0
.end method

.method private getSequenceNumber()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;->sequenceGenerator:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public static initialize()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;->getInstance()Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static synthetic lambda$new$0(Ljava/lang/Integer;Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->getInstance()Lcom/auraudio/music/dingfang/libdownload/Downloader;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->getOnRequestChangedListener()Lcom/auraudio/music/dingfang/libdownload/Downloader$OnRequestStatusChangedListener;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {v0, p0, p1}, Lcom/auraudio/music/dingfang/libdownload/Downloader$OnRequestStatusChangedListener;->onStatusChanged(Ljava/lang/Integer;Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method private removeRequestFromDatabase(Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->getInstance()Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->getDbHelper()Lcom/auraudio/music/dingfang/libdownload/db/DbHelper;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getDownloadId()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    invoke-interface {v0, p1}, Lcom/auraudio/music/dingfang/libdownload/db/DbHelper;->remove(I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public addRequest(Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->getInstance()Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->isDebug()Z

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;->currentRequestMap:Ljava/util/Map;

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getDownloadId()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->getInstance()Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->getConfig()Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;->isDatabaseEnabled()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    const-string v0, ""

    .line 36
    .line 37
    const-wide/16 v1, 0x0

    .line 38
    .line 39
    invoke-direct {p0, p1, v0, v1, v2}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;->createAndInsertNewModel(Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;Ljava/lang/String;J)V

    .line 40
    .line 41
    .line 42
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getStatus()Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    sget-object v1, Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;->PAUSED:Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 47
    .line 48
    if-eq v0, v1, :cond_1

    .line 49
    .line 50
    sget-object v0, Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;->QUEUED:Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 51
    .line 52
    invoke-virtual {p1, v0}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->setStatus(Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;)V

    .line 53
    .line 54
    .line 55
    :cond_1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;->getSequenceNumber()I

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    invoke-virtual {p1, v0}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->setSequenceNumber(I)V

    .line 60
    .line 61
    .line 62
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getInstance()Lcom/auraudio/music/dingfang/libdownload/core/Core;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getExecutorSupplier()Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-interface {v0}, Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;->forDownloadTasks()Lcom/auraudio/music/dingfang/libdownload/core/DownloadExecutor;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    new-instance v1, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRunnable;

    .line 75
    .line 76
    invoke-direct {v1, p1}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRunnable;-><init>(Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/libdownload/core/DownloadExecutor;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-virtual {p1, v0}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->setFuture(Ljava/util/concurrent/Future;)V

    .line 84
    .line 85
    .line 86
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;->onRequestStatusChangedListener:Lcom/auraudio/music/dingfang/libdownload/Downloader$OnRequestStatusChangedListener;

    .line 87
    .line 88
    invoke-virtual {p1, v0}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->setOnRequestChangedListener(Lcom/auraudio/music/dingfang/libdownload/Downloader$OnRequestStatusChangedListener;)V

    .line 89
    .line 90
    .line 91
    return-void
.end method

.method public cancel(Ljava/lang/Object;)V
    .locals 4

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;->currentRequestMap:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    .line 4
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 5
    invoke-virtual {v1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getTag()Ljava/lang/Object;

    move-result-object v2

    instance-of v2, v2, Ljava/lang/String;

    if-eqz v2, :cond_1

    instance-of v2, p1, Ljava/lang/String;

    if-eqz v2, :cond_1

    .line 6
    invoke-virtual {v1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getTag()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    .line 7
    move-object v3, p1

    check-cast v3, Ljava/lang/String;

    .line 8
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    .line 9
    invoke-direct {p0, v1}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;->cancelAndRemoveFromMap(Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)Z

    goto :goto_0

    .line 10
    :cond_1
    invoke-virtual {v1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getTag()Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    .line 11
    invoke-direct {p0, v1}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;->cancelAndRemoveFromMap(Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)Z

    goto :goto_0

    :cond_2
    return-void
.end method

.method public cancel(I)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;->currentRequestMap:Ljava/util/Map;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 2
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;->cancelAndRemoveFromMap(Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)Z

    move-result p1

    return p1
.end method

.method public cancelAll()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;->currentRequestMap:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Ljava/util/Map$Entry;

    .line 22
    .line 23
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 28
    .line 29
    invoke-direct {p0, v1}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;->cancelAndRemoveFromMap(Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)Z

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    return-void
.end method

.method public finish(Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;->currentRequestMap:Ljava/util/Map;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getDownloadId()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-interface {v0, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->getInstance()Lcom/auraudio/music/dingfang/libdownload/Downloader;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getDownloadId()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getDirPath()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getFileName()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getUrl()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {v0, v1, v2, v3, p1}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->notifyOnDownloadComplete(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public getCurrentRequestMap()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;->currentRequestMap:Ljava/util/Map;

    .line 2
    .line 3
    return-object v0
.end method

.method public getStatus(I)Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;->currentRequestMap:Ljava/util/Map;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getStatus()Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1

    .line 20
    :cond_0
    sget-object p1, Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;->UNKNOWN:Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 21
    .line 22
    return-object p1
.end method

.method public pause(I)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;->currentRequestMap:Ljava/util/Map;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 12
    .line 13
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->getInstance()Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->isDebug()Z

    .line 18
    .line 19
    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    sget-object v0, Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;->PAUSED:Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 23
    .line 24
    invoke-virtual {p1, v0}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->setStatus(Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    if-eqz p1, :cond_1

    .line 28
    .line 29
    const/4 p1, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const/4 p1, 0x0

    .line 32
    :goto_0
    return p1
.end method

.method public resume(I)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;->currentRequestMap:Ljava/util/Map;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 12
    .line 13
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->getInstance()Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->isDebug()Z

    .line 18
    .line 19
    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    sget-object v0, Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;->QUEUED:Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 23
    .line 24
    invoke-virtual {p1, v0}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->setStatus(Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;)V

    .line 25
    .line 26
    .line 27
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getInstance()Lcom/auraudio/music/dingfang/libdownload/core/Core;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getExecutorSupplier()Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-interface {v0}, Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;->forDownloadTasks()Lcom/auraudio/music/dingfang/libdownload/core/DownloadExecutor;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    new-instance v1, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRunnable;

    .line 40
    .line 41
    invoke-direct {v1, p1}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRunnable;-><init>(Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/libdownload/core/DownloadExecutor;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {p1, v0}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->setFuture(Ljava/util/concurrent/Future;)V

    .line 49
    .line 50
    .line 51
    :cond_0
    if-eqz p1, :cond_1

    .line 52
    .line 53
    const/4 p1, 0x1

    .line 54
    goto :goto_0

    .line 55
    :cond_1
    const/4 p1, 0x0

    .line 56
    :goto_0
    return p1
.end method
