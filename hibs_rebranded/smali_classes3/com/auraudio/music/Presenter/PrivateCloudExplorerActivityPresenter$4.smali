.class Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->registerExplorerListener()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$4;->this$0:Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;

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
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$4;->this$0:Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->access$700(Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    new-instance v0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$4$1;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$4$1;-><init>(Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$4;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onListChanged()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$4;->this$0:Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->access$202(Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;I)I

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$4;->this$0:Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->access$500(Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;)Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveMediaExplorer;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudMediaExplorer;->currentFileList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$4;->this$0:Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;

    .line 18
    .line 19
    invoke-static {v1, v0}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->access$600(Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public onLoadCompleted()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$4;->this$0:Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;)Lt5/O$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lt5/O$a;->k()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onLoadStart()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$4;->this$0:Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;)Lt5/O$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lt5/O$a;->l()V

    .line 8
    .line 9
    .line 10
    return-void
.end method
