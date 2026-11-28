.class Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$2;
.super Lcom/auraudio/music/helpers/MediaListOnChangeListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->onClickFile(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;

.field final synthetic val$mediaFile:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

.field final synthetic val$position:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$2;->val$mediaFile:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 4
    .line 5
    iput p3, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$2;->val$position:I

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/auraudio/music/helpers/MediaListOnChangeListener;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onChanged(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 3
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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$2;->val$mediaFile:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->name()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;

    .line 11
    .line 12
    const/4 v2, 0x2

    .line 13
    invoke-static {v1, v2}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->access$202(Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;I)I

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;

    .line 17
    .line 18
    iget v2, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$2;->val$position:I

    .line 19
    .line 20
    invoke-static {v1, v2}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->access$302(Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;I)I

    .line 21
    .line 22
    .line 23
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;

    .line 24
    .line 25
    invoke-static {v1, p1, v0}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->access$400(Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;

    .line 29
    .line 30
    invoke-static {p1}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;)Lt5/O$a;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-interface {p1}, Lt5/O$a;->k()V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/PrivateCloudExplorerActivityPresenter;)Lt5/O$a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p1}, Lt5/O$a;->k()V

    .line 8
    .line 9
    .line 10
    return-void
.end method
