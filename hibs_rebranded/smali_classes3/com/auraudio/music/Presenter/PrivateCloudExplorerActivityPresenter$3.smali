.class Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$3;
.super Lcom/auraudio/music/helpers/MediaListOnChangeListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->onClickTrackAudio(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;

.field final synthetic val$position:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$3;->val$position:I

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/helpers/MediaListOnChangeListener;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onChanged(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
            ">(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p1, p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->removeOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;

    .line 5
    .line 6
    invoke-static {p1}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->access$500(Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;)Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveMediaExplorer;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;

    .line 11
    .line 12
    invoke-static {v0}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->access$300(Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudMediaExplorer;->audioListInPosition(I)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;

    .line 21
    .line 22
    invoke-static {v0}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->access$500(Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;)Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveMediaExplorer;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iget v1, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$3;->val$position:I

    .line 27
    .line 28
    invoke-virtual {v0, p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudMediaExplorer;->playTrack(Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    return-void
.end method
