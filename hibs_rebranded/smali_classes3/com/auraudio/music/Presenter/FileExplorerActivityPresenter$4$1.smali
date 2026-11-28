.class Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$4$1;
.super Lcom/auraudio/music/helpers/MediaListOnChangeListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$4;->onCompleted(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$4;

.field final synthetic val$subList:Lcom/auraudio/music/smartplayer/medialist/MediaList;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$4;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$4$1;->this$1:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$4;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$4$1;->val$subList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    iget-object p1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$4$1;->this$1:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$4;

    .line 5
    .line 6
    iget-object v0, p1, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$4;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 7
    .line 8
    iget-object v0, v0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 9
    .line 10
    iget p1, p1, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$4;->val$position:I

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    instance-of p1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 17
    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    iget-object p1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$4$1;->this$1:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$4;

    .line 21
    .line 22
    iget-object v0, p1, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$4;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 23
    .line 24
    iget-object v0, v0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 25
    .line 26
    iget p1, p1, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$4;->val$position:I

    .line 27
    .line 28
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 33
    .line 34
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->name()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iget-object v0, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$4$1;->this$1:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$4;

    .line 39
    .line 40
    iget-object v0, v0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$4;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 41
    .line 42
    const/4 v1, 0x2

    .line 43
    invoke-static {v0, v1}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->access$002(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;I)I

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$4$1;->this$1:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$4;

    .line 47
    .line 48
    iget-object v0, v0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$4;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 49
    .line 50
    iget-object v1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$4$1;->val$subList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 51
    .line 52
    iput-object v1, v0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 53
    .line 54
    invoke-static {v0, v1, p1}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->access$800(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    :cond_0
    return-void
.end method
