.class public Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Builder"
.end annotation


# instance fields
.field connectTimeout:I

.field databaseEnabled:Z

.field freeSpaceLimit:J

.field httpClient:Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;

.field isDebug:Z

.field readTimeout:I

.field userAgent:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x4e20

    .line 5
    .line 6
    iput v0, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;->readTimeout:I

    .line 7
    .line 8
    iput v0, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;->connectTimeout:I

    .line 9
    .line 10
    const-string v0, "Downloader"

    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;->userAgent:Ljava/lang/String;

    .line 13
    .line 14
    new-instance v0, Lcom/auraudio/music/dingfang/libdownload/httpclient/DefaultHttpClient;

    .line 15
    .line 16
    invoke-direct {v0}, Lcom/auraudio/music/dingfang/libdownload/httpclient/DefaultHttpClient;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;->httpClient:Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;->databaseEnabled:Z

    .line 23
    .line 24
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;->isDebug:Z

    .line 25
    .line 26
    const-wide/16 v0, -0x1

    .line 27
    .line 28
    iput-wide v0, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;->freeSpaceLimit:J

    .line 29
    .line 30
    return-void
.end method


# virtual methods
.method public build()Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;-><init>(Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;Lcom/auraudio/music/dingfang/libdownload/Downloader$1;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public setConnectTimeout(I)Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;->connectTimeout:I

    .line 2
    .line 3
    return-object p0
.end method

.method public setDatabaseEnabled(Z)Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;->databaseEnabled:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public setDebug(Z)Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;->isDebug:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public setFreeSpaceLimit(J)Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;->freeSpaceLimit:J

    .line 2
    .line 3
    return-object p0
.end method

.method public setHttpClient(Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;)Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;->httpClient:Lcom/auraudio/music/dingfang/libdownload/httpclient/HttpClient;

    .line 2
    .line 3
    return-object p0
.end method

.method public setReadTimeout(I)Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;->readTimeout:I

    .line 2
    .line 3
    return-object p0
.end method

.method public setUserAgent(Ljava/lang/String;)Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;->userAgent:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
