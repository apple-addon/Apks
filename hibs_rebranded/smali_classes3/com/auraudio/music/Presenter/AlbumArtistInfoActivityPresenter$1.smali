.class Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$1;
.super Lcom/auraudio/music/helpers/MediaListOnChangeListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->updateAudioListInArtist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;

.field final synthetic val$albumArtistInfo:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$1;->val$albumArtistInfo:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->access$002(Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;Lcom/auraudio/music/smartplayer/medialist/MediaList;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;

    .line 12
    .line 13
    invoke-static {p1}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;)Lt5/j$a;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$1;->val$albumArtistInfo:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;->audioCount()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    invoke-interface {p1, v0}, Lt5/j$a;->x(I)V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;

    .line 27
    .line 28
    invoke-static {p1}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;)Lt5/j$a;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-interface {p1}, Lt5/j$a;->updateUI()V

    .line 33
    .line 34
    .line 35
    return-void
.end method
