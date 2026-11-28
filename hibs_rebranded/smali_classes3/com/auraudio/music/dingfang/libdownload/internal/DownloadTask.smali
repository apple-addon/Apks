.class public Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final BUFFER_SIZE:I = 0x1000

.field private static final MIN_BYTES_FOR_SYNC:J = 0x10000L

.field private static final TIME_GAP_FOR_SYNC:J = 0x7d0L


# instance fields
.field private eTag:Ljava/lang/String;

.field private httpClient:Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;

.field private inputStream:Ljava/io/InputStream;

.field private isResumeSupported:Z

.field private lastSyncBytes:J

.field private lastSyncTime:J

.field private outputStream:Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadOutputStream;

.field private final progress:Lcom/auraudio/music/dingfang/libdownload/Downloader$Progress;

.field private final request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

.field private responseCode:I

.field private tempPath:Ljava/lang/String;

.field private totalBytes:J


# direct methods
.method private constructor <init>(Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)V
    .locals 7

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 5
    .line 6
    new-instance v6, Lcom/auraudio/music/dingfang/libdownload/Downloader$Progress;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getDownloadedBytes()J

    .line 9
    .line 10
    .line 11
    move-result-wide v1

    .line 12
    iget-wide v3, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->totalBytes:J

    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getDownloadId()I

    .line 15
    .line 16
    .line 17
    move-result v5

    .line 18
    move-object v0, v6

    .line 19
    invoke-direct/range {v0 .. v5}, Lcom/auraudio/music/dingfang/libdownload/Downloader$Progress;-><init>(JJI)V

    .line 20
    .line 21
    .line 22
    iput-object v6, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->progress:Lcom/auraudio/music/dingfang/libdownload/Downloader$Progress;

    .line 23
    .line 24
    return-void
.end method

.method private checkIfFreshStartRequiredAndStart(Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/lang/IllegalAccessException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->responseCode:I

    .line 2
    .line 3
    const/16 v1, 0x1a0

    .line 4
    .line 5
    if-eq v0, v1, :cond_1

    .line 6
    .line 7
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->isETagChanged(Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    return p1

    .line 16
    :cond_1
    :goto_0
    if-eqz p1, :cond_2

    .line 17
    .line 18
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->removeNoMoreNeededModelFromDatabase()V

    .line 19
    .line 20
    .line 21
    :cond_2
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->deleteTempFile()V

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 25
    .line 26
    const-wide/16 v0, 0x0

    .line 27
    .line 28
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->setDownloadedBytes(J)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 32
    .line 33
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->setTotalBytes(J)V

    .line 34
    .line 35
    .line 36
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->getInstance()Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->getHttpClient()Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    iput-object p1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->httpClient:Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;

    .line 45
    .line 46
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 47
    .line 48
    invoke-interface {p1, v0}, Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;->connect(Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)V

    .line 49
    .line 50
    .line 51
    iget-object p1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->httpClient:Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;

    .line 52
    .line 53
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 54
    .line 55
    invoke-static {p1, v0}, Lcom/auraudio/music/dingfang/libdownload/util/Utils;->getRedirectedConnectionIfAny(Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    iput-object p1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->httpClient:Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;

    .line 60
    .line 61
    invoke-interface {p1}, Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;->getResponseCode()I

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    iput p1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->responseCode:I

    .line 66
    .line 67
    const/4 p1, 0x1

    .line 68
    return p1
.end method

.method private closeAllSafely(Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadOutputStream;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->httpClient:Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    :try_start_0
    invoke-interface {v0}, Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;->close()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :catch_0
    move-exception v0

    .line 10
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->inputStream:Ljava/io/InputStream;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    :try_start_1
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    .line 18
    .line 19
    .line 20
    goto :goto_1

    .line 21
    :catch_1
    move-exception v0

    .line 22
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 23
    .line 24
    .line 25
    :cond_1
    :goto_1
    if-eqz p1, :cond_2

    .line 26
    .line 27
    :try_start_2
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->sync(Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadOutputStream;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 28
    .line 29
    .line 30
    goto :goto_4

    .line 31
    :catchall_0
    move-exception v0

    .line 32
    goto :goto_2

    .line 33
    :catch_2
    move-exception v0

    .line 34
    :try_start_3
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 35
    .line 36
    .line 37
    goto :goto_4

    .line 38
    :goto_2
    :try_start_4
    invoke-interface {p1}, Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadOutputStream;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_3

    .line 39
    .line 40
    .line 41
    goto :goto_3

    .line 42
    :catch_3
    move-exception p1

    .line 43
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 44
    .line 45
    .line 46
    :goto_3
    throw v0

    .line 47
    :cond_2
    :goto_4
    if-eqz p1, :cond_3

    .line 48
    .line 49
    :try_start_5
    invoke-interface {p1}, Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadOutputStream;->close()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_4

    .line 50
    .line 51
    .line 52
    goto :goto_5

    .line 53
    :catch_4
    move-exception p1

    .line 54
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 55
    .line 56
    .line 57
    :cond_3
    :goto_5
    return-void
.end method

.method private convertStreamToString(Ljava/io/InputStream;I)Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string p2, ":"

    .line 12
    .line 13
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    invoke-direct {v0, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    if-eqz p1, :cond_2

    .line 24
    .line 25
    const/4 p2, 0x0

    .line 26
    :try_start_0
    new-instance v1, Ljava/io/BufferedReader;

    .line 27
    .line 28
    new-instance v2, Ljava/io/InputStreamReader;

    .line 29
    .line 30
    invoke-direct {v2, p1}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    .line 31
    .line 32
    .line 33
    invoke-direct {v1, v2}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 34
    .line 35
    .line 36
    :goto_0
    :try_start_1
    invoke-virtual {v1}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    if-eqz p1, :cond_0

    .line 41
    .line 42
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :catchall_0
    move-exception p1

    .line 47
    move-object p2, v1

    .line 48
    goto :goto_1

    .line 49
    :catch_0
    nop

    .line 50
    move-object p2, v1

    .line 51
    goto :goto_2

    .line 52
    :cond_0
    :try_start_2
    invoke-virtual {v1}, Ljava/io/BufferedReader;->close()V
    :try_end_2
    .catch Ljava/lang/NullPointerException; {:try_start_2 .. :try_end_2} :catch_3
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_3

    .line 53
    .line 54
    .line 55
    goto :goto_3

    .line 56
    :catchall_1
    move-exception p1

    .line 57
    goto :goto_1

    .line 58
    :catch_1
    nop

    .line 59
    goto :goto_2

    .line 60
    :goto_1
    if-eqz p2, :cond_1

    .line 61
    .line 62
    :try_start_3
    invoke-virtual {p2}, Ljava/io/BufferedReader;->close()V
    :try_end_3
    .catch Ljava/lang/NullPointerException; {:try_start_3 .. :try_end_3} :catch_2
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_2

    .line 63
    .line 64
    .line 65
    :catch_2
    :cond_1
    throw p1

    .line 66
    :goto_2
    if-eqz p2, :cond_2

    .line 67
    .line 68
    :try_start_4
    invoke-virtual {p2}, Ljava/io/BufferedReader;->close()V
    :try_end_4
    .catch Ljava/lang/NullPointerException; {:try_start_4 .. :try_end_4} :catch_3
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_3

    .line 69
    .line 70
    .line 71
    :catch_3
    :cond_2
    :goto_3
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    return-object p1
.end method

.method public static create(Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;-><init>(Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private createAndInsertNewModel()V
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 7
    .line 8
    invoke-virtual {v1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getDownloadId()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;->setId(I)V

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 16
    .line 17
    invoke-virtual {v1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getUrl()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;->setUrl(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->eTag:Ljava/lang/String;

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;->setETag(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 30
    .line 31
    invoke-virtual {v1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getDirPath()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;->setDirPath(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 39
    .line 40
    invoke-virtual {v1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getFileName()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;->setFileName(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 48
    .line 49
    invoke-virtual {v1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getDownloadedBytes()J

    .line 50
    .line 51
    .line 52
    move-result-wide v1

    .line 53
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;->setDownloadedBytes(J)V

    .line 54
    .line 55
    .line 56
    iget-wide v1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->totalBytes:J

    .line 57
    .line 58
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;->setTotalBytes(J)V

    .line 59
    .line 60
    .line 61
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 62
    .line 63
    .line 64
    move-result-wide v1

    .line 65
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;->setLastModifiedAt(J)V

    .line 66
    .line 67
    .line 68
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->getInstance()Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    invoke-virtual {v1}, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->getDbHelper()Lcom/auraudio/music/dingfang/libdownload/db/DbHelper;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-interface {v1, v0}, Lcom/auraudio/music/dingfang/libdownload/db/DbHelper;->insert(Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;)V

    .line 77
    .line 78
    .line 79
    return-void
.end method

.method private deleteTempFile()V
    .locals 2

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->tempPath:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->getInstance()Lcom/auraudio/music/dingfang/libdownload/Downloader;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1, v0}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->delete(Ljava/io/File;)Z
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catch_0
    move-exception v0

    .line 17
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 18
    .line 19
    .line 20
    :goto_0
    return-void
.end method

.method private static getDownloadErrorMsg(Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;)Ljava/lang/String;
    .locals 1

    .line 1
    if-eqz p0, :cond_3

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;->isDownloadError()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;->getDownloadException()Ljava/lang/Throwable;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    instance-of v0, p0, Ljava/net/SocketTimeoutException;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    const v0, 0x7f1306d6

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0

    .line 30
    :cond_1
    instance-of v0, p0, Ljava/net/ProtocolException;

    .line 31
    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    const v0, 0x7f130226

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    return-object p0

    .line 46
    :cond_2
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0

    .line 51
    :cond_3
    :goto_0
    const/4 p0, 0x0

    .line 52
    return-object p0
.end method

.method private getDownloadModelIfAlreadyPresentInDatabase()Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;
    .locals 2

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
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 10
    .line 11
    invoke-virtual {v1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getDownloadId()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-interface {v0, v1}, Lcom/auraudio/music/dingfang/libdownload/db/DbHelper;->find(I)Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    return-object v0
.end method

.method private insufficientFreeSpace()Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;
    .locals 7

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getDirPath()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/io/File;->getFreeSpace()J

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->getInstance()Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v2}, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->getConfig()Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v2}, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;->getFreeSpaceLimit()J

    .line 25
    .line 26
    .line 27
    move-result-wide v2

    .line 28
    const-wide/16 v4, -0x1

    .line 29
    .line 30
    cmp-long v6, v2, v4

    .line 31
    .line 32
    if-eqz v6, :cond_0

    .line 33
    .line 34
    cmp-long v4, v0, v2

    .line 35
    .line 36
    if-gtz v4, :cond_0

    .line 37
    .line 38
    new-instance v0, Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;

    .line 39
    .line 40
    invoke-direct {v0}, Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;-><init>()V

    .line 41
    .line 42
    .line 43
    const/4 v1, 0x1

    .line 44
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;->setDownloadError(Z)V

    .line 45
    .line 46
    .line 47
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    const v2, 0x7f130655

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;->setDownloadErrorMessage(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    const/4 v1, 0x0

    .line 66
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;->setServerError(Z)V

    .line 67
    .line 68
    .line 69
    const-string v1, ""

    .line 70
    .line 71
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;->setServerErrorMessage(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    return-object v0

    .line 75
    :cond_0
    const/4 v0, 0x0

    .line 76
    return-object v0
.end method

.method private isETagChanged(Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->eTag:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;->getETag()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;->getETag()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->eTag:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-nez p1, :cond_0

    .line 24
    .line 25
    const/4 p1, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 p1, 0x0

    .line 28
    :goto_0
    return p1
.end method

.method private isSuccessful()Z
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->responseCode:I

    .line 2
    .line 3
    const/16 v1, 0xc8

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    const/16 v1, 0x12c

    .line 8
    .line 9
    if-ge v0, v1, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    return v0
.end method

.method private removeNoMoreNeededModelFromDatabase()V
    .locals 2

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
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 10
    .line 11
    invoke-virtual {v1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getDownloadId()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-interface {v0, v1}, Lcom/auraudio/music/dingfang/libdownload/db/DbHelper;->remove(I)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method private sendProgress()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getStatus()Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;->CANCELLED:Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 8
    .line 9
    if-eq v0, v1, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->progress:Lcom/auraudio/music/dingfang/libdownload/Downloader$Progress;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 14
    .line 15
    invoke-virtual {v1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getDownloadedBytes()J

    .line 16
    .line 17
    .line 18
    move-result-wide v1

    .line 19
    iput-wide v1, v0, Lcom/auraudio/music/dingfang/libdownload/Downloader$Progress;->currentBytes:J

    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->progress:Lcom/auraudio/music/dingfang/libdownload/Downloader$Progress;

    .line 22
    .line 23
    iget-wide v1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->totalBytes:J

    .line 24
    .line 25
    iput-wide v1, v0, Lcom/auraudio/music/dingfang/libdownload/Downloader$Progress;->totalBytes:J

    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getOnDownloadListener()Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 36
    .line 37
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getOnDownloadListener()Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->progress:Lcom/auraudio/music/dingfang/libdownload/Downloader$Progress;

    .line 42
    .line 43
    invoke-interface {v0, v1}, Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;->onProgress(Lcom/auraudio/music/dingfang/libdownload/Downloader$Progress;)V

    .line 44
    .line 45
    .line 46
    :cond_0
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->getInstance()Lcom/auraudio/music/dingfang/libdownload/Downloader;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->progress:Lcom/auraudio/music/dingfang/libdownload/Downloader$Progress;

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->notifyOnProgress(Lcom/auraudio/music/dingfang/libdownload/Downloader$Progress;)V

    .line 53
    .line 54
    .line 55
    :cond_1
    return-void
.end method

.method private setResumeSupportedOrNot()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->httpClient:Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;

    .line 2
    .line 3
    const-string v1, "Accept-Ranges"

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;->getResponseHeader(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, 0x1

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    if-lez v3, :cond_0

    .line 18
    .line 19
    const-string v3, "bytes"

    .line 20
    .line 21
    invoke-virtual {v0, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    const/4 v0, 0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v0, 0x0

    .line 30
    :goto_0
    iget v3, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->responseCode:I

    .line 31
    .line 32
    const/16 v4, 0xce

    .line 33
    .line 34
    if-eq v3, v4, :cond_1

    .line 35
    .line 36
    if-eqz v0, :cond_2

    .line 37
    .line 38
    :cond_1
    const/4 v1, 0x1

    .line 39
    :cond_2
    iput-boolean v1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->isResumeSupported:Z

    .line 40
    .line 41
    return-void
.end method

.method private sync(Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadOutputStream;)V
    .locals 6

    .line 1
    :try_start_0
    invoke-interface {p1}, Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadOutputStream;->flushAndSync()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    .line 4
    iget-boolean p1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->isResumeSupported:Z

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->getInstance()Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->getDbHelper()Lcom/auraudio/music/dingfang/libdownload/db/DbHelper;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object p1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getDownloadId()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    iget-object p1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 23
    .line 24
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getDownloadedBytes()J

    .line 25
    .line 26
    .line 27
    move-result-wide v2

    .line 28
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 29
    .line 30
    .line 31
    move-result-wide v4

    .line 32
    invoke-interface/range {v0 .. v5}, Lcom/auraudio/music/dingfang/libdownload/db/DbHelper;->updateProgress(IJJ)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :catch_0
    move-exception p1

    .line 37
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 38
    .line 39
    .line 40
    :cond_0
    :goto_0
    return-void
.end method

.method private syncIfRequired(Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadOutputStream;)V
    .locals 11

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getDownloadedBytes()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 8
    .line 9
    .line 10
    move-result-wide v2

    .line 11
    iget-wide v4, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->lastSyncBytes:J

    .line 12
    .line 13
    sub-long v4, v0, v4

    .line 14
    .line 15
    iget-wide v6, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->lastSyncTime:J

    .line 16
    .line 17
    sub-long v6, v2, v6

    .line 18
    .line 19
    const-wide/32 v8, 0x10000

    .line 20
    .line 21
    .line 22
    cmp-long v10, v4, v8

    .line 23
    .line 24
    if-lez v10, :cond_0

    .line 25
    .line 26
    const-wide/16 v4, 0x7d0

    .line 27
    .line 28
    cmp-long v8, v6, v4

    .line 29
    .line 30
    if-lez v8, :cond_0

    .line 31
    .line 32
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->sync(Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadOutputStream;)V

    .line 33
    .line 34
    .line 35
    iput-wide v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->lastSyncBytes:J

    .line 36
    .line 37
    iput-wide v2, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->lastSyncTime:J

    .line 38
    .line 39
    :cond_0
    return-void
.end method


# virtual methods
.method public run()Lcom/auraudio/music/dingfang/libdownload/Downloader$Response;
    .locals 14

    .line 1
    new-instance v0, Lcom/auraudio/music/dingfang/libdownload/Downloader$Response;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/dingfang/libdownload/Downloader$Response;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 7
    .line 8
    invoke-virtual {v1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getStatus()Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    sget-object v2, Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;->CANCELLED:Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 13
    .line 14
    const/4 v3, 0x1

    .line 15
    if-ne v1, v2, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0, v3}, Lcom/auraudio/music/dingfang/libdownload/Downloader$Response;->setCancelled(Z)V

    .line 18
    .line 19
    .line 20
    return-object v0

    .line 21
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 22
    .line 23
    invoke-virtual {v1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getStatus()Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    sget-object v4, Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;->PAUSED:Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 28
    .line 29
    if-ne v1, v4, :cond_1

    .line 30
    .line 31
    invoke-virtual {v0, v3}, Lcom/auraudio/music/dingfang/libdownload/Downloader$Response;->setPaused(Z)V

    .line 32
    .line 33
    .line 34
    return-object v0

    .line 35
    :cond_1
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 36
    .line 37
    sget-object v5, Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;->RUNNING:Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 38
    .line 39
    invoke-virtual {v1, v5}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->setStatus(Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;)V

    .line 40
    .line 41
    .line 42
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 43
    .line 44
    invoke-virtual {v1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getFileName()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    iget-object v5, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 49
    .line 50
    invoke-virtual {v5}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getDirPath()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    invoke-static {v5, v1}, Lcom/auraudio/music/dingfang/libdownload/util/Utils;->getTempPath(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v5

    .line 58
    iput-object v5, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->tempPath:Ljava/lang/String;

    .line 59
    .line 60
    new-instance v5, Ljava/io/File;

    .line 61
    .line 62
    iget-object v6, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->tempPath:Ljava/lang/String;

    .line 63
    .line 64
    invoke-direct {v5, v6}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->getInstance()Lcom/auraudio/music/dingfang/libdownload/Downloader;

    .line 68
    .line 69
    .line 70
    move-result-object v6

    .line 71
    invoke-virtual {v6, v5}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->getDocumentFile(Ljava/io/File;)Lr0/a;

    .line 72
    .line 73
    .line 74
    move-result-object v6

    .line 75
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->getDownloadModelIfAlreadyPresentInDatabase()Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;

    .line 76
    .line 77
    .line 78
    move-result-object v7

    .line 79
    const/4 v8, 0x0

    .line 80
    const-wide/16 v9, 0x0

    .line 81
    .line 82
    if-eqz v7, :cond_4

    .line 83
    .line 84
    if-eqz v6, :cond_2

    .line 85
    .line 86
    invoke-virtual {v6}, Lr0/a;->f()Z

    .line 87
    .line 88
    .line 89
    move-result v11

    .line 90
    goto :goto_0

    .line 91
    :catchall_0
    move-exception v0

    .line 92
    goto/16 :goto_9

    .line 93
    .line 94
    :catch_0
    move-exception v1

    .line 95
    goto/16 :goto_7

    .line 96
    .line 97
    :cond_2
    invoke-virtual {v5}, Ljava/io/File;->exists()Z

    .line 98
    .line 99
    .line 100
    move-result v11

    .line 101
    :goto_0
    if-eqz v11, :cond_3

    .line 102
    .line 103
    iget-object v11, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 104
    .line 105
    invoke-virtual {v7}, Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;->getTotalBytes()J

    .line 106
    .line 107
    .line 108
    move-result-wide v12

    .line 109
    invoke-virtual {v11, v12, v13}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->setTotalBytes(J)V

    .line 110
    .line 111
    .line 112
    iget-object v11, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 113
    .line 114
    invoke-virtual {v7}, Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;->getDownloadedBytes()J

    .line 115
    .line 116
    .line 117
    move-result-wide v12

    .line 118
    invoke-virtual {v11, v12, v13}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->setDownloadedBytes(J)V

    .line 119
    .line 120
    .line 121
    goto :goto_1

    .line 122
    :cond_3
    iget-object v7, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 123
    .line 124
    invoke-virtual {v7, v9, v10}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->setDownloadedBytes(J)V

    .line 125
    .line 126
    .line 127
    iget-object v7, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 128
    .line 129
    invoke-virtual {v7, v9, v10}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->setTotalBytes(J)V

    .line 130
    .line 131
    .line 132
    move-object v7, v8

    .line 133
    :cond_4
    :goto_1
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->getInstance()Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;

    .line 134
    .line 135
    .line 136
    move-result-object v11

    .line 137
    invoke-virtual {v11}, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->getHttpClient()Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;

    .line 138
    .line 139
    .line 140
    move-result-object v11

    .line 141
    iput-object v11, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->httpClient:Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;

    .line 142
    .line 143
    iget-object v12, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 144
    .line 145
    invoke-interface {v11, v12}, Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;->connect(Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)V

    .line 146
    .line 147
    .line 148
    iget-object v11, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 149
    .line 150
    invoke-virtual {v11}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getStatus()Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 151
    .line 152
    .line 153
    move-result-object v11

    .line 154
    if-ne v11, v2, :cond_5

    .line 155
    .line 156
    invoke-virtual {v0, v3}, Lcom/auraudio/music/dingfang/libdownload/Downloader$Response;->setCancelled(Z)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 157
    .line 158
    .line 159
    :goto_2
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->outputStream:Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadOutputStream;

    .line 160
    .line 161
    invoke-direct {p0, v1}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->closeAllSafely(Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadOutputStream;)V

    .line 162
    .line 163
    .line 164
    return-object v0

    .line 165
    :cond_5
    :try_start_1
    iget-object v11, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 166
    .line 167
    invoke-virtual {v11}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getStatus()Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 168
    .line 169
    .line 170
    move-result-object v11

    .line 171
    if-ne v11, v4, :cond_6

    .line 172
    .line 173
    invoke-virtual {v0, v3}, Lcom/auraudio/music/dingfang/libdownload/Downloader$Response;->setPaused(Z)V

    .line 174
    .line 175
    .line 176
    goto :goto_2

    .line 177
    :cond_6
    iget-object v11, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->httpClient:Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;

    .line 178
    .line 179
    iget-object v12, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 180
    .line 181
    invoke-static {v11, v12}, Lcom/auraudio/music/dingfang/libdownload/util/Utils;->getRedirectedConnectionIfAny(Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;

    .line 182
    .line 183
    .line 184
    move-result-object v11

    .line 185
    iput-object v11, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->httpClient:Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;

    .line 186
    .line 187
    invoke-interface {v11}, Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;->getResponseCode()I

    .line 188
    .line 189
    .line 190
    move-result v11

    .line 191
    iput v11, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->responseCode:I

    .line 192
    .line 193
    iget-object v11, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->httpClient:Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;

    .line 194
    .line 195
    const-string v12, "ETag"

    .line 196
    .line 197
    invoke-interface {v11, v12}, Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;->getResponseHeader(Ljava/lang/String;)Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v11

    .line 201
    iput-object v11, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->eTag:Ljava/lang/String;

    .line 202
    .line 203
    invoke-direct {p0, v7}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->checkIfFreshStartRequiredAndStart(Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;)Z

    .line 204
    .line 205
    .line 206
    move-result v11

    .line 207
    if-eqz v11, :cond_7

    .line 208
    .line 209
    goto :goto_3

    .line 210
    :cond_7
    move-object v8, v7

    .line 211
    :goto_3
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->isSuccessful()Z

    .line 212
    .line 213
    .line 214
    move-result v7

    .line 215
    if-nez v7, :cond_8

    .line 216
    .line 217
    new-instance v1, Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;

    .line 218
    .line 219
    invoke-direct {v1}, Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;-><init>()V

    .line 220
    .line 221
    .line 222
    invoke-virtual {v1, v3}, Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;->setServerError(Z)V

    .line 223
    .line 224
    .line 225
    iget-object v2, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->httpClient:Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;

    .line 226
    .line 227
    invoke-interface {v2}, Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;->getErrorStream()Ljava/io/InputStream;

    .line 228
    .line 229
    .line 230
    move-result-object v2

    .line 231
    iget v4, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->responseCode:I

    .line 232
    .line 233
    invoke-direct {p0, v2, v4}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->convertStreamToString(Ljava/io/InputStream;I)Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v2

    .line 237
    invoke-virtual {v1, v2}, Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;->setServerErrorMessage(Ljava/lang/String;)V

    .line 238
    .line 239
    .line 240
    iget-object v2, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->httpClient:Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;

    .line 241
    .line 242
    invoke-interface {v2}, Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;->getHeaderFields()Ljava/util/Map;

    .line 243
    .line 244
    .line 245
    move-result-object v2

    .line 246
    invoke-virtual {v1, v2}, Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;->setHeaderFields(Ljava/util/Map;)V

    .line 247
    .line 248
    .line 249
    iget v2, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->responseCode:I

    .line 250
    .line 251
    invoke-virtual {v1, v2}, Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;->setResponseCode(I)V

    .line 252
    .line 253
    .line 254
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/libdownload/Downloader$Response;->setError(Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;)V

    .line 255
    .line 256
    .line 257
    goto :goto_2

    .line 258
    :cond_8
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->setResumeSupportedOrNot()V

    .line 259
    .line 260
    .line 261
    iget-object v7, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 262
    .line 263
    invoke-virtual {v7}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getTotalBytes()J

    .line 264
    .line 265
    .line 266
    move-result-wide v11

    .line 267
    iput-wide v11, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->totalBytes:J

    .line 268
    .line 269
    iget-boolean v7, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->isResumeSupported:Z

    .line 270
    .line 271
    if-nez v7, :cond_9

    .line 272
    .line 273
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->deleteTempFile()V

    .line 274
    .line 275
    .line 276
    :cond_9
    iget-wide v11, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->totalBytes:J

    .line 277
    .line 278
    cmp-long v7, v11, v9

    .line 279
    .line 280
    if-nez v7, :cond_a

    .line 281
    .line 282
    iget-object v7, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->httpClient:Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;

    .line 283
    .line 284
    invoke-interface {v7}, Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;->getContentLength()J

    .line 285
    .line 286
    .line 287
    move-result-wide v11

    .line 288
    iput-wide v11, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->totalBytes:J

    .line 289
    .line 290
    iget-object v7, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 291
    .line 292
    invoke-virtual {v7, v11, v12}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->setTotalBytes(J)V

    .line 293
    .line 294
    .line 295
    :cond_a
    if-nez v8, :cond_b

    .line 296
    .line 297
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->removeNoMoreNeededModelFromDatabase()V

    .line 298
    .line 299
    .line 300
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->createAndInsertNewModel()V

    .line 301
    .line 302
    .line 303
    :cond_b
    iget-object v7, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 304
    .line 305
    invoke-virtual {v7}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getStatus()Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 306
    .line 307
    .line 308
    move-result-object v7

    .line 309
    if-ne v7, v2, :cond_c

    .line 310
    .line 311
    invoke-virtual {v0, v3}, Lcom/auraudio/music/dingfang/libdownload/Downloader$Response;->setCancelled(Z)V

    .line 312
    .line 313
    .line 314
    goto/16 :goto_2

    .line 315
    .line 316
    :cond_c
    iget-object v7, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 317
    .line 318
    invoke-virtual {v7}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getStatus()Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 319
    .line 320
    .line 321
    move-result-object v7

    .line 322
    if-ne v7, v4, :cond_d

    .line 323
    .line 324
    invoke-virtual {v0, v3}, Lcom/auraudio/music/dingfang/libdownload/Downloader$Response;->setPaused(Z)V

    .line 325
    .line 326
    .line 327
    goto/16 :goto_2

    .line 328
    .line 329
    :cond_d
    iget-object v7, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 330
    .line 331
    invoke-virtual {v7}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->deliverStartEvent()V

    .line 332
    .line 333
    .line 334
    iget-object v7, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->httpClient:Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;

    .line 335
    .line 336
    invoke-interface {v7}, Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;->getInputStream()Ljava/io/InputStream;

    .line 337
    .line 338
    .line 339
    move-result-object v7

    .line 340
    iput-object v7, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->inputStream:Ljava/io/InputStream;

    .line 341
    .line 342
    const/16 v7, 0x1000

    .line 343
    .line 344
    new-array v8, v7, [B

    .line 345
    .line 346
    if-eqz v6, :cond_e

    .line 347
    .line 348
    goto :goto_4

    .line 349
    :cond_e
    invoke-virtual {v5}, Ljava/io/File;->exists()Z

    .line 350
    .line 351
    .line 352
    move-result v11

    .line 353
    if-nez v11, :cond_10

    .line 354
    .line 355
    invoke-virtual {v5}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 356
    .line 357
    .line 358
    move-result-object v11

    .line 359
    if-eqz v11, :cond_f

    .line 360
    .line 361
    invoke-virtual {v5}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 362
    .line 363
    .line 364
    move-result-object v11

    .line 365
    invoke-virtual {v11}, Ljava/io/File;->exists()Z

    .line 366
    .line 367
    .line 368
    move-result v11

    .line 369
    if-nez v11, :cond_f

    .line 370
    .line 371
    invoke-virtual {v5}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 372
    .line 373
    .line 374
    move-result-object v11

    .line 375
    invoke-virtual {v11}, Ljava/io/File;->mkdirs()Z

    .line 376
    .line 377
    .line 378
    move-result v11

    .line 379
    if-eqz v11, :cond_10

    .line 380
    .line 381
    invoke-virtual {v5}, Ljava/io/File;->createNewFile()Z

    .line 382
    .line 383
    .line 384
    goto :goto_4

    .line 385
    :cond_f
    invoke-virtual {v5}, Ljava/io/File;->createNewFile()Z

    .line 386
    .line 387
    .line 388
    :cond_10
    :goto_4
    if-eqz v6, :cond_11

    .line 389
    .line 390
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->getInstance()Lcom/auraudio/music/dingfang/libdownload/Downloader;

    .line 391
    .line 392
    .line 393
    move-result-object v11

    .line 394
    invoke-virtual {v11, v5}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->open(Ljava/io/File;)Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadOutputStream;

    .line 395
    .line 396
    .line 397
    move-result-object v5

    .line 398
    goto :goto_5

    .line 399
    :cond_11
    invoke-static {v5}, Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadRandomAccessFile;->create(Ljava/io/File;)Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadOutputStream;

    .line 400
    .line 401
    .line 402
    move-result-object v5

    .line 403
    :goto_5
    iput-object v5, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->outputStream:Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadOutputStream;

    .line 404
    .line 405
    iget-boolean v5, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->isResumeSupported:Z

    .line 406
    .line 407
    if-eqz v5, :cond_12

    .line 408
    .line 409
    iget-object v5, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 410
    .line 411
    invoke-virtual {v5}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getDownloadedBytes()J

    .line 412
    .line 413
    .line 414
    move-result-wide v11

    .line 415
    cmp-long v5, v11, v9

    .line 416
    .line 417
    if-eqz v5, :cond_12

    .line 418
    .line 419
    iget-object v5, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->outputStream:Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadOutputStream;

    .line 420
    .line 421
    iget-object v9, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 422
    .line 423
    invoke-virtual {v9}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getDownloadedBytes()J

    .line 424
    .line 425
    .line 426
    move-result-wide v9

    .line 427
    invoke-interface {v5, v9, v10}, Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadOutputStream;->seek(J)V

    .line 428
    .line 429
    .line 430
    :cond_12
    iget-object v5, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 431
    .line 432
    invoke-virtual {v5}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getStatus()Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 433
    .line 434
    .line 435
    move-result-object v5

    .line 436
    if-ne v5, v2, :cond_13

    .line 437
    .line 438
    invoke-virtual {v0, v3}, Lcom/auraudio/music/dingfang/libdownload/Downloader$Response;->setCancelled(Z)V

    .line 439
    .line 440
    .line 441
    goto/16 :goto_2

    .line 442
    .line 443
    :cond_13
    iget-object v2, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 444
    .line 445
    invoke-virtual {v2}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getStatus()Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 446
    .line 447
    .line 448
    move-result-object v2

    .line 449
    if-ne v2, v4, :cond_14

    .line 450
    .line 451
    invoke-virtual {v0, v3}, Lcom/auraudio/music/dingfang/libdownload/Downloader$Response;->setPaused(Z)V

    .line 452
    .line 453
    .line 454
    goto/16 :goto_2

    .line 455
    .line 456
    :cond_14
    if-nez v6, :cond_15

    .line 457
    .line 458
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->insufficientFreeSpace()Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;

    .line 459
    .line 460
    .line 461
    move-result-object v2

    .line 462
    if-eqz v2, :cond_15

    .line 463
    .line 464
    invoke-virtual {v0, v3}, Lcom/auraudio/music/dingfang/libdownload/Downloader$Response;->setPaused(Z)V

    .line 465
    .line 466
    .line 467
    invoke-virtual {v0, v2}, Lcom/auraudio/music/dingfang/libdownload/Downloader$Response;->setError(Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;)V

    .line 468
    .line 469
    .line 470
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->getInstance()Lcom/auraudio/music/dingfang/libdownload/Downloader;

    .line 471
    .line 472
    .line 473
    move-result-object v1

    .line 474
    iget-object v4, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->progress:Lcom/auraudio/music/dingfang/libdownload/Downloader$Progress;

    .line 475
    .line 476
    iget v4, v4, Lcom/auraudio/music/dingfang/libdownload/Downloader$Progress;->downloadId:I

    .line 477
    .line 478
    invoke-virtual {v1, v4, v2}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->notifyOnError(ILcom/auraudio/music/dingfang/libdownload/Downloader$Error;)V

    .line 479
    .line 480
    .line 481
    goto/16 :goto_2

    .line 482
    .line 483
    :cond_15
    iget-object v2, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->inputStream:Ljava/io/InputStream;

    .line 484
    .line 485
    const/4 v4, 0x0

    .line 486
    invoke-virtual {v2, v8, v4, v7}, Ljava/io/InputStream;->read([BII)I

    .line 487
    .line 488
    .line 489
    move-result v2

    .line 490
    const/4 v5, -0x1

    .line 491
    if-ne v2, v5, :cond_16

    .line 492
    .line 493
    iget-object v2, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 494
    .line 495
    invoke-virtual {v2}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getDirPath()Ljava/lang/String;

    .line 496
    .line 497
    .line 498
    move-result-object v2

    .line 499
    invoke-static {v2, v1}, Lcom/auraudio/music/dingfang/libdownload/util/Utils;->getPath(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 500
    .line 501
    .line 502
    move-result-object v1

    .line 503
    iget-object v2, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->tempPath:Ljava/lang/String;

    .line 504
    .line 505
    invoke-static {v2, v1}, Lcom/auraudio/music/dingfang/libdownload/util/Utils;->renameFileName(Ljava/lang/String;Ljava/lang/String;)V

    .line 506
    .line 507
    .line 508
    invoke-virtual {v0, v3}, Lcom/auraudio/music/dingfang/libdownload/Downloader$Response;->setSuccessful(Z)V

    .line 509
    .line 510
    .line 511
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->removeNoMoreNeededModelFromDatabase()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 512
    .line 513
    .line 514
    :goto_6
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->outputStream:Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadOutputStream;

    .line 515
    .line 516
    invoke-direct {p0, v1}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->closeAllSafely(Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadOutputStream;)V

    .line 517
    .line 518
    .line 519
    goto :goto_8

    .line 520
    :cond_16
    :try_start_2
    iget-object v5, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->outputStream:Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadOutputStream;

    .line 521
    .line 522
    invoke-interface {v5, v8, v4, v2}, Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadOutputStream;->write([BII)V

    .line 523
    .line 524
    .line 525
    iget-object v4, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 526
    .line 527
    invoke-virtual {v4}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getDownloadedBytes()J

    .line 528
    .line 529
    .line 530
    move-result-wide v9

    .line 531
    int-to-long v11, v2

    .line 532
    add-long/2addr v9, v11

    .line 533
    invoke-virtual {v4, v9, v10}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->setDownloadedBytes(J)V

    .line 534
    .line 535
    .line 536
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->sendProgress()V

    .line 537
    .line 538
    .line 539
    iget-object v2, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->outputStream:Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadOutputStream;

    .line 540
    .line 541
    invoke-direct {p0, v2}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->syncIfRequired(Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadOutputStream;)V

    .line 542
    .line 543
    .line 544
    iget-object v2, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 545
    .line 546
    invoke-virtual {v2}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getStatus()Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 547
    .line 548
    .line 549
    move-result-object v2

    .line 550
    sget-object v4, Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;->CANCELLED:Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 551
    .line 552
    if-ne v2, v4, :cond_17

    .line 553
    .line 554
    invoke-virtual {v0, v3}, Lcom/auraudio/music/dingfang/libdownload/Downloader$Response;->setCancelled(Z)V

    .line 555
    .line 556
    .line 557
    goto/16 :goto_2

    .line 558
    .line 559
    :cond_17
    iget-object v2, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 560
    .line 561
    invoke-virtual {v2}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getStatus()Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 562
    .line 563
    .line 564
    move-result-object v2

    .line 565
    sget-object v4, Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;->PAUSED:Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 566
    .line 567
    if-ne v2, v4, :cond_14

    .line 568
    .line 569
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->outputStream:Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadOutputStream;

    .line 570
    .line 571
    invoke-direct {p0, v1}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->sync(Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadOutputStream;)V

    .line 572
    .line 573
    .line 574
    invoke-virtual {v0, v3}, Lcom/auraudio/music/dingfang/libdownload/Downloader$Response;->setPaused(Z)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 575
    .line 576
    .line 577
    goto/16 :goto_2

    .line 578
    .line 579
    :goto_7
    :try_start_3
    iget-boolean v2, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->isResumeSupported:Z

    .line 580
    .line 581
    if-nez v2, :cond_18

    .line 582
    .line 583
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->deleteTempFile()V

    .line 584
    .line 585
    .line 586
    :cond_18
    new-instance v2, Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;

    .line 587
    .line 588
    invoke-direct {v2}, Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;-><init>()V

    .line 589
    .line 590
    .line 591
    invoke-virtual {v2, v3}, Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;->setDownloadError(Z)V

    .line 592
    .line 593
    .line 594
    invoke-virtual {v2, v1}, Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;->setDownloadException(Ljava/lang/Throwable;)V

    .line 595
    .line 596
    .line 597
    invoke-static {v2}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->getDownloadErrorMsg(Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;)Ljava/lang/String;

    .line 598
    .line 599
    .line 600
    move-result-object v1

    .line 601
    invoke-virtual {v2, v1}, Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;->setDownloadErrorMessage(Ljava/lang/String;)V

    .line 602
    .line 603
    .line 604
    invoke-virtual {v0, v2}, Lcom/auraudio/music/dingfang/libdownload/Downloader$Response;->setError(Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 605
    .line 606
    .line 607
    goto :goto_6

    .line 608
    :goto_8
    return-object v0

    .line 609
    :goto_9
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->outputStream:Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadOutputStream;

    .line 610
    .line 611
    invoke-direct {p0, v1}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->closeAllSafely(Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadOutputStream;)V

    .line 612
    .line 613
    .line 614
    throw v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "DownloadTask{request="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, ", responseCode="

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget v1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->responseCode:I

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v1, ", eTag=\'"

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->eTag:Ljava/lang/String;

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
    const-string v2, ", isResumeSupported="

    .line 42
    .line 43
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    iget-boolean v2, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->isResumeSupported:Z

    .line 47
    .line 48
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    const-string v2, ", tempPath=\'"

    .line 52
    .line 53
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    iget-object v2, p0, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadTask;->tempPath:Ljava/lang/String;

    .line 57
    .line 58
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    const/16 v1, 0x7d

    .line 65
    .line 66
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    return-object v0
.end method
