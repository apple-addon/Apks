.class Lcom/auraudio/music/Presenter/AllSongFragmentPresenter$1;
.super Lcom/auraudio/music/helpers/MediaListOnChangeListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;->getOnChangedListener()Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/helpers/MediaListOnChangeListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onChanged(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 1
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
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;->access$000(Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {p1, v0}, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;->access$100(Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;->updataMoveMOde()V

    .line 13
    .line 14
    .line 15
    return-void
.end method
