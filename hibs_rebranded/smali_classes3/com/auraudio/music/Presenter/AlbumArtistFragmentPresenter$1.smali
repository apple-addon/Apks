.class Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter$1;
.super Lcom/auraudio/music/helpers/MediaListOnChangeListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->getOnChangedListener()Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;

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
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;

    .line 2
    .line 3
    iget-object v0, p1, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    .line 5
    invoke-static {p1, v0}, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->access$000(Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;Lcom/auraudio/music/smartplayer/medialist/MediaList;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p1, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mList_PlaylistName:Ljava/util/List;

    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;

    .line 12
    .line 13
    iget-object v0, p1, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mView:Lt5/i$a;

    .line 14
    .line 15
    iget-object p1, p1, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 16
    .line 17
    invoke-interface {v0, p1}, Lt5/i$a;->u(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
