.class public Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private connectTimeout:I

.field private dirPath:Ljava/lang/String;

.field private downloadId:I

.field private downloadedBytes:J

.field private failReason:Ljava/lang/String;

.field private fileName:Ljava/lang/String;

.field private future:Ljava/util/concurrent/Future;

.field private headerMap:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field

.field private onDownloadListener:Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;

.field private onRequestStatusChangedListener:Lcom/auraudio/music/dingfang/libdownload/Downloader$OnRequestStatusChangedListener;

.field private priority:Lcom/auraudio/music/dingfang/libdownload/Downloader$Priority;

.field private readTimeout:I

.field private sequenceNumber:I

.field private status:Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

.field private tag:Ljava/lang/Object;

.field private totalBytes:J

.field private url:Ljava/lang/String;

.field private userAgent:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->url:Ljava/lang/String;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->url:Ljava/lang/String;

    .line 7
    .line 8
    iget-object v0, p1, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->dirPath:Ljava/lang/String;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->dirPath:Ljava/lang/String;

    .line 11
    .line 12
    iget-object v0, p1, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->fileName:Ljava/lang/String;

    .line 13
    .line 14
    iput-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->fileName:Ljava/lang/String;

    .line 15
    .line 16
    iget-object v0, p1, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->headerMap:Ljava/util/HashMap;

    .line 17
    .line 18
    iput-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->headerMap:Ljava/util/HashMap;

    .line 19
    .line 20
    iget-object v0, p1, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->priority:Lcom/auraudio/music/dingfang/libdownload/Downloader$Priority;

    .line 21
    .line 22
    iput-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->priority:Lcom/auraudio/music/dingfang/libdownload/Downloader$Priority;

    .line 23
    .line 24
    iget-object v0, p1, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->tag:Ljava/lang/Object;

    .line 25
    .line 26
    iput-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->tag:Ljava/lang/Object;

    .line 27
    .line 28
    iget v0, p1, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->readTimeout:I

    .line 29
    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getReadTimeoutFromConfig()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    :goto_0
    iput v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->readTimeout:I

    .line 38
    .line 39
    iget v0, p1, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->connectTimeout:I

    .line 40
    .line 41
    if-eqz v0, :cond_1

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getConnectTimeoutFromConfig()I

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    :goto_1
    iput v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->connectTimeout:I

    .line 49
    .line 50
    iget-object v0, p1, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->userAgent:Ljava/lang/String;

    .line 51
    .line 52
    iput-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->userAgent:Ljava/lang/String;

    .line 53
    .line 54
    iget v0, p1, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->downloadId:I

    .line 55
    .line 56
    iput v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->downloadId:I

    .line 57
    .line 58
    iget-object p1, p1, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->status:Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 59
    .line 60
    iput-object p1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->status:Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 61
    .line 62
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->lambda$deliverPauseEvent$3()V

    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->lambda$deliverStartEvent$2()V

    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->lambda$deliverError$0(Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;)V

    return-void
.end method

.method public static synthetic d(Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->lambda$deliverCancelEvent$4()V

    return-void
.end method

.method private deliverCancelEvent()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getInstance()Lcom/auraudio/music/dingfang/libdownload/core/Core;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getExecutorSupplier()Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;->forMainThreadTasks()Ljava/util/concurrent/Executor;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v1, Lcom/auraudio/music/dingfang/libdownload/request/d;

    .line 14
    .line 15
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/libdownload/request/d;-><init>(Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method private destroy()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->onDownloadListener:Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;

    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e(Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->lambda$deliverSuccess$1()V

    return-void
.end method

.method private finish()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->destroy()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;->getInstance()Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0, p0}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;->finish(Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private getConnectTimeoutFromConfig()I
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->getInstance()Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->getConnectTimeout()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method private getReadTimeoutFromConfig()I
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->getInstance()Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->getReadTimeout()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method private synthetic lambda$deliverCancelEvent$4()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->onDownloadListener:Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->downloadId:I

    .line 6
    .line 7
    invoke-interface {v0, v1}, Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;->onCancel(I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->getInstance()Lcom/auraudio/music/dingfang/libdownload/Downloader;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget v1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->downloadId:I

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->notifyOnCancel(I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private synthetic lambda$deliverError$0(Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->onDownloadListener:Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->downloadId:I

    .line 6
    .line 7
    invoke-interface {v0, v1, p1}, Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;->onError(ILcom/auraudio/music/dingfang/libdownload/Downloader$Error;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->getInstance()Lcom/auraudio/music/dingfang/libdownload/Downloader;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget v1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->downloadId:I

    .line 15
    .line 16
    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->notifyOnError(ILcom/auraudio/music/dingfang/libdownload/Downloader$Error;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private synthetic lambda$deliverPauseEvent$3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->onDownloadListener:Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->downloadId:I

    .line 6
    .line 7
    invoke-interface {v0, v1}, Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;->onPause(I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->getInstance()Lcom/auraudio/music/dingfang/libdownload/Downloader;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget v1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->downloadId:I

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->notifyOnPause(I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private synthetic lambda$deliverStartEvent$2()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->onDownloadListener:Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->downloadId:I

    .line 6
    .line 7
    invoke-interface {v0, v1}, Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;->onStartOrResume(I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->getInstance()Lcom/auraudio/music/dingfang/libdownload/Downloader;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget v1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->downloadId:I

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->notifyOnStartOrResume(I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private synthetic lambda$deliverSuccess$1()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->onDownloadListener:Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->downloadId:I

    .line 6
    .line 7
    iget-object v2, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->dirPath:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v3, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->fileName:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v4, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->url:Ljava/lang/String;

    .line 12
    .line 13
    invoke-interface {v0, v1, v2, v3, v4}, Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;->onDownloadComplete(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->getInstance()Lcom/auraudio/music/dingfang/libdownload/Downloader;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget v1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->downloadId:I

    .line 21
    .line 22
    iget-object v2, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->dirPath:Ljava/lang/String;

    .line 23
    .line 24
    iget-object v3, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->fileName:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v4, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->url:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {v0, v1, v2, v3, v4}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->notifyOnDownloadComplete(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->finish()V

    .line 32
    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public cancel()V
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;->CANCELLED:Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->setStatus(Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->future:Ljava/util/concurrent/Future;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-interface {v0, v1}, Ljava/util/concurrent/Future;->cancel(Z)Z

    .line 12
    .line 13
    .line 14
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->deliverCancelEvent()V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->dirPath:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->fileName:Ljava/lang/String;

    .line 20
    .line 21
    invoke-static {v0, v1}, Lcom/auraudio/music/dingfang/libdownload/util/Utils;->getTempPath(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget v1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->downloadId:I

    .line 26
    .line 27
    invoke-static {v0, v1}, Lcom/auraudio/music/dingfang/libdownload/util/Utils;->deleteTempFileAndDatabaseEntryInBackground(Ljava/lang/String;I)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public deliverError(Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->status:Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 2
    .line 3
    sget-object v1, Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;->CANCELLED:Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    sget-object v0, Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;->FAILED:Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->setStatus(Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;)V

    .line 10
    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getInstance()Lcom/auraudio/music/dingfang/libdownload/core/Core;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getExecutorSupplier()Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-interface {v0}, Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;->forMainThreadTasks()Ljava/util/concurrent/Executor;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    new-instance v1, Lcom/auraudio/music/dingfang/libdownload/request/e;

    .line 25
    .line 26
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/dingfang/libdownload/request/e;-><init>(Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;)V

    .line 27
    .line 28
    .line 29
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 30
    .line 31
    .line 32
    if-eqz p1, :cond_0

    .line 33
    .line 34
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;->getDownloadErrorMessage()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iput-object p1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->failReason:Ljava/lang/String;

    .line 39
    .line 40
    :cond_0
    return-void
.end method

.method public deliverPauseEvent()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->status:Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 2
    .line 3
    sget-object v1, Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;->CANCELLED:Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getInstance()Lcom/auraudio/music/dingfang/libdownload/core/Core;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getExecutorSupplier()Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0}, Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;->forMainThreadTasks()Ljava/util/concurrent/Executor;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    new-instance v1, Lcom/auraudio/music/dingfang/libdownload/request/c;

    .line 20
    .line 21
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/libdownload/request/c;-><init>(Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)V

    .line 22
    .line 23
    .line 24
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method public deliverStartEvent()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->status:Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 2
    .line 3
    sget-object v1, Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;->CANCELLED:Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getInstance()Lcom/auraudio/music/dingfang/libdownload/core/Core;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getExecutorSupplier()Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0}, Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;->forMainThreadTasks()Ljava/util/concurrent/Executor;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    new-instance v1, Lcom/auraudio/music/dingfang/libdownload/request/a;

    .line 20
    .line 21
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/libdownload/request/a;-><init>(Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)V

    .line 22
    .line 23
    .line 24
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method public deliverSuccess()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->status:Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 2
    .line 3
    sget-object v1, Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;->CANCELLED:Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    sget-object v0, Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;->COMPLETED:Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->setStatus(Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;)V

    .line 10
    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getInstance()Lcom/auraudio/music/dingfang/libdownload/core/Core;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getExecutorSupplier()Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-interface {v0}, Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;->forMainThreadTasks()Ljava/util/concurrent/Executor;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    new-instance v1, Lcom/auraudio/music/dingfang/libdownload/request/b;

    .line 25
    .line 26
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/libdownload/request/b;-><init>(Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)V

    .line 27
    .line 28
    .line 29
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void
.end method

.method public executeSync()Lcom/auraudio/music/dingfang/libdownload/Downloader$Response;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->url:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->dirPath:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->fileName:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/dingfang/libdownload/util/Utils;->getUniqueId(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iput v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->downloadId:I

    .line 12
    .line 13
    new-instance v0, Lcom/auraudio/music/dingfang/libdownload/internal/SynchronousCall;

    .line 14
    .line 15
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/libdownload/internal/SynchronousCall;-><init>(Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/internal/SynchronousCall;->execute()Lcom/auraudio/music/dingfang/libdownload/Downloader$Response;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method

.method public getConnectTimeout()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->connectTimeout:I

    .line 2
    .line 3
    return v0
.end method

.method public getDirPath()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->dirPath:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDownloadId()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->downloadId:I

    .line 2
    .line 3
    return v0
.end method

.method public getDownloadedBytes()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->downloadedBytes:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getFailReason()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->failReason:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getFileName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->fileName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getFuture()Ljava/util/concurrent/Future;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->future:Ljava/util/concurrent/Future;

    .line 2
    .line 3
    return-object v0
.end method

.method public getHeaders()Ljava/util/HashMap;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->headerMap:Ljava/util/HashMap;

    .line 2
    .line 3
    return-object v0
.end method

.method public getOnDownloadListener()Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->onDownloadListener:Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPriority()Lcom/auraudio/music/dingfang/libdownload/Downloader$Priority;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->priority:Lcom/auraudio/music/dingfang/libdownload/Downloader$Priority;

    .line 2
    .line 3
    return-object v0
.end method

.method public getReadTimeout()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->readTimeout:I

    .line 2
    .line 3
    return v0
.end method

.method public getSequenceNumber()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->sequenceNumber:I

    .line 2
    .line 3
    return v0
.end method

.method public getStatus()Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->status:Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTag()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->tag:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTotalBytes()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->totalBytes:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getUrl()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getUserAgent()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->userAgent:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->getInstance()Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->getUserAgent()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->userAgent:Ljava/lang/String;

    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->userAgent:Ljava/lang/String;

    .line 16
    .line 17
    return-object v0
.end method

.method public setConnectTimeout(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->connectTimeout:I

    .line 2
    .line 3
    return-void
.end method

.method public setDirPath(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->dirPath:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setDownloadId(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->downloadId:I

    .line 2
    .line 3
    return-void
.end method

.method public setDownloadedBytes(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->downloadedBytes:J

    .line 2
    .line 3
    return-void
.end method

.method public setFailReason(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->failReason:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setFileName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->fileName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setFuture(Ljava/util/concurrent/Future;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->future:Ljava/util/concurrent/Future;

    .line 2
    .line 3
    return-void
.end method

.method public setOnRequestChangedListener(Lcom/auraudio/music/dingfang/libdownload/Downloader$OnRequestStatusChangedListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->onRequestStatusChangedListener:Lcom/auraudio/music/dingfang/libdownload/Downloader$OnRequestStatusChangedListener;

    .line 2
    .line 3
    return-void
.end method

.method public setPriority(Lcom/auraudio/music/dingfang/libdownload/Downloader$Priority;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->priority:Lcom/auraudio/music/dingfang/libdownload/Downloader$Priority;

    .line 2
    .line 3
    return-void
.end method

.method public setReadTimeout(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->readTimeout:I

    .line 2
    .line 3
    return-void
.end method

.method public setSequenceNumber(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->sequenceNumber:I

    .line 2
    .line 3
    return-void
.end method

.method public setStatus(Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->status:Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->onRequestStatusChangedListener:Lcom/auraudio/music/dingfang/libdownload/Downloader$OnRequestStatusChangedListener;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->downloadId:I

    .line 8
    .line 9
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-interface {p1, v0, p0}, Lcom/auraudio/music/dingfang/libdownload/Downloader$OnRequestStatusChangedListener;->onStatusChanged(Ljava/lang/Integer;Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public setTag(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->tag:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public setTotalBytes(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->totalBytes:J

    .line 2
    .line 3
    return-void
.end method

.method public setUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setUserAgent(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->userAgent:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public start(Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;)I
    .locals 2

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->onDownloadListener:Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;

    .line 2
    .line 3
    iget p1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->downloadId:I

    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->url:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->dirPath:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->fileName:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {p1, v0, v1}, Lcom/auraudio/music/dingfang/libdownload/util/Utils;->getUniqueId(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    iput p1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->downloadId:I

    .line 18
    .line 19
    :cond_0
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;->getInstance()Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1, p0}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;->addRequest(Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)V

    .line 24
    .line 25
    .line 26
    iget p1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->downloadId:I

    .line 27
    .line 28
    return p1
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "DownloadRequest{priority="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->priority:Lcom/auraudio/music/dingfang/libdownload/Downloader$Priority;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, ", tag="

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->tag:Ljava/lang/Object;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v1, ", url=\'"

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->url:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const/16 v1, 0x27

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string v2, ", dirPath=\'"

    .line 42
    .line 43
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    iget-object v2, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->dirPath:Ljava/lang/String;

    .line 47
    .line 48
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string v2, ", fileName=\'"

    .line 55
    .line 56
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    iget-object v2, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->fileName:Ljava/lang/String;

    .line 60
    .line 61
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    const-string v2, ", sequenceNumber="

    .line 68
    .line 69
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    iget v2, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->sequenceNumber:I

    .line 73
    .line 74
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    const-string v2, ", future="

    .line 78
    .line 79
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    iget-object v2, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->future:Ljava/util/concurrent/Future;

    .line 83
    .line 84
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    const-string v2, ", downloadedBytes="

    .line 88
    .line 89
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    iget-wide v2, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->downloadedBytes:J

    .line 93
    .line 94
    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    const-string v2, ", totalBytes="

    .line 98
    .line 99
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    iget-wide v2, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->totalBytes:J

    .line 103
    .line 104
    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    const-string v2, ", readTimeout="

    .line 108
    .line 109
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    iget v2, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->readTimeout:I

    .line 113
    .line 114
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    const-string v2, ", connectTimeout="

    .line 118
    .line 119
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    iget v2, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->connectTimeout:I

    .line 123
    .line 124
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    const-string v2, ", userAgent=\'"

    .line 128
    .line 129
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    iget-object v2, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->userAgent:Ljava/lang/String;

    .line 133
    .line 134
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    const-string v2, ", onDownloadListener="

    .line 141
    .line 142
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    iget-object v2, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->onDownloadListener:Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;

    .line 146
    .line 147
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    const-string v2, ", downloadId="

    .line 151
    .line 152
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    iget v2, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->downloadId:I

    .line 156
    .line 157
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    const-string v2, ", headerMap="

    .line 161
    .line 162
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 163
    .line 164
    .line 165
    iget-object v2, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->headerMap:Ljava/util/HashMap;

    .line 166
    .line 167
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    const-string v2, ", status="

    .line 171
    .line 172
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    iget-object v2, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->status:Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 176
    .line 177
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 178
    .line 179
    .line 180
    const-string v2, ", failReason=\'"

    .line 181
    .line 182
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 183
    .line 184
    .line 185
    iget-object v2, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->failReason:Ljava/lang/String;

    .line 186
    .line 187
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 188
    .line 189
    .line 190
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 191
    .line 192
    .line 193
    const-string v1, ", onRequestChangedListener="

    .line 194
    .line 195
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->onRequestStatusChangedListener:Lcom/auraudio/music/dingfang/libdownload/Downloader$OnRequestStatusChangedListener;

    .line 199
    .line 200
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 201
    .line 202
    .line 203
    const/16 v1, 0x7d

    .line 204
    .line 205
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 206
    .line 207
    .line 208
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v0

    .line 212
    return-object v0
.end method
