.class public Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRunnable;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final priority:Lcom/auraudio/music/dingfang/libdownload/Downloader$Priority;

.field public final request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

.field public final sequence:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRunnable;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getPriority()Lcom/auraudio/music/dingfang/libdownload/Downloader$Priority;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRunnable;->priority:Lcom/auraudio/music/dingfang/libdownload/Downloader$Priority;

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getSequenceNumber()I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    iput p1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRunnable;->sequence:I

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRunnable;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->create(Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->run()Lcom/auraudio/music/dingfang/libdownload/Downloader$Response;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/Downloader$Response;->isSuccessful()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRunnable;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->deliverSuccess()V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/Downloader$Response;->isPaused()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRunnable;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->deliverPauseEvent()V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/Downloader$Response;->getError()Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    if-eqz v1, :cond_2

    .line 40
    .line 41
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRunnable;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 42
    .line 43
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/Downloader$Response;->getError()Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v1, v0}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->deliverError(Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;)V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/Downloader$Response;->isCancelled()Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-nez v0, :cond_3

    .line 56
    .line 57
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRunnable;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 58
    .line 59
    new-instance v1, Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;

    .line 60
    .line 61
    invoke-direct {v1}, Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;-><init>()V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->deliverError(Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;)V

    .line 65
    .line 66
    .line 67
    :cond_3
    :goto_0
    return-void
.end method
