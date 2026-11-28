.class public Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/dingfang/libdownload/Downloader$RequestBuilder;


# instance fields
.field connectTimeout:I

.field dirPath:Ljava/lang/String;

.field downloadId:I

.field fileName:Ljava/lang/String;

.field headerMap:Ljava/util/HashMap;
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

.field priority:Lcom/auraudio/music/dingfang/libdownload/Downloader$Priority;

.field readTimeout:I

.field status:Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

.field tag:Ljava/lang/Object;

.field url:Ljava/lang/String;

.field userAgent:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/auraudio/music/dingfang/libdownload/Downloader$Priority;->MEDIUM:Lcom/auraudio/music/dingfang/libdownload/Downloader$Priority;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->priority:Lcom/auraudio/music/dingfang/libdownload/Downloader$Priority;

    .line 7
    .line 8
    iput-object p1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->url:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p2, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->dirPath:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p3, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->fileName:Ljava/lang/String;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public build()Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;-><init>(Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public bridge synthetic setConnectTimeout(I)Lcom/auraudio/music/dingfang/libdownload/Downloader$RequestBuilder;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->setConnectTimeout(I)Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;

    move-result-object p1

    return-object p1
.end method

.method public setConnectTimeout(I)Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;
    .locals 0

    .line 2
    iput p1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->connectTimeout:I

    return-object p0
.end method

.method public bridge synthetic setDownloadId(I)Lcom/auraudio/music/dingfang/libdownload/Downloader$RequestBuilder;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->setDownloadId(I)Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;

    move-result-object p1

    return-object p1
.end method

.method public setDownloadId(I)Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;
    .locals 0

    .line 2
    iput p1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->downloadId:I

    return-object p0
.end method

.method public bridge synthetic setHeader(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/dingfang/libdownload/Downloader$RequestBuilder;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->setHeader(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;

    move-result-object p1

    return-object p1
.end method

.method public setHeader(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->headerMap:Ljava/util/HashMap;

    if-nez v0, :cond_0

    .line 3
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->headerMap:Ljava/util/HashMap;

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->headerMap:Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    if-nez v0, :cond_1

    .line 5
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->headerMap:Ljava/util/HashMap;

    invoke-virtual {v1, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    :cond_1
    invoke-interface {v0, p2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_2

    .line 8
    invoke-interface {v0, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_2
    return-object p0
.end method

.method public bridge synthetic setPriority(Lcom/auraudio/music/dingfang/libdownload/Downloader$Priority;)Lcom/auraudio/music/dingfang/libdownload/Downloader$RequestBuilder;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->setPriority(Lcom/auraudio/music/dingfang/libdownload/Downloader$Priority;)Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;

    move-result-object p1

    return-object p1
.end method

.method public setPriority(Lcom/auraudio/music/dingfang/libdownload/Downloader$Priority;)Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;
    .locals 0

    .line 2
    iput-object p1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->priority:Lcom/auraudio/music/dingfang/libdownload/Downloader$Priority;

    return-object p0
.end method

.method public bridge synthetic setReadTimeout(I)Lcom/auraudio/music/dingfang/libdownload/Downloader$RequestBuilder;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->setReadTimeout(I)Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;

    move-result-object p1

    return-object p1
.end method

.method public setReadTimeout(I)Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;
    .locals 0

    .line 2
    iput p1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->readTimeout:I

    return-object p0
.end method

.method public bridge synthetic setStatus(Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;)Lcom/auraudio/music/dingfang/libdownload/Downloader$RequestBuilder;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->setStatus(Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;)Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;

    move-result-object p1

    return-object p1
.end method

.method public setStatus(Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;)Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;
    .locals 0

    .line 2
    iput-object p1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->status:Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    return-object p0
.end method

.method public bridge synthetic setTag(Ljava/lang/Object;)Lcom/auraudio/music/dingfang/libdownload/Downloader$RequestBuilder;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->setTag(Ljava/lang/Object;)Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;

    move-result-object p1

    return-object p1
.end method

.method public setTag(Ljava/lang/Object;)Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;
    .locals 0

    .line 2
    iput-object p1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->tag:Ljava/lang/Object;

    return-object p0
.end method

.method public bridge synthetic setUserAgent(Ljava/lang/String;)Lcom/auraudio/music/dingfang/libdownload/Downloader$RequestBuilder;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->setUserAgent(Ljava/lang/String;)Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;

    move-result-object p1

    return-object p1
.end method

.method public setUserAgent(Ljava/lang/String;)Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;
    .locals 0

    .line 2
    iput-object p1, p0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->userAgent:Ljava/lang/String;

    return-object p0
.end method
