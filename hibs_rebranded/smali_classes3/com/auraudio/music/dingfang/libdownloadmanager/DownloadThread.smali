.class public Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;
.super Ljava/lang/Thread;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;,
        Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;,
        Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$RetryDownload;,
        Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;
    }
.end annotation


# instance fields
.field private mContext:Landroid/content/Context;

.field private mInfo:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;

.field private mOkHttpClient_http:Lokhttp3/OkHttpClient;

.field private mOkHttpClient_https:Lokhttp3/OkHttpClient;

.field private mSystemFacade:Lcom/auraudio/music/dingfang/libdownloadmanager/SystemFacade;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/auraudio/music/dingfang/libdownloadmanager/SystemFacade;Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownloadmanager/OKHttpClientInstance;->getInstance()Lcom/auraudio/music/dingfang/libdownloadmanager/OKHttpClientInstance;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/OKHttpClientInstance;->client_http()Lokhttp3/OkHttpClient;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mOkHttpClient_http:Lokhttp3/OkHttpClient;

    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownloadmanager/OKHttpClientInstance;->getInstance()Lcom/auraudio/music/dingfang/libdownloadmanager/OKHttpClientInstance;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/OKHttpClientInstance;->client_https()Lokhttp3/OkHttpClient;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iput-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mOkHttpClient_https:Lokhttp3/OkHttpClient;

    .line 23
    .line 24
    iput-object p1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mContext:Landroid/content/Context;

    .line 25
    .line 26
    iput-object p2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mSystemFacade:Lcom/auraudio/music/dingfang/libdownloadmanager/SystemFacade;

    .line 27
    .line 28
    iput-object p3, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mInfo:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;

    .line 29
    .line 30
    return-void
.end method

.method public static synthetic access$000(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->sanitizeMimeType(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private addRequestHeaders(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;Lokhttp3/Request$Builder;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mInfo:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->getHeaders()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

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
    check-cast v1, Landroid/util/Pair;

    .line 22
    .line 23
    iget-object v2, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v2, Ljava/lang/String;

    .line 26
    .line 27
    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v1, Ljava/lang/String;

    .line 30
    .line 31
    invoke-virtual {p2, v2, v1}, Lokhttp3/Request$Builder;->addHeader(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    iget-boolean v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;->mContinuingDownload:Z

    .line 36
    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    iget-object v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;->mHeaderETag:Ljava/lang/String;

    .line 40
    .line 41
    if-eqz v0, :cond_1

    .line 42
    .line 43
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mInfo:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;

    .line 44
    .line 45
    iget-object v0, v0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mETag:Ljava/lang/String;

    .line 46
    .line 47
    const-string v1, "If-Match"

    .line 48
    .line 49
    invoke-virtual {p2, v1, v0}, Lokhttp3/Request$Builder;->addHeader(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;

    .line 50
    .line 51
    .line 52
    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 53
    .line 54
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 55
    .line 56
    .line 57
    const-string v1, "bytes="

    .line 58
    .line 59
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    iget p1, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;->mBytesSoFar:I

    .line 63
    .line 64
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    const-string p1, "-"

    .line 68
    .line 69
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    const-string v0, "Range"

    .line 77
    .line 78
    invoke-virtual {p2, v0, p1}, Lokhttp3/Request$Builder;->addHeader(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;

    .line 79
    .line 80
    .line 81
    :cond_2
    return-void
.end method

.method private cannotResume(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;)Z
    .locals 1

    .line 1
    iget v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;->mBytesSoFar:I

    .line 2
    .line 3
    if-lez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mInfo:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;

    .line 6
    .line 7
    iget-boolean v0, v0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mNoIntegrity:Z

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object p1, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;->mHeaderETag:Ljava/lang/String;

    .line 12
    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    :goto_0
    return p1
.end method

.method private checkConnectivity(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mInfo:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->checkCanUseNetwork()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    const/4 v0, 0x1

    .line 8
    if-eq p1, v0, :cond_2

    .line 9
    .line 10
    const/4 v1, 0x3

    .line 11
    const/16 v2, 0xc4

    .line 12
    .line 13
    if-eq p1, v1, :cond_1

    .line 14
    .line 15
    const/4 v0, 0x4

    .line 16
    if-ne p1, v0, :cond_0

    .line 17
    .line 18
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mInfo:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->notifyPauseDueToSize(Z)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/16 v2, 0xc3

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mInfo:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;

    .line 29
    .line 30
    invoke-virtual {v1, v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->notifyPauseDueToSize(Z)V

    .line 31
    .line 32
    .line 33
    :goto_0
    new-instance v0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;

    .line 34
    .line 35
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mInfo:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;

    .line 36
    .line 37
    invoke-virtual {v1, p1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->getLogMessageForNetworkError(I)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-direct {v0, p0, v2, p1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;-><init>(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;ILjava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw v0

    .line 45
    :cond_2
    return-void
.end method

.method private checkPausedOrCanceled(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mInfo:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;

    .line 2
    .line 3
    monitor-enter p1

    .line 4
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mInfo:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;

    .line 5
    .line 6
    iget v1, v0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mControl:I

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    if-eq v1, v2, :cond_1

    .line 10
    .line 11
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    iget p1, v0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mStatus:I

    .line 13
    .line 14
    const/16 v0, 0x1ea

    .line 15
    .line 16
    if-eq p1, v0, :cond_0

    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    new-instance p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;

    .line 20
    .line 21
    const-string v1, "download canceled"

    .line 22
    .line 23
    invoke-direct {p1, p0, v0, v1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;-><init>(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;ILjava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p1

    .line 27
    :catchall_0
    move-exception v0

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    :try_start_1
    new-instance v0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;

    .line 30
    .line 31
    const-string v1, "download paused by owner"

    .line 32
    .line 33
    const/16 v2, 0xc1

    .line 34
    .line 35
    invoke-direct {v0, p0, v2, v1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;-><init>(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;ILjava/lang/String;)V

    .line 36
    .line 37
    .line 38
    throw v0

    .line 39
    :goto_0
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 40
    throw v0
.end method

.method private cleanupDestination(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;I)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->closeDestination(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mFilename:Ljava/lang/String;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-static {p2}, Lcom/auraudio/music/dingfang/libdownloadmanager/Downloads;->isStatusError(I)Z

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    if-eqz p2, :cond_0

    .line 13
    .line 14
    new-instance p2, Ljava/io/File;

    .line 15
    .line 16
    iget-object v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mFilename:Ljava/lang/String;

    .line 17
    .line 18
    invoke-direct {p2, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p2}, Ljava/io/File;->delete()Z

    .line 22
    .line 23
    .line 24
    const/4 p2, 0x0

    .line 25
    iput-object p2, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mFilename:Ljava/lang/String;

    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method private closeDestination(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;)V
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mStream:Ljava/io/FileOutputStream;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/io/FileOutputStream;->close()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mStream:Ljava/io/FileOutputStream;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :catch_0
    move-exception p1

    .line 13
    sget-boolean v0, Lcom/auraudio/music/dingfang/libdownloadmanager/Constants;->LOGV:Z

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    new-instance v0, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    const-string v1, "exception when closing the file after download : "

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    const-string v0, "DownloadManager"

    .line 35
    .line 36
    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    :cond_0
    :goto_0
    return-void
.end method

.method private executeDownload(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;Lokhttp3/Call;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;,
            Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$RetryDownload;,
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/16 v0, 0x1000

    .line 2
    .line 3
    new-array v0, v0, [B

    .line 4
    .line 5
    invoke-direct {p0, p2}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->checkConnectivity(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p3}, Lokhttp3/Call;->execute()Lokhttp3/Response;

    .line 9
    .line 10
    .line 11
    move-result-object p3

    .line 12
    new-instance v1, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    const-string v2, "song download response: "

    .line 18
    .line 19
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    const-string v2, "DownloadManager"

    .line 30
    .line 31
    invoke-static {v2, v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-direct {p0, p2, p1, p3}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->handleExceptionalStatus(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;Lokhttp3/Response;)V

    .line 35
    .line 36
    .line 37
    sget-boolean v1, Lcom/auraudio/music/dingfang/libdownloadmanager/Constants;->LOGV:Z

    .line 38
    .line 39
    if-eqz v1, :cond_0

    .line 40
    .line 41
    new-instance v1, Ljava/lang/StringBuilder;

    .line 42
    .line 43
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 44
    .line 45
    .line 46
    const-string v3, "received response for "

    .line 47
    .line 48
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    iget-object v3, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mInfo:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;

    .line 52
    .line 53
    iget-object v3, v3, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mUri:Ljava/lang/String;

    .line 54
    .line 55
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-static {v2, v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    :cond_0
    invoke-direct {p0, p2, p1, p3}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->processResponseHeaders(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;Lokhttp3/Response;)V

    .line 66
    .line 67
    .line 68
    invoke-direct {p0, p2, p3}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->openResponseEntity(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;Lokhttp3/Response;)Ljava/io/InputStream;

    .line 69
    .line 70
    .line 71
    move-result-object p3

    .line 72
    invoke-direct {p0, p2, p1, v0, p3}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->transferData(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;[BLjava/io/InputStream;)V

    .line 73
    .line 74
    .line 75
    return-void
.end method

.method private finalizeDestinationFile(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->syncDestination(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private getFinalStatusForHttpError(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;)I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mSystemFacade:Lcom/auraudio/music/dingfang/libdownloadmanager/SystemFacade;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers;->isNetworkAvailable(Lcom/auraudio/music/dingfang/libdownloadmanager/SystemFacade;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/16 p1, 0xc3

    .line 10
    .line 11
    return p1

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mInfo:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;

    .line 13
    .line 14
    iget v0, v0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mNumFailed:I

    .line 15
    .line 16
    const/4 v1, 0x5

    .line 17
    if-ge v0, v1, :cond_1

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    iput-boolean v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mCountRetry:Z

    .line 21
    .line 22
    const/16 p1, 0xc2

    .line 23
    .line 24
    return p1

    .line 25
    :cond_1
    const/16 p1, 0x1ef

    .line 26
    .line 27
    return p1
.end method

.method private handleEndOfStream(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;
        }
    .end annotation

    .line 1
    new-instance v0, Landroid/content/ContentValues;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    .line 4
    .line 5
    .line 6
    iget v1, p2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;->mBytesSoFar:I

    .line 7
    .line 8
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const-string v2, "current_bytes"

    .line 13
    .line 14
    invoke-virtual {v0, v2, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 15
    .line 16
    .line 17
    iget-object v1, p2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;->mHeaderContentLength:Ljava/lang/String;

    .line 18
    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    iget v1, p2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;->mBytesSoFar:I

    .line 22
    .line 23
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    const-string v2, "total_bytes"

    .line 28
    .line 29
    invoke-virtual {v0, v2, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 30
    .line 31
    .line 32
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mContext:Landroid/content/Context;

    .line 33
    .line 34
    invoke-virtual {v1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    iget-object v2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mInfo:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;

    .line 39
    .line 40
    invoke-virtual {v2}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->getAllDownloadsUri()Landroid/net/Uri;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    const/4 v3, 0x0

    .line 45
    invoke-virtual {v1, v2, v0, v3, v3}, Landroid/content/ContentResolver;->update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 46
    .line 47
    .line 48
    iget-object v0, p2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;->mHeaderContentLength:Ljava/lang/String;

    .line 49
    .line 50
    if-eqz v0, :cond_2

    .line 51
    .line 52
    iget v1, p2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;->mBytesSoFar:I

    .line 53
    .line 54
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-eq v1, v0, :cond_2

    .line 59
    .line 60
    invoke-direct {p0, p2}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->cannotResume(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;)Z

    .line 61
    .line 62
    .line 63
    move-result p2

    .line 64
    if-eqz p2, :cond_1

    .line 65
    .line 66
    new-instance p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;

    .line 67
    .line 68
    const/16 p2, 0x1e9

    .line 69
    .line 70
    const-string v0, "mismatched content length"

    .line 71
    .line 72
    invoke-direct {p1, p0, p2, v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;-><init>(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;ILjava/lang/String;)V

    .line 73
    .line 74
    .line 75
    throw p1

    .line 76
    :cond_1
    new-instance p2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;

    .line 77
    .line 78
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->getFinalStatusForHttpError(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;)I

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    const-string v0, "closed socket before end of file"

    .line 83
    .line 84
    invoke-direct {p2, p0, p1, v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;-><init>(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;ILjava/lang/String;)V

    .line 85
    .line 86
    .line 87
    throw p2

    .line 88
    :cond_2
    return-void
.end method

.method private handleExceptionalStatus(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;Lokhttp3/Response;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;,
            Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$RetryDownload;
        }
    .end annotation

    .line 1
    invoke-virtual {p3}, Lokhttp3/Response;->code()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v2, "handleExceptionalStatus  -->"

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    const-string v2, "DownloadThread"

    .line 23
    .line 24
    invoke-static {v2, v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const/16 v1, 0x1f7

    .line 28
    .line 29
    if-ne v0, v1, :cond_0

    .line 30
    .line 31
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mInfo:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;

    .line 32
    .line 33
    iget v1, v1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mNumFailed:I

    .line 34
    .line 35
    const/4 v2, 0x5

    .line 36
    if-ge v1, v2, :cond_0

    .line 37
    .line 38
    invoke-direct {p0, p1, p3}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->handleServiceUnavailable(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;Lokhttp3/Response;)V

    .line 39
    .line 40
    .line 41
    :cond_0
    const/16 v1, 0x12d

    .line 42
    .line 43
    if-eq v0, v1, :cond_1

    .line 44
    .line 45
    const/16 v1, 0x12e

    .line 46
    .line 47
    if-eq v0, v1, :cond_1

    .line 48
    .line 49
    const/16 v1, 0x12f

    .line 50
    .line 51
    if-eq v0, v1, :cond_1

    .line 52
    .line 53
    const/16 v1, 0x133

    .line 54
    .line 55
    if-ne v0, v1, :cond_2

    .line 56
    .line 57
    :cond_1
    invoke-direct {p0, p1, p3, v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->handleRedirect(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;Lokhttp3/Response;I)V

    .line 58
    .line 59
    .line 60
    :cond_2
    iget-boolean p3, p2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;->mContinuingDownload:Z

    .line 61
    .line 62
    if-eqz p3, :cond_3

    .line 63
    .line 64
    const/16 p3, 0xce

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_3
    const/16 p3, 0xc8

    .line 68
    .line 69
    :goto_0
    if-eq v0, p3, :cond_5

    .line 70
    .line 71
    iget-object p3, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mContext:Landroid/content/Context;

    .line 72
    .line 73
    invoke-static {p3}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;

    .line 74
    .line 75
    .line 76
    move-result-object p3

    .line 77
    iget-object p3, p3, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->mDownloadManager:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;

    .line 78
    .line 79
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mInfo:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;

    .line 80
    .line 81
    iget-wide v1, v1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mId:J

    .line 82
    .line 83
    invoke-static {p3, v1, v2}, Lcom/auraudio/music/dingfang/download/DownloadQueryHelper;->queryDownloadStatus(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;J)I

    .line 84
    .line 85
    .line 86
    move-result p3

    .line 87
    const/16 v1, 0x8

    .line 88
    .line 89
    if-ne p3, v1, :cond_4

    .line 90
    .line 91
    new-instance p1, Ljava/lang/StringBuilder;

    .line 92
    .line 93
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 94
    .line 95
    .line 96
    const-string p2, "!!!!! Downlaod Task is completed  !!!   -->"

    .line 97
    .line 98
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    const-string p2, "DownlaodThread"

    .line 109
    .line 110
    invoke-static {p2, p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    return-void

    .line 114
    :cond_4
    invoke-direct {p0, p1, p2, v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->handleOtherStatus(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;I)V

    .line 115
    .line 116
    .line 117
    :cond_5
    return-void
.end method

.method private handleOtherStatus(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;I)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;
        }
    .end annotation

    .line 1
    invoke-static {p3}, Lcom/auraudio/music/dingfang/libdownloadmanager/Downloads;->isStatusError(I)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-nez p1, :cond_3

    .line 6
    .line 7
    const/16 p1, 0x12c

    .line 8
    .line 9
    if-lt p3, p1, :cond_1

    .line 10
    .line 11
    const/16 p1, 0x190

    .line 12
    .line 13
    if-lt p3, p1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/16 p1, 0x1ed

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_1
    :goto_0
    iget-boolean p1, p2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;->mContinuingDownload:Z

    .line 20
    .line 21
    if-eqz p1, :cond_2

    .line 22
    .line 23
    const/16 p1, 0xc8

    .line 24
    .line 25
    if-ne p3, p1, :cond_2

    .line 26
    .line 27
    const/16 p1, 0x1e9

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_2
    const/16 p1, 0x1ee

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_3
    move p1, p3

    .line 34
    :goto_1
    new-instance p2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;

    .line 35
    .line 36
    new-instance v0, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 39
    .line 40
    .line 41
    const-string v1, "http error "

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p3

    .line 53
    invoke-direct {p2, p0, p1, p3}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;-><init>(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;ILjava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p2
.end method

.method private handleRedirect(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;Lokhttp3/Response;I)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;,
            Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$RetryDownload;
        }
    .end annotation

    .line 1
    sget-boolean v0, Lcom/auraudio/music/dingfang/libdownloadmanager/Constants;->LOGVV:Z

    .line 2
    .line 3
    const-string v1, "DownloadManager"

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v2, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v3, "got HTTP redirect "

    .line 13
    .line 14
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v2, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    iget v2, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mRedirectCount:I

    .line 28
    .line 29
    const/4 v3, 0x5

    .line 30
    if-ge v2, v3, :cond_5

    .line 31
    .line 32
    const-string v2, "Location"

    .line 33
    .line 34
    invoke-virtual {p2, v2}, Lokhttp3/Response;->header(Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    if-nez p2, :cond_1

    .line 39
    .line 40
    return-void

    .line 41
    :cond_1
    if-eqz v0, :cond_2

    .line 42
    .line 43
    new-instance v0, Ljava/lang/StringBuilder;

    .line 44
    .line 45
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 46
    .line 47
    .line 48
    const-string v2, "Location :"

    .line 49
    .line 50
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-static {v1, v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    :cond_2
    :try_start_0
    new-instance v0, Ljava/net/URI;

    .line 64
    .line 65
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mInfo:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;

    .line 66
    .line 67
    iget-object v1, v1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mUri:Ljava/lang/String;

    .line 68
    .line 69
    invoke-direct {v0, v1}, Ljava/net/URI;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    new-instance v1, Ljava/net/URI;

    .line 73
    .line 74
    invoke-direct {v1, p2}, Ljava/net/URI;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0, v1}, Ljava/net/URI;->resolve(Ljava/net/URI;)Ljava/net/URI;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    invoke-virtual {p2}, Ljava/net/URI;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p2
    :try_end_0
    .catch Ljava/net/URISyntaxException; {:try_start_0 .. :try_end_0} :catch_0

    .line 85
    iget v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mRedirectCount:I

    .line 86
    .line 87
    add-int/lit8 v0, v0, 0x1

    .line 88
    .line 89
    iput v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mRedirectCount:I

    .line 90
    .line 91
    iput-object p2, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mRequestUri:Ljava/lang/String;

    .line 92
    .line 93
    const/16 v0, 0x12d

    .line 94
    .line 95
    if-eq p3, v0, :cond_3

    .line 96
    .line 97
    const/16 v0, 0x12f

    .line 98
    .line 99
    if-ne p3, v0, :cond_4

    .line 100
    .line 101
    :cond_3
    iput-object p2, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mNewUri:Ljava/lang/String;

    .line 102
    .line 103
    :cond_4
    new-instance p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$RetryDownload;

    .line 104
    .line 105
    const/4 p2, 0x0

    .line 106
    invoke-direct {p1, p0, p2}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$RetryDownload;-><init>(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$1;)V

    .line 107
    .line 108
    .line 109
    throw p1

    .line 110
    :catch_0
    sget-boolean p1, Lcom/auraudio/music/dingfang/libdownloadmanager/Constants;->LOGV:Z

    .line 111
    .line 112
    new-instance p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;

    .line 113
    .line 114
    const/16 p2, 0x1ef

    .line 115
    .line 116
    const-string p3, "Couldn\'t resolve redirect URI"

    .line 117
    .line 118
    invoke-direct {p1, p0, p2, p3}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;-><init>(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;ILjava/lang/String;)V

    .line 119
    .line 120
    .line 121
    throw p1

    .line 122
    :cond_5
    new-instance p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;

    .line 123
    .line 124
    const/16 p2, 0x1f1

    .line 125
    .line 126
    const-string p3, "too many redirects"

    .line 127
    .line 128
    invoke-direct {p1, p0, p2, p3}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;-><init>(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;ILjava/lang/String;)V

    .line 129
    .line 130
    .line 131
    throw p1
.end method

.method private handleServiceUnavailable(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;Lokhttp3/Response;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;
        }
    .end annotation

    .line 1
    sget-boolean v0, Lcom/auraudio/music/dingfang/libdownloadmanager/Constants;->LOGVV:Z

    .line 2
    .line 3
    const-string v1, "DownloadManager"

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string v2, "got HTTP response code 503"

    .line 8
    .line 9
    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    const/4 v2, 0x1

    .line 13
    iput-boolean v2, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mCountRetry:Z

    .line 14
    .line 15
    const-string v2, "Retry-After"

    .line 16
    .line 17
    invoke-virtual {p2, v2}, Lokhttp3/Response;->header(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    if-eqz p2, :cond_5

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    :try_start_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    const-string v2, "Retry-After :"

    .line 31
    .line 32
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-static {v1, v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    :cond_1
    invoke-static {p2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 46
    .line 47
    .line 48
    move-result p2

    .line 49
    iput p2, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mRetryAfter:I

    .line 50
    .line 51
    if-ltz p2, :cond_4

    .line 52
    .line 53
    const/16 v0, 0x1e

    .line 54
    .line 55
    if-lt p2, v0, :cond_2

    .line 56
    .line 57
    const v0, 0x15180

    .line 58
    .line 59
    .line 60
    if-le p2, v0, :cond_3

    .line 61
    .line 62
    iput v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mRetryAfter:I

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_2
    iput v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mRetryAfter:I

    .line 66
    .line 67
    :cond_3
    :goto_0
    iget p2, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mRetryAfter:I

    .line 68
    .line 69
    sget-object v0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers;->sRandom:Ljava/util/Random;

    .line 70
    .line 71
    const/16 v1, 0x1f

    .line 72
    .line 73
    invoke-virtual {v0, v1}, Ljava/util/Random;->nextInt(I)I

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    add-int/2addr p2, v0

    .line 78
    mul-int/lit16 p2, p2, 0x3e8

    .line 79
    .line 80
    iput p2, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mRetryAfter:I

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_4
    const/4 p2, 0x0

    .line 84
    iput p2, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mRetryAfter:I
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 85
    .line 86
    :catch_0
    :cond_5
    :goto_1
    new-instance p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;

    .line 87
    .line 88
    const/16 p2, 0xc2

    .line 89
    .line 90
    const-string v0, "got 503 Service Unavailable, will retry later"

    .line 91
    .line 92
    invoke-direct {p1, p0, p2, v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;-><init>(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;ILjava/lang/String;)V

    .line 93
    .line 94
    .line 95
    throw p1
.end method

.method private logNetworkState()V
    .locals 0

    return-void
.end method

.method private notifyDownloadCompleted(IZIZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p7}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->notifyThroughDatabase(IZIZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    new-instance p2, Ljava/lang/StringBuilder;

    .line 5
    .line 6
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 7
    .line 8
    .line 9
    const-string p3, "notifyDownloadCompleted   status  --> "

    .line 10
    .line 11
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    const-string p3, "DownloadThread"

    .line 22
    .line 23
    invoke-static {p3, p2}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-static {p1}, Lcom/auraudio/music/dingfang/libdownloadmanager/Downloads;->isStatusCompleted(I)Z

    .line 27
    .line 28
    .line 29
    move-result p2

    .line 30
    if-eqz p2, :cond_1

    .line 31
    .line 32
    const-string p2, "notifyDownloadCompleted     isStatusCompleted "

    .line 33
    .line 34
    invoke-static {p3, p2}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-direct {p0, p1, p8, p9}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->notifyOtherDownloadComplete(IJ)Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    new-instance p2, Ljava/lang/StringBuilder;

    .line 42
    .line 43
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 44
    .line 45
    .line 46
    const-string p4, "notifyDownloadCompleted     isUse "

    .line 47
    .line 48
    invoke-virtual {p2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    invoke-static {p3, p2}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    if-eqz p1, :cond_0

    .line 62
    .line 63
    return-void

    .line 64
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mInfo:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;

    .line 65
    .line 66
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->sendIntentIfRequested()V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_1
    const/16 p2, 0xc2

    .line 71
    .line 72
    if-ne p1, p2, :cond_2

    .line 73
    .line 74
    const-string p2, "notifyDownloadCompleted    STATUS_WAITING_TO_RETRY "

    .line 75
    .line 76
    invoke-static {p3, p2}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    invoke-direct {p0, p8, p9, p1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->notifyDownloadFailedToRetry(JI)V

    .line 80
    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_2
    invoke-direct {p0, p8, p9, p1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->notifyDownloadFailed(JI)V

    .line 84
    .line 85
    .line 86
    :goto_0
    return-void
.end method

.method private notifyDownloadFailed(JI)V
    .locals 2

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-string v1, "com.auraudio.music.action.DOWNLOAD_COMPLETE"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v1, "extra_download_id"

    .line 9
    .line 10
    invoke-virtual {v0, v1, p1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    .line 11
    .line 12
    .line 13
    const-string p1, "extra_download_status"

    .line 14
    .line 15
    invoke-virtual {v0, p1, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mSystemFacade:Lcom/auraudio/music/dingfang/libdownloadmanager/SystemFacade;

    .line 19
    .line 20
    invoke-interface {p1, v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/SystemFacade;->sendBroadcast(Landroid/content/Intent;)V

    .line 21
    .line 22
    .line 23
    const-string p1, "DownloadThread"

    .line 24
    .line 25
    const-string p2, "notify Download Failed"

    .line 26
    .line 27
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method private notifyDownloadFailedToRetry(JI)V
    .locals 2

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-string v1, "com.auraudio.music.action.DOWNLOAD_RETRY"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v1, "extra_download_id"

    .line 9
    .line 10
    invoke-virtual {v0, v1, p1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    .line 11
    .line 12
    .line 13
    const-string p1, "extra_download_status"

    .line 14
    .line 15
    invoke-virtual {v0, p1, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mSystemFacade:Lcom/auraudio/music/dingfang/libdownloadmanager/SystemFacade;

    .line 19
    .line 20
    invoke-interface {p1, v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/SystemFacade;->sendBroadcast(Landroid/content/Intent;)V

    .line 21
    .line 22
    .line 23
    const-string p1, "DownloadThread"

    .line 24
    .line 25
    const-string p2, "notify Download Failed To Retry"

    .line 26
    .line 27
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method private notifyOtherDownloadComplete(IJ)Z
    .locals 2

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    if-eq p1, v0, :cond_0

    .line 4
    .line 5
    :try_start_0
    new-instance v0, Landroid/content/Intent;

    .line 6
    .line 7
    const-string v1, "com.auraudio.music.action.DOWNLOAD_COMPLETE"

    .line 8
    .line 9
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v1, "extra_download_status"

    .line 13
    .line 14
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 15
    .line 16
    .line 17
    const-string p1, "extra_download_id"

    .line 18
    .line 19
    invoke-virtual {v0, p1, p2, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    .line 20
    .line 21
    .line 22
    const-string p1, "com.auraudio.music"

    .line 23
    .line 24
    invoke-virtual {v0, p1}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mContext:Landroid/content/Context;

    .line 28
    .line 29
    invoke-static {p1}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p1, v0}, LK0/a;->d(Landroid/content/Intent;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :catchall_0
    move-exception p1

    .line 38
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 39
    .line 40
    .line 41
    :goto_0
    const/4 p1, 0x1

    .line 42
    return p1

    .line 43
    :cond_0
    const/4 p1, 0x0

    .line 44
    return p1
.end method

.method private notifyThroughDatabase(IZIZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    new-instance v0, Landroid/content/ContentValues;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const-string v1, "status"

    .line 11
    .line 12
    invoke-virtual {v0, v1, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 13
    .line 14
    .line 15
    const-string p1, "_data"

    .line 16
    .line 17
    invoke-virtual {v0, p1, p5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    if-eqz p6, :cond_0

    .line 21
    .line 22
    const-string p1, "uri"

    .line 23
    .line 24
    invoke-virtual {v0, p1, p6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    const-string p1, "mimetype"

    .line 28
    .line 29
    invoke-virtual {v0, p1, p7}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mSystemFacade:Lcom/auraudio/music/dingfang/libdownloadmanager/SystemFacade;

    .line 33
    .line 34
    invoke-interface {p1}, Lcom/auraudio/music/dingfang/libdownloadmanager/SystemFacade;->currentTimeMillis()J

    .line 35
    .line 36
    .line 37
    move-result-wide p5

    .line 38
    invoke-static {p5, p6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    const-string p5, "lastmod"

    .line 43
    .line 44
    invoke-virtual {v0, p5, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 45
    .line 46
    .line 47
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    const-string p3, "method"

    .line 52
    .line 53
    invoke-virtual {v0, p3, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 54
    .line 55
    .line 56
    const-string p1, "numfailed"

    .line 57
    .line 58
    if-nez p2, :cond_1

    .line 59
    .line 60
    const/4 p2, 0x0

    .line 61
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    invoke-virtual {v0, p1, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_1
    const/4 p2, 0x1

    .line 70
    if-eqz p4, :cond_2

    .line 71
    .line 72
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    invoke-virtual {v0, p1, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_2
    iget-object p3, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mInfo:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;

    .line 81
    .line 82
    iget p3, p3, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mNumFailed:I

    .line 83
    .line 84
    add-int/2addr p3, p2

    .line 85
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 86
    .line 87
    .line 88
    move-result-object p2

    .line 89
    invoke-virtual {v0, p1, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 90
    .line 91
    .line 92
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mContext:Landroid/content/Context;

    .line 93
    .line 94
    invoke-virtual {p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    iget-object p2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mInfo:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;

    .line 99
    .line 100
    invoke-virtual {p2}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->getAllDownloadsUri()Landroid/net/Uri;

    .line 101
    .line 102
    .line 103
    move-result-object p2

    .line 104
    const/4 p3, 0x0

    .line 105
    invoke-virtual {p1, p2, v0, p3, p3}, Landroid/content/ContentResolver;->update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 106
    .line 107
    .line 108
    return-void
.end method

.method private openResponseEntity(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;Lokhttp3/Response;)Ljava/io/InputStream;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Lokhttp3/Response;->body()Lokhttp3/ResponseBody;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lokhttp3/ResponseBody;->byteStream()Ljava/io/InputStream;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method private processResponseHeaders(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;Lokhttp3/Response;)V
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;
        }
    .end annotation

    .line 1
    iget-boolean v0, p2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;->mContinuingDownload:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->readResponseHeaders(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;Lokhttp3/Response;)V

    .line 7
    .line 8
    .line 9
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mContext:Landroid/content/Context;

    .line 10
    .line 11
    iget-object p3, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mInfo:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;

    .line 12
    .line 13
    iget-object v2, p3, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mUri:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v3, p3, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mHint:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v4, p2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;->mHeaderContentDisposition:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v5, p2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;->mHeaderContentLocation:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v6, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mMimeType:Ljava/lang/String;

    .line 22
    .line 23
    iget v7, p3, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mDestination:I

    .line 24
    .line 25
    iget-object p3, p2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;->mHeaderContentLength:Ljava/lang/String;

    .line 26
    .line 27
    if-eqz p3, :cond_1

    .line 28
    .line 29
    invoke-static {p3}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 30
    .line 31
    .line 32
    move-result-wide v8

    .line 33
    goto :goto_0

    .line 34
    :catch_0
    move-exception p1

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    const-wide/16 v8, 0x0

    .line 37
    .line 38
    :goto_0
    iget-object p3, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mInfo:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;

    .line 39
    .line 40
    iget-boolean v10, p3, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mIsPublicApi:Z

    .line 41
    .line 42
    invoke-static/range {v1 .. v10}, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers;->generateSaveFile(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJZ)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p3

    .line 46
    iput-object p3, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mFilename:Ljava/lang/String;
    :try_end_0
    .catch Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$GenerateSaveFileError; {:try_start_0 .. :try_end_0} :catch_0

    .line 47
    .line 48
    :try_start_1
    new-instance p3, Ljava/io/FileOutputStream;

    .line 49
    .line 50
    iget-object v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mFilename:Ljava/lang/String;

    .line 51
    .line 52
    invoke-direct {p3, v0}, Ljava/io/FileOutputStream;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    iput-object p3, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mStream:Ljava/io/FileOutputStream;
    :try_end_1
    .catch Ljava/io/FileNotFoundException; {:try_start_1 .. :try_end_1} :catch_1

    .line 56
    .line 57
    sget-boolean p3, Lcom/auraudio/music/dingfang/libdownloadmanager/Constants;->LOGV:Z

    .line 58
    .line 59
    if-eqz p3, :cond_2

    .line 60
    .line 61
    new-instance p3, Ljava/lang/StringBuilder;

    .line 62
    .line 63
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 64
    .line 65
    .line 66
    const-string v0, "writing "

    .line 67
    .line 68
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mInfo:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;

    .line 72
    .line 73
    iget-object v0, v0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mUri:Ljava/lang/String;

    .line 74
    .line 75
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    const-string v0, " to "

    .line 79
    .line 80
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    iget-object v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mFilename:Ljava/lang/String;

    .line 84
    .line 85
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p3

    .line 92
    const-string v0, "DownloadManager"

    .line 93
    .line 94
    invoke-static {v0, p3}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    :cond_2
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->updateDatabaseFromHeaders(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;)V

    .line 98
    .line 99
    .line 100
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->checkConnectivity(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;)V

    .line 101
    .line 102
    .line 103
    return-void

    .line 104
    :catch_1
    move-exception p1

    .line 105
    new-instance p2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;

    .line 106
    .line 107
    new-instance p3, Ljava/lang/StringBuilder;

    .line 108
    .line 109
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 110
    .line 111
    .line 112
    const-string v0, "while opening destination file: "

    .line 113
    .line 114
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object p3

    .line 128
    const/16 v0, 0x1ec

    .line 129
    .line 130
    invoke-direct {p2, p0, v0, p3, p1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;-><init>(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;ILjava/lang/String;Ljava/lang/Throwable;)V

    .line 131
    .line 132
    .line 133
    throw p2

    .line 134
    :goto_1
    new-instance p2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;

    .line 135
    .line 136
    iget p3, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$GenerateSaveFileError;->mStatus:I

    .line 137
    .line 138
    iget-object p1, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$GenerateSaveFileError;->mMessage:Ljava/lang/String;

    .line 139
    .line 140
    invoke-direct {p2, p0, p3, p1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;-><init>(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;ILjava/lang/String;)V

    .line 141
    .line 142
    .line 143
    throw p2
.end method

.method private readFromResponse(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;[BLjava/io/InputStream;)I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-virtual {p4, p3}, Ljava/io/InputStream;->read([B)I

    .line 2
    .line 3
    .line 4
    move-result p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    return p1

    .line 6
    :catch_0
    move-exception p3

    .line 7
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->logNetworkState()V

    .line 8
    .line 9
    .line 10
    new-instance p4, Landroid/content/ContentValues;

    .line 11
    .line 12
    invoke-direct {p4}, Landroid/content/ContentValues;-><init>()V

    .line 13
    .line 14
    .line 15
    iget v0, p2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;->mBytesSoFar:I

    .line 16
    .line 17
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const-string v1, "current_bytes"

    .line 22
    .line 23
    invoke-virtual {p4, v1, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mContext:Landroid/content/Context;

    .line 27
    .line 28
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mInfo:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;

    .line 33
    .line 34
    invoke-virtual {v1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->getAllDownloadsUri()Landroid/net/Uri;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    const/4 v2, 0x0

    .line 39
    invoke-virtual {v0, v1, p4, v2, v2}, Landroid/content/ContentResolver;->update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 40
    .line 41
    .line 42
    invoke-direct {p0, p2}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->cannotResume(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;)Z

    .line 43
    .line 44
    .line 45
    move-result p2

    .line 46
    const-string p4, "while reading response: "

    .line 47
    .line 48
    if-eqz p2, :cond_0

    .line 49
    .line 50
    new-instance p1, Ljava/lang/StringBuilder;

    .line 51
    .line 52
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {p3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    const-string p2, ", can\'t resume interrupted download with no ETag"

    .line 66
    .line 67
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    new-instance p2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;

    .line 75
    .line 76
    const/16 p4, 0x1e9

    .line 77
    .line 78
    invoke-direct {p2, p0, p4, p1, p3}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;-><init>(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;ILjava/lang/String;Ljava/lang/Throwable;)V

    .line 79
    .line 80
    .line 81
    throw p2

    .line 82
    :cond_0
    new-instance p2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;

    .line 83
    .line 84
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->getFinalStatusForHttpError(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;)I

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    new-instance v0, Ljava/lang/StringBuilder;

    .line 89
    .line 90
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {p3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p4

    .line 100
    invoke-virtual {v0, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p4

    .line 107
    invoke-direct {p2, p0, p1, p4, p3}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;-><init>(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;ILjava/lang/String;Ljava/lang/Throwable;)V

    .line 108
    .line 109
    .line 110
    throw p2
.end method

.method private readResponseHeaders(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;Lokhttp3/Response;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;
        }
    .end annotation

    .line 1
    const-string v0, "Content-Disposition"

    .line 2
    .line 3
    invoke-virtual {p3, v0}, Lokhttp3/Response;->header(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iput-object v0, p2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;->mHeaderContentDisposition:Ljava/lang/String;

    .line 10
    .line 11
    :cond_0
    const-string v0, "Content-Location"

    .line 12
    .line 13
    invoke-virtual {p3, v0}, Lokhttp3/Response;->header(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    iput-object v0, p2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;->mHeaderContentLocation:Ljava/lang/String;

    .line 20
    .line 21
    :cond_1
    iget-object v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mMimeType:Ljava/lang/String;

    .line 22
    .line 23
    if-nez v0, :cond_2

    .line 24
    .line 25
    const-string v0, "Content-Type"

    .line 26
    .line 27
    invoke-virtual {p3, v0}, Lokhttp3/Response;->header(Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    invoke-static {v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->sanitizeMimeType(Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    iput-object v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mMimeType:Ljava/lang/String;

    .line 38
    .line 39
    :cond_2
    const-string v0, "ETag"

    .line 40
    .line 41
    invoke-virtual {p3, v0}, Lokhttp3/Response;->header(Ljava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    if-eqz v0, :cond_3

    .line 46
    .line 47
    iput-object v0, p2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;->mHeaderETag:Ljava/lang/String;

    .line 48
    .line 49
    :cond_3
    const-string v0, "Transfer-Encoding"

    .line 50
    .line 51
    invoke-virtual {p3, v0}, Lokhttp3/Response;->header(Ljava/lang/String;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    if-eqz v0, :cond_4

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_4
    const/4 v0, 0x0

    .line 59
    :goto_0
    const-string v1, "DownloadManager"

    .line 60
    .line 61
    if-nez v0, :cond_5

    .line 62
    .line 63
    const-string v2, "Content-Length"

    .line 64
    .line 65
    invoke-virtual {p3, v2}, Lokhttp3/Response;->header(Ljava/lang/String;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p3

    .line 69
    if-eqz p3, :cond_6

    .line 70
    .line 71
    iput-object p3, p2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;->mHeaderContentLength:Ljava/lang/String;

    .line 72
    .line 73
    iget-object v2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mInfo:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;

    .line 74
    .line 75
    invoke-static {p3}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 76
    .line 77
    .line 78
    move-result-wide v3

    .line 79
    iput-wide v3, v2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mTotalBytes:J

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_5
    sget-boolean p3, Lcom/auraudio/music/dingfang/libdownloadmanager/Constants;->LOGVV:Z

    .line 83
    .line 84
    if-eqz p3, :cond_6

    .line 85
    .line 86
    const-string p3, "ignoring content-length because of xfer-encoding"

    .line 87
    .line 88
    invoke-static {v1, p3}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    :cond_6
    :goto_1
    sget-boolean p3, Lcom/auraudio/music/dingfang/libdownloadmanager/Constants;->LOGVV:Z

    .line 92
    .line 93
    if-eqz p3, :cond_7

    .line 94
    .line 95
    new-instance p3, Ljava/lang/StringBuilder;

    .line 96
    .line 97
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 98
    .line 99
    .line 100
    const-string v2, "Content-Disposition: "

    .line 101
    .line 102
    invoke-virtual {p3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    iget-object v2, p2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;->mHeaderContentDisposition:Ljava/lang/String;

    .line 106
    .line 107
    invoke-virtual {p3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p3

    .line 114
    invoke-static {v1, p3}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    new-instance p3, Ljava/lang/StringBuilder;

    .line 118
    .line 119
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 120
    .line 121
    .line 122
    const-string v2, "Content-Length: "

    .line 123
    .line 124
    invoke-virtual {p3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    iget-object v2, p2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;->mHeaderContentLength:Ljava/lang/String;

    .line 128
    .line 129
    invoke-virtual {p3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object p3

    .line 136
    invoke-static {v1, p3}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    new-instance p3, Ljava/lang/StringBuilder;

    .line 140
    .line 141
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 142
    .line 143
    .line 144
    const-string v2, "Content-Location: "

    .line 145
    .line 146
    invoke-virtual {p3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    iget-object v2, p2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;->mHeaderContentLocation:Ljava/lang/String;

    .line 150
    .line 151
    invoke-virtual {p3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object p3

    .line 158
    invoke-static {v1, p3}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    new-instance p3, Ljava/lang/StringBuilder;

    .line 162
    .line 163
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 164
    .line 165
    .line 166
    const-string v2, "Content-Type: "

    .line 167
    .line 168
    invoke-virtual {p3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 169
    .line 170
    .line 171
    iget-object p1, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mMimeType:Ljava/lang/String;

    .line 172
    .line 173
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object p1

    .line 180
    invoke-static {v1, p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    new-instance p1, Ljava/lang/StringBuilder;

    .line 184
    .line 185
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 186
    .line 187
    .line 188
    const-string p3, "ETag: "

    .line 189
    .line 190
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 191
    .line 192
    .line 193
    iget-object p3, p2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;->mHeaderETag:Ljava/lang/String;

    .line 194
    .line 195
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object p1

    .line 202
    invoke-static {v1, p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    new-instance p1, Ljava/lang/StringBuilder;

    .line 206
    .line 207
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 208
    .line 209
    .line 210
    const-string p3, "Transfer-Encoding: "

    .line 211
    .line 212
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 213
    .line 214
    .line 215
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 216
    .line 217
    .line 218
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object p1

    .line 222
    invoke-static {v1, p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 223
    .line 224
    .line 225
    :cond_7
    iget-object p1, p2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;->mHeaderContentLength:Ljava/lang/String;

    .line 226
    .line 227
    if-nez p1, :cond_9

    .line 228
    .line 229
    if-eqz v0, :cond_8

    .line 230
    .line 231
    const-string p1, "chunked"

    .line 232
    .line 233
    invoke-virtual {v0, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 234
    .line 235
    .line 236
    move-result p1

    .line 237
    if-nez p1, :cond_9

    .line 238
    .line 239
    :cond_8
    const/4 p1, 0x1

    .line 240
    goto :goto_2

    .line 241
    :cond_9
    const/4 p1, 0x0

    .line 242
    :goto_2
    iget-object p2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mInfo:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;

    .line 243
    .line 244
    iget-boolean p2, p2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mNoIntegrity:Z

    .line 245
    .line 246
    if-nez p2, :cond_b

    .line 247
    .line 248
    if-nez p1, :cond_a

    .line 249
    .line 250
    goto :goto_3

    .line 251
    :cond_a
    new-instance p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;

    .line 252
    .line 253
    const/16 p2, 0x1ef

    .line 254
    .line 255
    const-string p3, "can\'t know size of download, giving up"

    .line 256
    .line 257
    invoke-direct {p1, p0, p2, p3}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;-><init>(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;ILjava/lang/String;)V

    .line 258
    .line 259
    .line 260
    throw p1

    .line 261
    :cond_b
    :goto_3
    return-void
.end method

.method private reportProgress(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;)V
    .locals 6

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mSystemFacade:Lcom/auraudio/music/dingfang/libdownloadmanager/SystemFacade;

    .line 2
    .line 3
    invoke-interface {p1}, Lcom/auraudio/music/dingfang/libdownloadmanager/SystemFacade;->currentTimeMillis()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    iget p1, p2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;->mBytesSoFar:I

    .line 8
    .line 9
    iget v2, p2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;->mBytesNotified:I

    .line 10
    .line 11
    sub-int/2addr p1, v2

    .line 12
    const/16 v2, 0x1000

    .line 13
    .line 14
    if-le p1, v2, :cond_0

    .line 15
    .line 16
    iget-wide v2, p2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;->mTimeLastNotification:J

    .line 17
    .line 18
    sub-long v2, v0, v2

    .line 19
    .line 20
    const-wide/16 v4, 0x5dc

    .line 21
    .line 22
    cmp-long p1, v2, v4

    .line 23
    .line 24
    if-lez p1, :cond_0

    .line 25
    .line 26
    new-instance p1, Landroid/content/ContentValues;

    .line 27
    .line 28
    invoke-direct {p1}, Landroid/content/ContentValues;-><init>()V

    .line 29
    .line 30
    .line 31
    iget v2, p2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;->mBytesSoFar:I

    .line 32
    .line 33
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    const-string v3, "current_bytes"

    .line 38
    .line 39
    invoke-virtual {p1, v3, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 40
    .line 41
    .line 42
    const-string v2, "total_bytes"

    .line 43
    .line 44
    iget-object v3, p2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;->mHeaderContentLength:Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {p1, v2, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    iget-object v2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mContext:Landroid/content/Context;

    .line 50
    .line 51
    invoke-virtual {v2}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    iget-object v3, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mInfo:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;

    .line 56
    .line 57
    invoke-virtual {v3}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->getAllDownloadsUri()Landroid/net/Uri;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    const/4 v4, 0x0

    .line 62
    invoke-virtual {v2, v3, p1, v4, v4}, Landroid/content/ContentResolver;->update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 63
    .line 64
    .line 65
    iget p1, p2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;->mBytesSoFar:I

    .line 66
    .line 67
    iput p1, p2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;->mBytesNotified:I

    .line 68
    .line 69
    iput-wide v0, p2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;->mTimeLastNotification:J

    .line 70
    .line 71
    :cond_0
    return-void
.end method

.method private static sanitizeMimeType(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    :try_start_0
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const/16 v0, 0x3b

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Ljava/lang/String;->indexOf(I)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v1, -0x1

    .line 18
    if-eq v0, v1, :cond_0

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-virtual {p0, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    :cond_0
    return-object p0

    .line 26
    :catch_0
    const/4 p0, 0x0

    .line 27
    return-object p0
.end method

.method private setupDestinationFile(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;
        }
    .end annotation

    .line 1
    iget-object v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mFilename:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_5

    .line 8
    .line 9
    iget-object v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mFilename:Ljava/lang/String;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers;->isFilenameValid(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/16 v1, 0x1ec

    .line 16
    .line 17
    if-eqz v0, :cond_4

    .line 18
    .line 19
    new-instance v0, Ljava/io/File;

    .line 20
    .line 21
    iget-object v2, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mFilename:Ljava/lang/String;

    .line 22
    .line 23
    invoke-direct {v0, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_5

    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/io/File;->length()J

    .line 33
    .line 34
    .line 35
    move-result-wide v2

    .line 36
    const-wide/16 v4, 0x0

    .line 37
    .line 38
    cmp-long v6, v2, v4

    .line 39
    .line 40
    if-nez v6, :cond_0

    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    .line 43
    .line 44
    .line 45
    const/4 p2, 0x0

    .line 46
    iput-object p2, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mFilename:Ljava/lang/String;

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_0
    iget-object v4, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mInfo:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;

    .line 50
    .line 51
    iget-object v5, v4, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mETag:Ljava/lang/String;

    .line 52
    .line 53
    if-nez v5, :cond_2

    .line 54
    .line 55
    iget-boolean v4, v4, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mNoIntegrity:Z

    .line 56
    .line 57
    if-eqz v4, :cond_1

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_1
    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    .line 61
    .line 62
    .line 63
    new-instance p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;

    .line 64
    .line 65
    const/16 p2, 0x1e9

    .line 66
    .line 67
    const-string v0, "Trying to resume a download that can\'t be resumed"

    .line 68
    .line 69
    invoke-direct {p1, p0, p2, v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;-><init>(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;ILjava/lang/String;)V

    .line 70
    .line 71
    .line 72
    throw p1

    .line 73
    :cond_2
    :goto_0
    :try_start_0
    new-instance v0, Ljava/io/FileOutputStream;

    .line 74
    .line 75
    iget-object v4, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mFilename:Ljava/lang/String;

    .line 76
    .line 77
    const/4 v5, 0x1

    .line 78
    invoke-direct {v0, v4, v5}, Ljava/io/FileOutputStream;-><init>(Ljava/lang/String;Z)V

    .line 79
    .line 80
    .line 81
    iput-object v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mStream:Ljava/io/FileOutputStream;
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 82
    .line 83
    long-to-int v0, v2

    .line 84
    iput v0, p2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;->mBytesSoFar:I

    .line 85
    .line 86
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mInfo:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;

    .line 87
    .line 88
    iget-wide v0, v0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mTotalBytes:J

    .line 89
    .line 90
    const-wide/16 v2, -0x1

    .line 91
    .line 92
    cmp-long v4, v0, v2

    .line 93
    .line 94
    if-eqz v4, :cond_3

    .line 95
    .line 96
    invoke-static {v0, v1}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    iput-object v0, p2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;->mHeaderContentLength:Ljava/lang/String;

    .line 101
    .line 102
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mInfo:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;

    .line 103
    .line 104
    iget-object v0, v0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mETag:Ljava/lang/String;

    .line 105
    .line 106
    iput-object v0, p2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;->mHeaderETag:Ljava/lang/String;

    .line 107
    .line 108
    iput-boolean v5, p2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;->mContinuingDownload:Z

    .line 109
    .line 110
    goto :goto_1

    .line 111
    :catch_0
    move-exception p1

    .line 112
    new-instance p2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;

    .line 113
    .line 114
    new-instance v0, Ljava/lang/StringBuilder;

    .line 115
    .line 116
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 117
    .line 118
    .line 119
    const-string v2, "while opening destination for resuming: "

    .line 120
    .line 121
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    invoke-direct {p2, p0, v1, v0, p1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;-><init>(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;ILjava/lang/String;Ljava/lang/Throwable;)V

    .line 136
    .line 137
    .line 138
    throw p2

    .line 139
    :cond_4
    new-instance p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;

    .line 140
    .line 141
    const-string p2, "found invalid internal destination filename"

    .line 142
    .line 143
    invoke-direct {p1, p0, v1, p2}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;-><init>(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;ILjava/lang/String;)V

    .line 144
    .line 145
    .line 146
    throw p1

    .line 147
    :cond_5
    :goto_1
    iget-object p2, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mStream:Ljava/io/FileOutputStream;

    .line 148
    .line 149
    if-eqz p2, :cond_6

    .line 150
    .line 151
    iget-object p2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mInfo:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;

    .line 152
    .line 153
    iget p2, p2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mDestination:I

    .line 154
    .line 155
    if-nez p2, :cond_6

    .line 156
    .line 157
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->closeDestination(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;)V

    .line 158
    .line 159
    .line 160
    :cond_6
    return-void
.end method

.method private syncDestination(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    new-instance v1, Ljava/io/FileOutputStream;

    .line 3
    .line 4
    iget-object p1, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mFilename:Ljava/lang/String;

    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    invoke-direct {v1, p1, v2}, Ljava/io/FileOutputStream;-><init>(Ljava/lang/String;Z)V
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_7
    .catch Ljava/io/SyncFailedException; {:try_start_0 .. :try_end_0} :catch_6
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_5
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_4
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 8
    .line 9
    .line 10
    :try_start_1
    invoke-virtual {v1}, Ljava/io/FileOutputStream;->getFD()Ljava/io/FileDescriptor;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1}, Ljava/io/FileDescriptor;->sync()V
    :try_end_1
    .catch Ljava/io/FileNotFoundException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljava/io/SyncFailedException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 15
    .line 16
    .line 17
    :try_start_2
    invoke-virtual {v1}, Ljava/io/FileOutputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_9
    .catch Ljava/lang/RuntimeException; {:try_start_2 .. :try_end_2} :catch_9

    .line 18
    .line 19
    .line 20
    goto :goto_6

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    move-object v0, v1

    .line 23
    goto :goto_0

    .line 24
    :catch_0
    nop

    .line 25
    move-object v0, v1

    .line 26
    goto :goto_1

    .line 27
    :catch_1
    nop

    .line 28
    move-object v0, v1

    .line 29
    goto :goto_3

    .line 30
    :catch_2
    nop

    .line 31
    move-object v0, v1

    .line 32
    goto :goto_4

    .line 33
    :catch_3
    nop

    .line 34
    move-object v0, v1

    .line 35
    goto :goto_5

    .line 36
    :catchall_1
    move-exception p1

    .line 37
    goto :goto_0

    .line 38
    :catch_4
    nop

    .line 39
    goto :goto_1

    .line 40
    :catch_5
    nop

    .line 41
    goto :goto_3

    .line 42
    :catch_6
    nop

    .line 43
    goto :goto_4

    .line 44
    :catch_7
    nop

    .line 45
    goto :goto_5

    .line 46
    :goto_0
    if-eqz v0, :cond_0

    .line 47
    .line 48
    :try_start_3
    invoke-virtual {v0}, Ljava/io/FileOutputStream;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_8
    .catch Ljava/lang/RuntimeException; {:try_start_3 .. :try_end_3} :catch_8

    .line 49
    .line 50
    .line 51
    :catch_8
    :cond_0
    throw p1

    .line 52
    :goto_1
    if-eqz v0, :cond_1

    .line 53
    .line 54
    :goto_2
    :try_start_4
    invoke-virtual {v0}, Ljava/io/FileOutputStream;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_9
    .catch Ljava/lang/RuntimeException; {:try_start_4 .. :try_end_4} :catch_9

    .line 55
    .line 56
    .line 57
    goto :goto_6

    .line 58
    :goto_3
    if-eqz v0, :cond_1

    .line 59
    .line 60
    goto :goto_2

    .line 61
    :goto_4
    if-eqz v0, :cond_1

    .line 62
    .line 63
    goto :goto_2

    .line 64
    :goto_5
    if-eqz v0, :cond_1

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :catch_9
    :cond_1
    :goto_6
    return-void
.end method

.method private transferData(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;[BLjava/io/InputStream;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;
        }
    .end annotation

    .line 1
    :goto_0
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->readFromResponse(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;[BLjava/io/InputStream;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x1

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->handleEndOfStream(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    const/4 v1, 0x1

    .line 13
    iput-boolean v1, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mGotData:Z

    .line 14
    .line 15
    invoke-direct {p0, p1, p3, v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->writeDataToDestination(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;[BI)V

    .line 16
    .line 17
    .line 18
    iget v1, p2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;->mBytesSoFar:I

    .line 19
    .line 20
    add-int/2addr v1, v0

    .line 21
    iput v1, p2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;->mBytesSoFar:I

    .line 22
    .line 23
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->reportProgress(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;)V

    .line 24
    .line 25
    .line 26
    sget-boolean v0, Lcom/auraudio/music/dingfang/libdownloadmanager/Constants;->LOGVV:Z

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    new-instance v0, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 33
    .line 34
    .line 35
    const-string v1, "downloaded "

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    iget v1, p2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;->mBytesSoFar:I

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v1, " for "

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mInfo:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;

    .line 51
    .line 52
    iget-object v1, v1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mUri:Ljava/lang/String;

    .line 53
    .line 54
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    const-string v1, "DownloadManager"

    .line 62
    .line 63
    invoke-static {v1, v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    :cond_1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->checkPausedOrCanceled(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;)V

    .line 67
    .line 68
    .line 69
    goto :goto_0
.end method

.method private updateDatabaseFromHeaders(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;)V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/ContentValues;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mFilename:Ljava/lang/String;

    .line 7
    .line 8
    const-string v2, "_data"

    .line 9
    .line 10
    invoke-virtual {v0, v2, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object p2, p2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;->mHeaderETag:Ljava/lang/String;

    .line 14
    .line 15
    if-eqz p2, :cond_0

    .line 16
    .line 17
    const-string v1, "etag"

    .line 18
    .line 19
    invoke-virtual {v0, v1, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    iget-object p1, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mMimeType:Ljava/lang/String;

    .line 23
    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    const-string p2, "mimetype"

    .line 27
    .line 28
    invoke-virtual {v0, p2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mInfo:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;

    .line 32
    .line 33
    iget-wide p1, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mTotalBytes:J

    .line 34
    .line 35
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    const-string p2, "total_bytes"

    .line 40
    .line 41
    invoke-virtual {v0, p2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 42
    .line 43
    .line 44
    iget-object p1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mContext:Landroid/content/Context;

    .line 45
    .line 46
    invoke-virtual {p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    iget-object p2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mInfo:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;

    .line 51
    .line 52
    invoke-virtual {p2}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->getAllDownloadsUri()Landroid/net/Uri;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    const/4 v1, 0x0

    .line 57
    invoke-virtual {p1, p2, v0, v1, v1}, Landroid/content/ContentResolver;->update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 58
    .line 59
    .line 60
    return-void
.end method

.method private userAgent()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mInfo:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mUserAgent:Ljava/lang/String;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string v0, "AndroidDownloadManager"

    .line 8
    .line 9
    :cond_0
    return-object v0
.end method

.method private writeDataToDestination(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;[BI)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mStream:Ljava/io/FileOutputStream;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/io/FileOutputStream;

    .line 6
    .line 7
    iget-object v1, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mFilename:Ljava/lang/String;

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    invoke-direct {v0, v1, v2}, Ljava/io/FileOutputStream;-><init>(Ljava/lang/String;Z)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mStream:Ljava/io/FileOutputStream;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catch_0
    move-exception p2

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    :goto_0
    iget-object v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mStream:Ljava/io/FileOutputStream;

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-virtual {v0, p2, v1, p3}, Ljava/io/FileOutputStream;->write([BII)V

    .line 22
    .line 23
    .line 24
    iget-object p2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mInfo:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;

    .line 25
    .line 26
    iget p2, p2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mDestination:I

    .line 27
    .line 28
    if-nez p2, :cond_1

    .line 29
    .line 30
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->closeDestination(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 31
    .line 32
    .line 33
    :cond_1
    return-void

    .line 34
    :goto_1
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers;->isExternalMediaMounted()Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_3

    .line 39
    .line 40
    iget-object p1, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mFilename:Ljava/lang/String;

    .line 41
    .line 42
    invoke-static {p1}, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers;->getFilesystemRoot(Ljava/lang/String;)Ljava/io/File;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-static {p1}, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers;->getAvailableBytes(Ljava/io/File;)J

    .line 47
    .line 48
    .line 49
    move-result-wide v0

    .line 50
    int-to-long v2, p3

    .line 51
    cmp-long p1, v0, v2

    .line 52
    .line 53
    if-gez p1, :cond_2

    .line 54
    .line 55
    new-instance p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;

    .line 56
    .line 57
    const/16 p3, 0x1f2

    .line 58
    .line 59
    const-string v0, "insufficient space while writing destination file"

    .line 60
    .line 61
    invoke-direct {p1, p0, p3, v0, p2}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;-><init>(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;ILjava/lang/String;Ljava/lang/Throwable;)V

    .line 62
    .line 63
    .line 64
    throw p1

    .line 65
    :cond_2
    new-instance p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;

    .line 66
    .line 67
    new-instance p3, Ljava/lang/StringBuilder;

    .line 68
    .line 69
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 70
    .line 71
    .line 72
    const-string v0, "while writing destination file: "

    .line 73
    .line 74
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p3

    .line 88
    const/16 v0, 0x1ec

    .line 89
    .line 90
    invoke-direct {p1, p0, v0, p3, p2}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;-><init>(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;ILjava/lang/String;Ljava/lang/Throwable;)V

    .line 91
    .line 92
    .line 93
    throw p1

    .line 94
    :cond_3
    new-instance p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;

    .line 95
    .line 96
    const/16 p2, 0x1f3

    .line 97
    .line 98
    const-string p3, "external media not mounted while writing destination file"

    .line 99
    .line 100
    invoke-direct {p1, p0, p2, p3}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;-><init>(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;ILjava/lang/String;)V

    .line 101
    .line 102
    .line 103
    throw p1
.end method


# virtual methods
.method public run()V
    .locals 15

    .line 1
    const-string v0, "DownloadManager"

    .line 2
    .line 3
    const/16 v1, 0xa

    .line 4
    .line 5
    invoke-static {v1}, Landroid/os/Process;->setThreadPriority(I)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;

    .line 9
    .line 10
    iget-object v2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mInfo:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;

    .line 11
    .line 12
    invoke-direct {v1, v2}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;-><init>(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;)V

    .line 13
    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    :try_start_0
    iget-object v4, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mContext:Landroid/content/Context;

    .line 18
    .line 19
    const-string v5, "power"

    .line 20
    .line 21
    invoke-virtual {v4, v5}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    check-cast v4, Landroid/os/PowerManager;

    .line 26
    .line 27
    const/4 v5, 0x1

    .line 28
    invoke-virtual {v4, v5, v0}, Landroid/os/PowerManager;->newWakeLock(ILjava/lang/String;)Landroid/os/PowerManager$WakeLock;

    .line 29
    .line 30
    .line 31
    move-result-object v4
    :try_end_0
    .catch Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest; {:try_start_0 .. :try_end_0} :catch_2
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 32
    :try_start_1
    invoke-virtual {v4}, Landroid/os/PowerManager$WakeLock;->acquire()V

    .line 33
    .line 34
    .line 35
    sget-boolean v6, Lcom/auraudio/music/dingfang/libdownloadmanager/Constants;->LOGV:Z

    .line 36
    .line 37
    if-eqz v6, :cond_0

    .line 38
    .line 39
    new-instance v6, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 42
    .line 43
    .line 44
    const-string v7, "initiating download for "

    .line 45
    .line 46
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    iget-object v7, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mInfo:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;

    .line 50
    .line 51
    iget-object v7, v7, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mUri:Ljava/lang/String;

    .line 52
    .line 53
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v6

    .line 60
    invoke-static {v0, v6}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :catchall_0
    nop

    .line 65
    move-object v3, v4

    .line 66
    goto/16 :goto_4

    .line 67
    .line 68
    :catch_0
    move-exception v0

    .line 69
    move-object v3, v4

    .line 70
    goto/16 :goto_6

    .line 71
    .line 72
    :cond_0
    :goto_0
    const/4 v6, 0x0

    .line 73
    :goto_1
    if-nez v6, :cond_2

    .line 74
    .line 75
    new-instance v7, Ljava/lang/StringBuilder;

    .line 76
    .line 77
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 78
    .line 79
    .line 80
    const-string v8, "Initiating request for download "

    .line 81
    .line 82
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    iget-object v8, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mInfo:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;

    .line 86
    .line 87
    iget-wide v8, v8, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mId:J

    .line 88
    .line 89
    invoke-virtual {v7, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v7

    .line 96
    invoke-static {v0, v7}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    new-instance v7, Lokhttp3/Request$Builder;

    .line 100
    .line 101
    invoke-direct {v7}, Lokhttp3/Request$Builder;-><init>()V

    .line 102
    .line 103
    .line 104
    new-instance v8, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;

    .line 105
    .line 106
    invoke-direct {v8, v3}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;-><init>(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$1;)V

    .line 107
    .line 108
    .line 109
    invoke-direct {p0, v1, v8}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->setupDestinationFile(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;)V

    .line 110
    .line 111
    .line 112
    invoke-direct {p0, v8, v7}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->addRequestHeaders(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;Lokhttp3/Request$Builder;)V

    .line 113
    .line 114
    .line 115
    iget-object v9, v1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mRequestUri:Ljava/lang/String;

    .line 116
    .line 117
    const-string v10, "https"

    .line 118
    .line 119
    invoke-virtual {v9, v10}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 120
    .line 121
    .line 122
    move-result v10

    .line 123
    if-eqz v10, :cond_1

    .line 124
    .line 125
    invoke-virtual {v7, v9}, Lokhttp3/Request$Builder;->url(Ljava/lang/String;)Lokhttp3/Request$Builder;

    .line 126
    .line 127
    .line 128
    invoke-virtual {v7}, Lokhttp3/Request$Builder;->build()Lokhttp3/Request;

    .line 129
    .line 130
    .line 131
    move-result-object v7

    .line 132
    iget-object v9, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mOkHttpClient_https:Lokhttp3/OkHttpClient;

    .line 133
    .line 134
    invoke-virtual {v9, v7}, Lokhttp3/OkHttpClient;->newCall(Lokhttp3/Request;)Lokhttp3/Call;

    .line 135
    .line 136
    .line 137
    move-result-object v7

    .line 138
    goto :goto_2

    .line 139
    :cond_1
    invoke-virtual {v7, v9}, Lokhttp3/Request$Builder;->url(Ljava/lang/String;)Lokhttp3/Request$Builder;

    .line 140
    .line 141
    .line 142
    invoke-virtual {v7}, Lokhttp3/Request$Builder;->build()Lokhttp3/Request;

    .line 143
    .line 144
    .line 145
    move-result-object v7

    .line 146
    iget-object v9, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mOkHttpClient_http:Lokhttp3/OkHttpClient;

    .line 147
    .line 148
    invoke-virtual {v9, v7}, Lokhttp3/OkHttpClient;->newCall(Lokhttp3/Request;)Lokhttp3/Call;

    .line 149
    .line 150
    .line 151
    move-result-object v7
    :try_end_1
    .catch Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 152
    :goto_2
    :try_start_2
    invoke-direct {p0, v8, v1, v7}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->executeDownload(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$InnerState;Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;Lokhttp3/Call;)V
    :try_end_2
    .catch Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$RetryDownload; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 153
    .line 154
    .line 155
    :try_start_3
    invoke-interface {v7}, Lokhttp3/Call;->cancel()V

    .line 156
    .line 157
    .line 158
    const/4 v6, 0x1

    .line 159
    goto :goto_1

    .line 160
    :catchall_1
    move-exception v0

    .line 161
    invoke-interface {v7}, Lokhttp3/Call;->cancel()V

    .line 162
    .line 163
    .line 164
    throw v0

    .line 165
    :catch_1
    invoke-interface {v7}, Lokhttp3/Call;->cancel()V

    .line 166
    .line 167
    .line 168
    goto :goto_1

    .line 169
    :cond_2
    sget-boolean v3, Lcom/auraudio/music/dingfang/libdownloadmanager/Constants;->LOGV:Z

    .line 170
    .line 171
    if-eqz v3, :cond_3

    .line 172
    .line 173
    new-instance v3, Ljava/lang/StringBuilder;

    .line 174
    .line 175
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 176
    .line 177
    .line 178
    const-string v5, "download completed for "

    .line 179
    .line 180
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    iget-object v5, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mInfo:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;

    .line 184
    .line 185
    iget-object v5, v5, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mUri:Ljava/lang/String;

    .line 186
    .line 187
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 188
    .line 189
    .line 190
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v3

    .line 194
    invoke-static {v0, v3}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    :cond_3
    invoke-direct {p0, v1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->finalizeDestinationFile(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;)V
    :try_end_3
    .catch Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 198
    .line 199
    .line 200
    invoke-virtual {v4}, Landroid/os/PowerManager$WakeLock;->release()V

    .line 201
    .line 202
    .line 203
    const/16 v6, 0xc8

    .line 204
    .line 205
    invoke-direct {p0, v1, v6}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->cleanupDestination(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;I)V

    .line 206
    .line 207
    .line 208
    iget-boolean v7, v1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mCountRetry:Z

    .line 209
    .line 210
    iget v8, v1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mRetryAfter:I

    .line 211
    .line 212
    iget-boolean v9, v1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mGotData:Z

    .line 213
    .line 214
    iget-object v10, v1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mFilename:Ljava/lang/String;

    .line 215
    .line 216
    iget-object v11, v1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mNewUri:Ljava/lang/String;

    .line 217
    .line 218
    iget-object v12, v1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mMimeType:Ljava/lang/String;

    .line 219
    .line 220
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mInfo:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;

    .line 221
    .line 222
    iget-wide v13, v0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mId:J

    .line 223
    .line 224
    move-object v5, p0

    .line 225
    invoke-direct/range {v5 .. v14}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->notifyDownloadCompleted(IZIZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 226
    .line 227
    .line 228
    :goto_3
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mInfo:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;

    .line 229
    .line 230
    iput-boolean v2, v0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mHasActiveThread:Z

    .line 231
    .line 232
    goto :goto_7

    .line 233
    :catchall_2
    nop

    .line 234
    goto :goto_4

    .line 235
    :catch_2
    move-exception v0

    .line 236
    goto :goto_6

    .line 237
    :goto_4
    if-eqz v3, :cond_4

    .line 238
    .line 239
    invoke-virtual {v3}, Landroid/os/PowerManager$WakeLock;->release()V

    .line 240
    .line 241
    .line 242
    :cond_4
    const/16 v5, 0x1eb

    .line 243
    .line 244
    :cond_5
    :goto_5
    invoke-direct {p0, v1, v5}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->cleanupDestination(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;I)V

    .line 245
    .line 246
    .line 247
    iget-boolean v6, v1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mCountRetry:Z

    .line 248
    .line 249
    iget v7, v1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mRetryAfter:I

    .line 250
    .line 251
    iget-boolean v8, v1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mGotData:Z

    .line 252
    .line 253
    iget-object v9, v1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mFilename:Ljava/lang/String;

    .line 254
    .line 255
    iget-object v10, v1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mNewUri:Ljava/lang/String;

    .line 256
    .line 257
    iget-object v11, v1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mMimeType:Ljava/lang/String;

    .line 258
    .line 259
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mInfo:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;

    .line 260
    .line 261
    iget-wide v12, v0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mId:J

    .line 262
    .line 263
    move-object v4, p0

    .line 264
    invoke-direct/range {v4 .. v13}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->notifyDownloadCompleted(IZIZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 265
    .line 266
    .line 267
    goto :goto_3

    .line 268
    :goto_6
    :try_start_4
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 269
    .line 270
    .line 271
    iget v5, v0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;->mFinalStatus:I
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 272
    .line 273
    if-eqz v3, :cond_5

    .line 274
    .line 275
    invoke-virtual {v3}, Landroid/os/PowerManager$WakeLock;->release()V

    .line 276
    .line 277
    .line 278
    goto :goto_5

    .line 279
    :goto_7
    return-void

    .line 280
    :catchall_3
    move-exception v0

    .line 281
    if-eqz v3, :cond_6

    .line 282
    .line 283
    invoke-virtual {v3}, Landroid/os/PowerManager$WakeLock;->release()V

    .line 284
    .line 285
    .line 286
    :cond_6
    const/16 v5, 0x1eb

    .line 287
    .line 288
    invoke-direct {p0, v1, v5}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->cleanupDestination(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;I)V

    .line 289
    .line 290
    .line 291
    iget-boolean v6, v1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mCountRetry:Z

    .line 292
    .line 293
    iget v7, v1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mRetryAfter:I

    .line 294
    .line 295
    iget-boolean v8, v1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mGotData:Z

    .line 296
    .line 297
    iget-object v9, v1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mFilename:Ljava/lang/String;

    .line 298
    .line 299
    iget-object v10, v1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mNewUri:Ljava/lang/String;

    .line 300
    .line 301
    iget-object v11, v1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mMimeType:Ljava/lang/String;

    .line 302
    .line 303
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mInfo:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;

    .line 304
    .line 305
    iget-wide v12, v1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mId:J

    .line 306
    .line 307
    move-object v4, p0

    .line 308
    invoke-direct/range {v4 .. v13}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->notifyDownloadCompleted(IZIZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 309
    .line 310
    .line 311
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->mInfo:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;

    .line 312
    .line 313
    iput-boolean v2, v1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mHasActiveThread:Z

    .line 314
    .line 315
    throw v0
.end method
