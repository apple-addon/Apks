.class public Lcom/auraudio/music/dingfang/libdownload/core/DownloadFutureTask;
.super Ljava/util/concurrent/FutureTask;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Comparable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/util/concurrent/FutureTask<",
        "Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRunnable;",
        ">;",
        "Ljava/lang/Comparable<",
        "Lcom/auraudio/music/dingfang/libdownload/core/DownloadFutureTask;",
        ">;"
    }
.end annotation


# instance fields
.field private final runnable:Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRunnable;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRunnable;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Ljava/util/concurrent/FutureTask;-><init>(Ljava/lang/Runnable;Ljava/lang/Object;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lcom/auraudio/music/dingfang/libdownload/core/DownloadFutureTask;->runnable:Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRunnable;

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public compareTo(Lcom/auraudio/music/dingfang/libdownload/core/DownloadFutureTask;)I
    .locals 3

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/core/DownloadFutureTask;->runnable:Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRunnable;

    iget-object v1, v0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRunnable;->priority:Lcom/auraudio/music/dingfang/libdownload/Downloader$Priority;

    .line 3
    iget-object p1, p1, Lcom/auraudio/music/dingfang/libdownload/core/DownloadFutureTask;->runnable:Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRunnable;

    iget-object v2, p1, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRunnable;->priority:Lcom/auraudio/music/dingfang/libdownload/Downloader$Priority;

    if-ne v1, v2, :cond_0

    .line 4
    iget v0, v0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRunnable;->sequence:I

    iget p1, p1, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRunnable;->sequence:I

    sub-int/2addr v0, p1

    goto :goto_0

    :cond_0
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    sub-int v0, p1, v0

    :goto_0
    return v0
.end method

.method public bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/dingfang/libdownload/core/DownloadFutureTask;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/dingfang/libdownload/core/DownloadFutureTask;->compareTo(Lcom/auraudio/music/dingfang/libdownload/core/DownloadFutureTask;)I

    move-result p1

    return p1
.end method
