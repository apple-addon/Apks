.class Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "State"
.end annotation


# instance fields
.field public mCountRetry:Z

.field public mFilename:Ljava/lang/String;

.field public mGotData:Z

.field public mMimeType:Ljava/lang/String;

.field public mNewUri:Ljava/lang/String;

.field public mRedirectCount:I

.field public mRequestUri:Ljava/lang/String;

.field public mRetryAfter:I

.field public mStream:Ljava/io/FileOutputStream;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mCountRetry:Z

    .line 6
    .line 7
    iput v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mRetryAfter:I

    .line 8
    .line 9
    iput v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mRedirectCount:I

    .line 10
    .line 11
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mGotData:Z

    .line 12
    .line 13
    iget-object v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mMimeType:Ljava/lang/String;

    .line 14
    .line 15
    invoke-static {v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;->access$000(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mMimeType:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v0, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mUri:Ljava/lang/String;

    .line 22
    .line 23
    iput-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mRequestUri:Ljava/lang/String;

    .line 24
    .line 25
    iget-object p1, p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mFileName:Ljava/lang/String;

    .line 26
    .line 27
    iput-object p1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$State;->mFilename:Ljava/lang/String;

    .line 28
    .line 29
    return-void
.end method
