.class Lcom/auraudio/music/Presenter/DownloadedPresenter$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$ILoadAudioInfosCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/DownloadedPresenter;->onClickPlayAllButton()V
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
    iput-object p1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$1;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onCompleted(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$1;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->access$000(Lcom/auraudio/music/Presenter/DownloadedPresenter;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentAudioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {p1}, Lcom/auraudio/music/tools/AudioOptionTool;->playRandomAllSongs(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    return-void
.end method
