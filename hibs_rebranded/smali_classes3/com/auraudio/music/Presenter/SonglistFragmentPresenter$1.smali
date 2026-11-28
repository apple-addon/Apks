.class Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$1;
.super Lcom/auraudio/music/helpers/MediaListOnChangeListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->updateDatas()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;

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
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;

    .line 2
    .line 3
    iget-object v0, p1, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mPlaylistFragmentView:Lt5/Z$a;

    .line 4
    .line 5
    iget-object p1, p1, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 6
    .line 7
    invoke-interface {v0, p1}, Lt5/Z$a;->u(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
