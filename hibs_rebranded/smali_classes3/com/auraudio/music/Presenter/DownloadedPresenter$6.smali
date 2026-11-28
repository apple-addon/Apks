.class Lcom/auraudio/music/Presenter/DownloadedPresenter$6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/DownloadedPresenter;->registerExplorerListener()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/DownloadedPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$6;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onChangedError(Ljava/lang/Throwable;)V
    .locals 0

    return-void
.end method

.method public onListChanged()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$6;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->access$000(Lcom/auraudio/music/Presenter/DownloadedPresenter;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x2

    .line 8
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentFileList(I)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->updateDatas(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onLoadCompleted()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$6;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->access$900(Lcom/auraudio/music/Presenter/DownloadedPresenter;I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$6;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 8
    .line 9
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 10
    .line 11
    .line 12
    move-result-wide v1

    .line 13
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->access$802(Lcom/auraudio/music/Presenter/DownloadedPresenter;J)J

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onLoadStart()V
    .locals 5

    .line 1
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-object v2, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$6;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 6
    .line 7
    invoke-static {v2}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->access$800(Lcom/auraudio/music/Presenter/DownloadedPresenter;)J

    .line 8
    .line 9
    .line 10
    move-result-wide v2

    .line 11
    sub-long/2addr v0, v2

    .line 12
    const-wide/16 v2, 0x2710

    .line 13
    .line 14
    cmp-long v4, v0, v2

    .line 15
    .line 16
    if-gez v4, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$6;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 20
    .line 21
    const/4 v1, 0x2

    .line 22
    invoke-static {v0, v1}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->access$900(Lcom/auraudio/music/Presenter/DownloadedPresenter;I)V

    .line 23
    .line 24
    .line 25
    :goto_0
    return-void
.end method
