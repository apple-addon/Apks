.class public Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/libdownload/Downloader;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "DownloaderConfig"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;
    }
.end annotation


# static fields
.field public static final FREE_SPACE_NO_LIMIT:J = -0x1L


# instance fields
.field private connectTimeout:I

.field private databaseEnabled:Z

.field private freeSpaceLimit:J

.field private httpClient:Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;

.field private isDebug:Z

.field private readTimeout:I

.field private userAgent:Ljava/lang/String;


# direct methods
.method private constructor <init>(Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;)V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iget v0, p1, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;->readTimeout:I

    iput v0, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;->readTimeout:I

    .line 4
    iget v0, p1, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;->connectTimeout:I

    iput v0, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;->connectTimeout:I

    .line 5
    iget-object v0, p1, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;->userAgent:Ljava/lang/String;

    iput-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;->userAgent:Ljava/lang/String;

    .line 6
    iget-object v0, p1, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;->httpClient:Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;

    iput-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;->httpClient:Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;

    .line 7
    iget-boolean v0, p1, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;->databaseEnabled:Z

    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;->databaseEnabled:Z

    .line 8
    iget-boolean v0, p1, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;->isDebug:Z

    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;->isDebug:Z

    .line 9
    iget-wide v0, p1, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;->freeSpaceLimit:J

    iput-wide v0, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;->freeSpaceLimit:J

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;Lcom/auraudio/music/dingfang/libdownload/Downloader$1;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;-><init>(Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;)V

    return-void
.end method

.method public static synthetic access$300(Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;->databaseEnabled:Z

    .line 2
    .line 3
    return p0
.end method

.method public static newBuilder()Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public getConnectTimeout()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;->connectTimeout:I

    .line 2
    .line 3
    return v0
.end method

.method public getFreeSpaceLimit()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;->freeSpaceLimit:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getHttpClient()Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;->httpClient:Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;

    .line 2
    .line 3
    return-object v0
.end method

.method public getReadTimeout()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;->readTimeout:I

    .line 2
    .line 3
    return v0
.end method

.method public getUserAgent()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;->userAgent:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public isDatabaseEnabled()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;->databaseEnabled:Z

    .line 2
    .line 3
    return v0
.end method

.method public isDebugEnabled()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;->isDebug:Z

    .line 2
    .line 3
    return v0
.end method

.method public setConnectTimeout(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;->connectTimeout:I

    .line 2
    .line 3
    return-void
.end method

.method public setDatabaseEnabled(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;->databaseEnabled:Z

    .line 2
    .line 3
    return-void
.end method

.method public setDebug(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;->isDebug:Z

    .line 2
    .line 3
    return-void
.end method

.method public setFreeSpaceLimit(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;->freeSpaceLimit:J

    .line 2
    .line 3
    return-void
.end method

.method public setHttpClient(Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;->httpClient:Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;

    .line 2
    .line 3
    return-void
.end method

.method public setReadTimeout(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;->readTimeout:I

    .line 2
    .line 3
    return-void
.end method

.method public setUserAgent(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;->userAgent:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
