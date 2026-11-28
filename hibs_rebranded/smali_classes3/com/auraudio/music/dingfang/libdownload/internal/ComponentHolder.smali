.class public Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final INSTANCE:Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;


# instance fields
.field private config:Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;

.field private connectTimeout:I

.field private context:Landroid/content/Context;

.field private dbHelper:Lcom/auraudio/music/dingfang/libdownload/db/DbHelper;

.field private httpClient:Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;

.field private isDebug:Z

.field private readTimeout:I

.field private userAgent:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->INSTANCE:Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;

    .line 7
    .line 8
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

.method public static getInstance()Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->INSTANCE:Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public getConfig()Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->config:Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;

    .line 2
    .line 3
    return-object v0
.end method

.method public getConnectTimeout()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->connectTimeout:I

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    iget v1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->connectTimeout:I

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    const/16 v1, 0x4e20

    .line 13
    .line 14
    iput v1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->connectTimeout:I

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception v1

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    :goto_0
    monitor-exit v0

    .line 20
    goto :goto_2

    .line 21
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    throw v1

    .line 23
    :cond_1
    :goto_2
    iget v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->connectTimeout:I

    .line 24
    .line 25
    return v0
.end method

.method public getContext()Landroid/content/Context;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->context:Landroid/content/Context;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDbHelper()Lcom/auraudio/music/dingfang/libdownload/db/DbHelper;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->dbHelper:Lcom/auraudio/music/dingfang/libdownload/db/DbHelper;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->dbHelper:Lcom/auraudio/music/dingfang/libdownload/db/DbHelper;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/dingfang/libdownload/db/NoOpsDbHelper;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/auraudio/music/dingfang/libdownload/db/NoOpsDbHelper;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object v1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->dbHelper:Lcom/auraudio/music/dingfang/libdownload/db/DbHelper;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    monitor-exit v0

    .line 23
    goto :goto_2

    .line 24
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw v1

    .line 26
    :cond_1
    :goto_2
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->dbHelper:Lcom/auraudio/music/dingfang/libdownload/db/DbHelper;

    .line 27
    .line 28
    return-object v0
.end method

.method public getHttpClient()Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->httpClient:Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->httpClient:Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/dingfang/libdownload/httpclient/DefaultHttpClient;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/auraudio/music/dingfang/libdownload/httpclient/DefaultHttpClient;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object v1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->httpClient:Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    monitor-exit v0

    .line 23
    goto :goto_2

    .line 24
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw v1

    .line 26
    :cond_1
    :goto_2
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->httpClient:Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;

    .line 27
    .line 28
    invoke-interface {v0}, Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;->clone()Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    return-object v0
.end method

.method public getReadTimeout()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->readTimeout:I

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    iget v1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->readTimeout:I

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    const/16 v1, 0x4e20

    .line 13
    .line 14
    iput v1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->readTimeout:I

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception v1

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    :goto_0
    monitor-exit v0

    .line 20
    goto :goto_2

    .line 21
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    throw v1

    .line 23
    :cond_1
    :goto_2
    iget v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->readTimeout:I

    .line 24
    .line 25
    return v0
.end method

.method public getUserAgent()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->userAgent:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->userAgent:Ljava/lang/String;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    const-string v1, "Downloader"

    .line 13
    .line 14
    iput-object v1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->userAgent:Ljava/lang/String;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception v1

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    :goto_0
    monitor-exit v0

    .line 20
    goto :goto_2

    .line 21
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    throw v1

    .line 23
    :cond_1
    :goto_2
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->userAgent:Ljava/lang/String;

    .line 24
    .line 25
    return-object v0
.end method

.method public init(Landroid/content/Context;Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;)V
    .locals 2

    .line 1
    invoke-virtual {p2}, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;->getReadTimeout()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->readTimeout:I

    .line 6
    .line 7
    invoke-virtual {p2}, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;->getConnectTimeout()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iput v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->connectTimeout:I

    .line 12
    .line 13
    invoke-virtual {p2}, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;->getUserAgent()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->userAgent:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {p2}, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;->getHttpClient()Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iput-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->httpClient:Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;

    .line 24
    .line 25
    invoke-virtual {p2}, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;->isDatabaseEnabled()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    new-instance v0, Lcom/auraudio/music/dingfang/libdownload/db/AppDbHelper;

    .line 32
    .line 33
    invoke-direct {v0, p1}, Lcom/auraudio/music/dingfang/libdownload/db/AppDbHelper;-><init>(Landroid/content/Context;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    new-instance v0, Lcom/auraudio/music/dingfang/libdownload/db/NoOpsDbHelper;

    .line 38
    .line 39
    invoke-direct {v0}, Lcom/auraudio/music/dingfang/libdownload/db/NoOpsDbHelper;-><init>()V

    .line 40
    .line 41
    .line 42
    :goto_0
    iput-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->dbHelper:Lcom/auraudio/music/dingfang/libdownload/db/DbHelper;

    .line 43
    .line 44
    invoke-virtual {p2}, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;->isDatabaseEnabled()Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_1

    .line 49
    .line 50
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->getInstance()Lcom/auraudio/music/dingfang/libdownload/Downloader;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    const/16 v1, 0x1e

    .line 55
    .line 56
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->cleanUp(I)V

    .line 57
    .line 58
    .line 59
    :cond_1
    invoke-virtual {p2}, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;->isDebugEnabled()Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->isDebug:Z

    .line 64
    .line 65
    iput-object p1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->context:Landroid/content/Context;

    .line 66
    .line 67
    iput-object p2, p0, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->config:Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;

    .line 68
    .line 69
    return-void
.end method

.method public isDebug()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->isDebug:Z

    .line 2
    .line 3
    return v0
.end method
