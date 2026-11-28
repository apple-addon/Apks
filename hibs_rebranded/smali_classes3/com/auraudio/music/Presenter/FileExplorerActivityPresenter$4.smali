.class Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$ILoadAudioInfosCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->onClickFile(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

.field final synthetic val$position:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$4;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$4;->val$position:I

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onCompleted(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$4;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 4
    .line 5
    iget v0, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$4;->val$position:I

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->audioListInPosition(I)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$4;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 12
    .line 13
    new-instance v1, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$4$1;

    .line 14
    .line 15
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$4$1;-><init>(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$4;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 16
    .line 17
    .line 18
    invoke-static {v0, v1}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->access$702(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;Lcom/auraudio/music/helpers/MediaListOnChangeListener;)Lcom/auraudio/music/helpers/MediaListOnChangeListener;

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$4;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 22
    .line 23
    iget-object p1, p1, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentAudioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iget-object v0, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$4;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 30
    .line 31
    invoke-static {v0}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->access$700(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;)Lcom/auraudio/music/helpers/MediaListOnChangeListener;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    return-void
.end method
