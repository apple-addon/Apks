.class Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter$5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter;->registerExplorerListener()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter;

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter;->access$302(Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter;I)I

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter;->access$600(Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter;)Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer;->currentFileList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter;

    .line 18
    .line 19
    invoke-static {v1, v0}, Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter;->access$700(Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public onLoadCompleted()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter;)Lt5/q$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lt5/q$a;->k()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onLoadStart()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter;)Lt5/q$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lt5/q$a;->l()V

    .line 8
    .line 9
    .line 10
    return-void
.end method
