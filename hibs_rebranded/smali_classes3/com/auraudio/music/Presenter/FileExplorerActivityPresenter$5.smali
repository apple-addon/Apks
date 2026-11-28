.class Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$5;
.super Lcom/auraudio/music/helpers/MediaListOnChangeListener;
.source "SourceFile"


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

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$5;->val$position:I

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
    iget-object p1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 5
    .line 6
    iget-object p1, p1, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 7
    .line 8
    iget v0, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$5;->val$position:I

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    instance-of p1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 15
    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    iget-object p1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 19
    .line 20
    iget-object v0, p1, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 21
    .line 22
    iget v1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$5;->val$position:I

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 29
    .line 30
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->name()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-static {p1, v0}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->access$902(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 38
    .line 39
    invoke-static {p1}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->access$1000(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    iget-object v1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 44
    .line 45
    invoke-static {v1}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->access$900(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-static {p1, v0, v1}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->access$1100(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    :cond_0
    return-void
.end method
