.class Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->registerExplorerListener()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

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
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x2

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-static {v0, v1}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->access$002(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;I)I

    .line 15
    .line 16
    .line 17
    invoke-static {}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->getInstance()Lcom/auraudio/music/helpers/InterfacePositionHelper;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iget-object v1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 22
    .line 23
    iget-object v1, v1, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 24
    .line 25
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v0, v1}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->setFilePosition(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 37
    .line 38
    iget-object v0, v0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 39
    .line 40
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentFileList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iget-object v1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 45
    .line 46
    invoke-static {v1, v0}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->access$1200(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public onLoadCompleted()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->access$300(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 7
    .line 8
    iget-object v1, v0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 9
    .line 10
    instance-of v2, v1, Lcom/auraudio/music/Activity/BaseActivity;

    .line 11
    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    iget-object v0, v0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 15
    .line 16
    instance-of v2, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 17
    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    check-cast v1, Lcom/auraudio/music/Activity/BaseActivity;

    .line 21
    .line 22
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->canBack()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    invoke-virtual {v1, v0}, Lcom/auraudio/music/Activity/BaseActivity;->setOnBackPressedCallbackEnable(Z)V

    .line 29
    .line 30
    .line 31
    :cond_0
    return-void
.end method

.method public onLoadStart()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
