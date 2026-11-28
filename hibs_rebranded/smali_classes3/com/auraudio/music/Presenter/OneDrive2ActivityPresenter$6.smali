.class Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->registerExplorerListener()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$502(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;I)I

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$300(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;->currentFileList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 18
    .line 19
    invoke-static {v1, v0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$900(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public onLoadCompleted()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)Lt5/H$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lt5/H$a;->k()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 11
    .line 12
    invoke-static {v0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)Landroid/app/Activity;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    instance-of v0, v0, Lcom/auraudio/music/Activity/BaseActivity;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 21
    .line 22
    invoke-static {v0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$300(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 29
    .line 30
    invoke-static {v0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)Landroid/app/Activity;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Lcom/auraudio/music/Activity/BaseActivity;

    .line 35
    .line 36
    iget-object v1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 37
    .line 38
    invoke-static {v1}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$300(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;->canBack()Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    invoke-virtual {v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setOnBackPressedCallbackEnable(Z)V

    .line 47
    .line 48
    .line 49
    :cond_0
    return-void
.end method

.method public onLoadStart()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)Lt5/H$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lt5/H$a;->l()V

    .line 8
    .line 9
    .line 10
    return-void
.end method
