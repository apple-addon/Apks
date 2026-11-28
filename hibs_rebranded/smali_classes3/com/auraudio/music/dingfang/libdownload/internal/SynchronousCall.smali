.class public Lcom/auraudio/music/dingfang/libdownload/internal/SynchronousCall;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/dingfang/libdownload/internal/SynchronousCall;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public execute()Lcom/auraudio/music/dingfang/libdownload/Downloader$Response;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/internal/SynchronousCall;->request:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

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
    return-object v0
.end method
