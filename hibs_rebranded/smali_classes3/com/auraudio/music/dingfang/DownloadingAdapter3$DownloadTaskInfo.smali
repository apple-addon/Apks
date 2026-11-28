.class public Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/DownloadingAdapter3;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "DownloadTaskInfo"
.end annotation


# instance fields
.field private dirPath:Ljava/lang/String;

.field private downloadId:I

.field private downloadedBytes:J

.field private failReason:Ljava/lang/String;

.field private fileName:Ljava/lang/String;

.field private status:Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

.field private tag:Ljava/lang/Object;

.field private totalBytes:J

.field private url:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->status:Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$002(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;)Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->status:Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$100(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->failReason:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$102(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->failReason:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$200(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->downloadedBytes:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static synthetic access$202(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;J)J
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->downloadedBytes:J

    .line 2
    .line 3
    return-wide p1
.end method

.method public static synthetic access$300(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->totalBytes:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static synthetic access$302(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;J)J
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->totalBytes:J

    .line 2
    .line 3
    return-wide p1
.end method

.method public static synthetic access$400(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->downloadId:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$700(Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->fileName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public getDirPath()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->dirPath:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDownloadId()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->downloadId:I

    .line 2
    .line 3
    return v0
.end method

.method public getDownloadedBytes()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->downloadedBytes:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getFailReason()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->failReason:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getFileName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->fileName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getStatus()Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->status:Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTag()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->tag:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTotalBytes()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->totalBytes:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getUrl()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public setDirPath(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->dirPath:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setDownloadId(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->downloadId:I

    .line 2
    .line 3
    return-void
.end method

.method public setDownloadedBytes(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->downloadedBytes:J

    .line 2
    .line 3
    return-void
.end method

.method public setFailReason(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->failReason:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setFileName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->fileName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setStatus(Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->status:Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 2
    .line 3
    return-void
.end method

.method public setTag(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->tag:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public setTotalBytes(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->totalBytes:J

    .line 2
    .line 3
    return-void
.end method

.method public setUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-void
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
    const-string v1, "DownloadTaskInfo{url=\'"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->url:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const/16 v1, 0x27

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v2, ", fileName=\'"

    .line 22
    .line 23
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    iget-object v2, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->fileName:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string v1, ", downloadId="

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    iget v1, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;->downloadId:I

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const/16 v1, 0x7d

    .line 45
    .line 46
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    return-object v0
.end method
