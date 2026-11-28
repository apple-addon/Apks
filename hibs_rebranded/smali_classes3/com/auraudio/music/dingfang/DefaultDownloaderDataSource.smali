.class public Lcom/auraudio/music/dingfang/DefaultDownloaderDataSource;
.super Lcom/auraudio/music/dingfang/DownloadingAdapter3$DataSource;
.source "SourceFile"


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DataSource;-><init>(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static newDownloadTaskInfo(Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getTag()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->setTag(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getUrl()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->setUrl(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getDirPath()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->setDirPath(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getFileName()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->setFileName(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getDownloadedBytes()J

    .line 35
    .line 36
    .line 37
    move-result-wide v1

    .line 38
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->setDownloadedBytes(J)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getTotalBytes()J

    .line 42
    .line 43
    .line 44
    move-result-wide v1

    .line 45
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->setTotalBytes(J)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getDownloadId()I

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->setDownloadId(I)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getStatus()Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->setStatus(Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getFailReason()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    invoke-virtual {v0, p0}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->setFailReason(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    return-object v0
.end method


# virtual methods
.method public cancel(I)Z
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->getInstance()Lcom/auraudio/music/dingfang/libdownload/Downloader;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->cancel(I)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public initData()Ljava/util/Map;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->getInstance()Lcom/auraudio/music/dingfang/libdownload/Downloader;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->getDownloadRequests()Ljava/util/Map;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Ljava/util/concurrent/ConcurrentHashMap;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_0

    .line 27
    .line 28
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    check-cast v2, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 33
    .line 34
    invoke-virtual {v2}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getDownloadId()I

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    invoke-static {v2}, Lcom/auraudio/music/dingfang/DefaultDownloaderDataSource;->newDownloadTaskInfo(Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    return-object v1
.end method

.method public pause(I)Z
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->getInstance()Lcom/auraudio/music/dingfang/libdownload/Downloader;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->pause(I)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public restart(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)Z
    .locals 6

    .line 1
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->getInstance()Lcom/auraudio/music/dingfang/libdownload/Downloader;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->getTag()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->getUrl()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->getDirPath()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->getFileName()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->getDownloadId()I

    .line 22
    .line 23
    .line 24
    move-result v5

    .line 25
    invoke-virtual/range {v0 .. v5}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->restart(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    return p1
.end method

.method public resume(I)Z
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->getInstance()Lcom/auraudio/music/dingfang/libdownload/Downloader;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->resume(I)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method
