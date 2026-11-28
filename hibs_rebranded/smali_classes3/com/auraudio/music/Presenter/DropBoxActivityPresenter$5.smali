.class Lcom/auraudio/music/Presenter/DropBoxActivityPresenter$5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->registerExplorerListener()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->access$102(Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;I)I

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->access$400(Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;)Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;->currentFileList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;

    .line 18
    .line 19
    invoke-static {v1, v0}, Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;->access$600(Lcom/auraudio/music/Presenter/DropBoxActivityPresenter;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public onLoadCompleted()V
    .locals 0

    return-void
.end method

.method public onLoadStart()V
    .locals 0

    return-void
.end method
