.class Lcom/auraudio/music/dingfang/DownloadingFragment3$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/DownloadingFragment3;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/DownloadingFragment3;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/DownloadingFragment3;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3$3;->this$0:Lcom/auraudio/music/dingfang/DownloadingFragment3;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/dingfang/DownloadingFragment3$3;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/DownloadingFragment3$3;->lambda$onDownloadComplete$0(I)V

    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/dingfang/DownloadingFragment3$3;ILcom/auraudio/music/dingfang/libdownload/Downloader$Error;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/dingfang/DownloadingFragment3$3;->lambda$onError$1(ILcom/auraudio/music/dingfang/libdownload/Downloader$Error;)V

    return-void
.end method

.method private synthetic lambda$onDownloadComplete$0(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3$3;->this$0:Lcom/auraudio/music/dingfang/DownloadingFragment3;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/dingfang/DownloadingFragment3;->access$100(Lcom/auraudio/music/dingfang/DownloadingFragment3;)Lcom/auraudio/music/dingfang/DownloadingAdapter3;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->finish(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private synthetic lambda$onError$1(ILcom/auraudio/music/dingfang/libdownload/Downloader$Error;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3$3;->this$0:Lcom/auraudio/music/dingfang/DownloadingFragment3;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/dingfang/DownloadingFragment3;->access$100(Lcom/auraudio/music/dingfang/DownloadingFragment3;)Lcom/auraudio/music/dingfang/DownloadingAdapter3;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->updateDownloadFailed(ILcom/auraudio/music/dingfang/libdownload/Downloader$Error;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onCancel(I)V
    .locals 0

    return-void
.end method

.method public onDownloadComplete(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3$3;->this$0:Lcom/auraudio/music/dingfang/DownloadingFragment3;

    .line 2
    .line 3
    invoke-static {p2}, Lcom/auraudio/music/dingfang/DownloadingFragment3;->access$100(Lcom/auraudio/music/dingfang/DownloadingFragment3;)Lcom/auraudio/music/dingfang/DownloadingAdapter3;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    new-instance p2, Lcom/auraudio/music/dingfang/u;

    .line 10
    .line 11
    invoke-direct {p2, p0, p1}, Lcom/auraudio/music/dingfang/u;-><init>(Lcom/auraudio/music/dingfang/DownloadingFragment3$3;I)V

    .line 12
    .line 13
    .line 14
    invoke-static {p2}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public onError(ILcom/auraudio/music/dingfang/libdownload/Downloader$Error;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3$3;->this$0:Lcom/auraudio/music/dingfang/DownloadingFragment3;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/dingfang/DownloadingFragment3;->access$100(Lcom/auraudio/music/dingfang/DownloadingFragment3;)Lcom/auraudio/music/dingfang/DownloadingAdapter3;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    new-instance v0, Lcom/auraudio/music/dingfang/t;

    .line 10
    .line 11
    invoke-direct {v0, p0, p1, p2}, Lcom/auraudio/music/dingfang/t;-><init>(Lcom/auraudio/music/dingfang/DownloadingFragment3$3;ILcom/auraudio/music/dingfang/libdownload/Downloader$Error;)V

    .line 12
    .line 13
    .line 14
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public onPause(I)V
    .locals 0

    return-void
.end method

.method public onProgress(Lcom/auraudio/music/dingfang/libdownload/Downloader$Progress;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3$3;->this$0:Lcom/auraudio/music/dingfang/DownloadingFragment3;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/dingfang/DownloadingFragment3;->access$100(Lcom/auraudio/music/dingfang/DownloadingFragment3;)Lcom/auraudio/music/dingfang/DownloadingAdapter3;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DownloadingFragment3$3;->this$0:Lcom/auraudio/music/dingfang/DownloadingFragment3;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/dingfang/DownloadingFragment3;->access$100(Lcom/auraudio/music/dingfang/DownloadingFragment3;)Lcom/auraudio/music/dingfang/DownloadingAdapter3;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->updateProgress(Lcom/auraudio/music/dingfang/libdownload/Downloader$Progress;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public onStartOrResume(I)V
    .locals 0

    return-void
.end method
