.class Lcom/auraudio/music/dingfang/download/DownloadManagerService2$MyDownloadRunnable;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/download/DownloadManagerService2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "MyDownloadRunnable"
.end annotation


# instance fields
.field mLocalFile:Ljava/io/File;

.field request:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Request;

.field final synthetic this$0:Lcom/auraudio/music/dingfang/download/DownloadManagerService2;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/download/DownloadManagerService2;Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Request;Ljava/io/File;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2$MyDownloadRunnable;->this$0:Lcom/auraudio/music/dingfang/download/DownloadManagerService2;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2$MyDownloadRunnable;->request:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Request;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2$MyDownloadRunnable;->mLocalFile:Ljava/io/File;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2$MyDownloadRunnable;->this$0:Lcom/auraudio/music/dingfang/download/DownloadManagerService2;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2$MyDownloadRunnable;->request:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Request;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2$MyDownloadRunnable;->mLocalFile:Ljava/io/File;

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->access$200(Lcom/auraudio/music/dingfang/download/DownloadManagerService2;Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Request;Ljava/io/File;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
